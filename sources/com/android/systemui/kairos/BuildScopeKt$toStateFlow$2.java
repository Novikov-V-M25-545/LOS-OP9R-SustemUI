package com.android.systemui.kairos;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class BuildScopeKt$toStateFlow$2 implements StateFlow {
    public /* synthetic */ StateFlowImpl $innerStateFlow;

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.Flow
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object collect(kotlinx.coroutines.flow.FlowCollector r5, kotlin.coroutines.Continuation r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.android.systemui.kairos.BuildScopeKt$toStateFlow$2$collect$1
            if (r0 == 0) goto L13
            r0 = r6
            com.android.systemui.kairos.BuildScopeKt$toStateFlow$2$collect$1 r0 = (com.android.systemui.kairos.BuildScopeKt$toStateFlow$2$collect$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.kairos.BuildScopeKt$toStateFlow$2$collect$1 r0 = new com.android.systemui.kairos.BuildScopeKt$toStateFlow$2$collect$1
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L34
            if (r2 == r3) goto L2b
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L2b:
            java.lang.Object r4 = r0.L$0
            kotlinx.coroutines.flow.FlowCollector r4 = (kotlinx.coroutines.flow.FlowCollector) r4
            kotlin.KotlinNothingValueException r4 = androidx.compose.foundation.text.input.internal.AndroidLegacyPlatformTextInputServiceAdapter$startInput$2$1$1$$ExternalSyntheticOutline0.m(r6)
            throw r4
        L34:
            kotlin.ResultKt.throwOnFailure(r6)
            kotlinx.coroutines.flow.StateFlowImpl r4 = r4.$innerStateFlow
            com.android.systemui.kairos.BuildScopeKt$toState$1$2 r6 = new com.android.systemui.kairos.BuildScopeKt$toState$1$2
            r2 = 2
            r6.<init>(r2)
            r6.$$this$events = r5
            java.lang.invoke.VarHandle.storeStoreFence()
            r5 = 0
            r0.L$0 = r5
            r0.label = r3
            r4.collect(r6, r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.kairos.BuildScopeKt$toStateFlow$2.collect(kotlinx.coroutines.flow.FlowCollector, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // kotlinx.coroutines.flow.SharedFlow
    public final List getReplayCache() {
        List replayCache = this.$innerStateFlow.getReplayCache();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(replayCache, 10));
        Iterator it = replayCache.iterator();
        while (it.hasNext()) {
            arrayList.add(((DeferredValue) it.next()).unwrapped.getValue());
        }
        return arrayList;
    }

    @Override // kotlinx.coroutines.flow.StateFlow
    public final Object getValue() {
        return ((DeferredValue) this.$innerStateFlow.getValue()).unwrapped.getValue();
    }
}
