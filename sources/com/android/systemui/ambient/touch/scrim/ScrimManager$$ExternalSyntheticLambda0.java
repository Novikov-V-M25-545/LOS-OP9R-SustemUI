package com.android.systemui.ambient.touch.scrim;

import com.android.systemui.ambient.touch.BouncerSwipeTouchHandler;
import com.android.systemui.ambient.touch.BouncerSwipeTouchHandler$scrimManagerCallback$1;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ScrimManager$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ScrimManager f$0;
    public /* synthetic */ BouncerSwipeTouchHandler$scrimManagerCallback$1 f$1;

    public /* synthetic */ ScrimManager$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                ScrimManager scrimManager = this.f$0;
                BouncerSwipeTouchHandler$scrimManagerCallback$1 bouncerSwipeTouchHandler$scrimManagerCallback$1 = this.f$1;
                if (scrimManager.mCallbacks.isEmpty()) {
                    ((KeyguardStateControllerImpl) scrimManager.mKeyguardStateController).addCallback(scrimManager.mKeyguardStateCallback);
                    scrimManager.updateController();
                }
                scrimManager.mCallbacks.add(bouncerSwipeTouchHandler$scrimManagerCallback$1);
                ScrimController scrimController = scrimManager.mCurrentController;
                BouncerSwipeTouchHandler bouncerSwipeTouchHandler = bouncerSwipeTouchHandler$scrimManagerCallback$1.this$0;
                ScrimController scrimController2 = bouncerSwipeTouchHandler.currentScrimController;
                if (scrimController2 != null) {
                    scrimController2.reset$1();
                }
                bouncerSwipeTouchHandler.currentScrimController = scrimController;
                break;
            default:
                ScrimManager scrimManager2 = this.f$0;
                scrimManager2.mCallbacks.remove(this.f$1);
                if (scrimManager2.mCallbacks.isEmpty()) {
                    ((KeyguardStateControllerImpl) scrimManager2.mKeyguardStateController).removeCallback(scrimManager2.mKeyguardStateCallback);
                    scrimManager2.mCurrentController = null;
                }
                break;
        }
    }
}
