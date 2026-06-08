package com.android.systemui.util.wakelock;

import android.os.PowerManager;
import android.util.Log;
import androidx.appcompat.view.menu.SubMenuBuilder$$ExternalSyntheticOutline0;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import java.lang.invoke.VarHandle;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ClientTrackingWakeLock implements WakeLock {
    public ConcurrentHashMap activeClients;
    public WakeLockLogger logger;
    public long maxTimeout;
    public PowerManager.WakeLock pmWakeLock;

    @Override // com.android.systemui.util.wakelock.WakeLock
    public final void acquire(String str) {
        int iIncrementAndGet = ((AtomicInteger) this.activeClients.computeIfAbsent(str, ClientTrackingWakeLock$acquire$count$1.INSTANCE)).incrementAndGet();
        WakeLockLogger wakeLockLogger = this.logger;
        if (wakeLockLogger != null) {
            PowerManager.WakeLock wakeLock = this.pmWakeLock;
            LogBuffer logBuffer = wakeLockLogger.buffer;
            LogMessage logMessageObtain = logBuffer.obtain("WakeLock", LogLevel.DEBUG, new WakeLockLogger$$ExternalSyntheticLambda0(0), null);
            LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
            logMessageImpl.str1 = wakeLock.getTag();
            logMessageImpl.str2 = str;
            logMessageImpl.int1 = iIncrementAndGet;
            logBuffer.commit(logMessageObtain);
        }
        long j = this.maxTimeout;
        if (j == -1) {
            this.pmWakeLock.acquire();
        } else {
            this.pmWakeLock.acquire(j);
        }
    }

    @Override // com.android.systemui.util.wakelock.WakeLock
    public final void release(String str) {
        AtomicInteger atomicInteger = (AtomicInteger) this.activeClients.get(str);
        int iDecrementAndGet = atomicInteger != null ? atomicInteger.decrementAndGet() : -1;
        if (iDecrementAndGet < 0) {
            Log.wtf("WakeLock", "Releasing WakeLock with invalid reason: " + str);
            AtomicInteger atomicInteger2 = (AtomicInteger) this.activeClients.get(str);
            if (atomicInteger2 != null) {
                atomicInteger2.incrementAndGet();
                return;
            }
            return;
        }
        WakeLockLogger wakeLockLogger = this.logger;
        if (wakeLockLogger != null) {
            PowerManager.WakeLock wakeLock = this.pmWakeLock;
            LogBuffer logBuffer = wakeLockLogger.buffer;
            LogMessage logMessageObtain = logBuffer.obtain("WakeLock", LogLevel.DEBUG, new WakeLockLogger$$ExternalSyntheticLambda0(1), null);
            LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
            logMessageImpl.str1 = wakeLock.getTag();
            logMessageImpl.str2 = str;
            logMessageImpl.int1 = iDecrementAndGet;
            logBuffer.commit(logMessageObtain);
        }
        this.pmWakeLock.release();
    }

    public final String toString() {
        return SubMenuBuilder$$ExternalSyntheticOutline0.m(this.activeClients.reduceValuesToInt(Long.MAX_VALUE, ClientTrackingWakeLock$activeClients$1.INSTANCE, 0, ClientTrackingWakeLock$activeClients$2.INSTANCE), "active clients=");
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
