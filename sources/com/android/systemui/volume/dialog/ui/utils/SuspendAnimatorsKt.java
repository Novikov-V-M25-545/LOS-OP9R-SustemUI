package com.android.systemui.volume.dialog.ui.utils;

import androidx.compose.foundation.gestures.TargetedFlingBehaviorKt$$ExternalSyntheticLambda0;
import androidx.dynamicanimation.animation.SpringAnimation;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.CancellableContinuationImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class SuspendAnimatorsKt {
    public static Object suspendAnimate$default(SpringAnimation springAnimation, float f, Function1 function1, SuspendLambda suspendLambda, int i) {
        if ((i & 1) != 0) {
            f = 1.0f;
        }
        if ((i & 2) != 0) {
            function1 = new TargetedFlingBehaviorKt$$ExternalSyntheticLambda0();
        }
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(1, IntrinsicsKt__IntrinsicsJvmKt.intercepted(suspendLambda));
        cancellableContinuationImpl.initCancellability();
        SuspendAnimatorsKt$suspendAnimate$7$updateListener$1 suspendAnimatorsKt$suspendAnimate$7$updateListener$1 = new SuspendAnimatorsKt$suspendAnimate$7$updateListener$1();
        suspendAnimatorsKt$suspendAnimate$7$updateListener$1.$onAnimationUpdate = function1;
        VarHandle.storeStoreFence();
        SuspendAnimatorsKt$suspendAnimate$7$endListener$1 suspendAnimatorsKt$suspendAnimate$7$endListener$1 = new SuspendAnimatorsKt$suspendAnimate$7$endListener$1();
        suspendAnimatorsKt$suspendAnimate$7$endListener$1.$continuation = cancellableContinuationImpl;
        VarHandle.storeStoreFence();
        springAnimation.addUpdateListener(suspendAnimatorsKt$suspendAnimate$7$updateListener$1);
        springAnimation.addEndListener(suspendAnimatorsKt$suspendAnimate$7$endListener$1);
        springAnimation.animateToFinalPosition(f);
        SuspendAnimatorsKt$suspendAnimate$7$1 suspendAnimatorsKt$suspendAnimate$7$1 = new SuspendAnimatorsKt$suspendAnimate$7$1();
        suspendAnimatorsKt$suspendAnimate$7$1.$this_suspendAnimate = springAnimation;
        suspendAnimatorsKt$suspendAnimate$7$1.$updateListener = suspendAnimatorsKt$suspendAnimate$7$updateListener$1;
        suspendAnimatorsKt$suspendAnimate$7$1.$endListener = suspendAnimatorsKt$suspendAnimate$7$endListener$1;
        VarHandle.storeStoreFence();
        cancellableContinuationImpl.invokeOnCancellation(suspendAnimatorsKt$suspendAnimate$7$1);
        Object result = cancellableContinuationImpl.getResult();
        return result == CoroutineSingletons.COROUTINE_SUSPENDED ? result : Unit.INSTANCE;
    }
}
