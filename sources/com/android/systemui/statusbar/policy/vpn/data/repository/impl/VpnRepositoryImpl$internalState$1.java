package com.android.systemui.statusbar.policy.vpn.data.repository.impl;

import android.net.ConnectivityManager;
import android.net.LinkProperties;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkRequest;
import android.util.Log;
import androidx.compose.foundation.text.input.internal.AndroidLegacyPlatformTextInputServiceAdapter$startInput$2$1$1$$ExternalSyntheticOutline0;
import com.android.systemui.kairos.BuildScopeKt;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.channels.ChannelResult;
import kotlinx.coroutines.channels.ProducerCoroutine;
import kotlinx.coroutines.channels.ProducerScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class VpnRepositoryImpl$internalState$1 extends SuspendLambda implements Function2 {
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ VpnRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VpnRepositoryImpl$internalState$1(VpnRepositoryImpl vpnRepositoryImpl, Continuation continuation) {
        super(2, continuation);
        this.this$0 = vpnRepositoryImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        VpnRepositoryImpl$internalState$1 vpnRepositoryImpl$internalState$1 = new VpnRepositoryImpl$internalState$1(this.this$0, continuation);
        vpnRepositoryImpl$internalState$1.L$0 = obj;
        return vpnRepositoryImpl$internalState$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ((VpnRepositoryImpl$internalState$1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        return CoroutineSingletons.COROUTINE_SUSPENDED;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2, types: [android.net.ConnectivityManager$NetworkCallback, com.android.systemui.statusbar.policy.vpn.data.repository.impl.VpnRepositoryImpl$internalState$1$callback$1] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        final ProducerScope producerScope = (ProducerScope) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            throw AndroidLegacyPlatformTextInputServiceAdapter$startInput$2$1$1$$ExternalSyntheticOutline0.m(obj);
        }
        ResultKt.throwOnFailure(obj);
        NetworkRequest networkRequestBuild = new NetworkRequest.Builder().clearCapabilities().addTransportType(4).build();
        final VpnRepositoryImpl vpnRepositoryImpl = this.this$0;
        ?? r2 = new ConnectivityManager.NetworkCallback() { // from class: com.android.systemui.statusbar.policy.vpn.data.repository.impl.VpnRepositoryImpl$internalState$1$callback$1
            @Override // android.net.ConnectivityManager.NetworkCallback
            public final void onAvailable(Network network) {
                ProducerScope producerScope2 = producerScope;
                VpnRepositoryImpl vpnRepositoryImpl2 = vpnRepositoryImpl;
                VpnRepositoryImpl$$ExternalSyntheticLambda0 vpnRepositoryImpl$$ExternalSyntheticLambda0 = new VpnRepositoryImpl$$ExternalSyntheticLambda0(1);
                vpnRepositoryImpl$$ExternalSyntheticLambda0.f$0 = vpnRepositoryImpl2;
                VarHandle.storeStoreFence();
                Object objMo2676trySendJP2dKIU = ((ProducerCoroutine) producerScope2)._channel.mo2676trySendJP2dKIU(vpnRepositoryImpl$$ExternalSyntheticLambda0);
                if (objMo2676trySendJP2dKIU instanceof ChannelResult.Failed) {
                    Log.e("VpnRepository", "Failed to send onAvailable - downstream canceled or failed.", ChannelResult.m2678exceptionOrNullimpl(objMo2676trySendJP2dKIU));
                }
            }

            @Override // android.net.ConnectivityManager.NetworkCallback
            public final void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
                boolean zHasCapability = networkCapabilities.hasCapability(16);
                ProducerScope producerScope2 = producerScope;
                VpnRepositoryImpl vpnRepositoryImpl2 = vpnRepositoryImpl;
                VpnRepositoryImpl$internalState$1$callback$1$$ExternalSyntheticLambda3 vpnRepositoryImpl$internalState$1$callback$1$$ExternalSyntheticLambda3 = new VpnRepositoryImpl$internalState$1$callback$1$$ExternalSyntheticLambda3();
                vpnRepositoryImpl$internalState$1$callback$1$$ExternalSyntheticLambda3.f$0 = network;
                vpnRepositoryImpl$internalState$1$callback$1$$ExternalSyntheticLambda3.f$1 = zHasCapability;
                vpnRepositoryImpl$internalState$1$callback$1$$ExternalSyntheticLambda3.f$2 = vpnRepositoryImpl2;
                VarHandle.storeStoreFence();
                Object objMo2676trySendJP2dKIU = ((ProducerCoroutine) producerScope2)._channel.mo2676trySendJP2dKIU(vpnRepositoryImpl$internalState$1$callback$1$$ExternalSyntheticLambda3);
                if (objMo2676trySendJP2dKIU instanceof ChannelResult.Failed) {
                    Log.e("VpnRepository", "Failed to send onCapabilitiesChanged - downstream canceled or failed.", ChannelResult.m2678exceptionOrNullimpl(objMo2676trySendJP2dKIU));
                }
            }

            @Override // android.net.ConnectivityManager.NetworkCallback
            public final void onLinkPropertiesChanged(Network network, LinkProperties linkProperties) {
                String interfaceName = linkProperties.getInterfaceName();
                ProducerScope producerScope2 = producerScope;
                VpnRepositoryImpl vpnRepositoryImpl2 = vpnRepositoryImpl;
                VpnRepositoryImpl$internalState$1$callback$1$$ExternalSyntheticLambda1 vpnRepositoryImpl$internalState$1$callback$1$$ExternalSyntheticLambda1 = new VpnRepositoryImpl$internalState$1$callback$1$$ExternalSyntheticLambda1();
                vpnRepositoryImpl$internalState$1$callback$1$$ExternalSyntheticLambda1.f$0 = network;
                vpnRepositoryImpl$internalState$1$callback$1$$ExternalSyntheticLambda1.f$1 = interfaceName;
                vpnRepositoryImpl$internalState$1$callback$1$$ExternalSyntheticLambda1.f$2 = vpnRepositoryImpl2;
                VarHandle.storeStoreFence();
                Object objMo2676trySendJP2dKIU = ((ProducerCoroutine) producerScope2)._channel.mo2676trySendJP2dKIU(vpnRepositoryImpl$internalState$1$callback$1$$ExternalSyntheticLambda1);
                if (objMo2676trySendJP2dKIU instanceof ChannelResult.Failed) {
                    Log.e("VpnRepository", "Failed to send onLinkPropertiesChanged - downstream canceled or failed.", ChannelResult.m2678exceptionOrNullimpl(objMo2676trySendJP2dKIU));
                }
            }

            @Override // android.net.ConnectivityManager.NetworkCallback
            public final void onLost(Network network) {
                ProducerScope producerScope2 = producerScope;
                VpnRepositoryImpl vpnRepositoryImpl2 = vpnRepositoryImpl;
                VpnRepositoryImpl$internalState$1$callback$1$$ExternalSyntheticLambda2 vpnRepositoryImpl$internalState$1$callback$1$$ExternalSyntheticLambda2 = new VpnRepositoryImpl$internalState$1$callback$1$$ExternalSyntheticLambda2();
                vpnRepositoryImpl$internalState$1$callback$1$$ExternalSyntheticLambda2.f$0 = network;
                vpnRepositoryImpl$internalState$1$callback$1$$ExternalSyntheticLambda2.f$1 = vpnRepositoryImpl2;
                VarHandle.storeStoreFence();
                Object objMo2676trySendJP2dKIU = ((ProducerCoroutine) producerScope2)._channel.mo2676trySendJP2dKIU(vpnRepositoryImpl$internalState$1$callback$1$$ExternalSyntheticLambda2);
                if (objMo2676trySendJP2dKIU instanceof ChannelResult.Failed) {
                    Log.e("VpnRepository", "Failed to send onLost - downstream canceled or failed.", ChannelResult.m2678exceptionOrNullimpl(objMo2676trySendJP2dKIU));
                }
            }
        };
        this.this$0.connectivityManager.registerNetworkCallback(networkRequestBuild, (ConnectivityManager.NetworkCallback) r2);
        VpnRepositoryImpl vpnRepositoryImpl2 = this.this$0;
        VpnRepositoryImpl$internalState$1$$ExternalSyntheticLambda0 vpnRepositoryImpl$internalState$1$$ExternalSyntheticLambda0 = new VpnRepositoryImpl$internalState$1$$ExternalSyntheticLambda0();
        vpnRepositoryImpl$internalState$1$$ExternalSyntheticLambda0.f$0 = vpnRepositoryImpl2;
        vpnRepositoryImpl$internalState$1$$ExternalSyntheticLambda0.f$1 = r2;
        VarHandle.storeStoreFence();
        this.L$0 = null;
        this.L$1 = null;
        this.L$2 = null;
        this.label = 1;
        BuildScopeKt.awaitClose(vpnRepositoryImpl$internalState$1$$ExternalSyntheticLambda0, this);
        return coroutineSingletons;
    }
}
