package com.android.systemui.keyguard;

import android.content.IntentFilter;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class KeyguardSliceProvider$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ KeyguardSliceProvider f$0;
    public /* synthetic */ IntentFilter f$1;

    @Override // java.lang.Runnable
    public final void run() {
        KeyguardSliceProvider keyguardSliceProvider = this.f$0;
        IntentFilter intentFilter = this.f$1;
        Object obj = KeyguardSliceProvider.sInstanceLock;
        keyguardSliceProvider.getContext().registerReceiver(keyguardSliceProvider.mIntentReceiver, intentFilter, null, null);
    }
}
