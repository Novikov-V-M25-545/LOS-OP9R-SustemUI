package com.android.systemui.screencapture.record.smallscreen.player.ui.viewmodel;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class VideoPlayerControlsViewModelKt$currentPositionFlow$polling$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ long $pollingDelay;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoPlayerControlsViewModelKt$currentPositionFlow$polling$1(long j, Continuation continuation) {
        super(2, continuation);
        this.$pollingDelay = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        VideoPlayerControlsViewModelKt$currentPositionFlow$polling$1 videoPlayerControlsViewModelKt$currentPositionFlow$polling$1 = new VideoPlayerControlsViewModelKt$currentPositionFlow$polling$1(this.$pollingDelay, continuation);
        videoPlayerControlsViewModelKt$currentPositionFlow$polling$1.L$0 = obj;
        return videoPlayerControlsViewModelKt$currentPositionFlow$polling$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((VideoPlayerControlsViewModelKt$currentPositionFlow$polling$1) create((FlowCollector) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0022  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0044 A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0041 -> B:11:0x0022). Please report as a decompilation issue!!! */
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
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r8.label
            kotlin.Unit r3 = kotlin.Unit.INSTANCE
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L1f
            if (r2 == r5) goto L1b
            if (r2 != r4) goto L13
            goto L1f
        L13:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L1b:
            kotlin.ResultKt.throwOnFailure(r9)
            goto L39
        L1f:
            kotlin.ResultKt.throwOnFailure(r9)
        L22:
            kotlin.coroutines.CoroutineContext r9 = r8.getContext()
            boolean r9 = kotlinx.coroutines.JobKt.isActive(r9)
            if (r9 == 0) goto L44
            long r6 = r8.$pollingDelay
            r8.L$0 = r0
            r8.label = r5
            java.lang.Object r9 = kotlinx.coroutines.DelayKt.m2668delayVtjQ1oo(r6, r8)
            if (r9 != r1) goto L39
            goto L43
        L39:
            r8.L$0 = r0
            r8.label = r4
            java.lang.Object r9 = r0.emit(r3, r8)
            if (r9 != r1) goto L22
        L43:
            return r1
        L44:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.screencapture.record.smallscreen.player.ui.viewmodel.VideoPlayerControlsViewModelKt$currentPositionFlow$polling$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
