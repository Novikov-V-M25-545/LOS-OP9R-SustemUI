package com.android.systemui.keyguard.data.repository;

import com.android.systemui.biometrics.AuthController;
import kotlinx.coroutines.channels.ProducerScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class KeyguardRepositoryImpl$fingerprintSensorLocation$1$callback$1 implements AuthController.Callback {
    public /* synthetic */ ProducerScope $$this$conflatedCallbackFlow;
    public /* synthetic */ KeyguardRepositoryImpl this$0;

    @Override // com.android.systemui.biometrics.AuthController.Callback
    public final void onFingerprintLocationChanged() {
        KeyguardRepositoryImpl$fingerprintSensorLocation$1.invokeSuspend$sendFpLocation(this.$$this$conflatedCallbackFlow, this.this$0);
    }
}
