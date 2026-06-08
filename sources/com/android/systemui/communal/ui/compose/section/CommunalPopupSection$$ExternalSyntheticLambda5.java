package com.android.systemui.communal.ui.compose.section;

import androidx.compose.animation.AnimatedVisibilityScope;
import androidx.compose.animation.ChangeSize;
import androidx.compose.animation.EnterExitTransitionKt;
import androidx.compose.animation.EnterTransitionImpl;
import androidx.compose.animation.Fade;
import androidx.compose.animation.Scale;
import androidx.compose.animation.Slide;
import androidx.compose.animation.TransitionData;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.EasingKt;
import androidx.compose.animation.core.EasingKt$$ExternalSyntheticLambda0;
import androidx.compose.animation.core.TweenSpec;
import androidx.compose.animation.core.TwoWayConverterImpl;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.FocusableKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.ColorScheme;
import androidx.compose.material3.ColorSchemeKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.focus.FocusRequester;
import androidx.compose.ui.focus.FocusRequesterModifierKt;
import androidx.compose.ui.graphics.GraphicsLayerModifierKt;
import androidx.compose.ui.unit.Dp;
import java.lang.invoke.VarHandle;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class CommunalPopupSection$$ExternalSyntheticLambda5 implements Function2 {
    public /* synthetic */ AnimatedVisibilityScope f$0;
    public /* synthetic */ FocusRequester f$1;
    public /* synthetic */ MutableInteractionSource f$2;
    public /* synthetic */ Function0 f$3;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        AnimatedVisibilityScope animatedVisibilityScope = this.f$0;
        FocusRequester focusRequester = this.f$1;
        MutableInteractionSource mutableInteractionSource = this.f$2;
        Function0 function0 = this.f$3;
        Composer composer = (Composer) obj;
        int iIntValue = ((Integer) obj2).intValue();
        if (composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.communal.ui.compose.section.CommunalPopupSection.ButtonToEditWidgets.<anonymous> (CommunalPopupSection.kt:113)");
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("androidx.compose.material3.MaterialTheme.<get-colorScheme> (MaterialTheme.kt:122)");
            }
            ColorScheme colorScheme = (ColorScheme) composer.consume(ColorSchemeKt.LocalColorScheme);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            Modifier modifierFocusable$default = FocusableKt.focusable$default(FocusRequesterModifierKt.focusRequester(SizeKt.m131height3ABfNKs(Modifier.Companion, Dp.m739constructorimpl(56)), focusRequester), false, mutableInteractionSource, 1);
            Object objRememberedValue = composer.rememberedValue();
            if (objRememberedValue == Composer.Companion.getEmpty()) {
                objRememberedValue = new CommunalPopupSection$$ExternalSyntheticLambda7();
                composer.updateRememberedValue(objRememberedValue);
            }
            Modifier modifierGraphicsLayer = GraphicsLayerModifierKt.graphicsLayer(modifierFocusable$default, (Function1) objRememberedValue);
            EasingKt$$ExternalSyntheticLambda0 easingKt$$ExternalSyntheticLambda0 = EasingKt.LinearEasing;
            TweenSpec tweenSpecTween$default = AnimationSpecKt.tween$default(83, 0, easingKt$$ExternalSyntheticLambda0, 2);
            TwoWayConverterImpl twoWayConverterImpl = EnterExitTransitionKt.TransformOriginVectorConverter;
            Modifier modifierM32backgroundbw27NRU = BackgroundKt.m32backgroundbw27NRU(animatedVisibilityScope.animateEnterExit(modifierGraphicsLayer, new EnterTransitionImpl(new TransitionData(new Fade(tweenSpecTween$default), (Slide) null, (ChangeSize) null, (Scale) null, (Map) null, 62)), EnterExitTransitionKt.fadeOut$default(new TweenSpec(83, 167, easingKt$$ExternalSyntheticLambda0), 2)), colorScheme.secondary, RoundedCornerShapeKt.m181RoundedCornerShape0680j_4(Dp.m739constructorimpl(50)));
            CommunalPopupSection$$ExternalSyntheticLambda8 communalPopupSection$$ExternalSyntheticLambda8 = new CommunalPopupSection$$ExternalSyntheticLambda8();
            communalPopupSection$$ExternalSyntheticLambda8.f$0 = animatedVisibilityScope;
            communalPopupSection$$ExternalSyntheticLambda8.f$1 = colorScheme;
            VarHandle.storeStoreFence();
            ButtonKt.Button(function0, modifierM32backgroundbw27NRU, false, null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(1804176786, true, communalPopupSection$$ExternalSyntheticLambda8, composer, 54), composer, 805306368, 508);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
