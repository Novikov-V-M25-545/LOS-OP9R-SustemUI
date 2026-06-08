package com.android.systemui.util.wakelock;

import android.os.Handler;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DelayedWakeLock implements WakeLock {
    public Handler mHandler;
    public WakeLock mInner;

    @Override // com.android.systemui.util.wakelock.WakeLock
    public final void acquire(String str) {
        this.mInner.acquire(str);
    }

    @Override // com.android.systemui.util.wakelock.WakeLock
    public final void release(String str) {
        Handler handler = this.mHandler;
        DelayedWakeLock$$ExternalSyntheticLambda0 delayedWakeLock$$ExternalSyntheticLambda0 = new DelayedWakeLock$$ExternalSyntheticLambda0();
        delayedWakeLock$$ExternalSyntheticLambda0.f$0 = this;
        delayedWakeLock$$ExternalSyntheticLambda0.f$1 = str;
        VarHandle.storeStoreFence();
        handler.postDelayed(delayedWakeLock$$ExternalSyntheticLambda0, 100L);
    }

    public final String toString() {
        return "[DelayedWakeLock] " + this.mInner;
    }

    @Override // com.android.systemui.util.wakelock.WakeLock
    public final WakeLock$$ExternalSyntheticLambda0 wrap(Runnable runnable) {
        acquire("wrap");
        WakeLock$$ExternalSyntheticLambda0 wakeLock$$ExternalSyntheticLambda0 = new WakeLock$$ExternalSyntheticLambda0();
        wakeLock$$ExternalSyntheticLambda0.f$0 = runnable;
        wakeLock$$ExternalSyntheticLambda0.f$1 = this;
        VarHandle.storeStoreFence();
        return wakeLock$$ExternalSyntheticLambda0;
    }
}
