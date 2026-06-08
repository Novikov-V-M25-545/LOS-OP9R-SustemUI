package com.android.systemui.keyboard.shortcut.ui.composable;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import androidx.compose.animation.AnimatedContentKt$$ExternalSyntheticOutline0;
import androidx.compose.animation.CrossfadeKt$Crossfade$5$1$$ExternalSyntheticOutline0;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderStrokeKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.FixedDpInsets;
import androidx.compose.foundation.layout.FlowLayoutKt;
import androidx.compose.foundation.layout.FlowRowScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.layout.WindowInsetsKt;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.icons.filled.AddKt;
import androidx.compose.material.icons.filled.DeleteOutlineKt;
import androidx.compose.material.icons.filled.RefreshKt;
import androidx.compose.material.icons.filled.TuneKt;
import androidx.compose.material3.AppBarKt;
import androidx.compose.material3.ColorScheme;
import androidx.compose.material3.ColorSchemeKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.TextKt;
import androidx.compose.material3.TopAppBarColors;
import androidx.compose.material3.TopAppBarDefaults;
import androidx.compose.material3.Typography;
import androidx.compose.material3.TypographyKt;
import androidx.compose.material3.internal.TextFieldImplKt$$ExternalSyntheticOutline0;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.StaticProvidableCompositionLocal;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.graphics.vector.PathBuilder;
import androidx.compose.ui.graphics.vector.VectorKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.res.PainterResources_androidKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.SpanStyle;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontSynthesis;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.text.style.BaselineShift;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextGeometricTransform;
import androidx.compose.ui.unit.Dp;
import com.android.compose.ui.graphics.painter.DrawablePainter;
import com.android.compose.ui.graphics.painter.DrawablePainterKt;
import com.android.systemui.bouncer.ui.composable.ComposableSingletons$PinInputDisplayKt$$ExternalSyntheticOutline0;
import com.android.systemui.keyboard.shortcut.shared.model.Shortcut;
import com.android.systemui.keyboard.shortcut.shared.model.ShortcutCommand;
import com.android.systemui.keyboard.shortcut.shared.model.ShortcutIcon;
import com.android.systemui.keyboard.shortcut.shared.model.ShortcutKey;
import com.android.systemui.keyboard.shortcut.ui.model.IconSource;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Locale;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import lineageos.hardware.LineageHardwareManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class ShortcutHelperSharedComponentsKt {
    public static final void AddShortcutButton(Function0 function0, Composer composer, int i) {
        Function0 function02 = function0;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1306118591);
        int i2 = i | (composerStartRestartGroup.changedInstance(function02) ? 4 : 2);
        if (composerStartRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.keyboard.shortcut.ui.composable.AddShortcutButton (ShortcutHelperSharedComponents.kt:143)");
            }
            Modifier modifierM139size3ABfNKs = SizeKt.m139size3ABfNKs(Modifier.Companion, Dp.m739constructorimpl(32));
            long j = Color.Transparent;
            IconSource iconSource = new IconSource(AddKt.getAdd(), null, 2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("androidx.compose.material3.MaterialTheme.<get-colorScheme> (MaterialTheme.kt:122)");
            }
            StaticProvidableCompositionLocal staticProvidableCompositionLocal = ColorSchemeKt.LocalColorScheme;
            ColorScheme colorScheme = (ColorScheme) composerStartRestartGroup.consume(staticProvidableCompositionLocal);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            long j2 = colorScheme.primary;
            float f = 0;
            float fM739constructorimpl = Dp.m739constructorimpl(f);
            float fM739constructorimpl2 = Dp.m739constructorimpl(f);
            String strStringResource = StringResources_androidKt.stringResource(composerStartRestartGroup, R.string.shortcut_helper_add_shortcut_button_label);
            RoundedCornerShape roundedCornerShape = RoundedCornerShapeKt.CircleShape;
            float fM739constructorimpl3 = Dp.m739constructorimpl(1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("androidx.compose.material3.MaterialTheme.<get-colorScheme> (MaterialTheme.kt:122)");
            }
            ColorScheme colorScheme2 = (ColorScheme) composerStartRestartGroup.consume(staticProvidableCompositionLocal);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            function02 = function0;
            SurfacesKt.m2305ShortcutHelperButton01TuoB8(function02, j2, j, modifierM139size3ABfNKs, roundedCornerShape, iconSource, null, fM739constructorimpl2, fM739constructorimpl, false, BorderStrokeKt.m37BorderStrokecXLIe8U(fM739constructorimpl3, colorScheme2.outline), strStringResource, composerStartRestartGroup, (i2 & 14) | 113249664, 576);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ShortcutHelperSharedComponentsKt$$ExternalSyntheticLambda21 shortcutHelperSharedComponentsKt$$ExternalSyntheticLambda21 = new ShortcutHelperSharedComponentsKt$$ExternalSyntheticLambda21(1);
            shortcutHelperSharedComponentsKt$$ExternalSyntheticLambda21.f$0 = function02;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(shortcutHelperSharedComponentsKt$$ExternalSyntheticLambda21);
        }
    }

    public static final void CustomizeButton(Function0 function0, Composer composer, int i) {
        int i2;
        DrawablePainter drawablePainter;
        int i3;
        Composer composerStartRestartGroup = composer.startRestartGroup(1828262661);
        if ((i & 6) == 0) {
            i2 = i | (composerStartRestartGroup.changedInstance(function0) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.keyboard.shortcut.ui.composable.CustomizeButton (ShortcutHelperSharedComponents.kt:131)");
            }
            Modifier modifierM133heightInVpY3zN4$default = SizeKt.m133heightInVpY3zN4$default(Modifier.Companion, Dp.m739constructorimpl(40), 0.0f, 2, null);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("androidx.compose.material3.MaterialTheme.<get-colorScheme> (MaterialTheme.kt:122)");
            }
            StaticProvidableCompositionLocal staticProvidableCompositionLocal = ColorSchemeKt.LocalColorScheme;
            ColorScheme colorScheme = (ColorScheme) composerStartRestartGroup.consume(staticProvidableCompositionLocal);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            long j = colorScheme.secondaryContainer;
            ImageVector imageVectorBuild = TuneKt._tune;
            if (imageVectorBuild != null) {
                i3 = 2;
                drawablePainter = null;
            } else {
                ImageVector.Builder builder = new ImageVector.Builder("Filled.Tune", Dp.m739constructorimpl(24.0f), Dp.m739constructorimpl(24.0f), 24.0f, 24.0f, 0L, 0, false, 96);
                EmptyList emptyList = VectorKt.EmptyPath;
                SolidColor solidColor = new SolidColor(Color.Black);
                PathBuilder pathBuilder = new PathBuilder();
                pathBuilder.moveTo(3.0f, 17.0f);
                pathBuilder.verticalLineToRelative(2.0f);
                pathBuilder.horizontalLineToRelative(6.0f);
                pathBuilder.verticalLineToRelative(-2.0f);
                pathBuilder.lineTo(3.0f, 17.0f);
                pathBuilder.close();
                pathBuilder.moveTo(3.0f, 5.0f);
                pathBuilder.verticalLineToRelative(2.0f);
                pathBuilder.horizontalLineToRelative(10.0f);
                pathBuilder.lineTo(13.0f, 5.0f);
                pathBuilder.lineTo(3.0f, 5.0f);
                pathBuilder.close();
                pathBuilder.moveTo(13.0f, 21.0f);
                pathBuilder.verticalLineToRelative(-2.0f);
                pathBuilder.horizontalLineToRelative(8.0f);
                pathBuilder.verticalLineToRelative(-2.0f);
                pathBuilder.horizontalLineToRelative(-8.0f);
                pathBuilder.verticalLineToRelative(-2.0f);
                pathBuilder.horizontalLineToRelative(-2.0f);
                pathBuilder.verticalLineToRelative(6.0f);
                pathBuilder.horizontalLineToRelative(2.0f);
                pathBuilder.close();
                pathBuilder.moveTo(7.0f, 9.0f);
                pathBuilder.verticalLineToRelative(2.0f);
                pathBuilder.lineTo(3.0f, 11.0f);
                pathBuilder.verticalLineToRelative(2.0f);
                pathBuilder.horizontalLineToRelative(4.0f);
                pathBuilder.verticalLineToRelative(2.0f);
                pathBuilder.horizontalLineToRelative(2.0f);
                pathBuilder.lineTo(9.0f, 9.0f);
                pathBuilder.lineTo(7.0f, 9.0f);
                pathBuilder.close();
                pathBuilder.moveTo(21.0f, 13.0f);
                pathBuilder.verticalLineToRelative(-2.0f);
                pathBuilder.lineTo(11.0f, 11.0f);
                pathBuilder.verticalLineToRelative(2.0f);
                pathBuilder.horizontalLineToRelative(10.0f);
                pathBuilder.close();
                pathBuilder.moveTo(15.0f, 9.0f);
                pathBuilder.horizontalLineToRelative(2.0f);
                pathBuilder.lineTo(17.0f, 7.0f);
                pathBuilder.horizontalLineToRelative(4.0f);
                pathBuilder.lineTo(21.0f, 5.0f);
                pathBuilder.horizontalLineToRelative(-4.0f);
                pathBuilder.lineTo(17.0f, 3.0f);
                pathBuilder.horizontalLineToRelative(-2.0f);
                pathBuilder.verticalLineToRelative(6.0f);
                pathBuilder.close();
                builder.m514addPathoIyEayM(pathBuilder._nodes, 0, "", solidColor, 1.0f, null, 1.0f, 1.0f, 0, 2, 1.0f, 0.0f, 1.0f, 0.0f);
                imageVectorBuild = builder.build();
                TuneKt._tune = imageVectorBuild;
                drawablePainter = null;
                i3 = 2;
            }
            IconSource iconSource = new IconSource(imageVectorBuild, drawablePainter, i3);
            String strStringResource = StringResources_androidKt.stringResource(composerStartRestartGroup, R.string.shortcut_helper_customize_button_text);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("androidx.compose.material3.MaterialTheme.<get-colorScheme> (MaterialTheme.kt:122)");
            }
            ColorScheme colorScheme2 = (ColorScheme) composerStartRestartGroup.consume(staticProvidableCompositionLocal);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            SurfacesKt.m2305ShortcutHelperButton01TuoB8(function0, colorScheme2.onSecondaryContainer, j, modifierM133heightInVpY3zN4$default, null, iconSource, strStringResource, 0.0f, 0.0f, false, null, null, composerStartRestartGroup, (i2 & 14) | 3072, 3984);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ShortcutHelperSharedComponentsKt$$ExternalSyntheticLambda34 shortcutHelperSharedComponentsKt$$ExternalSyntheticLambda34 = new ShortcutHelperSharedComponentsKt$$ExternalSyntheticLambda34(1);
            shortcutHelperSharedComponentsKt$$ExternalSyntheticLambda34.f$0 = function0;
            shortcutHelperSharedComponentsKt$$ExternalSyntheticLambda34.f$1 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(shortcutHelperSharedComponentsKt$$ExternalSyntheticLambda34);
        }
    }

    public static final void DeleteShortcutButton(Function0 function0, Composer composer, int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(654950747);
        int i2 = i | (composerStartRestartGroup.changedInstance(function0) ? 4 : 2);
        if (composerStartRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.keyboard.shortcut.ui.composable.DeleteShortcutButton (ShortcutHelperSharedComponents.kt:159)");
            }
            Modifier modifierM139size3ABfNKs = SizeKt.m139size3ABfNKs(Modifier.Companion, Dp.m739constructorimpl(32));
            long j = Color.Transparent;
            ImageVector imageVectorBuild = DeleteOutlineKt._deleteOutline;
            if (imageVectorBuild == null) {
                ImageVector.Builder builder = new ImageVector.Builder("Filled.DeleteOutline", Dp.m739constructorimpl(24.0f), Dp.m739constructorimpl(24.0f), 24.0f, 24.0f, 0L, 0, false, 96);
                EmptyList emptyList = VectorKt.EmptyPath;
                SolidColor solidColor = new SolidColor(Color.Black);
                PathBuilder pathBuilder = new PathBuilder();
                pathBuilder.moveTo(6.0f, 19.0f);
                pathBuilder.curveToRelative(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
                pathBuilder.horizontalLineToRelative(8.0f);
                pathBuilder.curveToRelative(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
                pathBuilder.lineTo(18.0f, 7.0f);
                pathBuilder.lineTo(6.0f, 7.0f);
                pathBuilder.verticalLineToRelative(12.0f);
                pathBuilder.close();
                pathBuilder.moveTo(8.0f, 9.0f);
                pathBuilder.horizontalLineToRelative(8.0f);
                pathBuilder.verticalLineToRelative(10.0f);
                pathBuilder.lineTo(8.0f, 19.0f);
                pathBuilder.lineTo(8.0f, 9.0f);
                pathBuilder.close();
                pathBuilder.moveTo(15.5f, 4.0f);
                pathBuilder.lineToRelative(-1.0f, -1.0f);
                pathBuilder.horizontalLineToRelative(-5.0f);
                pathBuilder.lineToRelative(-1.0f, 1.0f);
                pathBuilder.lineTo(5.0f, 4.0f);
                pathBuilder.verticalLineToRelative(2.0f);
                pathBuilder.horizontalLineToRelative(14.0f);
                pathBuilder.lineTo(19.0f, 4.0f);
                pathBuilder.close();
                builder.m514addPathoIyEayM(pathBuilder._nodes, 0, "", solidColor, 1.0f, null, 1.0f, 1.0f, 0, 2, 1.0f, 0.0f, 1.0f, 0.0f);
                imageVectorBuild = builder.build();
                DeleteOutlineKt._deleteOutline = imageVectorBuild;
            }
            IconSource iconSource = new IconSource(imageVectorBuild, null, 2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("androidx.compose.material3.MaterialTheme.<get-colorScheme> (MaterialTheme.kt:122)");
            }
            StaticProvidableCompositionLocal staticProvidableCompositionLocal = ColorSchemeKt.LocalColorScheme;
            ColorScheme colorScheme = (ColorScheme) composerStartRestartGroup.consume(staticProvidableCompositionLocal);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            long j2 = colorScheme.primary;
            float f = 0;
            float fM739constructorimpl = Dp.m739constructorimpl(f);
            float fM739constructorimpl2 = Dp.m739constructorimpl(f);
            String strStringResource = StringResources_androidKt.stringResource(composerStartRestartGroup, R.string.shortcut_helper_delete_shortcut_button_label);
            RoundedCornerShape roundedCornerShape = RoundedCornerShapeKt.CircleShape;
            float fM739constructorimpl3 = Dp.m739constructorimpl(1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("androidx.compose.material3.MaterialTheme.<get-colorScheme> (MaterialTheme.kt:122)");
            }
            ColorScheme colorScheme2 = (ColorScheme) composerStartRestartGroup.consume(staticProvidableCompositionLocal);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            SurfacesKt.m2305ShortcutHelperButton01TuoB8(function0, j2, j, modifierM139size3ABfNKs, roundedCornerShape, iconSource, null, fM739constructorimpl2, fM739constructorimpl, false, BorderStrokeKt.m37BorderStrokecXLIe8U(fM739constructorimpl3, colorScheme2.outline), strStringResource, composerStartRestartGroup, (i2 & 14) | 113249664, 576);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ShortcutHelperSharedComponentsKt$$ExternalSyntheticLambda21 shortcutHelperSharedComponentsKt$$ExternalSyntheticLambda21 = new ShortcutHelperSharedComponentsKt$$ExternalSyntheticLambda21(0);
            shortcutHelperSharedComponentsKt$$ExternalSyntheticLambda21.f$0 = function0;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(shortcutHelperSharedComponentsKt$$ExternalSyntheticLambda21);
        }
    }

    public static final void DoneButton(Function0 function0, Composer composer, int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(1041769482);
        if ((i & 6) == 0) {
            i2 = i | (composerStartRestartGroup.changedInstance(function0) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.keyboard.shortcut.ui.composable.DoneButton (ShortcutHelperSharedComponents.kt:120)");
            }
            Modifier modifierM133heightInVpY3zN4$default = SizeKt.m133heightInVpY3zN4$default(Modifier.Companion, Dp.m739constructorimpl(40), 0.0f, 2, null);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("androidx.compose.material3.MaterialTheme.<get-colorScheme> (MaterialTheme.kt:122)");
            }
            StaticProvidableCompositionLocal staticProvidableCompositionLocal = ColorSchemeKt.LocalColorScheme;
            ColorScheme colorScheme = (ColorScheme) composerStartRestartGroup.consume(staticProvidableCompositionLocal);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            long j = colorScheme.primary;
            String strStringResource = StringResources_androidKt.stringResource(composerStartRestartGroup, R.string.shortcut_helper_done_button_text);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("androidx.compose.material3.MaterialTheme.<get-colorScheme> (MaterialTheme.kt:122)");
            }
            ColorScheme colorScheme2 = (ColorScheme) composerStartRestartGroup.consume(staticProvidableCompositionLocal);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            SurfacesKt.m2305ShortcutHelperButton01TuoB8(function0, colorScheme2.onPrimary, j, modifierM133heightInVpY3zN4$default, null, null, strStringResource, 0.0f, 0.0f, false, null, null, composerStartRestartGroup, (i2 & 14) | 3072, 4016);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ShortcutHelperSharedComponentsKt$$ExternalSyntheticLambda34 shortcutHelperSharedComponentsKt$$ExternalSyntheticLambda34 = new ShortcutHelperSharedComponentsKt$$ExternalSyntheticLambda34(2);
            shortcutHelperSharedComponentsKt$$ExternalSyntheticLambda34.f$0 = function0;
            shortcutHelperSharedComponentsKt$$ExternalSyntheticLambda34.f$1 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(shortcutHelperSharedComponentsKt$$ExternalSyntheticLambda34);
        }
    }

    public static final void KeyboardSettings(Function0 function0, Composer composer, int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-837287948);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(function0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.keyboard.shortcut.ui.composable.KeyboardSettings (ShortcutHelperSharedComponents.kt:340)");
            }
            float f = 24;
            RoundedCornerShape roundedCornerShapeM181RoundedCornerShape0680j_4 = RoundedCornerShapeKt.m181RoundedCornerShape0680j_4(Dp.m739constructorimpl(f));
            long j = Color.Transparent;
            Modifier.Companion companion = Modifier.Companion;
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.Companion.getEmpty()) {
                objRememberedValue = new ShortcutHelperSharedComponentsKt$$ExternalSyntheticLambda2(4);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            float f2 = 8;
            SurfacesKt.m2304ClickableShortcutSurface9FW6N_Y(function0, PaddingKt.m126paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(SemanticsModifierKt.semantics(companion, false, (Function1) objRememberedValue), 0.0f, 1, null), Dp.m739constructorimpl(12), 0.0f, 2, null), false, roundedCornerShapeM181RoundedCornerShape0680j_4, j, null, new InteractionsConfig(MaterialTheme.getColorScheme(composerStartRestartGroup).onSurface, MaterialTheme.getColorScheme(composerStartRestartGroup).onSurface, MaterialTheme.getColorScheme(composerStartRestartGroup).secondary, Dp.m739constructorimpl(3), Dp.m739constructorimpl(f2), Dp.m739constructorimpl(f), Dp.m739constructorimpl(28), Dp.m739constructorimpl(f2), LineageHardwareManager.FEATURE_VIBRATOR), ComposableSingletons$ShortcutHelperSharedComponentsKt.f33lambda$2098445538, composerStartRestartGroup, (i2 & 14) | 24576, 996);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ShortcutHelperSharedComponentsKt$$ExternalSyntheticLambda34 shortcutHelperSharedComponentsKt$$ExternalSyntheticLambda34 = new ShortcutHelperSharedComponentsKt$$ExternalSyntheticLambda34(0);
            shortcutHelperSharedComponentsKt$$ExternalSyntheticLambda34.f$0 = function0;
            shortcutHelperSharedComponentsKt$$ExternalSyntheticLambda34.f$1 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(shortcutHelperSharedComponentsKt$$ExternalSyntheticLambda34);
        }
    }

    /* JADX INFO: renamed from: NoSearchResultsText-kHDZbjc, reason: not valid java name */
    public static final void m2301NoSearchResultsTextkHDZbjc(float f, boolean z, Composer composer, int i) {
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(2029665272);
        if (composerStartRestartGroup.shouldExecute((i & 19) != 18, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.keyboard.shortcut.ui.composable.NoSearchResultsText (ShortcutHelperSharedComponents.kt:422)");
            }
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.Companion, 0.0f, 1, null);
            if (z) {
                modifierFillMaxWidth$default = SizeKt.fillMaxHeight$default(modifierFillMaxWidth$default, 0.0f, 1, null);
            }
            composer2 = composerStartRestartGroup;
            TextKt.m310TextNvy7gAk(StringResources_androidKt.stringResource(composerStartRestartGroup, R.string.shortcut_helper_no_search_results), PaddingKt.m125paddingVpY3zN4(BackgroundKt.m32backgroundbw27NRU(PaddingKt.m126paddingVpY3zN4$default(modifierFillMaxWidth$default, 0.0f, Dp.m739constructorimpl(8), 1, null), MaterialTheme.getColorScheme(composerStartRestartGroup).surfaceBright, RoundedCornerShapeKt.m181RoundedCornerShape0680j_4(Dp.m739constructorimpl(28))), f, Dp.m739constructorimpl(24)), MaterialTheme.getColorScheme(composerStartRestartGroup).onSurface, 0L, null, 0L, null, 0L, 0, false, 0, 0, MaterialTheme.getTypography(composerStartRestartGroup).bodyMedium, composer2, 0, 0, 131064);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ShortcutHelperSharedComponentsKt$$ExternalSyntheticLambda37 shortcutHelperSharedComponentsKt$$ExternalSyntheticLambda37 = new ShortcutHelperSharedComponentsKt$$ExternalSyntheticLambda37();
            shortcutHelperSharedComponentsKt$$ExternalSyntheticLambda37.f$0 = f;
            shortcutHelperSharedComponentsKt$$ExternalSyntheticLambda37.f$1 = z;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(shortcutHelperSharedComponentsKt$$ExternalSyntheticLambda37);
        }
    }

    public static final void ResetButton(Function0 function0, Composer composer, int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(1175894137);
        if ((i & 6) == 0) {
            i2 = i | (composerStartRestartGroup.changedInstance(function0) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.keyboard.shortcut.ui.composable.ResetButton (ShortcutHelperSharedComponents.kt:107)");
            }
            Modifier modifierM133heightInVpY3zN4$default = SizeKt.m133heightInVpY3zN4$default(Modifier.Companion, Dp.m739constructorimpl(40), 0.0f, 2, null);
            long j = Color.Transparent;
            ImageVector imageVectorBuild = RefreshKt._refresh;
            if (imageVectorBuild == null) {
                ImageVector.Builder builder = new ImageVector.Builder("Filled.Refresh", Dp.m739constructorimpl(24.0f), Dp.m739constructorimpl(24.0f), 24.0f, 24.0f, 0L, 0, false, 96);
                EmptyList emptyList = VectorKt.EmptyPath;
                SolidColor solidColor = new SolidColor(Color.Black);
                PathBuilder pathBuilder = new PathBuilder();
                pathBuilder.moveTo(17.65f, 6.35f);
                pathBuilder.curveTo(16.2f, 4.9f, 14.21f, 4.0f, 12.0f, 4.0f);
                pathBuilder.curveToRelative(-4.42f, 0.0f, -7.99f, 3.58f, -7.99f, 8.0f);
                pathBuilder.reflectiveCurveToRelative(3.57f, 8.0f, 7.99f, 8.0f);
                pathBuilder.curveToRelative(3.73f, 0.0f, 6.84f, -2.55f, 7.73f, -6.0f);
                pathBuilder.horizontalLineToRelative(-2.08f);
                pathBuilder.curveToRelative(-0.82f, 2.33f, -3.04f, 4.0f, -5.65f, 4.0f);
                pathBuilder.curveToRelative(-3.31f, 0.0f, -6.0f, -2.69f, -6.0f, -6.0f);
                pathBuilder.reflectiveCurveToRelative(2.69f, -6.0f, 6.0f, -6.0f);
                pathBuilder.curveToRelative(1.66f, 0.0f, 3.14f, 0.69f, 4.22f, 1.78f);
                pathBuilder.lineTo(13.0f, 11.0f);
                pathBuilder.horizontalLineToRelative(7.0f);
                pathBuilder.verticalLineTo(4.0f);
                pathBuilder.lineToRelative(-2.35f, 2.35f);
                pathBuilder.close();
                builder.m514addPathoIyEayM(pathBuilder._nodes, 0, "", solidColor, 1.0f, null, 1.0f, 1.0f, 0, 2, 1.0f, 0.0f, 1.0f, 0.0f);
                imageVectorBuild = builder.build();
                RefreshKt._refresh = imageVectorBuild;
            }
            IconSource iconSource = new IconSource(imageVectorBuild, null, 2);
            String strStringResource = StringResources_androidKt.stringResource(composerStartRestartGroup, R.string.shortcut_helper_reset_button_text);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("androidx.compose.material3.MaterialTheme.<get-colorScheme> (MaterialTheme.kt:122)");
            }
            StaticProvidableCompositionLocal staticProvidableCompositionLocal = ColorSchemeKt.LocalColorScheme;
            ColorScheme colorScheme = (ColorScheme) composerStartRestartGroup.consume(staticProvidableCompositionLocal);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            long j2 = colorScheme.primary;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("androidx.compose.material3.MaterialTheme.<get-colorScheme> (MaterialTheme.kt:122)");
            }
            ColorScheme colorScheme2 = (ColorScheme) composerStartRestartGroup.consume(staticProvidableCompositionLocal);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            SurfacesKt.m2305ShortcutHelperButton01TuoB8(function0, j2, j, modifierM133heightInVpY3zN4$default, null, iconSource, strStringResource, 0.0f, 0.0f, false, BorderStrokeKt.m37BorderStrokecXLIe8U(Dp.m739constructorimpl(1), colorScheme2.outlineVariant), null, composerStartRestartGroup, (i2 & 14) | 3456, 2960);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ShortcutHelperSharedComponentsKt$$ExternalSyntheticLambda34 shortcutHelperSharedComponentsKt$$ExternalSyntheticLambda34 = new ShortcutHelperSharedComponentsKt$$ExternalSyntheticLambda34(3);
            shortcutHelperSharedComponentsKt$$ExternalSyntheticLambda34.f$0 = function0;
            shortcutHelperSharedComponentsKt$$ExternalSyntheticLambda34.f$1 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(shortcutHelperSharedComponentsKt$$ExternalSyntheticLambda34);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:124:0x0288  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x02ba  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x02cb  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x02fa  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0327  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x033f  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0341  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0356  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x036d  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x036f  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x037b  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0381  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x03bc  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x03c5  */
    /* JADX WARN: Removed duplicated region for block: B:172:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0165  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void Shortcut(androidx.compose.ui.Modifier r27, java.lang.String r28, com.android.systemui.keyboard.shortcut.shared.model.Shortcut r29, boolean r30, boolean r31, kotlin.jvm.functions.Function1 r32, androidx.compose.runtime.Composer r33, int r34, int r35) {
        /*
            Method dump skipped, instruction units count: 993
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyboard.shortcut.ui.composable.ShortcutHelperSharedComponentsKt.Shortcut(androidx.compose.ui.Modifier, java.lang.String, com.android.systemui.keyboard.shortcut.shared.model.Shortcut, boolean, boolean, kotlin.jvm.functions.Function1, androidx.compose.runtime.Composer, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:60:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: ShortcutCategoryIcon-ww6aTOc, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void m2302ShortcutCategoryIconww6aTOc(com.android.systemui.keyboard.shortcut.ui.model.IconSource r16, androidx.compose.ui.Modifier r17, long r18, androidx.compose.runtime.Composer r20, int r21, int r22) {
        /*
            Method dump skipped, instruction units count: 261
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyboard.shortcut.ui.composable.ShortcutHelperSharedComponentsKt.m2302ShortcutCategoryIconww6aTOc(com.android.systemui.keyboard.shortcut.ui.model.IconSource, androidx.compose.ui.Modifier, long, androidx.compose.runtime.Composer, int, int):void");
    }

    public static final void ShortcutCommand(ShortcutCommand shortcutCommand, Composer composer, int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(-1528738616);
        int i2 = i | (composerStartRestartGroup.changedInstance(shortcutCommand) ? 4 : 2);
        int i3 = 0;
        if (composerStartRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.keyboard.shortcut.ui.composable.ShortcutCommand (ShortcutHelperSharedComponents.kt:194)");
            }
            Modifier.Companion companion = Modifier.Companion;
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.Companion.getTop(), composerStartRestartGroup, 0);
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion);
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
            AnimatedContentKt$$ExternalSyntheticOutline0.m(companion2, composerM326constructorimpl, modifierMaterializeModifier, composerStartRestartGroup, 1830624068);
            for (Object obj : shortcutCommand.keys) {
                int i4 = i3 + 1;
                if (i3 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                    throw null;
                }
                ShortcutKey shortcutKey = (ShortcutKey) obj;
                if (i3 > 0) {
                    composerStartRestartGroup.startReplaceGroup(-1382493456);
                    SpacerKt.Spacer(SizeKt.m144width3ABfNKs(Modifier.Companion, Dp.m739constructorimpl(4)), composerStartRestartGroup, 6);
                } else {
                    composerStartRestartGroup.startReplaceGroup(-1390705108);
                }
                composerStartRestartGroup.endReplaceGroup();
                ShortcutHelperSharedComponentsKt$$ExternalSyntheticLambda22 shortcutHelperSharedComponentsKt$$ExternalSyntheticLambda22 = new ShortcutHelperSharedComponentsKt$$ExternalSyntheticLambda22();
                shortcutHelperSharedComponentsKt$$ExternalSyntheticLambda22.f$0 = shortcutKey;
                VarHandle.storeStoreFence();
                ShortcutKeyContainer(ComposableLambdaKt.rememberComposableLambda(945748450, true, shortcutHelperSharedComponentsKt$$ExternalSyntheticLambda22, composerStartRestartGroup, 54), composerStartRestartGroup, 6);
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
            ShortcutHelperSharedComponentsKt$$ExternalSyntheticLambda17 shortcutHelperSharedComponentsKt$$ExternalSyntheticLambda17 = new ShortcutHelperSharedComponentsKt$$ExternalSyntheticLambda17(1);
            shortcutHelperSharedComponentsKt$$ExternalSyntheticLambda17.f$0 = shortcutCommand;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(shortcutHelperSharedComponentsKt$$ExternalSyntheticLambda17);
        }
    }

    public static final void ShortcutCommandContainer(boolean z, Function2 function2, Composer composer, int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(-1276006637);
        int i2 = i | (composerStartRestartGroup.changed(z) ? 4 : 2);
        if (composerStartRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.keyboard.shortcut.ui.composable.ShortcutCommandContainer (ShortcutHelperSharedComponents.kt:175)");
            }
            if (z) {
                composerStartRestartGroup.startReplaceGroup(1241948974);
                Modifier modifierWrapContentSize$default = SizeKt.wrapContentSize$default(Modifier.Companion, null, false, 3, null);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart("androidx.compose.material3.MaterialTheme.<get-colorScheme> (MaterialTheme.kt:122)");
                }
                ColorScheme colorScheme = (ColorScheme) composerStartRestartGroup.consume(ColorSchemeKt.LocalColorScheme);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                Modifier modifierM124padding3ABfNKs = PaddingKt.m124padding3ABfNKs(BackgroundKt.m32backgroundbw27NRU(modifierWrapContentSize$default, colorScheme.outlineVariant, RoundedCornerShapeKt.m181RoundedCornerShape0680j_4(Dp.m739constructorimpl(16))), Dp.m739constructorimpl(4));
                Alignment.Companion.getClass();
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.TopStart, false);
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
                Function2 function2M = CrossfadeKt$Crossfade$5$1$$ExternalSyntheticOutline0.m(companion, composerM326constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, composerM326constructorimpl, currentCompositionLocalMap);
                if (composerM326constructorimpl.getInserting() || !Intrinsics.areEqual(composerM326constructorimpl.rememberedValue(), Integer.valueOf(iHashCode))) {
                    AnimatedContentKt$$ExternalSyntheticOutline0.m(iHashCode, composerM326constructorimpl, iHashCode, function2M);
                }
                Updater.m327setimpl(composerM326constructorimpl, modifierMaterializeModifier, companion.getSetModifier());
                function2.invoke(composerStartRestartGroup, 6);
                composerStartRestartGroup.endNode();
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(1242294934);
                function2.invoke(composerStartRestartGroup, 6);
                composerStartRestartGroup.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ShortcutHelperSharedComponentsKt$$ExternalSyntheticLambda24 shortcutHelperSharedComponentsKt$$ExternalSyntheticLambda24 = new ShortcutHelperSharedComponentsKt$$ExternalSyntheticLambda24();
            shortcutHelperSharedComponentsKt$$ExternalSyntheticLambda24.f$0 = z;
            shortcutHelperSharedComponentsKt$$ExternalSyntheticLambda24.f$1 = function2;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(shortcutHelperSharedComponentsKt$$ExternalSyntheticLambda24);
        }
    }

    public static final void ShortcutDescriptionText(String str, Shortcut shortcut, Modifier modifier, Composer composer, int i) {
        int i2;
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(740054823);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(shortcut) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changed(modifier) ? LineageHardwareManager.FEATURE_SUNLIGHT_ENHANCEMENT : 128;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 147) != 146, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.keyboard.shortcut.ui.composable.ShortcutDescriptionText (ShortcutHelperSharedComponents.kt:501)");
            }
            String str2 = shortcut.label;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.keyboard.shortcut.ui.composable.textWithHighlightedSearchQuery (ShortcutHelperSharedComponents.kt:548)");
            }
            composerStartRestartGroup.startReplaceGroup(-536923297);
            AnnotatedString.Builder builder = new AnnotatedString.Builder();
            Locale locale = Locale.ROOT;
            int iIndexOf$default = StringsKt.indexOf$default(str2.toLowerCase(locale), StringsKt.trim(str).toString().toLowerCase(locale), 0, false, 6);
            int length = StringsKt.trim(str).toString().length() + iIndexOf$default;
            if (iIndexOf$default > 0) {
                builder.append(str2.substring(0, iIndexOf$default));
            }
            if (iIndexOf$default >= 0) {
                composerStartRestartGroup.startReplaceGroup(-2143418335);
                String strSubstring = str2.substring(iIndexOf$default, length);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart("androidx.compose.material3.MaterialTheme.<get-colorScheme> (MaterialTheme.kt:122)");
                }
                ColorScheme colorScheme = (ColorScheme) composerStartRestartGroup.consume(ColorSchemeKt.LocalColorScheme);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                AnnotatedString.Builder.MutableRange mutableRange = new AnnotatedString.Builder.MutableRange(new SpanStyle(0L, 0L, (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, colorScheme.primaryContainer, (TextDecoration) null, (Shadow) null, 63487), builder.text.length(), 0, 12);
                builder.styleStack.add(mutableRange);
                builder.annotations.add(mutableRange);
                int size = ((ArrayList) builder.styleStack).size() - 1;
                try {
                    builder.append(strSubstring);
                    builder.pop(size);
                    if (length < str2.length()) {
                        builder.append(str2.substring(length));
                    }
                    composerStartRestartGroup.endReplaceGroup();
                } catch (Throwable th) {
                    builder.pop(size);
                    throw th;
                }
            } else {
                composerStartRestartGroup.startReplaceGroup(-2143022062);
                composerStartRestartGroup.endReplaceGroup();
                builder.append(str2);
            }
            AnnotatedString annotatedString = builder.toAnnotatedString();
            composerStartRestartGroup.endReplaceGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("androidx.compose.material3.MaterialTheme.<get-typography> (MaterialTheme.kt:130)");
            }
            Typography typography = (Typography) composerStartRestartGroup.consume(TypographyKt.LocalTypography);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            TextStyle textStyleM683copyp1EtxEg$default = TextStyle.m683copyp1EtxEg$default(typography.labelLarge, 0L, 0L, null, null, 0L, 0L, null, 12582911);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("androidx.compose.material3.MaterialTheme.<get-colorScheme> (MaterialTheme.kt:122)");
            }
            ColorScheme colorScheme2 = (ColorScheme) composerStartRestartGroup.consume(ColorSchemeKt.LocalColorScheme);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            composer2 = composerStartRestartGroup;
            TextKt.m311TextZ58ophY(annotatedString, modifier, colorScheme2.onSurface, 0L, 0L, null, 0L, 0, false, 0, 0, null, null, textStyleM683copyp1EtxEg$default, composer2, (i2 >> 3) & 112, 0, 262136);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ShortcutHelperSharedComponentsKt$$ExternalSyntheticLambda14 shortcutHelperSharedComponentsKt$$ExternalSyntheticLambda14 = new ShortcutHelperSharedComponentsKt$$ExternalSyntheticLambda14();
            shortcutHelperSharedComponentsKt$$ExternalSyntheticLambda14.f$0 = str;
            shortcutHelperSharedComponentsKt$$ExternalSyntheticLambda14.f$1 = shortcut;
            shortcutHelperSharedComponentsKt$$ExternalSyntheticLambda14.f$2 = modifier;
            shortcutHelperSharedComponentsKt$$ExternalSyntheticLambda14.f$3 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(shortcutHelperSharedComponentsKt$$ExternalSyntheticLambda14);
        }
    }

    public static final void ShortcutIcon(ShortcutIcon shortcutIcon, Modifier modifier, Composer composer, int i) {
        Modifier modifier2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1719204152);
        int i2 = (composerStartRestartGroup.changed(shortcutIcon) ? 4 : 2) | i | (composerStartRestartGroup.changed(modifier) ? 32 : 16) | 384;
        if (composerStartRestartGroup.shouldExecute((i2 & 147) != 146, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.keyboard.shortcut.ui.composable.ShortcutIcon (ShortcutHelperSharedComponents.kt:483)");
            }
            Context context = (Context) composerStartRestartGroup.consume(AndroidCompositionLocals_androidKt.LocalContext);
            String str = shortcutIcon.packageName;
            int i3 = shortcutIcon.resourceId;
            boolean zChanged = composerStartRestartGroup.changed(str) | composerStartRestartGroup.changed(i3);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue == Composer.Companion.getEmpty()) {
                objRememberedValue = Icon.createWithResource(shortcutIcon.packageName, i3).loadDrawable(context);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            Drawable drawable = (Drawable) objRememberedValue;
            if (drawable == null) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    ShortcutHelperSharedComponentsKt$$ExternalSyntheticLambda12 shortcutHelperSharedComponentsKt$$ExternalSyntheticLambda12 = new ShortcutHelperSharedComponentsKt$$ExternalSyntheticLambda12(0);
                    shortcutHelperSharedComponentsKt$$ExternalSyntheticLambda12.f$0 = shortcutIcon;
                    shortcutHelperSharedComponentsKt$$ExternalSyntheticLambda12.f$1 = modifier;
                    VarHandle.storeStoreFence();
                    scopeUpdateScopeEndRestartGroup.updateScope(shortcutHelperSharedComponentsKt$$ExternalSyntheticLambda12);
                    return;
                }
                return;
            }
            modifier2 = modifier;
            ImageKt.Image(DrawablePainterKt.rememberDrawablePainter(drawable, composerStartRestartGroup), null, modifier2, null, null, 0.0f, null, composerStartRestartGroup, 48 | ((i2 << 3) & 896), 120);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            modifier2 = modifier;
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup2 = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup2 != null) {
            ShortcutHelperSharedComponentsKt$$ExternalSyntheticLambda12 shortcutHelperSharedComponentsKt$$ExternalSyntheticLambda122 = new ShortcutHelperSharedComponentsKt$$ExternalSyntheticLambda12(1);
            shortcutHelperSharedComponentsKt$$ExternalSyntheticLambda122.f$0 = shortcutIcon;
            shortcutHelperSharedComponentsKt$$ExternalSyntheticLambda122.f$1 = modifier2;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup2.updateScope(shortcutHelperSharedComponentsKt$$ExternalSyntheticLambda122);
        }
    }

    public static final void ShortcutIconKey(BoxScope boxScope, ShortcutKey.Icon icon, Composer composer, int i) {
        int i2;
        Painter painterRememberDrawablePainter;
        Composer composerStartRestartGroup = composer.startRestartGroup(66086244);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(boxScope) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? composerStartRestartGroup.changed(icon) : composerStartRestartGroup.changedInstance(icon) ? 32 : 16;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.keyboard.shortcut.ui.composable.ShortcutIconKey (ShortcutHelperSharedComponents.kt:466)");
            }
            if (icon instanceof ShortcutKey.Icon.ResIdIcon) {
                composerStartRestartGroup.startReplaceGroup(-915623290);
                painterRememberDrawablePainter = PainterResources_androidKt.painterResource(((ShortcutKey.Icon.ResIdIcon) icon).drawableResId, composerStartRestartGroup, 0);
                composerStartRestartGroup.endReplaceGroup();
            } else {
                if (!(icon instanceof ShortcutKey.Icon.DrawableIcon)) {
                    throw TextFieldImplKt$$ExternalSyntheticOutline0.m(composerStartRestartGroup, -915625097);
                }
                composerStartRestartGroup.startReplaceGroup(-915620492);
                painterRememberDrawablePainter = DrawablePainterKt.rememberDrawablePainter(((ShortcutKey.Icon.DrawableIcon) icon).drawable, composerStartRestartGroup);
                composerStartRestartGroup.endReplaceGroup();
            }
            Painter painter = painterRememberDrawablePainter;
            Modifier.Companion companion = Modifier.Companion;
            Alignment.Companion.getClass();
            IconKt.m269Iconww6aTOc(painter, (String) null, PaddingKt.m124padding3ABfNKs(boxScope.align(companion, Alignment.Companion.Center), Dp.m739constructorimpl(6)), 0L, composerStartRestartGroup, 48, 8);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ShortcutHelperSharedComponentsKt$$ExternalSyntheticLambda27 shortcutHelperSharedComponentsKt$$ExternalSyntheticLambda27 = new ShortcutHelperSharedComponentsKt$$ExternalSyntheticLambda27(1);
            shortcutHelperSharedComponentsKt$$ExternalSyntheticLambda27.f$0 = boxScope;
            shortcutHelperSharedComponentsKt$$ExternalSyntheticLambda27.f$1 = icon;
            shortcutHelperSharedComponentsKt$$ExternalSyntheticLambda27.f$2 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(shortcutHelperSharedComponentsKt$$ExternalSyntheticLambda27);
        }
    }

    public static final void ShortcutKeyCombinations(Modifier modifier, Shortcut shortcut, boolean z, boolean z2, Function0 function0, Function0 function02, Composer composer, int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1979674678);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(modifier) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(shortcut) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changed(z) ? LineageHardwareManager.FEATURE_SUNLIGHT_ENHANCEMENT : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changed(z2) ? LineageHardwareManager.FEATURE_TOUCH_HOVERING : LineageHardwareManager.FEATURE_VIBRATOR;
        }
        if ((i & 24576) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function0) ? LineageHardwareManager.FEATURE_READING_ENHANCEMENT : LineageHardwareManager.FEATURE_DISPLAY_MODES;
        }
        if ((196608 & i) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function02) ? LineageHardwareManager.FEATURE_COLOR_BALANCE : 65536;
        }
        if (composerStartRestartGroup.shouldExecute((74899 & i2) != 74898, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.keyboard.shortcut.ui.composable.ShortcutKeyCombinations (ShortcutHelperSharedComponents.kt:518)");
            }
            Arrangement arrangement = Arrangement.INSTANCE;
            Arrangement.SpacedAligned spacedAlignedM = ComposableSingletons$PinInputDisplayKt$$ExternalSyntheticOutline0.m(8, arrangement);
            Alignment.Companion.getClass();
            Arrangement.Horizontal end = arrangement.getEnd();
            ShortcutHelperSharedComponentsKt$$ExternalSyntheticLambda15 shortcutHelperSharedComponentsKt$$ExternalSyntheticLambda15 = new ShortcutHelperSharedComponentsKt$$ExternalSyntheticLambda15();
            shortcutHelperSharedComponentsKt$$ExternalSyntheticLambda15.f$0 = shortcut;
            shortcutHelperSharedComponentsKt$$ExternalSyntheticLambda15.f$1 = z;
            shortcutHelperSharedComponentsKt$$ExternalSyntheticLambda15.f$2 = function02;
            shortcutHelperSharedComponentsKt$$ExternalSyntheticLambda15.f$3 = z2;
            shortcutHelperSharedComponentsKt$$ExternalSyntheticLambda15.f$4 = function0;
            VarHandle.storeStoreFence();
            FlowLayoutKt.FlowRow(modifier, end, spacedAlignedM, Alignment.Companion.CenterVertically, 0, 0, ComposableLambdaKt.rememberComposableLambda(-468509691, true, shortcutHelperSharedComponentsKt$$ExternalSyntheticLambda15, composerStartRestartGroup, 54), composerStartRestartGroup, (i2 & 14) | 1576368);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ShortcutHelperSharedComponentsKt$$ExternalSyntheticLambda16 shortcutHelperSharedComponentsKt$$ExternalSyntheticLambda16 = new ShortcutHelperSharedComponentsKt$$ExternalSyntheticLambda16();
            shortcutHelperSharedComponentsKt$$ExternalSyntheticLambda16.f$0 = modifier;
            shortcutHelperSharedComponentsKt$$ExternalSyntheticLambda16.f$1 = shortcut;
            shortcutHelperSharedComponentsKt$$ExternalSyntheticLambda16.f$2 = z;
            shortcutHelperSharedComponentsKt$$ExternalSyntheticLambda16.f$3 = z2;
            shortcutHelperSharedComponentsKt$$ExternalSyntheticLambda16.f$4 = function0;
            shortcutHelperSharedComponentsKt$$ExternalSyntheticLambda16.f$5 = function02;
            shortcutHelperSharedComponentsKt$$ExternalSyntheticLambda16.f$6 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(shortcutHelperSharedComponentsKt$$ExternalSyntheticLambda16);
        }
    }

    public static final void ShortcutKeyContainer(Function3 function3, Composer composer, int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(-1457614686);
        int i2 = 0;
        if (composerStartRestartGroup.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.keyboard.shortcut.ui.composable.ShortcutKeyContainer (ShortcutHelperSharedComponents.kt:440)");
            }
            Modifier modifierM131height3ABfNKs = SizeKt.m131height3ABfNKs(Modifier.Companion, Dp.m739constructorimpl(36));
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("androidx.compose.material3.MaterialTheme.<get-colorScheme> (MaterialTheme.kt:122)");
            }
            ColorScheme colorScheme = (ColorScheme) composerStartRestartGroup.consume(ColorSchemeKt.LocalColorScheme);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            Modifier modifierM32backgroundbw27NRU = BackgroundKt.m32backgroundbw27NRU(modifierM131height3ABfNKs, colorScheme.surfaceContainer, RoundedCornerShapeKt.m181RoundedCornerShape0680j_4(Dp.m739constructorimpl(12)));
            Alignment.Companion.getClass();
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.TopStart, false);
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM32backgroundbw27NRU);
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
            Function2 function2M = CrossfadeKt$Crossfade$5$1$$ExternalSyntheticOutline0.m(companion, composerM326constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, composerM326constructorimpl, currentCompositionLocalMap);
            if (composerM326constructorimpl.getInserting() || !Intrinsics.areEqual(composerM326constructorimpl.rememberedValue(), Integer.valueOf(iHashCode))) {
                AnimatedContentKt$$ExternalSyntheticOutline0.m(iHashCode, composerM326constructorimpl, iHashCode, function2M);
            }
            Updater.m327setimpl(composerM326constructorimpl, modifierMaterializeModifier, companion.getSetModifier());
            function3.invoke(BoxScopeInstance.INSTANCE, composerStartRestartGroup, 54);
            composerStartRestartGroup.endNode();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ShortcutHelperSharedComponentsKt$$ExternalSyntheticLambda28 shortcutHelperSharedComponentsKt$$ExternalSyntheticLambda28 = new ShortcutHelperSharedComponentsKt$$ExternalSyntheticLambda28(i2);
            shortcutHelperSharedComponentsKt$$ExternalSyntheticLambda28.f$0 = function3;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(shortcutHelperSharedComponentsKt$$ExternalSyntheticLambda28);
        }
    }

    /* JADX INFO: renamed from: ShortcutOrSeparator-ziNgDLE, reason: not valid java name */
    public static final void m2303ShortcutOrSeparatorziNgDLE(FlowRowScopeInstance flowRowScopeInstance, float f, Composer composer, int i) {
        int i2;
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-105651668);
        if ((i & 6) == 0) {
            i2 = i | (composerStartRestartGroup.changed(flowRowScopeInstance) ? 4 : 2);
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(f) ? 32 : 16;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.keyboard.shortcut.ui.composable.ShortcutOrSeparator (ShortcutHelperSharedComponents.kt:572)");
            }
            Modifier.Companion companion = Modifier.Companion;
            SpacerKt.Spacer(SizeKt.m144width3ABfNKs(companion, f), composerStartRestartGroup, 0);
            String strStringResource = StringResources_androidKt.stringResource(composerStartRestartGroup, R.string.shortcut_helper_key_combinations_or_separator);
            Alignment.Companion.getClass();
            Modifier modifierAlign = flowRowScopeInstance.align(companion);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.Companion.getEmpty()) {
                objRememberedValue = new ShortcutHelperSharedComponentsKt$$ExternalSyntheticLambda2(1);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            Modifier modifierSemantics = SemanticsModifierKt.semantics(modifierAlign, false, (Function1) objRememberedValue);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("androidx.compose.material3.MaterialTheme.<get-typography> (MaterialTheme.kt:130)");
            }
            Typography typography = (Typography) composerStartRestartGroup.consume(TypographyKt.LocalTypography);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            TextKt.m310TextNvy7gAk(strStringResource, modifierSemantics, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, typography.titleSmall, composerStartRestartGroup, 0, 0, 131068);
            composer2 = composerStartRestartGroup;
            SpacerKt.Spacer(SizeKt.m144width3ABfNKs(companion, f), composer2, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ShortcutHelperSharedComponentsKt$$ExternalSyntheticLambda20 shortcutHelperSharedComponentsKt$$ExternalSyntheticLambda20 = new ShortcutHelperSharedComponentsKt$$ExternalSyntheticLambda20();
            shortcutHelperSharedComponentsKt$$ExternalSyntheticLambda20.f$0 = flowRowScopeInstance;
            shortcutHelperSharedComponentsKt$$ExternalSyntheticLambda20.f$1 = f;
            shortcutHelperSharedComponentsKt$$ExternalSyntheticLambda20.f$2 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(shortcutHelperSharedComponentsKt$$ExternalSyntheticLambda20);
        }
    }

    public static final void ShortcutTextKey(BoxScope boxScope, ShortcutKey.Text text, Composer composer, int i) {
        int i2;
        Composer composer2;
        int i3;
        Composer composerStartRestartGroup = composer.startRestartGroup(699746556);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(boxScope) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(text) ? 32 : 16;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.keyboard.shortcut.ui.composable.ShortcutTextKey (ShortcutHelperSharedComponents.kt:454)");
            }
            String str = text.value;
            Modifier.Companion companion = Modifier.Companion;
            Alignment.Companion.getClass();
            Modifier modifierM126paddingVpY3zN4$default = PaddingKt.m126paddingVpY3zN4$default(boxScope.align(companion, Alignment.Companion.Center), Dp.m739constructorimpl(12), 0.0f, 2, null);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.Companion.getEmpty()) {
                objRememberedValue = new ShortcutHelperSharedComponentsKt$$ExternalSyntheticLambda2(2);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            Modifier modifierSemantics = SemanticsModifierKt.semantics(modifierM126paddingVpY3zN4$default, false, (Function1) objRememberedValue);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("androidx.compose.material3.MaterialTheme.<get-typography> (MaterialTheme.kt:130)");
            }
            Typography typography = (Typography) composerStartRestartGroup.consume(TypographyKt.LocalTypography);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            composer2 = composerStartRestartGroup;
            i3 = 0;
            TextKt.m310TextNvy7gAk(str, modifierSemantics, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, typography.titleSmall, composer2, 0, 0, 131068);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer2 = composerStartRestartGroup;
            i3 = 0;
            composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ShortcutHelperSharedComponentsKt$$ExternalSyntheticLambda27 shortcutHelperSharedComponentsKt$$ExternalSyntheticLambda27 = new ShortcutHelperSharedComponentsKt$$ExternalSyntheticLambda27(i3);
            shortcutHelperSharedComponentsKt$$ExternalSyntheticLambda27.f$0 = boxScope;
            shortcutHelperSharedComponentsKt$$ExternalSyntheticLambda27.f$1 = text;
            shortcutHelperSharedComponentsKt$$ExternalSyntheticLambda27.f$2 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(shortcutHelperSharedComponentsKt$$ExternalSyntheticLambda27);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x03ae  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void ShortcutsSearchBar(kotlin.jvm.functions.Function1 r192, androidx.compose.runtime.Composer r193, int r194) {
        /*
            Method dump skipped, instruction units count: 1071
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyboard.shortcut.ui.composable.ShortcutHelperSharedComponentsKt.ShortcutsSearchBar(kotlin.jvm.functions.Function1, androidx.compose.runtime.Composer, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:49:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void SubCategoryTitle(java.lang.String r21, androidx.compose.ui.Modifier r22, androidx.compose.runtime.Composer r23, int r24, int r25) {
        /*
            Method dump skipped, instruction units count: 217
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyboard.shortcut.ui.composable.ShortcutHelperSharedComponentsKt.SubCategoryTitle(java.lang.String, androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, int, int):void");
    }

    public static final void TitleBar(boolean z, Composer composer, int i, int i2) {
        boolean z2;
        int i3;
        boolean z3;
        String strStringResource;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1492389549);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
            z2 = z;
        } else {
            z2 = z;
            i3 = i | (composerStartRestartGroup.changed(z2) ? 4 : 2);
        }
        int i5 = 1;
        if (composerStartRestartGroup.shouldExecute((i3 & 3) != 2, i3 & 1)) {
            z3 = i4 != 0 ? false : z2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.keyboard.shortcut.ui.composable.TitleBar (ShortcutHelperSharedComponents.kt:397)");
            }
            if (z3) {
                composerStartRestartGroup.startReplaceGroup(1724536442);
                strStringResource = StringResources_androidKt.stringResource(composerStartRestartGroup, R.string.shortcut_helper_customize_mode_title);
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(1724626249);
                strStringResource = StringResources_androidKt.stringResource(composerStartRestartGroup, R.string.shortcut_helper_title);
                composerStartRestartGroup.endReplaceGroup();
            }
            float f = TopAppBarDefaults.TopAppBarExpandedHeight;
            long j = Color.Transparent;
            long j2 = Color.Unspecified;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("androidx.compose.material3.TopAppBarDefaults.centerAlignedTopAppBarColors (AppBar.kt:1627)");
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("androidx.compose.material3.MaterialTheme.<get-colorScheme> (MaterialTheme.kt:122)");
            }
            ColorScheme colorScheme = (ColorScheme) composerStartRestartGroup.consume(ColorSchemeKt.LocalColorScheme);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            TopAppBarColors defaultTopAppBarColors$material3 = TopAppBarDefaults.getDefaultTopAppBarColors$material3(colorScheme);
            TopAppBarColors topAppBarColorsM313copytNS2XkQ = defaultTopAppBarColors$material3.m313copytNS2XkQ(j, j2, j2, j2, j2, defaultTopAppBarColors$material3.subtitleContentColor);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            float f2 = 0;
            FixedDpInsets fixedDpInsetsM147WindowInsetsa9UjIt4 = WindowInsetsKt.m147WindowInsetsa9UjIt4(Dp.m739constructorimpl(f2), Dp.m739constructorimpl(f2), Dp.m739constructorimpl(f2), Dp.m739constructorimpl(f2));
            float fM739constructorimpl = Dp.m739constructorimpl(64);
            ShortcutHelperSharedComponentsKt$$ExternalSyntheticLambda28 shortcutHelperSharedComponentsKt$$ExternalSyntheticLambda28 = new ShortcutHelperSharedComponentsKt$$ExternalSyntheticLambda28(i5);
            shortcutHelperSharedComponentsKt$$ExternalSyntheticLambda28.f$0 = strStringResource;
            VarHandle.storeStoreFence();
            AppBarKt.m243CenterAlignedTopAppBarGHTll3U(ComposableLambdaKt.rememberComposableLambda(-750276616, true, shortcutHelperSharedComponentsKt$$ExternalSyntheticLambda28, composerStartRestartGroup, 54), null, null, null, fM739constructorimpl, fixedDpInsetsM147WindowInsetsa9UjIt4, topAppBarColorsM313copytNS2XkQ, composerStartRestartGroup, 24582);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
            z3 = z2;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ShortcutHelperSharedComponentsKt$$ExternalSyntheticLambda36 shortcutHelperSharedComponentsKt$$ExternalSyntheticLambda36 = new ShortcutHelperSharedComponentsKt$$ExternalSyntheticLambda36();
            shortcutHelperSharedComponentsKt$$ExternalSyntheticLambda36.f$0 = z3;
            shortcutHelperSharedComponentsKt$$ExternalSyntheticLambda36.f$2 = i2;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(shortcutHelperSharedComponentsKt$$ExternalSyntheticLambda36);
        }
    }
}
