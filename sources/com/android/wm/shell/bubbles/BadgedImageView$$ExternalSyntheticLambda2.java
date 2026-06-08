package com.android.wm.shell.bubbles;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class BadgedImageView$$ExternalSyntheticLambda2 implements Runnable {
    public /* synthetic */ BadgedImageView f$0;
    public /* synthetic */ boolean f$1;

    @Override // java.lang.Runnable
    public final void run() {
        BadgedImageView badgedImageView = this.f$0;
        badgedImageView.mDrawParams.leftAlign = this.f$1;
        badgedImageView.invalidate();
        badgedImageView.animateDotScale(1.0f, null);
    }
}
