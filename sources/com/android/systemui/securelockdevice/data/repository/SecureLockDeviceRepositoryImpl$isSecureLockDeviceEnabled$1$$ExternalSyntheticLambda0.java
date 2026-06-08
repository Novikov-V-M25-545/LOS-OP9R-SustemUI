package com.android.systemui.securelockdevice.data.repository;

import android.util.Log;
import com.android.settingslib.mobile.MobileStatusTracker$MobileTelephonyCallback$$ExternalSyntheticOutline0;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.channels.ChannelResult;
import kotlinx.coroutines.channels.ProducerCoroutine;
import kotlinx.coroutines.channels.ProducerScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class SecureLockDeviceRepositoryImpl$isSecureLockDeviceEnabled$1$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ ProducerScope f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ProducerScope producerScope = this.f$0;
        Boolean bool = (Boolean) obj;
        MobileStatusTracker$MobileTelephonyCallback$$ExternalSyntheticOutline0.m("isSecureLockDeviceEnabled updated: ", "SecureLockDeviceRepositoryImpl", bool.booleanValue());
        Object objMo2676trySendJP2dKIU = ((ProducerCoroutine) producerScope)._channel.mo2676trySendJP2dKIU(bool);
        if (objMo2676trySendJP2dKIU instanceof ChannelResult.Failed) {
            Log.e("SecureLockDeviceRepositoryImpl", "Failed to send Error sending isSecureLockDeviceEnabled state - downstream canceled or failed.", ChannelResult.m2678exceptionOrNullimpl(objMo2676trySendJP2dKIU));
        }
        return Unit.INSTANCE;
    }
}
