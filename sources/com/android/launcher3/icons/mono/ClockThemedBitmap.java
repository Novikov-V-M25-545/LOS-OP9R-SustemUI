package com.android.launcher3.icons.mono;

import android.content.Context;
import android.graphics.LinearGradient;
import android.graphics.Shader;
import com.android.launcher3.icons.BitmapInfo;
import com.android.launcher3.icons.ClockDrawableWrapper;
import com.android.launcher3.icons.FastBitmapDrawableDelegate;
import com.android.launcher3.icons.ThemedBitmap;
import com.android.systemui.statusbar.notification.row.icon.AppIconProviderImpl$$ExternalSyntheticLambda4;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ClockThemedBitmap implements ThemedBitmap {
    public ClockDrawableWrapper.ClockAnimationInfo animInfo;
    public AppIconProviderImpl$$ExternalSyntheticLambda4 colorProvider;

    @Override // com.android.launcher3.icons.ThemedBitmap
    public final FastBitmapDrawableDelegate.DelegateFactory newDelegateFactory(BitmapInfo bitmapInfo, Context context) {
        int[] iArr = (int[]) this.colorProvider.invoke(context);
        ClockDrawableWrapper.ClockAnimationInfo clockAnimationInfo = this.animInfo;
        int i = iArr[1];
        int i2 = iArr[0];
        return ClockDrawableWrapper.ClockAnimationInfo.copy$default(clockAnimationInfo, null, i, new LinearGradient(0.0f, 0.0f, 1.0f, 1.0f, i2, i2, Shader.TileMode.CLAMP), 127);
    }
}
