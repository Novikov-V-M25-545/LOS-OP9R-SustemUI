package com.android.systemui.kairos;

import com.android.systemui.kairos.internal.BuildScopeImpl;
import com.android.systemui.kairos.internal.Init;
import com.android.systemui.kairos.util.FullNameTag;
import com.android.systemui.kairos.util.NameData;
import com.android.systemui.kairos.util.NameTaggingDisabled;
import com.android.systemui.kairos.util.PartialNameTag;
import com.android.systemui.kairos.util.TaggingKt;
import com.android.systemui.kairos.util.TaggingKt$appendNames$$inlined$mapName$1;
import java.lang.invoke.VarHandle;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public interface BuildScope extends KairosScope, StateScope {
    static IncrementalInit applyLatestSpecForKey$default(BuildScope buildScope, IncrementalInit incrementalInit, PartialNameTag partialNameTag) {
        NameData fullNameTag;
        BuildScopeImpl buildScopeImpl = (BuildScopeImpl) buildScope;
        buildScopeImpl.getClass();
        NameData nameData = TaggingKt.toNameData(partialNameTag, "Incremental.applyLatestSpecForKey");
        String[] strArr = {"updates"};
        boolean z = TaggingKt.TaggingEnabled;
        NameData fullNameTag2 = NameTaggingDisabled.INSTANCE;
        if (!z) {
            fullNameTag = fullNameTag2;
        } else if (nameData instanceof NameTaggingDisabled) {
            fullNameTag = nameData;
        } else {
            if (!(nameData instanceof FullNameTag)) {
                throw new NoWhenBranchMatchedException();
            }
            fullNameTag = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, new TaggingKt$appendNames$$inlined$mapName$1(nameData, strArr)), ((FullNameTag) nameData).operatorName);
        }
        IncrementalKt$$ExternalSyntheticLambda4 incrementalKt$$ExternalSyntheticLambda4 = new IncrementalKt$$ExternalSyntheticLambda4(0);
        incrementalKt$$ExternalSyntheticLambda4.f$0 = incrementalInit;
        VarHandle.storeStoreFence();
        EventsInit eventsInit = new EventsInit(new Init(fullNameTag, incrementalKt$$ExternalSyntheticLambda4));
        DeferredValue deferredValueSampleDeferred = buildScopeImpl.sampleDeferred(incrementalInit);
        String[] strArr2 = {"applyLatestSpecForKey"};
        if (z) {
            if (nameData instanceof NameTaggingDisabled) {
                fullNameTag2 = nameData;
            } else {
                if (!(nameData instanceof FullNameTag)) {
                    throw new NoWhenBranchMatchedException();
                }
                fullNameTag2 = new FullNameTag(LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, new TaggingKt$appendNames$$inlined$mapName$1(nameData, strArr2)), ((FullNameTag) nameData).operatorName);
            }
        }
        Pair pairApplyLatestSpecForKey = buildScopeImpl.applyLatestSpecForKey(eventsInit, deferredValueSampleDeferred, null, fullNameTag2);
        return buildScopeImpl.stateScope.foldStateMapIncrementally((Events) pairApplyLatestSpecForKey.component1(), (DeferredValue) pairApplyLatestSpecForKey.component2(), nameData);
    }

    static /* synthetic */ void observeSync$default(BuildScope buildScope, Events events, NameData nameData, int i) {
        if ((i & 1) != 0) {
            nameData = null;
        }
        ((BuildScopeImpl) buildScope).observeSync(events, nameData, new BuildScope$$ExternalSyntheticLambda0());
    }

    default State scanToState(Flow flow, Pair pair, PartialNameTag partialNameTag) {
        NameData fullNameTag;
        NameData nameData = TaggingKt.toNameData(partialNameTag, "Flow.scanToStateApply");
        BuildScopeKt$$ExternalSyntheticLambda1 buildScopeKt$$ExternalSyntheticLambda1 = new BuildScopeKt$$ExternalSyntheticLambda1(3);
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
        return StateScopeKt.holdState(this, nameData, BuildScopeKt.toEvents(this, fullNameTag, FlowKt.runningFold(flow, pair, new BuildScopeKt$scanToState$1(3, buildScopeKt$$ExternalSyntheticLambda1, Intrinsics.Kotlin.class, "suspendConversion0", "scanToState$suspendConversion0(Lkotlin/jvm/functions/Function2;Ljava/lang/Object;Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0))), pair);
    }

    default State toState(StateFlow stateFlow, PartialNameTag partialNameTag) {
        NameData fullNameTag;
        NameData nameData = TaggingKt.toNameData(partialNameTag, "StateFlow.toState");
        Object value = stateFlow.getValue();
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
        return StateScopeKt.holdState(this, nameData, ((BuildScopeImpl) this).events(fullNameTag, new BuildScopeKt$toState$1(stateFlow, value, null)), value);
    }
}
