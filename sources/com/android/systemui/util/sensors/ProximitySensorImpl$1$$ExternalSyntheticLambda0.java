package com.android.systemui.util.sensors;

import com.android.systemui.util.sensors.ProximitySensorImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ProximitySensorImpl$1$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ ProximitySensorImpl.AnonymousClass1 f$0;

    @Override // java.lang.Runnable
    public final void run() {
        ProximitySensorImpl proximitySensorImpl = this.f$0.this$0;
        proximitySensorImpl.mPrimaryThresholdSensor.pause();
        proximitySensorImpl.mSecondaryThresholdSensor.resume();
    }
}
