package com.android.systemui.controls.dagger;

import android.content.pm.PackageManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class ControlsModule {
    public static final boolean providesControlsFeatureEnabled(PackageManager packageManager) {
        return packageManager.hasSystemFeature("android.software.controls");
    }
}
