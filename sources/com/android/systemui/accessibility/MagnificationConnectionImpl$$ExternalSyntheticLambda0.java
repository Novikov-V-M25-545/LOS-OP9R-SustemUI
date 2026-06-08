package com.android.systemui.accessibility;

import android.util.SparseArray;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class MagnificationConnectionImpl$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ MagnificationConnectionImpl f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ int f$2;
    public /* synthetic */ float f$3;

    @Override // java.lang.Runnable
    public final void run() {
        MagnificationConnectionImpl magnificationConnectionImpl = this.f$0;
        int i = this.f$1;
        int i2 = this.f$2;
        float f = this.f$3;
        MagnificationImpl magnificationImpl = magnificationConnectionImpl.mMagnification;
        SparseArray sparseArray = (SparseArray) magnificationImpl.mUsersScales.get(i);
        if (sparseArray == null) {
            sparseArray = new SparseArray();
            magnificationImpl.mUsersScales.put(i, sparseArray);
        }
        if (sparseArray.contains(i2) && ((Float) sparseArray.get(i2)).floatValue() == f) {
            return;
        }
        sparseArray.put(i2, Float.valueOf(f));
        MagnificationSettingsController magnificationSettingsController = (MagnificationSettingsController) magnificationImpl.mMagnificationSettingsSupplier.get(i2);
        if (magnificationSettingsController != null) {
            WindowMagnificationSettings windowMagnificationSettings = magnificationSettingsController.mWindowMagnificationSettings;
            windowMagnificationSettings.mScale = f;
            if (windowMagnificationSettings.mIsVisible) {
                windowMagnificationSettings.setScaleSeekbar(f);
            }
        }
    }
}
