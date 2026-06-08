package com.android.systemui.scrim;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ScrimView$$ExternalSyntheticLambda4 implements Runnable {
    public /* synthetic */ ScrimView f$0;
    public /* synthetic */ int f$1;

    @Override // java.lang.Runnable
    public final void run() {
        ScrimView scrimView = this.f$0;
        int i = this.f$1;
        if (scrimView.mTintColor == i) {
            return;
        }
        scrimView.mTintColor = i;
        scrimView.updateColorWithTint(false);
    }
}
