package com.android.systemui.scrim;

import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ScrimView$$ExternalSyntheticLambda5 implements Runnable {
    public /* synthetic */ ScrimView f$0;
    public /* synthetic */ Drawable f$1;

    @Override // java.lang.Runnable
    public final void run() {
        ScrimView scrimView = this.f$0;
        Drawable drawable = this.f$1;
        scrimView.mDrawable = drawable;
        drawable.setCallback(scrimView);
        scrimView.mDrawable.setBounds(scrimView.getLeft(), scrimView.getTop(), scrimView.getRight(), scrimView.getBottom());
        scrimView.mDrawable.setAlpha((int) (scrimView.mViewAlpha * 255.0f));
        scrimView.invalidate();
    }
}
