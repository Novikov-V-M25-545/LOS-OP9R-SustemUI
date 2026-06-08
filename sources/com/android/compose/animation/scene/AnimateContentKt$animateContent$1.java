package com.android.compose.animation.scene;

import com.android.compose.animation.scene.content.state.TransitionState;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class AnimateContentKt$animateContent$1 extends SuspendLambda implements Function1 {
    final /* synthetic */ MutableSceneTransitionLayoutStateImpl $layoutState;
    final /* synthetic */ OneOffAnimation $oneOffAnimation;
    final /* synthetic */ float $targetProgress;
    final /* synthetic */ TransitionState.Transition $transition;
    float F$0;
    float F$1;
    float F$2;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnimateContentKt$animateContent$1(TransitionState.Transition transition, MutableSceneTransitionLayoutStateImpl mutableSceneTransitionLayoutStateImpl, float f, OneOffAnimation oneOffAnimation, Continuation continuation) {
        super(1, continuation);
        this.$transition = transition;
        this.$layoutState = mutableSceneTransitionLayoutStateImpl;
        this.$targetProgress = f;
        this.$oneOffAnimation = oneOffAnimation;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Continuation continuation) {
        return new AnimateContentKt$animateContent$1(this.$transition, this.$layoutState, this.$targetProgress, this.$oneOffAnimation, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((AnimateContentKt$animateContent$1) create((Continuation) obj)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x00d9, code lost:
    
        if (androidx.compose.animation.core.Animatable.animateTo$default(r6, r10, r2, r8, null, r11, 8) != r7) goto L40;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            Method dump skipped, instruction units count: 223
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.compose.animation.scene.AnimateContentKt$animateContent$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
