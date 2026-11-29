package dev.renderhud.modules.timechanger;

/**
 * Effective calculation branch.  Native source exposes the branch through
 * two booleans; this enum is a derived API and is not an additional setting.
 */
public enum TimeChangerMode {
    FIXED,
    DAY_CYCLE,
    REAL_TIME
}
