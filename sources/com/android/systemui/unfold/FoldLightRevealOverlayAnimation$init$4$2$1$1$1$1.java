package com.android.systemui.unfold;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class FoldLightRevealOverlayAnimation$init$4$2$1$1$1$1 extends SuspendLambda implements Function2 {
    Object L$0;
    int label;
    final /* synthetic */ FoldLightRevealOverlayAnimation this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FoldLightRevealOverlayAnimation$init$4$2$1$1$1$1(FoldLightRevealOverlayAnimation foldLightRevealOverlayAnimation, Continuation continuation) {
        super(2, continuation);
        this.this$0 = foldLightRevealOverlayAnimation;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new FoldLightRevealOverlayAnimation$init$4$2$1$1$1$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((FoldLightRevealOverlayAnimation$init$4$2$1$1$1$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0038, code lost:
    
        if (r6 == r0) goto L23;
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x005a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x005b A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r6) throws java.lang.Throwable {
        /*
            r5 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r5.label
            r2 = 2
            r3 = 1
            r4 = 0
            if (r1 == 0) goto L21
            if (r1 == r3) goto L1d
            if (r1 != r2) goto L15
            java.lang.Object r5 = r5.L$0
            java.lang.Runnable r5 = (java.lang.Runnable) r5
            kotlin.ResultKt.throwOnFailure(r6)
            return r6
        L15:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L1d:
            kotlin.ResultKt.throwOnFailure(r6)
            goto L3b
        L21:
            kotlin.ResultKt.throwOnFailure(r6)
            com.android.systemui.unfold.FoldLightRevealOverlayAnimation r6 = r5.this$0
            kotlinx.coroutines.CompletableDeferredImpl r1 = kotlinx.coroutines.CompletableDeferredKt.CompletableDeferred$default()
            r6.readyCallback = r1
            com.android.systemui.unfold.FoldLightRevealOverlayAnimation r6 = r5.this$0
            kotlinx.coroutines.CompletableDeferredImpl r6 = r6.readyCallback
            if (r6 == 0) goto L3e
            r5.label = r3
            java.lang.Object r6 = r6.awaitInternal(r5)
            if (r6 != r0) goto L3b
            goto L5a
        L3b:
            java.lang.Runnable r6 = (java.lang.Runnable) r6
            goto L3f
        L3e:
            r6 = r4
        L3f:
            com.android.systemui.unfold.FoldLightRevealOverlayAnimation r1 = r5.this$0
            r1.readyCallback = r4
            com.android.systemui.unfold.FoldLightRevealOverlayAnimation r1 = r5.this$0
            com.android.systemui.unfold.FullscreenLightRevealAnimationController r1 = r1.controller
            if (r1 != 0) goto L4a
            r1 = r4
        L4a:
            r3 = 0
            r1.addOverlay(r3, r6)
            com.android.systemui.unfold.FoldLightRevealOverlayAnimation r6 = r5.this$0
            r5.L$0 = r4
            r5.label = r2
            java.lang.Object r5 = com.android.systemui.unfold.FoldLightRevealOverlayAnimation.access$waitForScreenTurnedOn(r6, r5)
            if (r5 != r0) goto L5b
        L5a:
            return r0
        L5b:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.unfold.FoldLightRevealOverlayAnimation$init$4$2$1$1$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
