package com.android.wm.shell.bubbles.bar;

import android.content.Context;
import android.graphics.drawable.Drawable;
import com.android.launcher3.icons.BitmapInfo;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DrawableProvider$Companion$forInfo$1 implements DrawableProvider {
    public /* synthetic */ BitmapInfo $info;

    @Override // com.android.wm.shell.bubbles.bar.DrawableProvider
    public final Drawable getDrawable(Context context) {
        return BitmapInfo.newIcon$default(this.$info, context, 0, 6);
    }
}
