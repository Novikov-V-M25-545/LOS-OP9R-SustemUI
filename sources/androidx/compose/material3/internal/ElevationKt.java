package androidx.compose.material3.internal;

import androidx.compose.animation.core.CubicBezierEasing;
import androidx.compose.animation.core.EasingKt;
import androidx.compose.animation.core.TweenSpec;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class ElevationKt {
    public static final TweenSpec DefaultIncomingSpec;
    public static final TweenSpec DefaultOutgoingSpec;
    public static final TweenSpec HoveredOutgoingSpec;
    public static final CubicBezierEasing OutgoingSpecEasing = null;

    static {
        CubicBezierEasing cubicBezierEasing = new CubicBezierEasing(0.4f, 0.0f, 0.6f, 1.0f);
        DefaultIncomingSpec = new TweenSpec(120, 0, EasingKt.FastOutSlowInEasing);
        DefaultOutgoingSpec = new TweenSpec(150, 0, cubicBezierEasing);
        HoveredOutgoingSpec = new TweenSpec(120, 0, cubicBezierEasing);
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0009 A[PHI: r1
  0x0009: PHI (r1v3 androidx.compose.animation.core.TweenSpec) = 
  (r1v0 androidx.compose.animation.core.TweenSpec)
  (r1v0 androidx.compose.animation.core.TweenSpec)
  (r1v0 androidx.compose.animation.core.TweenSpec)
  (r1v4 androidx.compose.animation.core.TweenSpec)
  (r1v4 androidx.compose.animation.core.TweenSpec)
  (r1v4 androidx.compose.animation.core.TweenSpec)
  (r1v4 androidx.compose.animation.core.TweenSpec)
 binds: [B:19:0x0022, B:22:0x0027, B:28:0x0033, B:5:0x0007, B:8:0x000d, B:11:0x0012, B:14:0x0017] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX INFO: renamed from: animateElevation-rAjV9yQ, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object m316animateElevationrAjV9yQ(androidx.compose.animation.core.Animatable r8, float r9, androidx.compose.foundation.interaction.Interaction r10, androidx.compose.foundation.interaction.Interaction r11, kotlin.coroutines.jvm.internal.SuspendLambda r12) {
        /*
            r0 = 0
            if (r11 == 0) goto L1c
            boolean r10 = r11 instanceof androidx.compose.foundation.interaction.PressInteraction$Press
            androidx.compose.animation.core.TweenSpec r1 = androidx.compose.material3.internal.ElevationKt.DefaultIncomingSpec
            if (r10 == 0) goto Lb
        L9:
            r0 = r1
            goto L1a
        Lb:
            boolean r10 = r11 instanceof androidx.compose.foundation.interaction.DragInteraction$Start
            if (r10 == 0) goto L10
            goto L9
        L10:
            boolean r10 = r11 instanceof androidx.compose.foundation.interaction.HoverInteraction$Enter
            if (r10 == 0) goto L15
            goto L9
        L15:
            boolean r10 = r11 instanceof androidx.compose.foundation.interaction.FocusInteraction$Focus
            if (r10 == 0) goto L1a
            goto L9
        L1a:
            r3 = r0
            goto L36
        L1c:
            if (r10 == 0) goto L1a
            boolean r11 = r10 instanceof androidx.compose.foundation.interaction.PressInteraction$Press
            androidx.compose.animation.core.TweenSpec r1 = androidx.compose.material3.internal.ElevationKt.DefaultOutgoingSpec
            if (r11 == 0) goto L25
        L24:
            goto L9
        L25:
            boolean r11 = r10 instanceof androidx.compose.foundation.interaction.DragInteraction$Start
            if (r11 == 0) goto L2a
            goto L24
        L2a:
            boolean r11 = r10 instanceof androidx.compose.foundation.interaction.HoverInteraction$Enter
            if (r11 == 0) goto L31
            androidx.compose.animation.core.TweenSpec r0 = androidx.compose.material3.internal.ElevationKt.HoveredOutgoingSpec
            goto L1a
        L31:
            boolean r10 = r10 instanceof androidx.compose.foundation.interaction.FocusInteraction$Focus
            if (r10 == 0) goto L1a
            goto L24
        L36:
            if (r3 == 0) goto L4b
            androidx.compose.ui.unit.Dp r2 = androidx.compose.ui.unit.Dp.m738boximpl(r9)
            r5 = 0
            r7 = 12
            r4 = 0
            r1 = r8
            r6 = r12
            java.lang.Object r8 = androidx.compose.animation.core.Animatable.animateTo$default(r1, r2, r3, r4, r5, r6, r7)
            kotlin.coroutines.intrinsics.CoroutineSingletons r9 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            if (r8 != r9) goto L5a
            return r8
        L4b:
            r1 = r8
            r6 = r12
            androidx.compose.ui.unit.Dp r8 = androidx.compose.ui.unit.Dp.m738boximpl(r9)
            java.lang.Object r8 = r1.snapTo(r8, r6)
            kotlin.coroutines.intrinsics.CoroutineSingletons r9 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            if (r8 != r9) goto L5a
            return r8
        L5a:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.internal.ElevationKt.m316animateElevationrAjV9yQ(androidx.compose.animation.core.Animatable, float, androidx.compose.foundation.interaction.Interaction, androidx.compose.foundation.interaction.Interaction, kotlin.coroutines.jvm.internal.SuspendLambda):java.lang.Object");
    }
}
