package com.android.systemui.statusbar.policy.vpn.data.repository.impl;

import android.net.Network;
import com.android.systemui.statusbar.policy.vpn.data.repository.impl.VpnRepositoryImpl;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class VpnRepositoryImpl$internalState$1$callback$1$$ExternalSyntheticLambda1 implements Function1 {
    public /* synthetic */ Network f$0;
    public /* synthetic */ String f$1;
    public /* synthetic */ VpnRepositoryImpl f$2;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Network network = this.f$0;
        String str = this.f$1;
        VpnRepositoryImpl vpnRepositoryImpl = this.f$2;
        VpnRepositoryImpl.VpnInternalState vpnInternalState = (VpnRepositoryImpl.VpnInternalState) obj;
        VpnRepositoryImpl.NetworkProperties networkProperties = (VpnRepositoryImpl.NetworkProperties) vpnInternalState.networkProperties.get(network);
        Map mapPlus = MapsKt.plus(vpnInternalState.networkProperties, new Pair(network, networkProperties != null ? new VpnRepositoryImpl.NetworkProperties(str, networkProperties.isValidated) : new VpnRepositoryImpl.NetworkProperties(2, str, false)));
        return new VpnRepositoryImpl.VpnInternalState(mapPlus, VpnRepositoryImpl.access$computeVpnState(vpnRepositoryImpl, mapPlus));
    }
}
