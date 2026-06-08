package com.android.systemui.scene.domain.model;

import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DualShadeEducationModel {
    public static final /* synthetic */ DualShadeEducationModel[] $VALUES;
    public static final DualShadeEducationModel ForNotificationsShade;
    public static final DualShadeEducationModel ForQuickSettingsShade;
    public static final DualShadeEducationModel None;

    static {
        DualShadeEducationModel dualShadeEducationModel = new DualShadeEducationModel("None", 0);
        None = dualShadeEducationModel;
        DualShadeEducationModel dualShadeEducationModel2 = new DualShadeEducationModel("ForNotificationsShade", 1);
        ForNotificationsShade = dualShadeEducationModel2;
        DualShadeEducationModel dualShadeEducationModel3 = new DualShadeEducationModel("ForQuickSettingsShade", 2);
        ForQuickSettingsShade = dualShadeEducationModel3;
        DualShadeEducationModel[] dualShadeEducationModelArr = {dualShadeEducationModel, dualShadeEducationModel2, dualShadeEducationModel3};
        $VALUES = dualShadeEducationModelArr;
        EnumEntriesKt.enumEntries(dualShadeEducationModelArr);
    }

    public static DualShadeEducationModel valueOf(String str) {
        return (DualShadeEducationModel) Enum.valueOf(DualShadeEducationModel.class, str);
    }

    public static DualShadeEducationModel[] values() {
        return (DualShadeEducationModel[]) $VALUES.clone();
    }
}
