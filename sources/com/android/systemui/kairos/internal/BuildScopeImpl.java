package com.android.systemui.kairos.internal;

import com.android.systemui.animation.AnimatedDialog$$ExternalSyntheticLambda4;
import com.android.systemui.kairos.BuildScope;
import com.android.systemui.kairos.BuildScopeKt;
import com.android.systemui.kairos.BuildScopeKt$$ExternalSyntheticLambda16;
import com.android.systemui.kairos.BuildScopeKt$$ExternalSyntheticLambda3;
import com.android.systemui.kairos.BuildScopeKt$$ExternalSyntheticLambda4;
import com.android.systemui.kairos.BuildScopeKt$toStateFlow$2;
import com.android.systemui.kairos.CoalescingMutableEvents;
import com.android.systemui.kairos.DeferredValue;
import com.android.systemui.kairos.Events;
import com.android.systemui.kairos.EventsInit;
import com.android.systemui.kairos.EventsKt;
import com.android.systemui.kairos.EventsKt$defer$$inlined$deferInline$2;
import com.android.systemui.kairos.GroupByKt;
import com.android.systemui.kairos.KeyedEvents;
import com.android.systemui.kairos.MergeKt;
import com.android.systemui.kairos.State;
import com.android.systemui.kairos.StateInit;
import com.android.systemui.kairos.StateKt;
import com.android.systemui.kairos.StateScope;
import com.android.systemui.kairos.StateScopeKt;
import com.android.systemui.kairos.StateScopeKt$$ExternalSyntheticLambda7;
import com.android.systemui.kairos.Transactional;
import com.android.systemui.kairos.internal.util.CoroutinesKt;
import com.android.systemui.kairos.util.FullNameTag;
import com.android.systemui.kairos.util.NameData;
import com.android.systemui.kairos.util.NameTag;
import com.android.systemui.kairos.util.NameTaggingDisabled;
import com.android.systemui.kairos.util.PartialNameTag;
import com.android.systemui.kairos.util.TaggingKt;
import com.android.systemui.kairos.util.TaggingKt$appendNames$$inlined$mapName$1;
import java.lang.invoke.VarHandle;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.ContinuationInterceptor$Key;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.coroutines.internal.ContextScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class BuildScopeImpl implements EvalScope, StateScope, BuildScope {
    public final CoroutineScope coroutineScope;
    public final long createdEpoch;
    public final Lazy kairosNetwork$delegate;
    public final NameData nameData;
    public final StateScopeImpl stateScope;

    public BuildScopeImpl(NameData nameData, long j, StateScopeImpl stateScopeImpl, CoroutineScope coroutineScope) {
        this.nameData = nameData;
        this.createdEpoch = j;
        this.stateScope = stateScopeImpl;
        this.coroutineScope = coroutineScope;
        TaggingKt.forceInit(nameData);
        BuildScopeImpl$$ExternalSyntheticLambda1 buildScopeImpl$$ExternalSyntheticLambda1 = new BuildScopeImpl$$ExternalSyntheticLambda1(0);
        buildScopeImpl$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        this.kairosNetwork$delegate = LazyKt__LazyJVMKt.lazy(buildScopeImpl$$ExternalSyntheticLambda1);
    }

    public final Pair applyLatestSpecForKey(EventsInit eventsInit, DeferredValue deferredValue, Integer num, NameData nameData) {
        NameData fullNameTag;
        NameData fullNameTag2;
        NameData nameData2 = TaggingKt.toNameData(nameData, "Events.applyLatestSpecForKey");
        String[] strArr = {"eventsByKey"};
        boolean z = TaggingKt.TaggingEnabled;
        NameTaggingDisabled nameTaggingDisabled = NameTaggingDisabled.INSTANCE;
        if (!z) {
            fullNameTag = nameTaggingDisabled;
        } else if (nameData2 instanceof NameTaggingDisabled) {
            fullNameTag = nameData2;
        } else {
            if (!(nameData2 instanceof FullNameTag)) {
                throw new NoWhenBranchMatchedException();
            }
            fullNameTag = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, new TaggingKt$appendNames$$inlined$mapName$1(nameData2, strArr)), ((FullNameTag) nameData2).operatorName);
        }
        KeyedEvents keyedEventsGroupByKey = GroupByKt.groupByKey(eventsInit, fullNameTag, num);
        ContextScope contextScopeChildScope = CoroutinesKt.childScope(this.coroutineScope, EmptyCoroutineContext.INSTANCE);
        BuildScopeImpl$$ExternalSyntheticLambda8 buildScopeImpl$$ExternalSyntheticLambda8 = new BuildScopeImpl$$ExternalSyntheticLambda8();
        buildScopeImpl$$ExternalSyntheticLambda8.f$0 = this;
        buildScopeImpl$$ExternalSyntheticLambda8.f$1 = contextScopeChildScope;
        buildScopeImpl$$ExternalSyntheticLambda8.f$2 = deferredValue;
        buildScopeImpl$$ExternalSyntheticLambda8.f$3 = keyedEventsGroupByKey;
        buildScopeImpl$$ExternalSyntheticLambda8.f$4 = nameData2;
        VarHandle.storeStoreFence();
        Lazy lazyDeferAsync = deferAsync(buildScopeImpl$$ExternalSyntheticLambda8);
        String[] strArr2 = {"changes"};
        if (!z) {
            fullNameTag2 = nameTaggingDisabled;
        } else if (nameData2 instanceof NameTaggingDisabled) {
            fullNameTag2 = nameData2;
        } else {
            if (!(nameData2 instanceof FullNameTag)) {
                throw new NoWhenBranchMatchedException();
            }
            fullNameTag2 = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, new TaggingKt$appendNames$$inlined$mapName$1(nameData2, strArr2)), ((FullNameTag) nameData2).operatorName);
        }
        BuildScopeImpl$$ExternalSyntheticLambda9 buildScopeImpl$$ExternalSyntheticLambda9 = new BuildScopeImpl$$ExternalSyntheticLambda9();
        buildScopeImpl$$ExternalSyntheticLambda9.f$0 = this;
        buildScopeImpl$$ExternalSyntheticLambda9.f$1 = contextScopeChildScope;
        buildScopeImpl$$ExternalSyntheticLambda9.f$2 = nameData2;
        buildScopeImpl$$ExternalSyntheticLambda9.f$3 = keyedEventsGroupByKey;
        VarHandle.storeStoreFence();
        BuildScopeImpl$applyLatestSpecForKey$$inlined$mapImpl$1 buildScopeImpl$applyLatestSpecForKey$$inlined$mapImpl$1 = new BuildScopeImpl$applyLatestSpecForKey$$inlined$mapImpl$1();
        buildScopeImpl$applyLatestSpecForKey$$inlined$mapImpl$1.$nameData$inlined = fullNameTag2;
        buildScopeImpl$applyLatestSpecForKey$$inlined$mapImpl$1.$transform$inlined = buildScopeImpl$$ExternalSyntheticLambda9;
        buildScopeImpl$applyLatestSpecForKey$$inlined$mapImpl$1.$this_applyLatestSpecForKey$inlined = eventsInit;
        VarHandle.storeStoreFence();
        EventsInit eventsInit2 = new EventsInit(new Init(nameData2, new InitKt$constInit$1(PullNodesKt.cached(buildScopeImpl$applyLatestSpecForKey$$inlined$mapImpl$1, nameData2))));
        String[] strArr3 = {"observeNoop"};
        if (!z) {
            nameData2 = nameTaggingDisabled;
        } else if (!(nameData2 instanceof NameTaggingDisabled)) {
            if (!(nameData2 instanceof FullNameTag)) {
                throw new NoWhenBranchMatchedException();
            }
            nameData2 = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, new TaggingKt$appendNames$$inlined$mapName$1(nameData2, strArr3)), ((FullNameTag) nameData2).operatorName);
        }
        BuildScope.observeSync$default(this, eventsInit2, nameData2, 2);
        return new Pair(eventsInit2, new DeferredValue(lazyDeferAsync));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Events buildEvents(NameData nameData, Function1 function1, Function2 function2) {
        NameData fullNameTag;
        NameData fullNameTag2;
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        String[] strArr = {"stopEmitter"};
        boolean z = TaggingKt.TaggingEnabled;
        NameTaggingDisabled nameTaggingDisabled = NameTaggingDisabled.INSTANCE;
        if (!z) {
            fullNameTag = nameTaggingDisabled;
        } else if (nameData instanceof NameTaggingDisabled) {
            fullNameTag = nameData;
        } else {
            if (!(nameData instanceof FullNameTag)) {
                throw new NoWhenBranchMatchedException();
            }
            fullNameTag = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, new TaggingKt$appendNames$$inlined$mapName$1(nameData, strArr)), ((FullNameTag) nameData).operatorName);
        }
        CoalescingMutableEvents coalescingMutableEventsNewStopEmitter = newStopEmitter(fullNameTag);
        ContextScope contextScopeChildScope = CoroutinesKt.childScope(this.coroutineScope, EmptyCoroutineContext.INSTANCE);
        Ref$ObjectRef ref$ObjectRef2 = new Ref$ObjectRef();
        BuildScopeImpl$$ExternalSyntheticLambda17 buildScopeImpl$$ExternalSyntheticLambda17 = new BuildScopeImpl$$ExternalSyntheticLambda17();
        buildScopeImpl$$ExternalSyntheticLambda17.f$0 = ref$ObjectRef;
        buildScopeImpl$$ExternalSyntheticLambda17.f$1 = contextScopeChildScope;
        buildScopeImpl$$ExternalSyntheticLambda17.f$2 = nameData;
        buildScopeImpl$$ExternalSyntheticLambda17.f$3 = this;
        buildScopeImpl$$ExternalSyntheticLambda17.f$4 = (SuspendLambda) function2;
        buildScopeImpl$$ExternalSyntheticLambda17.f$5 = ref$ObjectRef2;
        buildScopeImpl$$ExternalSyntheticLambda17.f$6 = coalescingMutableEventsNewStopEmitter;
        VarHandle.storeStoreFence();
        BuildScopeImpl$$ExternalSyntheticLambda0 buildScopeImpl$$ExternalSyntheticLambda0 = new BuildScopeImpl$$ExternalSyntheticLambda0(2);
        buildScopeImpl$$ExternalSyntheticLambda0.f$0 = ref$ObjectRef;
        buildScopeImpl$$ExternalSyntheticLambda0.f$1 = nameData;
        VarHandle.storeStoreFence();
        ref$ObjectRef2.element = function1.invoke(new InputNode(nameData, buildScopeImpl$$ExternalSyntheticLambda17, buildScopeImpl$$ExternalSyntheticLambda0));
        String[] strArr2 = {"deactivateSignal"};
        if (!z) {
            fullNameTag2 = nameTaggingDisabled;
        } else if (nameData instanceof NameTaggingDisabled) {
            fullNameTag2 = nameData;
        } else {
            if (!(nameData instanceof FullNameTag)) {
                throw new NoWhenBranchMatchedException();
            }
            fullNameTag2 = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, new TaggingKt$appendNames$$inlined$mapName$1(nameData, strArr2)), ((FullNameTag) nameData).operatorName);
        }
        StateScopeImpl stateScopeImpl = this.stateScope;
        EventsInit eventsInitMergeLeft = MergeKt.mergeLeft(fullNameTag2, (Events) stateScopeImpl.deathSignalLazy.getValue(), coalescingMutableEventsNewStopEmitter);
        String[] strArr3 = {"takeUntilStopped"};
        if (!z) {
            nameData = nameTaggingDisabled;
        } else if (!(nameData instanceof NameTaggingDisabled)) {
            if (!(nameData instanceof FullNameTag)) {
                throw new NoWhenBranchMatchedException();
            }
            nameData = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, new TaggingKt$appendNames$$inlined$mapName$1(nameData, strArr3)), ((FullNameTag) nameData).operatorName);
        }
        Object obj = ref$ObjectRef2.element;
        Events events = (Events) (obj == null ? null : (Pair) obj).getFirst();
        if (eventsInitMergeLeft == EventsKt.emptyEvents) {
            return events;
        }
        StateScopeKt$$ExternalSyntheticLambda7 stateScopeKt$$ExternalSyntheticLambda7 = new StateScopeKt$$ExternalSyntheticLambda7(0);
        stateScopeKt$$ExternalSyntheticLambda7.f$0 = nameData;
        stateScopeKt$$ExternalSyntheticLambda7.f$1 = events;
        VarHandle.storeStoreFence();
        stateScopeImpl.getClass();
        DeferredValue deferredValueDeferredStateScope = stateScopeImpl.childStateScope(eventsInitMergeLeft, TaggingKt.toNameData(nameData, "StateScope.childStateScope")).deferredStateScope(stateScopeKt$$ExternalSyntheticLambda7);
        EventsKt$defer$$inlined$deferInline$2 eventsKt$defer$$inlined$deferInline$2 = new EventsKt$defer$$inlined$deferInline$2();
        eventsKt$defer$$inlined$deferInline$2.$this_defer$inlined = deferredValueDeferredStateScope;
        VarHandle.storeStoreFence();
        return new EventsInit(new Init(nameTaggingDisabled, eventsKt$defer$$inlined$deferInline$2));
    }

    public final BuildScopeImpl childBuildScope(Events events, NameData nameData) {
        ContextScope contextScopeChildScope = CoroutinesKt.childScope(this.coroutineScope, EmptyCoroutineContext.INSTANCE);
        BuildScopeImpl buildScopeImplNewChildBuildScope = newChildBuildScope(contextScopeChildScope, events, nameData);
        String[] strArr = {"observeLifetime"};
        if (!TaggingKt.TaggingEnabled) {
            nameData = NameTaggingDisabled.INSTANCE;
        } else if (!(nameData instanceof NameTaggingDisabled)) {
            if (!(nameData instanceof FullNameTag)) {
                throw new NoWhenBranchMatchedException();
            }
            nameData = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, new TaggingKt$appendNames$$inlined$mapName$1(nameData, strArr)), ((FullNameTag) nameData).operatorName);
        }
        int i = 0;
        BuildScopeImpl$$ExternalSyntheticLambda2 buildScopeImpl$$ExternalSyntheticLambda2 = new BuildScopeImpl$$ExternalSyntheticLambda2(i);
        buildScopeImpl$$ExternalSyntheticLambda2.f$0 = contextScopeChildScope;
        VarHandle.storeStoreFence();
        Output output = new Output(nameData, buildScopeImpl$$ExternalSyntheticLambda2);
        BuildScopeImpl$$ExternalSyntheticLambda3 buildScopeImpl$$ExternalSyntheticLambda3 = new BuildScopeImpl$$ExternalSyntheticLambda3(i);
        buildScopeImpl$$ExternalSyntheticLambda3.f$0 = buildScopeImplNewChildBuildScope;
        buildScopeImpl$$ExternalSyntheticLambda3.f$1 = this;
        buildScopeImpl$$ExternalSyntheticLambda3.f$2 = output;
        VarHandle.storeStoreFence();
        deferAction(buildScopeImpl$$ExternalSyntheticLambda3);
        return buildScopeImplNewChildBuildScope;
    }

    @Override // com.android.systemui.kairos.internal.DeferScope
    public final void deferAction(Function0 function0) {
        this.stateScope.deferAction(function0);
    }

    @Override // com.android.systemui.kairos.internal.DeferScope
    public final Lazy deferAsync(Function0 function0) {
        return this.stateScope.evalScope.deferAsync(function0);
    }

    @Override // com.android.systemui.kairos.TransactionScope
    public final DeferredValue deferredTransactionScope(Function1 function1) {
        return this.stateScope.evalScope.deferredTransactionScope(function1);
    }

    public final Events events(NameData nameData, Function2 function2) {
        NameData nameData2 = TaggingKt.toNameData(nameData, "BuildScope.events");
        BuildScopeImpl$$ExternalSyntheticLambda7 buildScopeImpl$$ExternalSyntheticLambda7 = new BuildScopeImpl$$ExternalSyntheticLambda7();
        buildScopeImpl$$ExternalSyntheticLambda7.f$0 = this;
        buildScopeImpl$$ExternalSyntheticLambda7.f$1 = nameData2;
        VarHandle.storeStoreFence();
        return buildEvents(nameData2, buildScopeImpl$$ExternalSyntheticLambda7, function2);
    }

    @Override // com.android.systemui.kairos.internal.NetworkScope
    public final SchedulerImpl getCompactor() {
        return this.stateScope.evalScope.getCompactor();
    }

    @Override // com.android.systemui.kairos.internal.NetworkScope
    public final long getEpoch() {
        return this.stateScope.evalScope.getEpoch();
    }

    @Override // com.android.systemui.kairos.internal.NetworkScope
    public final Network getNetwork() {
        return this.stateScope.evalScope.getNetwork();
    }

    @Override // com.android.systemui.kairos.internal.NetworkScope
    public final Object getNetworkId() {
        return this.stateScope.evalScope.getNetworkId();
    }

    @Override // com.android.systemui.kairos.TransactionScope
    public final Events getNow() {
        return this.stateScope.evalScope.getNow();
    }

    @Override // com.android.systemui.kairos.internal.NetworkScope
    public final SchedulerImpl getScheduler() {
        return this.stateScope.evalScope.getScheduler();
    }

    @Override // com.android.systemui.kairos.internal.NetworkScope
    public final TransactionStore getTransactionStore() {
        return this.stateScope.evalScope.getTransactionStore();
    }

    @Override // com.android.systemui.kairos.StateScope
    public final StateInit holdStateDeferred(Events events, DeferredValue deferredValue, NameData nameData) {
        return this.stateScope.holdStateDeferred(events, deferredValue, nameData);
    }

    public final BuildScopeImpl newChildBuildScope(ContextScope contextScope, Events events, NameData nameData) {
        NameData fullNameTag;
        String[] strArr = {"completeJob"};
        if (!TaggingKt.TaggingEnabled) {
            fullNameTag = NameTaggingDisabled.INSTANCE;
        } else if (nameData instanceof NameTaggingDisabled) {
            fullNameTag = nameData;
        } else {
            if (!(nameData instanceof FullNameTag)) {
                throw new NoWhenBranchMatchedException();
            }
            fullNameTag = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, new TaggingKt$appendNames$$inlined$mapName$1(nameData, strArr)), ((FullNameTag) nameData).operatorName);
        }
        BuildScopeImpl$newChildBuildScope$$inlined$OneShot$1 buildScopeImpl$newChildBuildScope$$inlined$OneShot$1 = new BuildScopeImpl$newChildBuildScope$$inlined$OneShot$1();
        buildScopeImpl$newChildBuildScope$$inlined$OneShot$1.$newCoroutineScope$inlined = contextScope;
        VarHandle.storeStoreFence();
        Output output = new Output(fullNameTag, buildScopeImpl$newChildBuildScope$$inlined$OneShot$1);
        output.result = Unit.INSTANCE;
        scheduleOutput(output);
        return new BuildScopeImpl(nameData, getEpoch(), this.stateScope.childStateScope(events, nameData), contextScope);
    }

    public final CoalescingMutableEvents newStopEmitter(NameData nameData) {
        return new CoalescingMutableEvents(nameData, new BuildScopeImpl$$ExternalSyntheticLambda20(), getNetwork(), new AnimatedDialog$$ExternalSyntheticLambda4());
    }

    public final BuildScopeImpl$observeInternal$handle$1 observe(Events events, CoroutineContext coroutineContext, NameTag nameTag, Function2 function2) {
        NameData nameData = TaggingKt.toNameData(nameTag, "Events.observe");
        ContinuationInterceptor$Key continuationInterceptor$Key = ContinuationInterceptor$Key.$$INSTANCE;
        CoroutineDispatcher coroutineDispatcher = (CoroutineDispatcher) coroutineContext.get(continuationInterceptor$Key);
        if (coroutineDispatcher == null) {
            coroutineDispatcher = (CoroutineDispatcher) this.coroutineScope.getCoroutineContext().get(continuationInterceptor$Key);
        }
        BuildScopeImpl$$ExternalSyntheticLambda19 buildScopeImpl$$ExternalSyntheticLambda19 = new BuildScopeImpl$$ExternalSyntheticLambda19();
        buildScopeImpl$$ExternalSyntheticLambda19.f$0 = coroutineDispatcher;
        buildScopeImpl$$ExternalSyntheticLambda19.f$1 = function2;
        VarHandle.storeStoreFence();
        return observeInternal(events, nameData, coroutineContext, buildScopeImpl$$ExternalSyntheticLambda19);
    }

    public final BuildScopeImpl$observeInternal$handle$1 observeInternal(Events events, NameData nameData, CoroutineContext coroutineContext, Function3 function3) {
        NameData fullNameTag;
        AtomicReference atomicReference = new AtomicReference(null);
        ContextScope contextScopeChildScope = CoroutinesKt.childScope(this.coroutineScope, coroutineContext);
        BuildScopeImpl$observeInternal$handle$1 buildScopeImpl$observeInternal$handle$1 = new BuildScopeImpl$observeInternal$handle$1();
        buildScopeImpl$observeInternal$handle$1.$subRef = atomicReference;
        buildScopeImpl$observeInternal$handle$1.this$0 = this;
        VarHandle.storeStoreFence();
        String[] strArr = {"effectScope"};
        if (!TaggingKt.TaggingEnabled) {
            fullNameTag = NameTaggingDisabled.INSTANCE;
        } else if (nameData instanceof NameTaggingDisabled) {
            fullNameTag = nameData;
        } else {
            if (!(nameData instanceof FullNameTag)) {
                throw new NoWhenBranchMatchedException();
            }
            fullNameTag = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, new TaggingKt$appendNames$$inlined$mapName$1(nameData, strArr)), ((FullNameTag) nameData).operatorName);
        }
        BuildScopeImpl$effectScope$1 buildScopeImpl$effectScope$1 = new BuildScopeImpl$effectScope$1();
        buildScopeImpl$effectScope$1.this$0 = this;
        buildScopeImpl$effectScope$1.$childScope = contextScopeChildScope;
        getNetwork();
        TaggingKt.forceInit(fullNameTag);
        VarHandle.storeStoreFence();
        BuildScopeImpl$$ExternalSyntheticLambda1 buildScopeImpl$$ExternalSyntheticLambda1 = new BuildScopeImpl$$ExternalSyntheticLambda1(1);
        buildScopeImpl$$ExternalSyntheticLambda1.f$0 = atomicReference;
        VarHandle.storeStoreFence();
        BuildScopeImpl$$ExternalSyntheticLambda13 buildScopeImpl$$ExternalSyntheticLambda13 = new BuildScopeImpl$$ExternalSyntheticLambda13();
        buildScopeImpl$$ExternalSyntheticLambda13.f$0 = atomicReference;
        buildScopeImpl$$ExternalSyntheticLambda13.f$1 = function3;
        buildScopeImpl$$ExternalSyntheticLambda13.f$2 = buildScopeImpl$effectScope$1;
        VarHandle.storeStoreFence();
        Output output = new Output(nameData, buildScopeImpl$$ExternalSyntheticLambda1, buildScopeImpl$$ExternalSyntheticLambda13);
        BuildScopeImpl$$ExternalSyntheticLambda14 buildScopeImpl$$ExternalSyntheticLambda14 = new BuildScopeImpl$$ExternalSyntheticLambda14();
        buildScopeImpl$$ExternalSyntheticLambda14.f$0 = atomicReference;
        buildScopeImpl$$ExternalSyntheticLambda14.f$1 = contextScopeChildScope;
        buildScopeImpl$$ExternalSyntheticLambda14.f$2 = this;
        buildScopeImpl$$ExternalSyntheticLambda14.f$3 = events;
        buildScopeImpl$$ExternalSyntheticLambda14.f$4 = nameData;
        buildScopeImpl$$ExternalSyntheticLambda14.f$5 = output;
        VarHandle.storeStoreFence();
        deferAction(buildScopeImpl$$ExternalSyntheticLambda14);
        return buildScopeImpl$observeInternal$handle$1;
    }

    public final BuildScopeImpl$observeInternal$handle$1 observeSync(Events events, NameTag nameTag, Function2 function2) {
        NameData nameData = TaggingKt.toNameData(nameTag, "Events.observeSync");
        CoroutineContext coroutineContext = EmptyCoroutineContext.INSTANCE;
        BuildScopeImpl$$ExternalSyntheticLambda4 buildScopeImpl$$ExternalSyntheticLambda4 = new BuildScopeImpl$$ExternalSyntheticLambda4();
        buildScopeImpl$$ExternalSyntheticLambda4.f$0 = function2;
        VarHandle.storeStoreFence();
        return observeInternal(events, nameData, coroutineContext, buildScopeImpl$$ExternalSyntheticLambda4);
    }

    @Override // com.android.systemui.kairos.TransactionScope
    public final Object sample(State state) {
        return this.stateScope.evalScope.sample(state);
    }

    @Override // com.android.systemui.kairos.TransactionScope
    public final DeferredValue sampleDeferred(State state) {
        return this.stateScope.evalScope.sampleDeferred(state);
    }

    @Override // com.android.systemui.kairos.internal.NetworkScope
    public final void scheduleDeactivation(Output output) {
        this.stateScope.scheduleDeactivation(output);
    }

    @Override // com.android.systemui.kairos.internal.NetworkScope
    public final void scheduleDispatchedOutput(CoroutineDispatcher coroutineDispatcher, BuildScopeImpl$$ExternalSyntheticLambda3 buildScopeImpl$$ExternalSyntheticLambda3) {
        this.stateScope.scheduleDispatchedOutput(coroutineDispatcher, buildScopeImpl$$ExternalSyntheticLambda3);
    }

    @Override // com.android.systemui.kairos.internal.NetworkScope
    public final void scheduleMuxMover(MuxDeferredNode muxDeferredNode) {
        this.stateScope.scheduleMuxMover(muxDeferredNode);
    }

    @Override // com.android.systemui.kairos.internal.NetworkScope
    public final void scheduleOutput(Output output) {
        this.stateScope.scheduleOutput(output);
    }

    public final State toState(Flow flow, Object obj, NameTag nameTag) {
        NameData fullNameTag;
        NameData nameData = TaggingKt.toNameData(nameTag, "Flow.toState");
        String[] strArr = {"events"};
        if (!TaggingKt.TaggingEnabled) {
            fullNameTag = NameTaggingDisabled.INSTANCE;
        } else if (nameData instanceof NameTaggingDisabled) {
            fullNameTag = nameData;
        } else {
            if (!(nameData instanceof FullNameTag)) {
                throw new NoWhenBranchMatchedException();
            }
            fullNameTag = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, new TaggingKt$appendNames$$inlined$mapName$1(nameData, strArr)), ((FullNameTag) nameData).operatorName);
        }
        return StateScopeKt.holdState(this, nameData, BuildScopeKt.toEvents(this, fullNameTag, flow), obj);
    }

    public final BuildScopeKt$toStateFlow$2 toStateFlow(State state, PartialNameTag partialNameTag) {
        NameTag nameData = TaggingKt.toNameData(partialNameTag, "State.toStateFlow");
        StateFlowImpl stateFlowImplMutableStateFlow = StateFlowKt.MutableStateFlow(sampleDeferred(state));
        Events changes = StateKt.getChanges(state);
        BuildScopeKt$$ExternalSyntheticLambda16 buildScopeKt$$ExternalSyntheticLambda16 = new BuildScopeKt$$ExternalSyntheticLambda16(0);
        buildScopeKt$$ExternalSyntheticLambda16.f$0 = stateFlowImplMutableStateFlow;
        VarHandle.storeStoreFence();
        observeSync(changes, nameData, buildScopeKt$$ExternalSyntheticLambda16);
        BuildScopeKt$toStateFlow$2 buildScopeKt$toStateFlow$2 = new BuildScopeKt$toStateFlow$2();
        buildScopeKt$toStateFlow$2.$innerStateFlow = stateFlowImplMutableStateFlow;
        VarHandle.storeStoreFence();
        return buildScopeKt$toStateFlow$2;
    }

    public final String toString() {
        return super.toString() + "[" + this.nameData + "]";
    }

    @Override // com.android.systemui.kairos.internal.NetworkScope
    public final void scheduleDeactivation(PushNode pushNode) {
        this.stateScope.scheduleDeactivation(pushNode);
    }

    @Override // com.android.systemui.kairos.TransactionScope
    public final Object sample(Transactional transactional) {
        return this.stateScope.evalScope.sample(transactional);
    }

    public final BuildScopeImpl$observeInternal$handle$1 observe(State state, CoroutineContext coroutineContext, PartialNameTag partialNameTag, Function2 function2) {
        NameData fullNameTag;
        NameData fullNameTag2;
        NameData nameData = TaggingKt.toNameData(partialNameTag, "State.observe");
        Events now = getNow();
        String[] strArr = {"sampleNow"};
        boolean z = TaggingKt.TaggingEnabled;
        NameData fullNameTag3 = NameTaggingDisabled.INSTANCE;
        if (!z) {
            fullNameTag = fullNameTag3;
        } else if (nameData instanceof NameTaggingDisabled) {
            fullNameTag = nameData;
        } else if (nameData instanceof FullNameTag) {
            fullNameTag = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, new TaggingKt$appendNames$$inlined$mapName$1(nameData, strArr)), ((FullNameTag) nameData).operatorName);
        } else {
            throw new NoWhenBranchMatchedException();
        }
        BuildScopeKt$$ExternalSyntheticLambda3 buildScopeKt$$ExternalSyntheticLambda3 = new BuildScopeKt$$ExternalSyntheticLambda3(1);
        buildScopeKt$$ExternalSyntheticLambda3.f$0 = state;
        VarHandle.storeStoreFence();
        EventsInit map = EventsKt.map(now, fullNameTag, buildScopeKt$$ExternalSyntheticLambda3);
        String[] strArr2 = {"currentOrNew"};
        if (!z) {
            fullNameTag2 = fullNameTag3;
        } else if (nameData instanceof NameTaggingDisabled) {
            fullNameTag2 = nameData;
        } else if (nameData instanceof FullNameTag) {
            fullNameTag2 = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, new TaggingKt$appendNames$$inlined$mapName$1(nameData, strArr2)), ((FullNameTag) nameData).operatorName);
        } else {
            throw new NoWhenBranchMatchedException();
        }
        String[] strArr3 = {"changes"};
        if (z) {
            if (nameData instanceof NameTaggingDisabled) {
                fullNameTag3 = nameData;
            } else if (nameData instanceof FullNameTag) {
                fullNameTag3 = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, new TaggingKt$appendNames$$inlined$mapName$1(nameData, strArr3)), ((FullNameTag) nameData).operatorName);
            } else {
                throw new NoWhenBranchMatchedException();
            }
        }
        return observe(MergeKt.mergeWith(map, fullNameTag2, StateKt.changes(state, fullNameTag3), new BuildScopeKt$$ExternalSyntheticLambda4()), coroutineContext, nameData, function2);
    }
}
