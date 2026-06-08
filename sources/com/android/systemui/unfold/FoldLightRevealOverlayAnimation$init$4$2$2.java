package com.android.systemui.unfold;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class FoldLightRevealOverlayAnimation$init$4$2$2 extends SuspendLambda implements Function3 {
    int label;
    final /* synthetic */ FoldLightRevealOverlayAnimation this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FoldLightRevealOverlayAnimation$init$4$2$2(FoldLightRevealOverlayAnimation foldLightRevealOverlayAnimation, Continuation continuation) {
        super(3, continuation);
        this.this$0 = foldLightRevealOverlayAnimation;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        FoldLightRevealOverlayAnimation$init$4$2$2 foldLightRevealOverlayAnimation$init$4$2$2 = new FoldLightRevealOverlayAnimation$init$4$2$2(this.this$0, (Continuation) obj3);
        Unit unit = Unit.INSTANCE;
        foldLightRevealOverlayAnimation$init$4$2$2.invokeSuspend(unit);
        return unit;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002b  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r3) {
        /*
            r2 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r0 = r2.label
            if (r0 != 0) goto L38
            kotlin.ResultKt.throwOnFailure(r3)
            com.android.systemui.unfold.FoldLightRevealOverlayAnimation r3 = r2.this$0
            com.android.systemui.unfold.FullscreenLightRevealAnimationController r3 = r3.controller
            r0 = 0
            if (r3 != 0) goto L11
            r3 = r0
        L11:
            r3.ensureOverlayRemoved()
            com.android.systemui.unfold.FoldLightRevealOverlayAnimation r3 = r2.this$0
            kotlinx.coroutines.CompletableDeferredImpl r3 = r3.readyCallback
            if (r3 == 0) goto L2b
            boolean r1 = r3.isCompleted()
            if (r1 == 0) goto L21
            goto L22
        L21:
            r3 = r0
        L22:
            if (r3 == 0) goto L2b
            java.lang.Object r3 = r3.getCompletedInternal$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host()
            java.lang.Runnable r3 = (java.lang.Runnable) r3
            goto L2c
        L2b:
            r3 = r0
        L2c:
            if (r3 == 0) goto L31
            r3.run()
        L31:
            com.android.systemui.unfold.FoldLightRevealOverlayAnimation r2 = r2.this$0
            r2.readyCallback = r0
            kotlin.Unit r2 = kotlin.Unit.INSTANCE
            return r2
        L38:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "call to 'resume' before 'invoke' with coroutine"
            r2.<init>(r3)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.unfold.FoldLightRevealOverlayAnimation$init$4$2$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
