package com.android.wm.shell.keyguard;

import com.android.systemui.keyguard.KeyguardService;
import com.android.wm.shell.keyguard.KeyguardTransitionHandler;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class KeyguardTransitionHandler$KeyguardTransitionsImpl$$ExternalSyntheticLambda1 implements Runnable {
    public /* synthetic */ KeyguardTransitionHandler.KeyguardTransitionsImpl f$0;
    public /* synthetic */ KeyguardService.AnonymousClass1 f$1;
    public /* synthetic */ KeyguardService.AnonymousClass1 f$2;
    public /* synthetic */ KeyguardService.AnonymousClass1 f$3;
    public /* synthetic */ KeyguardService.AnonymousClass1 f$4;
    public /* synthetic */ KeyguardService.AnonymousClass1 f$5;

    @Override // java.lang.Runnable
    public final void run() {
        KeyguardTransitionHandler.KeyguardTransitionsImpl keyguardTransitionsImpl = this.f$0;
        KeyguardService.AnonymousClass1 anonymousClass1 = this.f$1;
        KeyguardService.AnonymousClass1 anonymousClass12 = this.f$2;
        KeyguardService.AnonymousClass1 anonymousClass13 = this.f$3;
        KeyguardService.AnonymousClass1 anonymousClass14 = this.f$4;
        KeyguardService.AnonymousClass1 anonymousClass15 = this.f$5;
        KeyguardTransitionHandler keyguardTransitionHandler = keyguardTransitionsImpl.this$0;
        keyguardTransitionHandler.mExitTransition = anonymousClass1;
        keyguardTransitionHandler.mAppearTransition = anonymousClass12;
        keyguardTransitionHandler.mOccludeTransition = anonymousClass13;
        keyguardTransitionHandler.mOccludeByDreamTransition = anonymousClass14;
        keyguardTransitionHandler.mUnoccludeTransition = anonymousClass15;
    }
}
