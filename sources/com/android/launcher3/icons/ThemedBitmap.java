package com.android.launcher3.icons;

import android.content.Context;
import com.android.launcher3.icons.FastBitmapDrawableDelegate;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public interface ThemedBitmap {
    public static final ThemedBitmap$Companion$NOT_SUPPORTED$1 NOT_SUPPORTED = new ThemedBitmap$Companion$NOT_SUPPORTED$1();

    FastBitmapDrawableDelegate.DelegateFactory newDelegateFactory(BitmapInfo bitmapInfo, Context context);
}
