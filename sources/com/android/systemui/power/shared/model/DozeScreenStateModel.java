package com.android.systemui.power.shared.model;

import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DozeScreenStateModel {
    public static final /* synthetic */ DozeScreenStateModel[] $VALUES;
    public static final DozeScreenStateModel DOZE;
    public static final DozeScreenStateModel DOZE_SUSPEND;
    public static final DozeScreenStateModel OFF;
    public static final DozeScreenStateModel ON;
    public static final DozeScreenStateModel ON_SUSPEND;
    public static final DozeScreenStateModel UNKNOWN;
    public static final DozeScreenStateModel VR;

    static {
        DozeScreenStateModel dozeScreenStateModel = new DozeScreenStateModel("UNKNOWN", 0);
        UNKNOWN = dozeScreenStateModel;
        DozeScreenStateModel dozeScreenStateModel2 = new DozeScreenStateModel("OFF", 1);
        OFF = dozeScreenStateModel2;
        DozeScreenStateModel dozeScreenStateModel3 = new DozeScreenStateModel("ON", 2);
        ON = dozeScreenStateModel3;
        DozeScreenStateModel dozeScreenStateModel4 = new DozeScreenStateModel("DOZE", 3);
        DOZE = dozeScreenStateModel4;
        DozeScreenStateModel dozeScreenStateModel5 = new DozeScreenStateModel("DOZE_SUSPEND", 4);
        DOZE_SUSPEND = dozeScreenStateModel5;
        DozeScreenStateModel dozeScreenStateModel6 = new DozeScreenStateModel("VR", 5);
        VR = dozeScreenStateModel6;
        DozeScreenStateModel dozeScreenStateModel7 = new DozeScreenStateModel("ON_SUSPEND", 6);
        ON_SUSPEND = dozeScreenStateModel7;
        DozeScreenStateModel[] dozeScreenStateModelArr = {dozeScreenStateModel, dozeScreenStateModel2, dozeScreenStateModel3, dozeScreenStateModel4, dozeScreenStateModel5, dozeScreenStateModel6, dozeScreenStateModel7};
        $VALUES = dozeScreenStateModelArr;
        EnumEntriesKt.enumEntries(dozeScreenStateModelArr);
    }

    public static DozeScreenStateModel valueOf(String str) {
        return (DozeScreenStateModel) Enum.valueOf(DozeScreenStateModel.class, str);
    }

    public static DozeScreenStateModel[] values() {
        return (DozeScreenStateModel[]) $VALUES.clone();
    }
}
