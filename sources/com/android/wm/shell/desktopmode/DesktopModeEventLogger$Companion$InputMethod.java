package com.android.wm.shell.desktopmode;

import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DesktopModeEventLogger$Companion$InputMethod {
    public static final /* synthetic */ DesktopModeEventLogger$Companion$InputMethod[] $VALUES;
    public static final DesktopModeEventLogger$Companion$InputMethod ACCESSIBILITY;
    public static final DesktopModeEventLogger$Companion$InputMethod KEYBOARD;
    public static final DesktopModeEventLogger$Companion$InputMethod MOUSE;
    public static final DesktopModeEventLogger$Companion$InputMethod STYLUS;
    public static final DesktopModeEventLogger$Companion$InputMethod TOUCH;
    public static final DesktopModeEventLogger$Companion$InputMethod TOUCHPAD;
    public static final DesktopModeEventLogger$Companion$InputMethod UNKNOWN_INPUT_METHOD;
    private final int method;

    static {
        DesktopModeEventLogger$Companion$InputMethod desktopModeEventLogger$Companion$InputMethod = new DesktopModeEventLogger$Companion$InputMethod("UNKNOWN_INPUT_METHOD", 0, 0);
        UNKNOWN_INPUT_METHOD = desktopModeEventLogger$Companion$InputMethod;
        DesktopModeEventLogger$Companion$InputMethod desktopModeEventLogger$Companion$InputMethod2 = new DesktopModeEventLogger$Companion$InputMethod("TOUCH", 1, 1);
        TOUCH = desktopModeEventLogger$Companion$InputMethod2;
        DesktopModeEventLogger$Companion$InputMethod desktopModeEventLogger$Companion$InputMethod3 = new DesktopModeEventLogger$Companion$InputMethod("STYLUS", 2, 2);
        STYLUS = desktopModeEventLogger$Companion$InputMethod3;
        DesktopModeEventLogger$Companion$InputMethod desktopModeEventLogger$Companion$InputMethod4 = new DesktopModeEventLogger$Companion$InputMethod("MOUSE", 3, 3);
        MOUSE = desktopModeEventLogger$Companion$InputMethod4;
        DesktopModeEventLogger$Companion$InputMethod desktopModeEventLogger$Companion$InputMethod5 = new DesktopModeEventLogger$Companion$InputMethod("TOUCHPAD", 4, 4);
        TOUCHPAD = desktopModeEventLogger$Companion$InputMethod5;
        DesktopModeEventLogger$Companion$InputMethod desktopModeEventLogger$Companion$InputMethod6 = new DesktopModeEventLogger$Companion$InputMethod("KEYBOARD", 5, 5);
        KEYBOARD = desktopModeEventLogger$Companion$InputMethod6;
        DesktopModeEventLogger$Companion$InputMethod desktopModeEventLogger$Companion$InputMethod7 = new DesktopModeEventLogger$Companion$InputMethod("ACCESSIBILITY", 6, 6);
        ACCESSIBILITY = desktopModeEventLogger$Companion$InputMethod7;
        DesktopModeEventLogger$Companion$InputMethod[] desktopModeEventLogger$Companion$InputMethodArr = {desktopModeEventLogger$Companion$InputMethod, desktopModeEventLogger$Companion$InputMethod2, desktopModeEventLogger$Companion$InputMethod3, desktopModeEventLogger$Companion$InputMethod4, desktopModeEventLogger$Companion$InputMethod5, desktopModeEventLogger$Companion$InputMethod6, desktopModeEventLogger$Companion$InputMethod7};
        $VALUES = desktopModeEventLogger$Companion$InputMethodArr;
        EnumEntriesKt.enumEntries(desktopModeEventLogger$Companion$InputMethodArr);
    }

    public DesktopModeEventLogger$Companion$InputMethod(String str, int i, int i2) {
        this.method = i2;
    }

    public static DesktopModeEventLogger$Companion$InputMethod valueOf(String str) {
        return (DesktopModeEventLogger$Companion$InputMethod) Enum.valueOf(DesktopModeEventLogger$Companion$InputMethod.class, str);
    }

    public static DesktopModeEventLogger$Companion$InputMethod[] values() {
        return (DesktopModeEventLogger$Companion$InputMethod[]) $VALUES.clone();
    }

    public final int getMethod() {
        return this.method;
    }
}
