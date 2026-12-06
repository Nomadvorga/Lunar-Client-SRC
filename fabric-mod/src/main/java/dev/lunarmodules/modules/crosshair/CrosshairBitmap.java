package dev.lunarmodules.modules.crosshair;

import java.util.Base64;
import java.util.List;

/** C_03162's LCCH codec, preset order and three-pixel matching tolerance. */
public final class CrosshairBitmap {
    private CrosshairBitmap() {}
    public static final List<String> PRESETS = List.of(
        "LCCH-9-ECBAgPAfAgQIEAA", "LCCH-9-EKxJgvAfgiRrEAA", "LCCH-8-AAAAABA4bMY",
        "LCCH-5-7v/vAA", "LCCH-7-HFEwGRRxAA", "LCCH-5-P9b4AQ", "LCCH-7-HETyn0RwAA",
        "LCCH-7-HERwHERwAA", "LCCH-9-EKxJAnAdgCRrEAA", "LCCH-9-EKxJAnAcgCRrEAA",
        "LCCH-9-AADgIHKdCA4AAAA", "LCCH-7-47uP47uPAQ", "LCCH-7-47sNYLuPAQ", "LCCH-7-CI5tbOMgAA");
    public static final List<String> BANNED = List.of("LCCH-5-vXx6AQ", "LCCH-7-+UTij0Q+AQ",
        "LCCH-5-l/7SAQ", "LCCH-7-TyTyn0jkAQ", "LCCH-7-Ar3Ch3qBAA", "LCCH-9-9u3b8O8ftm/fAAA");
    public static boolean[] decode(String code) {
        String[] parts = code.trim().split("-");
        if (parts.length != 3 || !parts[0].equals("LCCH")) return null;
        try {
            int size = Integer.parseInt(parts[1]);
            boolean[] bitmap = new boolean[1369];
            byte[] bytes = Base64.getDecoder().decode(parts[2]);
            int offset = (int)Math.floor((37 - size) / 2.0f);
            for (int x = 0; x < size; x++) for (int y = 0; y < size; y++) {
                int index = x + offset + (y + offset) * 37;
                if (index >= 0 && index < 1369)
                    bitmap[index] = (bytes[(x + y * size) / 8] & 1 << (x + y * size) % 8) != 0;
            }
            return bitmap;
        } catch (NumberFormatException error) { return null; }
        // Invalid Base64 and short payloads intentionally retain the original exceptions.
    }
    public static String encode(boolean[] bitmap) {
        int dimension = (int)Math.floor(Math.sqrt(bitmap.length)), size = 1;
        for (int i = 0; i < bitmap.length; i++) if (bitmap[i]) {
            size = Math.max(size, extent(i % dimension, dimension));
            size = Math.max(size, extent(i / dimension, dimension));
        }
        int offset = (int)Math.floor((37 - size) / 2.0f);
        byte[] bytes = new byte[(int)Math.ceil(size * size / 8.0f)];
        for (int y = 0; y < size; y++) for (int x = 0; x < size; x++) {
            int index = x + offset + (y + offset) * 37;
            if (index >= 0 && index < 1369 && bitmap[index])
                bytes[(x + y * size) / 8] |= (byte)(1 << (x + y * size) % 8);
        }
        return "LCCH-" + size + "-" + Base64.getEncoder().withoutPadding().encodeToString(bytes);
    }
    private static int extent(int coordinate, int dimension) {
        int distance = coordinate - dimension / 2;
        return distance <= 0 ? -distance * 2 + 1 : distance * 2;
    }
    public static boolean banned(boolean[] bitmap) {
        next: for (String code : BANNED) {
            boolean[] banned = decode(code);
            int tolerance = 3;
            for (int i = 0; i < bitmap.length; i++)
                if (banned[i] != bitmap[i] && tolerance-- <= 0) continue next;
            return true;
        }
        return false;
    }
}
