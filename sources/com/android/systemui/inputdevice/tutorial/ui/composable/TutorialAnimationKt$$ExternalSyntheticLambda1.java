package com.android.systemui.inputdevice.tutorial.ui.composable;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import com.android.systemui.inputdevice.tutorial.ui.composable.TutorialActionState;
import com.android.systemui.inputdevice.tutorial.ui.composable.TutorialScreenConfig;
import kotlin.Unit;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.ClassReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class TutorialAnimationKt$$ExternalSyntheticLambda1 implements Function4 {
    public /* synthetic */ TutorialScreenConfig f$0;
    public /* synthetic */ TutorialActionState f$1;

    @Override // kotlin.jvm.functions.Function4
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        TutorialScreenConfig tutorialScreenConfig = this.f$0;
        TutorialScreenConfig.Animations animations = tutorialScreenConfig.animations;
        TutorialScreenConfig.Colors colors = tutorialScreenConfig.colors;
        TutorialActionState tutorialActionState = this.f$1;
        ClassReference classReference = (ClassReference) obj2;
        Composer composer = (Composer) obj3;
        ((Integer) obj4).getClass();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart("com.android.systemui.inputdevice.tutorial.ui.composable.TutorialAnimation.<anonymous>.<anonymous> (TutorialAnimation.kt:75)");
        }
        if (Intrinsics.areEqual(classReference, Reflection.getOrCreateKotlinClass(TutorialActionState.NotStarted.class)) || Intrinsics.areEqual(classReference, Reflection.getOrCreateKotlinClass(TutorialActionState.Error.class))) {
            composer.startReplaceGroup(1272408906);
            TutorialAnimationKt.EducationAnimation(animations.educationResId, colors.animationColors, composer, 64);
            composer.endReplaceGroup();
        } else if (Intrinsics.areEqual(classReference, Reflection.getOrCreateKotlinClass(TutorialActionState.InProgress.class)) || Intrinsics.areEqual(classReference, Reflection.getOrCreateKotlinClass(TutorialActionState.InProgressAfterError.class))) {
            composer.startReplaceGroup(1272417335);
            TutorialAnimationKt.InProgressAnimation(tutorialActionState instanceof Progress ? (Progress) tutorialActionState : null, animations.educationResId, colors.animationColors, composer, 512);
            composer.endReplaceGroup();
        } else {
            if (Intrinsics.areEqual(classReference, Reflection.getOrCreateKotlinClass(TutorialActionState.Finished.class))) {
                composer.startReplaceGroup(1272436504);
                TutorialAnimationKt.SuccessAnimation((TutorialActionState.Finished) tutorialActionState, colors.animationColors, composer, 64);
            } else {
                composer.startReplaceGroup(786391474);
            }
            composer.endReplaceGroup();
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }
}
