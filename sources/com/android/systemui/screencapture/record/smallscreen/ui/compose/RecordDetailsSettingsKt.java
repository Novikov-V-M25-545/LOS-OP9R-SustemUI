package com.android.systemui.screencapture.record.smallscreen.ui.compose;

import androidx.compose.animation.AnimatedContentKt$$ExternalSyntheticOutline0;
import androidx.compose.animation.CrossfadeKt$Crossfade$5$1$$ExternalSyntheticOutline0;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.ColorScheme;
import androidx.compose.material3.ColorSchemeKt;
import androidx.compose.material3.SurfaceKt;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.unit.Dp;
import com.android.systemui.screencapture.common.ui.viewmodel.DrawableLoaderViewModel;
import com.android.systemui.screencapture.record.smallscreen.ui.viewmodel.RecordDetailsTargetViewModel;
import com.android.systemui.screencapture.record.ui.viewmodel.ScreenCaptureRecordParametersViewModel;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import lineageos.hardware.LineageHardwareManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class RecordDetailsSettingsKt {
    public static final void AppSelectorButton(String str, DrawableLoaderViewModel drawableLoaderViewModel, Function0 function0, Modifier modifier, Composer composer, int i) {
        Function0 function02;
        Composer composerStartRestartGroup = composer.startRestartGroup(703735008);
        int i2 = i | (composerStartRestartGroup.changed(str) ? 4 : 2) | (composerStartRestartGroup.changed(drawableLoaderViewModel) ? 32 : 16) | (composerStartRestartGroup.changedInstance(function0) ? LineageHardwareManager.FEATURE_SUNLIGHT_ENHANCEMENT : 128) | 3072;
        int i3 = 1;
        if (composerStartRestartGroup.shouldExecute((i2 & 1171) != 1170, i2 & 1)) {
            Modifier.Companion companion = Modifier.Companion;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.screencapture.record.smallscreen.ui.compose.AppSelectorButton (RecordDetailsSettings.kt:171)");
            }
            function02 = function0;
            Modifier modifierM41clickableoSLSa3U$default = ClickableKt.m41clickableoSLSa3U$default(companion, false, null, null, function02, 15);
            RecordDetailsSettingsKt$$ExternalSyntheticLambda2 recordDetailsSettingsKt$$ExternalSyntheticLambda2 = new RecordDetailsSettingsKt$$ExternalSyntheticLambda2(i3);
            recordDetailsSettingsKt$$ExternalSyntheticLambda2.f$1 = drawableLoaderViewModel;
            recordDetailsSettingsKt$$ExternalSyntheticLambda2.f$0 = str;
            VarHandle.storeStoreFence();
            SettingsRow(modifierM41clickableoSLSa3U$default, ComposableLambdaKt.rememberComposableLambda(-1554159645, true, recordDetailsSettingsKt$$ExternalSyntheticLambda2, composerStartRestartGroup, 54), composerStartRestartGroup, 48);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier = companion;
        } else {
            function02 = function0;
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            RecordDetailsSettingsKt$$ExternalSyntheticLambda0 recordDetailsSettingsKt$$ExternalSyntheticLambda0 = new RecordDetailsSettingsKt$$ExternalSyntheticLambda0(i3);
            recordDetailsSettingsKt$$ExternalSyntheticLambda0.f$0 = str;
            recordDetailsSettingsKt$$ExternalSyntheticLambda0.f$1 = drawableLoaderViewModel;
            recordDetailsSettingsKt$$ExternalSyntheticLambda0.f$3 = function02;
            recordDetailsSettingsKt$$ExternalSyntheticLambda0.f$2 = modifier;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(recordDetailsSettingsKt$$ExternalSyntheticLambda0);
        }
    }

    public static final void RecordDetailsSettings(ScreenCaptureRecordParametersViewModel screenCaptureRecordParametersViewModel, RecordDetailsTargetViewModel recordDetailsTargetViewModel, DrawableLoaderViewModel drawableLoaderViewModel, Function0 function0, Modifier modifier, Composer composer, int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(1641762904);
        int i2 = i | (composerStartRestartGroup.changedInstance(screenCaptureRecordParametersViewModel) ? 4 : 2) | (composerStartRestartGroup.changedInstance(recordDetailsTargetViewModel) ? 32 : 16) | (composerStartRestartGroup.changed(drawableLoaderViewModel) ? LineageHardwareManager.FEATURE_SUNLIGHT_ENHANCEMENT : 128) | (composerStartRestartGroup.changedInstance(function0) ? LineageHardwareManager.FEATURE_TOUCH_HOVERING : LineageHardwareManager.FEATURE_VIBRATOR);
        int i3 = 0;
        if (composerStartRestartGroup.shouldExecute((i2 & 9363) != 9362, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.screencapture.record.smallscreen.ui.compose.RecordDetailsSettings (RecordDetailsSettings.kt:57)");
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("androidx.compose.material3.MaterialTheme.<get-colorScheme> (MaterialTheme.kt:122)");
            }
            ColorScheme colorScheme = (ColorScheme) composerStartRestartGroup.consume(ColorSchemeKt.LocalColorScheme);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            long j = colorScheme.surface;
            RoundedCornerShape roundedCornerShapeM181RoundedCornerShape0680j_4 = RoundedCornerShapeKt.m181RoundedCornerShape0680j_4(Dp.m739constructorimpl(28));
            RecordDetailsSettingsKt$$ExternalSyntheticLambda0 recordDetailsSettingsKt$$ExternalSyntheticLambda0 = new RecordDetailsSettingsKt$$ExternalSyntheticLambda0(i3);
            recordDetailsSettingsKt$$ExternalSyntheticLambda0.f$0 = recordDetailsTargetViewModel;
            recordDetailsSettingsKt$$ExternalSyntheticLambda0.f$1 = drawableLoaderViewModel;
            recordDetailsSettingsKt$$ExternalSyntheticLambda0.f$2 = screenCaptureRecordParametersViewModel;
            recordDetailsSettingsKt$$ExternalSyntheticLambda0.f$3 = function0;
            VarHandle.storeStoreFence();
            SurfaceKt.m300SurfaceT9BRK9s(modifier, roundedCornerShapeM181RoundedCornerShape0680j_4, j, 0L, 0.0f, 0.0f, ComposableLambdaKt.rememberComposableLambda(300820701, true, recordDetailsSettingsKt$$ExternalSyntheticLambda0, composerStartRestartGroup, 54), composerStartRestartGroup, 12582918, 120);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            RecordDetailsSettingsKt$$ExternalSyntheticLambda1 recordDetailsSettingsKt$$ExternalSyntheticLambda1 = new RecordDetailsSettingsKt$$ExternalSyntheticLambda1();
            recordDetailsSettingsKt$$ExternalSyntheticLambda1.f$0 = screenCaptureRecordParametersViewModel;
            recordDetailsSettingsKt$$ExternalSyntheticLambda1.f$1 = recordDetailsTargetViewModel;
            recordDetailsSettingsKt$$ExternalSyntheticLambda1.f$2 = drawableLoaderViewModel;
            recordDetailsSettingsKt$$ExternalSyntheticLambda1.f$3 = function0;
            recordDetailsSettingsKt$$ExternalSyntheticLambda1.f$4 = modifier;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(recordDetailsSettingsKt$$ExternalSyntheticLambda1);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x007c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void RichSwitch(androidx.compose.runtime.State r18, java.lang.String r19, boolean r20, kotlin.jvm.functions.Function1 r21, androidx.compose.ui.Modifier r22, androidx.compose.runtime.Composer r23, int r24) {
        /*
            Method dump skipped, instruction units count: 227
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.screencapture.record.smallscreen.ui.compose.RecordDetailsSettingsKt.RichSwitch(androidx.compose.runtime.State, java.lang.String, boolean, kotlin.jvm.functions.Function1, androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, int):void");
    }

    public static final void SettingsRow(Modifier modifier, Function3 function3, Composer composer, int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(113417467);
        int i2 = i | (composerStartRestartGroup.changed(modifier) ? 4 : 2);
        if (composerStartRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.screencapture.record.smallscreen.ui.compose.SettingsRow (RecordDetailsSettings.kt:216)");
            }
            Alignment.Companion.getClass();
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(PaddingKt.m125paddingVpY3zN4(SizeKt.m131height3ABfNKs(modifier, Dp.m739constructorimpl(64)), Dp.m739constructorimpl(20), Dp.m739constructorimpl(12)), 0.0f, 1, null);
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.Companion.CenterVertically, composerStartRestartGroup, 48);
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierFillMaxWidth$default);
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
            function3.invoke(RowScopeInstance.INSTANCE, composerStartRestartGroup, 54);
            composerStartRestartGroup.endNode();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            RecordDetailsSettingsKt$$ExternalSyntheticLambda18 recordDetailsSettingsKt$$ExternalSyntheticLambda18 = new RecordDetailsSettingsKt$$ExternalSyntheticLambda18();
            recordDetailsSettingsKt$$ExternalSyntheticLambda18.f$0 = modifier;
            recordDetailsSettingsKt$$ExternalSyntheticLambda18.f$1 = function3;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(recordDetailsSettingsKt$$ExternalSyntheticLambda18);
        }
    }
}
