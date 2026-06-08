package com.android.keyguard;

import com.android.keyguard.CarrierTextManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class CarrierTextManager$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ CarrierTextManager.CarrierTextCallback f$0;
    public /* synthetic */ Object f$1;

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                this.f$0.updateCarrierInfo((CarrierTextManager.CarrierTextCallbackInfo) this.f$1);
                break;
            default:
                ((CarrierTextManager) this.f$1).handleSetListening(this.f$0);
                break;
        }
    }
}
