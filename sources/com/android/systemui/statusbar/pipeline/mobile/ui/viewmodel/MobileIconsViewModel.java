package com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel;

import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.coroutines.TracingKt;
import com.android.systemui.log.table.DiffableExtensionsKt;
import com.android.systemui.log.table.TableLogBuffer;
import com.android.systemui.statusbar.phone.StatusBarLocation;
import com.android.systemui.statusbar.pipeline.airplane.domain.interactor.AirplaneModeInteractor;
import com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractor;
import com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconsInteractor;
import com.android.systemui.statusbar.pipeline.mobile.ui.MobileViewLogger;
import com.android.systemui.statusbar.pipeline.mobile.ui.VerboseMobileViewLogger;
import com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.ShadeCarrierGroupMobileIconViewModel;
import com.android.systemui.statusbar.pipeline.shared.ConnectivityConstants;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.KotlinNothingValueException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobImpl;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SafeFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StartedWhileSubscribed;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest;
import kotlinx.coroutines.internal.ContextScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MobileIconsViewModel {
    public final StateFlow activeMobileDataSubscriptionId;
    public final AirplaneModeInteractor airplaneModeInteractor;
    public final ConnectivityConstants constants;
    public final ReadonlyStateFlow firstMobileSubShowingNetworkTypeIcon;
    public final ReadonlyStateFlow firstMobileSubViewModel;
    public final SafeFlow iconsAreAllVisible;
    public final MobileIconsInteractor interactor;
    public final ReadonlyStateFlow isStackable;
    public final MobileViewLogger logger;
    public final ReadonlyStateFlow mobileSubViewModels;
    public final ConcurrentHashMap reuseCache = new ConcurrentHashMap();
    public final CoroutineScope scope;
    public final ReadonlyStateFlow subscriptionIdsFlow;
    public final VerboseMobileViewLogger verboseLogger;

    /* JADX INFO: renamed from: com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.MobileIconsViewModel$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        /* JADX INFO: renamed from: com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.MobileIconsViewModel$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class C04171 implements FlowCollector {
            public /* synthetic */ MobileIconsViewModel this$0;

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                CoroutineScope coroutineScope;
                List list = (List) obj;
                MobileIconsViewModel mobileIconsViewModel = this.this$0;
                Set setKeySet = mobileIconsViewModel.reuseCache.keySet();
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : setKeySet) {
                    if (!list.contains((Integer) obj2)) {
                        arrayList.add(obj2);
                    }
                }
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj3 = arrayList.get(i);
                    i++;
                    Pair pair = (Pair) mobileIconsViewModel.reuseCache.remove((Integer) obj3);
                    if (pair != null && (coroutineScope = (CoroutineScope) pair.getSecond()) != null) {
                        CoroutineScopeKt.cancel(coroutineScope, null);
                    }
                }
                return Unit.INSTANCE;
            }
        }

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return MobileIconsViewModel.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            return CoroutineSingletons.COROUTINE_SUSPENDED;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                MobileIconsViewModel mobileIconsViewModel = MobileIconsViewModel.this;
                ReadonlyStateFlow readonlyStateFlow = mobileIconsViewModel.subscriptionIdsFlow;
                C04171 c04171 = new C04171();
                c04171.this$0 = mobileIconsViewModel;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (readonlyStateFlow.$$delegate_0.collect(c04171, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            throw new KotlinNothingValueException();
        }
    }

    public MobileIconsViewModel(MobileViewLogger mobileViewLogger, VerboseMobileViewLogger verboseMobileViewLogger, MobileIconsInteractor mobileIconsInteractor, AirplaneModeInteractor airplaneModeInteractor, ConnectivityConstants connectivityConstants, TableLogBuffer tableLogBuffer, CoroutineScope coroutineScope) {
        this.logger = mobileViewLogger;
        this.verboseLogger = verboseMobileViewLogger;
        this.interactor = mobileIconsInteractor;
        this.airplaneModeInteractor = airplaneModeInteractor;
        this.constants = connectivityConstants;
        this.scope = coroutineScope;
        this.activeMobileDataSubscriptionId = mobileIconsInteractor.getActiveMobileDataSubscriptionId();
        ChannelFlowTransformLatest channelFlowTransformLatestMapLatest = FlowKt.mapLatest(mobileIconsInteractor.getFilteredSubscriptions(), new MobileIconsViewModel$subscriptionIdsFlow$1(2, null));
        StartedWhileSubscribed startedWhileSubscribedWhileSubscribed = SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L);
        EmptyList emptyList = EmptyList.INSTANCE;
        ReadonlyStateFlow readonlyStateFlowStateIn = FlowKt.stateIn(channelFlowTransformLatestMapLatest, coroutineScope, startedWhileSubscribedWhileSubscribed, emptyList);
        this.subscriptionIdsFlow = readonlyStateFlowStateIn;
        MobileIconsViewModel$special$$inlined$map$1 mobileIconsViewModel$special$$inlined$map$1 = new MobileIconsViewModel$special$$inlined$map$1();
        mobileIconsViewModel$special$$inlined$map$1.$this_unsafeTransform$inlined = readonlyStateFlowStateIn;
        mobileIconsViewModel$special$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        ReadonlyStateFlow readonlyStateFlowStateIn2 = FlowKt.stateIn(mobileIconsViewModel$special$$inlined$map$1, coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), emptyList);
        this.mobileSubViewModels = readonlyStateFlowStateIn2;
        MobileIconsViewModel$special$$inlined$map$2 mobileIconsViewModel$special$$inlined$map$2 = new MobileIconsViewModel$special$$inlined$map$2(0);
        mobileIconsViewModel$special$$inlined$map$2.$this_unsafeTransform$inlined = readonlyStateFlowStateIn2;
        VarHandle.storeStoreFence();
        ReadonlyStateFlow readonlyStateFlowStateIn3 = FlowKt.stateIn(mobileIconsViewModel$special$$inlined$map$2, coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), null);
        this.firstMobileSubViewModel = readonlyStateFlowStateIn3;
        ChannelFlowTransformLatest channelFlowTransformLatestTransformLatest = FlowKt.transformLatest(readonlyStateFlowStateIn3, new MobileIconsViewModel$special$$inlined$flatMapLatest$1(3, null));
        StartedWhileSubscribed startedWhileSubscribedWhileSubscribed2 = SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L);
        Boolean bool = Boolean.FALSE;
        this.firstMobileSubShowingNetworkTypeIcon = FlowKt.stateIn(channelFlowTransformLatestTransformLatest, coroutineScope, startedWhileSubscribedWhileSubscribed2, bool);
        SafeFlow safeFlowLogDiffsForTable = DiffableExtensionsKt.logDiffsForTable((Flow) FlowKt.transformLatest(readonlyStateFlowStateIn2, new MobileIconsViewModel$special$$inlined$flatMapLatest$2(3, null)), tableLogBuffer, "VM", "iconsAreAllVisible", false);
        this.iconsAreAllVisible = safeFlowLogDiffsForTable;
        this.isStackable = FlowKt.stateIn(DiffableExtensionsKt.logDiffsForTable((Flow) FlowKt.flowCombine(safeFlowLogDiffsForTable, mobileIconsInteractor.isStackable(), new MobileIconsViewModel$isStackable$1(3, null)), tableLogBuffer, "VM", "isStackable", false), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), bool);
        CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass1(null), 7);
    }

    public final MobileIconViewModelCommon commonViewModelForSub(int i) {
        ConcurrentHashMap concurrentHashMap = this.reuseCache;
        Integer numValueOf = Integer.valueOf(i);
        Object obj = concurrentHashMap.get(numValueOf);
        if (obj == null) {
            CoroutineContext coroutineContextNewTracingContext = TracingKt.newTracingContext("MobileIconViewModel");
            CoroutineScope coroutineScope = this.scope;
            ContextScope contextScopeCoroutineScope = CoroutineScopeKt.CoroutineScope(coroutineScope.getCoroutineContext().plus(new JobImpl((Job) coroutineScope.getCoroutineContext().get(Job.Key.$$INSTANCE))).plus(coroutineContextNewTracingContext));
            MobileIconInteractor mobileConnectionInteractorForSubId = this.interactor.getMobileConnectionInteractorForSubId(i);
            MobileIconViewModel mobileIconViewModel = new MobileIconViewModel();
            mobileIconViewModel.subscriptionId = i;
            MobileIconViewModel$$ExternalSyntheticLambda0 mobileIconViewModel$$ExternalSyntheticLambda0 = new MobileIconViewModel$$ExternalSyntheticLambda0();
            mobileIconViewModel$$ExternalSyntheticLambda0.f$0 = mobileIconViewModel;
            mobileIconViewModel$$ExternalSyntheticLambda0.f$1 = mobileConnectionInteractorForSubId;
            AirplaneModeInteractor airplaneModeInteractor = this.airplaneModeInteractor;
            mobileIconViewModel$$ExternalSyntheticLambda0.f$2 = airplaneModeInteractor;
            mobileIconViewModel$$ExternalSyntheticLambda0.f$3 = this.constants;
            mobileIconViewModel$$ExternalSyntheticLambda0.f$4 = contextScopeCoroutineScope;
            VarHandle.storeStoreFence();
            Lazy lazy = LazyKt__LazyJVMKt.lazy(mobileIconViewModel$$ExternalSyntheticLambda0);
            mobileIconViewModel.cellProvider$delegate = lazy;
            MobileIconViewModel$$ExternalSyntheticLambda1 mobileIconViewModel$$ExternalSyntheticLambda1 = new MobileIconViewModel$$ExternalSyntheticLambda1();
            mobileIconViewModel$$ExternalSyntheticLambda1.f$0 = mobileIconViewModel;
            mobileIconViewModel$$ExternalSyntheticLambda1.f$1 = airplaneModeInteractor;
            mobileIconViewModel$$ExternalSyntheticLambda1.f$2 = mobileConnectionInteractorForSubId;
            mobileIconViewModel$$ExternalSyntheticLambda1.f$3 = contextScopeCoroutineScope;
            VarHandle.storeStoreFence();
            mobileIconViewModel.satelliteProvider$delegate = LazyKt__LazyJVMKt.lazy(mobileIconViewModel$$ExternalSyntheticLambda1);
            ReadonlyStateFlow readonlyStateFlowStateIn = FlowKt.stateIn(FlowKt.mapLatest(mobileConnectionInteractorForSubId.isNonTerrestrial(), new MobileIconViewModel$vmProvider$1(mobileIconViewModel, null)), contextScopeCoroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), (CellularIconViewModel) lazy.getValue());
            mobileIconViewModel.vmProvider = readonlyStateFlowStateIn;
            mobileIconViewModel.isVisible = FlowKt.stateIn(FlowKt.transformLatest(readonlyStateFlowStateIn, new MobileIconViewModel$special$$inlined$flatMapLatest$1(3, null)), contextScopeCoroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), Boolean.FALSE);
            mobileIconViewModel.icon = FlowKt.transformLatest(readonlyStateFlowStateIn, new MobileIconViewModel$special$$inlined$flatMapLatest$2(3, null));
            mobileIconViewModel.contentDescription = FlowKt.transformLatest(readonlyStateFlowStateIn, new MobileIconViewModel$special$$inlined$flatMapLatest$3(3, null));
            mobileIconViewModel.roaming = FlowKt.transformLatest(readonlyStateFlowStateIn, new MobileIconViewModel$special$$inlined$flatMapLatest$4(3, null));
            mobileIconViewModel.networkTypeIcon = FlowKt.transformLatest(readonlyStateFlowStateIn, new MobileIconViewModel$special$$inlined$flatMapLatest$5(3, null));
            mobileIconViewModel.networkTypeBackground = FlowKt.stateIn(FlowKt.transformLatest(readonlyStateFlowStateIn, new MobileIconViewModel$special$$inlined$flatMapLatest$6(3, null)), contextScopeCoroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), null);
            mobileIconViewModel.activityInVisible = FlowKt.transformLatest(readonlyStateFlowStateIn, new MobileIconViewModel$special$$inlined$flatMapLatest$7(3, null));
            mobileIconViewModel.activityOutVisible = FlowKt.transformLatest(readonlyStateFlowStateIn, new MobileIconViewModel$special$$inlined$flatMapLatest$8(3, null));
            mobileIconViewModel.activityContainerVisible = FlowKt.transformLatest(readonlyStateFlowStateIn, new MobileIconViewModel$special$$inlined$flatMapLatest$9(3, null));
            VarHandle.storeStoreFence();
            Pair pair = new Pair(mobileIconViewModel, contextScopeCoroutineScope);
            Object objPutIfAbsent = concurrentHashMap.putIfAbsent(numValueOf, pair);
            obj = objPutIfAbsent == null ? pair : objPutIfAbsent;
        }
        return (MobileIconViewModelCommon) ((Pair) obj).getFirst();
    }

    public final LocationBasedMobileViewModel viewModelForSub(int i, StatusBarLocation statusBarLocation) {
        MobileIconViewModelCommon mobileIconViewModelCommonCommonViewModelForSub = commonViewModelForSub(i);
        MobileIconInteractor mobileConnectionInteractorForSubId = this.interactor.getMobileConnectionInteractorForSubId(i);
        int iOrdinal = statusBarLocation.ordinal();
        if (iOrdinal == 0) {
            return new HomeMobileIconViewModel(mobileIconViewModelCommonCommonViewModelForSub, StatusBarLocation.HOME, this.verboseLogger);
        }
        if (iOrdinal == 1) {
            return new KeyguardMobileIconViewModel(mobileIconViewModelCommonCommonViewModelForSub, StatusBarLocation.KEYGUARD, null);
        }
        if (iOrdinal == 2) {
            return new QsMobileIconViewModel(mobileIconViewModelCommonCommonViewModelForSub, StatusBarLocation.QS, null);
        }
        if (iOrdinal != 3) {
            throw new NoWhenBranchMatchedException();
        }
        ShadeCarrierGroupMobileIconViewModel shadeCarrierGroupMobileIconViewModel = new ShadeCarrierGroupMobileIconViewModel(mobileIconViewModelCommonCommonViewModelForSub, StatusBarLocation.SHADE_CARRIER_GROUP, null);
        Flow flowIsSingleCarrier = mobileConnectionInteractorForSubId.isSingleCarrier();
        shadeCarrierGroupMobileIconViewModel.carrierName = mobileConnectionInteractorForSubId.getCarrierName();
        shadeCarrierGroupMobileIconViewModel.isVisible = FlowKt.stateIn(FlowKt.flowCombine(mobileIconViewModelCommonCommonViewModelForSub.isVisible(), flowIsSingleCarrier, new ShadeCarrierGroupMobileIconViewModel.AnonymousClass1(3, null)), this.scope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), mobileIconViewModelCommonCommonViewModelForSub.isVisible().getValue());
        VarHandle.storeStoreFence();
        return shadeCarrierGroupMobileIconViewModel;
    }

    public static /* synthetic */ void getReuseCache$annotations() {
    }
}
