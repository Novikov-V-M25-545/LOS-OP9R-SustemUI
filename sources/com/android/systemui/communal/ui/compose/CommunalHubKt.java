package com.android.systemui.communal.ui.compose;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.drawable.Icon;
import android.view.IWindowManager;
import androidx.compose.animation.AnimatedContentKt$$ExternalSyntheticOutline0;
import androidx.compose.animation.AnimatedVisibilityKt;
import androidx.compose.animation.CrossfadeKt$Crossfade$5$1$$ExternalSyntheticOutline0;
import androidx.compose.animation.EnterExitTransitionKt;
import androidx.compose.animation.EnterTransitionImpl;
import androidx.compose.animation.ExitTransitionImpl;
import androidx.compose.animation.core.AnimateAsStateKt;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.FocusableKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.AndroidWindowInsets;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.InsetsPaddingValues;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.PaddingValuesImpl;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.layout.WindowInsetsHolder;
import androidx.compose.foundation.lazy.grid.LazyGridState;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.icons.outlined.WidgetsKt;
import androidx.compose.material3.ButtonColors;
import androidx.compose.material3.ButtonDefaults;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.CardColors;
import androidx.compose.material3.CardDefaults;
import androidx.compose.material3.CardKt;
import androidx.compose.material3.ColorScheme;
import androidx.compose.material3.ColorSchemeKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.TextKt;
import androidx.compose.material3.Typography;
import androidx.compose.material3.TypographyKt;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.BiasAlignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.res.PrimitiveResources_androidKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.lifecycle.compose.FlowExtKt;
import androidx.window.core.layout.WindowSizeClass;
import com.android.compose.animation.scene.ContentScope;
import com.android.compose.ui.graphics.painter.DrawablePainterKt;
import com.android.compose.windowsizeclass.WindowSizeClassKt;
import com.android.systemui.communal.domain.model.CommunalContentModel;
import com.android.systemui.communal.shared.model.CommunalContentSize;
import com.android.systemui.communal.ui.compose.CommunalHubKt$WidgetContent$2$1;
import com.android.systemui.communal.ui.compose.Dimensions;
import com.android.systemui.communal.ui.viewmodel.BaseCommunalViewModel;
import com.android.systemui.communal.ui.viewmodel.ResizeableItemFrameViewModel;
import com.android.systemui.communal.util.DensityUtils;
import com.android.systemui.communal.util.WindowSizeUtils;
import com.android.systemui.communal.widgets.WidgetConfigurator;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import lineageos.hardware.LineageHardwareManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class CommunalHubKt {
    public static final void AccessibilityContainer(BaseCommunalViewModel baseCommunalViewModel, Function2 function2, Composer composer, int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(1963144233);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(baseCommunalViewModel) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function2) ? 32 : 16;
        }
        int i3 = 1;
        if (composerStartRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.communal.ui.compose.AccessibilityContainer (CommunalHub.kt:1926)");
            }
            Context context = (Context) composerStartRestartGroup.consume(AndroidCompositionLocals_androidKt.LocalContext);
            MutableState mutableStateCollectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(baseCommunalViewModel.isFocusable(), Boolean.FALSE, composerStartRestartGroup, 48);
            Modifier.Companion companion = Modifier.Companion;
            Modifier modifierWrapContentHeight$default = SizeKt.wrapContentHeight$default(SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null), null, false, 3, null);
            if (((Boolean) mutableStateCollectAsStateWithLifecycle.getValue()).booleanValue() && !baseCommunalViewModel.isEditMode()) {
                Modifier modifierFocusable$default = FocusableKt.focusable$default(companion, ((Boolean) mutableStateCollectAsStateWithLifecycle.getValue()).booleanValue(), null, 2);
                CommunalHubKt$WidgetContent$2$1.AnonymousClass1 anonymousClass1 = new CommunalHubKt$WidgetContent$2$1.AnonymousClass1(i3);
                anonymousClass1.$model = context;
                anonymousClass1.$viewModel = baseCommunalViewModel;
                VarHandle.storeStoreFence();
                modifierWrapContentHeight$default = modifierWrapContentHeight$default.then(SemanticsModifierKt.semantics(modifierFocusable$default, false, anonymousClass1));
            }
            Alignment.Companion.getClass();
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.TopStart, false);
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierWrapContentHeight$default);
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
            function2.invoke(composerStartRestartGroup, Integer.valueOf((i2 >> 3) & 14));
            composerStartRestartGroup.endNode();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            CommunalHubKt$$ExternalSyntheticLambda13 communalHubKt$$ExternalSyntheticLambda13 = new CommunalHubKt$$ExternalSyntheticLambda13(i3);
            communalHubKt$$ExternalSyntheticLambda13.f$1 = baseCommunalViewModel;
            communalHubKt$$ExternalSyntheticLambda13.f$0 = function2;
            communalHubKt$$ExternalSyntheticLambda13.f$2 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(communalHubKt$$ExternalSyntheticLambda13);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:141:0x0292  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void CommunalContent(com.android.systemui.communal.domain.model.CommunalContentModel r24, com.android.systemui.communal.ui.viewmodel.BaseCommunalViewModel r25, android.util.SizeF r26, boolean r27, androidx.compose.ui.Modifier r28, com.android.systemui.communal.widgets.WidgetConfigurator r29, int r30, com.android.systemui.communal.ui.compose.ContentListState r31, android.widget.RemoteViews.InteractionHandler r32, com.android.systemui.communal.ui.view.layout.sections.CommunalAppWidgetSection r33, com.android.systemui.communal.ui.viewmodel.ResizeableItemFrameViewModel r34, com.android.compose.animation.scene.ContentScope r35, boolean r36, androidx.compose.runtime.Composer r37, int r38, int r39) {
        /*
            Method dump skipped, instruction units count: 740
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.communal.ui.compose.CommunalHubKt.CommunalContent(com.android.systemui.communal.domain.model.CommunalContentModel, com.android.systemui.communal.ui.viewmodel.BaseCommunalViewModel, android.util.SizeF, boolean, androidx.compose.ui.Modifier, com.android.systemui.communal.widgets.WidgetConfigurator, int, com.android.systemui.communal.ui.compose.ContentListState, android.widget.RemoteViews$InteractionHandler, com.android.systemui.communal.ui.view.layout.sections.CommunalAppWidgetSection, com.android.systemui.communal.ui.viewmodel.ResizeableItemFrameViewModel, com.android.compose.animation.scene.ContentScope, boolean, androidx.compose.runtime.Composer, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:128:0x0283  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x029e  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0308  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x031f  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0331  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0383  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0385  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x038b  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x03aa  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x03e3  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x03f6  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0413  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0440  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0469  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x04ac  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0549  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x0670  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x07df  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x07ee  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x08cf  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x08e6  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x08f7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void CommunalHub(androidx.compose.ui.Modifier r38, com.android.systemui.communal.ui.viewmodel.BaseCommunalViewModel r39, com.android.systemui.communal.ui.view.layout.sections.CommunalAppWidgetSection r40, android.widget.RemoteViews.InteractionHandler r41, com.android.systemui.statusbar.phone.SystemUIDialogFactory r42, com.android.systemui.communal.widgets.WidgetConfigurator r43, kotlin.jvm.functions.Function0 r44, kotlin.jvm.functions.Function0 r45, com.android.compose.animation.scene.ContentScope r46, androidx.compose.runtime.Composer r47, int r48, int r49) {
        /*
            Method dump skipped, instruction units count: 2352
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.communal.ui.compose.CommunalHubKt.CommunalHub(androidx.compose.ui.Modifier, com.android.systemui.communal.ui.viewmodel.BaseCommunalViewModel, com.android.systemui.communal.ui.view.layout.sections.CommunalAppWidgetSection, android.widget.RemoteViews$InteractionHandler, com.android.systemui.statusbar.phone.SystemUIDialogFactory, com.android.systemui.communal.widgets.WidgetConfigurator, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, com.android.compose.animation.scene.ContentScope, androidx.compose.runtime.Composer, int, int):void");
    }

    public static final long CommunalHub$lambda$11(MutableState mutableState) {
        return ((Offset) mutableState.getValue()).packedValue;
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x02dd  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x02f1  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x033d  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x034c  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0375  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0380  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x038a  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0393  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0399 A[PHI: r10
  0x0399: PHI (r10v21 androidx.compose.foundation.lazy.grid.LazyGridState) = 
  (r10v19 androidx.compose.foundation.lazy.grid.LazyGridState)
  (r10v22 androidx.compose.foundation.lazy.grid.LazyGridState)
 binds: [B:128:0x0397, B:124:0x0390] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:130:0x039b  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x03a6  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x03ac  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x03c9  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x03cf  */
    /* JADX INFO: renamed from: CommunalHubLazyGrid-MGE6UKE, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void m950CommunalHubLazyGridMGE6UKE(java.util.List r32, com.android.systemui.communal.ui.viewmodel.BaseCommunalViewModel r33, androidx.compose.foundation.layout.PaddingValuesImpl r34, androidx.compose.runtime.State r35, int r36, long r37, androidx.compose.foundation.lazy.grid.LazyGridState r39, com.android.systemui.communal.ui.compose.ContentListState r40, kotlin.jvm.functions.Function1 r41, kotlin.jvm.functions.Function1 r42, kotlin.jvm.functions.Function1 r43, com.android.systemui.communal.widgets.WidgetConfigurator r44, android.widget.RemoteViews.InteractionHandler r45, com.android.systemui.communal.ui.view.layout.sections.CommunalAppWidgetSection r46, com.android.compose.animation.scene.ContentScope r47, androidx.compose.runtime.Composer r48, int r49) {
        /*
            Method dump skipped, instruction units count: 1461
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.communal.ui.compose.CommunalHubKt.m950CommunalHubLazyGridMGE6UKE(java.util.List, com.android.systemui.communal.ui.viewmodel.BaseCommunalViewModel, androidx.compose.foundation.layout.PaddingValuesImpl, androidx.compose.runtime.State, int, long, androidx.compose.foundation.lazy.grid.LazyGridState, com.android.systemui.communal.ui.compose.ContentListState, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, com.android.systemui.communal.widgets.WidgetConfigurator, android.widget.RemoteViews$InteractionHandler, com.android.systemui.communal.ui.view.layout.sections.CommunalAppWidgetSection, com.android.compose.animation.scene.ContentScope, androidx.compose.runtime.Composer, int):void");
    }

    public static final void CtaTileInViewModeContent(BaseCommunalViewModel baseCommunalViewModel, Modifier modifier, Composer composer, int i) {
        int i2;
        Modifier modifier2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1975660102);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(baseCommunalViewModel) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(modifier) ? 32 : 16;
        }
        int i3 = 1;
        if (composerStartRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.communal.ui.compose.CtaTileInViewModeContent (CommunalHub.kt:1454)");
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("androidx.compose.material3.MaterialTheme.<get-colorScheme> (MaterialTheme.kt:122)");
            }
            ColorScheme colorScheme = (ColorScheme) composerStartRestartGroup.consume(ColorSchemeKt.LocalColorScheme);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            CardColors cardColorsM253cardColorsro_MJ88 = CardDefaults.m253cardColorsro_MJ88(colorScheme.primary, colorScheme.onPrimary, composerStartRestartGroup);
            IWindowManager iWindowManager = DensityUtils.windowManagerService;
            RoundedCornerShape roundedCornerShapeM182RoundedCornerShapea9UjIt4 = RoundedCornerShapeKt.m182RoundedCornerShapea9UjIt4(DensityUtils.Companion.m960getAdjustedDpu2uoSUM(68), DensityUtils.Companion.m960getAdjustedDpu2uoSUM(34), DensityUtils.Companion.m960getAdjustedDpu2uoSUM(68), DensityUtils.Companion.m960getAdjustedDpu2uoSUM(34));
            CommunalHubKt$$ExternalSyntheticLambda24 communalHubKt$$ExternalSyntheticLambda24 = new CommunalHubKt$$ExternalSyntheticLambda24(i3);
            communalHubKt$$ExternalSyntheticLambda24.f$0 = colorScheme;
            communalHubKt$$ExternalSyntheticLambda24.f$1 = baseCommunalViewModel;
            VarHandle.storeStoreFence();
            modifier2 = modifier;
            CardKt.Card(modifier2, roundedCornerShapeM182RoundedCornerShapea9UjIt4, cardColorsM253cardColorsro_MJ88, null, ComposableLambdaKt.rememberComposableLambda(-2139731156, true, communalHubKt$$ExternalSyntheticLambda24, composerStartRestartGroup, 54), composerStartRestartGroup, ((i2 >> 3) & 14) | 196608, 24);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            modifier2 = modifier;
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            CommunalHubKt$$ExternalSyntheticLambda2 communalHubKt$$ExternalSyntheticLambda2 = new CommunalHubKt$$ExternalSyntheticLambda2(1);
            communalHubKt$$ExternalSyntheticLambda2.f$0 = baseCommunalViewModel;
            communalHubKt$$ExternalSyntheticLambda2.f$1 = modifier2;
            communalHubKt$$ExternalSyntheticLambda2.f$2 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(communalHubKt$$ExternalSyntheticLambda2);
        }
    }

    public static final void DisclaimerBottomSheetContent(Function0 function0, Composer composer, int i) {
        Function0 function02;
        int i2;
        Composer composer2;
        Object obj;
        Composer composerStartRestartGroup = composer.startRestartGroup(31097356);
        int i3 = i | (composerStartRestartGroup.changedInstance(function0) ? 4 : 2);
        if (composerStartRestartGroup.shouldExecute((i3 & 3) != 2, i3 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.communal.ui.compose.DisclaimerBottomSheetContent (CommunalHub.kt:555)");
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("androidx.compose.material3.MaterialTheme.<get-colorScheme> (MaterialTheme.kt:122)");
            }
            ColorScheme colorScheme = (ColorScheme) composerStartRestartGroup.consume(ColorSchemeKt.LocalColorScheme);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            Modifier.Companion companion = Modifier.Companion;
            float f = 32;
            Modifier modifierM125paddingVpY3zN4 = PaddingKt.m125paddingVpY3zN4(SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null), Dp.m739constructorimpl(f), Dp.m739constructorimpl(24));
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getCenter(), Alignment.Companion.getCenterHorizontally(), composerStartRestartGroup, 54);
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM125paddingVpY3zN4);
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
            IconKt.m270Iconww6aTOc(WidgetsKt.getWidgets(), (String) null, SizeKt.m139size3ABfNKs(companion, Dp.m739constructorimpl(f)), colorScheme.primary, composerStartRestartGroup, 432, 0);
            float f2 = 16;
            SpacerKt.Spacer(SizeKt.m131height3ABfNKs(companion, Dp.m739constructorimpl(f2)), composerStartRestartGroup, 6);
            String strStringResource = StringResources_androidKt.stringResource(composerStartRestartGroup, R.string.communal_widgets_disclaimer_title);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("androidx.compose.material3.MaterialTheme.<get-typography> (MaterialTheme.kt:130)");
            }
            Typography typography = (Typography) composerStartRestartGroup.consume(TypographyKt.LocalTypography);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            TextKt.m310TextNvy7gAk(strStringResource, null, colorScheme.onSurface, 0L, null, 0L, TextAlign.m712boximpl(3), 0L, 0, false, 0, 0, typography.headlineMedium, composerStartRestartGroup, 0, 0, 130042);
            SpacerKt.Spacer(SizeKt.m131height3ABfNKs(companion, Dp.m739constructorimpl(f2)), composerStartRestartGroup, 6);
            TextKt.m310TextNvy7gAk(StringResources_androidKt.stringResource(composerStartRestartGroup, R.string.communal_widgets_disclaimer_text), null, colorScheme.onSurfaceVariant, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, composerStartRestartGroup, 0, 0, 262138);
            Modifier modifierM133heightInVpY3zN4$default = SizeKt.m133heightInVpY3zN4$default(SizeKt.m145widthInVpY3zN4$default(PaddingKt.m125paddingVpY3zN4(companion, Dp.m739constructorimpl(26), Dp.m739constructorimpl(f2)), Dp.m739constructorimpl(200), 0.0f, 2), Dp.m739constructorimpl(56), 0.0f, 2, null);
            boolean z = (i3 & 14) == 4;
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (z || objRememberedValue == Composer.Companion.getEmpty()) {
                i2 = 0;
                CommunalHubKt$$ExternalSyntheticLambda26 communalHubKt$$ExternalSyntheticLambda26 = new CommunalHubKt$$ExternalSyntheticLambda26(i2);
                function02 = function0;
                communalHubKt$$ExternalSyntheticLambda26.f$0 = function02;
                VarHandle.storeStoreFence();
                composerStartRestartGroup.updateRememberedValue(communalHubKt$$ExternalSyntheticLambda26);
                obj = communalHubKt$$ExternalSyntheticLambda26;
            } else {
                i2 = 0;
                function02 = function0;
                obj = objRememberedValue;
            }
            Composer composer3 = composerStartRestartGroup;
            ButtonKt.Button((Function0) obj, modifierM133heightInVpY3zN4$default, false, null, null, null, null, null, ComposableSingletons$CommunalHubKt.lambda$878073318, composer3, 805306416, 508);
            composer3.endNode();
            composer2 = composer3;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
                composer2 = composer3;
            }
        } else {
            function02 = function0;
            Composer composer4 = composerStartRestartGroup;
            i2 = 0;
            composer4.skipToGroupEnd();
            composer2 = composer4;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            CommunalHubKt$$ExternalSyntheticLambda27 communalHubKt$$ExternalSyntheticLambda27 = new CommunalHubKt$$ExternalSyntheticLambda27(i2);
            communalHubKt$$ExternalSyntheticLambda27.f$0 = function02;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(communalHubKt$$ExternalSyntheticLambda27);
        }
    }

    public static final void EmptyStateCta(PaddingValuesImpl paddingValuesImpl, BaseCommunalViewModel baseCommunalViewModel, Composer composer, int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(-1754062866);
        int i2 = 2;
        int i3 = (composerStartRestartGroup.changed(paddingValuesImpl) ? 4 : 2) | i | (composerStartRestartGroup.changedInstance(baseCommunalViewModel) ? 32 : 16);
        int i4 = 0;
        if (composerStartRestartGroup.shouldExecute((i3 & 19) != 18, i3 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.communal.ui.compose.EmptyStateCta (CommunalHub.kt:1123)");
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("androidx.compose.material3.MaterialTheme.<get-colorScheme> (MaterialTheme.kt:122)");
            }
            ColorScheme colorScheme = (ColorScheme) composerStartRestartGroup.consume(ColorSchemeKt.LocalColorScheme);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            Modifier.Companion companion = Modifier.Companion;
            Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(companion, 0.0f, 1, null);
            Alignment.Companion.getClass();
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.Center, false);
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierFillMaxSize$default);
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
            getHubDimensions(composerStartRestartGroup);
            IWindowManager iWindowManager = DensityUtils.windowManagerService;
            Modifier modifierPadding = PaddingKt.padding(SizeKt.m131height3ABfNKs(companion, Dp.m739constructorimpl(Dp.m739constructorimpl(114) + DensityUtils.Companion.m960getAdjustedDpu2uoSUM(530))), paddingValuesImpl);
            CardColors cardColorsM253cardColorsro_MJ88 = CardDefaults.m253cardColorsro_MJ88(colorScheme.primary, colorScheme.onPrimary, composerStartRestartGroup);
            RoundedCornerShape roundedCornerShapeM181RoundedCornerShape0680j_4 = RoundedCornerShapeKt.m181RoundedCornerShape0680j_4(DensityUtils.Companion.m960getAdjustedDpu2uoSUM(80));
            CommunalHubKt$$ExternalSyntheticLambda24 communalHubKt$$ExternalSyntheticLambda24 = new CommunalHubKt$$ExternalSyntheticLambda24(i4);
            communalHubKt$$ExternalSyntheticLambda24.f$0 = colorScheme;
            communalHubKt$$ExternalSyntheticLambda24.f$1 = baseCommunalViewModel;
            VarHandle.storeStoreFence();
            CardKt.Card(modifierPadding, roundedCornerShapeM181RoundedCornerShape0680j_4, cardColorsM253cardColorsro_MJ88, null, ComposableLambdaKt.rememberComposableLambda(1122335462, true, communalHubKt$$ExternalSyntheticLambda24, composerStartRestartGroup, 54), composerStartRestartGroup, 196608, 24);
            composerStartRestartGroup.endNode();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            CommunalHubKt$$ExternalSyntheticLambda5 communalHubKt$$ExternalSyntheticLambda5 = new CommunalHubKt$$ExternalSyntheticLambda5(i2);
            communalHubKt$$ExternalSyntheticLambda5.f$1 = paddingValuesImpl;
            communalHubKt$$ExternalSyntheticLambda5.f$2 = baseCommunalViewModel;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(communalHubKt$$ExternalSyntheticLambda5);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x00a4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void HighlightedItem(androidx.compose.ui.Modifier r8, float r9, androidx.compose.runtime.Composer r10, int r11, int r12) {
        /*
            Method dump skipped, instruction units count: 229
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.communal.ui.compose.CommunalHubKt.HighlightedItem(androidx.compose.ui.Modifier, float, androidx.compose.runtime.Composer, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:89:0x010a  */
    /* JADX INFO: renamed from: HorizontalGridWrapper-tOXsyB8, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void m951HorizontalGridWrappertOXsyB8(androidx.compose.foundation.layout.PaddingValuesImpl r19, androidx.compose.foundation.lazy.grid.LazyGridState r20, com.android.systemui.communal.ui.compose.GridDragDropState r21, kotlin.jvm.functions.Function1 r22, float r23, float r24, androidx.compose.ui.Modifier r25, com.android.systemui.communal.ui.compose.CommunalHubKt$$ExternalSyntheticLambda42 r26, androidx.compose.runtime.Composer r27, int r28) {
        /*
            Method dump skipped, instruction units count: 492
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.communal.ui.compose.CommunalHubKt.m951HorizontalGridWrappertOXsyB8(androidx.compose.foundation.layout.PaddingValuesImpl, androidx.compose.foundation.lazy.grid.LazyGridState, com.android.systemui.communal.ui.compose.GridDragDropState, kotlin.jvm.functions.Function1, float, float, androidx.compose.ui.Modifier, com.android.systemui.communal.ui.compose.CommunalHubKt$$ExternalSyntheticLambda42, androidx.compose.runtime.Composer, int):void");
    }

    public static final void ObserveNewWidgetAddedEffect(List list, LazyGridState lazyGridState, BaseCommunalViewModel baseCommunalViewModel, Composer composer, int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1770238181);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(list) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(lazyGridState) ? 32 : 16;
        }
        int i3 = 0;
        if (composerStartRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.communal.ui.compose.ObserveNewWidgetAddedEffect (CommunalHub.kt:658)");
            }
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            Composer.Companion companion = Composer.Companion;
            if (objRememberedValue == companion.getEmpty()) {
                objRememberedValue = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            CoroutineScope coroutineScope = (CoroutineScope) objRememberedValue;
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == companion.getEmpty()) {
                objRememberedValue2 = new ArrayList();
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            List list2 = (List) objRememberedValue2;
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue3 == companion.getEmpty()) {
                objRememberedValue3 = SnapshotStateKt.mutableStateOf$default(Boolean.TRUE);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            MutableState mutableState = (MutableState) objRememberedValue3;
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(list) | composerStartRestartGroup.changedInstance(list2) | ((i2 & 112) == 32) | composerStartRestartGroup.changedInstance(coroutineScope);
            Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue4 == companion.getEmpty()) {
                CommunalHubKt$ObserveNewWidgetAddedEffect$1$1 communalHubKt$ObserveNewWidgetAddedEffect$1$1 = new CommunalHubKt$ObserveNewWidgetAddedEffect$1$1(list, list2, lazyGridState, coroutineScope, mutableState, null);
                composerStartRestartGroup.updateRememberedValue(communalHubKt$ObserveNewWidgetAddedEffect$1$1);
                objRememberedValue4 = communalHubKt$ObserveNewWidgetAddedEffect$1$1;
            }
            EffectsKt.LaunchedEffect(composerStartRestartGroup, list, (Function2) objRememberedValue4);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            CommunalHubKt$$ExternalSyntheticLambda21 communalHubKt$$ExternalSyntheticLambda21 = new CommunalHubKt$$ExternalSyntheticLambda21(i3);
            communalHubKt$$ExternalSyntheticLambda21.f$0 = list;
            communalHubKt$$ExternalSyntheticLambda21.f$1 = lazyGridState;
            communalHubKt$$ExternalSyntheticLambda21.f$2 = baseCommunalViewModel;
            communalHubKt$$ExternalSyntheticLambda21.f$3 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(communalHubKt$$ExternalSyntheticLambda21);
        }
    }

    public static final void ObserveScrollEffect(LazyGridState lazyGridState, BaseCommunalViewModel baseCommunalViewModel, Composer composer, int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1825347584);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(lazyGridState) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(baseCommunalViewModel) ? 32 : 16;
        }
        int i3 = 0;
        if (composerStartRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.communal.ui.compose.ObserveScrollEffect (CommunalHub.kt:600)");
            }
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(baseCommunalViewModel) | ((i2 & 14) == 4);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.Companion.getEmpty()) {
                objRememberedValue = new CommunalHubKt$ObserveScrollEffect$1$1(lazyGridState, baseCommunalViewModel, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            EffectsKt.LaunchedEffect(composerStartRestartGroup, lazyGridState, (Function2) objRememberedValue);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            CommunalHubKt$$ExternalSyntheticLambda13 communalHubKt$$ExternalSyntheticLambda13 = new CommunalHubKt$$ExternalSyntheticLambda13(i3);
            communalHubKt$$ExternalSyntheticLambda13.f$0 = lazyGridState;
            communalHubKt$$ExternalSyntheticLambda13.f$1 = baseCommunalViewModel;
            communalHubKt$$ExternalSyntheticLambda13.f$2 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(communalHubKt$$ExternalSyntheticLambda13);
        }
    }

    public static final void PendingWidgetPlaceholder(CommunalContentModel.WidgetContent.PendingWidget pendingWidget, Modifier modifier, Composer composer, int i) {
        int i2;
        Icon iconCreateWithResource;
        Composer composerStartRestartGroup = composer.startRestartGroup(127270360);
        int i3 = 2;
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(pendingWidget) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(modifier) ? 32 : 16;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.communal.ui.compose.PendingWidgetPlaceholder (CommunalHub.kt:1781)");
            }
            Context context = (Context) composerStartRestartGroup.consume(AndroidCompositionLocals_androidKt.LocalContext);
            Bitmap bitmap = pendingWidget.icon;
            if (bitmap != null) {
                iconCreateWithResource = Icon.createWithBitmap(bitmap);
                iconCreateWithResource.getClass();
            } else {
                iconCreateWithResource = Icon.createWithResource(context, android.R.drawable.sym_def_app_icon);
                iconCreateWithResource.getClass();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("androidx.compose.material3.MaterialTheme.<get-colorScheme> (MaterialTheme.kt:122)");
            }
            ColorScheme colorScheme = (ColorScheme) composerStartRestartGroup.consume(ColorSchemeKt.LocalColorScheme);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            Modifier modifierM32backgroundbw27NRU = BackgroundKt.m32backgroundbw27NRU(modifier, colorScheme.surfaceVariant, RoundedCornerShapeKt.m181RoundedCornerShape0680j_4(PrimitiveResources_androidKt.dimensionResource(android.R.dimen.system_app_widget_background_radius, composerStartRestartGroup, 6)));
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getCenter(), Alignment.Companion.getCenterHorizontally(), composerStartRestartGroup, 54);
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
            Function2 function2M = CrossfadeKt$Crossfade$5$1$$ExternalSyntheticOutline0.m(companion, composerM326constructorimpl, measurePolicyColumnMeasurePolicy, composerM326constructorimpl, currentCompositionLocalMap);
            if (composerM326constructorimpl.getInserting() || !Intrinsics.areEqual(composerM326constructorimpl.rememberedValue(), Integer.valueOf(iHashCode))) {
                AnimatedContentKt$$ExternalSyntheticOutline0.m(iHashCode, composerM326constructorimpl, iHashCode, function2M);
            }
            Updater.m327setimpl(composerM326constructorimpl, modifierMaterializeModifier, companion.getSetModifier());
            ImageKt.Image(DrawablePainterKt.rememberDrawablePainter(iconCreateWithResource.loadDrawable(context), composerStartRestartGroup), StringResources_androidKt.stringResource(composerStartRestartGroup, R.string.icon_description_for_pending_widget), SizeKt.m139size3ABfNKs(Modifier.Companion, Dimensions.IconSize), null, null, 0.0f, null, composerStartRestartGroup, 384, 120);
            composerStartRestartGroup.endNode();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            CommunalHubKt$$ExternalSyntheticLambda13 communalHubKt$$ExternalSyntheticLambda13 = new CommunalHubKt$$ExternalSyntheticLambda13(i3);
            communalHubKt$$ExternalSyntheticLambda13.f$0 = pendingWidget;
            communalHubKt$$ExternalSyntheticLambda13.f$1 = modifier;
            communalHubKt$$ExternalSyntheticLambda13.f$2 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(communalHubKt$$ExternalSyntheticLambda13);
        }
    }

    /* JADX INFO: renamed from: ResizableItemFrameWrapper-iBr3E7A, reason: not valid java name */
    public static final void m952ResizableItemFrameWrapperiBr3E7A(String str, long j, LazyGridState lazyGridState, PaddingValues paddingValues, Arrangement.SpacedAligned spacedAligned, boolean z, int i, int i2, Modifier modifier, Function0 function0, ResizeableItemFrameViewModel resizeableItemFrameViewModel, Function1 function1, Function3 function3, Composer composer, int i3) {
        String str2;
        long j2;
        LazyGridState lazyGridState2;
        Composer composer2;
        Function0 function02 = function0;
        ResizeableItemFrameViewModel resizeableItemFrameViewModel2 = resizeableItemFrameViewModel;
        Function1 function12 = function1;
        Composer composerStartRestartGroup = composer.startRestartGroup(1573358422);
        int i4 = i3 | (composerStartRestartGroup.changed(str) ? 4 : 2) | (composerStartRestartGroup.changed(j) ? 32 : 16) | (composerStartRestartGroup.changed(lazyGridState) ? LineageHardwareManager.FEATURE_SUNLIGHT_ENHANCEMENT : 128) | (composerStartRestartGroup.changed(paddingValues) ? LineageHardwareManager.FEATURE_TOUCH_HOVERING : LineageHardwareManager.FEATURE_VIBRATOR) | (composerStartRestartGroup.changed(spacedAligned) ? LineageHardwareManager.FEATURE_READING_ENHANCEMENT : LineageHardwareManager.FEATURE_DISPLAY_MODES) | (composerStartRestartGroup.changed(z) ? LineageHardwareManager.FEATURE_COLOR_BALANCE : 65536) | (composerStartRestartGroup.changed(i) ? 1048576 : LineageHardwareManager.FEATURE_TOUCHSCREEN_GESTURES) | (composerStartRestartGroup.changed(i2) ? 8388608 : 4194304) | (composerStartRestartGroup.changed(modifier) ? 67108864 : 33554432) | (composerStartRestartGroup.changedInstance(function02) ? 536870912 : 268435456);
        int i5 = 384 | (composerStartRestartGroup.changedInstance(resizeableItemFrameViewModel2) ? 4 : 2) | (composerStartRestartGroup.changedInstance(function12) ? 32 : 16);
        if (composerStartRestartGroup.shouldExecute(((i4 & 306783379) == 306783378 && (i5 & 147) == 146) ? false : true, i4 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.communal.ui.compose.ResizableItemFrameWrapper (CommunalHub.kt:711)");
            }
            composerStartRestartGroup.startReplaceGroup(943240656);
            CommunalHubKt$$ExternalSyntheticLambda27 communalHubKt$$ExternalSyntheticLambda27 = new CommunalHubKt$$ExternalSyntheticLambda27(2);
            communalHubKt$$ExternalSyntheticLambda27.f$0 = function3;
            VarHandle.storeStoreFence();
            int i6 = i4 >> 12;
            int i7 = i5 << 18;
            int i8 = (i6 & 458752) | (i6 & 896) | 100663296 | (i6 & 7168) | (i7 & 3670016) | (i7 & 29360128);
            composer2 = composerStartRestartGroup;
            str2 = str;
            j2 = j;
            lazyGridState2 = lazyGridState;
            ResizeableItemFrameKt.m957ResizableItemFramekAcpLy0(str2, j2, lazyGridState2, paddingValues, spacedAligned, modifier, z, 0.0f, 0.0f, 0L, 0.0f, 0.0f, i, i2, function0, resizeableItemFrameViewModel, function1, ComposableLambdaKt.rememberComposableLambda(415176631, true, communalHubKt$$ExternalSyntheticLambda27, composerStartRestartGroup, 54), composer2, (65534 & i4) | ((i4 >> 9) & 458752) | ((i4 << 3) & 3670016), i8);
            function02 = function0;
            resizeableItemFrameViewModel2 = resizeableItemFrameViewModel;
            function12 = function1;
            composer2.endReplaceGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            str2 = str;
            j2 = j;
            lazyGridState2 = lazyGridState;
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            CommunalHubKt$$ExternalSyntheticLambda53 communalHubKt$$ExternalSyntheticLambda53 = new CommunalHubKt$$ExternalSyntheticLambda53();
            communalHubKt$$ExternalSyntheticLambda53.f$0 = str2;
            communalHubKt$$ExternalSyntheticLambda53.f$1 = j2;
            communalHubKt$$ExternalSyntheticLambda53.f$2 = lazyGridState2;
            communalHubKt$$ExternalSyntheticLambda53.f$3 = paddingValues;
            communalHubKt$$ExternalSyntheticLambda53.f$4 = spacedAligned;
            communalHubKt$$ExternalSyntheticLambda53.f$5 = z;
            communalHubKt$$ExternalSyntheticLambda53.f$6 = i;
            communalHubKt$$ExternalSyntheticLambda53.f$7 = i2;
            communalHubKt$$ExternalSyntheticLambda53.f$8 = modifier;
            communalHubKt$$ExternalSyntheticLambda53.f$9 = function02;
            communalHubKt$$ExternalSyntheticLambda53.f$10 = resizeableItemFrameViewModel2;
            communalHubKt$$ExternalSyntheticLambda53.f$11 = function12;
            communalHubKt$$ExternalSyntheticLambda53.f$12 = function3;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(communalHubKt$$ExternalSyntheticLambda53);
        }
    }

    public static final void ScrollOnUpdatedLiveContentEffect(List list, LazyGridState lazyGridState, Composer composer, int i) {
        List list2;
        LazyGridState lazyGridState2;
        Composer composerStartRestartGroup = composer.startRestartGroup(483517442);
        int i2 = i | (composerStartRestartGroup.changedInstance(list) ? 4 : 2) | (composerStartRestartGroup.changed(lazyGridState) ? 32 : 16);
        int i3 = 1;
        if (composerStartRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.communal.ui.compose.ScrollOnUpdatedLiveContentEffect (CommunalHub.kt:618)");
            }
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            Composer.Companion companion = Composer.Companion;
            if (objRememberedValue == companion.getEmpty()) {
                objRememberedValue = new ArrayList();
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            List list3 = (List) objRememberedValue;
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == companion.getEmpty()) {
                objRememberedValue2 = SnapshotStateKt.mutableStateOf$default(Boolean.TRUE);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            MutableState mutableState = (MutableState) objRememberedValue2;
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(list) | composerStartRestartGroup.changedInstance(list3) | ((i2 & 112) == 32);
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue3 == companion.getEmpty()) {
                list2 = list;
                lazyGridState2 = lazyGridState;
                CommunalHubKt$ScrollOnUpdatedLiveContentEffect$1$1 communalHubKt$ScrollOnUpdatedLiveContentEffect$1$1 = new CommunalHubKt$ScrollOnUpdatedLiveContentEffect$1$1(list2, list3, lazyGridState2, mutableState, null);
                composerStartRestartGroup.updateRememberedValue(communalHubKt$ScrollOnUpdatedLiveContentEffect$1$1);
                objRememberedValue3 = communalHubKt$ScrollOnUpdatedLiveContentEffect$1$1;
            } else {
                list2 = list;
                lazyGridState2 = lazyGridState;
            }
            EffectsKt.LaunchedEffect(composerStartRestartGroup, list2, (Function2) objRememberedValue3);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            list2 = list;
            lazyGridState2 = lazyGridState;
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            CommunalHubKt$$ExternalSyntheticLambda5 communalHubKt$$ExternalSyntheticLambda5 = new CommunalHubKt$$ExternalSyntheticLambda5(i3);
            communalHubKt$$ExternalSyntheticLambda5.f$1 = list2;
            communalHubKt$$ExternalSyntheticLambda5.f$2 = lazyGridState2;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(communalHubKt$$ExternalSyntheticLambda5);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0098  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void SmartspaceContent(android.widget.RemoteViews.InteractionHandler r9, com.android.systemui.communal.domain.model.CommunalContentModel.Smartspace r10, androidx.compose.ui.Modifier r11, androidx.compose.runtime.Composer r12, int r13) {
        /*
            Method dump skipped, instruction units count: 244
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.communal.ui.compose.CommunalHubKt.SmartspaceContent(android.widget.RemoteViews$InteractionHandler, com.android.systemui.communal.domain.model.CommunalContentModel$Smartspace, androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, int):void");
    }

    public static final void Toolbar(boolean z, Function0 function0, Function1 function1, Function1 function12, Function0 function02, Function0 function03, Composer composer, int i) {
        boolean z2;
        Function0 function04;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1489933479);
        int i2 = i | (composerStartRestartGroup.changed(z) ? 4 : 2) | (composerStartRestartGroup.changedInstance(function0) ? 32 : 16) | (composerStartRestartGroup.changedInstance(function02) ? LineageHardwareManager.FEATURE_READING_ENHANCEMENT : LineageHardwareManager.FEATURE_DISPLAY_MODES) | (composerStartRestartGroup.changedInstance(function03) ? LineageHardwareManager.FEATURE_COLOR_BALANCE : 65536);
        if (composerStartRestartGroup.shouldExecute((i2 & 74899) != 74898, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.communal.ui.compose.Toolbar (CommunalHub.kt:1216)");
            }
            if (!z) {
                function12.invoke(null);
            }
            State stateAnimateFloatAsState = AnimateAsStateKt.animateFloatAsState(z ? 1.0f : 0.5f, null, "RemoveButtonAlphaAnimation", null, composerStartRestartGroup, 3072, 22);
            PaddingValues paddingValues = toolbarPadding(composerStartRestartGroup);
            Modifier.Companion companion = Modifier.Companion;
            Modifier modifierPadding = PaddingKt.padding(SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null), paddingValues);
            Alignment.Companion.getClass();
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.TopStart, false);
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierPadding);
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
            String strStringResource = StringResources_androidKt.stringResource(composerStartRestartGroup, R.string.hub_mode_add_widget_button_text);
            BiasAlignment biasAlignment = Alignment.Companion.CenterStart;
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            if (z) {
                function04 = function02;
                composerStartRestartGroup.startReplaceGroup(1654004899);
            } else {
                composerStartRestartGroup.startReplaceGroup(1708674205);
                Modifier modifierAlign = boxScopeInstance.align(companion, biasAlignment);
                CommunalHubKt$$ExternalSyntheticLambda32 communalHubKt$$ExternalSyntheticLambda32 = new CommunalHubKt$$ExternalSyntheticLambda32(0);
                communalHubKt$$ExternalSyntheticLambda32.f$0 = strStringResource;
                VarHandle.storeStoreFence();
                ToolbarButton(!z, function02, modifierAlign, ComposableLambdaKt.rememberComposableLambda(1682874641, true, communalHubKt$$ExternalSyntheticLambda32, composerStartRestartGroup, 54), composerStartRestartGroup, ((i2 >> 9) & 112) | 3072);
                function04 = function02;
                composerStartRestartGroup = composerStartRestartGroup;
            }
            composerStartRestartGroup.endReplaceGroup();
            Modifier modifierAlign2 = boxScopeInstance.align(companion, biasAlignment);
            EnterTransitionImpl enterTransitionImplFadeIn$default = EnterExitTransitionKt.fadeIn$default(null, 3);
            ExitTransitionImpl exitTransitionImplFadeOut$default = EnterExitTransitionKt.fadeOut$default(null, 3);
            CommunalHubKt$$ExternalSyntheticLambda33 communalHubKt$$ExternalSyntheticLambda33 = new CommunalHubKt$$ExternalSyntheticLambda33();
            communalHubKt$$ExternalSyntheticLambda33.f$0 = stateAnimateFloatAsState;
            communalHubKt$$ExternalSyntheticLambda33.f$1 = z;
            communalHubKt$$ExternalSyntheticLambda33.f$2 = function12;
            communalHubKt$$ExternalSyntheticLambda33.f$3 = function0;
            VarHandle.storeStoreFence();
            Composer composer2 = composerStartRestartGroup;
            AnimatedVisibilityKt.AnimatedVisibility(z, modifierAlign2, enterTransitionImplFadeIn$default, exitTransitionImplFadeOut$default, (String) null, ComposableLambdaKt.rememberComposableLambda(545396663, true, communalHubKt$$ExternalSyntheticLambda33, composerStartRestartGroup, 54), composer2, 200064 | (i2 & 14), 16);
            composerStartRestartGroup = composer2;
            z2 = z;
            ToolbarButton(!z2, function03, boxScopeInstance.align(companion, Alignment.Companion.CenterEnd), ComposableSingletons$CommunalHubKt.f19lambda$763302154, composerStartRestartGroup, ((i2 >> 12) & 112) | 3072);
            composerStartRestartGroup.endNode();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            z2 = z;
            function04 = function02;
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            CommunalHubKt$$ExternalSyntheticLambda34 communalHubKt$$ExternalSyntheticLambda34 = new CommunalHubKt$$ExternalSyntheticLambda34();
            communalHubKt$$ExternalSyntheticLambda34.f$0 = z2;
            communalHubKt$$ExternalSyntheticLambda34.f$1 = function0;
            communalHubKt$$ExternalSyntheticLambda34.f$2 = function1;
            communalHubKt$$ExternalSyntheticLambda34.f$3 = function12;
            communalHubKt$$ExternalSyntheticLambda34.f$4 = function04;
            communalHubKt$$ExternalSyntheticLambda34.f$5 = function03;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(communalHubKt$$ExternalSyntheticLambda34);
        }
    }

    public static final void ToolbarButton(boolean z, Function0 function0, Modifier modifier, Function3 function3, Composer composer, int i) {
        int i2;
        boolean z2;
        Modifier modifier2 = modifier;
        Composer composerStartRestartGroup = composer.startRestartGroup(517616038);
        int i3 = 2;
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function0) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changed(modifier2) ? LineageHardwareManager.FEATURE_SUNLIGHT_ENHANCEMENT : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function3) ? LineageHardwareManager.FEATURE_TOUCH_HOVERING : LineageHardwareManager.FEATURE_VIBRATOR;
        }
        int i4 = 1;
        if (composerStartRestartGroup.shouldExecute((i2 & 1171) != 1170, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.communal.ui.compose.ToolbarButton (CommunalHub.kt:1321)");
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("androidx.compose.material3.MaterialTheme.<get-colorScheme> (MaterialTheme.kt:122)");
            }
            ColorScheme colorScheme = (ColorScheme) composerStartRestartGroup.consume(ColorSchemeKt.LocalColorScheme);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            int i5 = i2;
            EnterTransitionImpl enterTransitionImplFadeIn$default = EnterExitTransitionKt.fadeIn$default(null, 3);
            ExitTransitionImpl exitTransitionImplFadeOut$default = EnterExitTransitionKt.fadeOut$default(null, 3);
            CommunalHubKt$$ExternalSyntheticLambda24 communalHubKt$$ExternalSyntheticLambda24 = new CommunalHubKt$$ExternalSyntheticLambda24(i3);
            communalHubKt$$ExternalSyntheticLambda24.f$0 = function0;
            communalHubKt$$ExternalSyntheticLambda24.f$1 = function3;
            VarHandle.storeStoreFence();
            int i6 = (i5 >> 3) & 112;
            AnimatedVisibilityKt.AnimatedVisibility(z, modifier2, enterTransitionImplFadeIn$default, exitTransitionImplFadeOut$default, (String) null, ComposableLambdaKt.rememberComposableLambda(2005554126, true, communalHubKt$$ExternalSyntheticLambda24, composerStartRestartGroup, 54), composerStartRestartGroup, (i5 & 14) | 200064 | i6, 16);
            EnterTransitionImpl enterTransitionImplFadeIn$default2 = EnterExitTransitionKt.fadeIn$default(null, 3);
            ExitTransitionImpl exitTransitionImplFadeOut$default2 = EnterExitTransitionKt.fadeOut$default(null, 3);
            CommunalHubKt$$ExternalSyntheticLambda11 communalHubKt$$ExternalSyntheticLambda11 = new CommunalHubKt$$ExternalSyntheticLambda11(i4);
            communalHubKt$$ExternalSyntheticLambda11.f$0 = colorScheme;
            communalHubKt$$ExternalSyntheticLambda11.f$1 = function0;
            communalHubKt$$ExternalSyntheticLambda11.f$2 = function3;
            VarHandle.storeStoreFence();
            z2 = z;
            modifier2 = modifier;
            AnimatedVisibilityKt.AnimatedVisibility(!z, modifier2, enterTransitionImplFadeIn$default2, exitTransitionImplFadeOut$default2, (String) null, ComposableLambdaKt.rememberComposableLambda(749082231, true, communalHubKt$$ExternalSyntheticLambda11, composerStartRestartGroup, 54), composerStartRestartGroup, i6 | 200064, 16);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            z2 = z;
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            CommunalHubKt$$ExternalSyntheticLambda4 communalHubKt$$ExternalSyntheticLambda4 = new CommunalHubKt$$ExternalSyntheticLambda4(1);
            communalHubKt$$ExternalSyntheticLambda4.f$0 = z2;
            communalHubKt$$ExternalSyntheticLambda4.f$1 = function0;
            communalHubKt$$ExternalSyntheticLambda4.f$2 = modifier2;
            communalHubKt$$ExternalSyntheticLambda4.f$3 = function3;
            communalHubKt$$ExternalSyntheticLambda4.f$4 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(communalHubKt$$ExternalSyntheticLambda4);
        }
    }

    public static final void ToolbarButtonText(String str, Composer composer, int i) {
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(804140571);
        int i2 = i | (composerStartRestartGroup.changed(str) ? 4 : 2);
        if (composerStartRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.communal.ui.compose.ToolbarButtonText (CommunalHub.kt:1304)");
            }
            composerStartRestartGroup.startReplaceGroup(-1175746600);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("androidx.compose.material3.MaterialTheme.<get-typography> (MaterialTheme.kt:130)");
            }
            Typography typography = (Typography) composerStartRestartGroup.consume(TypographyKt.LocalTypography);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            composer2 = composerStartRestartGroup;
            TextKt.m310TextNvy7gAk(str, null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, typography.titleMedium, composer2, i2 & 14, 0, 131070);
            composer2.endReplaceGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            CommunalHubKt$$ExternalSyntheticLambda27 communalHubKt$$ExternalSyntheticLambda27 = new CommunalHubKt$$ExternalSyntheticLambda27(1);
            communalHubKt$$ExternalSyntheticLambda27.f$0 = str;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(communalHubKt$$ExternalSyntheticLambda27);
        }
    }

    public static final void TutorialContent(Modifier modifier, Composer composer, int i) {
        int i2;
        Modifier modifier2;
        Composer composerStartRestartGroup = composer.startRestartGroup(412326112);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(modifier) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.communal.ui.compose.TutorialContent (CommunalHub.kt:1833)");
            }
            modifier2 = modifier;
            CardKt.Card(modifier2, null, null, null, ComposableSingletons$CommunalHubKt.f17lambda$1769929298, composerStartRestartGroup, (i2 & 14) | 196608, 30);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            modifier2 = modifier;
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            CommunalHubKt$$ExternalSyntheticLambda60 communalHubKt$$ExternalSyntheticLambda60 = new CommunalHubKt$$ExternalSyntheticLambda60();
            communalHubKt$$ExternalSyntheticLambda60.f$0 = modifier2;
            communalHubKt$$ExternalSyntheticLambda60.f$1 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(communalHubKt$$ExternalSyntheticLambda60);
        }
    }

    public static final void Umo(BaseCommunalViewModel baseCommunalViewModel, ContentScope contentScope, Modifier modifier, Composer composer, int i) {
        int i2;
        Modifier modifierThen;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1921529810);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(baseCommunalViewModel) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changed(modifier) ? LineageHardwareManager.FEATURE_SUNLIGHT_ENHANCEMENT : 128;
        }
        int i3 = 1;
        if (composerStartRestartGroup.shouldExecute((i2 & 131) != 130, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.communal.ui.compose.Umo (CommunalHub.kt:1842)");
            }
            String strStringResource = StringResources_androidKt.stringResource(composerStartRestartGroup, R.string.accessibility_action_label_umo_show_next);
            String strStringResource2 = StringResources_androidKt.stringResource(composerStartRestartGroup, R.string.accessibility_action_label_umo_show_previous);
            if (baseCommunalViewModel.isEditMode()) {
                modifierThen = modifier;
            } else {
                Modifier.Companion companion = Modifier.Companion;
                CommunalHubKt$Umo$1$1 communalHubKt$Umo$1$1 = new CommunalHubKt$Umo$1$1();
                communalHubKt$Umo$1$1.$showNextActionLabel = strStringResource;
                communalHubKt$Umo$1$1.$showPreviousActionLabel = strStringResource2;
                communalHubKt$Umo$1$1.$viewModel = baseCommunalViewModel;
                VarHandle.storeStoreFence();
                modifierThen = modifier.then(SemanticsModifierKt.semantics(companion, false, communalHubKt$Umo$1$1));
            }
            Alignment.Companion.getClass();
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.TopStart, false);
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierThen);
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
            AnimatedContentKt$$ExternalSyntheticOutline0.m(companion2, composerM326constructorimpl, modifierMaterializeModifier, composerStartRestartGroup, -15367880);
            UmoLegacy(baseCommunalViewModel, modifier, composerStartRestartGroup, ((i2 >> 3) & 112) | (i2 & 14));
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.endNode();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            CommunalHubKt$$ExternalSyntheticLambda21 communalHubKt$$ExternalSyntheticLambda21 = new CommunalHubKt$$ExternalSyntheticLambda21(i3);
            communalHubKt$$ExternalSyntheticLambda21.f$2 = baseCommunalViewModel;
            communalHubKt$$ExternalSyntheticLambda21.f$0 = contentScope;
            communalHubKt$$ExternalSyntheticLambda21.f$1 = modifier;
            communalHubKt$$ExternalSyntheticLambda21.f$3 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(communalHubKt$$ExternalSyntheticLambda21);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00b0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void UmoLegacy(com.android.systemui.communal.ui.viewmodel.BaseCommunalViewModel r10, androidx.compose.ui.Modifier r11, androidx.compose.runtime.Composer r12, int r13) {
        /*
            Method dump skipped, instruction units count: 261
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.communal.ui.compose.CommunalHubKt.UmoLegacy(com.android.systemui.communal.ui.viewmodel.BaseCommunalViewModel, androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, int):void");
    }

    public static final void WidgetConfigureButton(boolean z, CommunalContentModel.WidgetContent.Widget widget, Modifier modifier, WidgetConfigurator widgetConfigurator, Composer composer, int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(2015050074);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(widget) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changed(modifier) ? LineageHardwareManager.FEATURE_SUNLIGHT_ENHANCEMENT : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= (i & LineageHardwareManager.FEATURE_AUTO_CONTRAST) == 0 ? composerStartRestartGroup.changed(widgetConfigurator) : composerStartRestartGroup.changedInstance(widgetConfigurator) ? LineageHardwareManager.FEATURE_TOUCH_HOVERING : LineageHardwareManager.FEATURE_VIBRATOR;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 1171) != 1170, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.communal.ui.compose.WidgetConfigureButton (CommunalHub.kt:1705)");
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("androidx.compose.material3.MaterialTheme.<get-colorScheme> (MaterialTheme.kt:122)");
            }
            ColorScheme colorScheme = (ColorScheme) composerStartRestartGroup.consume(ColorSchemeKt.LocalColorScheme);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.Companion.getEmpty()) {
                objRememberedValue = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            EnterTransitionImpl enterTransitionImplFadeIn$default = EnterExitTransitionKt.fadeIn$default(null, 3);
            ExitTransitionImpl exitTransitionImplFadeOut$default = EnterExitTransitionKt.fadeOut$default(null, 3);
            IWindowManager iWindowManager = DensityUtils.windowManagerService;
            Modifier modifierM124padding3ABfNKs = PaddingKt.m124padding3ABfNKs(modifier, DensityUtils.Companion.m960getAdjustedDpu2uoSUM(16));
            CommunalHubKt$$ExternalSyntheticLambda3 communalHubKt$$ExternalSyntheticLambda3 = new CommunalHubKt$$ExternalSyntheticLambda3();
            communalHubKt$$ExternalSyntheticLambda3.f$0 = colorScheme;
            communalHubKt$$ExternalSyntheticLambda3.f$1 = (CoroutineScope) objRememberedValue;
            communalHubKt$$ExternalSyntheticLambda3.f$2 = widgetConfigurator;
            communalHubKt$$ExternalSyntheticLambda3.f$3 = widget;
            VarHandle.storeStoreFence();
            AnimatedVisibilityKt.AnimatedVisibility(z, modifierM124padding3ABfNKs, enterTransitionImplFadeIn$default, exitTransitionImplFadeOut$default, (String) null, ComposableLambdaKt.rememberComposableLambda(-635566206, true, communalHubKt$$ExternalSyntheticLambda3, composerStartRestartGroup, 54), composerStartRestartGroup, (i2 & 14) | 200064, 16);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            CommunalHubKt$$ExternalSyntheticLambda4 communalHubKt$$ExternalSyntheticLambda4 = new CommunalHubKt$$ExternalSyntheticLambda4(0);
            communalHubKt$$ExternalSyntheticLambda4.f$0 = z;
            communalHubKt$$ExternalSyntheticLambda4.f$1 = widget;
            communalHubKt$$ExternalSyntheticLambda4.f$2 = modifier;
            communalHubKt$$ExternalSyntheticLambda4.f$3 = widgetConfigurator;
            communalHubKt$$ExternalSyntheticLambda4.f$4 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(communalHubKt$$ExternalSyntheticLambda4);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:137:0x026d  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x03da  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0450  */
    /* JADX WARN: Type inference failed for: r18v0 */
    /* JADX WARN: Type inference failed for: r18v1 */
    /* JADX WARN: Type inference failed for: r18v2 */
    /* JADX WARN: Type inference failed for: r18v3 */
    /* JADX WARN: Type inference failed for: r18v4 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v28 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void WidgetContent(com.android.systemui.communal.ui.viewmodel.BaseCommunalViewModel r33, com.android.systemui.communal.domain.model.CommunalContentModel.WidgetContent.Widget r34, android.util.SizeF r35, boolean r36, com.android.systemui.communal.widgets.WidgetConfigurator r37, androidx.compose.ui.Modifier r38, int r39, com.android.systemui.communal.ui.compose.ContentListState r40, com.android.systemui.communal.ui.view.layout.sections.CommunalAppWidgetSection r41, com.android.systemui.communal.ui.viewmodel.ResizeableItemFrameViewModel r42, boolean r43, androidx.compose.runtime.Composer r44, int r45, int r46) {
        /*
            Method dump skipped, instruction units count: 1193
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.communal.ui.compose.CommunalHubKt.WidgetContent(com.android.systemui.communal.ui.viewmodel.BaseCommunalViewModel, com.android.systemui.communal.domain.model.CommunalContentModel$WidgetContent$Widget, android.util.SizeF, boolean, com.android.systemui.communal.widgets.WidgetConfigurator, androidx.compose.ui.Modifier, int, com.android.systemui.communal.ui.compose.ContentListState, com.android.systemui.communal.ui.view.layout.sections.CommunalAppWidgetSection, com.android.systemui.communal.ui.viewmodel.ResizeableItemFrameViewModel, boolean, androidx.compose.runtime.Composer, int, int):void");
    }

    public static final String access$keyAtIndexIfEditable(int i, List list) {
        if (i < 0 || i >= list.size()) {
            return null;
        }
        CommunalContentModel communalContentModel = (CommunalContentModel) list.get(i);
        communalContentModel.getClass();
        if (communalContentModel instanceof CommunalContentModel.WidgetContent) {
            return ((CommunalContentModel) list.get(i)).getKey();
        }
        return null;
    }

    public static final float dp(CommunalContentSize.FixedSize fixedSize) {
        int iOrdinal = fixedSize.ordinal();
        if (iOrdinal == 0) {
            PaddingValuesImpl paddingValuesImpl = Dimensions.ButtonPadding;
            IWindowManager iWindowManager = DensityUtils.windowManagerService;
            return DensityUtils.Companion.m960getAdjustedDpu2uoSUM(530);
        }
        if (iOrdinal == 1) {
            PaddingValuesImpl paddingValuesImpl2 = Dimensions.ButtonPadding;
            IWindowManager iWindowManager2 = DensityUtils.windowManagerService;
            return Dp.m739constructorimpl(Dp.m739constructorimpl(DensityUtils.Companion.m960getAdjustedDpu2uoSUM(530) - Dimensions.Companion.m954getItemSpacingD9Ej5fM()) / 2);
        }
        if (iOrdinal != 2) {
            throw new NoWhenBranchMatchedException();
        }
        PaddingValuesImpl paddingValuesImpl3 = Dimensions.ButtonPadding;
        IWindowManager iWindowManager3 = DensityUtils.windowManagerService;
        return Dp.m739constructorimpl(Dp.m739constructorimpl(DensityUtils.Companion.m960getAdjustedDpu2uoSUM(530) - Dp.m739constructorimpl(2 * Dimensions.Companion.m954getItemSpacingD9Ej5fM())) / 3);
    }

    public static final ButtonColors filledButtonColors(Composer composer) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart("com.android.systemui.communal.ui.compose.filledButtonColors (CommunalHub.kt:1370)");
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart("androidx.compose.material3.MaterialTheme.<get-colorScheme> (MaterialTheme.kt:122)");
        }
        ColorScheme colorScheme = (ColorScheme) composer.consume(ColorSchemeKt.LocalColorScheme);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        float f = ButtonDefaults.SmallStartPadding;
        ButtonColors buttonColorsM249buttonColorsro_MJ88 = ButtonDefaults.m249buttonColorsro_MJ88(colorScheme.primary, colorScheme.onPrimary, composer, 12);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return buttonColorsM249buttonColorsro_MJ88;
    }

    public static final Dimensions getHubDimensions(Composer composer) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart("com.android.systemui.communal.ui.compose.<get-hubDimensions> (CommunalHub.kt:552)");
        }
        Context context = (Context) composer.consume(AndroidCompositionLocals_androidKt.LocalContext);
        Configuration configuration = (Configuration) composer.consume(AndroidCompositionLocals_androidKt.LocalConfiguration);
        Dimensions dimensions = new Dimensions();
        dimensions.context = context;
        dimensions.config = configuration;
        VarHandle.storeStoreFence();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return dimensions;
    }

    public static final boolean isCompactWindow(Composer composer) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart("com.android.systemui.communal.ui.compose.isCompactWindow (CommunalHub.kt:2078)");
        }
        boolean zChanged = composer.changed((WindowSizeClass) composer.consume(WindowSizeClassKt.LocalWindowSizeClass));
        Object objRememberedValue = composer.rememberedValue();
        if (zChanged || objRememberedValue == Composer.Companion.getEmpty()) {
            objRememberedValue = Boolean.valueOf(!r0.isAtLeastBreakpoint(600, 480));
            composer.updateRememberedValue(objRememberedValue);
        }
        boolean zBooleanValue = ((Boolean) objRememberedValue).booleanValue();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return zBooleanValue;
    }

    public static final boolean isMediumWindow(Composer composer) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart("com.android.systemui.communal.ui.compose.isMediumWindow (CommunalHub.kt:2090)");
        }
        WindowSizeClass windowSizeClass = (WindowSizeClass) composer.consume(WindowSizeClassKt.LocalWindowSizeClass);
        boolean zChanged = composer.changed(windowSizeClass);
        Object objRememberedValue = composer.rememberedValue();
        if (zChanged || objRememberedValue == Composer.Companion.getEmpty()) {
            int i = windowSizeClass.minWidthDp;
            objRememberedValue = Boolean.valueOf((i >= 600 && i < 840) || (windowSizeClass.isHeightAtLeastBreakpoint(480) && !windowSizeClass.isHeightAtLeastBreakpoint(900)));
            composer.updateRememberedValue(objRememberedValue);
        }
        boolean zBooleanValue = ((Boolean) objRememberedValue).booleanValue();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return zBooleanValue;
    }

    /* JADX INFO: renamed from: nonScalableTextSize-8Feqmps, reason: not valid java name */
    public static final long m953nonScalableTextSize8Feqmps(float f, Composer composer) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart("com.android.systemui.communal.ui.compose.nonScalableTextSize (CommunalHub.kt:1972)");
        }
        long jMo60toSp0xMU5do = ((Density) composer.consume(CompositionLocalsKt.getLocalDensity())).mo60toSp0xMU5do(f);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return jMo60toSp0xMU5do;
    }

    public static final PaddingValues toolbarPadding(Composer composer) {
        composer.startReplaceGroup(376913517);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart("com.android.systemui.communal.ui.compose.toolbarPadding (CommunalHub.kt:2115)");
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart("androidx.compose.foundation.layout.<get-displayCutout> (WindowInsets.android.kt:150)");
        }
        WindowInsetsHolder.Companion companion = WindowInsetsHolder.Companion;
        AndroidWindowInsets androidWindowInsets = WindowInsetsHolder.Companion.current(composer).displayCutout;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart("androidx.compose.foundation.layout.asPaddingValues (WindowInsets.kt:220)");
        }
        InsetsPaddingValues insetsPaddingValues = new InsetsPaddingValues(androidWindowInsets, (Density) composer.consume(CompositionLocalsKt.getLocalDensity()));
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        float fMo115calculateTopPaddingD9Ej5fM = insetsPaddingValues.mo115calculateTopPaddingD9Ej5fM();
        PaddingValuesImpl paddingValuesImpl = Dimensions.ButtonPadding;
        IWindowManager iWindowManager = DensityUtils.windowManagerService;
        float fM960getAdjustedDpu2uoSUM = DensityUtils.Companion.m960getAdjustedDpu2uoSUM(12);
        if (fMo115calculateTopPaddingD9Ej5fM < fM960getAdjustedDpu2uoSUM) {
            fMo115calculateTopPaddingD9Ej5fM = fM960getAdjustedDpu2uoSUM;
        }
        float fM739constructorimpl = Dp.m739constructorimpl(fMo115calculateTopPaddingD9Ej5fM);
        Dimensions hubDimensions = getHubDimensions(composer);
        float fM960getAdjustedDpu2uoSUM2 = WindowSizeUtils.getWindowSizeCategory(hubDimensions.context) == WindowSizeUtils.WindowSizeCategory.TABLET ? hubDimensions.config.orientation == 2 ? DensityUtils.Companion.m960getAdjustedDpu2uoSUM(18) : DensityUtils.Companion.m960getAdjustedDpu2uoSUM(12) : DensityUtils.Companion.m960getAdjustedDpu2uoSUM(9);
        getHubDimensions(composer);
        float fM739constructorimpl2 = Dp.m739constructorimpl(0);
        boolean zChanged = composer.changed(fM739constructorimpl) | composer.changed(fM960getAdjustedDpu2uoSUM2) | composer.changed(fM739constructorimpl2);
        Object objRememberedValue = composer.rememberedValue();
        if (zChanged || objRememberedValue == Composer.Companion.getEmpty()) {
            objRememberedValue = new PaddingValuesImpl(fM960getAdjustedDpu2uoSUM2, fM739constructorimpl, fM960getAdjustedDpu2uoSUM2, fM739constructorimpl2);
            composer.updateRememberedValue(objRememberedValue);
        }
        PaddingValues paddingValues = (PaddingValues) objRememberedValue;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
        return paddingValues;
    }
}
