package com.android.systemui.statusbar.pipeline.mobile.data.repository.prod;

import android.R;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.telephony.ServiceState;
import android.telephony.SubscriptionManager;
import android.telephony.TelephonyManager;
import android.util.IndentingPrintWriter;
import androidx.constraintlayout.widget.ConstraintSet;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.settingslib.mobile.MobileMappings;
import com.android.systemui.Dumpable;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.log.table.Diffable;
import com.android.systemui.log.table.DiffableExtensionsKt;
import com.android.systemui.log.table.TableLogBuffer;
import com.android.systemui.statusbar.pipeline.airplane.data.repository.impl.AirplaneModeRepositoryImpl;
import com.android.systemui.statusbar.pipeline.mobile.data.MobileInputLogger;
import com.android.systemui.statusbar.pipeline.mobile.data.model.NetworkNameModel;
import com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepository;
import com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionsRepository;
import com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.CarrierMergedConnectionRepository;
import com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.FullMobileConnectionRepository;
import com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.MobileConnectionRepositoryImpl;
import com.android.systemui.statusbar.pipeline.mobile.util.MobileMappingsProxyImpl;
import com.android.systemui.statusbar.pipeline.mobile.util.SubscriptionManagerProxyImpl;
import com.android.systemui.statusbar.pipeline.shared.data.repository.ConnectivityRepositoryImpl;
import com.android.systemui.statusbar.pipeline.wifi.data.repository.WifiRepository;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.EmptyList;
import kotlin.collections.IntIterator;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerCoroutine;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SafeFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MobileConnectionsRepositoryImpl implements MobileConnectionsRepository, Dumpable {
    public final ReadonlyStateFlow activeMobileDataRepository;
    public final ReadonlyStateFlow activeMobileDataSubscriptionId;
    public final Flow activeSubChangedInGroupEvent;
    public final CoroutineDispatcher bgDispatcher;
    public final FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1 carrierConfigChangedEvent;
    public final ReadonlyStateFlow carrierMergedSubId;
    public final Context context;
    public final ReadonlyStateFlow defaultConnectionIsValidated;
    public final ReadonlyStateFlow defaultDataSubId;
    public final ReadonlyStateFlow defaultDataSubRatConfig;
    public final FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1 defaultMobileIconGroup;
    public final FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1 defaultMobileIconMapping;
    public final NetworkNameModel.Default defaultNetworkName;
    public final FullMobileConnectionRepository.Factory fullMobileRepoFactory;
    public final ReadonlyStateFlow hasCarrierMergedConnection;
    public final Flow isAnySimSecure;
    public final ReadonlyStateFlow isDeviceEmergencyCallCapable;
    public final KeyguardUpdateMonitor keyguardUpdateMonitor;
    public final MobileInputLogger logger;
    public final ReadonlyStateFlow mobileIsDefault;
    public final String networkNameSeparator;
    public final FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1 serviceStateChangedEvent;
    public final ConcurrentHashMap subIdRepositoryCache = new ConcurrentHashMap();
    public final SubscriptionManager subscriptionManager;
    public final SubscriptionManagerProxyImpl subscriptionManagerProxy;
    public final ReadonlyStateFlow subscriptions;
    public final TelephonyManager telephonyManager;

    /* JADX INFO: renamed from: com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.MobileConnectionsRepositoryImpl$isAnySimSecure$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = MobileConnectionsRepositoryImpl.this.new AnonymousClass1(continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ProducerScope producerScope = (ProducerScope) this.L$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                MobileConnectionsRepositoryImpl mobileConnectionsRepositoryImpl = MobileConnectionsRepositoryImpl.this;
                MobileConnectionsRepositoryImpl$isAnySimSecure$1$callback$1 mobileConnectionsRepositoryImpl$isAnySimSecure$1$callback$1 = new MobileConnectionsRepositoryImpl$isAnySimSecure$1$callback$1();
                mobileConnectionsRepositoryImpl$isAnySimSecure$1$callback$1.this$0 = mobileConnectionsRepositoryImpl;
                mobileConnectionsRepositoryImpl$isAnySimSecure$1$callback$1.$$this$conflatedCallbackFlow = producerScope;
                VarHandle.storeStoreFence();
                mobileConnectionsRepositoryImpl.keyguardUpdateMonitor.registerCallback(mobileConnectionsRepositoryImpl$isAnySimSecure$1$callback$1);
                ProducerCoroutine producerCoroutine = (ProducerCoroutine) producerScope;
                producerCoroutine.mo2676trySendJP2dKIU(Boolean.FALSE);
                MobileConnectionsRepositoryImpl mobileConnectionsRepositoryImpl2 = MobileConnectionsRepositoryImpl.this;
                MobileConnectionsRepositoryImpl$isAnySimSecure$1$$ExternalSyntheticLambda0 mobileConnectionsRepositoryImpl$isAnySimSecure$1$$ExternalSyntheticLambda0 = new MobileConnectionsRepositoryImpl$isAnySimSecure$1$$ExternalSyntheticLambda0(0);
                mobileConnectionsRepositoryImpl$isAnySimSecure$1$$ExternalSyntheticLambda0.f$0 = mobileConnectionsRepositoryImpl2;
                mobileConnectionsRepositoryImpl$isAnySimSecure$1$$ExternalSyntheticLambda0.f$1 = mobileConnectionsRepositoryImpl$isAnySimSecure$1$callback$1;
                VarHandle.storeStoreFence();
                this.L$0 = null;
                this.L$1 = null;
                this.label = 1;
                if (ProduceKt.awaitClose(producerCoroutine, mobileConnectionsRepositoryImpl$isAnySimSecure$1$$ExternalSyntheticLambda0, this) == coroutineSingletons) {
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

    /* JADX INFO: renamed from: com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.MobileConnectionsRepositoryImpl$isDeviceEmergencyCallCapable$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C07961 extends SuspendLambda implements Function2 {
        int label;

        public C07961(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return MobileConnectionsRepositoryImpl.this.new C07961(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C07961) create((Unit) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (!MobileConnectionsRepositoryImpl.this.context.getPackageManager().hasSystemFeature("android.hardware.telephony.radio.access")) {
                return Boolean.FALSE;
            }
            boolean z = false;
            IntRange intRangeUntil = RangesKt.until(0, MobileConnectionsRepositoryImpl.this.telephonyManager.getActiveModemCount());
            MobileConnectionsRepositoryImpl mobileConnectionsRepositoryImpl = MobileConnectionsRepositoryImpl.this;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(intRangeUntil, 10));
            Iterator it = intRangeUntil.iterator();
            while (it.hasNext()) {
                arrayList.add(mobileConnectionsRepositoryImpl.telephonyManager.getServiceStateForSlot(((IntIterator) it).nextInt()));
            }
            if (!arrayList.isEmpty()) {
                int size = arrayList.size();
                int i = 0;
                while (true) {
                    if (i >= size) {
                        break;
                    }
                    Object obj2 = arrayList.get(i);
                    i++;
                    ServiceState serviceState = (ServiceState) obj2;
                    if (serviceState != null && serviceState.isEmergencyOnly()) {
                        z = true;
                        break;
                    }
                }
            }
            return Boolean.valueOf(z);
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.MobileConnectionsRepositoryImpl$isInEcmMode$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C07971 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        public C07971(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
            return MobileConnectionsRepositoryImpl.this.isInEcmMode(this);
        }
    }

    public MobileConnectionsRepositoryImpl(ConnectivityRepositoryImpl connectivityRepositoryImpl, SubscriptionManager subscriptionManager, SubscriptionManagerProxyImpl subscriptionManagerProxyImpl, TelephonyManager telephonyManager, MobileInputLogger mobileInputLogger, TableLogBuffer tableLogBuffer, MobileMappingsProxyImpl mobileMappingsProxyImpl, BroadcastDispatcher broadcastDispatcher, Context context, CoroutineDispatcher coroutineDispatcher, CoroutineScope coroutineScope, CoroutineDispatcher coroutineDispatcher2, AirplaneModeRepositoryImpl airplaneModeRepositoryImpl, WifiRepository wifiRepository, FullMobileConnectionRepository.Factory factory, KeyguardUpdateMonitor keyguardUpdateMonitor, DumpManager dumpManager) {
        this.subscriptionManager = subscriptionManager;
        this.subscriptionManagerProxy = subscriptionManagerProxyImpl;
        this.telephonyManager = telephonyManager;
        this.logger = mobileInputLogger;
        this.context = context;
        this.bgDispatcher = coroutineDispatcher;
        this.fullMobileRepoFactory = factory;
        this.keyguardUpdateMonitor = keyguardUpdateMonitor;
        this.defaultNetworkName = new NetworkNameModel.Default(context.getString(R.string.lockscreen_glogin_password_hint));
        this.networkNameSeparator = context.getString(com.android.wm.shell.R.string.status_bar_network_name_separator);
        dumpManager.registerNormalDumpable("MobileConnectionsRepository", this);
        ReadonlyStateFlow readonlyStateFlowStateIn = FlowKt.stateIn(DiffableExtensionsKt.logDiffsForTable(FlowKt.distinctUntilChanged(FlowKt.combine(wifiRepository.getWifiNetwork(), connectivityRepositoryImpl.defaultConnections, airplaneModeRepositoryImpl.isAirplaneMode, new MobileConnectionsRepositoryImpl$carrierMergedSubId$1(4, null))), tableLogBuffer, "Repo", "carrierMergedSubId", (Integer) null), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), null);
        this.carrierMergedSubId = readonlyStateFlowStateIn;
        Flow flowFlowOn = FlowKt.flowOn(FlowConflatedKt.conflatedCallbackFlow(new MobileConnectionsRepositoryImpl$mobileSubscriptionsChangeEvent$1(this, null)), coroutineDispatcher);
        final int i = 0;
        FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1 flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1OnStart = FlowKt.onStart(BroadcastDispatcher.broadcastFlow$default(broadcastDispatcher, new IntentFilter("android.intent.action.SERVICE_STATE"), null, new Function2() { // from class: com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.MobileConnectionsRepositoryImpl$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Intent intent = (Intent) obj;
                switch (i) {
                    case 0:
                        intent.getIntExtra("android.telephony.extra.SUBSCRIPTION_INDEX", -1);
                        return Unit.INSTANCE;
                    default:
                        int intExtra = intent.getIntExtra("subscription", -1);
                        if (intExtra == -1) {
                            return null;
                        }
                        return Integer.valueOf(intExtra);
                }
            }
        }, 14), new MobileConnectionsRepositoryImpl$serviceStateChangedEvent$2(2, null));
        this.serviceStateChangedEvent = flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1OnStart;
        SafeFlow safeFlowLogDiffsForTable = DiffableExtensionsKt.logDiffsForTable(FlowKt.distinctUntilChanged(FlowKt.flowOn(FlowKt.mapLatest(flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1OnStart, new C07961(null)), coroutineDispatcher)), tableLogBuffer, "Repo", "deviceEmergencyOnly", false);
        Boolean bool = Boolean.FALSE;
        this.isDeviceEmergencyCallCapable = FlowKt.stateIn(safeFlowLogDiffsForTable, coroutineScope, SharingStarted.Companion.Eagerly, bool);
        Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(FlowKt.onEach(FlowKt.mapLatest(FlowKt.merge(flowFlowOn, readonlyStateFlowStateIn), new MobileConnectionsRepositoryImpl$subscriptions$1(this, null)), new MobileConnectionsRepositoryImpl$subscriptions$2(this, null)));
        EmptyList emptyList = EmptyList.INSTANCE;
        this.subscriptions = FlowKt.stateIn(DiffableExtensionsKt.logDiffsForTable(flowDistinctUntilChanged, tableLogBuffer, "Repo", "subscriptions", emptyList), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), emptyList);
        ReadonlyStateFlow readonlyStateFlowStateIn2 = FlowKt.stateIn(DiffableExtensionsKt.logDiffsForTable(FlowKt.distinctUntilChanged(FlowKt.flowOn(FlowConflatedKt.conflatedCallbackFlow(new MobileConnectionsRepositoryImpl$activeMobileDataSubscriptionId$1(this, null)), coroutineDispatcher)), tableLogBuffer, "Repo", "activeSubId", (Integer) null), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), null);
        this.activeMobileDataSubscriptionId = readonlyStateFlowStateIn2;
        MobileConnectionsRepositoryImpl$special$$inlined$map$1 mobileConnectionsRepositoryImpl$special$$inlined$map$1 = new MobileConnectionsRepositoryImpl$special$$inlined$map$1(i);
        mobileConnectionsRepositoryImpl$special$$inlined$map$1.$this_unsafeTransform$inlined = readonlyStateFlowStateIn2;
        mobileConnectionsRepositoryImpl$special$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.activeMobileDataRepository = FlowKt.stateIn(mobileConnectionsRepositoryImpl$special$$inlined$map$1, coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), null);
        final int i2 = 1;
        ReadonlyStateFlow readonlyStateFlowStateIn3 = FlowKt.stateIn(FlowKt.onStart(DiffableExtensionsKt.logDiffsForTable(FlowKt.distinctUntilChanged(BroadcastDispatcher.broadcastFlow$default(broadcastDispatcher, new IntentFilter("android.intent.action.ACTION_DEFAULT_DATA_SUBSCRIPTION_CHANGED"), null, new Function2() { // from class: com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.MobileConnectionsRepositoryImpl$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Intent intent = (Intent) obj;
                switch (i2) {
                    case 0:
                        intent.getIntExtra("android.telephony.extra.SUBSCRIPTION_INDEX", -1);
                        return Unit.INSTANCE;
                    default:
                        int intExtra = intent.getIntExtra("subscription", -1);
                        if (intExtra == -1) {
                            return null;
                        }
                        return Integer.valueOf(intExtra);
                }
            }
        }, 14)), tableLogBuffer, "Repo", "defaultSubId", (Integer) null), new MobileConnectionsRepositoryImpl$defaultDataSubId$2(this, null)), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), null);
        this.defaultDataSubId = readonlyStateFlowStateIn3;
        FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1 flowKt__TransformKt$onEach$$inlined$unsafeTransform$1OnEach = FlowKt.onEach(BroadcastDispatcher.broadcastFlow$default(broadcastDispatcher, new IntentFilter("android.telephony.action.CARRIER_CONFIG_CHANGED"), null, 14), new MobileConnectionsRepositoryImpl$carrierConfigChangedEvent$1(this, null));
        this.carrierConfigChangedEvent = flowKt__TransformKt$onEach$$inlined$unsafeTransform$1OnEach;
        ReadonlyStateFlow readonlyStateFlowStateIn4 = FlowKt.stateIn(FlowKt.onEach(FlowKt.distinctUntilChanged(FlowKt.mapLatest(FlowKt.onStart(FlowKt.merge(readonlyStateFlowStateIn3, flowKt__TransformKt$onEach$$inlined$unsafeTransform$1OnEach), new MobileConnectionsRepositoryImpl$defaultDataSubRatConfig$1(2, null)), new MobileConnectionsRepositoryImpl$defaultDataSubRatConfig$2(this, null))), new MobileConnectionsRepositoryImpl$defaultDataSubRatConfig$3(this, null)), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), MobileMappings.Config.readConfig(context));
        this.defaultDataSubRatConfig = readonlyStateFlowStateIn4;
        MobileConnectionsRepositoryImpl$special$$inlined$map$2 mobileConnectionsRepositoryImpl$special$$inlined$map$2 = new MobileConnectionsRepositoryImpl$special$$inlined$map$2(0);
        mobileConnectionsRepositoryImpl$special$$inlined$map$2.$this_unsafeTransform$inlined = readonlyStateFlowStateIn4;
        mobileConnectionsRepositoryImpl$special$$inlined$map$2.$mobileMappingsProxy$inlined = mobileMappingsProxyImpl;
        VarHandle.storeStoreFence();
        this.defaultMobileIconMapping = FlowKt.onEach(FlowKt.distinctUntilChanged(mobileConnectionsRepositoryImpl$special$$inlined$map$2), new MobileConnectionsRepositoryImpl$defaultMobileIconMapping$2(this, null));
        MobileConnectionsRepositoryImpl$special$$inlined$map$2 mobileConnectionsRepositoryImpl$special$$inlined$map$22 = new MobileConnectionsRepositoryImpl$special$$inlined$map$2(1);
        mobileConnectionsRepositoryImpl$special$$inlined$map$22.$this_unsafeTransform$inlined = readonlyStateFlowStateIn4;
        mobileConnectionsRepositoryImpl$special$$inlined$map$22.$mobileMappingsProxy$inlined = mobileMappingsProxyImpl;
        VarHandle.storeStoreFence();
        this.defaultMobileIconGroup = FlowKt.onEach(FlowKt.distinctUntilChanged(mobileConnectionsRepositoryImpl$special$$inlined$map$22), new MobileConnectionsRepositoryImpl$defaultMobileIconGroup$2(this, null));
        this.isAnySimSecure = FlowKt.distinctUntilChanged(DiffableExtensionsKt.logDiffsForTable(FlowKt.flowOn(FlowConflatedKt.conflatedCallbackFlow(new AnonymousClass1(null)), coroutineDispatcher2), tableLogBuffer, "Repo", "isAnySimSecure", false));
        ReadonlyStateFlow readonlyStateFlow = connectivityRepositoryImpl.defaultConnections;
        MobileConnectionsRepositoryImpl$special$$inlined$map$4 mobileConnectionsRepositoryImpl$special$$inlined$map$4 = new MobileConnectionsRepositoryImpl$special$$inlined$map$4(0);
        mobileConnectionsRepositoryImpl$special$$inlined$map$4.$this_unsafeTransform$inlined = readonlyStateFlow;
        VarHandle.storeStoreFence();
        this.mobileIsDefault = FlowKt.stateIn(DiffableExtensionsKt.logDiffsForTable(FlowKt.distinctUntilChanged(mobileConnectionsRepositoryImpl$special$$inlined$map$4), tableLogBuffer, "Repo", "mobileIsDefault", false), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), bool);
        MobileConnectionsRepositoryImpl$special$$inlined$map$4 mobileConnectionsRepositoryImpl$special$$inlined$map$42 = new MobileConnectionsRepositoryImpl$special$$inlined$map$4(1);
        mobileConnectionsRepositoryImpl$special$$inlined$map$42.$this_unsafeTransform$inlined = readonlyStateFlowStateIn;
        VarHandle.storeStoreFence();
        this.hasCarrierMergedConnection = FlowKt.stateIn(DiffableExtensionsKt.logDiffsForTable(FlowKt.distinctUntilChanged(mobileConnectionsRepositoryImpl$special$$inlined$map$42), tableLogBuffer, "Repo", "hasCarrierMergedConnection", false), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), bool);
        MobileConnectionsRepositoryImpl$special$$inlined$map$4 mobileConnectionsRepositoryImpl$special$$inlined$map$43 = new MobileConnectionsRepositoryImpl$special$$inlined$map$4(2);
        mobileConnectionsRepositoryImpl$special$$inlined$map$43.$this_unsafeTransform$inlined = readonlyStateFlow;
        VarHandle.storeStoreFence();
        this.defaultConnectionIsValidated = FlowKt.stateIn(DiffableExtensionsKt.logDiffsForTable(FlowKt.distinctUntilChanged(mobileConnectionsRepositoryImpl$special$$inlined$map$43), tableLogBuffer, "", "defaultConnectionIsValidated", false), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), bool);
        SafeFlow safeFlowPairwise = com.android.systemui.util.kotlin.FlowKt.pairwise(readonlyStateFlowStateIn2);
        MobileConnectionsRepositoryImpl$special$$inlined$map$1 mobileConnectionsRepositoryImpl$special$$inlined$map$12 = new MobileConnectionsRepositoryImpl$special$$inlined$map$1(1);
        mobileConnectionsRepositoryImpl$special$$inlined$map$12.$this_unsafeTransform$inlined = safeFlowPairwise;
        mobileConnectionsRepositoryImpl$special$$inlined$map$12.this$0 = this;
        VarHandle.storeStoreFence();
        this.activeSubChangedInGroupEvent = FlowKt.flowOn(mobileConnectionsRepositoryImpl$special$$inlined$map$12, coroutineDispatcher);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object access$fetchSubscriptionsList(com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.MobileConnectionsRepositoryImpl r5, kotlin.coroutines.jvm.internal.ContinuationImpl r6) throws java.lang.Throwable {
        /*
            r5.getClass()
            boolean r0 = r6 instanceof com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.MobileConnectionsRepositoryImpl$fetchSubscriptionsList$1
            if (r0 == 0) goto L16
            r0 = r6
            com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.MobileConnectionsRepositoryImpl$fetchSubscriptionsList$1 r0 = (com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.MobileConnectionsRepositoryImpl$fetchSubscriptionsList$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.label = r1
            goto L1b
        L16:
            com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.MobileConnectionsRepositoryImpl$fetchSubscriptionsList$1 r0 = new com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.MobileConnectionsRepositoryImpl$fetchSubscriptionsList$1
            r0.<init>(r5, r6)
        L1b:
            java.lang.Object r6 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L32
            if (r2 != r3) goto L2a
            kotlin.ResultKt.throwOnFailure(r6)
            return r6
        L2a:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L32:
            kotlin.ResultKt.throwOnFailure(r6)
            kotlinx.coroutines.CoroutineDispatcher r6 = r5.bgDispatcher
            com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.MobileConnectionsRepositoryImpl$fetchSubscriptionsList$2 r2 = new com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.MobileConnectionsRepositoryImpl$fetchSubscriptionsList$2
            r4 = 0
            r2.<init>(r5, r4)
            r0.label = r3
            java.lang.Object r5 = kotlinx.coroutines.BuildersKt.withContext(r6, r2, r0)
            if (r5 != r1) goto L46
            return r1
        L46:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.MobileConnectionsRepositoryImpl.access$fetchSubscriptionsList(com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.MobileConnectionsRepositoryImpl, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public final FullMobileConnectionRepository createRepositoryForSubId(int i) {
        Integer num = (Integer) this.carrierMergedSubId.$$delegate_0.getValue();
        boolean z = num != null && i == num.intValue();
        MobileConnectionsRepositoryImpl$subscriptionModelForSubId$$inlined$map$1 mobileConnectionsRepositoryImpl$subscriptionModelForSubId$$inlined$map$1 = new MobileConnectionsRepositoryImpl$subscriptionModelForSubId$$inlined$map$1();
        mobileConnectionsRepositoryImpl$subscriptionModelForSubId$$inlined$map$1.$this_unsafeTransform$inlined = this.subscriptions;
        mobileConnectionsRepositoryImpl$subscriptionModelForSubId$$inlined$map$1.$subId$inlined = i;
        VarHandle.storeStoreFence();
        FullMobileConnectionRepository.Factory factory = this.fullMobileRepoFactory;
        TableLogBuffer orCreate = factory.logFactory.getOrCreate(100, "MobileConnectionLog[" + i + "]");
        CoroutineScope coroutineScope = factory.scope;
        MobileConnectionRepositoryImpl.Factory factory2 = factory.mobileRepoFactory;
        CarrierMergedConnectionRepository.Factory factory3 = factory.carrierMergedRepoFactory;
        FullMobileConnectionRepository fullMobileConnectionRepository = new FullMobileConnectionRepository();
        fullMobileConnectionRepository.subId = i;
        fullMobileConnectionRepository.tableLogBuffer = orCreate;
        fullMobileConnectionRepository.defaultNetworkName = this.defaultNetworkName;
        fullMobileConnectionRepository.networkNameSeparator = this.networkNameSeparator;
        fullMobileConnectionRepository.mobileRepoFactory = factory2;
        fullMobileConnectionRepository.carrierMergedRepoFactory = factory3;
        StateFlowImpl stateFlowImplMutableStateFlow = StateFlowKt.MutableStateFlow(Boolean.valueOf(z));
        fullMobileConnectionRepository._isCarrierMerged = stateFlowImplMutableStateFlow;
        ReadonlyStateFlow readonlyStateFlowStateIn = FlowKt.stateIn(DiffableExtensionsKt.logDiffsForTable(stateFlowImplMutableStateFlow, orCreate, "", "isCarrierMerged", z), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), Boolean.valueOf(z));
        fullMobileConnectionRepository.isCarrierMerged = readonlyStateFlowStateIn;
        FullMobileConnectionRepository$$ExternalSyntheticLambda0 fullMobileConnectionRepository$$ExternalSyntheticLambda0 = new FullMobileConnectionRepository$$ExternalSyntheticLambda0();
        fullMobileConnectionRepository$$ExternalSyntheticLambda0.f$0 = fullMobileConnectionRepository;
        fullMobileConnectionRepository$$ExternalSyntheticLambda0.f$1 = mobileConnectionsRepositoryImpl$subscriptionModelForSubId$$inlined$map$1;
        VarHandle.storeStoreFence();
        Lazy lazy = LazyKt__LazyJVMKt.lazy(fullMobileConnectionRepository$$ExternalSyntheticLambda0);
        fullMobileConnectionRepository.mobileRepo$delegate = lazy;
        FullMobileConnectionRepository$$ExternalSyntheticLambda1 fullMobileConnectionRepository$$ExternalSyntheticLambda1 = new FullMobileConnectionRepository$$ExternalSyntheticLambda1();
        fullMobileConnectionRepository$$ExternalSyntheticLambda1.f$0 = fullMobileConnectionRepository;
        VarHandle.storeStoreFence();
        Lazy lazy2 = LazyKt__LazyJVMKt.lazy(fullMobileConnectionRepository$$ExternalSyntheticLambda1);
        fullMobileConnectionRepository.carrierMergedRepo$delegate = lazy2;
        ReadonlyStateFlow readonlyStateFlowStateIn2 = FlowKt.stateIn(FlowKt.mapLatest(readonlyStateFlowStateIn, new FullMobileConnectionRepository$activeRepo$1$1(fullMobileConnectionRepository, null)), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), z ? (MobileConnectionRepository) lazy2.getValue() : (MobileConnectionRepository) lazy.getValue());
        StateFlow stateFlow = readonlyStateFlowStateIn2.$$delegate_0;
        fullMobileConnectionRepository.activeRepo = readonlyStateFlowStateIn2;
        fullMobileConnectionRepository.carrierId = FlowKt.stateIn(FlowKt.transformLatest(readonlyStateFlowStateIn2, new FullMobileConnectionRepository$special$$inlined$flatMapLatest$1(3, null)), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), ((MobileConnectionRepository) stateFlow.getValue()).getCarrierId().getValue());
        fullMobileConnectionRepository.cdmaRoaming = FlowKt.stateIn(FlowKt.transformLatest(readonlyStateFlowStateIn2, new FullMobileConnectionRepository$special$$inlined$flatMapLatest$2(3, null)), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), ((MobileConnectionRepository) stateFlow.getValue()).getCdmaRoaming().getValue());
        fullMobileConnectionRepository.isEmergencyOnly = FlowKt.stateIn(DiffableExtensionsKt.logDiffsForTable(FlowKt.transformLatest(readonlyStateFlowStateIn2, new FullMobileConnectionRepository$special$$inlined$flatMapLatest$3(3, null)), orCreate, "", "emergencyOnly", ((Boolean) ((MobileConnectionRepository) stateFlow.getValue()).isEmergencyOnly().getValue()).booleanValue()), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), ((MobileConnectionRepository) stateFlow.getValue()).isEmergencyOnly().getValue());
        fullMobileConnectionRepository.isRoaming = FlowKt.stateIn(DiffableExtensionsKt.logDiffsForTable(FlowKt.transformLatest(readonlyStateFlowStateIn2, new FullMobileConnectionRepository$special$$inlined$flatMapLatest$4(3, null)), orCreate, "", "roaming", ((Boolean) ((MobileConnectionRepository) stateFlow.getValue()).isRoaming().getValue()).booleanValue()), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), ((MobileConnectionRepository) stateFlow.getValue()).isRoaming().getValue());
        fullMobileConnectionRepository.operatorAlphaShort = FlowKt.stateIn(DiffableExtensionsKt.logDiffsForTable(FlowKt.transformLatest(readonlyStateFlowStateIn2, new FullMobileConnectionRepository$special$$inlined$flatMapLatest$5(3, null)), orCreate, "", "operatorName", (String) ((MobileConnectionRepository) stateFlow.getValue()).getOperatorAlphaShort().getValue()), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), ((MobileConnectionRepository) stateFlow.getValue()).getOperatorAlphaShort().getValue());
        fullMobileConnectionRepository.isInService = FlowKt.stateIn(DiffableExtensionsKt.logDiffsForTable(FlowKt.transformLatest(readonlyStateFlowStateIn2, new FullMobileConnectionRepository$special$$inlined$flatMapLatest$6(3, null)), orCreate, "", "isInService", ((Boolean) ((MobileConnectionRepository) stateFlow.getValue()).isInService().getValue()).booleanValue()), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), ((MobileConnectionRepository) stateFlow.getValue()).isInService().getValue());
        fullMobileConnectionRepository.isNonTerrestrial = FlowKt.stateIn(DiffableExtensionsKt.logDiffsForTable(FlowKt.transformLatest(readonlyStateFlowStateIn2, new FullMobileConnectionRepository$special$$inlined$flatMapLatest$7(3, null)), orCreate, "", "isNtn", ((Boolean) ((MobileConnectionRepository) stateFlow.getValue()).isNonTerrestrial().getValue()).booleanValue()), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), ((MobileConnectionRepository) stateFlow.getValue()).isNonTerrestrial().getValue());
        fullMobileConnectionRepository.isGsm = FlowKt.stateIn(DiffableExtensionsKt.logDiffsForTable(FlowKt.transformLatest(readonlyStateFlowStateIn2, new FullMobileConnectionRepository$special$$inlined$flatMapLatest$8(3, null)), orCreate, "", "isGsm", ((Boolean) ((MobileConnectionRepository) stateFlow.getValue()).isGsm().getValue()).booleanValue()), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), ((MobileConnectionRepository) stateFlow.getValue()).isGsm().getValue());
        fullMobileConnectionRepository.cdmaLevel = FlowKt.stateIn(DiffableExtensionsKt.logDiffsForTable(FlowKt.transformLatest(readonlyStateFlowStateIn2, new FullMobileConnectionRepository$special$$inlined$flatMapLatest$9(3, null)), orCreate, "cdmaLevel", ((Number) ((MobileConnectionRepository) stateFlow.getValue()).getCdmaLevel().getValue()).intValue()), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), ((MobileConnectionRepository) stateFlow.getValue()).getCdmaLevel().getValue());
        fullMobileConnectionRepository.primaryLevel = FlowKt.stateIn(DiffableExtensionsKt.logDiffsForTable(FlowKt.transformLatest(readonlyStateFlowStateIn2, new FullMobileConnectionRepository$special$$inlined$flatMapLatest$10(3, null)), orCreate, "primaryLevel", ((Number) ((MobileConnectionRepository) stateFlow.getValue()).getPrimaryLevel().getValue()).intValue()), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), ((MobileConnectionRepository) stateFlow.getValue()).getPrimaryLevel().getValue());
        fullMobileConnectionRepository.satelliteLevel = FlowKt.stateIn(DiffableExtensionsKt.logDiffsForTable(FlowKt.transformLatest(readonlyStateFlowStateIn2, new FullMobileConnectionRepository$special$$inlined$flatMapLatest$11(3, null)), orCreate, "satelliteLevel", ((Number) ((MobileConnectionRepository) stateFlow.getValue()).getSatelliteLevel().getValue()).intValue()), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), ((MobileConnectionRepository) stateFlow.getValue()).getSatelliteLevel().getValue());
        fullMobileConnectionRepository.dataConnectionState = FlowKt.stateIn(DiffableExtensionsKt.logDiffsForTable(FlowKt.transformLatest(readonlyStateFlowStateIn2, new FullMobileConnectionRepository$special$$inlined$flatMapLatest$12(3, null)), orCreate, "", (Diffable) ((MobileConnectionRepository) stateFlow.getValue()).getDataConnectionState().getValue()), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), ((MobileConnectionRepository) stateFlow.getValue()).getDataConnectionState().getValue());
        fullMobileConnectionRepository.dataActivityDirection = FlowKt.stateIn(DiffableExtensionsKt.logDiffsForTable(FlowKt.transformLatest(readonlyStateFlowStateIn2, new FullMobileConnectionRepository$special$$inlined$flatMapLatest$13(3, null)), orCreate, "", (Diffable) ((MobileConnectionRepository) stateFlow.getValue()).getDataActivityDirection().getValue()), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), ((MobileConnectionRepository) stateFlow.getValue()).getDataActivityDirection().getValue());
        fullMobileConnectionRepository.carrierNetworkChangeActive = FlowKt.stateIn(DiffableExtensionsKt.logDiffsForTable(FlowKt.transformLatest(readonlyStateFlowStateIn2, new FullMobileConnectionRepository$special$$inlined$flatMapLatest$14(3, null)), orCreate, "", "carrierNetworkChangeActive", ((Boolean) ((MobileConnectionRepository) stateFlow.getValue()).getCarrierNetworkChangeActive().getValue()).booleanValue()), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), ((MobileConnectionRepository) stateFlow.getValue()).getCarrierNetworkChangeActive().getValue());
        fullMobileConnectionRepository.resolvedNetworkType = FlowKt.stateIn(DiffableExtensionsKt.logDiffsForTable(FlowKt.transformLatest(readonlyStateFlowStateIn2, new FullMobileConnectionRepository$special$$inlined$flatMapLatest$15(3, null)), orCreate, "", (Diffable) ((MobileConnectionRepository) stateFlow.getValue()).getResolvedNetworkType().getValue()), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), ((MobileConnectionRepository) stateFlow.getValue()).getResolvedNetworkType().getValue());
        fullMobileConnectionRepository.dataEnabled = FlowKt.stateIn(DiffableExtensionsKt.logDiffsForTable(FlowKt.transformLatest(readonlyStateFlowStateIn2, new FullMobileConnectionRepository$special$$inlined$flatMapLatest$16(3, null)), orCreate, "", "dataEnabled", ((Boolean) ((MobileConnectionRepository) stateFlow.getValue()).getDataEnabled().getValue()).booleanValue()), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), ((MobileConnectionRepository) stateFlow.getValue()).getDataEnabled().getValue());
        fullMobileConnectionRepository.inflateSignalStrength = FlowKt.stateIn(DiffableExtensionsKt.logDiffsForTable(FlowKt.transformLatest(readonlyStateFlowStateIn2, new FullMobileConnectionRepository$special$$inlined$flatMapLatest$17(3, null)), orCreate, "", "inflate", ((Boolean) ((MobileConnectionRepository) stateFlow.getValue()).getInflateSignalStrength().getValue()).booleanValue()), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), ((MobileConnectionRepository) stateFlow.getValue()).getInflateSignalStrength().getValue());
        fullMobileConnectionRepository.allowNetworkSliceIndicator = FlowKt.stateIn(DiffableExtensionsKt.logDiffsForTable(FlowKt.transformLatest(readonlyStateFlowStateIn2, new FullMobileConnectionRepository$special$$inlined$flatMapLatest$18(3, null)), orCreate, "", "allowSlice", ((Boolean) ((MobileConnectionRepository) stateFlow.getValue()).getAllowNetworkSliceIndicator().getValue()).booleanValue()), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), ((MobileConnectionRepository) stateFlow.getValue()).getAllowNetworkSliceIndicator().getValue());
        fullMobileConnectionRepository.numberOfLevels = FlowKt.stateIn(FlowKt.transformLatest(readonlyStateFlowStateIn2, new FullMobileConnectionRepository$special$$inlined$flatMapLatest$19(3, null)), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), ((MobileConnectionRepository) stateFlow.getValue()).getNumberOfLevels().getValue());
        fullMobileConnectionRepository.networkName = FlowKt.stateIn(DiffableExtensionsKt.logDiffsForTable(FlowKt.transformLatest(readonlyStateFlowStateIn2, new FullMobileConnectionRepository$special$$inlined$flatMapLatest$20(3, null)), orCreate, "intent", (Diffable) ((MobileConnectionRepository) stateFlow.getValue()).getNetworkName().getValue()), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), ((MobileConnectionRepository) stateFlow.getValue()).getNetworkName().getValue());
        fullMobileConnectionRepository.carrierName = FlowKt.stateIn(DiffableExtensionsKt.logDiffsForTable(FlowKt.transformLatest(readonlyStateFlowStateIn2, new FullMobileConnectionRepository$special$$inlined$flatMapLatest$21(3, null)), orCreate, "sub", (Diffable) ((MobileConnectionRepository) stateFlow.getValue()).getCarrierName().getValue()), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), ((MobileConnectionRepository) stateFlow.getValue()).getCarrierName().getValue());
        fullMobileConnectionRepository.isAllowedDuringAirplaneMode = FlowKt.stateIn(FlowKt.transformLatest(readonlyStateFlowStateIn2, new FullMobileConnectionRepository$special$$inlined$flatMapLatest$22(3, null)), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), ((MobileConnectionRepository) stateFlow.getValue()).isAllowedDuringAirplaneMode().getValue());
        fullMobileConnectionRepository.hasPrioritizedNetworkCapabilities = FlowKt.stateIn(FlowKt.transformLatest(readonlyStateFlowStateIn2, new FullMobileConnectionRepository$special$$inlined$flatMapLatest$23(3, null)), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), ((MobileConnectionRepository) stateFlow.getValue()).getHasPrioritizedNetworkCapabilities().getValue());
        VarHandle.storeStoreFence();
        return fullMobileConnectionRepository;
    }

    @Override // com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        IndentingPrintWriter indentingPrintWriter = new IndentingPrintWriter(printWriter, " ");
        indentingPrintWriter.println("Connection cache:");
        indentingPrintWriter.increaseIndent();
        for (Map.Entry entry : this.subIdRepositoryCache.entrySet()) {
            entry.getClass();
            indentingPrintWriter.println(((Integer) entry.getKey()) + ": " + ((WeakReference) entry.getValue()).get());
        }
        indentingPrintWriter.decreaseIndent();
        indentingPrintWriter.println("Connections (" + this.subIdRepositoryCache.size() + " total):");
        indentingPrintWriter.increaseIndent();
        Iterator it = this.subIdRepositoryCache.values().iterator();
        while (it.hasNext()) {
            FullMobileConnectionRepository fullMobileConnectionRepository = (FullMobileConnectionRepository) ((WeakReference) it.next()).get();
            if (fullMobileConnectionRepository != null) {
                IndentingPrintWriter indentingPrintWriter2 = new IndentingPrintWriter(indentingPrintWriter, "  ");
                indentingPrintWriter2.println("MobileConnectionRepository[" + fullMobileConnectionRepository.subId + "]");
                indentingPrintWriter2.increaseIndent();
                indentingPrintWriter2.println("carrierMerged=" + fullMobileConnectionRepository._isCarrierMerged.getValue());
                indentingPrintWriter2.print("Type (cellular or carrier merged): ");
                ReadonlyStateFlow readonlyStateFlow = fullMobileConnectionRepository.activeRepo;
                MobileConnectionRepository mobileConnectionRepository = (MobileConnectionRepository) readonlyStateFlow.$$delegate_0.getValue();
                if (mobileConnectionRepository instanceof CarrierMergedConnectionRepository) {
                    indentingPrintWriter2.println("Carrier merged");
                } else if (mobileConnectionRepository instanceof MobileConnectionRepositoryImpl) {
                    indentingPrintWriter2.println("Cellular");
                }
                indentingPrintWriter2.increaseIndent();
                indentingPrintWriter2.println("Provider: " + readonlyStateFlow.$$delegate_0.getValue());
                indentingPrintWriter2.decreaseIndent();
                indentingPrintWriter2.decreaseIndent();
            }
        }
        indentingPrintWriter.decreaseIndent();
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
        return this.keyguardUpdateMonitor.isSimPinSecure();
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionsRepository
    public final StateFlow getMobileIsDefault() {
        return this.mobileIsDefault;
    }

    public final FullMobileConnectionRepository getOrCreateRepoForSubId(int i) {
        FullMobileConnectionRepository fullMobileConnectionRepositoryCreateRepositoryForSubId;
        synchronized (this.subIdRepositoryCache) {
            try {
                WeakReference weakReference = (WeakReference) this.subIdRepositoryCache.get(Integer.valueOf(i));
                if (weakReference == null || (fullMobileConnectionRepositoryCreateRepositoryForSubId = (FullMobileConnectionRepository) weakReference.get()) == null) {
                    fullMobileConnectionRepositoryCreateRepositoryForSubId = createRepositoryForSubId(i);
                    this.subIdRepositoryCache.put(Integer.valueOf(i), new WeakReference(fullMobileConnectionRepositoryCreateRepositoryForSubId));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return fullMobileConnectionRepositoryCreateRepositoryForSubId;
    }

    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionsRepository
    public final MobileConnectionRepository getRepoForSubId(int i) {
        return getOrCreateRepoForSubId(i);
    }

    public final ConcurrentHashMap getSubIdRepoCache() {
        return this.subIdRepositoryCache;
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

    /* JADX WARN: Code restructure failed: missing block: B:30:0x00a1, code lost:
    
        if (((java.lang.Boolean) r9).booleanValue() == false) goto L24;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x0098 -> B:29:0x009b). Please report as a decompilation issue!!! */
    @Override // com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionsRepository
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object isInEcmMode(kotlin.coroutines.Continuation r9) {
        /*
            r8 = this;
            boolean r0 = r9 instanceof com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.MobileConnectionsRepositoryImpl.C07971
            if (r0 == 0) goto L13
            r0 = r9
            com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.MobileConnectionsRepositoryImpl$isInEcmMode$1 r0 = (com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.MobileConnectionsRepositoryImpl.C07971) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L1a
        L13:
            com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.MobileConnectionsRepositoryImpl$isInEcmMode$1 r0 = new com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.MobileConnectionsRepositoryImpl$isInEcmMode$1
            kotlin.coroutines.jvm.internal.ContinuationImpl r9 = (kotlin.coroutines.jvm.internal.ContinuationImpl) r9
            r0.<init>(r9)
        L1a:
            java.lang.Object r9 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L46
            if (r2 != r3) goto L3e
            int r2 = r0.I$1
            int r5 = r0.I$0
            java.lang.Object r6 = r0.L$4
            com.android.systemui.statusbar.pipeline.mobile.data.model.SubscriptionModel r6 = (com.android.systemui.statusbar.pipeline.mobile.data.model.SubscriptionModel) r6
            java.lang.Object r6 = r0.L$2
            java.util.Iterator r6 = (java.util.Iterator) r6
            java.lang.Object r7 = r0.L$1
            java.lang.Iterable r7 = (java.lang.Iterable) r7
            java.lang.Object r7 = r0.L$0
            java.util.List r7 = (java.util.List) r7
            kotlin.ResultKt.throwOnFailure(r9)
            goto L9b
        L3e:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L46:
            kotlin.ResultKt.throwOnFailure(r9)
            android.telephony.TelephonyManager r9 = r8.telephonyManager
            boolean r9 = r9.getEmergencyCallbackMode()
            if (r9 == 0) goto L54
            java.lang.Boolean r8 = java.lang.Boolean.TRUE
            return r8
        L54:
            kotlinx.coroutines.flow.ReadonlyStateFlow r9 = r8.subscriptions
            kotlinx.coroutines.flow.StateFlow r9 = r9.$$delegate_0
            java.lang.Object r9 = r9.getValue()
            java.util.List r9 = (java.util.List) r9
            if (r9 == 0) goto L68
            boolean r2 = r9.isEmpty()
            if (r2 == 0) goto L68
        L66:
            r3 = r4
            goto La3
        L68:
            java.util.Iterator r9 = r9.iterator()
            r6 = r9
            r2 = r4
            r5 = r2
        L6f:
            boolean r9 = r6.hasNext()
            if (r9 == 0) goto L66
            java.lang.Object r9 = r6.next()
            com.android.systemui.statusbar.pipeline.mobile.data.model.SubscriptionModel r9 = (com.android.systemui.statusbar.pipeline.mobile.data.model.SubscriptionModel) r9
            int r9 = r9.subscriptionId
            com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.FullMobileConnectionRepository r9 = r8.getOrCreateRepoForSubId(r9)
            r7 = 0
            r0.L$0 = r7
            r0.L$1 = r7
            r0.L$2 = r6
            r0.L$3 = r7
            r0.L$4 = r7
            r0.I$0 = r5
            r0.I$1 = r2
            r0.I$2 = r4
            r0.label = r3
            java.lang.Object r9 = r9.isInEcmMode(r0)
            if (r9 != r1) goto L9b
            return r1
        L9b:
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r9 = r9.booleanValue()
            if (r9 == 0) goto L6f
        La3:
            java.lang.Boolean r8 = java.lang.Boolean.valueOf(r3)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.pipeline.mobile.data.repository.prod.MobileConnectionsRepositoryImpl.isInEcmMode(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
