package com.android.launcher3.icons.mono;

import android.content.Context;
import android.graphics.Bitmap;
import com.android.launcher3.icons.BitmapInfo;
import com.android.launcher3.icons.ComputationType;
import com.android.launcher3.icons.FastBitmapDrawableDelegate;
import com.android.launcher3.icons.LuminanceColorSpace;
import com.android.launcher3.icons.ThemedBitmap;
import com.android.systemui.statusbar.notification.row.icon.AppIconProviderImpl$$ExternalSyntheticLambda4;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class MonoThemedBitmap implements ThemedBitmap {
    public final AppIconProviderImpl$$ExternalSyntheticLambda4 colorProvider;
    public final Double luminanceDelta;
    public final Bitmap mono;

    public MonoThemedBitmap(Bitmap bitmap, AppIconProviderImpl$$ExternalSyntheticLambda4 appIconProviderImpl$$ExternalSyntheticLambda4, Double d) {
        this.mono = bitmap;
        this.colorProvider = appIconProviderImpl$$ExternalSyntheticLambda4;
        this.luminanceDelta = d;
    }

    public final Double getLuminanceDelta() {
        return this.luminanceDelta;
    }

    @Override // com.android.launcher3.icons.ThemedBitmap
    public final FastBitmapDrawableDelegate.DelegateFactory newDelegateFactory(BitmapInfo bitmapInfo, Context context) {
        int[] iArr;
        Double d = this.luminanceDelta;
        AppIconProviderImpl$$ExternalSyntheticLambda4 appIconProviderImpl$$ExternalSyntheticLambda4 = this.colorProvider;
        if (d != null) {
            ComputationType computationType = ComputationType.AVERAGE;
            LuminanceColorSpace luminanceColorSpace = LuminanceColorSpace.LAB;
            iArr = (int[]) appIconProviderImpl$$ExternalSyntheticLambda4.invoke(context);
        } else {
            iArr = (int[]) appIconProviderImpl$$ExternalSyntheticLambda4.invoke(context);
        }
        Bitmap bitmap = this.mono;
        int i = iArr[0];
        int i2 = iArr[1];
        ThemedIconInfo themedIconInfo = new ThemedIconInfo();
        themedIconInfo.mono = bitmap;
        themedIconInfo.colorBg = i;
        themedIconInfo.colorFg = i2;
        VarHandle.storeStoreFence();
        return themedIconInfo;
    }
}
