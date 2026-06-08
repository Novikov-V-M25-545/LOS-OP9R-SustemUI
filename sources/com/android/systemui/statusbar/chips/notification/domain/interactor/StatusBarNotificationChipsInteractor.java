package com.android.systemui.statusbar.chips.notification.domain.interactor;

import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.CoreStartable;
import com.android.systemui.activity.data.repository.ActivityManagerRepositoryImpl$createIsAppVisibleFlow$1$$ExternalSyntheticOutline0;
import com.android.systemui.dagger.DaggerReferenceGlobalRootComponent;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.log.core.Logger;
import com.android.systemui.statusbar.notification.domain.interactor.ActiveNotificationsInteractor;
import com.android.systemui.statusbar.notification.shared.ActiveNotificationModel;
import com.android.systemui.util.kotlin.FlowKt;
import com.android.systemui.util.kotlin.WithPrev;
import com.android.systemui.util.time.SystemClock;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.EmptyList;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.ReadonlySharedFlow;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SafeFlow;
import kotlinx.coroutines.flow.SharedFlowImpl;
import kotlinx.coroutines.flow.SharedFlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class StatusBarNotificationChipsInteractor implements CoreStartable {
    public final SharedFlowImpl _promotedNotificationChipTapEvent;
    public final ReadonlyStateFlow allNotificationChips;
    public final CoroutineScope backgroundScope;
    public final StatusBarNotificationChipsInteractor$special$$inlined$compareByDescending$1 chipComparator;
    public final Logger logger;
    public final ReadonlySharedFlow promotedNotificationChipTapEvent;
    public final Map promotedNotificationInteractorMap;
    public final StateFlowImpl promotedNotificationInteractors;
    public final Flow promotedOngoingNotifications;
    public final DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass32 singleNotificationChipInteractorFactory;
    public final SystemClock systemClock;

    /* JADX INFO: renamed from: com.android.systemui.statusbar.chips.notification.domain.interactor.StatusBarNotificationChipsInteractor$start$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        /* JADX INFO: renamed from: com.android.systemui.statusbar.chips.notification.domain.interactor.StatusBarNotificationChipsInteractor$start$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class C03451 implements FlowCollector {
            public /* synthetic */ StatusBarNotificationChipsInteractor this$0;

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                WithPrev withPrev = (WithPrev) obj;
                StatusBarNotificationChipsInteractor statusBarNotificationChipsInteractor = this.this$0;
                List list = (List) withPrev.previousValue;
                List<ActiveNotificationModel> list2 = (List) withPrev.newValue;
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(((ActiveNotificationModel) it.next()).key);
                }
                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
                Iterator it2 = list2.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(((ActiveNotificationModel) it2.next()).key);
                }
                for (String str : CollectionsKt.minus((Iterable) arrayList, (Iterable) CollectionsKt.toSet(arrayList2))) {
                    if (((SingleNotificationChipInteractor) statusBarNotificationChipsInteractor.promotedNotificationInteractorMap.remove(str)) == null) {
                        Logger logger = statusBarNotificationChipsInteractor.logger;
                        StatusBarNotificationChipsInteractor$logSort$1$$ExternalSyntheticLambda0 statusBarNotificationChipsInteractor$logSort$1$$ExternalSyntheticLambda0 = new StatusBarNotificationChipsInteractor$logSort$1$$ExternalSyntheticLambda0(2);
                        LogMessage logMessageObtain = logger.getBuffer().obtain(logger.getTag(), LogLevel.WARNING, statusBarNotificationChipsInteractor$logSort$1$$ExternalSyntheticLambda0, null);
                        ActivityManagerRepositoryImpl$createIsAppVisibleFlow$1$$ExternalSyntheticOutline0.m(logMessageObtain, str, logger, logMessageObtain);
                    }
                }
                for (ActiveNotificationModel activeNotificationModel : list2) {
                    Map map = statusBarNotificationChipsInteractor.promotedNotificationInteractorMap;
                    String str2 = activeNotificationModel.key;
                    StatusBarNotificationChipsInteractor$start$1$1$2$interactor$1 statusBarNotificationChipsInteractor$start$1$1$2$interactor$1 = new StatusBarNotificationChipsInteractor$start$1$1$2$interactor$1();
                    statusBarNotificationChipsInteractor$start$1$1$2$interactor$1.this$0 = statusBarNotificationChipsInteractor;
                    statusBarNotificationChipsInteractor$start$1$1$2$interactor$1.$notif = activeNotificationModel;
                    VarHandle.storeStoreFence();
                    SingleNotificationChipInteractor singleNotificationChipInteractor = (SingleNotificationChipInteractor) map.computeIfAbsent(str2, statusBarNotificationChipsInteractor$start$1$1$2$interactor$1);
                    int i = singleNotificationChipInteractor.uid;
                    String str3 = singleNotificationChipInteractor.extraLogTag;
                    Logger logger2 = singleNotificationChipInteractor.logger;
                    int i2 = activeNotificationModel.uid;
                    if (!Intrinsics.areEqual(str2, singleNotificationChipInteractor.key)) {
                        SingleNotificationChipInteractor$$ExternalSyntheticLambda0 singleNotificationChipInteractor$$ExternalSyntheticLambda0 = new SingleNotificationChipInteractor$$ExternalSyntheticLambda0(3);
                        LogMessage logMessageObtain2 = logger2.getBuffer().obtain(logger2.getTag(), LogLevel.WARNING, singleNotificationChipInteractor$$ExternalSyntheticLambda0, null);
                        logMessageObtain2.setStr1(str3);
                        logMessageObtain2.setStr2(str2);
                        logger2.getBuffer().commit(logMessageObtain2);
                    } else if (activeNotificationModel.promotedContent == null) {
                        SingleNotificationChipInteractor$$ExternalSyntheticLambda0 singleNotificationChipInteractor$$ExternalSyntheticLambda02 = new SingleNotificationChipInteractor$$ExternalSyntheticLambda0(4);
                        LogMessage logMessageObtain3 = logger2.getBuffer().obtain(logger2.getTag(), LogLevel.ERROR, singleNotificationChipInteractor$$ExternalSyntheticLambda02, null);
                        ActivityManagerRepositoryImpl$createIsAppVisibleFlow$1$$ExternalSyntheticOutline0.m(logMessageObtain3, str3, logger2, logMessageObtain3);
                    } else {
                        if (i2 != i) {
                            SingleNotificationChipInteractor$$ExternalSyntheticLambda0 singleNotificationChipInteractor$$ExternalSyntheticLambda03 = new SingleNotificationChipInteractor$$ExternalSyntheticLambda0(5);
                            LogMessage logMessageObtain4 = logger2.getBuffer().obtain(logger2.getTag(), LogLevel.ERROR, singleNotificationChipInteractor$$ExternalSyntheticLambda03, null);
                            logMessageObtain4.setStr1(str3);
                            logMessageObtain4.setInt1(i);
                            logMessageObtain4.setInt2(i2);
                            logger2.getBuffer().commit(logMessageObtain4);
                        }
                        StateFlowImpl stateFlowImpl = singleNotificationChipInteractor._notificationModel;
                        stateFlowImpl.getClass();
                        stateFlowImpl.updateState(null, activeNotificationModel);
                    }
                }
                statusBarNotificationChipsInteractor.promotedNotificationInteractors.setValue(CollectionsKt.toList(statusBarNotificationChipsInteractor.promotedNotificationInteractorMap.values()));
                return Unit.INSTANCE;
            }
        }

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return StatusBarNotificationChipsInteractor.this.new AnonymousClass1(continuation);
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
                SafeFlow safeFlowPairwise = FlowKt.pairwise(StatusBarNotificationChipsInteractor.this.promotedOngoingNotifications, EmptyList.INSTANCE);
                StatusBarNotificationChipsInteractor statusBarNotificationChipsInteractor = StatusBarNotificationChipsInteractor.this;
                C03451 c03451 = new C03451();
                c03451.this$0 = statusBarNotificationChipsInteractor;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (safeFlowPairwise.collect(c03451, this) == coroutineSingletons) {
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

    public StatusBarNotificationChipsInteractor(CoroutineScope coroutineScope, SystemClock systemClock, ActiveNotificationsInteractor activeNotificationsInteractor, DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass32 anonymousClass32, LogBuffer logBuffer) {
        this.backgroundScope = coroutineScope;
        this.systemClock = systemClock;
        this.singleNotificationChipInteractorFactory = anonymousClass32;
        this.logger = new Logger(logBuffer, StringsKt.padEnd$default(20, "AllNotifs"));
        SharedFlowImpl sharedFlowImplMutableSharedFlow$default = SharedFlowKt.MutableSharedFlow$default(0, 0, null, 7);
        this._promotedNotificationChipTapEvent = sharedFlowImplMutableSharedFlow$default;
        this.promotedNotificationChipTapEvent = new ReadonlySharedFlow(sharedFlowImplMutableSharedFlow$default);
        this.promotedNotificationInteractorMap = new LinkedHashMap();
        EmptyList emptyList = EmptyList.INSTANCE;
        StateFlowImpl stateFlowImplMutableStateFlow = StateFlowKt.MutableStateFlow(emptyList);
        this.promotedNotificationInteractors = stateFlowImplMutableStateFlow;
        this.promotedOngoingNotifications = activeNotificationsInteractor.promotedOngoingNotifications;
        this.allNotificationChips = kotlinx.coroutines.flow.FlowKt.stateIn(kotlinx.coroutines.flow.FlowKt.onEach(kotlinx.coroutines.flow.FlowKt.distinctUntilChanged(kotlinx.coroutines.flow.FlowKt.transformLatest(stateFlowImplMutableStateFlow, new StatusBarNotificationChipsInteractor$special$$inlined$flatMapLatest$1(this, null))), new StatusBarNotificationChipsInteractor$logSort$1(this, null)), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), emptyList);
        this.chipComparator = new StatusBarNotificationChipsInteractor$special$$inlined$compareByDescending$1();
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        CoroutineTracingKt.launchTraced$default(this.backgroundScope, "StatusBarNotificationChipsInteractor", null, null, new AnonymousClass1(null), 6);
    }
}
