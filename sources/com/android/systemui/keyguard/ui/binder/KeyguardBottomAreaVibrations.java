package com.android.systemui.keyguard.ui.binder;

import android.os.VibrationEffect;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class KeyguardBottomAreaVibrations {
    public static final VibrationEffect ActivatedAlt;
    public static final VibrationEffect DeactivatedAlt;
    public static final float ShakeAnimationCycles;
    public static final long ShakeAnimationDuration;

    static {
        int i = Duration.$r8$clinit;
        ShakeAnimationDuration = DurationKt.toDuration(285, DurationUnit.MILLISECONDS);
        ShakeAnimationCycles = 3.0f;
        VibrationEffect.createPredefined(1);
        VibrationEffect.Composition compositionStartComposition = VibrationEffect.startComposition();
        int iM2659getInWholeMillisecondsimpl = (int) (Duration.m2659getInWholeMillisecondsimpl(r0) / (2 * 3.0f));
        int i2 = ((int) 3.0f) * 2;
        for (int i3 = 0; i3 < i2; i3++) {
            compositionStartComposition.addPrimitive(7, 0.3f, iM2659getInWholeMillisecondsimpl);
        }
        compositionStartComposition.compose();
        ActivatedAlt = VibrationEffect.createPredefined(5);
        VibrationEffect.startComposition().addPrimitive(7, 0.6f, 0).addPrimitive(4, 0.1f, 0).compose();
        DeactivatedAlt = VibrationEffect.createPredefined(5);
        VibrationEffect.startComposition().addPrimitive(7, 0.6f, 0).addPrimitive(6, 0.1f, 0).compose();
    }
}
