package com.android.wm.shell.splitscreen;

import android.animation.ValueAnimator;
import com.android.wm.shell.splitscreen.SplitScreenTransitions;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class SplitScreenTransitions$1$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ SplitScreenTransitions.AnonymousClass1 f$0;
    public /* synthetic */ ValueAnimator f$1;

    @Override // java.lang.Runnable
    public final void run() {
        SplitScreenTransitions.AnonymousClass1 anonymousClass1 = this.f$0;
        SplitScreenTransitions.this.mAnimations.remove(this.f$1);
        SplitScreenTransitions.this.onFinish(null);
    }
}
