package com.android.systemui.keyguard;

import android.media.MediaMetadata;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class KeyguardSliceProvider$$ExternalSyntheticLambda3 implements Runnable {
    public /* synthetic */ KeyguardSliceProvider f$0;
    public /* synthetic */ MediaMetadata f$1;
    public /* synthetic */ int f$2;

    @Override // java.lang.Runnable
    public final void run() {
        KeyguardSliceProvider keyguardSliceProvider = this.f$0;
        MediaMetadata mediaMetadata = this.f$1;
        int i = this.f$2;
        Object obj = KeyguardSliceProvider.sInstanceLock;
        synchronized (keyguardSliceProvider) {
            keyguardSliceProvider.updateMediaStateLocked(mediaMetadata, i);
            keyguardSliceProvider.mMediaWakeLock.setAcquired(false);
        }
    }
}
