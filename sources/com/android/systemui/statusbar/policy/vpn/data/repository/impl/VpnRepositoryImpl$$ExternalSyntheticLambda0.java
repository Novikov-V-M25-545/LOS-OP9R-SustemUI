package com.android.systemui.statusbar.policy.vpn.data.repository.impl;

import android.util.SparseArray;
import com.android.internal.net.VpnConfig;
import com.android.systemui.statusbar.policy.vpn.data.repository.impl.VpnRepositoryImpl;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class VpnRepositoryImpl$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ VpnRepositoryImpl$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        Object obj2 = this.f$0;
        switch (i) {
            case 0:
                return (VpnConfig) ((SparseArray) obj2).get(((Integer) obj).intValue());
            default:
                VpnRepositoryImpl.VpnInternalState vpnInternalState = (VpnRepositoryImpl.VpnInternalState) obj;
                return new VpnRepositoryImpl.VpnInternalState(vpnInternalState.networkProperties, VpnRepositoryImpl.access$computeVpnState((VpnRepositoryImpl) obj2, vpnInternalState.networkProperties));
        }
    }
}
