package com.android.systemui.statusbar.pipeline.mobile.domain.interactor;

import android.content.Context;
import com.android.settingslib.SignalIcon$MobileIconGroup;
import com.android.settingslib.mobile.MobileIconCarrierIdOverridesImpl;
import com.android.settingslib.mobile.TelephonyIcons;
import com.android.systemui.flags.FeatureFlagsClassicDebug;
import com.android.systemui.log.table.DiffableExtensionsKt;
import com.android.systemui.log.table.TableLogBuffer;
import com.android.systemui.statusbar.pipeline.mobile.data.model.NetworkNameModel;
import com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepository;
import com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionsRepository;
import com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractorImpl;
import com.android.systemui.statusbar.pipeline.mobile.domain.model.NetworkTypeIconModel;
import com.android.systemui.statusbar.pipeline.mobile.domain.model.SignalIconModel;
import com.android.systemui.statusbar.pipeline.shared.data.repository.ConnectivityRepositoryImpl;
import com.android.systemui.statusbar.policy.data.repository.UserSetupRepositoryImpl;
import com.android.systemui.util.CarrierConfigTracker;
import java.lang.invoke.VarHandle;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.EmptyList;
import kotlin.collections.MapsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SafeFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StartedWhileSubscribed;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MobileIconsInteractorImpl implements MobileIconsInteractor {
    public final ReadonlyStateFlow activeDataConnectionHasDataEnabled;
    public final ReadonlyStateFlow activeDataIconInteractor;
    public final StateFlow activeMobileDataSubscriptionId;
    public final ReadonlyStateFlow alwaysShowDataRatIcon;
    public final ReadonlyStateFlow alwaysUseCdmaLevel;
    public final CarrierConfigTracker carrierConfigTracker;
    public final Context context;
    public final StateFlow defaultDataSubId;
    public final ReadonlyStateFlow defaultMobileIconGroup;
    public final ReadonlyStateFlow defaultMobileIconMapping;
    public final FeatureFlagsClassicDebug featureFlagsClassic;
    public final ReadonlyStateFlow filteredSubscriptions;
    public final ReadonlyStateFlow forcingCellularValidation;
    public final ReadonlyStateFlow icons;
    public final ReadonlyStateFlow isDefaultConnectionFailed;
    public final StateFlow isDeviceInEmergencyCallsOnlyMode;
    public final ReadonlyStateFlow isForceHidden;
    public final ReadonlyStateFlow isSingleCarrier;
    public final ChannelFlowTransformLatest isStackable;
    public final MobileConnectionsRepository mobileConnectionsRepo;
    public final ReadonlyStateFlow mobileIsDefault;
    public final Map reuseCache = new LinkedHashMap();
    public final CoroutineScope scope;
    public final StateFlow unfilteredSubscriptions;

    public MobileIconsInteractorImpl(MobileConnectionsRepository mobileConnectionsRepository, CarrierConfigTracker carrierConfigTracker, TableLogBuffer tableLogBuffer, ConnectivityRepositoryImpl connectivityRepositoryImpl, UserSetupRepositoryImpl userSetupRepositoryImpl, CoroutineScope coroutineScope, Context context, FeatureFlagsClassicDebug featureFlagsClassicDebug) {
        this.mobileConnectionsRepo = mobileConnectionsRepository;
        this.carrierConfigTracker = carrierConfigTracker;
        this.scope = coroutineScope;
        this.context = context;
        this.featureFlagsClassic = featureFlagsClassicDebug;
        int i = 0;
        SafeFlow safeFlowLogDiffsForTable = DiffableExtensionsKt.logDiffsForTable((Flow) FlowKt.flowCombine(mobileConnectionsRepository.getMobileIsDefault(), mobileConnectionsRepository.getHasCarrierMergedConnection(), new MobileIconsInteractorImpl$mobileIsDefault$1(3, null)), tableLogBuffer, "Intr", "mobileIsDefault", false);
        StartedWhileSubscribed startedWhileSubscribedWhileSubscribed = SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L);
        Boolean bool = Boolean.FALSE;
        ReadonlyStateFlow readonlyStateFlowStateIn = FlowKt.stateIn(safeFlowLogDiffsForTable, coroutineScope, startedWhileSubscribedWhileSubscribed, bool);
        this.mobileIsDefault = readonlyStateFlowStateIn;
        this.activeMobileDataSubscriptionId = mobileConnectionsRepository.getActiveMobileDataSubscriptionId();
        this.activeDataConnectionHasDataEnabled = FlowKt.stateIn(FlowKt.transformLatest(mobileConnectionsRepository.getActiveMobileDataRepository(), new MobileIconsInteractorImpl$special$$inlined$flatMapLatest$1(3, null)), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), bool);
        this.activeDataIconInteractor = FlowKt.stateIn(FlowKt.mapLatest(mobileConnectionsRepository.getActiveMobileDataSubscriptionId(), new MobileIconsInteractorImpl$activeDataIconInteractor$1(this, null)), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), null);
        StateFlow subscriptions = mobileConnectionsRepository.getSubscriptions();
        this.unfilteredSubscriptions = subscriptions;
        MobileIconsInteractorImpl$special$$inlined$map$1 mobileIconsInteractorImpl$special$$inlined$map$1 = new MobileIconsInteractorImpl$special$$inlined$map$1(i);
        mobileIconsInteractorImpl$special$$inlined$map$1.$this_unsafeTransform$inlined = subscriptions;
        mobileIconsInteractorImpl$special$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(FlowKt.combine(FlowKt.distinctUntilChanged(mobileIconsInteractorImpl$special$$inlined$map$1), mobileConnectionsRepository.getActiveMobileDataSubscriptionId(), connectivityRepositoryImpl.vcnSubId, new MobileIconsInteractorImpl$filteredSubscriptions$1(this, null)));
        EmptyList emptyList = EmptyList.INSTANCE;
        ReadonlyStateFlow readonlyStateFlowStateIn2 = FlowKt.stateIn(DiffableExtensionsKt.logDiffsForTable(flowDistinctUntilChanged, tableLogBuffer, "Intr", "filteredSubscriptions", emptyList), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), emptyList);
        this.filteredSubscriptions = readonlyStateFlowStateIn2;
        this.defaultDataSubId = mobileConnectionsRepository.getDefaultDataSubId();
        ReadonlyStateFlow readonlyStateFlowStateIn3 = FlowKt.stateIn(FlowKt.mapLatest(readonlyStateFlowStateIn2, new MobileIconsInteractorImpl$icons$1(this, null)), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), emptyList);
        this.icons = readonlyStateFlowStateIn3;
        this.isStackable = FlowKt.transformLatest(readonlyStateFlowStateIn3, new MobileIconsInteractorImpl$special$$inlined$flatMapLatest$2(3, null));
        Flow activeSubChangedInGroupEvent = mobileConnectionsRepository.getActiveSubChangedInGroupEvent();
        int i2 = 1;
        MobileIconsInteractorImpl$special$$inlined$map$1 mobileIconsInteractorImpl$special$$inlined$map$12 = new MobileIconsInteractorImpl$special$$inlined$map$1(i2);
        mobileIconsInteractorImpl$special$$inlined$map$12.$this_unsafeTransform$inlined = activeSubChangedInGroupEvent;
        mobileIconsInteractorImpl$special$$inlined$map$12.this$0 = this;
        VarHandle.storeStoreFence();
        ReadonlyStateFlow readonlyStateFlowStateIn4 = FlowKt.stateIn(DiffableExtensionsKt.logDiffsForTable((Flow) FlowKt.transformLatest(mobileIconsInteractorImpl$special$$inlined$map$12, new MobileIconsInteractorImpl$forcingCellularValidation$2(3, null)), tableLogBuffer, "Intr", "forcingValidation", false), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), bool);
        this.forcingCellularValidation = readonlyStateFlowStateIn4;
        this.defaultMobileIconMapping = FlowKt.stateIn(mobileConnectionsRepository.getDefaultMobileIconMapping(), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), MapsKt.emptyMap());
        this.alwaysShowDataRatIcon = FlowKt.stateIn(FlowKt.mapLatest(mobileConnectionsRepository.getDefaultDataSubRatConfig(), new MobileIconsInteractorImpl$alwaysShowDataRatIcon$1(2, null)), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), bool);
        this.alwaysUseCdmaLevel = FlowKt.stateIn(FlowKt.mapLatest(mobileConnectionsRepository.getDefaultDataSubRatConfig(), new MobileIconsInteractorImpl$alwaysUseCdmaLevel$1(2, null)), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), bool);
        MobileIconsInteractorImpl$special$$inlined$map$2 mobileIconsInteractorImpl$special$$inlined$map$2 = new MobileIconsInteractorImpl$special$$inlined$map$2(i);
        mobileIconsInteractorImpl$special$$inlined$map$2.$this_unsafeTransform$inlined = readonlyStateFlowStateIn2;
        VarHandle.storeStoreFence();
        this.isSingleCarrier = FlowKt.stateIn(DiffableExtensionsKt.logDiffsForTable((Flow) mobileIconsInteractorImpl$special$$inlined$map$2, tableLogBuffer, "Intr", "isSingleCarrier", false), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), bool);
        this.defaultMobileIconGroup = FlowKt.stateIn(mobileConnectionsRepository.getDefaultMobileIconGroup(), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), TelephonyIcons.G);
        this.isDefaultConnectionFailed = FlowKt.stateIn(DiffableExtensionsKt.logDiffsForTable((Flow) FlowKt.combine(readonlyStateFlowStateIn, mobileConnectionsRepository.getDefaultConnectionIsValidated(), readonlyStateFlowStateIn4, new MobileIconsInteractorImpl$isDefaultConnectionFailed$1(4, null)), tableLogBuffer, "Intr", "isDefaultConnectionFailed", false), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), bool);
        userSetupRepositoryImpl.getClass();
        ReadonlyStateFlow readonlyStateFlow = connectivityRepositoryImpl.forceHiddenSlots;
        MobileIconsInteractorImpl$special$$inlined$map$2 mobileIconsInteractorImpl$special$$inlined$map$22 = new MobileIconsInteractorImpl$special$$inlined$map$2(i2);
        mobileIconsInteractorImpl$special$$inlined$map$22.$this_unsafeTransform$inlined = readonlyStateFlow;
        VarHandle.storeStoreFence();
        this.isForceHidden = FlowKt.stateIn(mobileIconsInteractorImpl$special$$inlined$map$22, coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), bool);
        this.isDeviceInEmergencyCallsOnlyMode = mobileConnectionsRepository.isDeviceEmergencyCallCapable();
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconsInteractor
    public final StateFlow getActiveDataIconInteractor() {
        return this.activeDataIconInteractor;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconsInteractor
    public final StateFlow getActiveMobileDataSubscriptionId() {
        return this.activeMobileDataSubscriptionId;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconsInteractor
    public final StateFlow getDefaultDataSubId$1() {
        return this.defaultDataSubId;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconsInteractor
    public final Flow getFilteredSubscriptions() {
        return this.filteredSubscriptions;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconsInteractor
    public final StateFlow getIcons() {
        return this.icons;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconsInteractor
    public final MobileIconInteractor getMobileConnectionInteractorForSubId(int i) {
        MobileIconInteractor mobileIconInteractor;
        WeakReference weakReference = (WeakReference) this.reuseCache.get(Integer.valueOf(i));
        if (weakReference != null && (mobileIconInteractor = (MobileIconInteractor) weakReference.get()) != null) {
            return mobileIconInteractor;
        }
        MobileConnectionRepository repoForSubId = this.mobileConnectionsRepo.getRepoForSubId(i);
        Context context = this.context;
        MobileIconCarrierIdOverridesImpl mobileIconCarrierIdOverridesImpl = new MobileIconCarrierIdOverridesImpl();
        MobileIconInteractorImpl mobileIconInteractorImpl = new MobileIconInteractorImpl();
        mobileIconInteractorImpl.alwaysShowDataRatIcon = this.alwaysShowDataRatIcon;
        mobileIconInteractorImpl.isSingleCarrier = this.isSingleCarrier;
        mobileIconInteractorImpl.mobileIsDefault = this.mobileIsDefault;
        mobileIconInteractorImpl.isForceHidden = this.isForceHidden;
        mobileIconInteractorImpl.context = context;
        mobileIconInteractorImpl.carrierIdOverrides = mobileIconCarrierIdOverridesImpl;
        mobileIconInteractorImpl.subscriptionId = repoForSubId.getSubId();
        TableLogBuffer tableLogBuffer = repoForSubId.getTableLogBuffer();
        mobileIconInteractorImpl.tableLogBuffer = tableLogBuffer;
        mobileIconInteractorImpl.activity = repoForSubId.getDataActivityDirection();
        mobileIconInteractorImpl.isDataEnabled = repoForSubId.getDataEnabled();
        StateFlow carrierNetworkChangeActive = repoForSubId.getCarrierNetworkChangeActive();
        mobileIconInteractorImpl.carrierNetworkChangeActive = carrierNetworkChangeActive;
        StateFlow carrierId = repoForSubId.getCarrierId();
        MobileIconInteractorImpl$special$$inlined$map$1 mobileIconInteractorImpl$special$$inlined$map$1 = new MobileIconInteractorImpl$special$$inlined$map$1();
        mobileIconInteractorImpl$special$$inlined$map$1.$this_unsafeTransform$inlined = carrierId;
        mobileIconInteractorImpl$special$$inlined$map$1.this$0 = mobileIconInteractorImpl;
        VarHandle.storeStoreFence();
        Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(mobileIconInteractorImpl$special$$inlined$map$1);
        StartedWhileSubscribed startedWhileSubscribedWhileSubscribed = SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L);
        Boolean bool = Boolean.FALSE;
        CoroutineScope coroutineScope = this.scope;
        ReadonlyStateFlow readonlyStateFlowStateIn = FlowKt.stateIn(flowDistinctUntilChanged, coroutineScope, startedWhileSubscribedWhileSubscribed, bool);
        mobileIconInteractorImpl.carrierIdIconOverrideExists = readonlyStateFlowStateIn;
        mobileIconInteractorImpl.networkName = FlowKt.stateIn(FlowKt.flowCombine(repoForSubId.getOperatorAlphaShort(), repoForSubId.getNetworkName(), new MobileIconInteractorImpl$networkName$1(3, null)), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), repoForSubId.getNetworkName().getValue());
        mobileIconInteractorImpl.carrierName = FlowKt.stateIn(FlowKt.flowCombine(repoForSubId.getOperatorAlphaShort(), repoForSubId.getCarrierName(), new MobileIconInteractorImpl$carrierName$1(3, null)), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), ((NetworkNameModel) repoForSubId.getCarrierName().getValue()).getName());
        StateFlow resolvedNetworkType = repoForSubId.getResolvedNetworkType();
        MobileIconInteractorImpl$defaultNetworkType$1 mobileIconInteractorImpl$defaultNetworkType$1 = new MobileIconInteractorImpl$defaultNetworkType$1(4, null);
        ReadonlyStateFlow readonlyStateFlow = this.defaultMobileIconMapping;
        ReadonlyStateFlow readonlyStateFlow2 = this.defaultMobileIconGroup;
        FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1 flowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1Combine = FlowKt.combine(resolvedNetworkType, readonlyStateFlow, readonlyStateFlow2, mobileIconInteractorImpl$defaultNetworkType$1);
        StartedWhileSubscribed startedWhileSubscribedWhileSubscribed2 = SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L);
        StateFlow stateFlow = readonlyStateFlow2.$$delegate_0;
        StateFlow stateFlow2 = readonlyStateFlow2.$$delegate_0;
        ReadonlyStateFlow readonlyStateFlowStateIn2 = FlowKt.stateIn(flowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1Combine, coroutineScope, startedWhileSubscribedWhileSubscribed2, stateFlow.getValue());
        mobileIconInteractorImpl.defaultNetworkType = readonlyStateFlowStateIn2;
        mobileIconInteractorImpl.networkTypeIconGroup = FlowKt.stateIn(DiffableExtensionsKt.logDiffsForTable(FlowKt.distinctUntilChanged(FlowKt.flowCombine(readonlyStateFlowStateIn2, readonlyStateFlowStateIn, new MobileIconInteractorImpl$networkTypeIconGroup$1(mobileIconInteractorImpl, repoForSubId, null))), tableLogBuffer, "", new NetworkTypeIconModel.DefaultIcon((SignalIcon$MobileIconGroup) stateFlow2.getValue())), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), new NetworkTypeIconModel.DefaultIcon((SignalIcon$MobileIconGroup) stateFlow2.getValue()));
        mobileIconInteractorImpl.showSliceAttribution = FlowKt.stateIn(FlowKt.flowCombine(repoForSubId.getAllowNetworkSliceIndicator(), repoForSubId.getHasPrioritizedNetworkCapabilities(), new MobileIconInteractorImpl$showSliceAttribution$1(3, null)), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), bool);
        StateFlow stateFlowIsNonTerrestrial = repoForSubId.isNonTerrestrial();
        mobileIconInteractorImpl.isNonTerrestrial = stateFlowIsNonTerrestrial;
        mobileIconInteractorImpl.isRoaming = FlowKt.stateIn(FlowKt.combine(repoForSubId.getCarrierNetworkChangeActive(), repoForSubId.isGsm(), repoForSubId.isRoaming(), repoForSubId.getCdmaRoaming(), new MobileIconInteractorImpl.AnonymousClass1(5, null)), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), bool);
        ReadonlyStateFlow readonlyStateFlowStateIn3 = FlowKt.stateIn(FlowKt.combine(repoForSubId.isGsm(), repoForSubId.getPrimaryLevel(), repoForSubId.getCdmaLevel(), this.alwaysUseCdmaLevel, new MobileIconInteractorImpl$level$1(5, null)), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), 0);
        mobileIconInteractorImpl.level = readonlyStateFlowStateIn3;
        StateFlow numberOfLevels = repoForSubId.getNumberOfLevels();
        StateFlow dataConnectionState = repoForSubId.getDataConnectionState();
        MobileIconInteractorImpl$special$$inlined$map$2 mobileIconInteractorImpl$special$$inlined$map$2 = new MobileIconInteractorImpl$special$$inlined$map$2(0);
        mobileIconInteractorImpl$special$$inlined$map$2.$this_unsafeTransform$inlined = dataConnectionState;
        VarHandle.storeStoreFence();
        mobileIconInteractorImpl.isDataConnected = FlowKt.stateIn(mobileIconInteractorImpl$special$$inlined$map$2, coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), bool);
        StateFlow stateFlowIsInService = repoForSubId.isInService();
        mobileIconInteractorImpl.isInService = stateFlowIsInService;
        mobileIconInteractorImpl.isEmergencyOnly = repoForSubId.isEmergencyOnly();
        mobileIconInteractorImpl.isAllowedDuringAirplaneMode = repoForSubId.isAllowedDuringAirplaneMode();
        ReadonlyStateFlow readonlyStateFlowStateIn4 = FlowKt.stateIn(FlowKt.combine(this.activeDataConnectionHasDataEnabled, this.isDefaultConnectionFailed, stateFlowIsInService, new MobileIconInteractorImpl$showExclamationMark$1(4, null)), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), Boolean.TRUE);
        mobileIconInteractorImpl.showExclamationMark = readonlyStateFlowStateIn4;
        ReadonlyStateFlow readonlyStateFlowStateIn5 = FlowKt.stateIn(FlowKt.combine(readonlyStateFlowStateIn3, stateFlowIsInService, repoForSubId.getInflateSignalStrength(), new MobileIconInteractorImpl$cellularShownLevel$1(4, null)), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), 0);
        mobileIconInteractorImpl.cellularShownLevel = readonlyStateFlowStateIn5;
        ReadonlyStateFlow readonlyStateFlowStateIn6 = FlowKt.stateIn(repoForSubId.getSatelliteLevel(), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), 0);
        mobileIconInteractorImpl.satelliteShownLevel = readonlyStateFlowStateIn6;
        mobileIconInteractorImpl.cellularIcon = FlowKt.combine(readonlyStateFlowStateIn5, numberOfLevels, readonlyStateFlowStateIn4, carrierNetworkChangeActive, new MobileIconInteractorImpl$cellularIcon$1(5, null));
        MobileIconInteractorImpl$special$$inlined$map$2 mobileIconInteractorImpl$special$$inlined$map$22 = new MobileIconInteractorImpl$special$$inlined$map$2(1);
        mobileIconInteractorImpl$special$$inlined$map$22.$this_unsafeTransform$inlined = readonlyStateFlowStateIn6;
        VarHandle.storeStoreFence();
        mobileIconInteractorImpl.satelliteIcon = mobileIconInteractorImpl$special$$inlined$map$22;
        SignalIconModel.Cellular cellular = new SignalIconModel.Cellular(((Number) readonlyStateFlowStateIn5.$$delegate_0.getValue()).intValue(), ((Number) numberOfLevels.getValue()).intValue(), ((Boolean) readonlyStateFlowStateIn4.$$delegate_0.getValue()).booleanValue(), ((Boolean) carrierNetworkChangeActive.getValue()).booleanValue());
        mobileIconInteractorImpl.signalLevelIcon = FlowKt.stateIn(DiffableExtensionsKt.logDiffsForTable(FlowKt.distinctUntilChanged(FlowKt.transformLatest(stateFlowIsNonTerrestrial, new MobileIconInteractorImpl$signalLevelIcon$lambda$4$$inlined$flatMapLatest$1(null, mobileIconInteractorImpl))), tableLogBuffer, "icon", cellular), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), cellular);
        VarHandle.storeStoreFence();
        this.reuseCache.put(Integer.valueOf(i), new WeakReference(mobileIconInteractorImpl));
        return mobileIconInteractorImpl;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconsInteractor
    public final StateFlow isDeviceInEmergencyCallsOnlyMode() {
        return this.isDeviceInEmergencyCallsOnlyMode;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconsInteractor
    public final StateFlow isSingleCarrier() {
        return this.isSingleCarrier;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconsInteractor
    public final Flow isStackable() {
        return this.isStackable;
    }
}
