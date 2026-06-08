package com.android.compose.animation.scene;

import androidx.compose.animation.core.DecayAnimationSpecImpl;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.runtime.SnapshotStateKt;
import com.android.compose.animation.scene.UserActionResult;
import com.android.compose.animation.scene.content.state.TransitionState;
import com.android.mechanics.MutableDragOffsetGestureContext;
import java.lang.invoke.VarHandle;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$FloatRef;
import kotlinx.coroutines.CompletableDeferredKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class SwipeAnimationKt {

    /* JADX INFO: renamed from: com.android.compose.animation.scene.SwipeAnimationKt$createSwipeAnimation$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1 {
        final /* synthetic */ boolean $isUpOrLeft;
        final /* synthetic */ Ref$FloatRef $lastDistance;
        final /* synthetic */ SceneTransitionLayoutImpl $layoutImpl;
        final /* synthetic */ Orientation $orientation;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Ref$FloatRef ref$FloatRef, boolean z, SceneTransitionLayoutImpl sceneTransitionLayoutImpl, Orientation orientation) {
            super(1, Intrinsics.Kotlin.class, "distance", "createSwipeAnimation$distance(Lkotlin/jvm/internal/Ref$FloatRef;ZLcom/android/compose/animation/scene/SceneTransitionLayoutImpl;Landroidx/compose/foundation/gestures/Orientation;Lcom/android/compose/animation/scene/SwipeAnimation;)F", 0);
            this.$lastDistance = ref$FloatRef;
            this.$isUpOrLeft = z;
            this.$layoutImpl = sceneTransitionLayoutImpl;
            this.$orientation = orientation;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            SwipeAnimation swipeAnimation = (SwipeAnimation) obj;
            Ref$FloatRef ref$FloatRef = this.$lastDistance;
            boolean z = this.$isUpOrLeft;
            SceneTransitionLayoutImpl sceneTransitionLayoutImpl = this.$layoutImpl;
            Orientation orientation = this.$orientation;
            float f = ref$FloatRef.element;
            if (f == 0.0f) {
                TransitionState.Transition transition = swipeAnimation.contentTransition;
                MutableDragOffsetGestureContext mutableDragOffsetGestureContext = swipeAnimation.gestureContext;
                if (transition == null) {
                    transition = null;
                }
                UserActionDistance userActionDistance = transition.transformationSpec.distance;
                if (userActionDistance == null) {
                    userActionDistance = DefaultSwipeDistance.INSTANCE;
                }
                UserActionDistanceScopeImpl userActionDistanceScopeImpl = sceneTransitionLayoutImpl._userActionDistanceScope;
                if (userActionDistanceScopeImpl == null) {
                    userActionDistanceScopeImpl = new UserActionDistanceScopeImpl();
                    userActionDistanceScopeImpl.$$delegate_0 = sceneTransitionLayoutImpl.elementStateScope;
                    userActionDistanceScopeImpl.layoutImpl = sceneTransitionLayoutImpl;
                    VarHandle.storeStoreFence();
                    sceneTransitionLayoutImpl._userActionDistanceScope = userActionDistanceScopeImpl;
                }
                float fAbsoluteDistance = userActionDistance.absoluteDistance(userActionDistanceScopeImpl, swipeAnimation.fromContent, swipeAnimation.toContent, orientation);
                if (fAbsoluteDistance <= 0.0f) {
                    f = 0.0f;
                } else {
                    if (z) {
                        float dragOffset = mutableDragOffsetGestureContext.getDragOffset();
                        fAbsoluteDistance = -fAbsoluteDistance;
                        if (dragOffset < fAbsoluteDistance) {
                            dragOffset = fAbsoluteDistance;
                        }
                        swipeAnimation.setDragOffset(dragOffset <= 0.0f ? dragOffset : 0.0f);
                    } else {
                        float dragOffset2 = mutableDragOffsetGestureContext.getDragOffset();
                        float f2 = dragOffset2 >= 0.0f ? dragOffset2 : 0.0f;
                        if (f2 > fAbsoluteDistance) {
                            f2 = fAbsoluteDistance;
                        }
                        swipeAnimation.setDragOffset(f2);
                    }
                    f = fAbsoluteDistance;
                    ref$FloatRef.element = f;
                }
            }
            return Float.valueOf(f);
        }
    }

    public static final long binarySearch(SwipeAnimationKt$$ExternalSyntheticLambda0 swipeAnimationKt$$ExternalSyntheticLambda0) {
        long j = 0;
        if (((Boolean) swipeAnimationKt$$ExternalSyntheticLambda0.invoke(0L)).booleanValue()) {
            throw new IllegalStateException("f should return false for timeMillis=0");
        }
        long j2 = 128;
        while (true) {
            long j3 = j2;
            long j4 = j;
            j = j3;
            if (((Boolean) swipeAnimationKt$$ExternalSyntheticLambda0.invoke(Long.valueOf(j))).booleanValue()) {
                long j5 = j4;
                long j6 = j;
                while (j5 <= j) {
                    long j7 = ((j - j5) / ((long) 2)) + j5;
                    if (((Boolean) swipeAnimationKt$$ExternalSyntheticLambda0.invoke(Long.valueOf(j7))).booleanValue()) {
                        j = j7 - 1;
                        j6 = j7;
                    } else {
                        j5 = j7 + 1;
                    }
                }
                return j6;
            }
            if (j > 4611686018427387903L) {
                throw new IllegalStateException(("overflow, f(" + j + ") returned false").toString());
            }
            j2 = ((long) 2) * j;
        }
    }

    public static final SwipeAnimation createSwipeAnimation(SceneTransitionLayoutImpl sceneTransitionLayoutImpl, UserActionResult userActionResult, boolean z, Orientation orientation, MutableDragOffsetGestureContext mutableDragOffsetGestureContext, DecayAnimationSpecImpl decayAnimationSpecImpl, float f) {
        Ref$FloatRef ref$FloatRef = new Ref$FloatRef();
        ref$FloatRef.element = f;
        MutableSceneTransitionLayoutStateImpl mutableSceneTransitionLayoutStateImpl = sceneTransitionLayoutImpl.state;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(ref$FloatRef, z, sceneTransitionLayoutImpl, orientation);
        if (userActionResult instanceof UserActionResult.ChangeScene) {
            UserActionResult.ChangeScene changeScene = (UserActionResult.ChangeScene) userActionResult;
            SwipeAnimation swipeAnimationCreateSwipeAnimation$swipeAnimation = createSwipeAnimation$swipeAnimation(mutableSceneTransitionLayoutStateImpl, z, userActionResult, anonymousClass1, mutableDragOffsetGestureContext, decayAnimationSpecImpl, mutableSceneTransitionLayoutStateImpl.getCurrentScene(), changeScene.toScene);
            TransitionKey transitionKey = changeScene.transitionKey;
            ChangeSceneSwipeTransition changeSceneSwipeTransition = new ChangeSceneSwipeTransition((SceneKey) swipeAnimationCreateSwipeAnimation$swipeAnimation.fromContent, (SceneKey) swipeAnimationCreateSwipeAnimation$swipeAnimation.toContent, null);
            changeSceneSwipeTransition.swipeAnimation = swipeAnimationCreateSwipeAnimation$swipeAnimation;
            changeSceneSwipeTransition.key = transitionKey;
            swipeAnimationCreateSwipeAnimation$swipeAnimation.contentTransition = changeSceneSwipeTransition;
            changeSceneSwipeTransition.isInitiatedByUserInput = true;
            changeSceneSwipeTransition.gestureContext = swipeAnimationCreateSwipeAnimation$swipeAnimation;
            VarHandle.storeStoreFence();
            return swipeAnimationCreateSwipeAnimation$swipeAnimation;
        }
        if (userActionResult instanceof UserActionResult.ShowOverlay) {
            SceneKey currentScene = mutableSceneTransitionLayoutStateImpl.getCurrentScene();
            UserActionResult.ShowOverlay showOverlay = (UserActionResult.ShowOverlay) userActionResult;
            OverlayKey overlayKey = showOverlay.overlay;
            return new ShowOrHideOverlaySwipeTransition(createSwipeAnimation$swipeAnimation(mutableSceneTransitionLayoutStateImpl, z, userActionResult, anonymousClass1, mutableDragOffsetGestureContext, decayAnimationSpecImpl, currentScene, overlayKey), overlayKey, currentScene, showOverlay.transitionKey).swipeAnimation;
        }
        if (!(userActionResult instanceof UserActionResult.HideOverlay)) {
            throw new NoWhenBranchMatchedException();
        }
        SceneKey currentScene2 = mutableSceneTransitionLayoutStateImpl.getCurrentScene();
        UserActionResult.HideOverlay hideOverlay = (UserActionResult.HideOverlay) userActionResult;
        OverlayKey overlayKey2 = hideOverlay.overlay;
        return new ShowOrHideOverlaySwipeTransition(createSwipeAnimation$swipeAnimation(mutableSceneTransitionLayoutStateImpl, z, userActionResult, anonymousClass1, mutableDragOffsetGestureContext, decayAnimationSpecImpl, overlayKey2, currentScene2), overlayKey2, currentScene2, hideOverlay.transitionKey).swipeAnimation;
    }

    public static final SwipeAnimation createSwipeAnimation$swipeAnimation(MutableSceneTransitionLayoutStateImpl mutableSceneTransitionLayoutStateImpl, boolean z, UserActionResult userActionResult, Function1 function1, MutableDragOffsetGestureContext mutableDragOffsetGestureContext, DecayAnimationSpecImpl decayAnimationSpecImpl, ContentKey contentKey, ContentKey contentKey2) {
        boolean requiresFullDistanceSwipe = userActionResult.getRequiresFullDistanceSwipe();
        SwipeAnimation swipeAnimation = new SwipeAnimation();
        swipeAnimation.layoutState = mutableSceneTransitionLayoutStateImpl;
        swipeAnimation.fromContent = contentKey;
        swipeAnimation.toContent = contentKey2;
        swipeAnimation.isUpOrLeft = z;
        swipeAnimation.requiresFullDistanceSwipe = requiresFullDistanceSwipe;
        swipeAnimation.distance = function1;
        swipeAnimation.gestureContext = mutableDragOffsetGestureContext;
        swipeAnimation.decayAnimationSpec = decayAnimationSpecImpl;
        swipeAnimation._currentContent$delegate = SnapshotStateKt.mutableStateOf$default(contentKey);
        swipeAnimation.offsetAnimation$delegate = SnapshotStateKt.mutableStateOf$default(null);
        swipeAnimation.offsetAnimationRunnable = CompletableDeferredKt.CompletableDeferred$default();
        VarHandle.storeStoreFence();
        return swipeAnimation;
    }
}
