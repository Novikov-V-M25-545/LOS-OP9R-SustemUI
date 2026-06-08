package com.android.systemui.ambient.touch.scrim;

import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import java.lang.invoke.VarHandle;
import java.util.HashSet;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ScrimManager {
    public BouncerScrimController mBouncerScrimController;
    public BouncerlessScrimController mBouncerlessScrimController;
    public HashSet mCallbacks;
    public ScrimController mCurrentController;
    public Executor mExecutor;
    public AnonymousClass1 mKeyguardStateCallback;
    public KeyguardStateController mKeyguardStateController;
    public int mTouchSurface;

    /* JADX INFO: renamed from: com.android.systemui.ambient.touch.scrim.ScrimManager$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements KeyguardStateController.Callback {
        public /* synthetic */ ScrimManager this$0;

        @Override // com.android.systemui.statusbar.policy.KeyguardStateController.Callback
        public final void onKeyguardShowingChanged() {
            Executor executor = this.this$0.mExecutor;
            ScrimManager$1$$ExternalSyntheticLambda0 scrimManager$1$$ExternalSyntheticLambda0 = new ScrimManager$1$$ExternalSyntheticLambda0();
            scrimManager$1$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            executor.execute(scrimManager$1$$ExternalSyntheticLambda0);
        }
    }

    public final void updateController() {
        ScrimController scrimController = this.mCurrentController;
        ScrimController scrimController2 = (this.mTouchSurface == 0 || ((KeyguardStateControllerImpl) this.mKeyguardStateController).mCanDismissLockScreen) ? this.mBouncerlessScrimController : this.mBouncerScrimController;
        this.mCurrentController = scrimController2;
        if (scrimController == scrimController2) {
            return;
        }
        HashSet hashSet = this.mCallbacks;
        ScrimManager$$ExternalSyntheticLambda1 scrimManager$$ExternalSyntheticLambda1 = new ScrimManager$$ExternalSyntheticLambda1();
        scrimManager$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        hashSet.forEach(scrimManager$$ExternalSyntheticLambda1);
    }
}
