package com.android.systemui.statusbar.pipeline.mobile.data.repository.prod;

import android.telephony.TelephonyCallback;
import java.lang.invoke.VarHandle;
import java.time.Duration;
import kotlinx.coroutines.channels.ProducerCoroutine;
import kotlinx.coroutines.channels.ProducerScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MobileConnectionsRepositoryKairosImpl$telephonyManagerState$1$1$callback$1 extends TelephonyCallback implements TelephonyCallback.ActiveDataSubscriptionIdListener, TelephonyCallback.EmergencyCallbackModeListener {
    public final /* synthetic */ ProducerScope $$this$callbackFlow;

    public MobileConnectionsRepositoryKairosImpl$telephonyManagerState$1$1$callback$1(ProducerScope producerScope) {
        this.$$this$callbackFlow = producerScope;
    }

    @Override // android.telephony.TelephonyCallback.ActiveDataSubscriptionIdListener
    public final void onActiveDataSubscriptionIdChanged(int i) {
        if (i == -1) {
            ((ProducerCoroutine) this.$$this$callbackFlow).mo2676trySendJP2dKIU(new MobileConnectionsRepositoryKairosImpl$telephonyManagerState$1$1$callback$1$$ExternalSyntheticLambda3());
        } else {
            ProducerScope producerScope = this.$$this$callbackFlow;
            MobileConnectionsRepositoryKairosImpl$telephonyManagerState$1$1$callback$1$$ExternalSyntheticLambda0 mobileConnectionsRepositoryKairosImpl$telephonyManagerState$1$1$callback$1$$ExternalSyntheticLambda0 = new MobileConnectionsRepositoryKairosImpl$telephonyManagerState$1$1$callback$1$$ExternalSyntheticLambda0(2);
            mobileConnectionsRepositoryKairosImpl$telephonyManagerState$1$1$callback$1$$ExternalSyntheticLambda0.f$0 = i;
            VarHandle.storeStoreFence();
            ((ProducerCoroutine) producerScope).mo2676trySendJP2dKIU(mobileConnectionsRepositoryKairosImpl$telephonyManagerState$1$1$callback$1$$ExternalSyntheticLambda0);
        }
    }

    public final void onCallbackModeStarted(int i, Duration duration, int i2) {
        ProducerScope producerScope = this.$$this$callbackFlow;
        MobileConnectionsRepositoryKairosImpl$telephonyManagerState$1$1$callback$1$$ExternalSyntheticLambda0 mobileConnectionsRepositoryKairosImpl$telephonyManagerState$1$1$callback$1$$ExternalSyntheticLambda0 = new MobileConnectionsRepositoryKairosImpl$telephonyManagerState$1$1$callback$1$$ExternalSyntheticLambda0(1);
        mobileConnectionsRepositoryKairosImpl$telephonyManagerState$1$1$callback$1$$ExternalSyntheticLambda0.f$0 = i;
        VarHandle.storeStoreFence();
        ((ProducerCoroutine) producerScope).mo2676trySendJP2dKIU(mobileConnectionsRepositoryKairosImpl$telephonyManagerState$1$1$callback$1$$ExternalSyntheticLambda0);
    }

    public final void onCallbackModeStopped(int i, int i2, int i3) {
        ProducerScope producerScope = this.$$this$callbackFlow;
        MobileConnectionsRepositoryKairosImpl$telephonyManagerState$1$1$callback$1$$ExternalSyntheticLambda0 mobileConnectionsRepositoryKairosImpl$telephonyManagerState$1$1$callback$1$$ExternalSyntheticLambda0 = new MobileConnectionsRepositoryKairosImpl$telephonyManagerState$1$1$callback$1$$ExternalSyntheticLambda0(0);
        mobileConnectionsRepositoryKairosImpl$telephonyManagerState$1$1$callback$1$$ExternalSyntheticLambda0.f$0 = i;
        VarHandle.storeStoreFence();
        ((ProducerCoroutine) producerScope).mo2676trySendJP2dKIU(mobileConnectionsRepositoryKairosImpl$telephonyManagerState$1$1$callback$1$$ExternalSyntheticLambda0);
    }

    public final void onCallbackModeRestarted(int i, Duration duration, int i2) {
    }
}
