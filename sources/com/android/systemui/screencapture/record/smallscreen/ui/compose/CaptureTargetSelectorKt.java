package com.android.systemui.screencapture.record.smallscreen.ui.compose;

import androidx.compose.animation.AnimatedContentKt$$ExternalSyntheticOutline0;
import androidx.compose.animation.CrossfadeKt$Crossfade$5$1$$ExternalSyntheticOutline0;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.BorderStrokeKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.PaddingValuesImpl;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.AndroidMenu_androidKt;
import androidx.compose.material3.ButtonColors;
import androidx.compose.material3.ButtonDefaults;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.ColorScheme;
import androidx.compose.material3.ColorSchemeKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.MenuDefaults;
import androidx.compose.material3.MenuItemColors;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.unit.Dp;
import com.android.compose.modifiers.PaddingKt;
import com.android.systemui.screencapture.common.ui.viewmodel.DrawableLoaderViewModel;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import lineageos.hardware.LineageHardwareManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class CaptureTargetSelectorKt {
    public static final void CaptureTargetSelector(List list, int i, Function1 function1, DrawableLoaderViewModel drawableLoaderViewModel, Modifier modifier, Function3 function3, Function3 function32, Composer composer, int i2) {
        Function1 function12;
        Composer composer2;
        Object obj;
        Function3 function33 = function32;
        Composer composerStartRestartGroup = composer.startRestartGroup(1112799185);
        int i3 = i2 | (composerStartRestartGroup.changedInstance(list) ? 4 : 2) | (composerStartRestartGroup.changed(i) ? 32 : 16) | (composerStartRestartGroup.changedInstance(function1) ? LineageHardwareManager.FEATURE_SUNLIGHT_ENHANCEMENT : 128) | (composerStartRestartGroup.changed(drawableLoaderViewModel) ? LineageHardwareManager.FEATURE_TOUCH_HOVERING : LineageHardwareManager.FEATURE_VIBRATOR) | (composerStartRestartGroup.changedInstance(function3) ? LineageHardwareManager.FEATURE_COLOR_BALANCE : 65536) | (composerStartRestartGroup.changedInstance(function33) ? 1048576 : LineageHardwareManager.FEATURE_TOUCHSCREEN_GESTURES);
        if (composerStartRestartGroup.shouldExecute((599187 & i3) != 599186, i3 & 1)) {
            composerStartRestartGroup.startDefaults();
            if ((i2 & 1) != 0 && !composerStartRestartGroup.getDefaultsInvalid()) {
                composerStartRestartGroup.skipToGroupEnd();
            }
            composerStartRestartGroup.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.screencapture.record.smallscreen.ui.compose.CaptureTargetSelector (CaptureTargetSelector.kt:60)");
            }
            float fM739constructorimpl = Dp.m739constructorimpl(56);
            float fM739constructorimpl2 = Dp.m739constructorimpl(272);
            RoundedCornerShape roundedCornerShapeM181RoundedCornerShape0680j_4 = RoundedCornerShapeKt.m181RoundedCornerShape0680j_4(Dp.m739constructorimpl(fM739constructorimpl / 2));
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            Composer.Companion companion = Composer.Companion;
            if (objRememberedValue == companion.getEmpty()) {
                objRememberedValue = SnapshotStateKt.mutableStateOf$default(Boolean.FALSE);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            MutableState mutableState = (MutableState) objRememberedValue;
            Modifier modifierM144width3ABfNKs = SizeKt.m144width3ABfNKs(modifier, fM739constructorimpl2);
            Alignment.Companion.getClass();
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.TopStart, false);
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM144width3ABfNKs);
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
            Function2 function2M = CrossfadeKt$Crossfade$5$1$$ExternalSyntheticOutline0.m(companion2, composerM326constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, composerM326constructorimpl, currentCompositionLocalMap);
            if (composerM326constructorimpl.getInserting() || !Intrinsics.areEqual(composerM326constructorimpl.rememberedValue(), Integer.valueOf(iHashCode))) {
                AnimatedContentKt$$ExternalSyntheticOutline0.m(iHashCode, composerM326constructorimpl, iHashCode, function2M);
            }
            Updater.m327setimpl(composerM326constructorimpl, modifierMaterializeModifier, companion2.getSetModifier());
            float f = 1;
            BorderStroke borderStrokeM37BorderStrokecXLIe8U = BorderStrokeKt.m37BorderStrokecXLIe8U(Dp.m739constructorimpl(f), MaterialTheme.getColorScheme(composerStartRestartGroup).outline);
            float f2 = ButtonDefaults.SmallStartPadding;
            ButtonColors buttonColorsM252textButtonColorsro_MJ88 = ButtonDefaults.m252textButtonColorsro_MJ88(0L, MaterialTheme.getColorScheme(composerStartRestartGroup).onSurface, composerStartRestartGroup, 13);
            float fM739constructorimpl3 = Dp.m739constructorimpl(16);
            PaddingValuesImpl paddingValuesImpl = new PaddingValuesImpl(fM739constructorimpl3, fM739constructorimpl3, fM739constructorimpl3, fM739constructorimpl3);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == companion.getEmpty()) {
                CaptureTargetSelectorKt$$ExternalSyntheticLambda0 captureTargetSelectorKt$$ExternalSyntheticLambda0 = new CaptureTargetSelectorKt$$ExternalSyntheticLambda0(0);
                captureTargetSelectorKt$$ExternalSyntheticLambda0.f$0 = mutableState;
                VarHandle.storeStoreFence();
                composerStartRestartGroup.updateRememberedValue(captureTargetSelectorKt$$ExternalSyntheticLambda0);
                obj = captureTargetSelectorKt$$ExternalSyntheticLambda0;
            } else {
                obj = objRememberedValue2;
            }
            CaptureTargetSelectorKt$$ExternalSyntheticLambda1 captureTargetSelectorKt$$ExternalSyntheticLambda1 = new CaptureTargetSelectorKt$$ExternalSyntheticLambda1();
            captureTargetSelectorKt$$ExternalSyntheticLambda1.f$0 = list;
            captureTargetSelectorKt$$ExternalSyntheticLambda1.f$1 = function3;
            captureTargetSelectorKt$$ExternalSyntheticLambda1.f$2 = i;
            captureTargetSelectorKt$$ExternalSyntheticLambda1.f$3 = drawableLoaderViewModel;
            VarHandle.storeStoreFence();
            ButtonKt.TextButton((Function0) obj, null, false, roundedCornerShapeM181RoundedCornerShape0680j_4, buttonColorsM252textButtonColorsro_MJ88, borderStrokeM37BorderStrokecXLIe8U, paddingValuesImpl, ComposableLambdaKt.rememberComposableLambda(920760148, true, captureTargetSelectorKt$$ExternalSyntheticLambda1, composerStartRestartGroup, 54), composerStartRestartGroup, 817889286, 294);
            boolean zBooleanValue = ((Boolean) mutableState.getValue()).booleanValue();
            long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(Dp.m739constructorimpl(Dp.m739constructorimpl(-fM739constructorimpl) - Dp.m739constructorimpl(f)))) & 4294967295L) | (((long) Float.floatToRawIntBits(Dp.m739constructorimpl(0))) << 32);
            long j = MaterialTheme.getColorScheme(composerStartRestartGroup).surfaceContainerHigh;
            Modifier modifierM144width3ABfNKs2 = SizeKt.m144width3ABfNKs(Modifier.Companion, fM739constructorimpl2);
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue3 == companion.getEmpty()) {
                objRememberedValue3 = new CaptureTargetSelectorKt$$ExternalSyntheticLambda2();
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            Modifier modifierPadding$default$1 = PaddingKt.padding$default$1(modifierM144width3ABfNKs2, null, (Function1) objRememberedValue3, 1);
            Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            Object obj2 = objRememberedValue4;
            if (objRememberedValue4 == companion.getEmpty()) {
                CaptureTargetSelectorKt$$ExternalSyntheticLambda0 captureTargetSelectorKt$$ExternalSyntheticLambda02 = new CaptureTargetSelectorKt$$ExternalSyntheticLambda0(1);
                captureTargetSelectorKt$$ExternalSyntheticLambda02.f$0 = mutableState;
                VarHandle.storeStoreFence();
                composerStartRestartGroup.updateRememberedValue(captureTargetSelectorKt$$ExternalSyntheticLambda02);
                obj2 = captureTargetSelectorKt$$ExternalSyntheticLambda02;
            }
            CaptureTargetSelectorKt$$ExternalSyntheticLambda4 captureTargetSelectorKt$$ExternalSyntheticLambda4 = new CaptureTargetSelectorKt$$ExternalSyntheticLambda4();
            captureTargetSelectorKt$$ExternalSyntheticLambda4.f$0 = list;
            captureTargetSelectorKt$$ExternalSyntheticLambda4.f$1 = function3;
            captureTargetSelectorKt$$ExternalSyntheticLambda4.f$2 = i;
            captureTargetSelectorKt$$ExternalSyntheticLambda4.f$3 = function32;
            captureTargetSelectorKt$$ExternalSyntheticLambda4.f$4 = fM739constructorimpl;
            function12 = function1;
            captureTargetSelectorKt$$ExternalSyntheticLambda4.f$5 = function12;
            captureTargetSelectorKt$$ExternalSyntheticLambda4.f$6 = drawableLoaderViewModel;
            captureTargetSelectorKt$$ExternalSyntheticLambda4.f$7 = roundedCornerShapeM181RoundedCornerShape0680j_4;
            captureTargetSelectorKt$$ExternalSyntheticLambda4.f$8 = mutableState;
            VarHandle.storeStoreFence();
            function33 = function32;
            AndroidMenu_androidKt.m242DropdownMenuIlH_yew(zBooleanValue, (Function0) obj2, modifierPadding$default$1, jFloatToRawIntBits, null, null, roundedCornerShapeM181RoundedCornerShape0680j_4, j, 0.0f, 0.0f, ComposableLambdaKt.rememberComposableLambda(-454808132, true, captureTargetSelectorKt$$ExternalSyntheticLambda4, composerStartRestartGroup, 54), composerStartRestartGroup, 3120, 1840);
            Composer composer3 = composerStartRestartGroup;
            composer3.endNode();
            composer2 = composer3;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
                composer2 = composer3;
            }
        } else {
            function12 = function1;
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            CaptureTargetSelectorKt$$ExternalSyntheticLambda5 captureTargetSelectorKt$$ExternalSyntheticLambda5 = new CaptureTargetSelectorKt$$ExternalSyntheticLambda5();
            captureTargetSelectorKt$$ExternalSyntheticLambda5.f$0 = list;
            captureTargetSelectorKt$$ExternalSyntheticLambda5.f$1 = i;
            captureTargetSelectorKt$$ExternalSyntheticLambda5.f$2 = function12;
            captureTargetSelectorKt$$ExternalSyntheticLambda5.f$3 = drawableLoaderViewModel;
            captureTargetSelectorKt$$ExternalSyntheticLambda5.f$4 = modifier;
            captureTargetSelectorKt$$ExternalSyntheticLambda5.f$5 = function3;
            captureTargetSelectorKt$$ExternalSyntheticLambda5.f$6 = function33;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(captureTargetSelectorKt$$ExternalSyntheticLambda5);
        }
    }

    public static final void Item(String str, boolean z, boolean z2, Function0 function0, DrawableLoaderViewModel drawableLoaderViewModel, Shape shape, Modifier modifier, Composer composer, int i) {
        long j;
        int i2;
        ComposableLambda composableLambdaRememberComposableLambda;
        Composer composer2;
        long j2;
        Composer composerStartRestartGroup = composer.startRestartGroup(1162206382);
        int i3 = i | (composerStartRestartGroup.changed(str) ? 4 : 2) | (composerStartRestartGroup.changed(z) ? 32 : 16) | (composerStartRestartGroup.changed(z2) ? LineageHardwareManager.FEATURE_SUNLIGHT_ENHANCEMENT : 128) | (composerStartRestartGroup.changedInstance(function0) ? LineageHardwareManager.FEATURE_TOUCH_HOVERING : LineageHardwareManager.FEATURE_VIBRATOR) | (composerStartRestartGroup.changed(drawableLoaderViewModel) ? LineageHardwareManager.FEATURE_READING_ENHANCEMENT : LineageHardwareManager.FEATURE_DISPLAY_MODES) | (composerStartRestartGroup.changed(shape) ? LineageHardwareManager.FEATURE_COLOR_BALANCE : 65536);
        int i4 = 0;
        if (composerStartRestartGroup.shouldExecute((599187 & i3) != 599186, i3 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.screencapture.record.smallscreen.ui.compose.Item (CaptureTargetSelector.kt:131)");
            }
            long j3 = MaterialTheme.getColorScheme(composerStartRestartGroup).secondaryContainer;
            if (z) {
                composerStartRestartGroup.startReplaceGroup(1559295193);
                j = MaterialTheme.getColorScheme(composerStartRestartGroup).onSurface;
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(1559360014);
                j = MaterialTheme.getColorScheme(composerStartRestartGroup).onSecondaryContainer;
                composerStartRestartGroup.endReplaceGroup();
            }
            if (z) {
                composerStartRestartGroup.startReplaceGroup(1559798509);
                CaptureTargetSelectorKt$$ExternalSyntheticLambda7 captureTargetSelectorKt$$ExternalSyntheticLambda7 = new CaptureTargetSelectorKt$$ExternalSyntheticLambda7(i4);
                captureTargetSelectorKt$$ExternalSyntheticLambda7.f$0 = drawableLoaderViewModel;
                VarHandle.storeStoreFence();
                i2 = i3;
                composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(1009276176, true, captureTargetSelectorKt$$ExternalSyntheticLambda7, composerStartRestartGroup, 54);
                composerStartRestartGroup.endReplaceGroup();
            } else {
                i2 = i3;
                composerStartRestartGroup.startReplaceGroup(1560181328);
                composerStartRestartGroup.endReplaceGroup();
                composableLambdaRememberComposableLambda = null;
            }
            float f = MenuDefaults.TonalElevation;
            long j4 = Color.Unspecified;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("androidx.compose.material3.MenuDefaults.itemColors (Menu.kt:224)");
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("androidx.compose.material3.MaterialTheme.<get-colorScheme> (MaterialTheme.kt:122)");
            }
            ColorScheme colorScheme = (ColorScheme) composerStartRestartGroup.consume(ColorSchemeKt.LocalColorScheme);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            MenuItemColors defaultMenuItemColors$material3 = MenuDefaults.getDefaultMenuItemColors$material3(colorScheme);
            if (j != 16) {
                composer2 = composerStartRestartGroup;
                j2 = j;
            } else {
                composer2 = composerStartRestartGroup;
                j2 = defaultMenuItemColors$material3.textColor;
            }
            long j5 = j != 16 ? j : defaultMenuItemColors$material3.leadingIconColor;
            if (j == 16) {
                j = defaultMenuItemColors$material3.trailingIconColor;
            }
            MenuItemColors menuItemColors = new MenuItemColors(j2, j5, j, j4 != 16 ? j4 : defaultMenuItemColors$material3.disabledTextColor, j4 != 16 ? j4 : defaultMenuItemColors$material3.disabledLeadingIconColor, j4 != 16 ? j4 : defaultMenuItemColors$material3.disabledTrailingIconColor);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            Modifier modifierClip = ClipKt.clip(modifier, shape);
            if (z) {
                modifierClip = modifierClip.then(BackgroundKt.m32backgroundbw27NRU(Modifier.Companion, j3, shape));
            }
            Modifier modifier2 = modifierClip;
            CaptureTargetSelectorKt$$ExternalSyntheticLambda7 captureTargetSelectorKt$$ExternalSyntheticLambda72 = new CaptureTargetSelectorKt$$ExternalSyntheticLambda7(1);
            captureTargetSelectorKt$$ExternalSyntheticLambda72.f$0 = str;
            VarHandle.storeStoreFence();
            composerStartRestartGroup = composer2;
            AndroidMenu_androidKt.DropdownMenuItem(ComposableLambdaKt.rememberComposableLambda(-1020321058, true, captureTargetSelectorKt$$ExternalSyntheticLambda72, composerStartRestartGroup, 54), function0, modifier2, null, composableLambdaRememberComposableLambda, z2, menuItemColors, null, composerStartRestartGroup, ((i2 >> 6) & 112) | 6 | ((i2 << 9) & 458752), 392);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            CaptureTargetSelectorKt$$ExternalSyntheticLambda9 captureTargetSelectorKt$$ExternalSyntheticLambda9 = new CaptureTargetSelectorKt$$ExternalSyntheticLambda9();
            captureTargetSelectorKt$$ExternalSyntheticLambda9.f$0 = str;
            captureTargetSelectorKt$$ExternalSyntheticLambda9.f$1 = z;
            captureTargetSelectorKt$$ExternalSyntheticLambda9.f$2 = z2;
            captureTargetSelectorKt$$ExternalSyntheticLambda9.f$3 = function0;
            captureTargetSelectorKt$$ExternalSyntheticLambda9.f$4 = drawableLoaderViewModel;
            captureTargetSelectorKt$$ExternalSyntheticLambda9.f$5 = shape;
            captureTargetSelectorKt$$ExternalSyntheticLambda9.f$6 = modifier;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(captureTargetSelectorKt$$ExternalSyntheticLambda9);
        }
    }
}
