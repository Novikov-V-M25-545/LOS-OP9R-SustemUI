package com.android.systemui.statusbar.policy.domain.interactor;

import com.android.systemui.statusbar.policy.SensitiveNotificationProtectionControllerImpl;
import kotlinx.coroutines.channels.ProducerCoroutine;
import kotlinx.coroutines.channels.ProducerScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class SensitiveNotificationProtectionInteractor$isSensitiveStateActive$1$listener$1 implements Runnable {
    public /* synthetic */ ProducerScope $$this$conflatedCallbackFlow;
    public /* synthetic */ SensitiveNotificationProtectionInteractor this$0;

    @Override // java.lang.Runnable
    public final void run() {
        ((ProducerCoroutine) this.$$this$conflatedCallbackFlow).mo2676trySendJP2dKIU(Boolean.valueOf(((SensitiveNotificationProtectionControllerImpl) this.this$0.controller).isSensitiveStateActive()));
    }
}
