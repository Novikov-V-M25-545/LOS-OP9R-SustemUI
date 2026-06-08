package com.android.systemui.statusbar.pipeline.wifi.data.repository.prod;

import android.content.Context;
import android.net.wifi.WifiManager;
import android.net.wifi.sharedconnectivity.app.HotspotNetwork;
import androidx.compose.animation.TransitionData$$ExternalSyntheticOutline0;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.table.DiffableExtensionsKt;
import com.android.systemui.log.table.TableLogBuffer;
import com.android.systemui.statusbar.connectivity.WifiPickerTrackerFactory;
import com.android.systemui.statusbar.pipeline.shared.data.model.DataActivityModel;
import com.android.systemui.statusbar.pipeline.shared.data.repository.ConnectivityRepositoryImpl;
import com.android.systemui.statusbar.pipeline.shared.ui.model.WifiToggleState;
import com.android.systemui.statusbar.pipeline.wifi.data.repository.RealWifiRepository;
import com.android.systemui.statusbar.pipeline.wifi.shared.model.WifiNetworkModel;
import com.android.systemui.user.data.repository.UserRepositoryImpl;
import com.android.systemui.user.data.repository.UserRepositoryImpl$special$$inlined$map$2;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import com.android.wifitrackerlib.HotspotNetworkEntry;
import com.android.wifitrackerlib.MergedCarrierEntry;
import com.android.wifitrackerlib.WifiEntry;
import com.android.wifitrackerlib.WifiPickerTracker;
import java.lang.invoke.VarHandle;
import java.util.List;
import java.util.concurrent.Executor;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.StandaloneCoroutine;
import kotlinx.coroutines.flow.CallbackFlowBuilder;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SafeFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StartedEagerly;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class WifiRepositoryImpl implements RealWifiRepository, LifecycleOwner {
    public StateFlowImpl _wifiToggleState;
    public CoroutineDispatcher bgDispatcher;
    public ConnectivityRepositoryImpl connectivityRepository;
    public WifiPickerTrackerInfo current;
    public LogBuffer inputLogger;
    public ReadonlyStateFlow isWifiDefault;
    public ReadonlyStateFlow isWifiEnabled;
    public LifecycleRegistry lifecycle;
    public Executor mainExecutor;
    public StandaloneCoroutine scanForWifiTimeoutJob;
    public CoroutineScope scope;
    public ReadonlyStateFlow secondaryNetworks;
    public WifiRepositoryImpl$special$$inlined$map$1 selectedUserContext;
    public ReadonlyStateFlow wifiActivity;
    public WifiManager wifiManager;
    public ReadonlyStateFlow wifiNetwork;
    public WifiPickerTracker wifiPickerTracker;
    public WifiPickerTrackerFactory wifiPickerTrackerFactory;
    public ReadonlyStateFlow wifiPickerTrackerInfo;
    public ReadonlyStateFlow wifiScanResults;
    public ReadonlyStateFlow wifiToggleState;
    public static final WifiNetworkModel.Inactive WIFI_NETWORK_DEFAULT = new WifiNetworkModel.Inactive(null);
    public static final DataActivityModel ACTIVITY_DEFAULT = new DataActivityModel(false, false);

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Factory {
        public final Context applicationContext;
        public final CoroutineDispatcher bgDispatcher;
        public final ConnectivityRepositoryImpl connectivityRepository;
        public final LogBuffer inputLogger;
        public final Executor mainExecutor;
        public final CoroutineScope scope;
        public final TableLogBuffer tableLogger;
        public final UserRepositoryImpl userRepository;
        public final WifiPickerTrackerFactory wifiPickerTrackerFactory;

        public Factory(Context context, UserRepositoryImpl userRepositoryImpl, ConnectivityRepositoryImpl connectivityRepositoryImpl, CoroutineScope coroutineScope, Executor executor, CoroutineDispatcher coroutineDispatcher, WifiPickerTrackerFactory wifiPickerTrackerFactory, LogBuffer logBuffer, TableLogBuffer tableLogBuffer) {
            this.applicationContext = context;
            this.userRepository = userRepositoryImpl;
            this.connectivityRepository = connectivityRepositoryImpl;
            this.scope = coroutineScope;
            this.mainExecutor = executor;
            this.bgDispatcher = coroutineDispatcher;
            this.wifiPickerTrackerFactory = wifiPickerTrackerFactory;
            this.inputLogger = logBuffer;
            this.tableLogger = tableLogBuffer;
        }

        public final WifiRepositoryImpl create(WifiManager wifiManager) {
            Context context = this.applicationContext;
            Executor executor = this.mainExecutor;
            WifiRepositoryImpl wifiRepositoryImpl = new WifiRepositoryImpl();
            wifiRepositoryImpl.connectivityRepository = this.connectivityRepository;
            CoroutineScope coroutineScope = this.scope;
            wifiRepositoryImpl.scope = coroutineScope;
            wifiRepositoryImpl.mainExecutor = executor;
            wifiRepositoryImpl.bgDispatcher = this.bgDispatcher;
            wifiRepositoryImpl.wifiPickerTrackerFactory = this.wifiPickerTrackerFactory;
            wifiRepositoryImpl.wifiManager = wifiManager;
            wifiRepositoryImpl.inputLogger = this.inputLogger;
            LifecycleRegistry lifecycleRegistry = new LifecycleRegistry(wifiRepositoryImpl, true);
            int i = 0;
            WifiRepositoryImpl$lifecycle$1$2 wifiRepositoryImpl$lifecycle$1$2 = new WifiRepositoryImpl$lifecycle$1$2(i);
            wifiRepositoryImpl$lifecycle$1$2.$it = lifecycleRegistry;
            VarHandle.storeStoreFence();
            executor.execute(wifiRepositoryImpl$lifecycle$1$2);
            wifiRepositoryImpl.lifecycle = lifecycleRegistry;
            UserRepositoryImpl$special$$inlined$map$2 userRepositoryImpl$special$$inlined$map$2 = this.userRepository.selectedUserInfo;
            WifiRepositoryImpl$special$$inlined$map$1 wifiRepositoryImpl$special$$inlined$map$1 = new WifiRepositoryImpl$special$$inlined$map$1();
            wifiRepositoryImpl$special$$inlined$map$1.$this_unsafeTransform$inlined = userRepositoryImpl$special$$inlined$map$2;
            wifiRepositoryImpl$special$$inlined$map$1.$applicationContext$inlined = context;
            VarHandle.storeStoreFence();
            wifiRepositoryImpl.selectedUserContext = wifiRepositoryImpl$special$$inlined$map$1;
            EmptyList emptyList = EmptyList.INSTANCE;
            WifiNetworkModel.Inactive inactive = WifiRepositoryImpl.WIFI_NETWORK_DEFAULT;
            wifiRepositoryImpl.current = new WifiPickerTrackerInfo(1, false, inactive, emptyList);
            Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
            ref$ObjectRef.element = new WifiPickerTrackerInfo(1, false, inactive, emptyList);
            CallbackFlowBuilder callbackFlowBuilderCallbackFlow = FlowKt.callbackFlow(new WifiRepositoryImpl$wifiPickerTrackerInfo$2$1(wifiRepositoryImpl, context, ref$ObjectRef, null));
            Object obj = ref$ObjectRef.element;
            StartedEagerly startedEagerly = SharingStarted.Companion.Eagerly;
            ReadonlyStateFlow readonlyStateFlowStateIn = FlowKt.stateIn(callbackFlowBuilderCallbackFlow, coroutineScope, startedEagerly, obj);
            wifiRepositoryImpl.wifiPickerTrackerInfo = readonlyStateFlowStateIn;
            WifiRepositoryImpl$special$$inlined$map$2 wifiRepositoryImpl$special$$inlined$map$2 = new WifiRepositoryImpl$special$$inlined$map$2(i);
            wifiRepositoryImpl$special$$inlined$map$2.$this_unsafeTransform$inlined = readonlyStateFlowStateIn;
            VarHandle.storeStoreFence();
            Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(wifiRepositoryImpl$special$$inlined$map$2);
            TableLogBuffer tableLogBuffer = this.tableLogger;
            SafeFlow safeFlowLogDiffsForTable = DiffableExtensionsKt.logDiffsForTable(flowDistinctUntilChanged, tableLogBuffer, "", "isEnabled", false);
            Boolean bool = Boolean.FALSE;
            wifiRepositoryImpl.isWifiEnabled = FlowKt.stateIn(safeFlowLogDiffsForTable, coroutineScope, startedEagerly, bool);
            WifiRepositoryImpl$special$$inlined$map$2 wifiRepositoryImpl$special$$inlined$map$22 = new WifiRepositoryImpl$special$$inlined$map$2(1);
            wifiRepositoryImpl$special$$inlined$map$22.$this_unsafeTransform$inlined = readonlyStateFlowStateIn;
            VarHandle.storeStoreFence();
            wifiRepositoryImpl.wifiNetwork = FlowKt.stateIn(DiffableExtensionsKt.logDiffsForTable(FlowKt.distinctUntilChanged(wifiRepositoryImpl$special$$inlined$map$22), tableLogBuffer, "", inactive), coroutineScope, startedEagerly, inactive);
            WifiRepositoryImpl$special$$inlined$map$2 wifiRepositoryImpl$special$$inlined$map$23 = new WifiRepositoryImpl$special$$inlined$map$2(2);
            wifiRepositoryImpl$special$$inlined$map$23.$this_unsafeTransform$inlined = readonlyStateFlowStateIn;
            VarHandle.storeStoreFence();
            wifiRepositoryImpl.secondaryNetworks = FlowKt.stateIn(DiffableExtensionsKt.logDiffsForTable(FlowKt.distinctUntilChanged(wifiRepositoryImpl$special$$inlined$map$23), tableLogBuffer, "", "secondaryNetworks", emptyList), coroutineScope, startedEagerly, emptyList);
            WifiRepositoryImpl$special$$inlined$map$2 wifiRepositoryImpl$special$$inlined$map$24 = new WifiRepositoryImpl$special$$inlined$map$2(3);
            wifiRepositoryImpl$special$$inlined$map$24.$this_unsafeTransform$inlined = readonlyStateFlowStateIn;
            VarHandle.storeStoreFence();
            wifiRepositoryImpl.isWifiDefault = FlowKt.stateIn(DiffableExtensionsKt.logDiffsForTable(FlowKt.distinctUntilChanged(wifiRepositoryImpl$special$$inlined$map$24), tableLogBuffer, "", "isDefault", false), coroutineScope, startedEagerly, bool);
            wifiRepositoryImpl.wifiActivity = FlowKt.stateIn(FlowConflatedKt.conflatedCallbackFlow(new WifiRepositoryImpl$wifiActivity$1(wifiRepositoryImpl, null)), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), WifiRepositoryImpl.ACTIVITY_DEFAULT);
            wifiRepositoryImpl.wifiScanResults = FlowKt.stateIn(FlowConflatedKt.conflatedCallbackFlow(new WifiRepositoryImpl$wifiScanResults$1(wifiRepositoryImpl, null)), coroutineScope, startedEagerly, emptyList);
            StateFlowImpl stateFlowImplMutableStateFlow = StateFlowKt.MutableStateFlow(WifiToggleState.Normal);
            wifiRepositoryImpl._wifiToggleState = stateFlowImplMutableStateFlow;
            wifiRepositoryImpl.wifiToggleState = new ReadonlyStateFlow(stateFlowImplMutableStateFlow);
            VarHandle.storeStoreFence();
            return wifiRepositoryImpl;
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class WifiPickerTrackerInfo {
        public final boolean isDefault;
        public final WifiNetworkModel primaryNetwork;
        public final List secondaryNetworks;
        public final int state;

        public WifiPickerTrackerInfo(int i, boolean z, WifiNetworkModel wifiNetworkModel, List list) {
            this.state = i;
            this.isDefault = z;
            this.primaryNetwork = wifiNetworkModel;
            this.secondaryNetworks = list;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof WifiPickerTrackerInfo)) {
                return false;
            }
            WifiPickerTrackerInfo wifiPickerTrackerInfo = (WifiPickerTrackerInfo) obj;
            return this.state == wifiPickerTrackerInfo.state && this.isDefault == wifiPickerTrackerInfo.isDefault && Intrinsics.areEqual(this.primaryNetwork, wifiPickerTrackerInfo.primaryNetwork) && Intrinsics.areEqual(this.secondaryNetworks, wifiPickerTrackerInfo.secondaryNetworks);
        }

        public final int hashCode() {
            return this.secondaryNetworks.hashCode() + ((this.primaryNetwork.hashCode() + TransitionData$$ExternalSyntheticOutline0.m(Integer.hashCode(this.state) * 31, 31, this.isDefault)) * 31);
        }

        public final String toString() {
            List list = this.secondaryNetworks;
            StringBuilder sbM = KeyguardLogger$$ExternalSyntheticOutline0.m("WifiPickerTrackerInfo(state=", this.state, ", isDefault=", this.isDefault, ", primaryNetwork=");
            sbM.append(this.primaryNetwork);
            sbM.append(", secondaryNetworks=");
            sbM.append(list);
            sbM.append(")");
            return sbM.toString();
        }
    }

    @Override // com.android.systemui.statusbar.pipeline.wifi.data.repository.WifiRepository
    public final void disableWifi() {
        this.wifiManager.setWifiEnabled(false);
    }

    @Override // com.android.systemui.statusbar.pipeline.wifi.data.repository.WifiRepository
    public final void enableWifi() {
        this.wifiManager.setWifiEnabled(true);
        StandaloneCoroutine standaloneCoroutine = this.scanForWifiTimeoutJob;
        if (standaloneCoroutine != null) {
            standaloneCoroutine.cancel(null);
        }
        StateFlowImpl stateFlowImpl = this._wifiToggleState;
        WifiToggleState wifiToggleState = WifiToggleState.Scanning;
        stateFlowImpl.getClass();
        stateFlowImpl.updateState(null, wifiToggleState);
        this.wifiManager.stopRestrictingAutoJoinToSubscriptionId();
        this.wifiManager.startScan();
        this.scanForWifiTimeoutJob = BuildersKt.launch$default(this.scope, null, null, new WifiRepositoryImpl$scanForWifi$1(this, null), 3);
    }

    @Override // androidx.lifecycle.LifecycleOwner
    public final Lifecycle getLifecycle() {
        return this.lifecycle;
    }

    @Override // com.android.systemui.statusbar.pipeline.wifi.data.repository.WifiRepository
    public final StateFlow getSecondaryNetworks() {
        return this.secondaryNetworks;
    }

    @Override // com.android.systemui.statusbar.pipeline.wifi.data.repository.WifiRepository
    public final StateFlow getWifiActivity() {
        return this.wifiActivity;
    }

    @Override // com.android.systemui.statusbar.pipeline.wifi.data.repository.WifiRepository
    public final StateFlow getWifiNetwork() {
        return this.wifiNetwork;
    }

    @Override // com.android.systemui.statusbar.pipeline.wifi.data.repository.WifiRepository
    public final StateFlow getWifiScanResults() {
        return this.wifiScanResults;
    }

    @Override // com.android.systemui.statusbar.pipeline.wifi.data.repository.WifiRepository
    public final StateFlow getWifiToggleState() {
        return this.wifiToggleState;
    }

    @Override // com.android.systemui.statusbar.pipeline.wifi.data.repository.WifiRepository
    public final StateFlow isWifiDefault() {
        return this.isWifiDefault;
    }

    @Override // com.android.systemui.statusbar.pipeline.wifi.data.repository.WifiRepository
    public final StateFlow isWifiEnabled() {
        return this.isWifiEnabled;
    }

    public final WifiNetworkModel toWifiNetworkModel(WifiEntry wifiEntry) {
        WifiNetworkModel.HotspotDeviceType hotspotDeviceType;
        int deviceType;
        if (wifiEntry instanceof MergedCarrierEntry) {
            MergedCarrierEntry mergedCarrierEntry = (MergedCarrierEntry) wifiEntry;
            return WifiNetworkModel.CarrierMerged.Companion.of(mergedCarrierEntry.mSubscriptionId, mergedCarrierEntry.getLevel(), this.wifiManager.getMaxSignalLevel() + 1);
        }
        if (wifiEntry instanceof HotspotNetworkEntry) {
            HotspotNetworkEntry hotspotNetworkEntry = (HotspotNetworkEntry) wifiEntry;
            synchronized (hotspotNetworkEntry) {
                HotspotNetwork hotspotNetwork = hotspotNetworkEntry.mHotspotNetworkData;
                if (hotspotNetwork == null) {
                    deviceType = 0;
                } else {
                    deviceType = hotspotNetwork.getNetworkProviderInfo().getDeviceType();
                }
            }
            hotspotDeviceType = deviceType != 0 ? deviceType != 1 ? deviceType != 2 ? deviceType != 3 ? deviceType != 4 ? deviceType != 5 ? WifiNetworkModel.HotspotDeviceType.INVALID : WifiNetworkModel.HotspotDeviceType.AUTO : WifiNetworkModel.HotspotDeviceType.WATCH : WifiNetworkModel.HotspotDeviceType.LAPTOP : WifiNetworkModel.HotspotDeviceType.TABLET : WifiNetworkModel.HotspotDeviceType.PHONE : WifiNetworkModel.HotspotDeviceType.UNKNOWN;
        } else {
            hotspotDeviceType = WifiNetworkModel.HotspotDeviceType.NONE;
        }
        return WifiNetworkModel.Active.Companion.of(wifiEntry.hasInternetAccess(), wifiEntry.getLevel(), wifiEntry.getTitle(), hotspotDeviceType);
    }
}
