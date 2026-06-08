package com.android.systemui.touchpad.tutorial.ui.composable;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import com.android.systemui.inputdevice.tutorial.ui.composable.ActionTutorialContentKt;
import com.android.systemui.inputdevice.tutorial.ui.composable.TutorialActionState;
import com.android.systemui.inputdevice.tutorial.ui.composable.TutorialScreenConfig;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class GestureTutorialScreenKt$$ExternalSyntheticLambda1 implements Function3 {
    public /* synthetic */ Function0 f$0;
    public /* synthetic */ TutorialScreenConfig f$1;
    public /* synthetic */ Function1 f$2;
    public /* synthetic */ MutableState f$3;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        Function0 function0 = this.f$0;
        TutorialScreenConfig tutorialScreenConfig = this.f$1;
        Function1 function1 = this.f$2;
        MutableState mutableState = this.f$3;
        Composer composer = (Composer) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        if (composer.shouldExecute((iIntValue & 17) != 16, iIntValue & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.touchpad.tutorial.ui.composable.GestureTutorialScreen.<anonymous> (GestureTutorialScreen.kt:67)");
            }
            ActionTutorialContentKt.ActionTutorialContent((TutorialActionState) mutableState.getValue(), function0, tutorialScreenConfig, function1, composer, 512, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
