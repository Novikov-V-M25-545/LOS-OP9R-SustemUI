package com.android.keyguard;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class KeyguardPatternView$$ExternalSyntheticLambda1 implements Runnable {
    public /* synthetic */ KeyguardPatternView f$0;
    public /* synthetic */ Runnable f$1;

    @Override // java.lang.Runnable
    public final void run() {
        KeyguardPatternView keyguardPatternView = this.f$0;
        Runnable runnable = this.f$1;
        int i = KeyguardPatternView.$r8$clinit;
        keyguardPatternView.enableClipping(true);
        if (runnable != null) {
            runnable.run();
        }
    }
}
