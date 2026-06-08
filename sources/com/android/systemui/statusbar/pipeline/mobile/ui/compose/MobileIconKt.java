package com.android.systemui.statusbar.pipeline.mobile.ui.compose;

import androidx.compose.animation.AnimatedContentKt$$ExternalSyntheticOutline0;
import androidx.compose.animation.CrossfadeKt$Crossfade$5$1$$ExternalSyntheticOutline0;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.BiasAlignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.AndroidBlendMode_androidKt;
import androidx.compose.ui.graphics.BlendModeColorFilter;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.FixedScale;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.res.PainterResources_androidKt;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import lineageos.hardware.LineageHardwareManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class MobileIconKt {
    public static final MobileSignalBarsDimensions mobileSignalFiveBarsDimensions = null;
    public static final MobileSignalBarsDimensions mobileSignalFourBarsDimensions = null;

    static {
        new MobileSignalBarsDimensions(TextUnitKt.getSp(17), TextUnitKt.getSp(2), TextUnitKt.getSp(6), TextUnitKt.getSp(2));
        new MobileSignalBarsDimensions(TextUnitKt.getSp(18.5d), TextUnitKt.getSp(1.5d), TextUnitKt.getSp(4.5d), TextUnitKt.getSp(1.75d));
    }

    /* JADX INFO: renamed from: ActivityIndicators-cf5BqRc, reason: not valid java name */
    public static final void m2588ActivityIndicatorscf5BqRc(boolean z, boolean z2, long j, Modifier modifier, Composer composer, int i) {
        Modifier modifier2;
        Composer composerStartRestartGroup = composer.startRestartGroup(870654088);
        int i2 = i | (composerStartRestartGroup.changed(z) ? 4 : 2) | (composerStartRestartGroup.changed(z2) ? 32 : 16) | (composerStartRestartGroup.changed(j) ? LineageHardwareManager.FEATURE_SUNLIGHT_ENHANCEMENT : 128) | 3072;
        if (composerStartRestartGroup.shouldExecute((i2 & 1171) != 1170, i2 & 1)) {
            modifier2 = Modifier.Companion;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.statusbar.pipeline.mobile.ui.compose.ActivityIndicators (MobileIcon.kt:148)");
            }
            Modifier modifierM128paddingqDBjuR0$default = PaddingKt.m128paddingqDBjuR0$default(SizeKt.m131height3ABfNKs(modifier2, Dp.m739constructorimpl(Dp.m739constructorimpl(8) + ((Density) composerStartRestartGroup.consume(CompositionLocalsKt.getLocalDensity())).mo53toDpGaN1DYA(MobileIconDimensions.ActivityIndicatorSizeSp))), 0.0f, 0.0f, 0.0f, Dp.m739constructorimpl(4), 7, null);
            Alignment.Companion.getClass();
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.TopStart, false);
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM128paddingqDBjuR0$default);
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
            Painter painterPainterResource = PainterResources_androidKt.painterResource(R.drawable.ic_activity_up, composerStartRestartGroup, 0);
            BlendModeColorFilter blendModeColorFilter = new BlendModeColorFilter(new android.graphics.BlendModeColorFilter(ColorKt.m445toArgb8_81llA(j), AndroidBlendMode_androidKt.m406toAndroidBlendModes9anfk8(5)));
            blendModeColorFilter.color = j;
            blendModeColorFilter.blendMode = 5;
            VarHandle.storeStoreFence();
            ContentScale.Companion.getClass();
            float f = z ? 1.0f : 0.0f;
            Modifier modifierM139size3ABfNKs = !z ? SizeKt.m139size3ABfNKs(modifier2, Dp.m739constructorimpl(0)) : modifier2;
            BiasAlignment biasAlignment = Alignment.Companion.TopEnd;
            FixedScale fixedScale = ContentScale.Companion.None;
            ImageKt.Image(painterPainterResource, null, modifierM139size3ABfNKs, biasAlignment, fixedScale, f, blendModeColorFilter, composerStartRestartGroup, 27696, 0);
            Painter painterPainterResource2 = PainterResources_androidKt.painterResource(R.drawable.ic_activity_down, composerStartRestartGroup, 0);
            BlendModeColorFilter blendModeColorFilter2 = new BlendModeColorFilter(new android.graphics.BlendModeColorFilter(ColorKt.m445toArgb8_81llA(j), AndroidBlendMode_androidKt.m406toAndroidBlendModes9anfk8(5)));
            blendModeColorFilter2.color = j;
            blendModeColorFilter2.blendMode = 5;
            VarHandle.storeStoreFence();
            ImageKt.Image(painterPainterResource2, null, !z2 ? SizeKt.m139size3ABfNKs(modifier2, Dp.m739constructorimpl(0)) : modifier2, Alignment.Companion.BottomEnd, fixedScale, z2 ? 1.0f : 0.0f, blendModeColorFilter2, composerStartRestartGroup, 27696, 0);
            composerStartRestartGroup.endNode();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
            modifier2 = modifier;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            MobileIconKt$$ExternalSyntheticLambda0 mobileIconKt$$ExternalSyntheticLambda0 = new MobileIconKt$$ExternalSyntheticLambda0();
            mobileIconKt$$ExternalSyntheticLambda0.f$0 = z;
            mobileIconKt$$ExternalSyntheticLambda0.f$1 = z2;
            mobileIconKt$$ExternalSyntheticLambda0.f$2 = j;
            mobileIconKt$$ExternalSyntheticLambda0.f$3 = modifier2;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(mobileIconKt$$ExternalSyntheticLambda0);
        }
    }
}
