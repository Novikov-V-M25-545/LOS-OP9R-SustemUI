package com.android.systemui;

import com.android.systemui.kairos.BuildScope;
import com.android.systemui.kairos.Events;
import com.android.systemui.kairos.EventsLoop;
import com.android.systemui.kairos.Incremental;
import com.android.systemui.kairos.IncrementalLoop;
import com.android.systemui.kairos.IncrementalLoop$$ExternalSyntheticLambda0;
import com.android.systemui.kairos.State;
import com.android.systemui.kairos.StateLoop;
import com.android.systemui.kairos.StateLoop$$ExternalSyntheticLambda0;
import com.android.systemui.kairos.internal.BuildScopeImpl;
import com.android.systemui.kairos.internal.BuildScopeImpl$$ExternalSyntheticLambda0;
import com.android.systemui.kairos.internal.CompletableLazy;
import com.android.systemui.kairos.internal.Init;
import com.android.systemui.kairos.util.NameTaggingDisabled;
import com.android.systemui.kairos.util.TaggingKt;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class KairosBuilderImpl implements KairosActivatable {
    public List _builds;
    public List _startables;

    /* JADX INFO: renamed from: com.android.systemui.KairosBuilderImpl$onActivated$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements KairosActivatable {
        public /* synthetic */ Function1 $block;

        @Override // com.android.systemui.KairosActivatable
        public final void activate(BuildScope buildScope) {
            this.$block.invoke(buildScope);
        }
    }

    @Override // com.android.systemui.KairosActivatable
    public final void activate(BuildScope buildScope) {
        List list = this._builds;
        if (list == null) {
            throw new IllegalStateException("Kairos network has already been initialized");
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((KairosActivatable) it.next()).activate(buildScope);
        }
        this._builds = null;
        KairosBuilderImpl$$ExternalSyntheticLambda0 kairosBuilderImpl$$ExternalSyntheticLambda0 = new KairosBuilderImpl$$ExternalSyntheticLambda0();
        kairosBuilderImpl$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        BuildScopeImpl buildScopeImpl = (BuildScopeImpl) buildScope;
        buildScopeImpl.getClass();
        BuildScopeImpl$$ExternalSyntheticLambda0 buildScopeImpl$$ExternalSyntheticLambda0 = new BuildScopeImpl$$ExternalSyntheticLambda0(1);
        buildScopeImpl$$ExternalSyntheticLambda0.f$0 = kairosBuilderImpl$$ExternalSyntheticLambda0;
        buildScopeImpl$$ExternalSyntheticLambda0.f$1 = buildScopeImpl;
        VarHandle.storeStoreFence();
        buildScopeImpl.deferAction(buildScopeImpl$$ExternalSyntheticLambda0);
    }

    public final Events buildEvents(Function1 function1) {
        EventsLoop eventsLoop = new EventsLoop();
        List list = this._builds;
        if (list == null) {
            throw new IllegalStateException("Kairos network has already been initialized");
        }
        KairosBuilderImpl$buildState$1$1 kairosBuilderImpl$buildState$1$1 = new KairosBuilderImpl$buildState$1$1(1);
        kairosBuilderImpl$buildState$1$1.$this_apply = eventsLoop;
        kairosBuilderImpl$buildState$1$1.$block = function1;
        VarHandle.storeStoreFence();
        list.add(kairosBuilderImpl$buildState$1$1);
        return eventsLoop;
    }

    public final Incremental buildIncremental(Function1 function1) {
        IncrementalLoop incrementalLoop = new IncrementalLoop();
        NameTaggingDisabled nameTaggingDisabled = NameTaggingDisabled.INSTANCE;
        incrementalLoop.nameData = nameTaggingDisabled;
        TaggingKt.forceInit(nameTaggingDisabled);
        incrementalLoop.deferred = new CompletableLazy(1);
        IncrementalLoop$$ExternalSyntheticLambda0 incrementalLoop$$ExternalSyntheticLambda0 = new IncrementalLoop$$ExternalSyntheticLambda0();
        incrementalLoop$$ExternalSyntheticLambda0.f$0 = incrementalLoop;
        VarHandle.storeStoreFence();
        incrementalLoop.init = new Init(nameTaggingDisabled, incrementalLoop$$ExternalSyntheticLambda0);
        VarHandle.storeStoreFence();
        List list = this._builds;
        if (list == null) {
            throw new IllegalStateException("Kairos network has already been initialized");
        }
        KairosBuilderImpl$buildState$1$1 kairosBuilderImpl$buildState$1$1 = new KairosBuilderImpl$buildState$1$1(2);
        kairosBuilderImpl$buildState$1$1.$this_apply = incrementalLoop;
        kairosBuilderImpl$buildState$1$1.$block = function1;
        VarHandle.storeStoreFence();
        list.add(kairosBuilderImpl$buildState$1$1);
        return incrementalLoop;
    }

    public final State buildState(Function1 function1) {
        StateLoop stateLoop = new StateLoop();
        NameTaggingDisabled nameTaggingDisabled = NameTaggingDisabled.INSTANCE;
        stateLoop.nameData = nameTaggingDisabled;
        stateLoop.deferred = new CompletableLazy(3);
        StateLoop$$ExternalSyntheticLambda0 stateLoop$$ExternalSyntheticLambda0 = new StateLoop$$ExternalSyntheticLambda0();
        stateLoop$$ExternalSyntheticLambda0.f$0 = stateLoop;
        VarHandle.storeStoreFence();
        stateLoop.init = new Init(nameTaggingDisabled, stateLoop$$ExternalSyntheticLambda0);
        VarHandle.storeStoreFence();
        List list = this._builds;
        if (list == null) {
            throw new IllegalStateException("Kairos network has already been initialized");
        }
        KairosBuilderImpl$buildState$1$1 kairosBuilderImpl$buildState$1$1 = new KairosBuilderImpl$buildState$1$1(0);
        kairosBuilderImpl$buildState$1$1.$this_apply = stateLoop;
        kairosBuilderImpl$buildState$1$1.$block = function1;
        VarHandle.storeStoreFence();
        list.add(kairosBuilderImpl$buildState$1$1);
        return stateLoop;
    }

    public final void onActivated(Function1 function1) {
        List list = this._startables;
        if (list == null) {
            throw new IllegalStateException("Kairos network has already been initialized");
        }
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$block = function1;
        VarHandle.storeStoreFence();
        list.add(anonymousClass1);
    }
}
