package com.android.systemui.charging;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class WiredChargingRippleController$startRipple$1$onViewAttachedToWindow$1 implements Runnable {
    public /* synthetic */ WiredChargingRippleController this$0;

    @Override // java.lang.Runnable
    public final void run() {
        WiredChargingRippleController wiredChargingRippleController = this.this$0;
        wiredChargingRippleController.windowManager.removeView(wiredChargingRippleController.rippleView);
    }
}
