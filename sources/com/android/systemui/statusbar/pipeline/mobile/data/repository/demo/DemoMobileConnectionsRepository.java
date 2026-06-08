package com.android.systemui.statusbar.pipeline.mobile.data.repository.demo;

import android.content.Context;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.settingslib.bluetooth.BluetoothUtils$$ExternalSyntheticOutline0;
import com.android.settingslib.mobile.MobileMappings;
import com.android.settingslib.mobile.TelephonyIcons;
import com.android.systemui.biometrics.domain.interactor.UdfpsOverlayInteractor$$ExternalSyntheticOutline0;
import com.android.systemui.log.table.Diffable;
import com.android.systemui.log.table.DiffableExtensionsKt;
import com.android.systemui.log.table.TableLogBuffer;
import com.android.systemui.log.table.impl.TableLogBufferFactoryImpl;
import com.android.systemui.statusbar.pipeline.mobile.data.model.DataConnectionState;
import com.android.systemui.statusbar.pipeline.mobile.data.model.NetworkNameModel;
import com.android.systemui.statusbar.pipeline.mobile.data.model.ResolvedNetworkType;
import com.android.systemui.statusbar.pipeline.mobile.data.model.SubscriptionModel;
import com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepository;
import com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionsRepository;
import com.android.systemui.statusbar.pipeline.mobile.data.repository.demo.model.FakeNetworkEventModel;
import com.android.systemui.statusbar.pipeline.shared.data.model.DataActivityModel;
import com.android.systemui.statusbar.pipeline.shared.data.model.DataActivityModelKt;
import com.android.systemui.statusbar.pipeline.wifi.data.repository.demo.DemoModeWifiDataSource;
import com.android.systemui.statusbar.pipeline.wifi.data.repository.demo.model.FakeWifiEventModel;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.EmptyList;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__BuildersKt$flowOf$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.FlowKt__BuildersKt$flowOf$$inlined$unsafeFlow$2;
import kotlinx.coroutines.flow.FlowKt__TransformKt$withIndex$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SafeFlow;
import kotlinx.coroutines.flow.SharedFlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StartedWhileSubscribed;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DemoMobileConnectionsRepository implements MobileConnectionsRepository {
    public final StateFlowImpl _subscriptions;
    public final ReadonlyStateFlow activeMobileDataRepository;
    public final ReadonlyStateFlow activeMobileDataSubscriptionId;
    public final FlowKt__BuildersKt$flowOf$$inlined$unsafeFlow$1 activeSubChangedInGroupEvent;
    public Integer carrierMergedSubId;
    public final StateFlowImpl defaultConnectionIsValidated;
    public final StateFlowImpl defaultDataSubId;
    public final StateFlowImpl defaultDataSubRatConfig;
    public final FlowKt__BuildersKt$flowOf$$inlined$unsafeFlow$2 defaultMobileIconGroup;
    public final StateFlowImpl defaultMobileIconMapping;
    public final StateFlowImpl hasCarrierMergedConnection;
    public final FlowKt__BuildersKt$flowOf$$inlined$unsafeFlow$2 isAnySimSecure;
    public final StateFlowImpl isDeviceEmergencyCallCapable;
    public final TableLogBufferFactoryImpl logFactory;
    public final DemoModeMobileConnectionDataSource mobileDataSource;
    public Job mobileDemoCommandJob;
    public final StateFlowImpl mobileIsDefault;
    public final ReadonlyStateFlow mobileMappingsReverseLookup;
    public final CoroutineScope scope;
    public final ReadonlyStateFlow subscriptions;
    public final DemoModeWifiDataSource wifiDataSource;
    public Job wifiDemoCommandJob;
    public Map connectionRepoCache = new LinkedHashMap();
    public final Map subscriptionInfoCache = new LinkedHashMap();

    /* JADX INFO: renamed from: com.android.systemui.statusbar.pipeline.mobile.data.repository.demo.DemoMobileConnectionsRepository$startProcessingCommands$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        /* JADX INFO: renamed from: com.android.systemui.statusbar.pipeline.mobile.data.repository.demo.DemoMobileConnectionsRepository$startProcessingCommands$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class C03961 implements FlowCollector {
            public final /* synthetic */ int $r8$classId;
            public /* synthetic */ DemoMobileConnectionsRepository this$0;

            public /* synthetic */ C03961(int i) {
                this.$r8$classId = i;
            }

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                int iIntValue;
                switch (this.$r8$classId) {
                    case 0:
                        FakeNetworkEventModel fakeNetworkEventModel = (FakeNetworkEventModel) obj;
                        DemoMobileConnectionsRepository demoMobileConnectionsRepository = this.this$0;
                        if (fakeNetworkEventModel instanceof FakeNetworkEventModel.Mobile) {
                            demoMobileConnectionsRepository.processEnabledMobileState((FakeNetworkEventModel.Mobile) fakeNetworkEventModel);
                        } else {
                            demoMobileConnectionsRepository.getClass();
                            if (!(fakeNetworkEventModel instanceof FakeNetworkEventModel.MobileDisabled)) {
                                throw new NoWhenBranchMatchedException();
                            }
                            Integer num = ((FakeNetworkEventModel.MobileDisabled) fakeNetworkEventModel).subId;
                            StateFlowImpl stateFlowImpl = demoMobileConnectionsRepository._subscriptions;
                            if (!((List) stateFlowImpl.getValue()).isEmpty()) {
                                if (num != null) {
                                    iIntValue = num.intValue();
                                } else if (((List) stateFlowImpl.getValue()).size() > 1) {
                                    BluetoothUtils$$ExternalSyntheticOutline0.m("processDisabledMobileState: Unable to infer subscription to disable. Specify subId using '-e slot <subId>'Known subIds: [", CollectionsKt.joinToString$default((Iterable) stateFlowImpl.getValue(), ",", null, null, new DemoMobileConnectionsRepository$$ExternalSyntheticLambda0(), 30), "]", "DemoMobileConnectionsRepo");
                                } else {
                                    iIntValue = ((SubscriptionModel) ((List) stateFlowImpl.getValue()).get(0)).subscriptionId;
                                }
                                demoMobileConnectionsRepository.removeSubscription(iIntValue);
                            }
                        }
                        return Unit.INSTANCE;
                    default:
                        FakeWifiEventModel fakeWifiEventModel = (FakeWifiEventModel) obj;
                        DemoMobileConnectionsRepository demoMobileConnectionsRepository2 = this.this$0;
                        if ((fakeWifiEventModel instanceof FakeWifiEventModel.WifiDisabled) || (fakeWifiEventModel instanceof FakeWifiEventModel.Wifi)) {
                            demoMobileConnectionsRepository2.disableCarrierMerged();
                        } else {
                            demoMobileConnectionsRepository2.getClass();
                            if (!(fakeWifiEventModel instanceof FakeWifiEventModel.CarrierMerged)) {
                                throw new NoWhenBranchMatchedException();
                            }
                            FakeWifiEventModel.CarrierMerged carrierMerged = (FakeWifiEventModel.CarrierMerged) fakeWifiEventModel;
                            int i = carrierMerged.subscriptionId;
                            Integer num2 = demoMobileConnectionsRepository2.carrierMergedSubId;
                            int i2 = carrierMerged.level;
                            if (num2 == null || num2.intValue() != i) {
                                demoMobileConnectionsRepository2.disableCarrierMerged();
                            }
                            demoMobileConnectionsRepository2.maybeCreateSubscription(i);
                            demoMobileConnectionsRepository2.carrierMergedSubId = Integer.valueOf(i);
                            StateFlowImpl stateFlowImpl2 = demoMobileConnectionsRepository2.defaultDataSubId;
                            Integer numValueOf = Integer.valueOf(i);
                            stateFlowImpl2.getClass();
                            stateFlowImpl2.updateState(null, numValueOf);
                            DemoMobileConnectionRepository repoForSubId = demoMobileConnectionsRepository2.getRepoForSubId(i);
                            StateFlowImpl stateFlowImpl3 = repoForSubId.dataEnabled;
                            Boolean bool = Boolean.TRUE;
                            stateFlowImpl3.getClass();
                            stateFlowImpl3.updateState(null, bool);
                            StateFlowImpl stateFlowImpl4 = repoForSubId.networkName;
                            NetworkNameModel.IntentDerived intentDerived = new NetworkNameModel.IntentDerived("Carrier Merged Network");
                            stateFlowImpl4.getClass();
                            stateFlowImpl4.updateState(null, intentDerived);
                            StateFlowImpl stateFlowImpl5 = repoForSubId.carrierName;
                            NetworkNameModel.SubscriptionDerived subscriptionDerived = new NetworkNameModel.SubscriptionDerived("Carrier Merged Network");
                            stateFlowImpl5.getClass();
                            stateFlowImpl5.updateState(null, subscriptionDerived);
                            repoForSubId._carrierId.updateState(null, -1);
                            StateFlowImpl stateFlowImpl6 = repoForSubId.cdmaRoaming;
                            Boolean bool2 = Boolean.FALSE;
                            stateFlowImpl6.getClass();
                            stateFlowImpl6.updateState(null, bool2);
                            StateFlowImpl stateFlowImpl7 = repoForSubId._primaryLevel;
                            Integer numValueOf2 = Integer.valueOf(i2);
                            stateFlowImpl7.getClass();
                            stateFlowImpl7.updateState(null, numValueOf2);
                            StateFlowImpl stateFlowImpl8 = repoForSubId._cdmaLevel;
                            Integer numValueOf3 = Integer.valueOf(i2);
                            stateFlowImpl8.getClass();
                            stateFlowImpl8.updateState(null, numValueOf3);
                            StateFlowImpl stateFlowImpl9 = repoForSubId._defaultNumberOfLevels;
                            Integer numValueOf4 = Integer.valueOf(carrierMerged.numberOfLevels);
                            stateFlowImpl9.getClass();
                            stateFlowImpl9.updateState(null, numValueOf4);
                            UdfpsOverlayInteractor$$ExternalSyntheticOutline0.m(carrierMerged.inflateSignalStrength, repoForSubId._inflateSignalStrength, null);
                            StateFlowImpl stateFlowImpl10 = repoForSubId._dataActivityDirection;
                            DataActivityModel mobileDataActivityModel = DataActivityModelKt.toMobileDataActivityModel(carrierMerged.activity);
                            stateFlowImpl10.getClass();
                            stateFlowImpl10.updateState(null, mobileDataActivityModel);
                            StateFlowImpl stateFlowImpl11 = repoForSubId._resolvedNetworkType;
                            ResolvedNetworkType.CarrierMergedNetworkType carrierMergedNetworkType = ResolvedNetworkType.CarrierMergedNetworkType.INSTANCE;
                            stateFlowImpl11.getClass();
                            stateFlowImpl11.updateState(null, carrierMergedNetworkType);
                            StateFlowImpl stateFlowImpl12 = repoForSubId._dataConnectionState;
                            DataConnectionState dataConnectionState = DataConnectionState.Connected;
                            stateFlowImpl12.getClass();
                            stateFlowImpl12.updateState(null, dataConnectionState);
                            StateFlowImpl stateFlowImpl13 = repoForSubId._isRoaming;
                            stateFlowImpl13.getClass();
                            stateFlowImpl13.updateState(null, bool2);
                            StateFlowImpl stateFlowImpl14 = repoForSubId._isEmergencyOnly;
                            stateFlowImpl14.getClass();
                            stateFlowImpl14.updateState(null, bool2);
                            repoForSubId._operatorAlphaShort.setValue(null);
                            StateFlowImpl stateFlowImpl15 = repoForSubId._isInService;
                            stateFlowImpl15.getClass();
                            stateFlowImpl15.updateState(null, bool);
                            StateFlowImpl stateFlowImpl16 = repoForSubId._isGsm;
                            stateFlowImpl16.getClass();
                            stateFlowImpl16.updateState(null, bool2);
                            StateFlowImpl stateFlowImpl17 = repoForSubId._carrierNetworkChangeActive;
                            stateFlowImpl17.getClass();
                            stateFlowImpl17.updateState(null, bool2);
                            StateFlowImpl stateFlowImpl18 = repoForSubId.isAllowedDuringAirplaneMode;
                            stateFlowImpl18.getClass();
                            stateFlowImpl18.updateState(null, bool);
                            StateFlowImpl stateFlowImpl19 = repoForSubId.hasPrioritizedNetworkCapabilities;
                            stateFlowImpl19.getClass();
                            stateFlowImpl19.updateState(null, bool2);
                        }
                        return Unit.INSTANCE;
                }
            }
        }

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return DemoMobileConnectionsRepository.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                FlowKt__TransformKt$withIndex$$inlined$unsafeFlow$1 flowKt__TransformKt$withIndex$$inlined$unsafeFlow$1FilterNotNull = FlowKt.filterNotNull(DemoMobileConnectionsRepository.this.mobileDataSource.mobileEvents);
                DemoMobileConnectionsRepository demoMobileConnectionsRepository = DemoMobileConnectionsRepository.this;
                C03961 c03961 = new C03961(0);
                c03961.this$0 = demoMobileConnectionsRepository;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (flowKt__TransformKt$withIndex$$inlined$unsafeFlow$1FilterNotNull.collect(c03961, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.statusbar.pipeline.mobile.data.repository.demo.DemoMobileConnectionsRepository$startProcessingCommands$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        int label;

        public AnonymousClass2(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return DemoMobileConnectionsRepository.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            int i2 = 1;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                FlowKt__TransformKt$withIndex$$inlined$unsafeFlow$1 flowKt__TransformKt$withIndex$$inlined$unsafeFlow$1FilterNotNull = FlowKt.filterNotNull(DemoMobileConnectionsRepository.this.wifiDataSource.wifiEvents);
                DemoMobileConnectionsRepository demoMobileConnectionsRepository = DemoMobileConnectionsRepository.this;
                AnonymousClass1.C03961 c03961 = new AnonymousClass1.C03961(i2);
                c03961.this$0 = demoMobileConnectionsRepository;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (flowKt__TransformKt$withIndex$$inlined$unsafeFlow$1FilterNotNull.collect(c03961, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    public DemoMobileConnectionsRepository(DemoModeMobileConnectionDataSource demoModeMobileConnectionDataSource, DemoModeWifiDataSource demoModeWifiDataSource, CoroutineScope coroutineScope, Context context, TableLogBufferFactoryImpl tableLogBufferFactoryImpl) {
        this.mobileDataSource = demoModeMobileConnectionDataSource;
        this.wifiDataSource = demoModeWifiDataSource;
        this.scope = coroutineScope;
        this.logFactory = tableLogBufferFactoryImpl;
        SharedFlowKt.MutableSharedFlow$default(0, 1, null, 5);
        StateFlowImpl stateFlowImplMutableStateFlow = StateFlowKt.MutableStateFlow(EmptyList.INSTANCE);
        this._subscriptions = stateFlowImplMutableStateFlow;
        ReadonlyStateFlow readonlyStateFlowStateIn = FlowKt.stateIn(FlowKt.onEach(stateFlowImplMutableStateFlow, new DemoMobileConnectionsRepository$subscriptions$1(this, null)), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), stateFlowImplMutableStateFlow.getValue());
        this.subscriptions = readonlyStateFlowStateIn;
        ChannelFlowTransformLatest channelFlowTransformLatestMapLatest = FlowKt.mapLatest(readonlyStateFlowStateIn, new DemoMobileConnectionsRepository$activeMobileDataSubscriptionId$1(2, null));
        StartedWhileSubscribed startedWhileSubscribedWhileSubscribed = SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L);
        SubscriptionModel subscriptionModel = (SubscriptionModel) CollectionsKt.firstOrNull((List) readonlyStateFlowStateIn.$$delegate_0.getValue());
        ReadonlyStateFlow readonlyStateFlowStateIn2 = FlowKt.stateIn(channelFlowTransformLatestMapLatest, coroutineScope, startedWhileSubscribedWhileSubscribed, Integer.valueOf(subscriptionModel != null ? subscriptionModel.subscriptionId : -1));
        this.activeMobileDataSubscriptionId = readonlyStateFlowStateIn2;
        DemoMobileConnectionsRepository$special$$inlined$map$1 demoMobileConnectionsRepository$special$$inlined$map$1 = new DemoMobileConnectionsRepository$special$$inlined$map$1();
        demoMobileConnectionsRepository$special$$inlined$map$1.$this_unsafeTransform$inlined = readonlyStateFlowStateIn2;
        demoMobileConnectionsRepository$special$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.activeMobileDataRepository = FlowKt.stateIn(demoMobileConnectionsRepository$special$$inlined$map$1, coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), getRepoForSubId(((Number) readonlyStateFlowStateIn2.$$delegate_0.getValue()).intValue()));
        FlowKt__BuildersKt$flowOf$$inlined$unsafeFlow$1 flowKt__BuildersKt$flowOf$$inlined$unsafeFlow$1 = new FlowKt__BuildersKt$flowOf$$inlined$unsafeFlow$1();
        flowKt__BuildersKt$flowOf$$inlined$unsafeFlow$1.$elements$inlined = new Unit[0];
        VarHandle.storeStoreFence();
        this.activeSubChangedInGroupEvent = flowKt__BuildersKt$flowOf$$inlined$unsafeFlow$1;
        this.defaultDataSubRatConfig = StateFlowKt.MutableStateFlow(MobileMappings.Config.readConfig(context));
        this.defaultMobileIconGroup = FlowKt.flowOf(TelephonyIcons.THREE_G);
        Boolean bool = Boolean.FALSE;
        this.isDeviceEmergencyCallCapable = StateFlowKt.MutableStateFlow(bool);
        this.isAnySimSecure = FlowKt.flowOf(bool);
        StateFlowImpl stateFlowImplMutableStateFlow2 = StateFlowKt.MutableStateFlow(TelephonyIcons.ICON_NAME_TO_ICON);
        this.defaultMobileIconMapping = stateFlowImplMutableStateFlow2;
        this.mobileMappingsReverseLookup = FlowKt.stateIn(FlowKt.mapLatest(stateFlowImplMutableStateFlow2, new DemoMobileConnectionsRepository$mobileMappingsReverseLookup$1(this, null)), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), reverse$1((Map) stateFlowImplMutableStateFlow2.getValue()));
        this.defaultDataSubId = StateFlowKt.MutableStateFlow(null);
        Boolean bool2 = Boolean.TRUE;
        this.mobileIsDefault = StateFlowKt.MutableStateFlow(bool2);
        this.hasCarrierMergedConnection = StateFlowKt.MutableStateFlow(bool);
        this.defaultConnectionIsValidated = StateFlowKt.MutableStateFlow(bool2);
    }

    public static Map reverse$1(Map map) {
        Set<Map.Entry> setEntrySet = map.entrySet();
        int iMapCapacity = MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(setEntrySet, 10));
        if (iMapCapacity < 16) {
            iMapCapacity = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iMapCapacity);
        for (Map.Entry entry : setEntrySet) {
            linkedHashMap.put(entry.getValue(), entry.getKey());
        }
        return linkedHashMap;
    }

    public final void disableCarrierMerged() {
        Integer num = this.carrierMergedSubId;
        if (num != null) {
            int iIntValue = num.intValue();
            CacheContainer cacheContainer = (CacheContainer) this.connectionRepoCache.get(this.carrierMergedSubId);
            FakeNetworkEventModel.Mobile mobile = cacheContainer != null ? cacheContainer.lastMobileState : null;
            if (mobile != null) {
                processEnabledMobileState(mobile);
            } else {
                removeSubscription(iIntValue);
            }
        }
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionsRepository
    public final StateFlow getActiveMobileDataRepository() {
        return this.activeMobileDataRepository;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionsRepository
    public final StateFlow getActiveMobileDataSubscriptionId() {
        return this.activeMobileDataSubscriptionId;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionsRepository
    public final Flow getActiveSubChangedInGroupEvent() {
        return this.activeSubChangedInGroupEvent;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionsRepository
    public final StateFlow getDefaultConnectionIsValidated() {
        return this.defaultConnectionIsValidated;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionsRepository
    public final StateFlow getDefaultDataSubId() {
        return this.defaultDataSubId;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionsRepository
    public final StateFlow getDefaultDataSubRatConfig() {
        return this.defaultDataSubRatConfig;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionsRepository
    public final Flow getDefaultMobileIconGroup() {
        return this.defaultMobileIconGroup;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionsRepository
    public final Flow getDefaultMobileIconMapping() {
        return this.defaultMobileIconMapping;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionsRepository
    public final Flow getHasCarrierMergedConnection() {
        return this.hasCarrierMergedConnection;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionsRepository
    public final boolean getIsAnySimSecure() {
        return false;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionsRepository
    public final StateFlow getMobileIsDefault() {
        return this.mobileIsDefault;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionsRepository
    public final StateFlow getSubscriptions() {
        return this.subscriptions;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionsRepository
    public final Flow isAnySimSecure() {
        return this.isAnySimSecure;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionsRepository
    public final StateFlow isDeviceEmergencyCallCapable() {
        return this.isDeviceEmergencyCallCapable;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionsRepository
    public final Object isInEcmMode(Continuation continuation) {
        return Boolean.FALSE;
    }

    public final void maybeCreateSubscription(int i) {
        if (this.subscriptionInfoCache.containsKey(Integer.valueOf(i))) {
            return;
        }
        this.subscriptionInfoCache.put(Integer.valueOf(i), new SubscriptionModel(i));
        this._subscriptions.setValue(CollectionsKt.toList(this.subscriptionInfoCache.values()));
    }

    public final void processEnabledMobileState(FakeNetworkEventModel.Mobile mobile) {
        Integer num = mobile.subId;
        String str = mobile.name;
        int iIntValue = num != null ? num.intValue() : 1;
        maybeCreateSubscription(iIntValue);
        DemoMobileConnectionRepository repoForSubId = getRepoForSubId(iIntValue);
        CacheContainer cacheContainer = (CacheContainer) this.connectionRepoCache.get(Integer.valueOf(iIntValue));
        if (cacheContainer != null) {
            cacheContainer.lastMobileState = mobile;
        }
        Integer numValueOf = Integer.valueOf(iIntValue);
        StateFlowImpl stateFlowImpl = this.defaultDataSubId;
        stateFlowImpl.getClass();
        stateFlowImpl.updateState(null, numValueOf);
        String str2 = (String) ((Map) this.mobileMappingsReverseLookup.$$delegate_0.getValue()).get(mobile.dataType);
        if (str2 == null) {
            str2 = "dis";
        }
        ResolvedNetworkType.DefaultNetworkType defaultNetworkType = new ResolvedNetworkType.DefaultNetworkType(str2);
        StateFlowImpl stateFlowImpl2 = repoForSubId.dataEnabled;
        Boolean bool = Boolean.TRUE;
        stateFlowImpl2.getClass();
        stateFlowImpl2.updateState(null, bool);
        StateFlowImpl stateFlowImpl3 = repoForSubId.networkName;
        boolean z = mobile.roaming;
        Integer num2 = mobile.level;
        NetworkNameModel.IntentDerived intentDerived = new NetworkNameModel.IntentDerived(str);
        stateFlowImpl3.getClass();
        stateFlowImpl3.updateState(null, intentDerived);
        StateFlowImpl stateFlowImpl4 = repoForSubId.carrierName;
        NetworkNameModel.SubscriptionDerived subscriptionDerived = new NetworkNameModel.SubscriptionDerived(str + " " + mobile.subId);
        stateFlowImpl4.getClass();
        stateFlowImpl4.updateState(null, subscriptionDerived);
        StateFlowImpl stateFlowImpl5 = repoForSubId._carrierId;
        Integer num3 = mobile.carrierId;
        stateFlowImpl5.updateState(null, Integer.valueOf(num3 != null ? num3.intValue() : -1));
        UdfpsOverlayInteractor$$ExternalSyntheticOutline0.m(mobile.inflateStrength, repoForSubId._inflateSignalStrength, null);
        UdfpsOverlayInteractor$$ExternalSyntheticOutline0.m(z, repoForSubId.cdmaRoaming, null);
        UdfpsOverlayInteractor$$ExternalSyntheticOutline0.m(z, repoForSubId._isRoaming, null);
        StateFlowImpl stateFlowImpl6 = repoForSubId._isEmergencyOnly;
        Boolean bool2 = Boolean.FALSE;
        stateFlowImpl6.getClass();
        stateFlowImpl6.updateState(null, bool2);
        StateFlowImpl stateFlowImpl7 = repoForSubId._operatorAlphaShort;
        stateFlowImpl7.getClass();
        stateFlowImpl7.updateState(null, str);
        UdfpsOverlayInteractor$$ExternalSyntheticOutline0.m((num2 != null ? num2.intValue() : 0) > 0, repoForSubId._isInService, null);
        StateFlowImpl stateFlowImpl8 = repoForSubId._isGsm;
        stateFlowImpl8.getClass();
        stateFlowImpl8.updateState(null, bool2);
        StateFlowImpl stateFlowImpl9 = repoForSubId._cdmaLevel;
        Integer numValueOf2 = Integer.valueOf(num2 != null ? num2.intValue() : 0);
        stateFlowImpl9.getClass();
        stateFlowImpl9.updateState(null, numValueOf2);
        StateFlowImpl stateFlowImpl10 = repoForSubId._primaryLevel;
        Integer numValueOf3 = Integer.valueOf(num2 != null ? num2.intValue() : 0);
        stateFlowImpl10.getClass();
        stateFlowImpl10.updateState(null, numValueOf3);
        StateFlowImpl stateFlowImpl11 = repoForSubId._dataConnectionState;
        DataConnectionState dataConnectionState = DataConnectionState.Connected;
        stateFlowImpl11.getClass();
        stateFlowImpl11.updateState(null, dataConnectionState);
        StateFlowImpl stateFlowImpl12 = repoForSubId._dataActivityDirection;
        Integer num4 = mobile.activity;
        DataActivityModel mobileDataActivityModel = DataActivityModelKt.toMobileDataActivityModel(num4 != null ? num4.intValue() : 0);
        stateFlowImpl12.getClass();
        stateFlowImpl12.updateState(null, mobileDataActivityModel);
        UdfpsOverlayInteractor$$ExternalSyntheticOutline0.m(mobile.carrierNetworkChange, repoForSubId._carrierNetworkChangeActive, null);
        StateFlowImpl stateFlowImpl13 = repoForSubId._resolvedNetworkType;
        stateFlowImpl13.getClass();
        stateFlowImpl13.updateState(null, defaultNetworkType);
        UdfpsOverlayInteractor$$ExternalSyntheticOutline0.m(mobile.ntn, repoForSubId._isNonTerrestrial, null);
        StateFlowImpl stateFlowImpl14 = repoForSubId.isAllowedDuringAirplaneMode;
        stateFlowImpl14.getClass();
        stateFlowImpl14.updateState(null, bool2);
        UdfpsOverlayInteractor$$ExternalSyntheticOutline0.m(mobile.slice, repoForSubId.hasPrioritizedNetworkCapabilities, null);
    }

    public final void removeSubscription(int i) {
        StateFlowImpl stateFlowImpl = this._subscriptions;
        List list = (List) stateFlowImpl.getValue();
        this.subscriptionInfoCache.remove(Integer.valueOf(i));
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((SubscriptionModel) obj).subscriptionId != i) {
                arrayList.add(obj);
            }
        }
        stateFlowImpl.getClass();
        stateFlowImpl.updateState(null, arrayList);
    }

    public final void startProcessingCommands() {
        this.mobileDemoCommandJob = CoroutineTracingKt.launchTraced$default(this.scope, null, null, null, new AnonymousClass1(null), 7);
        this.wifiDemoCommandJob = CoroutineTracingKt.launchTraced$default(this.scope, null, null, null, new AnonymousClass2(null), 7);
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionsRepository
    public final DemoMobileConnectionRepository getRepoForSubId(int i) {
        CacheContainer cacheContainer = (CacheContainer) this.connectionRepoCache.get(Integer.valueOf(i));
        DemoMobileConnectionRepository demoMobileConnectionRepository = cacheContainer != null ? cacheContainer.repo : null;
        if (demoMobileConnectionRepository != null) {
            return demoMobileConnectionRepository;
        }
        TableLogBuffer orCreate = this.logFactory.getOrCreate(100, "DemoMobileConnectionLog[" + i + "]");
        DemoMobileConnectionRepository demoMobileConnectionRepository2 = new DemoMobileConnectionRepository();
        demoMobileConnectionRepository2.subId = i;
        demoMobileConnectionRepository2.tableLogBuffer = orCreate;
        StateFlowImpl stateFlowImplMutableStateFlow = StateFlowKt.MutableStateFlow(-1);
        demoMobileConnectionRepository2._carrierId = stateFlowImplMutableStateFlow;
        SafeFlow safeFlowLogDiffsForTable = DiffableExtensionsKt.logDiffsForTable(stateFlowImplMutableStateFlow, orCreate, "carrierId", ((Number) stateFlowImplMutableStateFlow.getValue()).intValue());
        StartedWhileSubscribed startedWhileSubscribedWhileSubscribed = SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L);
        Object value = stateFlowImplMutableStateFlow.getValue();
        CoroutineScope coroutineScope = this.scope;
        demoMobileConnectionRepository2.carrierId = FlowKt.stateIn(safeFlowLogDiffsForTable, coroutineScope, startedWhileSubscribedWhileSubscribed, value);
        Boolean bool = Boolean.FALSE;
        StateFlowImpl stateFlowImplMutableStateFlow2 = StateFlowKt.MutableStateFlow(bool);
        demoMobileConnectionRepository2._inflateSignalStrength = stateFlowImplMutableStateFlow2;
        demoMobileConnectionRepository2.inflateSignalStrength = FlowKt.stateIn(DiffableExtensionsKt.logDiffsForTable(stateFlowImplMutableStateFlow2, orCreate, "", "inflate", ((Boolean) stateFlowImplMutableStateFlow2.getValue()).booleanValue()), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), stateFlowImplMutableStateFlow2.getValue());
        Boolean bool2 = Boolean.TRUE;
        demoMobileConnectionRepository2.allowNetworkSliceIndicator = StateFlowKt.MutableStateFlow(bool2);
        StateFlowImpl stateFlowImplMutableStateFlow3 = StateFlowKt.MutableStateFlow(bool);
        demoMobileConnectionRepository2._isEmergencyOnly = stateFlowImplMutableStateFlow3;
        demoMobileConnectionRepository2.isEmergencyOnly = FlowKt.stateIn(DiffableExtensionsKt.logDiffsForTable(stateFlowImplMutableStateFlow3, orCreate, "", "emergencyOnly", ((Boolean) stateFlowImplMutableStateFlow3.getValue()).booleanValue()), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), stateFlowImplMutableStateFlow3.getValue());
        StateFlowImpl stateFlowImplMutableStateFlow4 = StateFlowKt.MutableStateFlow(bool);
        demoMobileConnectionRepository2._isRoaming = stateFlowImplMutableStateFlow4;
        demoMobileConnectionRepository2.isRoaming = FlowKt.stateIn(DiffableExtensionsKt.logDiffsForTable(stateFlowImplMutableStateFlow4, orCreate, "", "roaming", ((Boolean) stateFlowImplMutableStateFlow4.getValue()).booleanValue()), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), stateFlowImplMutableStateFlow4.getValue());
        StateFlowImpl stateFlowImplMutableStateFlow5 = StateFlowKt.MutableStateFlow(null);
        demoMobileConnectionRepository2._operatorAlphaShort = stateFlowImplMutableStateFlow5;
        demoMobileConnectionRepository2.operatorAlphaShort = FlowKt.stateIn(DiffableExtensionsKt.logDiffsForTable(stateFlowImplMutableStateFlow5, orCreate, "", "operatorName", (String) stateFlowImplMutableStateFlow5.getValue()), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), stateFlowImplMutableStateFlow5.getValue());
        StateFlowImpl stateFlowImplMutableStateFlow6 = StateFlowKt.MutableStateFlow(bool);
        demoMobileConnectionRepository2._isInService = stateFlowImplMutableStateFlow6;
        demoMobileConnectionRepository2.isInService = FlowKt.stateIn(DiffableExtensionsKt.logDiffsForTable(stateFlowImplMutableStateFlow6, orCreate, "", "isInService", ((Boolean) stateFlowImplMutableStateFlow6.getValue()).booleanValue()), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), stateFlowImplMutableStateFlow6.getValue());
        StateFlowImpl stateFlowImplMutableStateFlow7 = StateFlowKt.MutableStateFlow(bool);
        demoMobileConnectionRepository2._isNonTerrestrial = stateFlowImplMutableStateFlow7;
        demoMobileConnectionRepository2.isNonTerrestrial = FlowKt.stateIn(DiffableExtensionsKt.logDiffsForTable(stateFlowImplMutableStateFlow7, orCreate, "", "isNtn", ((Boolean) stateFlowImplMutableStateFlow7.getValue()).booleanValue()), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), stateFlowImplMutableStateFlow7.getValue());
        StateFlowImpl stateFlowImplMutableStateFlow8 = StateFlowKt.MutableStateFlow(bool);
        demoMobileConnectionRepository2._isGsm = stateFlowImplMutableStateFlow8;
        demoMobileConnectionRepository2.isGsm = FlowKt.stateIn(DiffableExtensionsKt.logDiffsForTable(stateFlowImplMutableStateFlow8, orCreate, "", "isGsm", ((Boolean) stateFlowImplMutableStateFlow8.getValue()).booleanValue()), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), stateFlowImplMutableStateFlow8.getValue());
        StateFlowImpl stateFlowImplMutableStateFlow9 = StateFlowKt.MutableStateFlow(0);
        demoMobileConnectionRepository2._cdmaLevel = stateFlowImplMutableStateFlow9;
        demoMobileConnectionRepository2.cdmaLevel = FlowKt.stateIn(DiffableExtensionsKt.logDiffsForTable(stateFlowImplMutableStateFlow9, orCreate, "cdmaLevel", ((Number) stateFlowImplMutableStateFlow9.getValue()).intValue()), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), stateFlowImplMutableStateFlow9.getValue());
        StateFlowImpl stateFlowImplMutableStateFlow10 = StateFlowKt.MutableStateFlow(0);
        demoMobileConnectionRepository2._primaryLevel = stateFlowImplMutableStateFlow10;
        demoMobileConnectionRepository2.primaryLevel = FlowKt.stateIn(DiffableExtensionsKt.logDiffsForTable(stateFlowImplMutableStateFlow10, orCreate, "primaryLevel", ((Number) stateFlowImplMutableStateFlow10.getValue()).intValue()), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), stateFlowImplMutableStateFlow10.getValue());
        StateFlowImpl stateFlowImplMutableStateFlow11 = StateFlowKt.MutableStateFlow(0);
        demoMobileConnectionRepository2._satelliteLevel = stateFlowImplMutableStateFlow11;
        demoMobileConnectionRepository2.satelliteLevel = FlowKt.stateIn(DiffableExtensionsKt.logDiffsForTable(stateFlowImplMutableStateFlow11, orCreate, "satelliteLevel", ((Number) stateFlowImplMutableStateFlow11.getValue()).intValue()), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), stateFlowImplMutableStateFlow11.getValue());
        StateFlowImpl stateFlowImplMutableStateFlow12 = StateFlowKt.MutableStateFlow(DataConnectionState.Disconnected);
        demoMobileConnectionRepository2._dataConnectionState = stateFlowImplMutableStateFlow12;
        demoMobileConnectionRepository2.dataConnectionState = FlowKt.stateIn(DiffableExtensionsKt.logDiffsForTable(stateFlowImplMutableStateFlow12, orCreate, "", (Diffable) stateFlowImplMutableStateFlow12.getValue()), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), stateFlowImplMutableStateFlow12.getValue());
        StateFlowImpl stateFlowImplMutableStateFlow13 = StateFlowKt.MutableStateFlow(new DataActivityModel(false, false));
        demoMobileConnectionRepository2._dataActivityDirection = stateFlowImplMutableStateFlow13;
        demoMobileConnectionRepository2.dataActivityDirection = FlowKt.stateIn(DiffableExtensionsKt.logDiffsForTable(stateFlowImplMutableStateFlow13, orCreate, "", (Diffable) stateFlowImplMutableStateFlow13.getValue()), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), stateFlowImplMutableStateFlow13.getValue());
        StateFlowImpl stateFlowImplMutableStateFlow14 = StateFlowKt.MutableStateFlow(bool);
        demoMobileConnectionRepository2._carrierNetworkChangeActive = stateFlowImplMutableStateFlow14;
        demoMobileConnectionRepository2.carrierNetworkChangeActive = FlowKt.stateIn(DiffableExtensionsKt.logDiffsForTable(stateFlowImplMutableStateFlow14, orCreate, "", "carrierNetworkChangeActive", ((Boolean) stateFlowImplMutableStateFlow14.getValue()).booleanValue()), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), stateFlowImplMutableStateFlow14.getValue());
        StateFlowImpl stateFlowImplMutableStateFlow15 = StateFlowKt.MutableStateFlow(ResolvedNetworkType.UnknownNetworkType.INSTANCE);
        demoMobileConnectionRepository2._resolvedNetworkType = stateFlowImplMutableStateFlow15;
        demoMobileConnectionRepository2.resolvedNetworkType = FlowKt.stateIn(DiffableExtensionsKt.logDiffsForTable(stateFlowImplMutableStateFlow15, orCreate, "", (Diffable) stateFlowImplMutableStateFlow15.getValue()), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), stateFlowImplMutableStateFlow15.getValue());
        MobileConnectionRepository.Companion.getClass();
        StateFlowImpl stateFlowImplMutableStateFlow16 = StateFlowKt.MutableStateFlow(Integer.valueOf(MobileConnectionRepository.Companion.DEFAULT_NUM_LEVELS));
        demoMobileConnectionRepository2._defaultNumberOfLevels = stateFlowImplMutableStateFlow16;
        demoMobileConnectionRepository2.numberOfLevels = MobileConnectionRepository.Companion.createNumberOfLevelsFlow(coroutineScope, stateFlowImplMutableStateFlow2, stateFlowImplMutableStateFlow16);
        demoMobileConnectionRepository2.dataEnabled = StateFlowKt.MutableStateFlow(bool2);
        demoMobileConnectionRepository2.cdmaRoaming = StateFlowKt.MutableStateFlow(bool);
        demoMobileConnectionRepository2.networkName = StateFlowKt.MutableStateFlow(new NetworkNameModel.IntentDerived("Demo Carrier"));
        demoMobileConnectionRepository2.carrierName = StateFlowKt.MutableStateFlow(new NetworkNameModel.SubscriptionDerived("Demo Carrier"));
        demoMobileConnectionRepository2.isAllowedDuringAirplaneMode = StateFlowKt.MutableStateFlow(bool);
        demoMobileConnectionRepository2.hasPrioritizedNetworkCapabilities = StateFlowKt.MutableStateFlow(bool);
        VarHandle.storeStoreFence();
        CacheContainer cacheContainer2 = new CacheContainer();
        cacheContainer2.repo = demoMobileConnectionRepository2;
        cacheContainer2.lastMobileState = null;
        this.connectionRepoCache.put(Integer.valueOf(i), cacheContainer2);
        return demoMobileConnectionRepository2;
    }
}
