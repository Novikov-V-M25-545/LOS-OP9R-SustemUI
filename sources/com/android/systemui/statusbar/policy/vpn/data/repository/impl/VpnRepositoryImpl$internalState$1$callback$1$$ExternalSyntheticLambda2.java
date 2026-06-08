package com.android.systemui.statusbar.policy.vpn.data.repository.impl;

import android.net.Network;
import com.android.systemui.statusbar.policy.vpn.data.repository.impl.VpnRepositoryImpl;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class VpnRepositoryImpl$internalState$1$callback$1$$ExternalSyntheticLambda2 implements Function1 {
    public /* synthetic */ Network f$0;
    public /* synthetic */ VpnRepositoryImpl f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Network network = this.f$0;
        VpnRepositoryImpl vpnRepositoryImpl = this.f$1;
        LinkedHashMap linkedHashMap = new LinkedHashMap(((VpnRepositoryImpl.VpnInternalState) obj).networkProperties);
        linkedHashMap.remove(network);
        Map mapOptimizeReadOnlyMap = MapsKt.optimizeReadOnlyMap(linkedHashMap);
        return new VpnRepositoryImpl.VpnInternalState(mapOptimizeReadOnlyMap, VpnRepositoryImpl.access$computeVpnState(vpnRepositoryImpl, mapOptimizeReadOnlyMap));
    }
}
