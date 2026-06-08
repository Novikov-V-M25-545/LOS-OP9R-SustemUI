package com.android.compose.animation.scene;

import androidx.compose.animation.core.AnimationSpec;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class PredictiveBackHandlerKt$animateProgress$2$collectionJob$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ SwipeAnimation $animation;
    final /* synthetic */ AnimationSpec $cancelSpec;
    final /* synthetic */ AnimationSpec $commitSpec;
    final /* synthetic */ Flow $progress;
    final /* synthetic */ MutableSceneTransitionLayoutStateImpl $state;
    Object L$0;
    int label;

    /* JADX INFO: renamed from: com.android.compose.animation.scene.PredictiveBackHandlerKt$animateProgress$2$collectionJob$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ SwipeAnimation $animation;
        /* synthetic */ float F$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(SwipeAnimation swipeAnimation, Continuation continuation) {
            super(2, continuation);
            this.$animation = swipeAnimation;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$animation, continuation);
            anonymousClass1.F$0 = ((Number) obj).floatValue();
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            AnonymousClass1 anonymousClass1 = (AnonymousClass1) create(Float.valueOf(((Number) obj).floatValue()), (Continuation) obj2);
            Unit unit = Unit.INSTANCE;
            anonymousClass1.invokeSuspend(unit);
            return unit;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            float f = this.F$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            SwipeAnimation swipeAnimation = this.$animation;
            if (f < 0.0f) {
                f = 0.0f;
            }
            if (f > 1.0f) {
                f = 1.0f;
            }
            swipeAnimation.setDragOffset(f);
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PredictiveBackHandlerKt$animateProgress$2$collectionJob$1(Flow flow, SwipeAnimation swipeAnimation, AnimationSpec animationSpec, AnimationSpec animationSpec2, MutableSceneTransitionLayoutStateImpl mutableSceneTransitionLayoutStateImpl, Continuation continuation) {
        super(2, continuation);
        this.$progress = flow;
        this.$animation = swipeAnimation;
        this.$commitSpec = animationSpec;
        this.$cancelSpec = animationSpec2;
        this.$state = mutableSceneTransitionLayoutStateImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new PredictiveBackHandlerKt$animateProgress$2$collectionJob$1(this.$progress, this.$animation, this.$commitSpec, this.$cancelSpec, this.$state, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((PredictiveBackHandlerKt$animateProgress$2$collectionJob$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x004b, code lost:
    
        if (com.android.compose.animation.scene.PredictiveBackHandlerKt.access$animateProgress$animateOffset(r8, r1, r5, r6, r7) == r0) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x005e, code lost:
    
        if (com.android.compose.animation.scene.PredictiveBackHandlerKt.access$animateProgress$animateOffset(r8, r1, r4, r5, r7) != r0) goto L23;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r7.label
            r2 = 0
            r3 = 3
            r4 = 2
            r5 = 1
            if (r1 == 0) goto L28
            if (r1 == r5) goto L24
            if (r1 == r4) goto L20
            if (r1 != r3) goto L18
            java.lang.Object r7 = r7.L$0
            java.util.concurrent.CancellationException r7 = (java.util.concurrent.CancellationException) r7
            kotlin.ResultKt.throwOnFailure(r8)
            goto L61
        L18:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L20:
            kotlin.ResultKt.throwOnFailure(r8)     // Catch: java.util.concurrent.CancellationException -> L4e
            goto L61
        L24:
            kotlin.ResultKt.throwOnFailure(r8)     // Catch: java.util.concurrent.CancellationException -> L4e
            goto L3d
        L28:
            kotlin.ResultKt.throwOnFailure(r8)
            kotlinx.coroutines.flow.Flow r8 = r7.$progress     // Catch: java.util.concurrent.CancellationException -> L4e
            com.android.compose.animation.scene.PredictiveBackHandlerKt$animateProgress$2$collectionJob$1$1 r1 = new com.android.compose.animation.scene.PredictiveBackHandlerKt$animateProgress$2$collectionJob$1$1     // Catch: java.util.concurrent.CancellationException -> L4e
            com.android.compose.animation.scene.SwipeAnimation r6 = r7.$animation     // Catch: java.util.concurrent.CancellationException -> L4e
            r1.<init>(r6, r2)     // Catch: java.util.concurrent.CancellationException -> L4e
            r7.label = r5     // Catch: java.util.concurrent.CancellationException -> L4e
            java.lang.Object r8 = kotlinx.coroutines.flow.FlowKt.collectLatest(r8, r1, r7)     // Catch: java.util.concurrent.CancellationException -> L4e
            if (r8 != r0) goto L3d
            goto L60
        L3d:
            com.android.compose.animation.scene.MutableSceneTransitionLayoutStateImpl r8 = r7.$state     // Catch: java.util.concurrent.CancellationException -> L4e
            com.android.compose.animation.scene.SwipeAnimation r1 = r7.$animation     // Catch: java.util.concurrent.CancellationException -> L4e
            com.android.compose.animation.scene.ContentKey r5 = r1.toContent     // Catch: java.util.concurrent.CancellationException -> L4e
            androidx.compose.animation.core.AnimationSpec r6 = r7.$commitSpec     // Catch: java.util.concurrent.CancellationException -> L4e
            r7.label = r4     // Catch: java.util.concurrent.CancellationException -> L4e
            java.lang.Object r7 = com.android.compose.animation.scene.PredictiveBackHandlerKt.access$animateProgress$animateOffset(r8, r1, r5, r6, r7)     // Catch: java.util.concurrent.CancellationException -> L4e
            if (r7 != r0) goto L61
            goto L60
        L4e:
            com.android.compose.animation.scene.MutableSceneTransitionLayoutStateImpl r8 = r7.$state
            com.android.compose.animation.scene.SwipeAnimation r1 = r7.$animation
            com.android.compose.animation.scene.ContentKey r4 = r1.fromContent
            androidx.compose.animation.core.AnimationSpec r5 = r7.$cancelSpec
            r7.L$0 = r2
            r7.label = r3
            java.lang.Object r7 = com.android.compose.animation.scene.PredictiveBackHandlerKt.access$animateProgress$animateOffset(r8, r1, r4, r5, r7)
            if (r7 != r0) goto L61
        L60:
            return r0
        L61:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.compose.animation.scene.PredictiveBackHandlerKt$animateProgress$2$collectionJob$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
