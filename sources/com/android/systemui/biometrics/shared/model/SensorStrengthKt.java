package com.android.systemui.biometrics.shared.model;

import androidx.appcompat.view.menu.SubMenuBuilder$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class SensorStrengthKt {
    public static final SensorStrength toSensorStrength(int i) {
        if (i == 0) {
            return SensorStrength.CONVENIENCE;
        }
        if (i == 1) {
            return SensorStrength.WEAK;
        }
        if (i == 2) {
            return SensorStrength.STRONG;
        }
        throw new IllegalArgumentException(SubMenuBuilder$$ExternalSyntheticOutline0.m(i, "Invalid SensorStrength value: "));
    }
}
