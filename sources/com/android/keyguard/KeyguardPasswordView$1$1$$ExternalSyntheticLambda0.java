package com.android.keyguard;

import android.os.Trace;
import android.view.WindowInsetsAnimationController;
import com.android.keyguard.KeyguardPasswordView;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class KeyguardPasswordView$1$1$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ KeyguardPasswordView.AnonymousClass1.C00351 f$0;
    public /* synthetic */ WindowInsetsAnimationController f$1;
    public /* synthetic */ Runnable f$2;

    @Override // java.lang.Runnable
    public final void run() {
        KeyguardPasswordView.AnonymousClass1.C00351 c00351 = this.f$0;
        WindowInsetsAnimationController windowInsetsAnimationController = this.f$1;
        Runnable runnable = this.f$2;
        Trace.beginSection("KeyguardPasswordView#onAnimationEnd");
        windowInsetsAnimationController.finish(false);
        KeyguardPasswordView keyguardPasswordView = KeyguardPasswordView.AnonymousClass1.this.this$0;
        KeyguardPasswordViewController$$ExternalSyntheticLambda3 keyguardPasswordViewController$$ExternalSyntheticLambda3 = keyguardPasswordView.mOnFinishImeAnimationRunnable;
        if (keyguardPasswordViewController$$ExternalSyntheticLambda3 != null) {
            keyguardPasswordViewController$$ExternalSyntheticLambda3.run();
            keyguardPasswordView.mOnFinishImeAnimationRunnable = null;
        }
        runnable.run();
        KeyguardPasswordView.AnonymousClass1.this.this$0.mDisappearAnimationListener = null;
        Trace.endSection();
    }
}
