package com.android.systemui.statusbar.policy.vpn.domain.interactor;

import com.android.systemui.statusbar.policy.vpn.data.repository.impl.VpnRepositoryImpl;
import kotlinx.coroutines.flow.ReadonlyStateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class VpnInteractor {
    public final ReadonlyStateFlow vpnState;

    public VpnInteractor(VpnRepositoryImpl vpnRepositoryImpl) {
        this.vpnState = vpnRepositoryImpl.vpnState;
    }
}
