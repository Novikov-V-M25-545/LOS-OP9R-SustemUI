package com.android.systemui.screencapture.sharescreen.largescreen.ui.compose;

import androidx.compose.animation.AnimatedContentKt$$ExternalSyntheticOutline0;
import androidx.compose.animation.CrossfadeKt$Crossfade$5$1$$ExternalSyntheticOutline0;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.ColorScheme;
import androidx.compose.material3.ColorSchemeKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.SurfaceKt;
import androidx.compose.material3.TextKt;
import androidx.compose.material3.Typography;
import androidx.compose.material3.TypographyKt;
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
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.AndroidImageBitmap;
import androidx.compose.ui.graphics.RectangleShapeKt;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.unit.Dp;
import com.android.systemui.screencapture.common.ui.viewmodel.RecentTaskViewModel;
import com.android.systemui.screencapture.sharescreen.largescreen.ui.viewmodel.AudioSwitchViewModel;
import com.android.systemui.screencapture.sharescreen.largescreen.ui.viewmodel.ShareContentListViewModel;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import lineageos.hardware.LineageHardwareManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ShareContentSelectorKt {
    /* JADX WARN: Removed duplicated region for block: B:47:0x0192  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void AudioSwitch(com.android.systemui.screencapture.sharescreen.largescreen.ui.viewmodel.AudioSwitchViewModel r28, com.android.systemui.screencapture.common.ui.viewmodel.RecentTaskViewModel r29, androidx.compose.runtime.Composer r30, int r31) {
        /*
            Method dump skipped, instruction units count: 478
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.screencapture.sharescreen.largescreen.ui.compose.ShareContentSelectorKt.AudioSwitch(com.android.systemui.screencapture.sharescreen.largescreen.ui.viewmodel.AudioSwitchViewModel, com.android.systemui.screencapture.common.ui.viewmodel.RecentTaskViewModel, androidx.compose.runtime.Composer, int):void");
    }

    public static final void DisclaimerText(Composer composer, int i) {
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1386339556);
        if (composerStartRestartGroup.shouldExecute(i != 0, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.screencapture.sharescreen.largescreen.ui.compose.DisclaimerText (ShareContentSelector.kt:130)");
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("androidx.compose.material3.MaterialTheme.<get-typography> (MaterialTheme.kt:130)");
            }
            Typography typography = (Typography) composerStartRestartGroup.consume(TypographyKt.LocalTypography);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            float f = 8;
            composer2 = composerStartRestartGroup;
            TextKt.m310TextNvy7gAk("Disclaimer When you’re sharing your entire screen, anything shown on your screen is recorded. So be careful with things like passwords, payment details, messages, photos, and audio & video.", SizeKt.fillMaxWidth$default(PaddingKt.m128paddingqDBjuR0$default(Modifier.Companion, Dp.m739constructorimpl(f), 0.0f, Dp.m739constructorimpl(f), 0.0f, 10, null), 0.0f, 1, null), 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, typography.labelMedium, composer2, 48, 0, 131068);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ShareContentSelectorKt$$ExternalSyntheticLambda2 shareContentSelectorKt$$ExternalSyntheticLambda2 = new ShareContentSelectorKt$$ExternalSyntheticLambda2();
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(shareContentSelectorKt$$ExternalSyntheticLambda2);
        }
    }

    public static final void ItemPreview(AndroidImageBitmap androidImageBitmap, Modifier modifier, boolean z, Composer composer, int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(-1849664768);
        int i2 = i | (composerStartRestartGroup.changedInstance(androidImageBitmap) ? 4 : 2) | (composerStartRestartGroup.changed(modifier) ? 32 : 16) | (composerStartRestartGroup.changed(z) ? LineageHardwareManager.FEATURE_SUNLIGHT_ENHANCEMENT : 128);
        if (composerStartRestartGroup.shouldExecute((i2 & 147) != 146, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.screencapture.sharescreen.largescreen.ui.compose.ItemPreview (ShareContentSelector.kt:102)");
            }
            Modifier modifierM32backgroundbw27NRU = BackgroundKt.m32backgroundbw27NRU(ClipKt.clip(modifier, RoundedCornerShapeKt.m181RoundedCornerShape0680j_4(Dp.m739constructorimpl(20))), MaterialTheme.getColorScheme(composerStartRestartGroup).surfaceVariant, RectangleShapeKt.RectangleShape);
            Alignment.Companion.getClass();
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.Center, false);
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
            if (z) {
                composerStartRestartGroup.startReplaceGroup(-1569556194);
                if (androidImageBitmap != null) {
                    composerStartRestartGroup.startReplaceGroup(-1569522869);
                    Modifier modifierMatchParentSize = BoxScopeInstance.INSTANCE.matchParentSize(Modifier.Companion);
                    ContentScale.Companion.getClass();
                    ImageKt.m46Image5hnEew(androidImageBitmap, null, modifierMatchParentSize, ContentScale.Companion.Fit, composerStartRestartGroup, (i2 & 14) | 24624, 232);
                } else {
                    composerStartRestartGroup.startReplaceGroup(-1574229816);
                }
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(-1569255835);
                TextKt.m310TextNvy7gAk(StringResources_androidKt.stringResource(composerStartRestartGroup, R.string.screen_share_no_select_app_thumbnail), null, MaterialTheme.getColorScheme(composerStartRestartGroup).primaryContainer, 0L, null, 0L, null, 0L, 0, false, 0, 0, MaterialTheme.getTypography(composerStartRestartGroup).labelMedium, composerStartRestartGroup, 0, 0, 131066);
                composerStartRestartGroup.endReplaceGroup();
            }
            composerStartRestartGroup.endNode();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ShareContentSelectorKt$$ExternalSyntheticLambda5 shareContentSelectorKt$$ExternalSyntheticLambda5 = new ShareContentSelectorKt$$ExternalSyntheticLambda5();
            shareContentSelectorKt$$ExternalSyntheticLambda5.f$0 = androidImageBitmap;
            shareContentSelectorKt$$ExternalSyntheticLambda5.f$1 = modifier;
            shareContentSelectorKt$$ExternalSyntheticLambda5.f$2 = z;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(shareContentSelectorKt$$ExternalSyntheticLambda5);
        }
    }

    public static final void ShareContentSelector(ShareContentListViewModel shareContentListViewModel, AudioSwitchViewModel audioSwitchViewModel, RecentTaskViewModel.Factory factory, Composer composer, int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(579809891);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(shareContentListViewModel) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(audioSwitchViewModel) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= (i & 512) == 0 ? composerStartRestartGroup.changed(factory) : composerStartRestartGroup.changedInstance(factory) ? LineageHardwareManager.FEATURE_SUNLIGHT_ENHANCEMENT : 128;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 147) != 146, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.screencapture.sharescreen.largescreen.ui.compose.ShareContentSelector (ShareContentSelector.kt:59)");
            }
            RecentTaskViewModel recentTaskViewModel = (RecentTaskViewModel) shareContentListViewModel.selectedRecentTaskViewModel$delegate.getValue();
            boolean z = recentTaskViewModel != null;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("androidx.compose.material3.MaterialTheme.<get-colorScheme> (MaterialTheme.kt:122)");
            }
            ColorScheme colorScheme = (ColorScheme) composerStartRestartGroup.consume(ColorSchemeKt.LocalColorScheme);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            long j = colorScheme.surfaceBright;
            RoundedCornerShape roundedCornerShapeM181RoundedCornerShape0680j_4 = RoundedCornerShapeKt.m181RoundedCornerShape0680j_4(Dp.m739constructorimpl(20));
            ShareContentSelectorKt$$ExternalSyntheticLambda0 shareContentSelectorKt$$ExternalSyntheticLambda0 = new ShareContentSelectorKt$$ExternalSyntheticLambda0();
            shareContentSelectorKt$$ExternalSyntheticLambda0.f$0 = audioSwitchViewModel;
            shareContentSelectorKt$$ExternalSyntheticLambda0.f$1 = recentTaskViewModel;
            shareContentSelectorKt$$ExternalSyntheticLambda0.f$2 = shareContentListViewModel;
            shareContentSelectorKt$$ExternalSyntheticLambda0.f$3 = factory;
            shareContentSelectorKt$$ExternalSyntheticLambda0.f$4 = z;
            VarHandle.storeStoreFence();
            SurfaceKt.m300SurfaceT9BRK9s(null, roundedCornerShapeM181RoundedCornerShape0680j_4, j, 0L, 0.0f, 0.0f, ComposableLambdaKt.rememberComposableLambda(-1823433538, true, shareContentSelectorKt$$ExternalSyntheticLambda0, composerStartRestartGroup, 54), composerStartRestartGroup, 12582912, 121);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ShareContentSelectorKt$$ExternalSyntheticLambda1 shareContentSelectorKt$$ExternalSyntheticLambda1 = new ShareContentSelectorKt$$ExternalSyntheticLambda1();
            shareContentSelectorKt$$ExternalSyntheticLambda1.f$0 = shareContentListViewModel;
            shareContentSelectorKt$$ExternalSyntheticLambda1.f$1 = audioSwitchViewModel;
            shareContentSelectorKt$$ExternalSyntheticLambda1.f$2 = factory;
            shareContentSelectorKt$$ExternalSyntheticLambda1.f$3 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(shareContentSelectorKt$$ExternalSyntheticLambda1);
        }
    }
}
