package com.android.compose.animation.scene;

import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.DecayAnimationSpecImpl;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.constraintlayout.widget.ConstraintSet;
import com.android.compose.animation.scene.content.state.TransitionState;
import com.android.mechanics.MutableDragOffsetGestureContext;
import com.android.mechanics.spec.InputDirection;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CompletableDeferredImpl;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class SwipeAnimation implements MutableDragOffsetGestureContext {
    public ParcelableSnapshotMutableState _currentContent$delegate;
    public TransitionState.Transition contentTransition;
    public DecayAnimationSpecImpl decayAnimationSpec;
    public Function1 distance;
    public ContentKey fromContent;
    public MutableDragOffsetGestureContext gestureContext;
    public boolean isUpOrLeft;
    public MutableSceneTransitionLayoutStateImpl layoutState;
    public ParcelableSnapshotMutableState offsetAnimation$delegate;
    public CompletableDeferredImpl offsetAnimationRunnable;
    public boolean requiresFullDistanceSwipe;
    public ContentKey toContent;

    /* JADX INFO: renamed from: com.android.compose.animation.scene.SwipeAnimation$freezeAndAnimateToCurrentState$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return SwipeAnimation.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                SwipeAnimation swipeAnimation = SwipeAnimation.this;
                ContentKey currentContent = swipeAnimation.getCurrentContent();
                this.label = 1;
                if (SwipeAnimation.animateOffset$default(swipeAnimation, 0.0f, currentContent, null, null, this, 12) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.android.compose.animation.scene.SwipeAnimation$run$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C05561 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C05561(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
            return SwipeAnimation.this.run(this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0339  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object access$animateOffset(com.android.compose.animation.scene.SwipeAnimation r36, androidx.compose.animation.core.Animatable r37, float r38, float r39, androidx.compose.animation.core.AnimationSpec r40, kotlin.coroutines.jvm.internal.ContinuationImpl r41) {
        /*
            Method dump skipped, instruction units count: 892
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.compose.animation.scene.SwipeAnimation.access$animateOffset(com.android.compose.animation.scene.SwipeAnimation, androidx.compose.animation.core.Animatable, float, float, androidx.compose.animation.core.AnimationSpec, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x006f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.Object animateOffset$default(com.android.compose.animation.scene.SwipeAnimation r10, float r11, com.android.compose.animation.scene.ContentKey r12, androidx.compose.animation.core.AnimationSpec r13, kotlin.jvm.functions.Function1 r14, kotlin.coroutines.jvm.internal.SuspendLambda r15, int r16) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 291
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.compose.animation.scene.SwipeAnimation.animateOffset$default(com.android.compose.animation.scene.SwipeAnimation, float, com.android.compose.animation.scene.ContentKey, androidx.compose.animation.core.AnimationSpec, kotlin.jvm.functions.Function1, kotlin.coroutines.jvm.internal.SuspendLambda, int):java.lang.Object");
    }

    public final float distance() {
        return ((Number) this.distance.invoke(this)).floatValue();
    }

    public final void freezeAndAnimateToCurrentState() {
        if (isAnimatingOffset()) {
            return;
        }
        TransitionState.Transition transition = this.contentTransition;
        if (transition == null) {
            transition = null;
        }
        BuildersKt.launch$default(transition.getCoroutineScope$frameworks__base__packages__SystemUI__compose__scene__android_common__PlatformComposeSceneTransitionLayout(), null, null, new AnonymousClass1(null), 3);
    }

    public final ContentKey getCurrentContent() {
        return (ContentKey) this._currentContent$delegate.getValue();
    }

    @Override // com.android.mechanics.MutableDragOffsetGestureContext
    public final InputDirection getDirection() {
        return this.gestureContext.getDirection();
    }

    @Override // com.android.mechanics.MutableDragOffsetGestureContext
    public final float getDragOffset() {
        return this.gestureContext.getDragOffset();
    }

    public final float getPreviewProgress() {
        Animatable animatable;
        MutableDragOffsetGestureContext mutableDragOffsetGestureContext = this.gestureContext;
        float dragOffset = (!isInPreviewStage() || (animatable = (Animatable) this.offsetAnimation$delegate.getValue()) == null) ? mutableDragOffsetGestureContext.getDragOffset() : ((Number) animatable.internalState.value$delegate.getValue()).floatValue();
        float fDistance = distance();
        if (fDistance == 0.0f) {
            return 0.0f;
        }
        return dragOffset / fDistance;
    }

    public final float getProgress() {
        Animatable animatable = (Animatable) this.offsetAnimation$delegate.getValue();
        float fFloatValue = isInPreviewStage() ? 0.0f : animatable != null ? ((Number) animatable.internalState.value$delegate.getValue()).floatValue() : this.gestureContext.getDragOffset();
        float fDistance = distance();
        if (fDistance == 0.0f) {
            return 0.0f;
        }
        return fFloatValue / fDistance;
    }

    public final float getProgressVelocity() {
        Animatable animatable = (Animatable) this.offsetAnimation$delegate.getValue();
        if (animatable != null) {
            float fDistance = distance();
            if (fDistance != 0.0f) {
                return ((Number) animatable.typeConverter.convertFromVector.invoke(animatable.internalState.velocityVector)).floatValue() / Math.abs(fDistance);
            }
        }
        return 0.0f;
    }

    public final boolean isAnimatingOffset() {
        return ((Animatable) this.offsetAnimation$delegate.getValue()) != null;
    }

    public final boolean isInPreviewStage() {
        TransitionState.Transition transition = this.contentTransition;
        if (transition == null) {
            transition = null;
        }
        return transition.previewTransformationSpec != null && Intrinsics.areEqual(getCurrentContent(), this.fromContent);
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0053, code lost:
    
        if (((kotlin.jvm.functions.Function1) r6).invoke(r0) == r1) goto L21;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object run(kotlin.coroutines.jvm.internal.ContinuationImpl r6) throws java.lang.Throwable {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.android.compose.animation.scene.SwipeAnimation.C05561
            if (r0 == 0) goto L13
            r0 = r6
            com.android.compose.animation.scene.SwipeAnimation$run$1 r0 = (com.android.compose.animation.scene.SwipeAnimation.C05561) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.compose.animation.scene.SwipeAnimation$run$1 r0 = new com.android.compose.animation.scene.SwipeAnimation$run$1
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3a
            if (r2 == r4) goto L36
            if (r2 != r3) goto L2e
            java.lang.Object r5 = r0.L$0
            kotlin.jvm.functions.Function1 r5 = (kotlin.jvm.functions.Function1) r5
            kotlin.ResultKt.throwOnFailure(r6)
            goto L56
        L2e:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L36:
            kotlin.ResultKt.throwOnFailure(r6)
            goto L48
        L3a:
            kotlin.ResultKt.throwOnFailure(r6)
            kotlinx.coroutines.CompletableDeferredImpl r5 = r5.offsetAnimationRunnable
            r0.label = r4
            java.lang.Object r6 = r5.awaitInternal(r0)
            if (r6 != r1) goto L48
            goto L55
        L48:
            kotlin.jvm.functions.Function1 r6 = (kotlin.jvm.functions.Function1) r6
            r5 = 0
            r0.L$0 = r5
            r0.label = r3
            java.lang.Object r5 = r6.invoke(r0)
            if (r5 != r1) goto L56
        L55:
            return r1
        L56:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.compose.animation.scene.SwipeAnimation.run(kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    @Override // com.android.mechanics.MutableDragOffsetGestureContext
    public final void setDragOffset(float f) {
        this.gestureContext.setDragOffset(f);
    }
}
