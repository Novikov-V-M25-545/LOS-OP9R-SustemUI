package com.android.systemui.keyboard.shortcut.ui.composable;

import androidx.compose.animation.AnimatedContentKt$$ExternalSyntheticOutline0;
import androidx.compose.animation.CrossfadeKt$Crossfade$5$1$$ExternalSyntheticOutline0;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.icons.filled.AddKt;
import androidx.compose.material.icons.filled.ErrorOutlineKt;
import androidx.compose.material3.ColorScheme;
import androidx.compose.material3.ColorSchemeKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.TextKt;
import androidx.compose.material3.Typography;
import androidx.compose.material3.TypographyKt;
import androidx.compose.material3.internal.TextFieldImplKt$$ExternalSyntheticOutline0;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.graphics.vector.PathBuilder;
import androidx.compose.ui.graphics.vector.VectorKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.res.PainterResources_androidKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import com.android.compose.ui.graphics.painter.DrawablePainterKt;
import com.android.systemui.bouncer.ui.composable.ComposableSingletons$PinInputDisplayKt$$ExternalSyntheticOutline0;
import com.android.systemui.keyboard.shortcut.shared.model.ShortcutKey;
import com.android.systemui.keyboard.shortcut.ui.model.ShortcutCustomizationUiState;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import lineageos.hardware.LineageHardwareManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class ShortcutCustomizerKt {
    public static final void ActionKeyContainer(ShortcutKey.Icon.ResIdIcon resIdIcon, Composer composer, int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(1727261028);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(resIdIcon) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.keyboard.shortcut.ui.composable.ActionKeyContainer (ShortcutCustomizer.kt:448)");
            }
            Modifier modifierM143sizeInqDBjuR0$default = SizeKt.m143sizeInqDBjuR0$default(Modifier.Companion, Dp.m739constructorimpl(105), Dp.m739constructorimpl(48), 0.0f, 0.0f, 12);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("androidx.compose.material3.MaterialTheme.<get-colorScheme> (MaterialTheme.kt:122)");
            }
            ColorScheme colorScheme = (ColorScheme) composerStartRestartGroup.consume(ColorSchemeKt.LocalColorScheme);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            Modifier modifierM124padding3ABfNKs = PaddingKt.m124padding3ABfNKs(BackgroundKt.m32backgroundbw27NRU(modifierM143sizeInqDBjuR0$default, colorScheme.surface, RoundedCornerShapeKt.m181RoundedCornerShape0680j_4(Dp.m739constructorimpl(16))), Dp.m739constructorimpl(12));
            Arrangement.SpacedAligned spacedAlignedM = ComposableSingletons$PinInputDisplayKt$$ExternalSyntheticOutline0.m(8, Arrangement.INSTANCE);
            Alignment.Companion.getClass();
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(spacedAlignedM, Alignment.Companion.CenterVertically, composerStartRestartGroup, 54);
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM124padding3ABfNKs);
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
            ActionKeyIcon(resIdIcon, composerStartRestartGroup, i2 & 14);
            ActionKeyText(composerStartRestartGroup, 0);
            composerStartRestartGroup.endNode();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ShortcutCustomizerKt$$ExternalSyntheticLambda23 shortcutCustomizerKt$$ExternalSyntheticLambda23 = new ShortcutCustomizerKt$$ExternalSyntheticLambda23(0);
            shortcutCustomizerKt$$ExternalSyntheticLambda23.f$0 = resIdIcon;
            shortcutCustomizerKt$$ExternalSyntheticLambda23.f$1 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(shortcutCustomizerKt$$ExternalSyntheticLambda23);
        }
    }

    public static final void ActionKeyIcon(ShortcutKey.Icon.ResIdIcon resIdIcon, Composer composer, int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(651355030);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(resIdIcon) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.keyboard.shortcut.ui.composable.ActionKeyIcon (ShortcutCustomizer.kt:478)");
            }
            Painter painterPainterResource = PainterResources_androidKt.painterResource(resIdIcon.drawableResId, composerStartRestartGroup, 0);
            String strStringResource = StringResources_androidKt.stringResource(composerStartRestartGroup, R.string.shortcut_helper_content_description_meta_key);
            Modifier modifierM139size3ABfNKs = SizeKt.m139size3ABfNKs(Modifier.Companion, Dp.m739constructorimpl(24));
            Alignment.Companion.getClass();
            IconKt.m269Iconww6aTOc(painterPainterResource, strStringResource, SizeKt.wrapContentSize$default(modifierM139size3ABfNKs, Alignment.Companion.Center, false, 2, null), 0L, composerStartRestartGroup, 384, 8);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ShortcutCustomizerKt$$ExternalSyntheticLambda23 shortcutCustomizerKt$$ExternalSyntheticLambda23 = new ShortcutCustomizerKt$$ExternalSyntheticLambda23(1);
            shortcutCustomizerKt$$ExternalSyntheticLambda23.f$0 = resIdIcon;
            shortcutCustomizerKt$$ExternalSyntheticLambda23.f$1 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(shortcutCustomizerKt$$ExternalSyntheticLambda23);
        }
    }

    public static final void ActionKeyText(Composer composer, int i) {
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1191875402);
        if (composerStartRestartGroup.shouldExecute(i != 0, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.keyboard.shortcut.ui.composable.ActionKeyText (ShortcutCustomizer.kt:466)");
            }
            String strStringResource = StringResources_androidKt.stringResource(composerStartRestartGroup, R.string.shortcut_helper_customizer_action_key_text);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("androidx.compose.material3.MaterialTheme.<get-typography> (MaterialTheme.kt:130)");
            }
            Typography typography = (Typography) composerStartRestartGroup.consume(TypographyKt.LocalTypography);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            TextStyle textStyle = typography.titleMedium;
            long sp = TextUnitKt.getSp(16);
            long sp2 = TextUnitKt.getSp(24);
            Modifier.Companion companion = Modifier.Companion;
            Alignment.Companion.getClass();
            Modifier modifierWrapContentSize$default = SizeKt.wrapContentSize$default(companion, Alignment.Companion.Center, false, 2, null);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("androidx.compose.material3.MaterialTheme.<get-colorScheme> (MaterialTheme.kt:122)");
            }
            ColorScheme colorScheme = (ColorScheme) composerStartRestartGroup.consume(ColorSchemeKt.LocalColorScheme);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            composer2 = composerStartRestartGroup;
            TextKt.m310TextNvy7gAk(strStringResource, modifierWrapContentSize$default, colorScheme.onSurface, sp, null, 0L, null, sp2, 0, false, 0, 0, textStyle, composer2, 24624, 48, 129000);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ShortcutCustomizerKt$$ExternalSyntheticLambda22 shortcutCustomizerKt$$ExternalSyntheticLambda22 = new ShortcutCustomizerKt$$ExternalSyntheticLambda22(3);
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(shortcutCustomizerKt$$ExternalSyntheticLambda22);
        }
    }

    public static final void AddShortcutDialog(Modifier modifier, ShortcutCustomizationUiState.AddShortcutDialog addShortcutDialog, Function1 function1, Function0 function0, Function0 function02, Function0 function03, Composer composer, int i) {
        int i2;
        Function1 function12;
        Function0 function04;
        Function0 function05 = function02;
        Composer composerStartRestartGroup = composer.startRestartGroup(1139858084);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(modifier) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        int i3 = i2 | (composerStartRestartGroup.changedInstance(addShortcutDialog) ? 32 : 16);
        if ((i & 384) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(function1) ? LineageHardwareManager.FEATURE_SUNLIGHT_ENHANCEMENT : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(function0) ? LineageHardwareManager.FEATURE_TOUCH_HOVERING : LineageHardwareManager.FEATURE_VIBRATOR;
        }
        if ((i & 24576) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(function05) ? LineageHardwareManager.FEATURE_READING_ENHANCEMENT : LineageHardwareManager.FEATURE_DISPLAY_MODES;
        }
        if ((196608 & i) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(function03) ? LineageHardwareManager.FEATURE_COLOR_BALANCE : 65536;
        }
        int i4 = i3;
        if (composerStartRestartGroup.shouldExecute((74899 & i4) != 74898, i4 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.keyboard.shortcut.ui.composable.AddShortcutDialog (ShortcutCustomizer.kt:117)");
            }
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.Companion.getCenterHorizontally(), composerStartRestartGroup, 48);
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
            String str = addShortcutDialog.shortcutLabel;
            String str2 = addShortcutDialog.errorMessage;
            Title(str, composerStartRestartGroup, 0);
            Description(StringResources_androidKt.stringResource(composerStartRestartGroup, R.string.shortcut_customize_mode_add_shortcut_description), composerStartRestartGroup, 0);
            PromptShortcutModifier(SizeKt.m143sizeInqDBjuR0$default(PaddingKt.m128paddingqDBjuR0$default(Modifier.Companion, 0.0f, Dp.m739constructorimpl(24), 0.0f, 0.0f, 13, null), Dp.m739constructorimpl(131), Dp.m739constructorimpl(48), 0.0f, 0.0f, 12), addShortcutDialog.defaultCustomShortcutModifierKey, composerStartRestartGroup, 6);
            SelectedKeyCombinationContainer(str2.length() > 0, function1, addShortcutDialog.pressedKeys, addShortcutDialog.pressedKeysDescription, function02, function03, composerStartRestartGroup, (458752 & i4) | ((i4 >> 3) & 112) | (57344 & i4));
            function12 = function1;
            function04 = function03;
            ErrorMessageContainer(str2, composerStartRestartGroup, 0);
            function05 = function02;
            DialogButtons(function0, !addShortcutDialog.pressedKeys.isEmpty(), function05, StringResources_androidKt.stringResource(composerStartRestartGroup, R.string.shortcut_helper_customize_dialog_set_shortcut_button_label), composerStartRestartGroup, ((i4 >> 9) & 14) | ((i4 >> 6) & 896), 0);
            composerStartRestartGroup = composerStartRestartGroup;
            composerStartRestartGroup.endNode();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            function12 = function1;
            function04 = function03;
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ShortcutCustomizerKt$$ExternalSyntheticLambda3 shortcutCustomizerKt$$ExternalSyntheticLambda3 = new ShortcutCustomizerKt$$ExternalSyntheticLambda3(0);
            shortcutCustomizerKt$$ExternalSyntheticLambda3.f$0 = modifier;
            shortcutCustomizerKt$$ExternalSyntheticLambda3.f$1 = addShortcutDialog;
            shortcutCustomizerKt$$ExternalSyntheticLambda3.f$2 = function12;
            shortcutCustomizerKt$$ExternalSyntheticLambda3.f$3 = function0;
            shortcutCustomizerKt$$ExternalSyntheticLambda3.f$4 = function05;
            shortcutCustomizerKt$$ExternalSyntheticLambda3.f$5 = function04;
            shortcutCustomizerKt$$ExternalSyntheticLambda3.f$6 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(shortcutCustomizerKt$$ExternalSyntheticLambda3);
        }
    }

    public static final void ConfirmationDialog(Modifier modifier, String str, String str2, String str3, Function0 function0, Function0 function02, Composer composer, int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(589201461);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(modifier) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(str) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changed(str2) ? LineageHardwareManager.FEATURE_SUNLIGHT_ENHANCEMENT : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changed(str3) ? LineageHardwareManager.FEATURE_TOUCH_HOVERING : LineageHardwareManager.FEATURE_VIBRATOR;
        }
        if ((i & 24576) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function0) ? LineageHardwareManager.FEATURE_READING_ENHANCEMENT : LineageHardwareManager.FEATURE_DISPLAY_MODES;
        }
        if ((196608 & i) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function02) ? LineageHardwareManager.FEATURE_COLOR_BALANCE : 65536;
        }
        if (composerStartRestartGroup.shouldExecute((74899 & i2) != 74898, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.keyboard.shortcut.ui.composable.ConfirmationDialog (ShortcutCustomizer.kt:190)");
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
            Title(str, composerStartRestartGroup, (i2 >> 3) & 14);
            int i3 = i2 >> 6;
            Description(str2, composerStartRestartGroup, i3 & 14);
            DialogButtons(function02, false, function0, str3, composerStartRestartGroup, (i3 & 896) | ((i2 >> 15) & 14) | (i2 & 7168), 2);
            composerStartRestartGroup.endNode();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ShortcutCustomizerKt$$ExternalSyntheticLambda3 shortcutCustomizerKt$$ExternalSyntheticLambda3 = new ShortcutCustomizerKt$$ExternalSyntheticLambda3(1);
            shortcutCustomizerKt$$ExternalSyntheticLambda3.f$0 = modifier;
            shortcutCustomizerKt$$ExternalSyntheticLambda3.f$1 = str;
            shortcutCustomizerKt$$ExternalSyntheticLambda3.f$2 = str2;
            shortcutCustomizerKt$$ExternalSyntheticLambda3.f$5 = str3;
            shortcutCustomizerKt$$ExternalSyntheticLambda3.f$3 = function0;
            shortcutCustomizerKt$$ExternalSyntheticLambda3.f$4 = function02;
            shortcutCustomizerKt$$ExternalSyntheticLambda3.f$6 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(shortcutCustomizerKt$$ExternalSyntheticLambda3);
        }
    }

    public static final void DeleteShortcutDialog(Modifier modifier, Function0 function0, Function0 function02, Composer composer, int i) {
        int i2;
        Modifier modifier2;
        Function0 function03;
        Function0 function04;
        Composer composerStartRestartGroup = composer.startRestartGroup(577732870);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(modifier) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function0) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function02) ? LineageHardwareManager.FEATURE_SUNLIGHT_ENHANCEMENT : 128;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 147) != 146, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.keyboard.shortcut.ui.composable.DeleteShortcutDialog (ShortcutCustomizer.kt:151)");
            }
            modifier2 = modifier;
            function03 = function0;
            function04 = function02;
            ConfirmationDialog(modifier2, StringResources_androidKt.stringResource(composerStartRestartGroup, R.string.shortcut_customize_mode_remove_shortcut_dialog_title), StringResources_androidKt.stringResource(composerStartRestartGroup, R.string.shortcut_customize_mode_remove_shortcut_description), StringResources_androidKt.stringResource(composerStartRestartGroup, R.string.shortcut_helper_customize_dialog_remove_button_label), function04, function03, composerStartRestartGroup, (i2 & 14) | (57344 & (i2 << 6)) | ((i2 << 12) & 458752));
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            modifier2 = modifier;
            function03 = function0;
            function04 = function02;
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ShortcutCustomizerKt$$ExternalSyntheticLambda1 shortcutCustomizerKt$$ExternalSyntheticLambda1 = new ShortcutCustomizerKt$$ExternalSyntheticLambda1(0);
            shortcutCustomizerKt$$ExternalSyntheticLambda1.f$0 = modifier2;
            shortcutCustomizerKt$$ExternalSyntheticLambda1.f$1 = function03;
            shortcutCustomizerKt$$ExternalSyntheticLambda1.f$2 = function04;
            shortcutCustomizerKt$$ExternalSyntheticLambda1.f$3 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(shortcutCustomizerKt$$ExternalSyntheticLambda1);
        }
    }

    public static final void Description(String str, Composer composer, int i) {
        int i2;
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(2071251211);
        if ((i & 6) == 0) {
            i2 = i | (composerStartRestartGroup.changed(str) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.keyboard.shortcut.ui.composable.Description (ShortcutCustomizer.kt:419)");
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("androidx.compose.material3.MaterialTheme.<get-typography> (MaterialTheme.kt:130)");
            }
            Typography typography = (Typography) composerStartRestartGroup.consume(TypographyKt.LocalTypography);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            TextStyle textStyle = typography.bodyMedium;
            float f = 24;
            Modifier modifierM144width3ABfNKs = SizeKt.m144width3ABfNKs(PaddingKt.m128paddingqDBjuR0$default(Modifier.Companion, Dp.m739constructorimpl(f), Dp.m739constructorimpl(f), Dp.m739constructorimpl(f), 0.0f, 8, null), Dp.m739constructorimpl(316));
            Alignment.Companion.getClass();
            Modifier modifierWrapContentSize$default = SizeKt.wrapContentSize$default(modifierM144width3ABfNKs, Alignment.Companion.Center, false, 2, null);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("androidx.compose.material3.MaterialTheme.<get-colorScheme> (MaterialTheme.kt:122)");
            }
            ColorScheme colorScheme = (ColorScheme) composerStartRestartGroup.consume(ColorSchemeKt.LocalColorScheme);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            composer2 = composerStartRestartGroup;
            TextKt.m310TextNvy7gAk(str, modifierWrapContentSize$default, colorScheme.onSurfaceVariant, 0L, null, 0L, TextAlign.m712boximpl(3), 0L, 0, false, 0, 0, textStyle, composer2, i2 & 14, 0, 130040);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ShortcutCustomizerKt$$ExternalSyntheticLambda8 shortcutCustomizerKt$$ExternalSyntheticLambda8 = new ShortcutCustomizerKt$$ExternalSyntheticLambda8(0);
            shortcutCustomizerKt$$ExternalSyntheticLambda8.f$0 = str;
            shortcutCustomizerKt$$ExternalSyntheticLambda8.f$1 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(shortcutCustomizerKt$$ExternalSyntheticLambda8);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0221  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x022d  */
    /* JADX WARN: Removed duplicated region for block: B:77:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void DialogButtons(kotlin.jvm.functions.Function0 r36, boolean r37, kotlin.jvm.functions.Function0 r38, java.lang.String r39, androidx.compose.runtime.Composer r40, int r41, int r42) {
        /*
            Method dump skipped, instruction units count: 587
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyboard.shortcut.ui.composable.ShortcutCustomizerKt.DialogButtons(kotlin.jvm.functions.Function0, boolean, kotlin.jvm.functions.Function0, java.lang.String, androidx.compose.runtime.Composer, int, int):void");
    }

    public static final void ErrorIcon(boolean z, Composer composer, int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(135979139);
        int i2 = i | (composerStartRestartGroup.changed(z) ? 4 : 2);
        if (composerStartRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.keyboard.shortcut.ui.composable.ErrorIcon (ShortcutCustomizer.kt:324)");
            }
            if (z) {
                composerStartRestartGroup.startReplaceGroup(800462978);
                ImageVector imageVectorBuild = ErrorOutlineKt._errorOutline;
                if (imageVectorBuild == null) {
                    ImageVector.Builder builder = new ImageVector.Builder("Filled.ErrorOutline", Dp.m739constructorimpl(24.0f), Dp.m739constructorimpl(24.0f), 24.0f, 24.0f, 0L, 0, false, 96);
                    EmptyList emptyList = VectorKt.EmptyPath;
                    SolidColor solidColor = new SolidColor(Color.Black);
                    PathBuilder pathBuilder = new PathBuilder();
                    pathBuilder.moveTo(11.0f, 15.0f);
                    pathBuilder.horizontalLineToRelative(2.0f);
                    pathBuilder.verticalLineToRelative(2.0f);
                    pathBuilder.horizontalLineToRelative(-2.0f);
                    pathBuilder.close();
                    pathBuilder.moveTo(11.0f, 7.0f);
                    pathBuilder.horizontalLineToRelative(2.0f);
                    pathBuilder.verticalLineToRelative(6.0f);
                    pathBuilder.horizontalLineToRelative(-2.0f);
                    pathBuilder.close();
                    pathBuilder.moveTo(11.99f, 2.0f);
                    pathBuilder.curveTo(6.47f, 2.0f, 2.0f, 6.48f, 2.0f, 12.0f);
                    pathBuilder.reflectiveCurveToRelative(4.47f, 10.0f, 9.99f, 10.0f);
                    pathBuilder.curveTo(17.52f, 22.0f, 22.0f, 17.52f, 22.0f, 12.0f);
                    pathBuilder.reflectiveCurveTo(17.52f, 2.0f, 11.99f, 2.0f);
                    pathBuilder.close();
                    pathBuilder.moveTo(12.0f, 20.0f);
                    pathBuilder.curveToRelative(-4.42f, 0.0f, -8.0f, -3.58f, -8.0f, -8.0f);
                    pathBuilder.reflectiveCurveToRelative(3.58f, -8.0f, 8.0f, -8.0f);
                    pathBuilder.reflectiveCurveToRelative(8.0f, 3.58f, 8.0f, 8.0f);
                    pathBuilder.reflectiveCurveToRelative(-3.58f, 8.0f, -8.0f, 8.0f);
                    pathBuilder.close();
                    builder.m514addPathoIyEayM(pathBuilder._nodes, 0, "", solidColor, 1.0f, null, 1.0f, 1.0f, 0, 2, 1.0f, 0.0f, 1.0f, 0.0f);
                    imageVectorBuild = builder.build();
                    ErrorOutlineKt._errorOutline = imageVectorBuild;
                }
                ImageVector imageVector = imageVectorBuild;
                Modifier modifierM139size3ABfNKs = SizeKt.m139size3ABfNKs(Modifier.Companion, Dp.m739constructorimpl(20));
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart("androidx.compose.material3.MaterialTheme.<get-colorScheme> (MaterialTheme.kt:122)");
                }
                ColorScheme colorScheme = (ColorScheme) composerStartRestartGroup.consume(ColorSchemeKt.LocalColorScheme);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                IconKt.m270Iconww6aTOc(imageVector, (String) null, modifierM139size3ABfNKs, colorScheme.error, composerStartRestartGroup, 432, 0);
            } else {
                composerStartRestartGroup.startReplaceGroup(788021407);
            }
            composerStartRestartGroup.endReplaceGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ShortcutCustomizerKt$$ExternalSyntheticLambda12 shortcutCustomizerKt$$ExternalSyntheticLambda12 = new ShortcutCustomizerKt$$ExternalSyntheticLambda12(1);
            shortcutCustomizerKt$$ExternalSyntheticLambda12.f$0 = z;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(shortcutCustomizerKt$$ExternalSyntheticLambda12);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x0144  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void ErrorMessageContainer(java.lang.String r22, androidx.compose.runtime.Composer r23, int r24) {
        /*
            Method dump skipped, instruction units count: 432
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyboard.shortcut.ui.composable.ShortcutCustomizerKt.ErrorMessageContainer(java.lang.String, androidx.compose.runtime.Composer, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x00b4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void OutlinedInputField(kotlin.jvm.functions.Function2 r101, kotlin.jvm.functions.Function2 r102, kotlin.jvm.functions.Function2 r103, boolean r104, androidx.compose.ui.Modifier r105, java.lang.String r106, androidx.compose.runtime.Composer r107, int r108) {
        /*
            Method dump skipped, instruction units count: 777
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyboard.shortcut.ui.composable.ShortcutCustomizerKt.OutlinedInputField(kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, boolean, androidx.compose.ui.Modifier, java.lang.String, androidx.compose.runtime.Composer, int):void");
    }

    public static final void PlusIconContainer(Composer composer, int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(228065582);
        if (composerStartRestartGroup.shouldExecute(i != 0, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.keyboard.shortcut.ui.composable.PlusIconContainer (ShortcutCustomizer.kt:487)");
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("androidx.compose.material3.MaterialTheme.<get-colorScheme> (MaterialTheme.kt:122)");
            }
            ColorScheme colorScheme = (ColorScheme) composerStartRestartGroup.consume(ColorSchemeKt.LocalColorScheme);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            long j = colorScheme.onSurface;
            ImageVector add = AddKt.getAdd();
            String strStringResource = StringResources_androidKt.stringResource(composerStartRestartGroup, R.string.shortcut_helper_content_description_plus_icon);
            Modifier modifierM139size3ABfNKs = SizeKt.m139size3ABfNKs(PaddingKt.m126paddingVpY3zN4$default(Modifier.Companion, 0.0f, Dp.m739constructorimpl(12), 1, null), Dp.m739constructorimpl(24));
            Alignment.Companion.getClass();
            IconKt.m270Iconww6aTOc(add, strStringResource, SizeKt.wrapContentSize$default(modifierM139size3ABfNKs, Alignment.Companion.Center, false, 2, null), j, composerStartRestartGroup, 384, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ShortcutCustomizerKt$$ExternalSyntheticLambda22 shortcutCustomizerKt$$ExternalSyntheticLambda22 = new ShortcutCustomizerKt$$ExternalSyntheticLambda22(0);
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(shortcutCustomizerKt$$ExternalSyntheticLambda22);
        }
    }

    public static final void PressKeyPrompt(Composer composer, int i) {
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-2922020);
        if (composerStartRestartGroup.shouldExecute(i != 0, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.keyboard.shortcut.ui.composable.PressKeyPrompt (ShortcutCustomizer.kt:381)");
            }
            String strStringResource = StringResources_androidKt.stringResource(composerStartRestartGroup, R.string.shortcut_helper_add_shortcut_dialog_placeholder);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("androidx.compose.material3.MaterialTheme.<get-typography> (MaterialTheme.kt:130)");
            }
            Typography typography = (Typography) composerStartRestartGroup.consume(TypographyKt.LocalTypography);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            TextStyle textStyle = typography.titleSmall;
            long sp = TextUnitKt.getSp(16);
            long sp2 = TextUnitKt.getSp(24);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("androidx.compose.material3.MaterialTheme.<get-colorScheme> (MaterialTheme.kt:122)");
            }
            ColorScheme colorScheme = (ColorScheme) composerStartRestartGroup.consume(ColorSchemeKt.LocalColorScheme);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            composer2 = composerStartRestartGroup;
            TextKt.m310TextNvy7gAk(strStringResource, null, colorScheme.onSurfaceVariant, sp, null, 0L, null, sp2, 0, false, 0, 0, textStyle, composer2, 24576, 48, 129002);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ShortcutCustomizerKt$$ExternalSyntheticLambda22 shortcutCustomizerKt$$ExternalSyntheticLambda22 = new ShortcutCustomizerKt$$ExternalSyntheticLambda22(2);
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(shortcutCustomizerKt$$ExternalSyntheticLambda22);
        }
    }

    public static final void PressedKeysTextContainer(List list, Composer composer, int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(-210540932);
        int i2 = i | (composerStartRestartGroup.changedInstance(list) ? 4 : 2);
        if (composerStartRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.keyboard.shortcut.ui.composable.PressedKeysTextContainer (ShortcutCustomizer.kt:336)");
            }
            Modifier.Companion companion = Modifier.Companion;
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.Companion.getEmpty()) {
                objRememberedValue = new ShortcutCustomizerKt$$ExternalSyntheticLambda6(3);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            Modifier modifierSemantics = SemanticsModifierKt.semantics(companion, false, (Function1) objRememberedValue);
            Alignment.Companion.getClass();
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.Companion.CenterVertically, composerStartRestartGroup, 48);
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierSemantics);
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
            Function2 function2M = CrossfadeKt$Crossfade$5$1$$ExternalSyntheticOutline0.m(companion2, composerM326constructorimpl, measurePolicyRowMeasurePolicy, composerM326constructorimpl, currentCompositionLocalMap);
            if (composerM326constructorimpl.getInserting() || !Intrinsics.areEqual(composerM326constructorimpl.rememberedValue(), Integer.valueOf(iHashCode))) {
                AnimatedContentKt$$ExternalSyntheticOutline0.m(iHashCode, composerM326constructorimpl, iHashCode, function2M);
            }
            AnimatedContentKt$$ExternalSyntheticOutline0.m(companion2, composerM326constructorimpl, modifierMaterializeModifier, composerStartRestartGroup, 957266061);
            int i3 = 0;
            for (Object obj : list) {
                int i4 = i3 + 1;
                if (i3 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                    throw null;
                }
                ShortcutKey shortcutKey = (ShortcutKey) obj;
                if (i3 > 0) {
                    composerStartRestartGroup.startReplaceGroup(-1961577598);
                    ShortcutKeySeparator(composerStartRestartGroup, 0);
                } else {
                    composerStartRestartGroup.startReplaceGroup(-1974541736);
                }
                composerStartRestartGroup.endReplaceGroup();
                if (shortcutKey instanceof ShortcutKey.Text) {
                    composerStartRestartGroup.startReplaceGroup(-1961482428);
                    ShortcutTextKey((ShortcutKey.Text) shortcutKey, composerStartRestartGroup, 0);
                    composerStartRestartGroup.endReplaceGroup();
                } else {
                    if (shortcutKey instanceof ShortcutKey.Icon) {
                        composerStartRestartGroup.startReplaceGroup(-1961396124);
                        ShortcutIconKey((ShortcutKey.Icon) shortcutKey, composerStartRestartGroup, 0);
                    } else {
                        composerStartRestartGroup.startReplaceGroup(-1974541736);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                }
                i3 = i4;
            }
            if (AnimatedContentKt$$ExternalSyntheticOutline0.m(composerStartRestartGroup)) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ShortcutCustomizerKt$$ExternalSyntheticLambda11 shortcutCustomizerKt$$ExternalSyntheticLambda11 = new ShortcutCustomizerKt$$ExternalSyntheticLambda11(1);
            shortcutCustomizerKt$$ExternalSyntheticLambda11.f$0 = list;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(shortcutCustomizerKt$$ExternalSyntheticLambda11);
        }
    }

    public static final void PromptShortcutModifier(Modifier modifier, ShortcutKey.Icon.ResIdIcon resIdIcon, Composer composer, int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(1394548862);
        int i2 = i | (composerStartRestartGroup.changed(resIdIcon) ? 32 : 16);
        if (composerStartRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.keyboard.shortcut.ui.composable.PromptShortcutModifier (ShortcutCustomizer.kt:436)");
            }
            Arrangement.SpacedAligned spacedAlignedM = ComposableSingletons$PinInputDisplayKt$$ExternalSyntheticOutline0.m(2, Arrangement.INSTANCE);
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
            ActionKeyContainer(resIdIcon, composerStartRestartGroup, (i2 >> 3) & 14);
            PlusIconContainer(composerStartRestartGroup, 0);
            composerStartRestartGroup.endNode();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ShortcutCustomizerKt$$ExternalSyntheticLambda14 shortcutCustomizerKt$$ExternalSyntheticLambda14 = new ShortcutCustomizerKt$$ExternalSyntheticLambda14();
            shortcutCustomizerKt$$ExternalSyntheticLambda14.f$0 = modifier;
            shortcutCustomizerKt$$ExternalSyntheticLambda14.f$1 = resIdIcon;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(shortcutCustomizerKt$$ExternalSyntheticLambda14);
        }
    }

    public static final void ResetShortcutDialog(Modifier modifier, Function0 function0, Function0 function02, Composer composer, int i) {
        int i2;
        Modifier modifier2;
        Function0 function03;
        Function0 function04;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1746108786);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(modifier) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function0) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function02) ? LineageHardwareManager.FEATURE_SUNLIGHT_ENHANCEMENT : 128;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 147) != 146, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.keyboard.shortcut.ui.composable.ResetShortcutDialog (ShortcutCustomizer.kt:169)");
            }
            modifier2 = modifier;
            function03 = function0;
            function04 = function02;
            ConfirmationDialog(modifier2, StringResources_androidKt.stringResource(composerStartRestartGroup, R.string.shortcut_customize_mode_reset_shortcut_dialog_title), StringResources_androidKt.stringResource(composerStartRestartGroup, R.string.shortcut_customize_mode_reset_shortcut_description), StringResources_androidKt.stringResource(composerStartRestartGroup, R.string.shortcut_helper_customize_dialog_reset_button_label), function04, function03, composerStartRestartGroup, (i2 & 14) | (57344 & (i2 << 6)) | ((i2 << 12) & 458752));
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            modifier2 = modifier;
            function03 = function0;
            function04 = function02;
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ShortcutCustomizerKt$$ExternalSyntheticLambda1 shortcutCustomizerKt$$ExternalSyntheticLambda1 = new ShortcutCustomizerKt$$ExternalSyntheticLambda1(1);
            shortcutCustomizerKt$$ExternalSyntheticLambda1.f$0 = modifier2;
            shortcutCustomizerKt$$ExternalSyntheticLambda1.f$1 = function03;
            shortcutCustomizerKt$$ExternalSyntheticLambda1.f$2 = function04;
            shortcutCustomizerKt$$ExternalSyntheticLambda1.f$3 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(shortcutCustomizerKt$$ExternalSyntheticLambda1);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:69:0x0132  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void SelectedKeyCombinationContainer(boolean r23, kotlin.jvm.functions.Function1 r24, java.util.List r25, java.lang.String r26, kotlin.jvm.functions.Function0 r27, kotlin.jvm.functions.Function0 r28, androidx.compose.runtime.Composer r29, int r30) {
        /*
            Method dump skipped, instruction units count: 459
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyboard.shortcut.ui.composable.ShortcutCustomizerKt.SelectedKeyCombinationContainer(boolean, kotlin.jvm.functions.Function1, java.util.List, java.lang.String, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, androidx.compose.runtime.Composer, int):void");
    }

    public static final void ShortcutCustomizationDialog(ShortcutCustomizationUiState shortcutCustomizationUiState, Modifier modifier, Function1 function1, Function0 function0, Function0 function02, Function0 function03, Function0 function04, Function0 function05, Composer composer, int i) {
        Composer composer2;
        Function0 function06;
        Composer composerStartRestartGroup = composer.startRestartGroup(-396663173);
        int i2 = i | (composerStartRestartGroup.changed(shortcutCustomizationUiState) ? 4 : 2) | (composerStartRestartGroup.changedInstance(function1) ? LineageHardwareManager.FEATURE_SUNLIGHT_ENHANCEMENT : 128) | (composerStartRestartGroup.changedInstance(function0) ? LineageHardwareManager.FEATURE_TOUCH_HOVERING : LineageHardwareManager.FEATURE_VIBRATOR) | (composerStartRestartGroup.changedInstance(function02) ? LineageHardwareManager.FEATURE_READING_ENHANCEMENT : LineageHardwareManager.FEATURE_DISPLAY_MODES) | (composerStartRestartGroup.changedInstance(function03) ? LineageHardwareManager.FEATURE_COLOR_BALANCE : 65536) | (composerStartRestartGroup.changedInstance(function04) ? 1048576 : LineageHardwareManager.FEATURE_TOUCHSCREEN_GESTURES) | (composerStartRestartGroup.changedInstance(function05) ? 8388608 : 4194304);
        if (composerStartRestartGroup.shouldExecute((4793491 & i2) != 4793490, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.keyboard.shortcut.ui.composable.ShortcutCustomizationDialog (ShortcutCustomizer.kt:85)");
            }
            if (shortcutCustomizationUiState instanceof ShortcutCustomizationUiState.AddShortcutDialog) {
                composerStartRestartGroup.startReplaceGroup(-1537088933);
                AddShortcutDialog(modifier, (ShortcutCustomizationUiState.AddShortcutDialog) shortcutCustomizationUiState, function1, function0, function02, function05, composerStartRestartGroup, (i2 & 896) | 6 | (i2 & 7168) | (57344 & i2) | ((i2 >> 6) & 458752));
                composer2 = composerStartRestartGroup;
                function06 = function05;
                composer2.endReplaceGroup();
            } else {
                composer2 = composerStartRestartGroup;
                function06 = function05;
                if (shortcutCustomizationUiState instanceof ShortcutCustomizationUiState.DeleteShortcutDialog) {
                    composer2.startReplaceGroup(-1536764146);
                    DeleteShortcutDialog(modifier, function0, function03, composer2, ((i2 >> 9) & 896) | 6 | ((i2 >> 6) & 112));
                    composer2.endReplaceGroup();
                } else if (shortcutCustomizationUiState instanceof ShortcutCustomizationUiState.ResetShortcutDialog) {
                    composer2.startReplaceGroup(-1536612432);
                    ResetShortcutDialog(modifier, function0, function04, composer2, ((i2 >> 12) & 896) | 6 | ((i2 >> 6) & 112));
                    composer2.endReplaceGroup();
                } else {
                    composer2.startReplaceGroup(-1536510876);
                    composer2.endReplaceGroup();
                }
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer2 = composerStartRestartGroup;
            function06 = function05;
            composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ShortcutCustomizerKt$$ExternalSyntheticLambda0 shortcutCustomizerKt$$ExternalSyntheticLambda0 = new ShortcutCustomizerKt$$ExternalSyntheticLambda0();
            shortcutCustomizerKt$$ExternalSyntheticLambda0.f$0 = shortcutCustomizationUiState;
            shortcutCustomizerKt$$ExternalSyntheticLambda0.f$1 = modifier;
            shortcutCustomizerKt$$ExternalSyntheticLambda0.f$2 = function1;
            shortcutCustomizerKt$$ExternalSyntheticLambda0.f$3 = function0;
            shortcutCustomizerKt$$ExternalSyntheticLambda0.f$4 = function02;
            shortcutCustomizerKt$$ExternalSyntheticLambda0.f$5 = function03;
            shortcutCustomizerKt$$ExternalSyntheticLambda0.f$6 = function04;
            shortcutCustomizerKt$$ExternalSyntheticLambda0.f$7 = function06;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(shortcutCustomizerKt$$ExternalSyntheticLambda0);
        }
    }

    public static final void ShortcutIconKey(ShortcutKey.Icon icon, Composer composer, int i) {
        Painter painterRememberDrawablePainter;
        Composer composerStartRestartGroup = composer.startRestartGroup(593238823);
        int i2 = (composerStartRestartGroup.changed(icon) ? 4 : 2) | i;
        if (composerStartRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.keyboard.shortcut.ui.composable.ShortcutIconKey (ShortcutCustomizer.kt:367)");
            }
            if (icon instanceof ShortcutKey.Icon.ResIdIcon) {
                composerStartRestartGroup.startReplaceGroup(-1128136087);
                painterRememberDrawablePainter = PainterResources_androidKt.painterResource(((ShortcutKey.Icon.ResIdIcon) icon).drawableResId, composerStartRestartGroup, 0);
                composerStartRestartGroup.endReplaceGroup();
            } else {
                if (!(icon instanceof ShortcutKey.Icon.DrawableIcon)) {
                    throw TextFieldImplKt$$ExternalSyntheticOutline0.m(composerStartRestartGroup, -1128137894);
                }
                composerStartRestartGroup.startReplaceGroup(-1128133289);
                painterRememberDrawablePainter = DrawablePainterKt.rememberDrawablePainter(((ShortcutKey.Icon.DrawableIcon) icon).drawable, composerStartRestartGroup);
                composerStartRestartGroup.endReplaceGroup();
            }
            Painter painter = painterRememberDrawablePainter;
            Modifier modifierM131height3ABfNKs = SizeKt.m131height3ABfNKs(Modifier.Companion, Dp.m739constructorimpl(24));
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("androidx.compose.material3.MaterialTheme.<get-colorScheme> (MaterialTheme.kt:122)");
            }
            ColorScheme colorScheme = (ColorScheme) composerStartRestartGroup.consume(ColorSchemeKt.LocalColorScheme);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            IconKt.m269Iconww6aTOc(painter, (String) null, modifierM131height3ABfNKs, colorScheme.onSurfaceVariant, composerStartRestartGroup, 432, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ShortcutCustomizerKt$$ExternalSyntheticLambda5 shortcutCustomizerKt$$ExternalSyntheticLambda5 = new ShortcutCustomizerKt$$ExternalSyntheticLambda5(2);
            shortcutCustomizerKt$$ExternalSyntheticLambda5.f$0 = icon;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(shortcutCustomizerKt$$ExternalSyntheticLambda5);
        }
    }

    public static final void ShortcutKeySeparator(Composer composer, int i) {
        Composer composer2;
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(878409576);
        if (composerStartRestartGroup.shouldExecute(i != 0, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.keyboard.shortcut.ui.composable.ShortcutKeySeparator (ShortcutCustomizer.kt:356)");
            }
            String strStringResource = StringResources_androidKt.stringResource(composerStartRestartGroup, R.string.shortcut_helper_plus_symbol);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("androidx.compose.material3.MaterialTheme.<get-typography> (MaterialTheme.kt:130)");
            }
            Typography typography = (Typography) composerStartRestartGroup.consume(TypographyKt.LocalTypography);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            TextStyle textStyle = typography.bodyLargeEmphasized;
            long sp = TextUnitKt.getSp(16);
            long sp2 = TextUnitKt.getSp(24);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("androidx.compose.material3.MaterialTheme.<get-colorScheme> (MaterialTheme.kt:122)");
            }
            ColorScheme colorScheme = (ColorScheme) composerStartRestartGroup.consume(ColorSchemeKt.LocalColorScheme);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            composer2 = composerStartRestartGroup;
            i2 = 1;
            TextKt.m310TextNvy7gAk(strStringResource, null, colorScheme.onSurfaceVariant, sp, null, 0L, null, sp2, 0, false, 0, 0, textStyle, composer2, 24576, 48, 129002);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer2 = composerStartRestartGroup;
            i2 = 1;
            composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ShortcutCustomizerKt$$ExternalSyntheticLambda22 shortcutCustomizerKt$$ExternalSyntheticLambda22 = new ShortcutCustomizerKt$$ExternalSyntheticLambda22(i2);
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(shortcutCustomizerKt$$ExternalSyntheticLambda22);
        }
    }

    public static final void ShortcutTextKey(ShortcutKey.Text text, Composer composer, int i) {
        Composer composer2;
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(1265083071);
        int i3 = i | (composerStartRestartGroup.changed(text) ? 4 : 2);
        if (composerStartRestartGroup.shouldExecute((i3 & 3) != 2, i3 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.keyboard.shortcut.ui.composable.ShortcutTextKey (ShortcutCustomizer.kt:393)");
            }
            String str = text.value;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("androidx.compose.material3.MaterialTheme.<get-typography> (MaterialTheme.kt:130)");
            }
            Typography typography = (Typography) composerStartRestartGroup.consume(TypographyKt.LocalTypography);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            TextStyle textStyle = typography.bodyLargeEmphasized;
            long sp = TextUnitKt.getSp(16);
            long sp2 = TextUnitKt.getSp(24);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("androidx.compose.material3.MaterialTheme.<get-colorScheme> (MaterialTheme.kt:122)");
            }
            ColorScheme colorScheme = (ColorScheme) composerStartRestartGroup.consume(ColorSchemeKt.LocalColorScheme);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            composer2 = composerStartRestartGroup;
            i2 = 1;
            TextKt.m310TextNvy7gAk(str, null, colorScheme.onSurfaceVariant, sp, null, 0L, null, sp2, 0, false, 0, 0, textStyle, composer2, 24576, 48, 129002);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer2 = composerStartRestartGroup;
            i2 = 1;
            composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ShortcutCustomizerKt$$ExternalSyntheticLambda5 shortcutCustomizerKt$$ExternalSyntheticLambda5 = new ShortcutCustomizerKt$$ExternalSyntheticLambda5(i2);
            shortcutCustomizerKt$$ExternalSyntheticLambda5.f$0 = text;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(shortcutCustomizerKt$$ExternalSyntheticLambda5);
        }
    }

    public static final void Title(String str, Composer composer, int i) {
        int i2;
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(1510501607);
        if ((i & 6) == 0) {
            i2 = i | (composerStartRestartGroup.changed(str) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.keyboard.shortcut.ui.composable.Title (ShortcutCustomizer.kt:404)");
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("androidx.compose.material3.MaterialTheme.<get-typography> (MaterialTheme.kt:130)");
            }
            Typography typography = (Typography) composerStartRestartGroup.consume(TypographyKt.LocalTypography);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            TextStyle textStyle = typography.headlineSmall;
            long sp = TextUnitKt.getSp(24);
            Modifier modifierM144width3ABfNKs = SizeKt.m144width3ABfNKs(PaddingKt.m126paddingVpY3zN4$default(Modifier.Companion, Dp.m739constructorimpl(24), 0.0f, 2, null), Dp.m739constructorimpl(316));
            Alignment.Companion.getClass();
            Modifier modifierWrapContentSize$default = SizeKt.wrapContentSize$default(modifierM144width3ABfNKs, Alignment.Companion.Center, false, 2, null);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("androidx.compose.material3.MaterialTheme.<get-colorScheme> (MaterialTheme.kt:122)");
            }
            ColorScheme colorScheme = (ColorScheme) composerStartRestartGroup.consume(ColorSchemeKt.LocalColorScheme);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            composer2 = composerStartRestartGroup;
            TextKt.m310TextNvy7gAk(str, modifierWrapContentSize$default, colorScheme.onSurface, sp, FontWeight.W400, 0L, TextAlign.m712boximpl(3), TextUnitKt.getSp(32), 0, false, 0, 0, textStyle, composer2, (i2 & 14) | 1597488, 48, 127912);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ShortcutCustomizerKt$$ExternalSyntheticLambda8 shortcutCustomizerKt$$ExternalSyntheticLambda8 = new ShortcutCustomizerKt$$ExternalSyntheticLambda8(1);
            shortcutCustomizerKt$$ExternalSyntheticLambda8.f$0 = str;
            shortcutCustomizerKt$$ExternalSyntheticLambda8.f$1 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(shortcutCustomizerKt$$ExternalSyntheticLambda8);
        }
    }
}
