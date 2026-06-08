package com.android.systemui.util.wakelock;

import android.content.Context;
import android.os.PowerManager;
import java.lang.invoke.VarHandle;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public interface WakeLock {

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Builder {
        public Context mContext;
        public int mLevelsAndFlags;
        public WakeLockLogger mLogger;
        public long mMaxTimeout;
        public String mTag;

        public final WakeLock build() {
            Context context = this.mContext;
            WakeLockLogger wakeLockLogger = this.mLogger;
            String str = this.mTag;
            int i = this.mLevelsAndFlags;
            return WakeLock.wrap(WakeLock.createWakeLockInner(context, str, i), wakeLockLogger, this.mMaxTimeout);
        }
    }

    static PowerManager.WakeLock createWakeLockInner(Context context, String str, int i) {
        return ((PowerManager) context.getSystemService(PowerManager.class)).newWakeLock(i, str);
    }

    static WakeLock wrap(PowerManager.WakeLock wakeLock, WakeLockLogger wakeLockLogger, long j) {
        ClientTrackingWakeLock clientTrackingWakeLock = new ClientTrackingWakeLock();
        clientTrackingWakeLock.pmWakeLock = wakeLock;
        clientTrackingWakeLock.logger = wakeLockLogger;
        clientTrackingWakeLock.maxTimeout = j;
        clientTrackingWakeLock.activeClients = new ConcurrentHashMap();
        VarHandle.storeStoreFence();
        return clientTrackingWakeLock;
    }

    void acquire(String str);

    void release(String str);

    WakeLock$$ExternalSyntheticLambda0 wrap(Runnable runnable);
}
