package androidx.compose.animation;

import android.view.ViewConfiguration;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class SplineBasedFloatDecayAnimationSpec_androidKt {
    public static final float platformFlingScrollFriction = ViewConfiguration.getScrollFriction();

    /* JADX WARN: Removed duplicated region for block: B:9:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final androidx.compose.animation.core.DecayAnimationSpecImpl rememberSplineBasedDecay(androidx.compose.runtime.Composer r3) {
        /*
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto Lb
            java.lang.String r0 = "androidx.compose.animation.rememberSplineBasedDecay (SplineBasedFloatDecayAnimationSpec.android.kt:40)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0)
        Lb:
            androidx.compose.runtime.ProvidableCompositionLocal r0 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()
            java.lang.Object r0 = r3.consume(r0)
            androidx.compose.ui.unit.Density r0 = (androidx.compose.ui.unit.Density) r0
            float r1 = r0.getDensity()
            boolean r1 = r3.changed(r1)
            java.lang.Object r2 = r3.rememberedValue()
            if (r1 != 0) goto L2b
            androidx.compose.runtime.Composer$Companion r1 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r1 = r1.getEmpty()
            if (r2 != r1) goto L3d
        L2b:
            androidx.compose.animation.SplineBasedFloatDecayAnimationSpec r1 = new androidx.compose.animation.SplineBasedFloatDecayAnimationSpec
            r1.<init>(r0)
            androidx.compose.animation.core.DecayAnimationSpecImpl r2 = new androidx.compose.animation.core.DecayAnimationSpecImpl
            r2.<init>()
            r2.floatDecaySpec = r1
            java.lang.invoke.VarHandle.storeStoreFence()
            r3.updateRememberedValue(r2)
        L3d:
            androidx.compose.animation.core.DecayAnimationSpecImpl r2 = (androidx.compose.animation.core.DecayAnimationSpecImpl) r2
            boolean r3 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r3 == 0) goto L48
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L48:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.animation.SplineBasedFloatDecayAnimationSpec_androidKt.rememberSplineBasedDecay(androidx.compose.runtime.Composer):androidx.compose.animation.core.DecayAnimationSpecImpl");
    }
}
