package com.android.keyguard;

import com.android.keyguard.CarrierTextManager;
import com.android.systemui.util.ViewController;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class CarrierTextController extends ViewController {
    public AnonymousClass1 mCarrierTextCallback;
    public CarrierTextManager mCarrierTextManager;
    public KeyguardUpdateMonitor mKeyguardUpdateMonitor;

    /* JADX INFO: renamed from: com.android.keyguard.CarrierTextController$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements CarrierTextManager.CarrierTextCallback {
        public /* synthetic */ CarrierTextController this$0;

        @Override // com.android.keyguard.CarrierTextManager.CarrierTextCallback
        public final void finishedWakingUp() {
            ((CarrierText) this.this$0.mView).setSelected(true);
        }

        @Override // com.android.keyguard.CarrierTextManager.CarrierTextCallback
        public final void startedGoingToSleep() {
            ((CarrierText) this.this$0.mView).setSelected(false);
        }

        @Override // com.android.keyguard.CarrierTextManager.CarrierTextCallback
        public final void updateCarrierInfo(CarrierTextManager.CarrierTextCallbackInfo carrierTextCallbackInfo) {
            ((CarrierText) this.this$0.mView).setText(carrierTextCallbackInfo.carrierText);
        }
    }

    @Override // com.android.systemui.util.ViewController
    public final void onInit() {
        ((CarrierText) this.mView).setSelected(this.mKeyguardUpdateMonitor.mDeviceInteractive);
    }

    @Override // com.android.systemui.util.ViewController
    public final void onViewAttached() {
        this.mCarrierTextManager.setListening(this.mCarrierTextCallback);
    }

    @Override // com.android.systemui.util.ViewController
    public final void onViewDetached() {
        this.mCarrierTextManager.setListening(null);
    }
}
