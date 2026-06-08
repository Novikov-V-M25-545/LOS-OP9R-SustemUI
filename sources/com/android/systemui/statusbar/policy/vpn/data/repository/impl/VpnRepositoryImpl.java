package com.android.systemui.statusbar.policy.vpn.data.repository.impl;

import android.content.pm.PackageManager;
import android.net.ConnectivityManager;
import android.net.VpnManager;
import android.os.UserManager;
import com.android.internal.net.VpnConfig;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.statusbar.policy.vpn.shared.model.VpnState;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.Map;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SharingStarted;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class VpnRepositoryImpl {
    public final ConnectivityManager connectivityManager;
    public final ReadonlyStateFlow internalState;
    public final PackageManager packageManager;
    public final UserManager userManager;
    public final UserTracker userTracker;
    public final VpnManager vpnManager;
    public final ReadonlyStateFlow vpnState;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class NetworkProperties {
        public final String interfaceName;
        public final boolean isValidated;

        public /* synthetic */ NetworkProperties(int i, String str, boolean z) {
            this((i & 1) != 0 ? null : str, (i & 2) != 0 ? false : z);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof NetworkProperties)) {
                return false;
            }
            NetworkProperties networkProperties = (NetworkProperties) obj;
            return Intrinsics.areEqual(this.interfaceName, networkProperties.interfaceName) && this.isValidated == networkProperties.isValidated;
        }

        public final int hashCode() {
            String str = this.interfaceName;
            return Boolean.hashCode(this.isValidated) + ((str == null ? 0 : str.hashCode()) * 31);
        }

        public final String toString() {
            return "NetworkProperties(interfaceName=" + this.interfaceName + ", isValidated=" + this.isValidated + ")";
        }

        public NetworkProperties(String str, boolean z) {
            this.interfaceName = str;
            this.isValidated = z;
        }
    }

    public VpnRepositoryImpl(CoroutineScope coroutineScope, CoroutineDispatcher coroutineDispatcher, ConnectivityManager connectivityManager, UserManager userManager, UserTracker userTracker, VpnManager vpnManager, PackageManager packageManager) {
        this.connectivityManager = connectivityManager;
        this.userManager = userManager;
        this.userTracker = userTracker;
        this.vpnManager = vpnManager;
        this.packageManager = packageManager;
        ReadonlyStateFlow readonlyStateFlowStateIn = FlowKt.stateIn(FlowKt.flowOn(FlowKt.runningFold(FlowConflatedKt.conflatedCallbackFlow(new VpnRepositoryImpl$internalState$1(this, null)), new VpnInternalState(), new VpnRepositoryImpl$internalState$2(3, null)), coroutineDispatcher), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), new VpnInternalState());
        this.internalState = readonlyStateFlowStateIn;
        VpnRepositoryImpl$special$$inlined$map$1 vpnRepositoryImpl$special$$inlined$map$1 = new VpnRepositoryImpl$special$$inlined$map$1();
        vpnRepositoryImpl$special$$inlined$map$1.$this_unsafeTransform$inlined = readonlyStateFlowStateIn;
        VarHandle.storeStoreFence();
        this.vpnState = FlowKt.stateIn(FlowKt.distinctUntilChanged(vpnRepositoryImpl$special$$inlined$map$1), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), new VpnState(false, false, false));
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x008b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final com.android.systemui.statusbar.policy.vpn.shared.model.VpnState access$computeVpnState(com.android.systemui.statusbar.policy.vpn.data.repository.impl.VpnRepositoryImpl r9, java.util.Map r10) {
        /*
            Method dump skipped, instruction units count: 223
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.policy.vpn.data.repository.impl.VpnRepositoryImpl.access$computeVpnState(com.android.systemui.statusbar.policy.vpn.data.repository.impl.VpnRepositoryImpl, java.util.Map):com.android.systemui.statusbar.policy.vpn.shared.model.VpnState");
    }

    public static boolean getValidationStatus(VpnConfig vpnConfig, Map map) {
        Object next;
        Iterator it = map.values().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (Intrinsics.areEqual(((NetworkProperties) next).interfaceName, vpnConfig.interfaze)) {
                break;
            }
        }
        NetworkProperties networkProperties = (NetworkProperties) next;
        if (networkProperties != null) {
            return networkProperties.isValidated;
        }
        return true;
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class VpnInternalState {
        public final Map networkProperties;
        public final VpnState vpnState;

        public VpnInternalState(Map map, VpnState vpnState) {
            this.networkProperties = map;
            this.vpnState = vpnState;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof VpnInternalState)) {
                return false;
            }
            VpnInternalState vpnInternalState = (VpnInternalState) obj;
            return Intrinsics.areEqual(this.networkProperties, vpnInternalState.networkProperties) && Intrinsics.areEqual(this.vpnState, vpnInternalState.vpnState);
        }

        public final int hashCode() {
            return this.vpnState.hashCode() + (this.networkProperties.hashCode() * 31);
        }

        public final String toString() {
            return "VpnInternalState(networkProperties=" + this.networkProperties + ", vpnState=" + this.vpnState + ")";
        }

        public /* synthetic */ VpnInternalState() {
            this(MapsKt.emptyMap(), new VpnState(false, false, false));
        }
    }
}
