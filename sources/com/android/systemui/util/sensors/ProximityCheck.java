package com.android.systemui.util.sensors;

import com.android.systemui.util.concurrency.DelayableExecutor;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ProximityCheck implements Runnable {
    public List mCallbacks;
    public DelayableExecutor mDelayableExecutor;
    public ProximityCheck$$ExternalSyntheticLambda1 mListener;
    public AtomicBoolean mRegistered;
    public ProximitySensor mSensor;

    @Override // java.lang.Runnable
    public final void run() {
        this.mSensor.unregister(this.mListener);
        this.mRegistered.set(false);
        List list = this.mCallbacks;
        this.mCallbacks = new ArrayList();
        this.mSensor.unregister(this.mListener);
        this.mRegistered.set(false);
        ProximityCheck$$ExternalSyntheticLambda0 proximityCheck$$ExternalSyntheticLambda0 = new ProximityCheck$$ExternalSyntheticLambda0();
        proximityCheck$$ExternalSyntheticLambda0.f$0 = null;
        VarHandle.storeStoreFence();
        ((ArrayList) list).forEach(proximityCheck$$ExternalSyntheticLambda0);
    }
}
