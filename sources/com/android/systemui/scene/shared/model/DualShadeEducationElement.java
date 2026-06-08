package com.android.systemui.scene.shared.model;

import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DualShadeEducationElement {
    public static final /* synthetic */ DualShadeEducationElement[] $VALUES;
    public static final DualShadeEducationElement Notifications;
    public static final DualShadeEducationElement QuickSettings;

    static {
        DualShadeEducationElement dualShadeEducationElement = new DualShadeEducationElement("Notifications", 0);
        Notifications = dualShadeEducationElement;
        DualShadeEducationElement dualShadeEducationElement2 = new DualShadeEducationElement("QuickSettings", 1);
        QuickSettings = dualShadeEducationElement2;
        DualShadeEducationElement[] dualShadeEducationElementArr = {dualShadeEducationElement, dualShadeEducationElement2};
        $VALUES = dualShadeEducationElementArr;
        EnumEntriesKt.enumEntries(dualShadeEducationElementArr);
    }

    public static DualShadeEducationElement valueOf(String str) {
        return (DualShadeEducationElement) Enum.valueOf(DualShadeEducationElement.class, str);
    }

    public static DualShadeEducationElement[] values() {
        return (DualShadeEducationElement[]) $VALUES.clone();
    }
}
