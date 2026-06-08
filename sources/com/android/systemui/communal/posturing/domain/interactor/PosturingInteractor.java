package com.android.systemui.communal.posturing.domain.interactor;

import android.hardware.Sensor;
import com.android.systemui.communal.posturing.data.repository.NoOpPosturingRepository;
import com.android.systemui.communal.posturing.shared.model.PosturedState;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.Logger;
import com.android.systemui.log.table.DiffableExtensionsKt;
import com.android.systemui.log.table.TableLogBuffer;
import com.android.systemui.util.kotlin.AsyncSensorManagerExtKt;
import com.android.systemui.util.sensors.AsyncSensorManager;
import com.android.systemui.util.time.SystemClock;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.flow.EmptyFlow;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1;
import kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class PosturingInteractor {
    public static final /* synthetic */ int $r8$clinit = 0;
    public static final long BATCHING_DEBOUNCE_DURATION;
    public static final long SLIDING_WINDOW_DURATION;
    public static final long STOP_TIMEOUT_AFTER_UNSUBSCRIBE;
    public final AsyncSensorManager asyncSensorManager;
    public final SystemClock clock;
    public final StateFlowImpl debugPostured;
    public final Logger logger;
    public final PosturingInteractor$special$$inlined$map$3 mayBePostured;
    public final PosturingInteractor$special$$inlined$map$1 orientationSmoothed;
    public final FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 postured;
    public final ReadonlyStateFlow posturedSmoothed;
    public final PosturingInteractor$special$$inlined$map$1 stationarySmoothed;

    /* JADX INFO: renamed from: com.android.systemui.communal.posturing.domain.interactor.PosturingInteractor$aggregateConfidences$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass2 extends SuspendLambda implements Function3 {
        /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(3, (Continuation) obj3);
            anonymousClass2.L$0 = (List) obj;
            anonymousClass2.L$1 = (List) obj2;
            return anonymousClass2.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            List list = (List) this.L$0;
            List list2 = (List) this.L$1;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return (list.isEmpty() || !list2.isEmpty()) ? list2 : list.subList(CollectionsKt__CollectionsKt.getLastIndex(list), list.size());
        }
    }

    static {
        int i = Duration.$r8$clinit;
        DurationUnit durationUnit = DurationUnit.SECONDS;
        SLIDING_WINDOW_DURATION = DurationKt.toDuration(10, durationUnit);
        STOP_TIMEOUT_AFTER_UNSUBSCRIBE = DurationKt.toDuration(5, durationUnit);
        BATCHING_DEBOUNCE_DURATION = DurationKt.toDuration(10, DurationUnit.MILLISECONDS);
    }

    public PosturingInteractor(NoOpPosturingRepository noOpPosturingRepository, AsyncSensorManager asyncSensorManager, CoroutineScope coroutineScope, CoroutineDispatcher coroutineDispatcher, LogBuffer logBuffer, TableLogBuffer tableLogBuffer, SystemClock systemClock) {
        this.asyncSensorManager = asyncSensorManager;
        this.clock = systemClock;
        this.logger = new Logger(logBuffer, "PosturingInteractor");
        PosturedState.Unknown unknown = PosturedState.Unknown.INSTANCE;
        StateFlowImpl stateFlowImplMutableStateFlow = StateFlowKt.MutableStateFlow(unknown);
        this.debugPostured = stateFlowImplMutableStateFlow;
        Sensor defaultSensor = asyncSensorManager.getDefaultSensor(25);
        Flow flowObserveTriggerSensor = EmptyFlow.INSTANCE;
        Flow flowObserveTriggerSensor2 = defaultSensor == null ? flowObserveTriggerSensor : AsyncSensorManagerExtKt.observeTriggerSensor(asyncSensorManager, defaultSensor);
        int i = 0;
        PosturingInteractor$special$$inlined$map$1 posturingInteractor$special$$inlined$map$1 = new PosturingInteractor$special$$inlined$map$1(i);
        posturingInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = flowObserveTriggerSensor2;
        VarHandle.storeStoreFence();
        FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1 flowKt__TransformKt$onEach$$inlined$unsafeTransform$1OnEach = FlowKt.onEach(posturingInteractor$special$$inlined$map$1, new PosturingInteractor$stationarySmoothed$2(this, null));
        Sensor defaultSensor2 = asyncSensorManager.getDefaultSensor(17);
        flowObserveTriggerSensor = defaultSensor2 != null ? AsyncSensorManagerExtKt.observeTriggerSensor(asyncSensorManager, defaultSensor2) : flowObserveTriggerSensor;
        PosturingInteractor$special$$inlined$map$1 posturingInteractor$special$$inlined$map$12 = new PosturingInteractor$special$$inlined$map$1(3);
        posturingInteractor$special$$inlined$map$12.$this_unsafeTransform$inlined = flowObserveTriggerSensor;
        VarHandle.storeStoreFence();
        FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1 flowKt__TransformKt$onEach$$inlined$unsafeTransform$1OnEach2 = FlowKt.onEach(posturingInteractor$special$$inlined$map$12, new PosturingInteractor$stationarySmoothed$4(this, null));
        ReadonlyStateFlow readonlyStateFlow = noOpPosturingRepository.positionState;
        PosturingInteractor$special$$inlined$map$3 posturingInteractor$special$$inlined$map$3 = new PosturingInteractor$special$$inlined$map$3(i);
        posturingInteractor$special$$inlined$map$3.$this_unsafeTransform$inlined = readonlyStateFlow;
        VarHandle.storeStoreFence();
        PosturingInteractor$special$$inlined$map$1 posturingInteractor$special$$inlined$map$1AggregateConfidences = aggregateConfidences(FlowKt.merge(flowKt__TransformKt$onEach$$inlined$unsafeTransform$1OnEach, flowKt__TransformKt$onEach$$inlined$unsafeTransform$1OnEach2, posturingInteractor$special$$inlined$map$3));
        this.stationarySmoothed = posturingInteractor$special$$inlined$map$1AggregateConfidences;
        ReadonlyStateFlow readonlyStateFlow2 = noOpPosturingRepository.positionState;
        PosturingInteractor$special$$inlined$map$3 posturingInteractor$special$$inlined$map$32 = new PosturingInteractor$special$$inlined$map$3(1);
        posturingInteractor$special$$inlined$map$32.$this_unsafeTransform$inlined = readonlyStateFlow2;
        VarHandle.storeStoreFence();
        PosturingInteractor$special$$inlined$map$1 posturingInteractor$special$$inlined$map$1AggregateConfidences2 = aggregateConfidences(posturingInteractor$special$$inlined$map$32);
        this.orientationSmoothed = posturingInteractor$special$$inlined$map$1AggregateConfidences2;
        Flow flowDebounce = FlowKt.debounce(FlowKt.flowCombine(posturingInteractor$special$$inlined$map$1AggregateConfidences, posturingInteractor$special$$inlined$map$1AggregateConfidences2, PosturingInteractor$posturedSmoothed$3.INSTANCE), DelayKt.m2669toDelayMillisLRDsOJo(BATCHING_DEBOUNCE_DURATION));
        PosturingInteractor$special$$inlined$map$5 posturingInteractor$special$$inlined$map$5 = new PosturingInteractor$special$$inlined$map$5();
        posturingInteractor$special$$inlined$map$5.$this_unsafeTransform$inlined = flowDebounce;
        posturingInteractor$special$$inlined$map$5.this$0 = this;
        VarHandle.storeStoreFence();
        ReadonlyStateFlow readonlyStateFlowStateIn = FlowKt.stateIn(FlowKt.flowOn(DiffableExtensionsKt.logDiffsForTable(posturingInteractor$special$$inlined$map$5, tableLogBuffer, "", unknown), coroutineDispatcher), coroutineScope, SharingStarted.Companion.WhileSubscribed(Duration.m2659getInWholeMillisecondsimpl(STOP_TIMEOUT_AFTER_UNSUBSCRIBE), 0L), unknown);
        this.posturedSmoothed = readonlyStateFlowStateIn;
        this.postured = FlowKt.flowCombine(readonlyStateFlowStateIn, stateFlowImplMutableStateFlow, new PosturingInteractor$postured$1(3, null));
        PosturingInteractor$special$$inlined$map$3 posturingInteractor$special$$inlined$map$33 = new PosturingInteractor$special$$inlined$map$3(2);
        posturingInteractor$special$$inlined$map$33.$this_unsafeTransform$inlined = readonlyStateFlowStateIn;
        VarHandle.storeStoreFence();
        this.mayBePostured = posturingInteractor$special$$inlined$map$33;
    }

    public final PosturingInteractor$special$$inlined$map$1 aggregateConfidences(Flow flow) {
        PosturingInteractor$special$$inlined$map$1 posturingInteractor$special$$inlined$map$1 = new PosturingInteractor$special$$inlined$map$1(1);
        posturingInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = flow;
        VarHandle.storeStoreFence();
        Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(com.android.systemui.util.kotlin.FlowKt.pairwiseBy(com.android.systemui.util.kotlin.FlowKt.m2600slidingWindow8Mi8wO0(posturingInteractor$special$$inlined$map$1, SLIDING_WINDOW_DURATION, this.clock), EmptyList.INSTANCE, new AnonymousClass2(3, null)));
        PosturingInteractor$special$$inlined$map$1 posturingInteractor$special$$inlined$map$12 = new PosturingInteractor$special$$inlined$map$1(2);
        posturingInteractor$special$$inlined$map$12.$this_unsafeTransform$inlined = flowDistinctUntilChanged;
        VarHandle.storeStoreFence();
        return posturingInteractor$special$$inlined$map$12;
    }
}
