package com.android.systemui.touchpad.tutorial.ui.composable;

import android.content.res.Configuration;
import androidx.compose.animation.AnimatedContentKt$$ExternalSyntheticOutline0;
import androidx.compose.animation.CrossfadeKt$Crossfade$5$1$$ExternalSyntheticOutline0;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.FocusableKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.layout.WindowInsetsPadding_androidKt$imePadding$$inlined$windowInsetsPadding$1;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.foundation.text.CoreTextFieldKt$$ExternalSyntheticOutline0;
import androidx.compose.material.icons.automirrored.outlined.ArrowBackKt;
import androidx.compose.material3.ButtonColors;
import androidx.compose.material3.ButtonDefaults;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.ColorScheme;
import androidx.compose.material3.ColorSchemeKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.SwitchKt$$ExternalSyntheticOutline0;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.focus.FocusRequester;
import androidx.compose.ui.focus.FocusRequesterModifierKt;
import androidx.compose.ui.graphics.RectangleShapeKt;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.input.pointer.PointerInteropFilter_androidKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.InspectableValueKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.res.VectorResources_androidKt;
import androidx.compose.ui.unit.Dp;
import com.android.systemui.bouncer.ui.composable.ComposableSingletons$PinInputDisplayKt$$ExternalSyntheticOutline0;
import com.android.systemui.inputdevice.tutorial.ui.composable.TutorialComponentsKt;
import com.android.systemui.keyboard.shortcut.ui.composable.ShortcutHelperUtilsKt;
import com.android.systemui.touchpad.tutorial.ui.viewmodel.Screen;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import lineageos.hardware.LineageHardwareManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class TutorialSelectionScreenKt {
    public static final void FourTutorialButtons(Function0 function0, Function0 function02, Function0 function03, Function0 function04, Screen screen, Modifier modifier, Composer composer, int i) {
        int i2;
        Modifier modifier2;
        Function0 function05;
        Function0 function06;
        int i3;
        FocusRequester focusRequester;
        Function0 function07 = function04;
        Composer composerStartRestartGroup = composer.startRestartGroup(-566679518);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(function0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function02) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function03) ? LineageHardwareManager.FEATURE_SUNLIGHT_ENHANCEMENT : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function07) ? LineageHardwareManager.FEATURE_TOUCH_HOVERING : LineageHardwareManager.FEATURE_VIBRATOR;
        }
        if ((i & 24576) == 0) {
            i2 |= composerStartRestartGroup.changed(screen.ordinal()) ? 16384 : LineageHardwareManager.FEATURE_DISPLAY_MODES;
        }
        if ((196608 & i) == 0) {
            i2 |= composerStartRestartGroup.changed(modifier) ? LineageHardwareManager.FEATURE_COLOR_BALANCE : 65536;
        }
        if (composerStartRestartGroup.shouldExecute((74899 & i2) != 74898, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.touchpad.tutorial.ui.composable.FourTutorialButtons (TutorialSelectionScreen.kt:274)");
            }
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            Composer.Companion companion = Composer.Companion;
            if (objRememberedValue == companion.getEmpty()) {
                objRememberedValue = CoreTextFieldKt$$ExternalSyntheticOutline0.m(composerStartRestartGroup);
            }
            FocusRequester focusRequester2 = (FocusRequester) objRememberedValue;
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == companion.getEmpty()) {
                objRememberedValue2 = CoreTextFieldKt$$ExternalSyntheticOutline0.m(composerStartRestartGroup);
            }
            FocusRequester focusRequester3 = (FocusRequester) objRememberedValue2;
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue3 == companion.getEmpty()) {
                objRememberedValue3 = CoreTextFieldKt$$ExternalSyntheticOutline0.m(composerStartRestartGroup);
            }
            FocusRequester focusRequester4 = (FocusRequester) objRememberedValue3;
            Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue4 == companion.getEmpty()) {
                objRememberedValue4 = CoreTextFieldKt$$ExternalSyntheticOutline0.m(composerStartRestartGroup);
            }
            FocusRequester focusRequester5 = (FocusRequester) objRememberedValue4;
            boolean z = (57344 & i2) == 16384;
            Object objRememberedValue5 = composerStartRestartGroup.rememberedValue();
            if (z || objRememberedValue5 == companion.getEmpty()) {
                objRememberedValue5 = new TutorialSelectionScreenKt$FourTutorialButtons$1$1(screen, focusRequester2, focusRequester3, focusRequester4, focusRequester5, null);
                focusRequester = focusRequester2;
                composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
            } else {
                focusRequester = focusRequester2;
            }
            EffectsKt.LaunchedEffect(composerStartRestartGroup, Unit.INSTANCE, (Function2) objRememberedValue5);
            i3 = 3;
            int i4 = i2;
            m2599TutorialButtonD_bmR2Q(StringResources_androidKt.stringResource(composerStartRestartGroup, R.string.touchpad_tutorial_home_gesture_button), VectorResources_androidKt.vectorResource(composerStartRestartGroup, R.drawable.touchpad_tutorial_home_icon), MaterialTheme.getColorScheme(composerStartRestartGroup).onPrimary, function02, MaterialTheme.getColorScheme(composerStartRestartGroup).primary, FocusableKt.focusable$default(FocusRequesterModifierKt.focusRequester(modifier, focusRequester), false, null, 3), composerStartRestartGroup, (i2 << 6) & 7168);
            function05 = function02;
            composerStartRestartGroup = composerStartRestartGroup;
            modifier2 = modifier;
            m2599TutorialButtonD_bmR2Q(StringResources_androidKt.stringResource(composerStartRestartGroup, R.string.touchpad_tutorial_back_gesture_button), ArrowBackKt.getArrowBack(), MaterialTheme.getColorScheme(composerStartRestartGroup).onTertiary, function0, MaterialTheme.getColorScheme(composerStartRestartGroup).tertiary, FocusableKt.focusable$default(FocusRequesterModifierKt.focusRequester(modifier, focusRequester3), false, null, 3), composerStartRestartGroup, (i4 << 9) & 7168);
            m2599TutorialButtonD_bmR2Q(StringResources_androidKt.stringResource(composerStartRestartGroup, R.string.touchpad_tutorial_recent_apps_gesture_button), VectorResources_androidKt.vectorResource(composerStartRestartGroup, R.drawable.touchpad_tutorial_recents_icon), MaterialTheme.getColorScheme(composerStartRestartGroup).onSecondary, function03, MaterialTheme.getColorScheme(composerStartRestartGroup).secondary, FocusableKt.focusable$default(FocusRequesterModifierKt.focusRequester(modifier2, focusRequester4), false, null, 3), composerStartRestartGroup, (i4 << 3) & 7168);
            function06 = function03;
            m2599TutorialButtonD_bmR2Q(StringResources_androidKt.stringResource(composerStartRestartGroup, R.string.touchpad_tutorial_switch_apps_gesture_button), VectorResources_androidKt.vectorResource(composerStartRestartGroup, R.drawable.touchpad_tutorial_apps_icon), MaterialTheme.getColorScheme(composerStartRestartGroup).primary, function04, MaterialTheme.getColorScheme(composerStartRestartGroup).onPrimary, FocusableKt.focusable$default(FocusRequesterModifierKt.focusRequester(modifier2, focusRequester5), false, null, 3), composerStartRestartGroup, i4 & 7168);
            function07 = function04;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            modifier2 = modifier;
            function05 = function02;
            function06 = function03;
            i3 = 3;
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            TutorialSelectionScreenKt$$ExternalSyntheticLambda2 tutorialSelectionScreenKt$$ExternalSyntheticLambda2 = new TutorialSelectionScreenKt$$ExternalSyntheticLambda2(i3);
            tutorialSelectionScreenKt$$ExternalSyntheticLambda2.f$0 = function0;
            tutorialSelectionScreenKt$$ExternalSyntheticLambda2.f$1 = function05;
            tutorialSelectionScreenKt$$ExternalSyntheticLambda2.f$2 = function06;
            tutorialSelectionScreenKt$$ExternalSyntheticLambda2.f$3 = function07;
            tutorialSelectionScreenKt$$ExternalSyntheticLambda2.f$4 = screen;
            tutorialSelectionScreenKt$$ExternalSyntheticLambda2.f$5 = modifier2;
            tutorialSelectionScreenKt$$ExternalSyntheticLambda2.f$6 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(tutorialSelectionScreenKt$$ExternalSyntheticLambda2);
        }
    }

    public static final void HorizontalCompactSelectionButtons(Function0 function0, Function0 function02, Function0 function03, Function0 function04, Screen screen, Modifier modifier, Composer composer, int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(1003266553);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(function0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function02) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function03) ? LineageHardwareManager.FEATURE_SUNLIGHT_ENHANCEMENT : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function04) ? LineageHardwareManager.FEATURE_TOUCH_HOVERING : LineageHardwareManager.FEATURE_VIBRATOR;
        }
        if ((i & 24576) == 0) {
            i2 |= composerStartRestartGroup.changed(screen.ordinal()) ? LineageHardwareManager.FEATURE_READING_ENHANCEMENT : LineageHardwareManager.FEATURE_DISPLAY_MODES;
        }
        if ((196608 & i) == 0) {
            i2 |= composerStartRestartGroup.changed(modifier) ? LineageHardwareManager.FEATURE_COLOR_BALANCE : 65536;
        }
        if (composerStartRestartGroup.shouldExecute((74899 & i2) != 74898, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.touchpad.tutorial.ui.composable.HorizontalCompactSelectionButtons (TutorialSelectionScreen.kt:224)");
            }
            Arrangement.SpacedAligned spacedAlignedM = ComposableSingletons$PinInputDisplayKt$$ExternalSyntheticOutline0.m(16, Arrangement.INSTANCE);
            Alignment.Companion.getClass();
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(spacedAlignedM, Alignment.Companion.CenterVertically, composerStartRestartGroup, 54);
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier);
            ComposeUiNode.Companion companion = ComposeUiNode.Companion;
            Function0 constructor = companion.getConstructor();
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
            Function2 function2M = CrossfadeKt$Crossfade$5$1$$ExternalSyntheticOutline0.m(companion, composerM326constructorimpl, measurePolicyRowMeasurePolicy, composerM326constructorimpl, currentCompositionLocalMap);
            if (composerM326constructorimpl.getInserting() || !Intrinsics.areEqual(composerM326constructorimpl.rememberedValue(), Integer.valueOf(iHashCode))) {
                AnimatedContentKt$$ExternalSyntheticOutline0.m(iHashCode, composerM326constructorimpl, iHashCode, function2M);
            }
            Updater.m327setimpl(composerM326constructorimpl, modifierMaterializeModifier, companion.getSetModifier());
            FourTutorialButtons(function0, function02, function03, function04, screen, SizeKt.fillMaxSize$default(RowScope.weight$default(RowScopeInstance.INSTANCE, Modifier.Companion, 1.0f, false, 2, null), 0.0f, 1, null), composerStartRestartGroup, 65534 & i2);
            composerStartRestartGroup.endNode();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            TutorialSelectionScreenKt$$ExternalSyntheticLambda2 tutorialSelectionScreenKt$$ExternalSyntheticLambda2 = new TutorialSelectionScreenKt$$ExternalSyntheticLambda2(0);
            tutorialSelectionScreenKt$$ExternalSyntheticLambda2.f$0 = function0;
            tutorialSelectionScreenKt$$ExternalSyntheticLambda2.f$1 = function02;
            tutorialSelectionScreenKt$$ExternalSyntheticLambda2.f$2 = function03;
            tutorialSelectionScreenKt$$ExternalSyntheticLambda2.f$3 = function04;
            tutorialSelectionScreenKt$$ExternalSyntheticLambda2.f$4 = screen;
            tutorialSelectionScreenKt$$ExternalSyntheticLambda2.f$5 = modifier;
            tutorialSelectionScreenKt$$ExternalSyntheticLambda2.f$6 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(tutorialSelectionScreenKt$$ExternalSyntheticLambda2);
        }
    }

    public static final void HorizontalSelectionButtons(Function0 function0, Function0 function02, Function0 function03, Function0 function04, Screen screen, Modifier modifier, Composer composer, int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-253169382);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(function0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function02) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function03) ? LineageHardwareManager.FEATURE_SUNLIGHT_ENHANCEMENT : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function04) ? LineageHardwareManager.FEATURE_TOUCH_HOVERING : LineageHardwareManager.FEATURE_VIBRATOR;
        }
        if ((i & 24576) == 0) {
            i2 |= composerStartRestartGroup.changed(screen.ordinal()) ? LineageHardwareManager.FEATURE_READING_ENHANCEMENT : LineageHardwareManager.FEATURE_DISPLAY_MODES;
        }
        if ((196608 & i) == 0) {
            i2 |= composerStartRestartGroup.changed(modifier) ? LineageHardwareManager.FEATURE_COLOR_BALANCE : 65536;
        }
        if (composerStartRestartGroup.shouldExecute((74899 & i2) != 74898, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.touchpad.tutorial.ui.composable.HorizontalSelectionButtons (TutorialSelectionScreen.kt:136)");
            }
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.Companion.getStart(), composerStartRestartGroup, 0);
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier);
            ComposeUiNode.Companion companion = ComposeUiNode.Companion;
            Function0 constructor = companion.getConstructor();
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
            Function2 function2M = CrossfadeKt$Crossfade$5$1$$ExternalSyntheticOutline0.m(companion, composerM326constructorimpl, measurePolicyColumnMeasurePolicy, composerM326constructorimpl, currentCompositionLocalMap);
            if (composerM326constructorimpl.getInserting() || !Intrinsics.areEqual(composerM326constructorimpl.rememberedValue(), Integer.valueOf(iHashCode))) {
                AnimatedContentKt$$ExternalSyntheticOutline0.m(iHashCode, composerM326constructorimpl, iHashCode, function2M);
            }
            Updater.m327setimpl(composerM326constructorimpl, modifierMaterializeModifier, companion.getSetModifier());
            TwoByTwoTutorialButtons(function0, function02, function03, function04, screen, SizeKt.fillMaxSize$default(ColumnScope.weight$default(ColumnScopeInstance.INSTANCE, Modifier.Companion, 1.0f, false, 2, null), 0.0f, 1, null), composerStartRestartGroup, 65534 & i2);
            composerStartRestartGroup.endNode();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            TutorialSelectionScreenKt$$ExternalSyntheticLambda2 tutorialSelectionScreenKt$$ExternalSyntheticLambda2 = new TutorialSelectionScreenKt$$ExternalSyntheticLambda2(2);
            tutorialSelectionScreenKt$$ExternalSyntheticLambda2.f$0 = function0;
            tutorialSelectionScreenKt$$ExternalSyntheticLambda2.f$1 = function02;
            tutorialSelectionScreenKt$$ExternalSyntheticLambda2.f$2 = function03;
            tutorialSelectionScreenKt$$ExternalSyntheticLambda2.f$3 = function04;
            tutorialSelectionScreenKt$$ExternalSyntheticLambda2.f$4 = screen;
            tutorialSelectionScreenKt$$ExternalSyntheticLambda2.f$5 = modifier;
            tutorialSelectionScreenKt$$ExternalSyntheticLambda2.f$6 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(tutorialSelectionScreenKt$$ExternalSyntheticLambda2);
        }
    }

    /* JADX INFO: renamed from: TutorialButton-D_bmR2Q, reason: not valid java name */
    public static final void m2599TutorialButtonD_bmR2Q(String str, ImageVector imageVector, long j, Function0 function0, long j2, Modifier modifier, Composer composer, int i) {
        int i2;
        Modifier modifier2 = modifier;
        Composer composerStartRestartGroup = composer.startRestartGroup(7579216);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(imageVector) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changed(j) ? LineageHardwareManager.FEATURE_SUNLIGHT_ENHANCEMENT : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function0) ? LineageHardwareManager.FEATURE_TOUCH_HOVERING : LineageHardwareManager.FEATURE_VIBRATOR;
        }
        if ((i & 24576) == 0) {
            i2 |= composerStartRestartGroup.changed(j2) ? LineageHardwareManager.FEATURE_READING_ENHANCEMENT : LineageHardwareManager.FEATURE_DISPLAY_MODES;
        }
        if ((196608 & i) == 0) {
            i2 |= composerStartRestartGroup.changed(modifier2) ? LineageHardwareManager.FEATURE_COLOR_BALANCE : 65536;
        }
        int i3 = i2;
        if (composerStartRestartGroup.shouldExecute((74899 & i3) != 74898, i3 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.touchpad.tutorial.ui.composable.TutorialButton (TutorialSelectionScreen.kt:330)");
            }
            RoundedCornerShape roundedCornerShapeM181RoundedCornerShape0680j_4 = RoundedCornerShapeKt.m181RoundedCornerShape0680j_4(Dp.m739constructorimpl(16));
            ButtonColors buttonColorsM249buttonColorsro_MJ88 = ButtonDefaults.m249buttonColorsro_MJ88(j2, 0L, composerStartRestartGroup, 14);
            TutorialSelectionScreenKt$$ExternalSyntheticLambda7 tutorialSelectionScreenKt$$ExternalSyntheticLambda7 = new TutorialSelectionScreenKt$$ExternalSyntheticLambda7();
            tutorialSelectionScreenKt$$ExternalSyntheticLambda7.f$0 = imageVector;
            tutorialSelectionScreenKt$$ExternalSyntheticLambda7.f$1 = j;
            tutorialSelectionScreenKt$$ExternalSyntheticLambda7.f$2 = str;
            VarHandle.storeStoreFence();
            ButtonKt.Button(function0, modifier, false, roundedCornerShapeM181RoundedCornerShape0680j_4, buttonColorsM249buttonColorsro_MJ88, null, null, null, ComposableLambdaKt.rememberComposableLambda(1643154528, true, tutorialSelectionScreenKt$$ExternalSyntheticLambda7, composerStartRestartGroup, 54), composerStartRestartGroup, ((i3 >> 9) & 14) | 805306368 | ((i3 >> 12) & 112), 484);
            modifier2 = modifier;
            composerStartRestartGroup = composerStartRestartGroup;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            TutorialSelectionScreenKt$$ExternalSyntheticLambda8 tutorialSelectionScreenKt$$ExternalSyntheticLambda8 = new TutorialSelectionScreenKt$$ExternalSyntheticLambda8();
            tutorialSelectionScreenKt$$ExternalSyntheticLambda8.f$0 = str;
            tutorialSelectionScreenKt$$ExternalSyntheticLambda8.f$1 = imageVector;
            tutorialSelectionScreenKt$$ExternalSyntheticLambda8.f$2 = j;
            tutorialSelectionScreenKt$$ExternalSyntheticLambda8.f$3 = function0;
            tutorialSelectionScreenKt$$ExternalSyntheticLambda8.f$4 = j2;
            tutorialSelectionScreenKt$$ExternalSyntheticLambda8.f$5 = modifier2;
            tutorialSelectionScreenKt$$ExternalSyntheticLambda8.f$6 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(tutorialSelectionScreenKt$$ExternalSyntheticLambda8);
        }
    }

    public static final void TutorialSelectionScreen(Function0 function0, Function0 function02, Function0 function03, Function0 function04, Function0 function05, Screen screen, Composer composer, int i) {
        int i2;
        Function0 function06;
        Function0 function07;
        Function0 function08;
        Function0 function09;
        int i3;
        Composer composerStartRestartGroup = composer.startRestartGroup(102176832);
        int i4 = 2;
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(function0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function02) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function03) ? LineageHardwareManager.FEATURE_SUNLIGHT_ENHANCEMENT : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function04) ? LineageHardwareManager.FEATURE_TOUCH_HOVERING : LineageHardwareManager.FEATURE_VIBRATOR;
        }
        if ((i & 24576) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function05) ? LineageHardwareManager.FEATURE_READING_ENHANCEMENT : LineageHardwareManager.FEATURE_DISPLAY_MODES;
        }
        if ((196608 & i) == 0) {
            i2 |= composerStartRestartGroup.changed(screen.ordinal()) ? LineageHardwareManager.FEATURE_COLOR_BALANCE : 65536;
        }
        int i5 = i2;
        if (composerStartRestartGroup.shouldExecute((74899 & i5) != 74898, i5 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.touchpad.tutorial.ui.composable.TutorialSelectionScreen (TutorialSelectionScreen.kt:69)");
            }
            Arrangement.HorizontalOrVertical center = Arrangement.INSTANCE.getCenter();
            Modifier.Companion companion = Modifier.Companion;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("androidx.compose.material3.MaterialTheme.<get-colorScheme> (MaterialTheme.kt:122)");
            }
            ColorScheme colorScheme = (ColorScheme) composerStartRestartGroup.consume(ColorSchemeKt.LocalColorScheme);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(BackgroundKt.m32backgroundbw27NRU(companion, colorScheme.surfaceContainer, RectangleShapeKt.RectangleShape), 0.0f, 1, null);
            Function1 function1 = InspectableValueKt.NoInspectorInfo;
            Modifier modifierComposed = ComposedModifierKt.composed(modifierFillMaxSize$default, new WindowInsetsPadding_androidKt$imePadding$$inlined$windowInsetsPadding$1(i4));
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.Companion.getEmpty()) {
                objRememberedValue = new TutorialSelectionScreenKt$$ExternalSyntheticLambda0();
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            Modifier modifierPointerInteropFilter$default = PointerInteropFilter_androidKt.pointerInteropFilter$default(modifierComposed, (Function1) objRememberedValue);
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(center, Alignment.Companion.getStart(), composerStartRestartGroup, 6);
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierPointerInteropFilter$default);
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
            boolean zHasCompactWindowSize = ShortcutHelperUtilsKt.hasCompactWindowSize(composerStartRestartGroup);
            float fM739constructorimpl = Dp.m739constructorimpl(zHasCompactWindowSize ? 24 : 48);
            int i6 = ((Configuration) composerStartRestartGroup.consume(AndroidCompositionLocals_androidKt.LocalConfiguration)).orientation;
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            if (i6 == 2) {
                composerStartRestartGroup.startReplaceGroup(880684234);
                if (zHasCompactWindowSize) {
                    composerStartRestartGroup.startReplaceGroup(-802873525);
                    i3 = i5;
                    HorizontalCompactSelectionButtons(function0, function02, function03, function04, screen, PaddingKt.m124padding3ABfNKs(ColumnScope.weight$default(columnScopeInstance, companion, 1.0f, false, 2, null), fM739constructorimpl), composerStartRestartGroup, ((i3 >> 3) & 57344) | (i3 & 8190));
                    composerStartRestartGroup.endReplaceGroup();
                } else {
                    i3 = i5;
                    composerStartRestartGroup.startReplaceGroup(-802856796);
                    HorizontalSelectionButtons(function0, function02, function03, function04, screen, PaddingKt.m124padding3ABfNKs(ColumnScope.weight$default(columnScopeInstance, companion, 1.0f, false, 2, null), fM739constructorimpl), composerStartRestartGroup, (i3 & 8190) | ((i3 >> 3) & 57344));
                    composerStartRestartGroup.endReplaceGroup();
                }
                composerStartRestartGroup.endReplaceGroup();
                function06 = function0;
                function07 = function02;
                function08 = function03;
                function09 = function04;
            } else {
                i3 = i5;
                composerStartRestartGroup.startReplaceGroup(881748092);
                VerticalSelectionButtons(function0, function02, function03, function04, screen, PaddingKt.m124padding3ABfNKs(ColumnScope.weight$default(columnScopeInstance, companion, 1.0f, false, 2, null), fM739constructorimpl), composerStartRestartGroup, (i3 & 8190) | ((i3 >> 3) & 57344));
                function06 = function0;
                function07 = function02;
                function08 = function03;
                function09 = function04;
                composerStartRestartGroup.endReplaceGroup();
            }
            TutorialComponentsKt.DoneButton(function05, PaddingKt.m127paddingqDBjuR0(companion, fM739constructorimpl, Dp.m739constructorimpl(0), fM739constructorimpl, Dp.m739constructorimpl(32)), false, false, composerStartRestartGroup, (i3 >> 12) & 14, 12);
            composerStartRestartGroup = composerStartRestartGroup;
            composerStartRestartGroup.endNode();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            function06 = function0;
            function07 = function02;
            function08 = function03;
            function09 = function04;
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            TutorialSelectionScreenKt$$ExternalSyntheticLambda2 tutorialSelectionScreenKt$$ExternalSyntheticLambda2 = new TutorialSelectionScreenKt$$ExternalSyntheticLambda2(5);
            tutorialSelectionScreenKt$$ExternalSyntheticLambda2.f$0 = function06;
            tutorialSelectionScreenKt$$ExternalSyntheticLambda2.f$1 = function07;
            tutorialSelectionScreenKt$$ExternalSyntheticLambda2.f$2 = function08;
            tutorialSelectionScreenKt$$ExternalSyntheticLambda2.f$3 = function09;
            tutorialSelectionScreenKt$$ExternalSyntheticLambda2.f$5 = function05;
            tutorialSelectionScreenKt$$ExternalSyntheticLambda2.f$4 = screen;
            tutorialSelectionScreenKt$$ExternalSyntheticLambda2.f$6 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(tutorialSelectionScreenKt$$ExternalSyntheticLambda2);
        }
    }

    public static final void TwoByTwoTutorialButtons(Function0 function0, Function0 function02, Function0 function03, Function0 function04, Screen screen, Modifier modifier, Composer composer, int i) {
        int i2;
        Modifier modifier2;
        FocusRequester focusRequester;
        Function0 function05 = function03;
        Function0 function06 = function04;
        Composer composerStartRestartGroup = composer.startRestartGroup(778581663);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(function0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function02) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function05) ? LineageHardwareManager.FEATURE_SUNLIGHT_ENHANCEMENT : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function06) ? LineageHardwareManager.FEATURE_TOUCH_HOVERING : LineageHardwareManager.FEATURE_VIBRATOR;
        }
        if ((i & 24576) == 0) {
            i2 |= composerStartRestartGroup.changed(screen.ordinal()) ? 16384 : LineageHardwareManager.FEATURE_DISPLAY_MODES;
        }
        if ((196608 & i) == 0) {
            i2 |= composerStartRestartGroup.changed(modifier) ? LineageHardwareManager.FEATURE_COLOR_BALANCE : 65536;
        }
        if (composerStartRestartGroup.shouldExecute((74899 & i2) != 74898, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.touchpad.tutorial.ui.composable.TwoByTwoTutorialButtons (TutorialSelectionScreen.kt:157)");
            }
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            Composer.Companion companion = Composer.Companion;
            if (objRememberedValue == companion.getEmpty()) {
                objRememberedValue = CoreTextFieldKt$$ExternalSyntheticOutline0.m(composerStartRestartGroup);
            }
            FocusRequester focusRequester2 = (FocusRequester) objRememberedValue;
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == companion.getEmpty()) {
                objRememberedValue2 = CoreTextFieldKt$$ExternalSyntheticOutline0.m(composerStartRestartGroup);
            }
            FocusRequester focusRequester3 = (FocusRequester) objRememberedValue2;
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue3 == companion.getEmpty()) {
                objRememberedValue3 = CoreTextFieldKt$$ExternalSyntheticOutline0.m(composerStartRestartGroup);
            }
            FocusRequester focusRequester4 = (FocusRequester) objRememberedValue3;
            Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue4 == companion.getEmpty()) {
                objRememberedValue4 = CoreTextFieldKt$$ExternalSyntheticOutline0.m(composerStartRestartGroup);
            }
            FocusRequester focusRequester5 = (FocusRequester) objRememberedValue4;
            boolean z = (57344 & i2) == 16384;
            Object objRememberedValue5 = composerStartRestartGroup.rememberedValue();
            if (z || objRememberedValue5 == companion.getEmpty()) {
                objRememberedValue5 = new TutorialSelectionScreenKt$TwoByTwoTutorialButtons$1$1(screen, focusRequester2, focusRequester3, focusRequester4, focusRequester5, null);
                focusRequester = focusRequester2;
                composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
            } else {
                focusRequester = focusRequester2;
            }
            EffectsKt.LaunchedEffect(composerStartRestartGroup, Unit.INSTANCE, (Function2) objRememberedValue5);
            Modifier.Companion companion2 = Modifier.Companion;
            Arrangement arrangement = Arrangement.INSTANCE;
            Arrangement.Vertical top = arrangement.getTop();
            Alignment.Companion companion3 = Alignment.Companion;
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(top, companion3.getStart(), composerStartRestartGroup, 0);
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion2);
            ComposeUiNode.Companion companion4 = ComposeUiNode.Companion;
            Function0 constructor = companion4.getConstructor();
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
            Function2 function2M = CrossfadeKt$Crossfade$5$1$$ExternalSyntheticOutline0.m(companion4, composerM326constructorimpl, measurePolicyColumnMeasurePolicy, composerM326constructorimpl, currentCompositionLocalMap);
            if (composerM326constructorimpl.getInserting() || !Intrinsics.areEqual(composerM326constructorimpl.rememberedValue(), Integer.valueOf(iHashCode))) {
                AnimatedContentKt$$ExternalSyntheticOutline0.m(iHashCode, composerM326constructorimpl, iHashCode, function2M);
            }
            Updater.m327setimpl(composerM326constructorimpl, modifierMaterializeModifier, companion4.getSetModifier());
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            Modifier modifierWeight$default = ColumnScope.weight$default(columnScopeInstance, companion2, 1.0f, false, 2, null);
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(arrangement.getStart(), companion3.getTop(), composerStartRestartGroup, 0);
            int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierWeight$default);
            Function0 constructor2 = companion4.getConstructor();
            if (composerStartRestartGroup.getApplier() == null) {
                ComposablesKt.invalidApplier();
                throw null;
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor2);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM326constructorimpl2 = Updater.m326constructorimpl(composerStartRestartGroup);
            Function2 function2M2 = CrossfadeKt$Crossfade$5$1$$ExternalSyntheticOutline0.m(companion4, composerM326constructorimpl2, measurePolicyRowMeasurePolicy, composerM326constructorimpl2, currentCompositionLocalMap2);
            if (composerM326constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM326constructorimpl2.rememberedValue(), Integer.valueOf(iHashCode2))) {
                AnimatedContentKt$$ExternalSyntheticOutline0.m(iHashCode2, composerM326constructorimpl2, iHashCode2, function2M2);
            }
            Updater.m327setimpl(composerM326constructorimpl2, modifierMaterializeModifier2, companion4.getSetModifier());
            int i3 = i2;
            m2599TutorialButtonD_bmR2Q(StringResources_androidKt.stringResource(composerStartRestartGroup, R.string.touchpad_tutorial_home_gesture_button), VectorResources_androidKt.vectorResource(composerStartRestartGroup, R.drawable.touchpad_tutorial_home_icon), MaterialTheme.getColorScheme(composerStartRestartGroup).onPrimary, function02, MaterialTheme.getColorScheme(composerStartRestartGroup).primary, SizeKt.fillMaxSize$default(FocusableKt.focusable$default(FocusRequesterModifierKt.focusRequester(modifier, focusRequester), false, null, 3), 0.0f, 1, null), composerStartRestartGroup, (i3 << 6) & 7168);
            composerStartRestartGroup = composerStartRestartGroup;
            float f = 16;
            SpacerKt.Spacer(SizeKt.m139size3ABfNKs(companion2, Dp.m739constructorimpl(f)), composerStartRestartGroup, 6);
            modifier2 = modifier;
            m2599TutorialButtonD_bmR2Q(StringResources_androidKt.stringResource(composerStartRestartGroup, R.string.touchpad_tutorial_back_gesture_button), ArrowBackKt.getArrowBack(), MaterialTheme.getColorScheme(composerStartRestartGroup).onTertiary, function0, MaterialTheme.getColorScheme(composerStartRestartGroup).tertiary, SizeKt.fillMaxSize$default(FocusableKt.focusable$default(FocusRequesterModifierKt.focusRequester(modifier, focusRequester3), false, null, 3), 0.0f, 1, null), composerStartRestartGroup, (i3 << 9) & 7168);
            composerStartRestartGroup.endNode();
            SpacerKt.Spacer(SizeKt.m139size3ABfNKs(companion2, Dp.m739constructorimpl(f)), composerStartRestartGroup, 6);
            Modifier modifierWeight$default2 = ColumnScope.weight$default(columnScopeInstance, companion2, 1.0f, false, 2, null);
            MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(arrangement.getStart(), companion3.getTop(), composerStartRestartGroup, 0);
            int iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierWeight$default2);
            Function0 constructor3 = companion4.getConstructor();
            if (composerStartRestartGroup.getApplier() == null) {
                ComposablesKt.invalidApplier();
                throw null;
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor3);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM326constructorimpl3 = Updater.m326constructorimpl(composerStartRestartGroup);
            Function2 function2M3 = CrossfadeKt$Crossfade$5$1$$ExternalSyntheticOutline0.m(companion4, composerM326constructorimpl3, measurePolicyRowMeasurePolicy2, composerM326constructorimpl3, currentCompositionLocalMap3);
            if (composerM326constructorimpl3.getInserting() || !Intrinsics.areEqual(composerM326constructorimpl3.rememberedValue(), Integer.valueOf(iHashCode3))) {
                AnimatedContentKt$$ExternalSyntheticOutline0.m(iHashCode3, composerM326constructorimpl3, iHashCode3, function2M3);
            }
            Updater.m327setimpl(composerM326constructorimpl3, modifierMaterializeModifier3, companion4.getSetModifier());
            m2599TutorialButtonD_bmR2Q(StringResources_androidKt.stringResource(composerStartRestartGroup, R.string.touchpad_tutorial_recent_apps_gesture_button), VectorResources_androidKt.vectorResource(composerStartRestartGroup, R.drawable.touchpad_tutorial_recents_icon), MaterialTheme.getColorScheme(composerStartRestartGroup).onSecondary, function03, MaterialTheme.getColorScheme(composerStartRestartGroup).secondary, SizeKt.fillMaxSize$default(FocusableKt.focusable$default(FocusRequesterModifierKt.focusRequester(modifier2, focusRequester4), false, null, 3), 0.0f, 1, null), composerStartRestartGroup, (i3 << 3) & 7168);
            SpacerKt.Spacer(SizeKt.m139size3ABfNKs(companion2, Dp.m739constructorimpl(f)), composerStartRestartGroup, 6);
            function05 = function03;
            m2599TutorialButtonD_bmR2Q(StringResources_androidKt.stringResource(composerStartRestartGroup, R.string.touchpad_tutorial_switch_apps_gesture_button), VectorResources_androidKt.vectorResource(composerStartRestartGroup, R.drawable.touchpad_tutorial_apps_icon), MaterialTheme.getColorScheme(composerStartRestartGroup).primary, function04, MaterialTheme.getColorScheme(composerStartRestartGroup).onPrimary, SizeKt.fillMaxSize$default(FocusableKt.focusable$default(FocusRequesterModifierKt.focusRequester(modifier2, focusRequester5), false, null, 3), 0.0f, 1, null), composerStartRestartGroup, i3 & 7168);
            function06 = function04;
            if (SwitchKt$$ExternalSyntheticOutline0.m(composerStartRestartGroup)) {
                ComposerKt.traceEventEnd();
            }
        } else {
            modifier2 = modifier;
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            TutorialSelectionScreenKt$$ExternalSyntheticLambda2 tutorialSelectionScreenKt$$ExternalSyntheticLambda2 = new TutorialSelectionScreenKt$$ExternalSyntheticLambda2(4);
            tutorialSelectionScreenKt$$ExternalSyntheticLambda2.f$0 = function0;
            tutorialSelectionScreenKt$$ExternalSyntheticLambda2.f$1 = function02;
            tutorialSelectionScreenKt$$ExternalSyntheticLambda2.f$2 = function05;
            tutorialSelectionScreenKt$$ExternalSyntheticLambda2.f$3 = function06;
            tutorialSelectionScreenKt$$ExternalSyntheticLambda2.f$4 = screen;
            tutorialSelectionScreenKt$$ExternalSyntheticLambda2.f$5 = modifier2;
            tutorialSelectionScreenKt$$ExternalSyntheticLambda2.f$6 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(tutorialSelectionScreenKt$$ExternalSyntheticLambda2);
        }
    }

    public static final void VerticalSelectionButtons(Function0 function0, Function0 function02, Function0 function03, Function0 function04, Screen screen, Modifier modifier, Composer composer, int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(97284716);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(function0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function02) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function03) ? LineageHardwareManager.FEATURE_SUNLIGHT_ENHANCEMENT : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function04) ? LineageHardwareManager.FEATURE_TOUCH_HOVERING : LineageHardwareManager.FEATURE_VIBRATOR;
        }
        if ((i & 24576) == 0) {
            i2 |= composerStartRestartGroup.changed(screen.ordinal()) ? LineageHardwareManager.FEATURE_READING_ENHANCEMENT : LineageHardwareManager.FEATURE_DISPLAY_MODES;
        }
        if ((196608 & i) == 0) {
            i2 |= composerStartRestartGroup.changed(modifier) ? LineageHardwareManager.FEATURE_COLOR_BALANCE : 65536;
        }
        if (composerStartRestartGroup.shouldExecute((74899 & i2) != 74898, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.touchpad.tutorial.ui.composable.VerticalSelectionButtons (TutorialSelectionScreen.kt:249)");
            }
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(ComposableSingletons$PinInputDisplayKt$$ExternalSyntheticOutline0.m(16, Arrangement.INSTANCE), Alignment.Companion.getCenterHorizontally(), composerStartRestartGroup, 54);
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier);
            ComposeUiNode.Companion companion = ComposeUiNode.Companion;
            Function0 constructor = companion.getConstructor();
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
            Function2 function2M = CrossfadeKt$Crossfade$5$1$$ExternalSyntheticOutline0.m(companion, composerM326constructorimpl, measurePolicyColumnMeasurePolicy, composerM326constructorimpl, currentCompositionLocalMap);
            if (composerM326constructorimpl.getInserting() || !Intrinsics.areEqual(composerM326constructorimpl.rememberedValue(), Integer.valueOf(iHashCode))) {
                AnimatedContentKt$$ExternalSyntheticOutline0.m(iHashCode, composerM326constructorimpl, iHashCode, function2M);
            }
            Updater.m327setimpl(composerM326constructorimpl, modifierMaterializeModifier, companion.getSetModifier());
            FourTutorialButtons(function0, function02, function03, function04, screen, SizeKt.fillMaxSize$default(ColumnScope.weight$default(ColumnScopeInstance.INSTANCE, Modifier.Companion, 1.0f, false, 2, null), 0.0f, 1, null), composerStartRestartGroup, 65534 & i2);
            composerStartRestartGroup.endNode();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            TutorialSelectionScreenKt$$ExternalSyntheticLambda2 tutorialSelectionScreenKt$$ExternalSyntheticLambda2 = new TutorialSelectionScreenKt$$ExternalSyntheticLambda2(1);
            tutorialSelectionScreenKt$$ExternalSyntheticLambda2.f$0 = function0;
            tutorialSelectionScreenKt$$ExternalSyntheticLambda2.f$1 = function02;
            tutorialSelectionScreenKt$$ExternalSyntheticLambda2.f$2 = function03;
            tutorialSelectionScreenKt$$ExternalSyntheticLambda2.f$3 = function04;
            tutorialSelectionScreenKt$$ExternalSyntheticLambda2.f$4 = screen;
            tutorialSelectionScreenKt$$ExternalSyntheticLambda2.f$5 = modifier;
            tutorialSelectionScreenKt$$ExternalSyntheticLambda2.f$6 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(tutorialSelectionScreenKt$$ExternalSyntheticLambda2);
        }
    }
}
