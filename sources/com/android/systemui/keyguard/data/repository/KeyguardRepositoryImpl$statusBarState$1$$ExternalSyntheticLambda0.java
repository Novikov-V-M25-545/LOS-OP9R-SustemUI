package com.android.systemui.keyguard.data.repository;

import com.android.systemui.doze.DozeTransitionListener;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class KeyguardRepositoryImpl$statusBarState$1$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ KeyguardRepositoryImpl$statusBarState$1$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                ((StatusBarStateController) this.f$0).removeCallback((KeyguardRepositoryImpl$statusBarState$1$callback$1) this.f$1);
                break;
            case 1:
                KeyguardRepositoryImpl keyguardRepositoryImpl = (KeyguardRepositoryImpl) this.f$0;
                KeyguardRepositoryImpl$dozeTransitionModel$1$callback$1 keyguardRepositoryImpl$dozeTransitionModel$1$callback$1 = (KeyguardRepositoryImpl$dozeTransitionModel$1$callback$1) this.f$1;
                DozeTransitionListener dozeTransitionListener = keyguardRepositoryImpl.dozeTransitionListener;
                synchronized (dozeTransitionListener) {
                    dozeTransitionListener.callbacks.remove(keyguardRepositoryImpl$dozeTransitionModel$1$callback$1);
                    break;
                }
                break;
            case 2:
                KeyguardRepositoryImpl keyguardRepositoryImpl2 = (KeyguardRepositoryImpl) this.f$0;
                keyguardRepositoryImpl2.authController.removeCallback((KeyguardRepositoryImpl$fingerprintSensorLocation$1$callback$1) this.f$1);
                break;
            case 3:
                KeyguardRepositoryImpl keyguardRepositoryImpl3 = (KeyguardRepositoryImpl) this.f$0;
                keyguardRepositoryImpl3.dreamOverlayCallbackController.callbacks.remove((KeyguardRepositoryImpl$isDreamingWithOverlay$1$callback$1) this.f$1);
                break;
            default:
                KeyguardRepositoryImpl keyguardRepositoryImpl4 = (KeyguardRepositoryImpl) this.f$0;
                keyguardRepositoryImpl4.keyguardUpdateMonitor.removeCallback((KeyguardRepositoryImpl$isEncryptedOrLockdown$1$callback$1) this.f$1);
                break;
        }
        return Unit.INSTANCE;
    }
}
