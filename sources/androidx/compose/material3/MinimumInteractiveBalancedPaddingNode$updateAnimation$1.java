package androidx.compose.material3;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class MinimumInteractiveBalancedPaddingNode$updateAnimation$1 extends SuspendLambda implements Function2 {
    int label;
    final /* synthetic */ MinimumInteractiveBalancedPaddingNode this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MinimumInteractiveBalancedPaddingNode$updateAnimation$1(MinimumInteractiveBalancedPaddingNode minimumInteractiveBalancedPaddingNode, Continuation continuation) {
        super(2, continuation);
        this.this$0 = minimumInteractiveBalancedPaddingNode;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new MinimumInteractiveBalancedPaddingNode$updateAnimation$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MinimumInteractiveBalancedPaddingNode$updateAnimation$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0041, code lost:
    
        if (r12 == r0) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x005f, code lost:
    
        if (r12 == r0) goto L20;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            r11 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r11.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L1c
            if (r1 == r3) goto L18
            if (r1 != r2) goto L10
            kotlin.ResultKt.throwOnFailure(r12)
            goto L62
        L10:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L18:
            kotlin.ResultKt.throwOnFailure(r12)
            goto L44
        L1c:
            kotlin.ResultKt.throwOnFailure(r12)
            androidx.compose.material3.MinimumInteractiveBalancedPaddingNode r12 = r11.this$0
            boolean r1 = r12.hasVisibleLeadingContent
            if (r1 != 0) goto L47
            boolean r1 = r12.hasVisibleTrailingContent
            if (r1 != 0) goto L47
            androidx.compose.animation.core.Animatable r4 = r12.paddingAnimation
            java.lang.Float r5 = new java.lang.Float
            r12 = 1065353216(0x3f800000, float:1.0)
            r5.<init>(r12)
            androidx.compose.material3.MinimumInteractiveBalancedPaddingNode r12 = r11.this$0
            androidx.compose.animation.core.FiniteAnimationSpec r6 = r12.animationSpec
            r11.label = r3
            r7 = 0
            r8 = 0
            r10 = 12
            r9 = r11
            java.lang.Object r12 = androidx.compose.animation.core.Animatable.animateTo$default(r4, r5, r6, r7, r8, r9, r10)
            if (r12 != r0) goto L44
            goto L61
        L44:
            androidx.compose.animation.core.AnimationResult r12 = (androidx.compose.animation.core.AnimationResult) r12
            goto L64
        L47:
            r6 = r11
            androidx.compose.animation.core.Animatable r1 = r12.paddingAnimation
            r11 = r2
            java.lang.Float r2 = new java.lang.Float
            r12 = 0
            r2.<init>(r12)
            androidx.compose.material3.MinimumInteractiveBalancedPaddingNode r12 = r6.this$0
            androidx.compose.animation.core.FiniteAnimationSpec r3 = r12.animationSpec
            r6.label = r11
            r4 = 0
            r5 = 0
            r7 = 12
            java.lang.Object r12 = androidx.compose.animation.core.Animatable.animateTo$default(r1, r2, r3, r4, r5, r6, r7)
            if (r12 != r0) goto L62
        L61:
            return r0
        L62:
            androidx.compose.animation.core.AnimationResult r12 = (androidx.compose.animation.core.AnimationResult) r12
        L64:
            kotlin.Unit r11 = kotlin.Unit.INSTANCE
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.MinimumInteractiveBalancedPaddingNode$updateAnimation$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
