package com.android.systemui.display.shared.model;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class DisplayRotationKt {
    public static final boolean isDefaultOrientation(DisplayRotation displayRotation) {
        return displayRotation == DisplayRotation.ROTATION_0 || displayRotation == DisplayRotation.ROTATION_180;
    }
}
