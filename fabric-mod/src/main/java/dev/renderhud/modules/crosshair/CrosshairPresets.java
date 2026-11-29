package dev.renderhud.modules.crosshair;

import java.util.Base64;
import java.util.List;
import java.util.Objects;

/** Lunar's {@code LCCH-<size>-<base64>} crosshair codec, the bundled presets and the banned designs. */
public final class CrosshairPresets {
    public static final int GRID = 37;
    public static final int CELLS = GRID * GRID;
    /** Bitmaps within this many differing cells of a banned design count as banned. */
    public static final int BAN_TOLERANCE = 3;

    public static final List<String> PRESETS = List.of(
            "LCCH-9-ECBAgPAfAgQIEAA", "LCCH-9-EKxJgvAfgiRrEAA", "LCCH-8-AAAAABA4bMY", "LCCH-5-7v/vAA",
            "LCCH-7-HFEwGRRxAA", "LCCH-5-P9b4AQ", "LCCH-7-HETyn0RwAA", "LCCH-7-HERwHERwAA",
            "LCCH-9-EKxJAnAdgCRrEAA", "LCCH-9-EKxJAnAcgCRrEAA", "LCCH-9-AADgIHKdCA4AAAA", "LCCH-7-47uP47uPAQ",
            "LCCH-7-47sNYLuPAQ", "LCCH-7-CI5tbOMgAA");

    private static final List<boolean[]> BANNED = List.of(
            Objects.requireNonNull(decode("LCCH-5-vXx6AQ")), Objects.requireNonNull(decode("LCCH-7-+UTij0Q+AQ")),
            Objects.requireNonNull(decode("LCCH-5-l/7SAQ")), Objects.requireNonNull(decode("LCCH-7-TyTyn0jkAQ")),
            Objects.requireNonNull(decode("LCCH-7-Ar3Ch3qBAA")), Objects.requireNonNull(decode("LCCH-9-9u3b8O8ftm/fAAA")));

    private CrosshairPresets() { }

    public static boolean banned(boolean[] bitmap) {
        outer:
        for (boolean[] banned : BANNED) {
            int tolerance = BAN_TOLERANCE;
            for (int i = 0; i < bitmap.length; i++) {
                if (banned[i] != bitmap[i] && tolerance-- <= 0) continue outer;
            }
            return true;
        }
        return false;
    }

    /** Returns {@code null} for anything that is not a well-formed LCCH string. */
    public static boolean[] decode(String encoded) {
        String[] parts = encoded.trim().split("-");
        if (parts.length != 3 || !parts[0].equals("LCCH")) return null;
        try {
            int size = Integer.parseInt(parts[1]);
            boolean[] bitmap = new boolean[CELLS];
            byte[] bytes = Base64.getDecoder().decode(parts[2]);
            int offset = (int) Math.floor((GRID - size) / 2.0f);
            for (int x = 0; x < size; x++) {
                for (int y = 0; y < size; y++) {
                    int cell = x + offset + (y + offset) * GRID;
                    if (cell < 0 || cell >= CELLS) continue;
                    int bit = x + y * size;
                    bitmap[cell] = (bytes[bit / 8] & 1 << bit % 8) != 0;
                }
            }
            return bitmap;
        } catch (IllegalArgumentException | IndexOutOfBoundsException failure) {
            return null;
        }
    }

    public static String encode(boolean[] bitmap) {
        int size = size(bitmap);
        int offset = (int) Math.floor((GRID - size) / 2.0f);
        byte[] bytes = new byte[(int) Math.ceil(size * size / 8.0f)];
        for (int y = 0; y < size; y++) {
            for (int x = 0; x < size; x++) {
                int cell = x + offset + (y + offset) * GRID;
                if (cell < 0 || cell >= CELLS || !bitmap[cell]) continue;
                int bit = x + y * size;
                bytes[bit / 8] |= (byte) (1 << bit % 8);
            }
        }
        return "LCCH-" + size + "-" + new String(Base64.getEncoder().withoutPadding().encode(bytes));
    }

    private static int size(boolean[] bitmap) {
        int grid = (int) Math.floor(Math.sqrt(bitmap.length));
        int size = 1;
        for (int i = 0; i < bitmap.length; i++) {
            if (!bitmap[i]) continue;
            size = Math.max(size, extent(i % grid, grid));
            size = Math.max(size, extent(i / grid, grid));
        }
        return size;
    }

    private static int extent(int coordinate, int grid) {
        int fromCenter = coordinate - grid / 2;
        return fromCenter <= 0 ? -fromCenter * 2 + 1 : fromCenter * 2;
    }
}
