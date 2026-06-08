package com.android.systemui.screencapture.record.smallscreen.ui.compose;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.util.DisplayMetrics;
import androidx.compose.animation.AnimatedContentKt;
import androidx.compose.animation.AnimatedContentKt$$ExternalSyntheticOutline0;
import androidx.compose.animation.CrossfadeKt$Crossfade$5$1$$ExternalSyntheticOutline0;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.DarkThemeKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.AspectRatioKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.ColorScheme;
import androidx.compose.material3.ColorSchemeKt;
import androidx.compose.material3.SwitchKt$$ExternalSyntheticOutline0;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.draw.ShadowKt;
import androidx.compose.ui.graphics.AndroidImageBitmap;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.RectangleShapeKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.unit.Dp;
import com.android.systemui.bouncer.ui.composable.ComposableSingletons$PinInputDisplayKt$$ExternalSyntheticOutline0;
import com.android.systemui.screencapture.common.ui.viewmodel.RecentTaskViewModel;
import java.lang.invoke.VarHandle;
import kotlin.Result;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class RecordDetailsAppSelectorKt {
    /* JADX WARN: Multi-variable type inference failed */
    public static final void AppPreview(RecentTaskViewModel recentTaskViewModel, Function0 function0, Modifier modifier, Composer composer, int i) {
        Bitmap bitmap;
        Throwable th;
        ComposeUiNode.Companion companion;
        Bitmap bitmap2;
        float width;
        Object obj;
        Result result;
        Result result2;
        Result result3;
        Composer composerStartRestartGroup = composer.startRestartGroup(73313760);
        int i2 = i | (composerStartRestartGroup.changedInstance(recentTaskViewModel) ? 4 : 2) | (composerStartRestartGroup.changedInstance(function0) ? 32 : 16);
        if (composerStartRestartGroup.shouldExecute((i2 & 147) != 146, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.screencapture.record.smallscreen.ui.compose.AppPreview (RecordDetailsAppSelector.kt:124)");
            }
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(ComposableSingletons$PinInputDisplayKt$$ExternalSyntheticOutline0.m(12, Arrangement.INSTANCE), Alignment.Companion.getCenterHorizontally(), composerStartRestartGroup, 54);
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier);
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
            if (recentTaskViewModel == null || (result3 = (Result) recentTaskViewModel.icon$delegate.getValue()) == null) {
                bitmap = null;
            } else {
                Object objM2650unboximpl = result3.m2650unboximpl();
                if (objM2650unboximpl instanceof Result.Failure) {
                    objM2650unboximpl = null;
                }
                bitmap = (Bitmap) objM2650unboximpl;
            }
            if (bitmap == null) {
                composerStartRestartGroup.startReplaceGroup(-406638364);
                SpacerKt.Spacer(SizeKt.m139size3ABfNKs(Modifier.Companion, Dp.m739constructorimpl(18)), composerStartRestartGroup, 6);
                composerStartRestartGroup.endReplaceGroup();
                companion = companion2;
                th = null;
            } else {
                composerStartRestartGroup.startReplaceGroup(-406576767);
                th = null;
                companion = companion2;
                ImageKt.m46Image5hnEew(new AndroidImageBitmap(bitmap), null, SizeKt.m139size3ABfNKs(Modifier.Companion, Dp.m739constructorimpl(18)), null, composerStartRestartGroup, 432, 248);
                composerStartRestartGroup.endReplaceGroup();
            }
            RoundedCornerShape roundedCornerShapeM181RoundedCornerShape0680j_4 = RoundedCornerShapeKt.m181RoundedCornerShape0680j_4(Dp.m739constructorimpl(20));
            long j = DarkThemeKt.isSystemInDarkTheme(composerStartRestartGroup) ? Color.White : Color.Black;
            Modifier.Companion companion3 = Modifier.Companion;
            Throwable th2 = th;
            ComposeUiNode.Companion companion4 = companion;
            Modifier modifierM41clickableoSLSa3U$default = ClickableKt.m41clickableoSLSa3U$default(ClipKt.clip(ShadowKt.m352shadows4CzXII$default(companion3, Dp.m739constructorimpl(4), roundedCornerShapeM181RoundedCornerShape0680j_4, j, j, 4), roundedCornerShapeM181RoundedCornerShape0680j_4), false, null, null, function0, 15);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("androidx.compose.material3.MaterialTheme.<get-colorScheme> (MaterialTheme.kt:122)");
            }
            ColorScheme colorScheme = (ColorScheme) composerStartRestartGroup.consume(ColorSchemeKt.LocalColorScheme);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            Modifier modifierM32backgroundbw27NRU = BackgroundKt.m32backgroundbw27NRU(modifierM41clickableoSLSa3U$default, colorScheme.surfaceContainer, RectangleShapeKt.RectangleShape);
            if (recentTaskViewModel == null || (result2 = (Result) recentTaskViewModel.thumbnail$delegate.getValue()) == null) {
                bitmap2 = th2;
            } else {
                Object objM2650unboximpl2 = result2.m2650unboximpl();
                if (objM2650unboximpl2 instanceof Result.Failure) {
                    objM2650unboximpl2 = th2;
                }
                bitmap2 = (Bitmap) objM2650unboximpl2;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.screencapture.record.smallscreen.ui.compose.<get-aspectRatio> (RecordDetailsAppSelector.kt:184)");
            }
            if (bitmap2 == 0) {
                composerStartRestartGroup.startReplaceGroup(1744113438);
                DisplayMetrics displayMetrics = ((Resources) composerStartRestartGroup.consume(AndroidCompositionLocals_androidKt.LocalResources)).getDisplayMetrics();
                width = displayMetrics.widthPixels / displayMetrics.heightPixels;
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(1744224666);
                composerStartRestartGroup.endReplaceGroup();
                width = bitmap2.getWidth() / bitmap2.getHeight();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            Modifier modifierAspectRatio$default = AspectRatioKt.aspectRatio$default(modifierM32backgroundbw27NRU, width);
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.TopStart, false);
            int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierAspectRatio$default);
            Function0 constructor2 = companion4.getConstructor();
            if (composerStartRestartGroup.getApplier() == null) {
                ComposablesKt.invalidApplier();
                throw th2;
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor2);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM326constructorimpl2 = Updater.m326constructorimpl(composerStartRestartGroup);
            Function2 function2M2 = CrossfadeKt$Crossfade$5$1$$ExternalSyntheticOutline0.m(companion4, composerM326constructorimpl2, measurePolicyMaybeCachedBoxMeasurePolicy, composerM326constructorimpl2, currentCompositionLocalMap2);
            if (composerM326constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM326constructorimpl2.rememberedValue(), Integer.valueOf(iHashCode2))) {
                AnimatedContentKt$$ExternalSyntheticOutline0.m(iHashCode2, composerM326constructorimpl2, iHashCode2, function2M2);
            }
            Updater.m327setimpl(composerM326constructorimpl2, modifierMaterializeModifier2, companion4.getSetModifier());
            if (recentTaskViewModel == null || (result = (Result) recentTaskViewModel.thumbnail$delegate.getValue()) == null) {
                obj = th2;
            } else {
                Object objM2650unboximpl3 = result.m2650unboximpl();
                if (objM2650unboximpl3 instanceof Result.Failure) {
                    objM2650unboximpl3 = th2;
                }
                obj = (Bitmap) objM2650unboximpl3;
            }
            Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(companion3, 0.0f, 1, th2);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.Companion.getEmpty()) {
                objRememberedValue = new RecordDetailsAppSelectorKt$$ExternalSyntheticLambda5();
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            AnimatedContentKt.AnimatedContent(obj, modifierFillMaxSize$default, (Function1) objRememberedValue, Alignment.Companion.Center, null, null, ComposableSingletons$RecordDetailsAppSelectorKt.f56lambda$1396420836, composerStartRestartGroup, 1576368, 48);
            composerStartRestartGroup = composerStartRestartGroup;
            if (SwitchKt$$ExternalSyntheticOutline0.m(composerStartRestartGroup)) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            RecordDetailsAppSelectorKt$$ExternalSyntheticLambda6 recordDetailsAppSelectorKt$$ExternalSyntheticLambda6 = new RecordDetailsAppSelectorKt$$ExternalSyntheticLambda6();
            recordDetailsAppSelectorKt$$ExternalSyntheticLambda6.f$0 = recentTaskViewModel;
            recordDetailsAppSelectorKt$$ExternalSyntheticLambda6.f$1 = function0;
            recordDetailsAppSelectorKt$$ExternalSyntheticLambda6.f$2 = modifier;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(recordDetailsAppSelectorKt$$ExternalSyntheticLambda6);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x01dd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void RecordDetailsAppSelector(com.android.systemui.screencapture.record.smallscreen.ui.viewmodel.RecordDetailsAppSelectorViewModel r35, kotlin.jvm.functions.Function0 r36, kotlin.jvm.functions.Function1 r37, androidx.compose.ui.Modifier r38, androidx.compose.runtime.Composer r39, int r40) {
        /*
            Method dump skipped, instruction units count: 626
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.screencapture.record.smallscreen.ui.compose.RecordDetailsAppSelectorKt.RecordDetailsAppSelector(com.android.systemui.screencapture.record.smallscreen.ui.viewmodel.RecordDetailsAppSelectorViewModel, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, int):void");
    }
}
