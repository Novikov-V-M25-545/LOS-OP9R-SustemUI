package com.android.compose.animation.scene;

import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ScopeUpdateScope;
import com.android.compose.animation.scene.content.state.TransitionState;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class PredictiveBackHandlerKt {
    public static final void PredictiveBackHandler(SceneTransitionLayoutImpl sceneTransitionLayoutImpl, UserActionResult userActionResult, Composer composer, int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(1608346907);
        int i2 = i | (composerStartRestartGroup.changed(sceneTransitionLayoutImpl) ? 4 : 2) | (composerStartRestartGroup.changed(userActionResult) ? 32 : 16);
        if (composerStartRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.compose.animation.scene.PredictiveBackHandler (PredictiveBackHandler.kt:45)");
            }
            boolean z = userActionResult != null;
            boolean z2 = ((i2 & 112) == 32) | ((i2 & 14) == 4);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (z2 || objRememberedValue == Composer.Companion.getEmpty()) {
                objRememberedValue = new PredictiveBackHandlerKt$PredictiveBackHandler$1$1(userActionResult, sceneTransitionLayoutImpl, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            androidx.activity.compose.PredictiveBackHandlerKt.PredictiveBackHandler(z, (Function2) objRememberedValue, composerStartRestartGroup, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            PredictiveBackHandlerKt$$ExternalSyntheticLambda0 predictiveBackHandlerKt$$ExternalSyntheticLambda0 = new PredictiveBackHandlerKt$$ExternalSyntheticLambda0();
            predictiveBackHandlerKt$$ExternalSyntheticLambda0.f$0 = sceneTransitionLayoutImpl;
            predictiveBackHandlerKt$$ExternalSyntheticLambda0.f$1 = userActionResult;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(predictiveBackHandlerKt$$ExternalSyntheticLambda0);
        }
    }

    public static final Object access$animateProgress$animateOffset(MutableSceneTransitionLayoutStateImpl mutableSceneTransitionLayoutStateImpl, SwipeAnimation swipeAnimation, ContentKey contentKey, AnimationSpec animationSpec, Continuation continuation) throws Throwable {
        TransitionState transitionState = mutableSceneTransitionLayoutStateImpl.getTransitionState();
        TransitionState.Transition transition = swipeAnimation.contentTransition;
        if (transition == null) {
            transition = null;
        }
        if (Intrinsics.areEqual(transitionState, transition) && !swipeAnimation.isAnimatingOffset()) {
            if (animationSpec == null) {
                TransitionState.Transition transition2 = swipeAnimation.contentTransition;
                animationSpec = (transition2 != null ? transition2 : null).transformationSpec.progressSpec;
            }
            Object objAnimateOffset$default = SwipeAnimation.animateOffset$default(swipeAnimation, 0.0f, contentKey, animationSpec, null, (SuspendLambda) continuation, 8);
            if (objAnimateOffset$default == CoroutineSingletons.COROUTINE_SUSPENDED) {
                return objAnimateOffset$default;
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object access$startTransition(com.android.compose.animation.scene.MutableSceneTransitionLayoutStateImpl r5, com.android.compose.animation.scene.SwipeAnimation r6, kotlinx.coroutines.Job r7, kotlin.coroutines.jvm.internal.ContinuationImpl r8) {
        /*
            boolean r0 = r8 instanceof com.android.compose.animation.scene.PredictiveBackHandlerKt$startTransition$1
            if (r0 == 0) goto L13
            r0 = r8
            com.android.compose.animation.scene.PredictiveBackHandlerKt$startTransition$1 r0 = (com.android.compose.animation.scene.PredictiveBackHandlerKt$startTransition$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.compose.animation.scene.PredictiveBackHandlerKt$startTransition$1 r0 = new com.android.compose.animation.scene.PredictiveBackHandlerKt$startTransition$1
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L3d
            if (r2 != r3) goto L35
            java.lang.Object r5 = r0.L$2
            r7 = r5
            kotlinx.coroutines.Job r7 = (kotlinx.coroutines.Job) r7
            java.lang.Object r5 = r0.L$1
            com.android.compose.animation.scene.SwipeAnimation r5 = (com.android.compose.animation.scene.SwipeAnimation) r5
            java.lang.Object r5 = r0.L$0
            com.android.compose.animation.scene.MutableSceneTransitionLayoutStateImpl r5 = (com.android.compose.animation.scene.MutableSceneTransitionLayoutStateImpl) r5
            kotlin.ResultKt.throwOnFailure(r8)
            goto L55
        L35:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L3d:
            kotlin.ResultKt.throwOnFailure(r8)
            com.android.compose.animation.scene.content.state.TransitionState$Transition r6 = r6.contentTransition
            if (r6 == 0) goto L45
            goto L46
        L45:
            r6 = r4
        L46:
            r0.L$0 = r4
            r0.L$1 = r4
            r0.L$2 = r7
            r0.label = r3
            java.lang.Object r5 = r5.startTransition(r6, r3, r0)
            if (r5 != r1) goto L55
            return r1
        L55:
            boolean r5 = r7.isActive()
            if (r5 == 0) goto L5e
            r7.cancel(r4)
        L5e:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.compose.animation.scene.PredictiveBackHandlerKt.access$startTransition(com.android.compose.animation.scene.MutableSceneTransitionLayoutStateImpl, com.android.compose.animation.scene.SwipeAnimation, kotlinx.coroutines.Job, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }
}
