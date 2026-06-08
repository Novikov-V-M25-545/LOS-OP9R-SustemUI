package com.android.systemui.qs.pipeline.data.repository;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class TileSpecSettingsRepository$getTileRepositoryForUser$2$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ int $userId;
    final /* synthetic */ UserTileSpecRepository $userTileRepository;
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ TileSpecSettingsRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TileSpecSettingsRepository$getTileRepositoryForUser$2$1(UserTileSpecRepository userTileSpecRepository, TileSpecSettingsRepository tileSpecSettingsRepository, int i, Continuation continuation) {
        super(2, continuation);
        this.$userTileRepository = userTileSpecRepository;
        this.this$0 = tileSpecSettingsRepository;
        this.$userId = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new TileSpecSettingsRepository$getTileRepositoryForUser$2$1(this.$userTileRepository, this.this$0, this.$userId, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((TileSpecSettingsRepository$getTileRepositoryForUser$2$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x006d, code lost:
    
        if (r5.send(r6, r9) == r0) goto L20;
     */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0070  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x006d -> B:7:0x0018). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            r9 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r9.label
            r2 = 0
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L2a
            if (r1 == r4) goto L22
            if (r1 != r3) goto L1a
            java.lang.Object r1 = r9.L$1
            com.android.systemui.qs.pipeline.shared.TilesUpgradePath r1 = (com.android.systemui.qs.pipeline.shared.TilesUpgradePath) r1
            java.lang.Object r1 = r9.L$0
            kotlinx.coroutines.channels.BufferedChannel$BufferedChannelIterator r1 = (kotlinx.coroutines.channels.BufferedChannel.BufferedChannelIterator) r1
            kotlin.ResultKt.throwOnFailure(r10)
        L18:
            r10 = r1
            goto L35
        L1a:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L22:
            java.lang.Object r1 = r9.L$0
            kotlinx.coroutines.channels.BufferedChannel$BufferedChannelIterator r1 = (kotlinx.coroutines.channels.BufferedChannel.BufferedChannelIterator) r1
            kotlin.ResultKt.throwOnFailure(r10)
            goto L45
        L2a:
            kotlin.ResultKt.throwOnFailure(r10)
            com.android.systemui.qs.pipeline.data.repository.UserTileSpecRepository r10 = r9.$userTileRepository
            kotlinx.coroutines.channels.BufferedChannel r10 = r10.tilesUpgradePath
            kotlinx.coroutines.channels.BufferedChannel$BufferedChannelIterator r10 = r10.iterator()
        L35:
            r9.L$0 = r10
            r9.L$1 = r2
            r9.label = r4
            java.lang.Object r1 = r10.hasNext(r9)
            if (r1 != r0) goto L42
            goto L6f
        L42:
            r8 = r1
            r1 = r10
            r10 = r8
        L45:
            java.lang.Boolean r10 = (java.lang.Boolean) r10
            boolean r10 = r10.booleanValue()
            if (r10 == 0) goto L70
            java.lang.Object r10 = r1.next()
            com.android.systemui.qs.pipeline.shared.TilesUpgradePath r10 = (com.android.systemui.qs.pipeline.shared.TilesUpgradePath) r10
            com.android.systemui.qs.pipeline.data.repository.TileSpecSettingsRepository r5 = r9.this$0
            kotlinx.coroutines.channels.BufferedChannel r5 = r5._tilesUpgradePath
            int r6 = r9.$userId
            java.lang.Integer r7 = new java.lang.Integer
            r7.<init>(r6)
            kotlin.Pair r6 = new kotlin.Pair
            r6.<init>(r10, r7)
            r9.L$0 = r1
            r9.L$1 = r2
            r9.label = r3
            java.lang.Object r10 = r5.send(r6, r9)
            if (r10 != r0) goto L18
        L6f:
            return r0
        L70:
            kotlin.Unit r9 = kotlin.Unit.INSTANCE
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.pipeline.data.repository.TileSpecSettingsRepository$getTileRepositoryForUser$2$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
