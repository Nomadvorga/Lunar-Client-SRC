package dev.renderhud.modules.cooldown;

/** The four optional colors carried by Apollo's cooldown style message. */
public record ApolloCooldownStyle(Integer circleStartColor, Integer circleEndColor,
                                  Integer circleEdgeColor, Integer textColor) {
    public static ApolloCooldownStyle defaults() {
        return new ApolloCooldownStyle(0x99595959, 0xFFE5E5E5, 0xFF404040, 0xFFFFFFFF);
    }

    public boolean hasCircleStartColor() { return circleStartColor != null; }
    public boolean hasCircleEndColor() { return circleEndColor != null; }
    public boolean hasCircleEdgeColor() { return circleEdgeColor != null; }
    public boolean hasTextColor() { return textColor != null; }
}
