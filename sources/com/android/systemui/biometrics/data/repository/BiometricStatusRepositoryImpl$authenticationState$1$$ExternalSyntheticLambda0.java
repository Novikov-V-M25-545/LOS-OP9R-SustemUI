package com.android.systemui.biometrics.data.repository;

import android.util.Log;
import com.android.systemui.biometrics.shared.model.AuthenticationState;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.channels.ChannelResult;
import kotlinx.coroutines.channels.ProducerCoroutine;
import kotlinx.coroutines.channels.ProducerScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class BiometricStatusRepositoryImpl$authenticationState$1$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ ProducerScope f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ProducerScope producerScope = this.f$0;
        AuthenticationState authenticationState = (AuthenticationState) obj;
        Log.d("BiometricStatusRepositoryImpl", "authenticationState updated: " + authenticationState);
        Object objMo2676trySendJP2dKIU = ((ProducerCoroutine) producerScope)._channel.mo2676trySendJP2dKIU(authenticationState);
        if (objMo2676trySendJP2dKIU instanceof ChannelResult.Failed) {
            Log.e("BiometricStatusRepositoryImpl", "Failed to send Error sending AuthenticationState state - downstream canceled or failed.", ChannelResult.m2678exceptionOrNullimpl(objMo2676trySendJP2dKIU));
        }
        return Unit.INSTANCE;
    }
}
