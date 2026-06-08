package com.android.systemui.volume.panel.component.selector.ui.composable;

import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class RadioButtonBarComponent {
    public static final /* synthetic */ RadioButtonBarComponent[] $VALUES;
    public static final RadioButtonBarComponent Buttons;
    public static final RadioButtonBarComponent ButtonsBackground;
    public static final RadioButtonBarComponent Indicator;
    public static final RadioButtonBarComponent Labels;
    private final float zIndex;

    static {
        RadioButtonBarComponent radioButtonBarComponent = new RadioButtonBarComponent(0, "ButtonsBackground", 0.0f);
        ButtonsBackground = radioButtonBarComponent;
        RadioButtonBarComponent radioButtonBarComponent2 = new RadioButtonBarComponent(1, "Indicator", 1.0f);
        Indicator = radioButtonBarComponent2;
        RadioButtonBarComponent radioButtonBarComponent3 = new RadioButtonBarComponent(2, "Buttons", 2.0f);
        Buttons = radioButtonBarComponent3;
        RadioButtonBarComponent radioButtonBarComponent4 = new RadioButtonBarComponent(3, "Labels", 2.0f);
        Labels = radioButtonBarComponent4;
        RadioButtonBarComponent[] radioButtonBarComponentArr = {radioButtonBarComponent, radioButtonBarComponent2, radioButtonBarComponent3, radioButtonBarComponent4};
        $VALUES = radioButtonBarComponentArr;
        EnumEntriesKt.enumEntries(radioButtonBarComponentArr);
    }

    public RadioButtonBarComponent(int i, String str, float f) {
        this.zIndex = f;
    }

    public static RadioButtonBarComponent valueOf(String str) {
        return (RadioButtonBarComponent) Enum.valueOf(RadioButtonBarComponent.class, str);
    }

    public static RadioButtonBarComponent[] values() {
        return (RadioButtonBarComponent[]) $VALUES.clone();
    }

    public final float getZIndex() {
        return this.zIndex;
    }
}
