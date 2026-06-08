package com.android.systemui.dreams;

import androidx.lifecycle.Lifecycle;
import com.android.systemui.dreams.DreamOverlayService;
import com.android.systemui.power.domain.interactor.PowerInteractor;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class DreamOverlayService$$ExternalSyntheticLambda4 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ DreamOverlayService$$ExternalSyntheticLambda4(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                boolean z = DreamOverlayService.DEBUG;
                ((DreamOverlayService) obj).mLifecycleRegistry.setCurrentState(Lifecycle.State.CREATED);
                break;
            case 1:
                DreamOverlayService dreamOverlayService = (DreamOverlayService) obj;
                boolean z2 = DreamOverlayService.DEBUG;
                dreamOverlayService.mLifecycleRegistry.setCurrentState(Lifecycle.State.DESTROYED);
                dreamOverlayService.mDestroyed = true;
                dreamOverlayService.mResetHandler.reset(new DreamOverlayService$$ExternalSyntheticLambda5(), "destroying");
                break;
            case 2:
                ((DreamOverlayService) obj).requestExit();
                break;
            default:
                PowerInteractor powerInteractor = ((DreamOverlayService.AnonymousClass2) obj).this$0.mPowerInteractor;
                if (powerInteractor.statusBarStateController.isDreaming()) {
                    powerInteractor.repository.wakeUp(16, "pickupGesture");
                }
                break;
        }
    }
}
