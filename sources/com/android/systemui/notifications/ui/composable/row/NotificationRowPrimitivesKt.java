package com.android.systemui.notifications.ui.composable.row;

import androidx.compose.animation.AnimatedContentKt$$ExternalSyntheticOutline0;
import androidx.compose.animation.CrossfadeKt$Crossfade$5$1$$ExternalSyntheticOutline0;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.ColorScheme;
import androidx.compose.material3.ColorSchemeKt;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.BiasAlignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.AndroidBlendMode_androidKt;
import androidx.compose.ui.graphics.BlendModeColorFilter;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.res.PainterResources_androidKt;
import androidx.compose.ui.unit.Dp;
import com.android.compose.animation.scene.ContentScope;
import com.android.compose.animation.scene.ElementKey;
import com.android.compose.theme.AndroidColorScheme;
import com.android.compose.theme.AndroidColorSchemeKt;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import lineageos.hardware.LineageHardwareManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class NotificationRowPrimitivesKt {
    public static final void BundleIcon(Integer num, boolean z, Modifier modifier, Composer composer, int i) {
        Modifier modifierM32backgroundbw27NRU;
        Composer composerStartRestartGroup = composer.startRestartGroup(-344267386);
        int i2 = (composerStartRestartGroup.changed(num) ? 4 : 2) | i;
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changed(modifier) ? LineageHardwareManager.FEATURE_SUNLIGHT_ENHANCEMENT : 128;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 147) != 146, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.notifications.ui.composable.row.BundleIcon (NotificationRowPrimitives.kt:70)");
            }
            long j = ((AndroidColorScheme) composerStartRestartGroup.consume(AndroidColorSchemeKt.LocalAndroidColorScheme)).surfaceEffect2;
            if (z) {
                modifierM32backgroundbw27NRU = BackgroundKt.m32backgroundbw27NRU(SizeKt.m139size3ABfNKs(modifier, Dp.m739constructorimpl(40)), j, RoundedCornerShapeKt.CircleShape);
            } else {
                float f = 24;
                modifierM32backgroundbw27NRU = BackgroundKt.m32backgroundbw27NRU(SizeKt.m139size3ABfNKs(modifier, Dp.m739constructorimpl(f)), j, RoundedCornerShapeKt.m182RoundedCornerShapea9UjIt4(Dp.m739constructorimpl(f), Dp.m739constructorimpl(f), Dp.m739constructorimpl(f), Dp.m739constructorimpl(f)));
            }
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
            composerStartRestartGroup.startReplaceGroup(972176641);
            Painter painterPainterResource = PainterResources_androidKt.painterResource(num.intValue(), composerStartRestartGroup, i2 & 14);
            BiasAlignment biasAlignment = Alignment.Companion.Center;
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            Modifier modifierAlign = z ? boxScopeInstance.align(SizeKt.fillMaxSize(Modifier.Companion, 0.5f), biasAlignment) : boxScopeInstance.align(PaddingKt.m124padding3ABfNKs(Modifier.Companion, Dp.m739constructorimpl(2)), biasAlignment);
            ContentScale.Companion.getClass();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("androidx.compose.material3.MaterialTheme.<get-colorScheme> (MaterialTheme.kt:122)");
            }
            ColorScheme colorScheme = (ColorScheme) composerStartRestartGroup.consume(ColorSchemeKt.LocalColorScheme);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            long j2 = colorScheme.primary;
            BlendModeColorFilter blendModeColorFilter = new BlendModeColorFilter(new android.graphics.BlendModeColorFilter(ColorKt.m445toArgb8_81llA(j2), AndroidBlendMode_androidKt.m406toAndroidBlendModes9anfk8(5)));
            blendModeColorFilter.color = j2;
            blendModeColorFilter.blendMode = 5;
            VarHandle.storeStoreFence();
            ImageKt.Image(painterPainterResource, null, modifierAlign, null, ContentScale.Companion.Fit, 0.0f, blendModeColorFilter, composerStartRestartGroup, 24624, 40);
            if (AnimatedContentKt$$ExternalSyntheticOutline0.m(composerStartRestartGroup)) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            NotificationRowPrimitivesKt$$ExternalSyntheticLambda8 notificationRowPrimitivesKt$$ExternalSyntheticLambda8 = new NotificationRowPrimitivesKt$$ExternalSyntheticLambda8();
            notificationRowPrimitivesKt$$ExternalSyntheticLambda8.f$0 = num;
            notificationRowPrimitivesKt$$ExternalSyntheticLambda8.f$1 = z;
            notificationRowPrimitivesKt$$ExternalSyntheticLambda8.f$2 = modifier;
            notificationRowPrimitivesKt$$ExternalSyntheticLambda8.f$3 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(notificationRowPrimitivesKt$$ExternalSyntheticLambda8);
        }
    }

    /* JADX INFO: renamed from: Chevron-cf5BqRc, reason: not valid java name */
    public static final void m2340Chevroncf5BqRc(ContentScope contentScope, boolean z, long j, Modifier modifier, Composer composer, int i) {
        int i2;
        ContentScope contentScope2;
        Modifier modifier2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1560805051);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(contentScope) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changed(j) ? LineageHardwareManager.FEATURE_SUNLIGHT_ENHANCEMENT : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changed(modifier) ? LineageHardwareManager.FEATURE_TOUCH_HOVERING : LineageHardwareManager.FEATURE_VIBRATOR;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 1171) != 1170, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.notifications.ui.composable.row.Chevron (NotificationRowPrimitives.kt:158)");
            }
            ElementKey elementKey = NotificationRowPrimitives$Elements.Chevron;
            NotificationRowPrimitivesKt$$ExternalSyntheticLambda1 notificationRowPrimitivesKt$$ExternalSyntheticLambda1 = new NotificationRowPrimitivesKt$$ExternalSyntheticLambda1();
            notificationRowPrimitivesKt$$ExternalSyntheticLambda1.f$0 = z;
            notificationRowPrimitivesKt$$ExternalSyntheticLambda1.f$1 = j;
            VarHandle.storeStoreFence();
            contentScope2 = contentScope;
            modifier2 = modifier;
            contentScope2.ElementWithValues(elementKey, modifier2, ComposableLambdaKt.rememberComposableLambda(-1114857226, true, notificationRowPrimitivesKt$$ExternalSyntheticLambda1, composerStartRestartGroup, 54), composerStartRestartGroup, ((i2 >> 6) & 112) | 390 | ((i2 << 9) & 7168));
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            contentScope2 = contentScope;
            modifier2 = modifier;
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            NotificationRowPrimitivesKt$$ExternalSyntheticLambda2 notificationRowPrimitivesKt$$ExternalSyntheticLambda2 = new NotificationRowPrimitivesKt$$ExternalSyntheticLambda2();
            notificationRowPrimitivesKt$$ExternalSyntheticLambda2.f$0 = contentScope2;
            notificationRowPrimitivesKt$$ExternalSyntheticLambda2.f$1 = z;
            notificationRowPrimitivesKt$$ExternalSyntheticLambda2.f$2 = j;
            notificationRowPrimitivesKt$$ExternalSyntheticLambda2.f$3 = modifier2;
            notificationRowPrimitivesKt$$ExternalSyntheticLambda2.f$4 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(notificationRowPrimitivesKt$$ExternalSyntheticLambda2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:79:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01e7  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0200  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void ExpansionControl(com.android.compose.animation.scene.ContentScope r32, boolean r33, java.lang.Integer r34, androidx.compose.ui.Modifier r35, androidx.compose.runtime.Composer r36, int r37) {
        /*
            Method dump skipped, instruction units count: 555
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.notifications.ui.composable.row.NotificationRowPrimitivesKt.ExpansionControl(com.android.compose.animation.scene.ContentScope, boolean, java.lang.Integer, androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, int):void");
    }

    public static final void PillBackground(ContentScope contentScope, Modifier modifier, Composer composer, int i) {
        int i2;
        ContentScope contentScope2;
        Modifier modifier2;
        Composer composerStartRestartGroup = composer.startRestartGroup(521805410);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(contentScope) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(modifier) ? 32 : 16;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.notifications.ui.composable.row.PillBackground (NotificationRowPrimitives.kt:141)");
            }
            long j = ((AndroidColorScheme) composerStartRestartGroup.consume(AndroidColorSchemeKt.LocalAndroidColorScheme)).surfaceEffect3;
            ElementKey elementKey = NotificationRowPrimitives$Elements.PillBackground;
            NotificationRowPrimitivesKt$$ExternalSyntheticLambda3 notificationRowPrimitivesKt$$ExternalSyntheticLambda3 = new NotificationRowPrimitivesKt$$ExternalSyntheticLambda3();
            notificationRowPrimitivesKt$$ExternalSyntheticLambda3.f$0 = j;
            VarHandle.storeStoreFence();
            contentScope2 = contentScope;
            modifier2 = modifier;
            contentScope2.ElementWithValues(elementKey, modifier2, ComposableLambdaKt.rememberComposableLambda(-1166912559, true, notificationRowPrimitivesKt$$ExternalSyntheticLambda3, composerStartRestartGroup, 54), composerStartRestartGroup, (i2 & 112) | 390 | ((i2 << 9) & 7168));
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            contentScope2 = contentScope;
            modifier2 = modifier;
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            NotificationRowPrimitivesKt$$ExternalSyntheticLambda4 notificationRowPrimitivesKt$$ExternalSyntheticLambda4 = new NotificationRowPrimitivesKt$$ExternalSyntheticLambda4();
            notificationRowPrimitivesKt$$ExternalSyntheticLambda4.f$0 = contentScope2;
            notificationRowPrimitivesKt$$ExternalSyntheticLambda4.f$1 = modifier2;
            notificationRowPrimitivesKt$$ExternalSyntheticLambda4.f$2 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(notificationRowPrimitivesKt$$ExternalSyntheticLambda4);
        }
    }
}
