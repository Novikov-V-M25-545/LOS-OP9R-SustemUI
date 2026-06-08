package com.android.keyguard;

import com.android.keyguard.CarrierTextManager;
import com.android.systemui.keyguard.WakefulnessLifecycle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class CarrierTextManager$$ExternalSyntheticLambda7 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ CarrierTextManager$$ExternalSyntheticLambda7(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                CarrierTextManager carrierTextManager = (CarrierTextManager) obj;
                carrierTextManager.mKeyguardUpdateMonitor.registerCallback(carrierTextManager.mCallback);
                break;
            case 1:
                CarrierTextManager carrierTextManager2 = (CarrierTextManager) obj;
                carrierTextManager2.mWakefulnessLifecycle.addObserver(carrierTextManager2.mWakefulnessObserver);
                break;
            case 2:
                CarrierTextManager carrierTextManager3 = (CarrierTextManager) obj;
                WakefulnessLifecycle wakefulnessLifecycle = carrierTextManager3.mWakefulnessLifecycle;
                wakefulnessLifecycle.mObservers.remove(carrierTextManager3.mWakefulnessObserver);
                break;
            default:
                ((CarrierTextManager.CarrierTextCallback) obj).updateCarrierInfo(new CarrierTextManager.CarrierTextCallbackInfo("", null, false, false, null, false));
                break;
        }
    }
}
