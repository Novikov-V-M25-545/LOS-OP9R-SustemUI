package com.android.systemui.statusbar.pipeline.mobile.data.repository.prod;

import android.telephony.TelephonyManager;
import androidx.compose.runtime.collection.MutableVectorKt$$ExternalSyntheticOutline0;
import com.android.systemui.log.table.TableLogBuffer;
import com.android.systemui.statusbar.pipeline.mobile.data.model.DataConnectionState;
import com.android.systemui.statusbar.pipeline.mobile.data.model.NetworkNameModel;
import com.android.systemui.statusbar.pipeline.mobile.data.model.ResolvedNetworkType;
import com.android.systemui.statusbar.pipeline.mobile.data.model.SystemUiCarrierConfig;
import com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepository;
import com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.CarrierMergedConnectionRepository;
import com.android.systemui.statusbar.pipeline.wifi.data.repository.WifiRepository;
import java.lang.invoke.VarHandle;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StartedWhileSubscribed;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class FullMobileConnectionRepository$$ExternalSyntheticLambda1 implements Function0 {
    public /* synthetic */ FullMobileConnectionRepository f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        FullMobileConnectionRepository fullMobileConnectionRepository = this.f$0;
        CarrierMergedConnectionRepository.Factory factory = fullMobileConnectionRepository.carrierMergedRepoFactory;
        int i = fullMobileConnectionRepository.subId;
        TableLogBuffer tableLogBuffer = fullMobileConnectionRepository.tableLogBuffer;
        TelephonyManager telephonyManagerCreateForSubscriptionId = factory.telephonyManager.createForSubscriptionId(i);
        SystemUiCarrierConfig orCreateConfigForSubId = factory.carrierConfigRepository.getOrCreateConfigForSubId(Integer.valueOf(i));
        CoroutineContext coroutineContext = factory.bgContext;
        CoroutineScope coroutineScope = factory.scope;
        WifiRepository wifiRepository = factory.wifiRepository;
        CarrierMergedConnectionRepository carrierMergedConnectionRepository = new CarrierMergedConnectionRepository();
        carrierMergedConnectionRepository.subId = i;
        carrierMergedConnectionRepository.tableLogBuffer = tableLogBuffer;
        carrierMergedConnectionRepository.telephonyManager = telephonyManagerCreateForSubscriptionId;
        carrierMergedConnectionRepository.bgContext = coroutineContext;
        if (telephonyManagerCreateForSubscriptionId.getSubscriptionId() != i) {
            throw new IllegalStateException(MutableVectorKt$$ExternalSyntheticOutline0.m(i, telephonyManagerCreateForSubscriptionId.getSubscriptionId(), "CarrierMergedRepo: TelephonyManager should be created with subId(", "). Found ", " instead."));
        }
        FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1 flowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1Combine = FlowKt.combine(wifiRepository.isWifiEnabled(), wifiRepository.isWifiDefault(), wifiRepository.getWifiNetwork(), new CarrierMergedConnectionRepository$network$1(carrierMergedConnectionRepository, null));
        carrierMergedConnectionRepository.network = flowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1Combine;
        Boolean bool = Boolean.FALSE;
        carrierMergedConnectionRepository.cdmaRoaming = new ReadonlyStateFlow(StateFlowKt.MutableStateFlow(bool));
        CarrierMergedConnectionRepository$special$$inlined$map$1 carrierMergedConnectionRepository$special$$inlined$map$1 = new CarrierMergedConnectionRepository$special$$inlined$map$1();
        carrierMergedConnectionRepository$special$$inlined$map$1.$this_unsafeTransform$inlined = flowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1Combine;
        carrierMergedConnectionRepository$special$$inlined$map$1.this$0 = carrierMergedConnectionRepository;
        VarHandle.storeStoreFence();
        ReadonlyStateFlow readonlyStateFlowStateIn = FlowKt.stateIn(carrierMergedConnectionRepository$special$$inlined$map$1, coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), new NetworkNameModel.SimDerived(telephonyManagerCreateForSubscriptionId.getSimOperatorName()));
        carrierMergedConnectionRepository.networkName = readonlyStateFlowStateIn;
        carrierMergedConnectionRepository.carrierName = readonlyStateFlowStateIn;
        StateFlow wifiNetwork = wifiRepository.getWifiNetwork();
        CarrierMergedConnectionRepository$special$$inlined$map$3 carrierMergedConnectionRepository$special$$inlined$map$3 = new CarrierMergedConnectionRepository$special$$inlined$map$3(4);
        carrierMergedConnectionRepository$special$$inlined$map$3.$this_unsafeTransform$inlined = wifiNetwork;
        VarHandle.storeStoreFence();
        StartedWhileSubscribed startedWhileSubscribedWhileSubscribed = SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L);
        MobileConnectionRepository.Companion.getClass();
        ReadonlyStateFlow readonlyStateFlowStateIn2 = FlowKt.stateIn(carrierMergedConnectionRepository$special$$inlined$map$3, coroutineScope, startedWhileSubscribedWhileSubscribed, Integer.valueOf(MobileConnectionRepository.Companion.DEFAULT_NUM_LEVELS));
        carrierMergedConnectionRepository.defaultNumberOfLevels = readonlyStateFlowStateIn2;
        ReadonlyStateFlow readonlyStateFlow = orCreateConfigForSubId.shouldInflateSignalStrength;
        carrierMergedConnectionRepository.inflateSignalStrength = readonlyStateFlow;
        carrierMergedConnectionRepository.numberOfLevels = MobileConnectionRepository.Companion.createNumberOfLevelsFlow(coroutineScope, readonlyStateFlow, readonlyStateFlowStateIn2);
        CarrierMergedConnectionRepository$special$$inlined$map$3 carrierMergedConnectionRepository$special$$inlined$map$32 = new CarrierMergedConnectionRepository$special$$inlined$map$3(0);
        carrierMergedConnectionRepository$special$$inlined$map$32.$this_unsafeTransform$inlined = flowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1Combine;
        VarHandle.storeStoreFence();
        carrierMergedConnectionRepository.primaryLevel = FlowKt.stateIn(carrierMergedConnectionRepository$special$$inlined$map$32, coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), 0);
        CarrierMergedConnectionRepository$special$$inlined$map$3 carrierMergedConnectionRepository$special$$inlined$map$33 = new CarrierMergedConnectionRepository$special$$inlined$map$3(1);
        carrierMergedConnectionRepository$special$$inlined$map$33.$this_unsafeTransform$inlined = flowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1Combine;
        VarHandle.storeStoreFence();
        carrierMergedConnectionRepository.cdmaLevel = FlowKt.stateIn(carrierMergedConnectionRepository$special$$inlined$map$33, coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), 0);
        carrierMergedConnectionRepository.dataActivityDirection = wifiRepository.getWifiActivity();
        CarrierMergedConnectionRepository$special$$inlined$map$3 carrierMergedConnectionRepository$special$$inlined$map$34 = new CarrierMergedConnectionRepository$special$$inlined$map$3(2);
        carrierMergedConnectionRepository$special$$inlined$map$34.$this_unsafeTransform$inlined = flowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1Combine;
        VarHandle.storeStoreFence();
        carrierMergedConnectionRepository.resolvedNetworkType = FlowKt.stateIn(carrierMergedConnectionRepository$special$$inlined$map$34, coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), ResolvedNetworkType.UnknownNetworkType.INSTANCE);
        CarrierMergedConnectionRepository$special$$inlined$map$3 carrierMergedConnectionRepository$special$$inlined$map$35 = new CarrierMergedConnectionRepository$special$$inlined$map$3(3);
        carrierMergedConnectionRepository$special$$inlined$map$35.$this_unsafeTransform$inlined = flowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1Combine;
        VarHandle.storeStoreFence();
        carrierMergedConnectionRepository.dataConnectionState = FlowKt.stateIn(carrierMergedConnectionRepository$special$$inlined$map$35, coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), DataConnectionState.Disconnected);
        carrierMergedConnectionRepository.isRoaming = new ReadonlyStateFlow(StateFlowKt.MutableStateFlow(bool));
        carrierMergedConnectionRepository.carrierId = new ReadonlyStateFlow(StateFlowKt.MutableStateFlow(-1));
        carrierMergedConnectionRepository.allowNetworkSliceIndicator = new ReadonlyStateFlow(StateFlowKt.MutableStateFlow(bool));
        carrierMergedConnectionRepository.isEmergencyOnly = new ReadonlyStateFlow(StateFlowKt.MutableStateFlow(bool));
        carrierMergedConnectionRepository.operatorAlphaShort = new ReadonlyStateFlow(StateFlowKt.MutableStateFlow(null));
        Boolean bool2 = Boolean.TRUE;
        carrierMergedConnectionRepository.isInService = new ReadonlyStateFlow(StateFlowKt.MutableStateFlow(bool2));
        carrierMergedConnectionRepository.isNonTerrestrial = new ReadonlyStateFlow(StateFlowKt.MutableStateFlow(bool));
        carrierMergedConnectionRepository.isGsm = new ReadonlyStateFlow(StateFlowKt.MutableStateFlow(bool));
        carrierMergedConnectionRepository.carrierNetworkChangeActive = new ReadonlyStateFlow(StateFlowKt.MutableStateFlow(bool));
        carrierMergedConnectionRepository.satelliteLevel = StateFlowKt.MutableStateFlow(0);
        carrierMergedConnectionRepository.isAllowedDuringAirplaneMode = new ReadonlyStateFlow(StateFlowKt.MutableStateFlow(bool2));
        carrierMergedConnectionRepository.hasPrioritizedNetworkCapabilities = new ReadonlyStateFlow(StateFlowKt.MutableStateFlow(bool));
        carrierMergedConnectionRepository.dataEnabled = wifiRepository.isWifiEnabled();
        VarHandle.storeStoreFence();
        return carrierMergedConnectionRepository;
    }
}
