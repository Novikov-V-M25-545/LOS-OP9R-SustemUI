package com.android.wm.shell.pip2.phone;

import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class PipMenuView$$ExternalSyntheticLambda5 implements Icon.OnDrawableLoadedListener {
    public /* synthetic */ PipMenuActionView f$0;

    @Override // android.graphics.drawable.Icon.OnDrawableLoadedListener
    public final void onDrawableLoaded(Drawable drawable) {
        PipMenuActionView pipMenuActionView = this.f$0;
        if (drawable != null) {
            drawable.setTint(-1);
            pipMenuActionView.mImageView.setImageDrawable(drawable);
        }
    }
}
