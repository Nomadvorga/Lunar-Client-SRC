/*
 * Decompiled with CFR 0.152.
 */
package com.lunarclient.apollo.module;

import com.lunarclient.apollo.util.ConfigTarget;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target(value={ElementType.TYPE})
@Retention(value=RetentionPolicy.RUNTIME)
public @interface ModuleDefinition {
    public String id();

    public String name();

    public ConfigTarget configTarget() default ConfigTarget.GENERAL_SETTINGS;
}

