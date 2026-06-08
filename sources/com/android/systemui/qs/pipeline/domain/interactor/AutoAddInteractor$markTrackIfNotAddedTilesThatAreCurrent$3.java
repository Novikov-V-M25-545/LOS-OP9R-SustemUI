package com.android.systemui.qs.pipeline.domain.interactor;

import java.util.List;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class AutoAddInteractor$markTrackIfNotAddedTilesThatAreCurrent$3 implements FlowCollector {
    public /* synthetic */ List $trackIfNotAddedSpecs;
    public /* synthetic */ int $userId;
    public /* synthetic */ AutoAddInteractor this$0;

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.FlowCollector
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object emit(java.util.List r9, kotlin.coroutines.Continuation r10) {
        /*
            r8 = this;
            boolean r0 = r10 instanceof com.android.systemui.qs.pipeline.domain.interactor.AutoAddInteractor$markTrackIfNotAddedTilesThatAreCurrent$3$emit$1
            if (r0 == 0) goto L13
            r0 = r10
            com.android.systemui.qs.pipeline.domain.interactor.AutoAddInteractor$markTrackIfNotAddedTilesThatAreCurrent$3$emit$1 r0 = (com.android.systemui.qs.pipeline.domain.interactor.AutoAddInteractor$markTrackIfNotAddedTilesThatAreCurrent$3$emit$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.qs.pipeline.domain.interactor.AutoAddInteractor$markTrackIfNotAddedTilesThatAreCurrent$3$emit$1 r0 = new com.android.systemui.qs.pipeline.domain.interactor.AutoAddInteractor$markTrackIfNotAddedTilesThatAreCurrent$3$emit$1
            r0.<init>(r8, r10)
        L18:
            java.lang.Object r10 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L48
            if (r2 != r4) goto L40
            int r8 = r0.I$1
            int r9 = r0.I$0
            java.lang.Object r2 = r0.L$5
            com.android.systemui.qs.pipeline.shared.TileSpec r2 = (com.android.systemui.qs.pipeline.shared.TileSpec) r2
            java.lang.Object r2 = r0.L$3
            java.util.Iterator r2 = (java.util.Iterator) r2
            java.lang.Object r5 = r0.L$2
            com.android.systemui.qs.pipeline.domain.interactor.AutoAddInteractor r5 = (com.android.systemui.qs.pipeline.domain.interactor.AutoAddInteractor) r5
            java.lang.Object r6 = r0.L$1
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            java.lang.Object r6 = r0.L$0
            java.util.List r6 = (java.util.List) r6
            kotlin.ResultKt.throwOnFailure(r10)
            goto L79
        L40:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L48:
            kotlin.ResultKt.throwOnFailure(r10)
            java.util.List r10 = r8.$trackIfNotAddedSpecs
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.util.Iterator r9 = r9.iterator()
        L56:
            boolean r5 = r9.hasNext()
            if (r5 == 0) goto L6d
            java.lang.Object r5 = r9.next()
            r6 = r5
            com.android.systemui.qs.pipeline.shared.TileSpec r6 = (com.android.systemui.qs.pipeline.shared.TileSpec) r6
            boolean r6 = r10.contains(r6)
            if (r6 == 0) goto L56
            r2.add(r5)
            goto L56
        L6d:
            com.android.systemui.qs.pipeline.domain.interactor.AutoAddInteractor r9 = r8.this$0
            int r8 = r8.$userId
            java.util.Iterator r10 = r2.iterator()
            r5 = r9
            r2 = r10
            r9 = r8
            r8 = r3
        L79:
            boolean r10 = r2.hasNext()
            if (r10 == 0) goto La3
            java.lang.Object r10 = r2.next()
            com.android.systemui.qs.pipeline.shared.TileSpec r10 = (com.android.systemui.qs.pipeline.shared.TileSpec) r10
            com.android.systemui.qs.pipeline.data.repository.AutoAddSettingRepository r6 = r5.repository
            r7 = 0
            r0.L$0 = r7
            r0.L$1 = r7
            r0.L$2 = r5
            r0.L$3 = r2
            r0.L$4 = r7
            r0.L$5 = r7
            r0.I$0 = r9
            r0.I$1 = r8
            r0.I$2 = r3
            r0.label = r4
            java.lang.Object r10 = r6.markTileAdded(r9, r10, r0)
            if (r10 != r1) goto L79
            return r1
        La3:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.pipeline.domain.interactor.AutoAddInteractor$markTrackIfNotAddedTilesThatAreCurrent$3.emit(java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
