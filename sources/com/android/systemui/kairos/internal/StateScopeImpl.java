package com.android.systemui.kairos.internal;

import com.android.systemui.kairos.DeferredValue;
import com.android.systemui.kairos.Events;
import com.android.systemui.kairos.EventsInit;
import com.android.systemui.kairos.EventsKt;
import com.android.systemui.kairos.IncrementalInit;
import com.android.systemui.kairos.State;
import com.android.systemui.kairos.StateInit;
import com.android.systemui.kairos.StateScope;
import com.android.systemui.kairos.StateScopeKt;
import com.android.systemui.kairos.StateScopeKt$$ExternalSyntheticLambda0;
import com.android.systemui.kairos.Transactional;
import com.android.systemui.kairos.internal.store.SingletonMapK;
import com.android.systemui.kairos.util.FullNameTag;
import com.android.systemui.kairos.util.NameData;
import com.android.systemui.kairos.util.NameTag;
import com.android.systemui.kairos.util.NameTaggingDisabled;
import com.android.systemui.kairos.util.TaggingKt;
import com.android.systemui.kairos.util.TaggingKt$appendNames$$inlined$mapName$1;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.CoroutineDispatcher;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class StateScopeImpl implements EvalScope, StateScope {
    public final long createdEpoch;
    public final Lazy deathSignalLazy;
    public final EvalScope evalScope;
    public final NameData nameData;

    public StateScopeImpl(NameData nameData, long j, EvalScope evalScope, Lazy lazy) {
        this.nameData = nameData;
        this.createdEpoch = j;
        this.evalScope = evalScope;
        this.deathSignalLazy = lazy;
        TaggingKt.forceInit(nameData);
    }

    public final StateScopeImpl childStateScope(Events events, NameData nameData) {
        long epoch = this.evalScope.getEpoch();
        StateScopeImpl$$ExternalSyntheticLambda1 stateScopeImpl$$ExternalSyntheticLambda1 = new StateScopeImpl$$ExternalSyntheticLambda1();
        stateScopeImpl$$ExternalSyntheticLambda1.f$0 = nameData;
        stateScopeImpl$$ExternalSyntheticLambda1.f$1 = this;
        stateScopeImpl$$ExternalSyntheticLambda1.f$2 = events;
        VarHandle.storeStoreFence();
        return new StateScopeImpl(nameData, epoch, this.evalScope, LazyKt__LazyJVMKt.lazy(stateScopeImpl$$ExternalSyntheticLambda1));
    }

    @Override // com.android.systemui.kairos.internal.DeferScope
    public final void deferAction(Function0 function0) {
        this.evalScope.deferAction(function0);
    }

    @Override // com.android.systemui.kairos.internal.DeferScope
    public final Lazy deferAsync(Function0 function0) {
        return this.evalScope.deferAsync(function0);
    }

    public final DeferredValue deferredStateScope(Function1 function1) {
        StateScopeImpl$$ExternalSyntheticLambda2 stateScopeImpl$$ExternalSyntheticLambda2 = new StateScopeImpl$$ExternalSyntheticLambda2();
        stateScopeImpl$$ExternalSyntheticLambda2.f$0 = function1;
        stateScopeImpl$$ExternalSyntheticLambda2.f$1 = this;
        VarHandle.storeStoreFence();
        return new DeferredValue(this.evalScope.deferAsync(stateScopeImpl$$ExternalSyntheticLambda2));
    }

    @Override // com.android.systemui.kairos.TransactionScope
    public final DeferredValue deferredTransactionScope(Function1 function1) {
        return this.evalScope.deferredTransactionScope(function1);
    }

    public final State foldState(Events events, Object obj, NameTag nameTag, Function3 function3) {
        NameData fullNameTag;
        NameData nameData = TaggingKt.toNameData(nameTag, "Events.foldState");
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        String[] strArr = {"transformSample"};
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
        StateScopeKt$$ExternalSyntheticLambda0 stateScopeKt$$ExternalSyntheticLambda0 = new StateScopeKt$$ExternalSyntheticLambda0(0);
        stateScopeKt$$ExternalSyntheticLambda0.f$0 = function3;
        stateScopeKt$$ExternalSyntheticLambda0.f$1 = ref$ObjectRef;
        VarHandle.storeStoreFence();
        State stateHoldState = StateScopeKt.holdState(this, nameData, EventsKt.map(events, fullNameTag, stateScopeKt$$ExternalSyntheticLambda0), obj);
        ref$ObjectRef.element = stateHoldState;
        return stateHoldState;
    }

    public final IncrementalInit foldStateMapIncrementally(Events events, DeferredValue deferredValue, NameData nameData) {
        NameData fullNameTag;
        NameData fullNameTag2;
        NameData fullNameTag3;
        NameData fullNameTag4;
        NameData fullNameTag5;
        NameData fullNameTag6;
        NameData nameData2 = TaggingKt.toNameData(nameData, "Events.foldStateMapIncrementally");
        StateSource stateSource = new StateSource(deferredValue.unwrapped, nameData2);
        String[] strArr = {"maybeChanges"};
        boolean z = TaggingKt.TaggingEnabled;
        NameData fullNameTag7 = NameTaggingDisabled.INSTANCE;
        if (!z) {
            fullNameTag = fullNameTag7;
        } else if (nameData2 instanceof NameTaggingDisabled) {
            fullNameTag = nameData2;
        } else {
            if (!(nameData2 instanceof FullNameTag)) {
                throw new NoWhenBranchMatchedException();
            }
            fullNameTag = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, new TaggingKt$appendNames$$inlined$mapName$1(nameData2, strArr)), ((FullNameTag) nameData2).operatorName);
        }
        IncrementalImplKt$calmUpdates$maybeChanges$1 incrementalImplKt$calmUpdates$maybeChanges$1 = new IncrementalImplKt$calmUpdates$maybeChanges$1(stateSource);
        StateScopeImpl$foldStateMapIncrementally$$inlined$activatedIncremental$1 stateScopeImpl$foldStateMapIncrementally$$inlined$activatedIncremental$1 = new StateScopeImpl$foldStateMapIncrementally$$inlined$activatedIncremental$1();
        stateScopeImpl$foldStateMapIncrementally$$inlined$activatedIncremental$1.$nameData$inlined = fullNameTag;
        stateScopeImpl$foldStateMapIncrementally$$inlined$activatedIncremental$1.$transform$inlined = incrementalImplKt$calmUpdates$maybeChanges$1;
        stateScopeImpl$foldStateMapIncrementally$$inlined$activatedIncremental$1.$this_foldStateMapIncrementally$inlined = events;
        VarHandle.storeStoreFence();
        String[] strArr2 = {"maybeChanges", "cached"};
        if (!z) {
            fullNameTag2 = fullNameTag7;
        } else if (nameData2 instanceof NameTaggingDisabled) {
            fullNameTag2 = nameData2;
        } else {
            if (!(nameData2 instanceof FullNameTag)) {
                throw new NoWhenBranchMatchedException();
            }
            fullNameTag2 = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, new TaggingKt$appendNames$$inlined$mapName$1(nameData2, strArr2)), ((FullNameTag) nameData2).operatorName);
        }
        PullNodesKt$cached$$inlined$EventsImplCheap$1 pullNodesKt$cached$$inlined$EventsImplCheap$1Cached = PullNodesKt.cached(stateScopeImpl$foldStateMapIncrementally$$inlined$activatedIncremental$1, fullNameTag2);
        String[] strArr3 = {"calm"};
        if (!z) {
            fullNameTag3 = fullNameTag7;
        } else if (nameData2 instanceof NameTaggingDisabled) {
            fullNameTag3 = nameData2;
        } else {
            if (!(nameData2 instanceof FullNameTag)) {
                throw new NoWhenBranchMatchedException();
            }
            fullNameTag3 = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, new TaggingKt$appendNames$$inlined$mapName$1(nameData2, strArr3)), ((FullNameTag) nameData2).operatorName);
        }
        String[] strArr4 = {"toSingletonMap"};
        if (!z) {
            fullNameTag4 = fullNameTag7;
        } else if (fullNameTag3 instanceof NameTaggingDisabled) {
            fullNameTag4 = fullNameTag3;
        } else {
            if (!(fullNameTag3 instanceof FullNameTag)) {
                throw new NoWhenBranchMatchedException();
            }
            fullNameTag4 = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, new TaggingKt$appendNames$$inlined$mapName$1(fullNameTag3, strArr4)), ((FullNameTag) fullNameTag3).operatorName);
        }
        IncrementalImplKt$calmUpdates$$inlined$mapImpl$1 incrementalImplKt$calmUpdates$$inlined$mapImpl$1 = new IncrementalImplKt$calmUpdates$$inlined$mapImpl$1(fullNameTag4, pullNodesKt$cached$$inlined$EventsImplCheap$1Cached, 2);
        int i = 1;
        DemuxImpl DemuxImpl = DemuxKt.DemuxImpl(fullNameTag3, incrementalImplKt$calmUpdates$$inlined$mapImpl$1, 1, new SingletonMapK.Factory());
        Unit unit = Unit.INSTANCE;
        DemuxImpl$eventsForKey$$inlined$EventsImplCheap$1 demuxImpl$eventsForKey$$inlined$EventsImplCheap$1EventsForKey = DemuxImpl.eventsForKey(unit);
        String[] strArr5 = {"incChanges"};
        if (!z) {
            fullNameTag5 = fullNameTag7;
        } else if (nameData2 instanceof NameTaggingDisabled) {
            fullNameTag5 = nameData2;
        } else {
            if (!(nameData2 instanceof FullNameTag)) {
                throw new NoWhenBranchMatchedException();
            }
            fullNameTag5 = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, new TaggingKt$appendNames$$inlined$mapName$1(nameData2, strArr5)), ((FullNameTag) nameData2).operatorName);
        }
        IncrementalImplKt$calmUpdates$$inlined$mapImpl$1 incrementalImplKt$calmUpdates$$inlined$mapImpl$12 = new IncrementalImplKt$calmUpdates$$inlined$mapImpl$1(fullNameTag5, demuxImpl$eventsForKey$$inlined$EventsImplCheap$1EventsForKey, 0);
        String[] strArr6 = {"incPatches"};
        if (!z) {
            fullNameTag6 = fullNameTag7;
        } else if (nameData2 instanceof NameTaggingDisabled) {
            fullNameTag6 = nameData2;
        } else {
            if (!(nameData2 instanceof FullNameTag)) {
                throw new NoWhenBranchMatchedException();
            }
            fullNameTag6 = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, new TaggingKt$appendNames$$inlined$mapName$1(nameData2, strArr6)), ((FullNameTag) nameData2).operatorName);
        }
        Pair pair = new Pair(new IncrementalImplKt$calmUpdates$$inlined$mapImpl$1(fullNameTag6, demuxImpl$eventsForKey$$inlined$EventsImplCheap$1EventsForKey, i), incrementalImplKt$calmUpdates$$inlined$mapImpl$12);
        EventsImpl eventsImpl = (EventsImpl) pair.component1();
        EventsImpl eventsImpl2 = (EventsImpl) pair.component2();
        String[] strArr7 = {"activateIncremental"};
        if (z) {
            if (nameData2 instanceof NameTaggingDisabled) {
                fullNameTag7 = nameData2;
            } else {
                if (!(nameData2 instanceof FullNameTag)) {
                    throw new NoWhenBranchMatchedException();
                }
                fullNameTag7 = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, new TaggingKt$appendNames$$inlined$mapName$1(nameData2, strArr7)), ((FullNameTag) nameData2).operatorName);
            }
        }
        IncrementalImplKt$activatedIncremental$$inlined$OneShot$1 incrementalImplKt$activatedIncremental$$inlined$OneShot$1 = new IncrementalImplKt$activatedIncremental$$inlined$OneShot$1();
        incrementalImplKt$activatedIncremental$$inlined$OneShot$1.$changes$inlined = eventsImpl2;
        incrementalImplKt$activatedIncremental$$inlined$OneShot$1.$store$inlined = stateSource;
        VarHandle.storeStoreFence();
        Output output = new Output(fullNameTag7, incrementalImplKt$activatedIncremental$$inlined$OneShot$1);
        output.result = unit;
        this.evalScope.scheduleOutput(output);
        return new IncrementalInit(new Init(nameData2, new InitKt$constInit$1(new IncrementalImpl(nameData2, eventsImpl2, eventsImpl, stateSource))));
    }

    @Override // com.android.systemui.kairos.internal.NetworkScope
    public final SchedulerImpl getCompactor() {
        return this.evalScope.getCompactor();
    }

    @Override // com.android.systemui.kairos.internal.NetworkScope
    public final long getEpoch() {
        return this.evalScope.getEpoch();
    }

    @Override // com.android.systemui.kairos.internal.NetworkScope
    public final Network getNetwork() {
        return this.evalScope.getNetwork();
    }

    @Override // com.android.systemui.kairos.internal.NetworkScope
    public final Object getNetworkId() {
        return this.evalScope.getNetworkId();
    }

    @Override // com.android.systemui.kairos.TransactionScope
    public final Events getNow() {
        return this.evalScope.getNow();
    }

    @Override // com.android.systemui.kairos.internal.NetworkScope
    public final SchedulerImpl getScheduler() {
        return this.evalScope.getScheduler();
    }

    @Override // com.android.systemui.kairos.internal.NetworkScope
    public final TransactionStore getTransactionStore() {
        return this.evalScope.getTransactionStore();
    }

    public final State holdState(Events events, Object obj, NameTag nameTag) {
        return StateScopeKt.holdState(this, TaggingKt.toNameData(nameTag, "Events.holdState"), events, obj);
    }

    @Override // com.android.systemui.kairos.StateScope
    public final StateInit holdStateDeferred(Events events, DeferredValue deferredValue, NameData nameData) {
        NameData fullNameTag;
        NameData fullNameTag2;
        NameData fullNameTag3;
        NameData fullNameTag4;
        NameData fullNameTag5;
        NameData nameData2 = TaggingKt.toNameData(nameData, "Events.holdStateDeferred");
        String[] strArr = {"truncatedChanges"};
        boolean z = TaggingKt.TaggingEnabled;
        NameData fullNameTag6 = NameTaggingDisabled.INSTANCE;
        if (!z) {
            fullNameTag = fullNameTag6;
        } else if (nameData2 instanceof NameTaggingDisabled) {
            fullNameTag = nameData2;
        } else {
            if (!(nameData2 instanceof FullNameTag)) {
                throw new NoWhenBranchMatchedException();
            }
            fullNameTag = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, new TaggingKt$appendNames$$inlined$mapName$1(nameData2, strArr)), ((FullNameTag) nameData2).operatorName);
        }
        Events eventsTruncateToScope = truncateToScope(events, fullNameTag);
        StateSource stateSource = new StateSource(deferredValue.unwrapped, nameData2);
        String[] strArr2 = {"calm"};
        if (!z) {
            fullNameTag2 = fullNameTag6;
        } else if (nameData2 instanceof NameTaggingDisabled) {
            fullNameTag2 = nameData2;
        } else {
            if (!(nameData2 instanceof FullNameTag)) {
                throw new NoWhenBranchMatchedException();
            }
            fullNameTag2 = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, new TaggingKt$appendNames$$inlined$mapName$1(nameData2, strArr2)), ((FullNameTag) nameData2).operatorName);
        }
        String[] strArr3 = {"newValues"};
        if (!z) {
            fullNameTag3 = fullNameTag6;
        } else if (fullNameTag2 instanceof NameTaggingDisabled) {
            fullNameTag3 = fullNameTag2;
        } else {
            if (!(fullNameTag2 instanceof FullNameTag)) {
                throw new NoWhenBranchMatchedException();
            }
            fullNameTag3 = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, new TaggingKt$appendNames$$inlined$mapName$1(fullNameTag2, strArr3)), ((FullNameTag) fullNameTag2).operatorName);
        }
        StateImplKt$distinctChanges$newValues$1 stateImplKt$distinctChanges$newValues$1 = new StateImplKt$distinctChanges$newValues$1(stateSource);
        StateScopeImplKt$skipNextUnsafe$$inlined$mapImpl$1 stateScopeImplKt$skipNextUnsafe$$inlined$mapImpl$1 = new StateScopeImplKt$skipNextUnsafe$$inlined$mapImpl$1(1);
        stateScopeImplKt$skipNextUnsafe$$inlined$mapImpl$1.$nameData$inlined = fullNameTag3;
        stateScopeImplKt$skipNextUnsafe$$inlined$mapImpl$1.$transform$inlined = stateImplKt$distinctChanges$newValues$1;
        stateScopeImplKt$skipNextUnsafe$$inlined$mapImpl$1.$onlyOne$inlined = (EventsInit) eventsTruncateToScope;
        VarHandle.storeStoreFence();
        String[] strArr4 = {"newValues", "cached"};
        if (!z) {
            fullNameTag4 = fullNameTag6;
        } else if (fullNameTag2 instanceof NameTaggingDisabled) {
            fullNameTag4 = fullNameTag2;
        } else {
            if (!(fullNameTag2 instanceof FullNameTag)) {
                throw new NoWhenBranchMatchedException();
            }
            fullNameTag4 = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, new TaggingKt$appendNames$$inlined$mapName$1(fullNameTag2, strArr4)), ((FullNameTag) fullNameTag2).operatorName);
        }
        PullNodesKt$cached$$inlined$EventsImplCheap$1 pullNodesKt$cached$$inlined$EventsImplCheap$1Cached = PullNodesKt.cached(stateScopeImplKt$skipNextUnsafe$$inlined$mapImpl$1, fullNameTag4);
        String[] strArr5 = {"toSingletonMap"};
        if (!z) {
            fullNameTag5 = fullNameTag6;
        } else if (fullNameTag2 instanceof NameTaggingDisabled) {
            fullNameTag5 = fullNameTag2;
        } else {
            if (!(fullNameTag2 instanceof FullNameTag)) {
                throw new NoWhenBranchMatchedException();
            }
            fullNameTag5 = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, new TaggingKt$appendNames$$inlined$mapName$1(fullNameTag2, strArr5)), ((FullNameTag) fullNameTag2).operatorName);
        }
        DemuxImpl DemuxImpl = DemuxKt.DemuxImpl(fullNameTag2, new StateImplKt$distinctChanges$$inlined$filterPresentImpl$1(fullNameTag5, pullNodesKt$cached$$inlined$EventsImplCheap$1Cached), 1, new SingletonMapK.Factory());
        Unit unit = Unit.INSTANCE;
        DemuxImpl$eventsForKey$$inlined$EventsImplCheap$1 demuxImpl$eventsForKey$$inlined$EventsImplCheap$1EventsForKey = DemuxImpl.eventsForKey(unit);
        String[] strArr6 = {"activateState"};
        if (z) {
            if (nameData2 instanceof NameTaggingDisabled) {
                fullNameTag6 = nameData2;
            } else {
                if (!(nameData2 instanceof FullNameTag)) {
                    throw new NoWhenBranchMatchedException();
                }
                fullNameTag6 = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, new TaggingKt$appendNames$$inlined$mapName$1(nameData2, strArr6)), ((FullNameTag) nameData2).operatorName);
            }
        }
        Output output = new Output(fullNameTag6, new StateImplKt$activatedStateSource$$inlined$OneShot$1(demuxImpl$eventsForKey$$inlined$EventsImplCheap$1EventsForKey, stateSource));
        output.result = unit;
        scheduleOutput(output);
        return new StateInit(new Init(nameData2, new InitKt$constInit$1(new StateImpl(nameData2, demuxImpl$eventsForKey$$inlined$EventsImplCheap$1EventsForKey, stateSource))));
    }

    @Override // com.android.systemui.kairos.TransactionScope
    public final Object sample(State state) {
        return this.evalScope.sample(state);
    }

    @Override // com.android.systemui.kairos.TransactionScope
    public final DeferredValue sampleDeferred(State state) {
        return this.evalScope.sampleDeferred(state);
    }

    @Override // com.android.systemui.kairos.internal.NetworkScope
    public final void scheduleDeactivation(Output output) {
        this.evalScope.scheduleDeactivation(output);
    }

    @Override // com.android.systemui.kairos.internal.NetworkScope
    public final void scheduleDispatchedOutput(CoroutineDispatcher coroutineDispatcher, BuildScopeImpl$$ExternalSyntheticLambda3 buildScopeImpl$$ExternalSyntheticLambda3) {
        this.evalScope.scheduleDispatchedOutput(coroutineDispatcher, buildScopeImpl$$ExternalSyntheticLambda3);
    }

    @Override // com.android.systemui.kairos.internal.NetworkScope
    public final void scheduleMuxMover(MuxDeferredNode muxDeferredNode) {
        this.evalScope.scheduleMuxMover(muxDeferredNode);
    }

    @Override // com.android.systemui.kairos.internal.NetworkScope
    public final void scheduleOutput(Output output) {
        this.evalScope.scheduleOutput(output);
    }

    public final String toString() {
        return super.toString() + "[" + this.nameData + "]";
    }

    public final Events truncateToScope(Events events, NameData nameData) {
        NameData fullNameTag;
        NameData fullNameTag2;
        Events events2 = (Events) this.deathSignalLazy.getValue();
        String[] strArr = {"switchOff"};
        boolean z = TaggingKt.TaggingEnabled;
        NameData fullNameTag3 = NameTaggingDisabled.INSTANCE;
        if (!z) {
            fullNameTag = fullNameTag3;
        } else if (nameData instanceof NameTaggingDisabled) {
            fullNameTag = nameData;
        } else {
            if (!(nameData instanceof FullNameTag)) {
                throw new NoWhenBranchMatchedException();
            }
            fullNameTag = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, new TaggingKt$appendNames$$inlined$mapName$1(nameData, strArr)), ((FullNameTag) nameData).operatorName);
        }
        EventsInit eventsInitMapCheap = EventsKt.mapCheap(events2, fullNameTag, new StateScopeImpl$$ExternalSyntheticLambda0());
        String[] strArr2 = {"patches"};
        if (!z) {
            fullNameTag2 = fullNameTag3;
        } else if (nameData instanceof NameTaggingDisabled) {
            fullNameTag2 = nameData;
        } else {
            if (!(nameData instanceof FullNameTag)) {
                throw new NoWhenBranchMatchedException();
            }
            fullNameTag2 = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, new TaggingKt$appendNames$$inlined$mapName$1(nameData, strArr2)), ((FullNameTag) nameData).operatorName);
        }
        StateScopeImpl$truncateToScope$$inlined$switchDeferredImplSingle$1 stateScopeImpl$truncateToScope$$inlined$switchDeferredImplSingle$1 = new StateScopeImpl$truncateToScope$$inlined$switchDeferredImplSingle$1();
        stateScopeImpl$truncateToScope$$inlined$switchDeferredImplSingle$1.$nameData$inlined = fullNameTag2;
        stateScopeImpl$truncateToScope$$inlined$switchDeferredImplSingle$1.$switchOff$inlined = eventsInitMapCheap;
        VarHandle.storeStoreFence();
        StateScopeImpl$truncateToScope$$inlined$switchDeferredImplSingle$2 stateScopeImpl$truncateToScope$$inlined$switchDeferredImplSingle$2 = new StateScopeImpl$truncateToScope$$inlined$switchDeferredImplSingle$2();
        stateScopeImpl$truncateToScope$$inlined$switchDeferredImplSingle$2.$events$inlined = events;
        VarHandle.storeStoreFence();
        MuxLifecycle muxLifecycleSwitchDeferredImpl = MuxDeferredKt.switchDeferredImpl(nameData, stateScopeImpl$truncateToScope$$inlined$switchDeferredImplSingle$2, new MuxDeferredKt$mergeNodes$switchNode$1(1, stateScopeImpl$truncateToScope$$inlined$switchDeferredImplSingle$1), new SingletonMapK.Factory());
        String[] strArr3 = {"getResult"};
        if (z) {
            if (nameData instanceof NameTaggingDisabled) {
                fullNameTag3 = nameData;
            } else {
                if (!(nameData instanceof FullNameTag)) {
                    throw new NoWhenBranchMatchedException();
                }
                fullNameTag3 = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, new TaggingKt$appendNames$$inlined$mapName$1(nameData, strArr3)), ((FullNameTag) nameData).operatorName);
            }
        }
        return new EventsInit(new Init(nameData, new InitKt$constInit$1(new MuxDeferredKt$mergeNodes$$inlined$mapImpl$1(fullNameTag3, muxLifecycleSwitchDeferredImpl, 3))));
    }

    @Override // com.android.systemui.kairos.TransactionScope
    public final Object sample(Transactional transactional) {
        return this.evalScope.sample(transactional);
    }

    @Override // com.android.systemui.kairos.internal.NetworkScope
    public final void scheduleDeactivation(PushNode pushNode) {
        this.evalScope.scheduleDeactivation(pushNode);
    }
}
