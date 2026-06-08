package com.android.systemui.statusbar.chips.uievents;

import com.android.internal.logging.InstanceId;
import com.android.internal.logging.InstanceIdSequence;
import com.android.internal.logging.UiEventLogger;
import com.android.systemui.shared.system.SysUiStatsLog;
import com.android.systemui.statusbar.chips.ui.model.MultipleOngoingActivityChipsModel;
import com.android.systemui.statusbar.chips.ui.model.OngoingActivityChipModel;
import com.android.systemui.statusbar.pipeline.shared.ui.model.ChipsVisibilityModel;
import com.android.systemui.util.kotlin.FlowKt;
import com.android.systemui.util.kotlin.WithPrev;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.IndexedValue;
import kotlin.collections.IndexingIterable;
import kotlin.collections.IndexingIterator;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SafeFlow;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class StatusBarChipsUiEventLogger {
    public static final Companion Companion = null;
    public StateFlow chipsFlow;
    public final InstanceIdSequence instanceIdSequence = new InstanceIdSequence(1048576);
    public final UiEventLogger logger;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Companion {
        public static final int access$chipTypeValue(String str) {
            if (Intrinsics.areEqual(str, "ScreenRecord")) {
                return 2;
            }
            if (Intrinsics.areEqual(str, "ShareToApp")) {
                return 1;
            }
            if (Intrinsics.areEqual(str, "CastToOtherDevice")) {
                return 3;
            }
            return str.startsWith("callChip-") ? 4 : 5;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.statusbar.chips.uievents.StatusBarChipsUiEventLogger$hydrateUiEventLogging$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ StateFlow $chipsFlow;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ StatusBarChipsUiEventLogger this$0;

        /* JADX INFO: renamed from: com.android.systemui.statusbar.chips.uievents.StatusBarChipsUiEventLogger$hydrateUiEventLogging$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class AnonymousClass1 extends SuspendLambda implements Function2 {
            final /* synthetic */ StateFlow $chipsFlow;
            int label;
            final /* synthetic */ StatusBarChipsUiEventLogger this$0;

            /* JADX INFO: renamed from: com.android.systemui.statusbar.chips.uievents.StatusBarChipsUiEventLogger$hydrateUiEventLogging$2$1$2, reason: invalid class name and collision with other inner class name */
            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            public final class C03472 implements FlowCollector {
                public /* synthetic */ StatusBarChipsUiEventLogger this$0;

                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    WithPrev withPrev = (WithPrev) obj;
                    StatusBarChipsUiEventLogger statusBarChipsUiEventLogger = this.this$0;
                    MultipleOngoingActivityChipsModel multipleOngoingActivityChipsModel = (MultipleOngoingActivityChipsModel) withPrev.previousValue;
                    MultipleOngoingActivityChipsModel multipleOngoingActivityChipsModel2 = (MultipleOngoingActivityChipsModel) withPrev.newValue;
                    IndexingIterable indexingIterableWithIndex = CollectionsKt.withIndex(multipleOngoingActivityChipsModel.active);
                    int iMapCapacity = MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(indexingIterableWithIndex, 10));
                    if (iMapCapacity < 16) {
                        iMapCapacity = 16;
                    }
                    LinkedHashMap linkedHashMap = new LinkedHashMap(iMapCapacity);
                    Iterator it = indexingIterableWithIndex.iterator();
                    while (true) {
                        IndexingIterator indexingIterator = (IndexingIterator) it;
                        if (!indexingIterator.iterator.hasNext()) {
                            break;
                        }
                        IndexedValue indexedValue = (IndexedValue) indexingIterator.next();
                        OngoingActivityChipModel.Active active = (OngoingActivityChipModel.Active) indexedValue.value;
                        Pair pair = new Pair(active.key, new Pair(active.instanceId, new Integer(indexedValue.index)));
                        linkedHashMap.put(pair.getFirst(), pair.getSecond());
                    }
                    IndexingIterable indexingIterableWithIndex2 = CollectionsKt.withIndex(multipleOngoingActivityChipsModel2.active);
                    int iMapCapacity2 = MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(indexingIterableWithIndex2, 10));
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap(iMapCapacity2 >= 16 ? iMapCapacity2 : 16);
                    Iterator it2 = indexingIterableWithIndex2.iterator();
                    while (true) {
                        IndexingIterator indexingIterator2 = (IndexingIterator) it2;
                        if (!indexingIterator2.iterator.hasNext()) {
                            break;
                        }
                        IndexedValue indexedValue2 = (IndexedValue) indexingIterator2.next();
                        OngoingActivityChipModel.Active active2 = (OngoingActivityChipModel.Active) indexedValue2.value;
                        Pair pair2 = new Pair(active2.key, new Pair(active2.instanceId, new Integer(indexedValue2.index)));
                        linkedHashMap2.put(pair2.getFirst(), pair2.getSecond());
                    }
                    int size = linkedHashMap2.size();
                    Iterator it3 = SetsKt.minus(linkedHashMap2.keySet(), (Iterable) linkedHashMap.keySet()).iterator();
                    while (true) {
                        int id = 0;
                        if (!it3.hasNext()) {
                            break;
                        }
                        String str = (String) it3.next();
                        StatusBarChipUiEvent statusBarChipUiEvent = Intrinsics.areEqual(str, "ScreenRecord") ? StatusBarChipUiEvent.STATUS_BAR_NEW_CHIP_SCREEN_RECORD : Intrinsics.areEqual(str, "ShareToApp") ? StatusBarChipUiEvent.STATUS_BAR_NEW_CHIP_SHARE_TO_APP : Intrinsics.areEqual(str, "CastToOtherDevice") ? StatusBarChipUiEvent.STATUS_BAR_NEW_CHIP_CAST_TO_OTHER_DEVICE : str.startsWith("callChip-") ? StatusBarChipUiEvent.STATUS_BAR_NEW_CHIP_CALL : StatusBarChipUiEvent.STATUS_BAR_NEW_CHIP_NOTIFICATION;
                        Object obj2 = linkedHashMap2.get(str);
                        obj2.getClass();
                        InstanceId instanceId = (InstanceId) ((Pair) obj2).getFirst();
                        Object obj3 = linkedHashMap2.get(str);
                        obj3.getClass();
                        int iIntValue = ((Number) ((Pair) obj3).getSecond()).intValue();
                        statusBarChipsUiEventLogger.logger.logWithInstanceIdAndPosition(statusBarChipUiEvent, 0, (String) null, instanceId, iIntValue);
                        int id2 = StatusBarChipUiEvent.STATUS_BAR_CHIP_ADDED.getId();
                        int iAccess$chipTypeValue = Companion.access$chipTypeValue(str);
                        if (instanceId != null) {
                            id = instanceId.getId();
                        }
                        SysUiStatsLog.write(id2, iAccess$chipTypeValue, id, size, iIntValue);
                    }
                    for (String str2 : SetsKt.minus(linkedHashMap.keySet(), (Iterable) linkedHashMap2.keySet())) {
                        Pair pair3 = (Pair) linkedHashMap.get(str2);
                        InstanceId instanceId2 = pair3 != null ? (InstanceId) pair3.getFirst() : null;
                        UiEventLogger uiEventLogger = statusBarChipsUiEventLogger.logger;
                        StatusBarChipUiEvent statusBarChipUiEvent2 = StatusBarChipUiEvent.STATUS_BAR_CHIP_REMOVED;
                        uiEventLogger.log(statusBarChipUiEvent2, instanceId2);
                        SysUiStatsLog.write(statusBarChipUiEvent2.getId(), Companion.access$chipTypeValue(str2), instanceId2 != null ? instanceId2.getId() : 0, size, -1);
                    }
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(StateFlow stateFlow, StatusBarChipsUiEventLogger statusBarChipsUiEventLogger, Continuation continuation) {
                super(2, continuation);
                this.$chipsFlow = stateFlow;
                this.this$0 = statusBarChipsUiEventLogger;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass1(this.$chipsFlow, this.this$0, continuation);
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
                    StateFlow stateFlow = this.$chipsFlow;
                    StatusBarChipsUiEventLogger$hydrateUiEventLogging$2$1$invokeSuspend$$inlined$map$1 statusBarChipsUiEventLogger$hydrateUiEventLogging$2$1$invokeSuspend$$inlined$map$1 = new StatusBarChipsUiEventLogger$hydrateUiEventLogging$2$1$invokeSuspend$$inlined$map$1();
                    statusBarChipsUiEventLogger$hydrateUiEventLogging$2$1$invokeSuspend$$inlined$map$1.$this_unsafeTransform$inlined = stateFlow;
                    VarHandle.storeStoreFence();
                    SafeFlow safeFlowPairwise = FlowKt.pairwise(kotlinx.coroutines.flow.FlowKt.distinctUntilChanged(statusBarChipsUiEventLogger$hydrateUiEventLogging$2$1$invokeSuspend$$inlined$map$1));
                    StatusBarChipsUiEventLogger statusBarChipsUiEventLogger = this.this$0;
                    C03472 c03472 = new C03472();
                    c03472.this$0 = statusBarChipsUiEventLogger;
                    VarHandle.storeStoreFence();
                    this.label = 1;
                    if (safeFlowPairwise.collect(c03472, this) == coroutineSingletons) {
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

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(StateFlow stateFlow, StatusBarChipsUiEventLogger statusBarChipsUiEventLogger, Continuation continuation) {
            super(2, continuation);
            this.$chipsFlow = stateFlow;
            this.this$0 = statusBarChipsUiEventLogger;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$chipsFlow, this.this$0, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass1(this.$chipsFlow, this.this$0, null), 3);
        }
    }

    public StatusBarChipsUiEventLogger(UiEventLogger uiEventLogger) {
        this.logger = uiEventLogger;
    }

    public final int getChipRank(String str) {
        ChipsVisibilityModel chipsVisibilityModel;
        MultipleOngoingActivityChipsModel multipleOngoingActivityChipsModel;
        List list;
        StateFlow stateFlow = this.chipsFlow;
        if (stateFlow != null && (chipsVisibilityModel = (ChipsVisibilityModel) stateFlow.getValue()) != null && (multipleOngoingActivityChipsModel = chipsVisibilityModel.chips) != null && (list = multipleOngoingActivityChipsModel.active) != null) {
            Iterator it = list.iterator();
            int i = 0;
            while (it.hasNext()) {
                if (Intrinsics.areEqual(((OngoingActivityChipModel.Active) it.next()).key, str)) {
                    return i;
                }
                i++;
            }
        }
        return -1;
    }

    public final Object hydrateUiEventLogging(ReadonlyStateFlow readonlyStateFlow, Continuation continuation) {
        this.chipsFlow = readonlyStateFlow;
        Object objCoroutineScope = CoroutineScopeKt.coroutineScope(continuation, new AnonymousClass2(readonlyStateFlow, this, null));
        return objCoroutineScope == CoroutineSingletons.COROUTINE_SUSPENDED ? objCoroutineScope : Unit.INSTANCE;
    }

    public final void logChipTapToShow(InstanceId instanceId, String str) {
        ChipsVisibilityModel chipsVisibilityModel;
        MultipleOngoingActivityChipsModel multipleOngoingActivityChipsModel;
        List list;
        UiEventLogger uiEventLogger = this.logger;
        StatusBarChipUiEvent statusBarChipUiEvent = StatusBarChipUiEvent.STATUS_BAR_CHIP_TAP_TO_SHOW;
        uiEventLogger.log(statusBarChipUiEvent, instanceId);
        int id = statusBarChipUiEvent.getId();
        int iAccess$chipTypeValue = Companion.access$chipTypeValue(str);
        int size = 0;
        int id2 = instanceId != null ? instanceId.getId() : 0;
        StateFlow stateFlow = this.chipsFlow;
        if (stateFlow != null && (chipsVisibilityModel = (ChipsVisibilityModel) stateFlow.getValue()) != null && (multipleOngoingActivityChipsModel = chipsVisibilityModel.chips) != null && (list = multipleOngoingActivityChipsModel.active) != null) {
            size = list.size();
        }
        SysUiStatsLog.write(id, iAccess$chipTypeValue, id2, size, getChipRank(str));
    }
}
