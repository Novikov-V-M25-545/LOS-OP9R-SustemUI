package com.android.systemui.flashlight.ui.composable;

import androidx.compose.animation.AnimatedContentKt$$ExternalSyntheticOutline0;
import androidx.compose.animation.CrossfadeKt$Crossfade$5$1$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.ColorScheme;
import androidx.compose.material3.ColorSchemeKt;
import androidx.compose.material3.SliderDefaults;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.StaticProvidableCompositionLocal;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import com.android.systemui.compose.modifiers.SysuiTestTagKt;
import com.android.systemui.flashlight.shared.model.FlashlightModel;
import com.android.systemui.flashlight.ui.viewmodel.FlashlightSliderViewModel;
import com.android.systemui.haptics.slider.compose.ui.SliderHapticsViewModel;
import java.lang.invoke.VarHandle;
import kotlin.Function;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class FlashlightSliderKt {
    public static final void FlashlightSliderContainer(FlashlightSliderViewModel flashlightSliderViewModel, Modifier modifier, Composer composer, int i) {
        int i2;
        Modifier modifier2;
        Object flashlightSliderKt$FlashlightSliderContainer$1$2$1;
        FlashlightSliderViewModel flashlightSliderViewModel2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1161310219);
        int i3 = i | (composerStartRestartGroup.changedInstance(flashlightSliderViewModel) ? 4 : 2) | 48;
        if (composerStartRestartGroup.shouldExecute((i3 & 19) != 18, i3 & 1)) {
            Modifier.Companion companion = Modifier.Companion;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.flashlight.ui.composable.FlashlightSliderContainer (FlashlightSlider.kt:28)");
            }
            FlashlightModel.Available.Level level = (FlashlightModel.Available.Level) flashlightSliderViewModel.currentFlashlightLevel$delegate.getValue();
            if (level == null) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    FlashlightSliderKt$$ExternalSyntheticLambda0 flashlightSliderKt$$ExternalSyntheticLambda0 = new FlashlightSliderKt$$ExternalSyntheticLambda0(0);
                    flashlightSliderKt$$ExternalSyntheticLambda0.f$0 = flashlightSliderViewModel;
                    flashlightSliderKt$$ExternalSyntheticLambda0.f$1 = companion;
                    VarHandle.storeStoreFence();
                    scopeUpdateScopeEndRestartGroup.updateScope(flashlightSliderKt$$ExternalSyntheticLambda0);
                    return;
                }
                return;
            }
            int i4 = level.enabled ? level.level : 0;
            Modifier modifierSysuiResTag = SysuiTestTagKt.sysuiResTag(SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null), "flashlight_slider");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.Companion.getStart(), composerStartRestartGroup, 0);
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierSysuiResTag);
            ComposeUiNode.Companion companion2 = ComposeUiNode.Companion;
            Function0 constructor = companion2.getConstructor();
            if (composerStartRestartGroup.getApplier() == null) {
                ComposablesKt.invalidApplier();
                throw null;
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM326constructorimpl = Updater.m326constructorimpl(composerStartRestartGroup);
            Function2 function2M = CrossfadeKt$Crossfade$5$1$$ExternalSyntheticOutline0.m(companion2, composerM326constructorimpl, measurePolicyColumnMeasurePolicy, composerM326constructorimpl, currentCompositionLocalMap);
            if (composerM326constructorimpl.getInserting() || !Intrinsics.areEqual(composerM326constructorimpl.rememberedValue(), Integer.valueOf(iHashCode))) {
                AnimatedContentKt$$ExternalSyntheticOutline0.m(iHashCode, composerM326constructorimpl, iHashCode, function2M);
            }
            Updater.m327setimpl(composerM326constructorimpl, modifierMaterializeModifier, companion2.getSetModifier());
            IntRange intRange = new IntRange(0, level.max, 1);
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(flashlightSliderViewModel);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.Companion.getEmpty()) {
                FlashlightSliderKt$FlashlightSliderContainer$1$1$1 flashlightSliderKt$FlashlightSliderContainer$1$1$1 = new FlashlightSliderKt$FlashlightSliderContainer$1$1$1(1, flashlightSliderViewModel, FlashlightSliderViewModel.class, "setFlashlightLevelTemporary", "setFlashlightLevelTemporary(I)V", 0);
                composerStartRestartGroup.updateRememberedValue(flashlightSliderKt$FlashlightSliderContainer$1$1$1);
                objRememberedValue = flashlightSliderKt$FlashlightSliderContainer$1$1$1;
            }
            Function function = (FunctionReference) objRememberedValue;
            boolean zChangedInstance2 = composerStartRestartGroup.changedInstance(flashlightSliderViewModel);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance2 || objRememberedValue2 == Composer.Companion.getEmpty()) {
                flashlightSliderKt$FlashlightSliderContainer$1$2$1 = new FlashlightSliderKt$FlashlightSliderContainer$1$2$1(1, flashlightSliderViewModel, FlashlightSliderViewModel.class, "setFlashlightLevel", "setFlashlightLevel(I)V", 0);
                flashlightSliderViewModel2 = flashlightSliderViewModel;
                composerStartRestartGroup.updateRememberedValue(flashlightSliderKt$FlashlightSliderContainer$1$2$1);
            } else {
                flashlightSliderKt$FlashlightSliderContainer$1$2$1 = objRememberedValue2;
                flashlightSliderViewModel2 = flashlightSliderViewModel;
            }
            Function function2 = (FunctionReference) flashlightSliderKt$FlashlightSliderContainer$1$2$1;
            boolean zBooleanValue = ((Boolean) flashlightSliderViewModel2.isFlashlightAdjustable$delegate.getValue()).booleanValue();
            SliderHapticsViewModel.Factory factory = flashlightSliderViewModel2.hapticsViewModelFactory;
            SliderDefaults sliderDefaults = SliderDefaults.INSTANCE;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("androidx.compose.material3.MaterialTheme.<get-colorScheme> (MaterialTheme.kt:122)");
            }
            StaticProvidableCompositionLocal staticProvidableCompositionLocal = ColorSchemeKt.LocalColorScheme;
            ColorScheme colorScheme = (ColorScheme) composerStartRestartGroup.consume(staticProvidableCompositionLocal);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            long j = colorScheme.primary;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("androidx.compose.material3.MaterialTheme.<get-colorScheme> (MaterialTheme.kt:122)");
            }
            ColorScheme colorScheme2 = (ColorScheme) composerStartRestartGroup.consume(staticProvidableCompositionLocal);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            i2 = 1;
            VerticalFlashlightSliderKt.VerticalFlashlightSlider(intRange, (Function1) function, (Function1) function2, zBooleanValue, i4, factory, SliderDefaults.m292colorsq0g_0yA(j, colorScheme2.primary, 0L, 0L, 0L, 0L, 0L, composerStartRestartGroup, 1020), null, composerStartRestartGroup, 0);
            composerStartRestartGroup.endNode();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier2 = companion;
        } else {
            i2 = 1;
            composerStartRestartGroup.skipToGroupEnd();
            modifier2 = modifier;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup2 = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup2 != null) {
            FlashlightSliderKt$$ExternalSyntheticLambda0 flashlightSliderKt$$ExternalSyntheticLambda02 = new FlashlightSliderKt$$ExternalSyntheticLambda0(i2);
            flashlightSliderKt$$ExternalSyntheticLambda02.f$0 = flashlightSliderViewModel;
            flashlightSliderKt$$ExternalSyntheticLambda02.f$1 = modifier2;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup2.updateScope(flashlightSliderKt$$ExternalSyntheticLambda02);
        }
    }
}
