package com.android.systemui.screencapture.record.largescreen.ui.compose;

import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class ButtonPlacement {
    public static final /* synthetic */ ButtonPlacement[] $VALUES;
    public static final ButtonPlacement Bottom;
    public static final ButtonPlacement Inside;
    public static final ButtonPlacement Left;
    public static final ButtonPlacement Right;
    public static final ButtonPlacement Top;

    static {
        ButtonPlacement buttonPlacement = new ButtonPlacement("Inside", 0);
        Inside = buttonPlacement;
        ButtonPlacement buttonPlacement2 = new ButtonPlacement("Top", 1);
        Top = buttonPlacement2;
        ButtonPlacement buttonPlacement3 = new ButtonPlacement("Bottom", 2);
        Bottom = buttonPlacement3;
        ButtonPlacement buttonPlacement4 = new ButtonPlacement("Left", 3);
        Left = buttonPlacement4;
        ButtonPlacement buttonPlacement5 = new ButtonPlacement("Right", 4);
        Right = buttonPlacement5;
        ButtonPlacement[] buttonPlacementArr = {buttonPlacement, buttonPlacement2, buttonPlacement3, buttonPlacement4, buttonPlacement5};
        $VALUES = buttonPlacementArr;
        EnumEntriesKt.enumEntries(buttonPlacementArr);
    }

    public static ButtonPlacement valueOf(String str) {
        return (ButtonPlacement) Enum.valueOf(ButtonPlacement.class, str);
    }

    public static ButtonPlacement[] values() {
        return (ButtonPlacement[]) $VALUES.clone();
    }
}
