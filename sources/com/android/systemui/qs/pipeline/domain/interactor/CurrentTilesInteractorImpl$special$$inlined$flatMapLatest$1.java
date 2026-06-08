package com.android.systemui.qs.pipeline.domain.interactor;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class CurrentTilesInteractorImpl$special$$inlined$flatMapLatest$1 extends SuspendLambda implements Function3 {
    int I$0;
    int I$1;
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    Object L$3;
    int label;
    final /* synthetic */ CurrentTilesInteractorImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CurrentTilesInteractorImpl$special$$inlined$flatMapLatest$1(CurrentTilesInteractorImpl currentTilesInteractorImpl, Continuation continuation) {
        super(3, continuation);
        this.this$0 = currentTilesInteractorImpl;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        CurrentTilesInteractorImpl$special$$inlined$flatMapLatest$1 currentTilesInteractorImpl$special$$inlined$flatMapLatest$1 = new CurrentTilesInteractorImpl$special$$inlined$flatMapLatest$1(this.this$0, (Continuation) obj3);
        currentTilesInteractorImpl$special$$inlined$flatMapLatest$1.L$0 = (FlowCollector) obj;
        currentTilesInteractorImpl$special$$inlined$flatMapLatest$1.L$1 = obj2;
        return currentTilesInteractorImpl$special$$inlined$flatMapLatest$1.invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0084, code lost:
    
        if (kotlinx.coroutines.flow.FlowKt.emitAll(r1, r9, r8) == r2) goto L20;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            java.lang.Object r0 = r8.L$0
            kotlinx.coroutines.flow.FlowCollector r0 = (kotlinx.coroutines.flow.FlowCollector) r0
            java.lang.Object r1 = r8.L$1
            kotlin.coroutines.intrinsics.CoroutineSingletons r2 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r3 = r8.label
            r4 = 2
            r5 = 1
            r6 = 0
            if (r3 == 0) goto L2e
            if (r3 == r5) goto L20
            if (r3 != r4) goto L18
            kotlin.ResultKt.throwOnFailure(r9)
            goto L87
        L18:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L20:
            int r0 = r8.I$0
            java.lang.Object r1 = r8.L$3
            kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
            java.lang.Object r1 = r8.L$2
            kotlinx.coroutines.flow.FlowCollector r1 = (kotlinx.coroutines.flow.FlowCollector) r1
            kotlin.ResultKt.throwOnFailure(r9)
            goto L55
        L2e:
            kotlin.ResultKt.throwOnFailure(r9)
            java.lang.Number r1 = (java.lang.Number) r1
            int r9 = r1.intValue()
            com.android.systemui.qs.pipeline.domain.interactor.CurrentTilesInteractorImpl r1 = r8.this$0
            com.android.systemui.qs.pipeline.data.repository.TileSpecSettingsRepository r1 = r1.tileSpecRepository
            r8.L$0 = r6
            r8.L$1 = r6
            r8.L$2 = r0
            r8.L$3 = r6
            r8.I$0 = r9
            r3 = 0
            r8.I$1 = r3
            r8.label = r5
            java.lang.Object r1 = r1.tilesSpecs(r9, r8)
            if (r1 != r2) goto L51
            goto L86
        L51:
            r7 = r0
            r0 = r9
            r9 = r1
            r1 = r7
        L55:
            kotlinx.coroutines.flow.Flow r9 = (kotlinx.coroutines.flow.Flow) r9
            com.android.systemui.qs.pipeline.domain.interactor.CurrentTilesInteractorImpl r3 = r8.this$0
            com.android.systemui.qs.pipeline.data.repository.InstalledTilesComponentRepositoryImpl r3 = r3.installedTilesComponentRepository
            java.util.Map r5 = r3.userMap
            monitor-enter(r5)
            kotlinx.coroutines.flow.StateFlow r3 = r3.getForUserLocked(r0)     // Catch: java.lang.Throwable -> L8a
            monitor-exit(r5)
            com.android.systemui.qs.pipeline.data.repository.InstalledTilesComponentRepositoryImpl$getInstalledTilesComponents$$inlined$map$1 r5 = new com.android.systemui.qs.pipeline.data.repository.InstalledTilesComponentRepositoryImpl$getInstalledTilesComponents$$inlined$map$1
            r5.<init>()
            r5.$this_unsafeTransform$inlined = r3
            java.lang.invoke.VarHandle.storeStoreFence()
            com.android.systemui.qs.pipeline.domain.interactor.CurrentTilesInteractorImpl$userAndTiles$1$1 r3 = new com.android.systemui.qs.pipeline.domain.interactor.CurrentTilesInteractorImpl$userAndTiles$1$1
            r3.<init>(r0, r6)
            kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 r9 = kotlinx.coroutines.flow.FlowKt.flowCombine(r9, r5, r3)
            r8.L$0 = r6
            r8.L$1 = r6
            r8.L$2 = r6
            r8.L$3 = r6
            r8.label = r4
            java.lang.Object r8 = kotlinx.coroutines.flow.FlowKt.emitAll(r1, r9, r8)
            if (r8 != r2) goto L87
        L86:
            return r2
        L87:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        L8a:
            r8 = move-exception
            monitor-exit(r5)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.pipeline.domain.interactor.CurrentTilesInteractorImpl$special$$inlined$flatMapLatest$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
