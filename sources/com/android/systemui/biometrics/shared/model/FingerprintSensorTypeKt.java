package com.android.systemui.biometrics.shared.model;

import androidx.appcompat.view.menu.SubMenuBuilder$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class FingerprintSensorTypeKt {
    public static final FingerprintSensorType toSensorType(int i) {
        if (i == 0) {
            return FingerprintSensorType.UNKNOWN;
        }
        if (i == 1) {
            return FingerprintSensorType.REAR;
        }
        if (i == 2) {
            return FingerprintSensorType.UDFPS_ULTRASONIC;
        }
        if (i == 3) {
            return FingerprintSensorType.UDFPS_OPTICAL;
        }
        if (i == 4) {
            return FingerprintSensorType.POWER_BUTTON;
        }
        if (i == 5) {
            return FingerprintSensorType.HOME_BUTTON;
        }
        throw new IllegalArgumentException(SubMenuBuilder$$ExternalSyntheticOutline0.m(i, "Invalid SensorType value: "));
    }
}
