package androidx.compose.animation.core;

import androidx.compose.animation.core.InfiniteTransition;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.collection.MutableVector;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class InfiniteTransitionKt {
    /* JADX WARN: Removed duplicated region for block: B:16:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x008e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final androidx.compose.animation.core.InfiniteTransition.TransitionAnimationState animateFloat(androidx.compose.animation.core.InfiniteTransition r7, float r8, float r9, androidx.compose.animation.core.InfiniteRepeatableSpec r10, androidx.compose.runtime.Composer r11, int r12) {
        /*
            boolean r12 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r12 == 0) goto Lb
            java.lang.String r12 = "androidx.compose.animation.core.animateFloat (InfiniteTransition.kt:296)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r12)
        Lb:
            java.lang.Float r8 = java.lang.Float.valueOf(r8)
            java.lang.Float r9 = java.lang.Float.valueOf(r9)
            androidx.compose.animation.core.TwoWayConverterImpl r2 = androidx.compose.animation.core.VectorConvertersKt.FloatToVector
            boolean r12 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r12 == 0) goto L20
            java.lang.String r12 = "androidx.compose.animation.core.animateValue (InfiniteTransition.kt:245)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r12)
        L20:
            java.lang.Object r12 = r11.rememberedValue()
            androidx.compose.runtime.Composer$Companion r6 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r0 = r6.getEmpty()
            if (r12 != r0) goto L53
            androidx.compose.animation.core.InfiniteTransition$TransitionAnimationState r12 = new androidx.compose.animation.core.InfiniteTransition$TransitionAnimationState
            r12.<init>()
            r12.this$0 = r7
            r12.initialValue = r8
            r12.targetValue = r9
            r12.typeConverter = r2
            androidx.compose.runtime.ParcelableSnapshotMutableState r0 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r8)
            r12.value$delegate = r0
            androidx.compose.animation.core.TargetBasedAnimation r0 = new androidx.compose.animation.core.TargetBasedAnimation
            java.lang.Object r3 = r12.initialValue
            java.lang.Object r4 = r12.targetValue
            r5 = 0
            r1 = r10
            r0.<init>(r1, r2, r3, r4, r5)
            r12.animation = r0
            java.lang.invoke.VarHandle.storeStoreFence()
            r11.updateRememberedValue(r12)
            goto L54
        L53:
            r1 = r10
        L54:
            androidx.compose.animation.core.InfiniteTransition$TransitionAnimationState r12 = (androidx.compose.animation.core.InfiniteTransition.TransitionAnimationState) r12
            boolean r10 = r11.changedInstance(r1)
            java.lang.Object r0 = r11.rememberedValue()
            if (r10 != 0) goto L66
            java.lang.Object r10 = r6.getEmpty()
            if (r0 != r10) goto L79
        L66:
            androidx.compose.animation.core.InfiniteTransitionKt$$ExternalSyntheticLambda0 r0 = new androidx.compose.animation.core.InfiniteTransitionKt$$ExternalSyntheticLambda0
            r0.<init>()
            r0.f$0 = r8
            r0.f$1 = r12
            r0.f$2 = r9
            r0.f$3 = r1
            java.lang.invoke.VarHandle.storeStoreFence()
            r11.updateRememberedValue(r0)
        L79:
            kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
            androidx.compose.runtime.EffectsKt.SideEffect(r0, r11)
            boolean r8 = r11.changedInstance(r7)
            java.lang.Object r9 = r11.rememberedValue()
            if (r8 != 0) goto L8e
            java.lang.Object r8 = r6.getEmpty()
            if (r9 != r8) goto L9d
        L8e:
            androidx.compose.animation.core.InfiniteTransitionKt$$ExternalSyntheticLambda1 r9 = new androidx.compose.animation.core.InfiniteTransitionKt$$ExternalSyntheticLambda1
            r9.<init>()
            r9.f$0 = r7
            r9.f$1 = r12
            java.lang.invoke.VarHandle.storeStoreFence()
            r11.updateRememberedValue(r9)
        L9d:
            kotlin.jvm.functions.Function1 r9 = (kotlin.jvm.functions.Function1) r9
            androidx.compose.runtime.EffectsKt.DisposableEffect(r12, r9, r11)
            boolean r7 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r7 == 0) goto Lab
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        Lab:
            boolean r7 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r7 == 0) goto Lb4
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        Lb4:
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.animation.core.InfiniteTransitionKt.animateFloat(androidx.compose.animation.core.InfiniteTransition, float, float, androidx.compose.animation.core.InfiniteRepeatableSpec, androidx.compose.runtime.Composer, int):androidx.compose.animation.core.InfiniteTransition$TransitionAnimationState");
    }

    public static final InfiniteTransition rememberInfiniteTransition(Composer composer) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart("androidx.compose.animation.core.rememberInfiniteTransition (InfiniteTransition.kt:44)");
        }
        Object objRememberedValue = composer.rememberedValue();
        Object obj = objRememberedValue;
        if (objRememberedValue == Composer.Companion.getEmpty()) {
            InfiniteTransition infiniteTransition = new InfiniteTransition();
            infiniteTransition._animations = new MutableVector(0, new InfiniteTransition.TransitionAnimationState[16]);
            infiniteTransition.refreshChildNeeded$delegate = SnapshotStateKt.mutableStateOf$default(Boolean.FALSE);
            infiniteTransition.startTimeNanos = Long.MIN_VALUE;
            infiniteTransition.isRunning$delegate = SnapshotStateKt.mutableStateOf$default(Boolean.TRUE);
            VarHandle.storeStoreFence();
            composer.updateRememberedValue(infiniteTransition);
            obj = infiniteTransition;
        }
        InfiniteTransition infiniteTransition2 = (InfiniteTransition) obj;
        infiniteTransition2.run$animation_core_release(composer, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return infiniteTransition2;
    }
}
