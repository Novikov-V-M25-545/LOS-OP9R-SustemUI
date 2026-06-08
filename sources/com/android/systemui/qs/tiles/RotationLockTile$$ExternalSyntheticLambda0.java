package com.android.systemui.qs.tiles;

import android.hardware.SensorPrivacyManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class RotationLockTile$$ExternalSyntheticLambda0 implements SensorPrivacyManager.OnSensorPrivacyChangedListener {
    public /* synthetic */ RotationLockTile f$0;

    public final void onSensorPrivacyChanged(int i, boolean z) {
        this.f$0.refreshState(null);
    }
}
