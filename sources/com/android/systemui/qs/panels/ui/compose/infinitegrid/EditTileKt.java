package com.android.systemui.qs.panels.ui.compose.infinitegrid;

import androidx.compose.animation.AnimatedContentKt;
import androidx.compose.animation.AnimatedContentKt$$ExternalSyntheticOutline0;
import androidx.compose.animation.AnimatedVisibilityKt;
import androidx.compose.animation.AnimationModifierKt;
import androidx.compose.animation.CrossfadeKt$Crossfade$5$1$$ExternalSyntheticOutline0;
import androidx.compose.animation.EnterExitTransitionKt;
import androidx.compose.animation.EnterTransitionImpl;
import androidx.compose.animation.ExitTransitionImpl;
import androidx.compose.foundation.ScrollState;
import androidx.compose.foundation.layout.AndroidWindowInsets;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.FixedDpInsets;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.UnionInsets;
import androidx.compose.foundation.layout.WindowInsetsHolder;
import androidx.compose.foundation.layout.WindowInsetsKt;
import androidx.compose.foundation.layout.WindowInsetsPaddingKt;
import androidx.compose.foundation.layout.WindowInsetsPaddingKt$consumeWindowInsets$2;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.foundation.text.InlineTextContent;
import androidx.compose.material3.AndroidMenu_androidKt;
import androidx.compose.material3.AppBarKt;
import androidx.compose.material3.ColorScheme;
import androidx.compose.material3.ColorSchemeKt;
import androidx.compose.material3.ContentColorKt;
import androidx.compose.material3.IconButtonColors;
import androidx.compose.material3.IconButtonDefaults;
import androidx.compose.material3.IconButtonKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.ScaffoldKt;
import androidx.compose.material3.TextKt;
import androidx.compose.material3.TopAppBarColors;
import androidx.compose.material3.TopAppBarDefaults;
import androidx.compose.material3.Typography;
import androidx.compose.material3.TypographyKt;
import androidx.compose.material3.internal.TextFieldImplKt$$ExternalSyntheticOutline0;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.DynamicProvidableCompositionLocal;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.StaticProvidableCompositionLocal;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.modifier.ProvidableModifierLocal;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.InspectableValueKt;
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.res.PainterResources_androidKt;
import androidx.compose.ui.res.PrimitiveResources_androidKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.Placeholder;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.compose.ui.unit.TextUnitKt;
import com.android.compose.theme.AndroidColorScheme;
import com.android.compose.theme.AndroidColorSchemeKt;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.common.shared.model.Text;
import com.android.systemui.compose.modifiers.SysuiTestTagKt;
import com.android.systemui.qs.panels.ui.compose.EditTileListState;
import com.android.systemui.qs.panels.ui.compose.selection.MutableSelectionState;
import com.android.systemui.qs.panels.ui.compose.selection.PlacementEvent;
import com.android.systemui.qs.panels.ui.viewmodel.InfiniteGridSnapshotViewModel;
import com.android.systemui.qs.shared.model.TileCategory;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import lineageos.hardware.LineageHardwareManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class EditTileKt {
    public static final void AnimatedAvailableTilesGrid(List list, EditTileListState editTileListState, MutableSelectionState mutableSelectionState, boolean z, Function1 function1, Modifier modifier, Composer composer, int i) {
        Modifier modifier2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1253029313);
        int i2 = i | (composerStartRestartGroup.changedInstance(list) ? 4 : 2) | (composerStartRestartGroup.changedInstance(editTileListState) ? 32 : 16) | (composerStartRestartGroup.changed(mutableSelectionState) ? LineageHardwareManager.FEATURE_SUNLIGHT_ENHANCEMENT : 128) | (composerStartRestartGroup.changed(z) ? LineageHardwareManager.FEATURE_TOUCH_HOVERING : LineageHardwareManager.FEATURE_VIBRATOR) | (composerStartRestartGroup.changedInstance(function1) ? LineageHardwareManager.FEATURE_COLOR_BALANCE : 65536) | 1572864;
        if (composerStartRestartGroup.shouldExecute((599187 & i2) != 599186, i2 & 1)) {
            modifier2 = Modifier.Companion;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.qs.panels.ui.compose.infinitegrid.AnimatedAvailableTilesGrid (EditTile.kt:747)");
            }
            Modifier modifierAnimateContentSize$default = AnimationModifierKt.animateContentSize$default(SizeKt.m135requiredHeightInVpY3zN4$default(SizeKt.fillMaxWidth$default(modifier2, 0.0f, 1, null), EditModeTileDefaults.AvailableTilesGridMinHeight, 0.0f, 2));
            Alignment.Companion.getClass();
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.TopStart, false);
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierAnimateContentSize$default);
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
            EnterTransitionImpl enterTransitionImplFadeIn$default = EnterExitTransitionKt.fadeIn$default(null, 3);
            ExitTransitionImpl exitTransitionImplFadeOut$default = EnterExitTransitionKt.fadeOut$default(null, 3);
            EditTileKt$$ExternalSyntheticLambda1 editTileKt$$ExternalSyntheticLambda1 = new EditTileKt$$ExternalSyntheticLambda1(1);
            editTileKt$$ExternalSyntheticLambda1.f$1 = modifier2;
            editTileKt$$ExternalSyntheticLambda1.f$4 = list;
            editTileKt$$ExternalSyntheticLambda1.f$2 = mutableSelectionState;
            editTileKt$$ExternalSyntheticLambda1.f$0 = editTileListState;
            editTileKt$$ExternalSyntheticLambda1.f$3 = function1;
            VarHandle.storeStoreFence();
            AnimatedVisibilityKt.AnimatedVisibility(z, (Modifier) null, enterTransitionImplFadeIn$default, exitTransitionImplFadeOut$default, (String) null, ComposableLambdaKt.rememberComposableLambda(1903174557, true, editTileKt$$ExternalSyntheticLambda1, composerStartRestartGroup, 54), composerStartRestartGroup, ((i2 >> 9) & 14) | 200064, 18);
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
            EditTileKt$$ExternalSyntheticLambda26 editTileKt$$ExternalSyntheticLambda26 = new EditTileKt$$ExternalSyntheticLambda26();
            editTileKt$$ExternalSyntheticLambda26.f$0 = list;
            editTileKt$$ExternalSyntheticLambda26.f$1 = editTileListState;
            editTileKt$$ExternalSyntheticLambda26.f$2 = mutableSelectionState;
            editTileKt$$ExternalSyntheticLambda26.f$3 = z;
            editTileKt$$ExternalSyntheticLambda26.f$5 = function1;
            editTileKt$$ExternalSyntheticLambda26.f$6 = modifier2;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(editTileKt$$ExternalSyntheticLambda26);
        }
    }

    /* JADX INFO: renamed from: AppIconText-uDo3WH8, reason: not valid java name */
    public static final void m2528AppIconTextuDo3WH8(Icon.Loaded loaded, AnnotatedString annotatedString, long j, Modifier modifier, Composer composer, int i) {
        Composer composer2;
        Modifier modifier2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-637776886);
        int i2 = i | (composerStartRestartGroup.changed(loaded) ? 32 : 16) | (composerStartRestartGroup.changed(annotatedString) ? LineageHardwareManager.FEATURE_SUNLIGHT_ENHANCEMENT : 128) | (composerStartRestartGroup.changed(j) ? LineageHardwareManager.FEATURE_TOUCH_HOVERING : LineageHardwareManager.FEATURE_VIBRATOR) | 24576;
        int i3 = 1;
        if (composerStartRestartGroup.shouldExecute((i2 & 9363) != 9362, i2 & 1)) {
            Modifier.Companion companion = Modifier.Companion;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.qs.panels.ui.compose.infinitegrid.AppIconText (EditTile.kt:1280)");
            }
            long jPack = TextUnitKt.pack(PrimitiveResources_androidKt.dimensionResource(R.dimen.qs_edit_mode_app_icon, composerStartRestartGroup, 0), 4294967296L);
            boolean z = (i2 & 112) == 32;
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (z || objRememberedValue == Composer.Companion.getEmpty()) {
                Placeholder placeholder = new Placeholder(4, jPack, jPack);
                EditTileKt$$ExternalSyntheticLambda29 editTileKt$$ExternalSyntheticLambda29 = new EditTileKt$$ExternalSyntheticLambda29(i3);
                editTileKt$$ExternalSyntheticLambda29.f$0 = loaded;
                VarHandle.storeStoreFence();
                Pair pair = new Pair("appIcon", new InlineTextContent(placeholder, ComposableLambdaKt.composableLambdaInstance(1232115651, true, editTileKt$$ExternalSyntheticLambda29)));
                objRememberedValue = Collections.singletonMap(pair.getFirst(), pair.getSecond());
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            Map map = (Map) objRememberedValue;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("androidx.compose.material3.MaterialTheme.<get-typography> (MaterialTheme.kt:130)");
            }
            Typography typography = (Typography) composerStartRestartGroup.consume(TypographyKt.LocalTypography);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            TextStyle textStyleM683copyp1EtxEg$default = TextStyle.m683copyp1EtxEg$default(typography.labelMedium, 0L, 0L, null, null, 0L, 0L, null, 12582911);
            Alignment.Companion.getClass();
            composer2 = composerStartRestartGroup;
            TextKt.m311TextZ58ophY(annotatedString, BoxScopeInstance.INSTANCE.align(companion, Alignment.Companion.TopCenter), j, 0L, 0L, TextAlign.m712boximpl(3), 0L, 2, false, 2, 0, map, null, textStyleM683copyp1EtxEg$default, composer2, ((i2 >> 6) & 14) | ((i2 >> 3) & 896), 24960, 175096);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier2 = companion;
        } else {
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
            modifier2 = modifier;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            EditTileKt$$ExternalSyntheticLambda59 editTileKt$$ExternalSyntheticLambda59 = new EditTileKt$$ExternalSyntheticLambda59();
            editTileKt$$ExternalSyntheticLambda59.f$1 = loaded;
            editTileKt$$ExternalSyntheticLambda59.f$2 = annotatedString;
            editTileKt$$ExternalSyntheticLambda59.f$3 = j;
            editTileKt$$ExternalSyntheticLambda59.f$4 = modifier2;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(editTileKt$$ExternalSyntheticLambda59);
        }
    }

    public static final void AutoScrollGrid(EditTileListState editTileListState, ScrollState scrollState, PaddingValues paddingValues, Composer composer, int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(-1082946662);
        int i2 = 2;
        int i3 = i | (composerStartRestartGroup.changedInstance(editTileListState) ? 4 : 2) | (composerStartRestartGroup.changed(scrollState) ? 32 : 16) | (composerStartRestartGroup.changed(paddingValues) ? LineageHardwareManager.FEATURE_SUNLIGHT_ENHANCEMENT : 128);
        if (composerStartRestartGroup.shouldExecute((i3 & 147) != 146, i3 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.qs.panels.ui.compose.infinitegrid.AutoScrollGrid (EditTile.kt:542)");
            }
            Density density = (Density) composerStartRestartGroup.consume(CompositionLocalsKt.getLocalDensity());
            boolean zChanged = composerStartRestartGroup.changed(density);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue == Composer.Companion.getEmpty()) {
                objRememberedValue = new Pair(Integer.valueOf(density.mo52roundToPx0680j_4(paddingValues.mo115calculateTopPaddingD9Ej5fM())), Integer.valueOf(density.mo52roundToPx0680j_4(paddingValues.mo112calculateBottomPaddingD9Ej5fM())));
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            Pair pair = (Pair) objRememberedValue;
            int iIntValue = ((Number) pair.component1()).intValue();
            int iIntValue2 = ((Number) pair.component2()).intValue();
            int i4 = i3 & 112;
            boolean zChanged2 = composerStartRestartGroup.changed(editTileListState) | (i4 == 32) | composerStartRestartGroup.changed(iIntValue) | composerStartRestartGroup.changed(iIntValue2);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (zChanged2 || objRememberedValue2 == Composer.Companion.getEmpty()) {
                EditTileKt$$ExternalSyntheticLambda23 editTileKt$$ExternalSyntheticLambda23 = new EditTileKt$$ExternalSyntheticLambda23();
                editTileKt$$ExternalSyntheticLambda23.f$0 = editTileListState;
                editTileKt$$ExternalSyntheticLambda23.f$1 = iIntValue;
                editTileKt$$ExternalSyntheticLambda23.f$2 = scrollState;
                editTileKt$$ExternalSyntheticLambda23.f$3 = iIntValue2;
                VarHandle.storeStoreFence();
                objRememberedValue2 = SnapshotStateKt.derivedStateOf(editTileKt$$ExternalSyntheticLambda23);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            State state = (State) objRememberedValue2;
            Integer num = (Integer) state.getValue();
            boolean zChanged3 = composerStartRestartGroup.changed(state) | (i4 == 32);
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (zChanged3 || objRememberedValue3 == Composer.Companion.getEmpty()) {
                objRememberedValue3 = new EditTileKt$AutoScrollGrid$2$1(state, scrollState, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            EffectsKt.LaunchedEffect(composerStartRestartGroup, num, (Function2) objRememberedValue3);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            EditTileKt$$ExternalSyntheticLambda6 editTileKt$$ExternalSyntheticLambda6 = new EditTileKt$$ExternalSyntheticLambda6(i2);
            editTileKt$$ExternalSyntheticLambda6.f$0 = editTileListState;
            editTileKt$$ExternalSyntheticLambda6.f$1 = scrollState;
            editTileKt$$ExternalSyntheticLambda6.f$2 = paddingValues;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(editTileKt$$ExternalSyntheticLambda6);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:122:0x0378  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01ac  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void AvailableTileGrid(java.util.List r30, com.android.systemui.qs.panels.ui.compose.selection.MutableSelectionState r31, int r32, kotlin.jvm.functions.Function1 r33, com.android.systemui.qs.panels.ui.compose.DragAndDropState r34, androidx.compose.runtime.Composer r35, int r36) {
        /*
            Method dump skipped, instruction units count: 1277
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.panels.ui.compose.infinitegrid.EditTileKt.AvailableTileGrid(java.util.List, com.android.systemui.qs.panels.ui.compose.selection.MutableSelectionState, int, kotlin.jvm.functions.Function1, com.android.systemui.qs.panels.ui.compose.DragAndDropState, androidx.compose.runtime.Composer, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x023c  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x027b  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x02cf  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x02f5  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0308  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0321  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0329  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x03e8  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x053e  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x0544  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01cf  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void AvailableTileGridCell(com.android.systemui.qs.panels.ui.viewmodel.EditTileViewModel r37, com.android.systemui.qs.panels.ui.compose.DragAndDropState r38, com.android.systemui.qs.panels.ui.compose.selection.MutableSelectionState r39, kotlin.jvm.functions.Function1 r40, androidx.compose.ui.Modifier r41, androidx.compose.runtime.Composer r42, int r43) {
        /*
            Method dump skipped, instruction units count: 1390
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.panels.ui.compose.infinitegrid.EditTileKt.AvailableTileGridCell(com.android.systemui.qs.panels.ui.viewmodel.EditTileViewModel, com.android.systemui.qs.panels.ui.compose.DragAndDropState, com.android.systemui.qs.panels.ui.compose.selection.MutableSelectionState, kotlin.jvm.functions.Function1, androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, int):void");
    }

    public static final void CategoryHeader(TileCategory tileCategory, Modifier modifier, Composer composer, int i) {
        int i2;
        String strStringResource;
        Composer composerStartRestartGroup = composer.startRestartGroup(-476934284);
        int i3 = i | (composerStartRestartGroup.changed(tileCategory.ordinal()) ? 4 : 2);
        if (composerStartRestartGroup.shouldExecute((i3 & 19) != 18, i3 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.qs.panels.ui.compose.infinitegrid.CategoryHeader (EditTile.kt:1146)");
            }
            Alignment.Companion.getClass();
            Arrangement arrangement = Arrangement.INSTANCE;
            float fM739constructorimpl = Dp.m739constructorimpl(8);
            arrangement.getClass();
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.m96spacedBy0680j_4(fM739constructorimpl), Alignment.Companion.CenterVertically, composerStartRestartGroup, 54);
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
            IconKt.m269Iconww6aTOc(PainterResources_androidKt.painterResource(tileCategory.getIconId(), composerStartRestartGroup, 0), (String) null, (Modifier) null, MaterialTheme.getColorScheme(composerStartRestartGroup).onSurface, composerStartRestartGroup, 48, 4);
            Text label = tileCategory.getLabel();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.common.ui.compose.load (TextExt.kt:30)");
            }
            if (label instanceof Text.Loaded) {
                composerStartRestartGroup.startReplaceGroup(-722729046);
                composerStartRestartGroup.endReplaceGroup();
                strStringResource = ((Text.Loaded) label).text;
            } else {
                if (!(label instanceof Text.Resource)) {
                    throw TextFieldImplKt$$ExternalSyntheticOutline0.m(composerStartRestartGroup, -722730232);
                }
                composerStartRestartGroup.startReplaceGroup(-722727975);
                strStringResource = StringResources_androidKt.stringResource(composerStartRestartGroup, ((Text.Resource) label).res);
                composerStartRestartGroup.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            if (strStringResource == null) {
                strStringResource = "";
            }
            i2 = 2;
            TextKt.m310TextNvy7gAk(strStringResource, null, MaterialTheme.getColorScheme(composerStartRestartGroup).onSurface, 0L, null, 0L, null, 0L, 0, false, 0, 0, MaterialTheme.getTypography(composerStartRestartGroup).titleMediumEmphasized, composerStartRestartGroup, 0, 0, 131066);
            composerStartRestartGroup = composerStartRestartGroup;
            composerStartRestartGroup.endNode();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            i2 = 2;
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            EditTileKt$$ExternalSyntheticLambda30 editTileKt$$ExternalSyntheticLambda30 = new EditTileKt$$ExternalSyntheticLambda30(i2);
            editTileKt$$ExternalSyntheticLambda30.f$0 = tileCategory;
            editTileKt$$ExternalSyntheticLambda30.f$1 = modifier;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(editTileKt$$ExternalSyntheticLambda30);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x023b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void CurrentTilesGrid(com.android.systemui.qs.panels.ui.compose.EditTileListState r21, com.android.systemui.qs.panels.ui.compose.selection.MutableSelectionState r22, kotlin.jvm.functions.Function1 r23, androidx.compose.runtime.Composer r24, int r25) {
        /*
            Method dump skipped, instruction units count: 729
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.panels.ui.compose.infinitegrid.EditTileKt.CurrentTilesGrid(com.android.systemui.qs.panels.ui.compose.EditTileListState, com.android.systemui.qs.panels.ui.compose.selection.MutableSelectionState, kotlin.jvm.functions.Function1, androidx.compose.runtime.Composer, int):void");
    }

    public static final void CurrentTilesGridHeader(EditTileListState editTileListState, MutableSelectionState mutableSelectionState, Modifier modifier, Composer composer, int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(-527118632);
        int i2 = i | (composerStartRestartGroup.changedInstance(editTileListState) ? 4 : 2) | (composerStartRestartGroup.changed(mutableSelectionState) ? 32 : 16);
        int i3 = 1;
        if (composerStartRestartGroup.shouldExecute((i2 & 147) != 146, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.qs.panels.ui.compose.infinitegrid.CurrentTilesGridHeader (EditTile.kt:615)");
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.qs.panels.ui.compose.infinitegrid.rememberEditModeState (EditTile.kt:593)");
            }
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            Composer.Companion companion = Composer.Companion;
            if (objRememberedValue == companion.getEmpty()) {
                objRememberedValue = SnapshotStateKt.mutableStateOf$default(EditModeHeaderState.Idle);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            MutableState mutableState = (MutableState) objRememberedValue;
            Boolean boolValueOf = Boolean.valueOf(editTileListState.getDragInProgress());
            Boolean boolValueOf2 = Boolean.valueOf(mutableSelectionState.getSelection() != null);
            Boolean boolValueOf3 = Boolean.valueOf(mutableSelectionState.getPlacementEnabled());
            boolean z = (((i2 & 112) ^ 48) > 32 && composerStartRestartGroup.changed(mutableSelectionState)) || (i2 & 48) == 32;
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (z || objRememberedValue2 == companion.getEmpty()) {
                objRememberedValue2 = new EditTileKt$rememberEditModeState$1$1(mutableState, mutableSelectionState, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            EffectsKt.LaunchedEffect(boolValueOf, boolValueOf2, boolValueOf3, (Function2) objRememberedValue2, composerStartRestartGroup);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            EditModeHeaderState editModeHeaderState = (EditModeHeaderState) mutableState.getValue();
            Alignment.Companion.getClass();
            AnimatedContentKt.AnimatedContent(editModeHeaderState, modifier, null, Alignment.Companion.Center, "QSEditHeader", null, ComposableSingletons$EditTileKt.lambda$1196673478, composerStartRestartGroup, 1600560, 36);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            EditTileKt$$ExternalSyntheticLambda6 editTileKt$$ExternalSyntheticLambda6 = new EditTileKt$$ExternalSyntheticLambda6(i3);
            editTileKt$$ExternalSyntheticLambda6.f$0 = editTileListState;
            editTileKt$$ExternalSyntheticLambda6.f$2 = mutableSelectionState;
            editTileKt$$ExternalSyntheticLambda6.f$1 = modifier;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(editTileKt$$ExternalSyntheticLambda6);
        }
    }

    public static final void DefaultEditTileGrid(EditTileListState editTileListState, List list, InfiniteGridSnapshotViewModel infiniteGridSnapshotViewModel, SnapshotStateList snapshotStateList, Modifier modifier, ScrollState scrollState, Function0 function0, Function1 function1, Composer composer, int i) {
        int i2;
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(585034983);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(editTileListState) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(list) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(infiniteGridSnapshotViewModel) ? LineageHardwareManager.FEATURE_SUNLIGHT_ENHANCEMENT : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changed(snapshotStateList) ? LineageHardwareManager.FEATURE_TOUCH_HOVERING : LineageHardwareManager.FEATURE_VIBRATOR;
        }
        if ((i & 24576) == 0) {
            i2 |= composerStartRestartGroup.changed(modifier) ? LineageHardwareManager.FEATURE_READING_ENHANCEMENT : LineageHardwareManager.FEATURE_DISPLAY_MODES;
        }
        if ((196608 & i) == 0) {
            i2 |= composerStartRestartGroup.changed(scrollState) ? LineageHardwareManager.FEATURE_COLOR_BALANCE : 65536;
        }
        if ((1572864 & i) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function0) ? 1048576 : LineageHardwareManager.FEATURE_TOUCHSCREEN_GESTURES;
        }
        if ((12582912 & i) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function1) ? 8388608 : 4194304;
        }
        if (composerStartRestartGroup.shouldExecute((4793491 & i2) != 4793490, i2 & 1)) {
            composerStartRestartGroup.startDefaults();
            if ((i & 1) != 0 && !composerStartRestartGroup.getDefaultsInvalid()) {
                composerStartRestartGroup.skipToGroupEnd();
            }
            composerStartRestartGroup.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.qs.panels.ui.compose.infinitegrid.DefaultEditTileGrid (EditTile.kt:404)");
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.qs.panels.ui.compose.selection.rememberSelectionState (MutableSelectionState.kt:36)");
            }
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            Composer.Companion companion = Composer.Companion;
            Object obj = objRememberedValue;
            if (objRememberedValue == companion.getEmpty()) {
                MutableSelectionState mutableSelectionState = new MutableSelectionState();
                mutableSelectionState.selection$delegate = SnapshotStateKt.mutableStateOf$default(null);
                mutableSelectionState.placementEnabled$delegate = SnapshotStateKt.mutableStateOf$default(Boolean.FALSE);
                mutableSelectionState.placementEvent$delegate = SnapshotStateKt.mutableStateOf$default(null);
                VarHandle.storeStoreFence();
                composerStartRestartGroup.updateRememberedValue(mutableSelectionState);
                obj = mutableSelectionState;
            }
            MutableSelectionState mutableSelectionState2 = (MutableSelectionState) obj;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            PlacementEvent placementEvent = (PlacementEvent) mutableSelectionState2.placementEvent$delegate.getValue();
            boolean zChanged = composerStartRestartGroup.changed(mutableSelectionState2) | composerStartRestartGroup.changedInstance(editTileListState) | ((i2 & 29360128) == 8388608);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue2 == companion.getEmpty()) {
                objRememberedValue2 = new EditTileKt$DefaultEditTileGrid$3$1(mutableSelectionState2, editTileListState, function1, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            EffectsKt.LaunchedEffect(composerStartRestartGroup, placementEvent, (Function2) objRememberedValue2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("androidx.compose.foundation.layout.<get-displayCutout> (WindowInsets.android.kt:150)");
            }
            WindowInsetsHolder.Companion companion2 = WindowInsetsHolder.Companion;
            AndroidWindowInsets androidWindowInsets = WindowInsetsHolder.Companion.current(composerStartRestartGroup).displayCutout;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            ProvidableModifierLocal providableModifierLocal = WindowInsetsPaddingKt.ModifierLocalConsumedWindowInsets;
            Function1 function12 = InspectableValueKt.NoInspectorInfo;
            WindowInsetsPaddingKt$consumeWindowInsets$2 windowInsetsPaddingKt$consumeWindowInsets$2 = new WindowInsetsPaddingKt$consumeWindowInsets$2(0);
            windowInsetsPaddingKt$consumeWindowInsets$2.$insets = androidWindowInsets;
            VarHandle.storeStoreFence();
            Modifier modifierSysuiResTag = SysuiTestTagKt.sysuiResTag(ComposedModifierKt.composed(modifier, windowInsetsPaddingKt$consumeWindowInsets$2), "EditModeRoot");
            long j = Color.Transparent;
            EditTileKt$$ExternalSyntheticLambda0 editTileKt$$ExternalSyntheticLambda0 = new EditTileKt$$ExternalSyntheticLambda0();
            editTileKt$$ExternalSyntheticLambda0.f$0 = function0;
            editTileKt$$ExternalSyntheticLambda0.f$1 = infiniteGridSnapshotViewModel;
            editTileKt$$ExternalSyntheticLambda0.f$2 = snapshotStateList;
            editTileKt$$ExternalSyntheticLambda0.f$3 = mutableSelectionState2;
            VarHandle.storeStoreFence();
            ComposableLambda composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(900963235, true, editTileKt$$ExternalSyntheticLambda0, composerStartRestartGroup, 54);
            EditTileKt$$ExternalSyntheticLambda1 editTileKt$$ExternalSyntheticLambda1 = new EditTileKt$$ExternalSyntheticLambda1(0);
            editTileKt$$ExternalSyntheticLambda1.f$0 = editTileListState;
            editTileKt$$ExternalSyntheticLambda1.f$1 = scrollState;
            editTileKt$$ExternalSyntheticLambda1.f$2 = mutableSelectionState2;
            editTileKt$$ExternalSyntheticLambda1.f$3 = function1;
            editTileKt$$ExternalSyntheticLambda1.f$4 = list;
            VarHandle.storeStoreFence();
            Composer composer3 = composerStartRestartGroup;
            ScaffoldKt.m284ScaffoldTvnljyQ(modifierSysuiResTag, composableLambdaRememberComposableLambda, null, null, null, 0, j, 0L, null, ComposableLambdaKt.rememberComposableLambda(33169528, true, editTileKt$$ExternalSyntheticLambda1, composerStartRestartGroup, 54), composer3, 806879280);
            composer2 = composer3;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
                composer2 = composer3;
            }
        } else {
            Composer composer4 = composerStartRestartGroup;
            composer4.skipToGroupEnd();
            composer2 = composer4;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            EditTileKt$$ExternalSyntheticLambda2 editTileKt$$ExternalSyntheticLambda2 = new EditTileKt$$ExternalSyntheticLambda2();
            editTileKt$$ExternalSyntheticLambda2.f$0 = editTileListState;
            editTileKt$$ExternalSyntheticLambda2.f$1 = list;
            editTileKt$$ExternalSyntheticLambda2.f$2 = infiniteGridSnapshotViewModel;
            editTileKt$$ExternalSyntheticLambda2.f$3 = snapshotStateList;
            editTileKt$$ExternalSyntheticLambda2.f$4 = modifier;
            editTileKt$$ExternalSyntheticLambda2.f$5 = scrollState;
            editTileKt$$ExternalSyntheticLambda2.f$6 = function0;
            editTileKt$$ExternalSyntheticLambda2.f$7 = function1;
            editTileKt$$ExternalSyntheticLambda2.f$8 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(editTileKt$$ExternalSyntheticLambda2);
        }
    }

    public static final void EditGridCenteredText(String str, Modifier modifier, Composer composer, int i) {
        Composer composer2;
        Modifier modifier2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-756775533);
        int i2 = i | (composerStartRestartGroup.changed(str) ? 4 : 2) | 48;
        if (composerStartRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            Modifier.Companion companion = Modifier.Companion;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.qs.panels.ui.compose.infinitegrid.EditGridCenteredText (EditTile.kt:657)");
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("androidx.compose.material3.MaterialTheme.<get-typography> (MaterialTheme.kt:130)");
            }
            Typography typography = (Typography) composerStartRestartGroup.consume(TypographyKt.LocalTypography);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            composer2 = composerStartRestartGroup;
            modifier2 = companion;
            TextKt.m310TextNvy7gAk(str, modifier2, 0L, 0L, null, 0L, TextAlign.m712boximpl(3), 0L, 0, false, 0, 0, typography.titleSmall, composer2, i2 & 126, 0, 130044);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
            modifier2 = modifier;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            EditTileKt$$ExternalSyntheticLambda30 editTileKt$$ExternalSyntheticLambda30 = new EditTileKt$$ExternalSyntheticLambda30(1);
            editTileKt$$ExternalSyntheticLambda30.f$0 = str;
            editTileKt$$ExternalSyntheticLambda30.f$1 = modifier2;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(editTileKt$$ExternalSyntheticLambda30);
        }
    }

    public static final void EditGridHeader(Modifier modifier, Function3 function3, Composer composer, int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(-2007180824);
        int i2 = i | 6;
        int i3 = 0;
        int i4 = 1;
        if (composerStartRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            modifier = Modifier.Companion;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.qs.panels.ui.compose.infinitegrid.EditGridHeader (EditTile.kt:650)");
            }
            DynamicProvidableCompositionLocal dynamicProvidableCompositionLocal = ContentColorKt.LocalContentColor;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("androidx.compose.material3.MaterialTheme.<get-colorScheme> (MaterialTheme.kt:122)");
            }
            ColorScheme colorScheme = (ColorScheme) composerStartRestartGroup.consume(ColorSchemeKt.LocalColorScheme);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            ProvidedValue providedValueProvides = dynamicProvidableCompositionLocal.provides(Color.m434boximpl(colorScheme.onSurface));
            EditTileKt$$ExternalSyntheticLambda35 editTileKt$$ExternalSyntheticLambda35 = new EditTileKt$$ExternalSyntheticLambda35(i3);
            editTileKt$$ExternalSyntheticLambda35.f$0 = modifier;
            editTileKt$$ExternalSyntheticLambda35.f$1 = function3;
            VarHandle.storeStoreFence();
            CompositionLocalKt.CompositionLocalProvider(providedValueProvides, ComposableLambdaKt.rememberComposableLambda(-1127019224, true, editTileKt$$ExternalSyntheticLambda35, composerStartRestartGroup, 54), composerStartRestartGroup, 56);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            EditTileKt$$ExternalSyntheticLambda35 editTileKt$$ExternalSyntheticLambda352 = new EditTileKt$$ExternalSyntheticLambda35(i4);
            editTileKt$$ExternalSyntheticLambda352.f$0 = modifier;
            editTileKt$$ExternalSyntheticLambda352.f$1 = function3;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(editTileKt$$ExternalSyntheticLambda352);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0113  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void EditModeScrollableColumn(com.android.systemui.qs.panels.ui.compose.EditTileListState r23, com.android.systemui.qs.panels.ui.compose.selection.MutableSelectionState r24, androidx.compose.foundation.layout.PaddingValues r25, androidx.compose.foundation.ScrollState r26, kotlin.jvm.functions.Function1 r27, androidx.compose.ui.Modifier r28, kotlin.jvm.functions.Function3 r29, androidx.compose.runtime.Composer r30, int r31) {
        /*
            Method dump skipped, instruction units count: 519
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.panels.ui.compose.infinitegrid.EditTileKt.EditModeScrollableColumn(com.android.systemui.qs.panels.ui.compose.EditTileListState, com.android.systemui.qs.panels.ui.compose.selection.MutableSelectionState, androidx.compose.foundation.layout.PaddingValues, androidx.compose.foundation.ScrollState, kotlin.jvm.functions.Function1, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function3, androidx.compose.runtime.Composer, int):void");
    }

    public static final void EditModeTopBar(Function0 function0, Modifier modifier, Function3 function3, Composer composer, int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(-240665278);
        int i2 = i | (composerStartRestartGroup.changedInstance(function0) ? 4 : 2) | (composerStartRestartGroup.changed(modifier) ? 32 : 16);
        int i3 = 0;
        if (composerStartRestartGroup.shouldExecute((i2 & 147) != 146, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.qs.panels.ui.compose.infinitegrid.EditModeTopBar (EditTile.kt:231)");
            }
            long j = ((AndroidColorScheme) composerStartRestartGroup.consume(AndroidColorSchemeKt.LocalAndroidColorScheme)).surfaceEffect2;
            float f = TopAppBarDefaults.TopAppBarExpandedHeight;
            long j2 = Color.Transparent;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("androidx.compose.material3.MaterialTheme.<get-colorScheme> (MaterialTheme.kt:122)");
            }
            StaticProvidableCompositionLocal staticProvidableCompositionLocal = ColorSchemeKt.LocalColorScheme;
            ColorScheme colorScheme = (ColorScheme) composerStartRestartGroup.consume(staticProvidableCompositionLocal);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            long j3 = colorScheme.onSurface;
            long j4 = Color.Unspecified;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("androidx.compose.material3.TopAppBarDefaults.topAppBarColors (AppBar.kt:1524)");
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("androidx.compose.material3.MaterialTheme.<get-colorScheme> (MaterialTheme.kt:122)");
            }
            ColorScheme colorScheme2 = (ColorScheme) composerStartRestartGroup.consume(staticProvidableCompositionLocal);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            TopAppBarColors topAppBarColorsM313copytNS2XkQ = TopAppBarDefaults.getDefaultTopAppBarColors$material3(colorScheme2).m313copytNS2XkQ(j2, j4, j4, j3, j4, j4);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            Modifier modifierM126paddingVpY3zN4$default = PaddingKt.m126paddingVpY3zN4$default(modifier, 0.0f, Dp.m739constructorimpl(8), 1, null);
            FixedDpInsets fixedDpInsetsM147WindowInsetsa9UjIt4 = WindowInsetsKt.m147WindowInsetsa9UjIt4(Dp.m739constructorimpl(0), Dp.m739constructorimpl(0), (4 & 14) != 0 ? Dp.m739constructorimpl(0) : 0.0f, Dp.m739constructorimpl(0));
            ComposableLambda composableLambda = ComposableSingletons$EditTileKt.f48lambda$2117371898;
            EditTileKt$$ExternalSyntheticLambda5 editTileKt$$ExternalSyntheticLambda5 = new EditTileKt$$ExternalSyntheticLambda5();
            editTileKt$$ExternalSyntheticLambda5.f$0 = function0;
            editTileKt$$ExternalSyntheticLambda5.f$1 = j;
            VarHandle.storeStoreFence();
            AppBarKt.m245TopAppBarGHTll3U(composableLambda, modifierM126paddingVpY3zN4$default, ComposableLambdaKt.rememberComposableLambda(408123784, true, editTileKt$$ExternalSyntheticLambda5, composerStartRestartGroup, 54), function3, 0.0f, fixedDpInsetsM147WindowInsetsa9UjIt4, topAppBarColorsM313copytNS2XkQ, composerStartRestartGroup, 3462);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            EditTileKt$$ExternalSyntheticLambda6 editTileKt$$ExternalSyntheticLambda6 = new EditTileKt$$ExternalSyntheticLambda6(i3);
            editTileKt$$ExternalSyntheticLambda6.f$0 = function0;
            editTileKt$$ExternalSyntheticLambda6.f$1 = modifier;
            editTileKt$$ExternalSyntheticLambda6.f$2 = function3;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(editTileKt$$ExternalSyntheticLambda6);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x024c  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x02a5  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x011c  */
    /* JADX WARN: Type inference failed for: r8v10, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r8v20 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void EditTile(com.android.systemui.qs.panels.ui.viewmodel.EditTileViewModel r30, com.android.systemui.qs.panels.ui.compose.selection.TileState r31, com.android.systemui.qs.panels.ui.compose.selection.ResizingState r32, kotlin.jvm.functions.Function0 r33, com.android.systemui.qs.panels.ui.compose.infinitegrid.TileColors r34, androidx.compose.runtime.Composer r35, int r36) {
        /*
            Method dump skipped, instruction units count: 762
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.panels.ui.compose.infinitegrid.EditTileKt.EditTile(com.android.systemui.qs.panels.ui.viewmodel.EditTileViewModel, com.android.systemui.qs.panels.ui.compose.selection.TileState, com.android.systemui.qs.panels.ui.compose.selection.ResizingState, kotlin.jvm.functions.Function0, com.android.systemui.qs.panels.ui.compose.infinitegrid.TileColors, androidx.compose.runtime.Composer, int):void");
    }

    public static final void SingleTopBarAction(Modifier modifier, Composer composer, int i) {
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(843616161);
        int i2 = (composerStartRestartGroup.changed((Object) null) ? 4 : 2) | i | 48;
        int i3 = 0;
        if (composerStartRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            modifier = Modifier.Companion;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.qs.panels.ui.compose.infinitegrid.SingleTopBarAction (EditTile.kt:288)");
            }
            IconButtonDefaults iconButtonDefaults = IconButtonDefaults.INSTANCE;
            long j = Color.Transparent;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("androidx.compose.material3.MaterialTheme.<get-colorScheme> (MaterialTheme.kt:122)");
            }
            ColorScheme colorScheme = (ColorScheme) composerStartRestartGroup.consume(ColorSchemeKt.LocalColorScheme);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            IconButtonColors iconButtonColorsM266iconButtonColorsro_MJ88 = IconButtonDefaults.m266iconButtonColorsro_MJ88(j, colorScheme.onSurface, composerStartRestartGroup, 12);
            boolean z = (i2 & 14) == 4;
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (z || objRememberedValue == Composer.Companion.getEmpty()) {
                objRememberedValue = new EditTileKt$$ExternalSyntheticLambda16();
                VarHandle.storeStoreFence();
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            EditTileKt$$ExternalSyntheticLambda17 editTileKt$$ExternalSyntheticLambda17 = new EditTileKt$$ExternalSyntheticLambda17(i3);
            VarHandle.storeStoreFence();
            IconButtonKt.IconButton(1572912, 52, iconButtonColorsM266iconButtonColorsro_MJ88, composerStartRestartGroup, modifier, null, (Function0) objRememberedValue, ComposableLambdaKt.rememberComposableLambda(-1440786621, true, editTileKt$$ExternalSyntheticLambda17, composerStartRestartGroup, 54), false);
            composer2 = composerStartRestartGroup;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            EditTileKt$$ExternalSyntheticLambda18 editTileKt$$ExternalSyntheticLambda18 = new EditTileKt$$ExternalSyntheticLambda18(i3);
            editTileKt$$ExternalSyntheticLambda18.f$1 = modifier;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(editTileKt$$ExternalSyntheticLambda18);
        }
    }

    public static final void SpacerGridCell(Modifier modifier, Composer composer, int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(607813919);
        int i2 = i | (composerStartRestartGroup.changed(modifier) ? 4 : 2);
        int i3 = 1;
        if (composerStartRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.qs.panels.ui.compose.infinitegrid.SpacerGridCell (EditTile.kt:1316)");
            }
            BoxKt.Box(SizeKt.fillMaxWidth$default(SizeKt.m131height3ABfNKs(modifier, CommonTileDefaults.TileHeight), 0.0f, 1, null), composerStartRestartGroup, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            EditTileKt$$ExternalSyntheticLambda18 editTileKt$$ExternalSyntheticLambda18 = new EditTileKt$$ExternalSyntheticLambda18(i3);
            editTileKt$$ExternalSyntheticLambda18.f$1 = modifier;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(editTileKt$$ExternalSyntheticLambda18);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:195:0x039c  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x039f  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x03a9  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x03ab  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x03b7  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x03b9  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x03c1  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x03cb  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x03d1  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x0433  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void TileGridCell(androidx.compose.foundation.lazy.grid.LazyGridItemScopeImpl r32, com.android.systemui.qs.panels.ui.model.TileGridCell r33, int r34, com.android.systemui.qs.panels.ui.compose.DragAndDropState r35, com.android.systemui.qs.panels.ui.compose.selection.MutableSelectionState r36, androidx.compose.foundation.lazy.grid.LazyGridState r37, com.android.systemui.qs.panels.ui.compose.infinitegrid.EditTileKt$$ExternalSyntheticLambda11 r38, com.android.systemui.qs.panels.ui.compose.infinitegrid.EditTileKt$$ExternalSyntheticLambda31 r39, kotlinx.coroutines.CoroutineScope r40, int r41, androidx.compose.ui.Modifier r42, androidx.compose.runtime.Composer r43, int r44) {
        /*
            Method dump skipped, instruction units count: 1226
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.panels.ui.compose.infinitegrid.EditTileKt.TileGridCell(androidx.compose.foundation.lazy.grid.LazyGridItemScopeImpl, com.android.systemui.qs.panels.ui.model.TileGridCell, int, com.android.systemui.qs.panels.ui.compose.DragAndDropState, com.android.systemui.qs.panels.ui.compose.selection.MutableSelectionState, androidx.compose.foundation.lazy.grid.LazyGridState, com.android.systemui.qs.panels.ui.compose.infinitegrid.EditTileKt$$ExternalSyntheticLambda11, com.android.systemui.qs.panels.ui.compose.infinitegrid.EditTileKt$$ExternalSyntheticLambda31, kotlinx.coroutines.CoroutineScope, int, androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, int):void");
    }

    public static final void TopBarActionOverflow(SnapshotStateList snapshotStateList, Modifier modifier, Composer composer, int i) {
        int i2;
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(76665440);
        int i3 = i | (composerStartRestartGroup.changed(snapshotStateList) ? 4 : 2) | 48;
        int i4 = 0;
        if (composerStartRestartGroup.shouldExecute((i3 & 19) != 18, i3 & 1)) {
            Modifier.Companion companion = Modifier.Companion;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.qs.panels.ui.compose.infinitegrid.TopBarActionOverflow (EditTile.kt:309)");
            }
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            Composer.Companion companion2 = Composer.Companion;
            if (objRememberedValue == companion2.getEmpty()) {
                objRememberedValue = SnapshotStateKt.mutableStateOf$default(Boolean.FALSE);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            MutableState mutableState = (MutableState) objRememberedValue;
            Alignment.Companion.getClass();
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.TopStart, false);
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion);
            ComposeUiNode.Companion companion3 = ComposeUiNode.Companion;
            Function0 constructor = companion3.getConstructor();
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
            Function2 function2M = CrossfadeKt$Crossfade$5$1$$ExternalSyntheticOutline0.m(companion3, composerM326constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, composerM326constructorimpl, currentCompositionLocalMap);
            if (composerM326constructorimpl.getInserting() || !Intrinsics.areEqual(composerM326constructorimpl.rememberedValue(), Integer.valueOf(iHashCode))) {
                AnimatedContentKt$$ExternalSyntheticOutline0.m(iHashCode, composerM326constructorimpl, iHashCode, function2M);
            }
            Updater.m327setimpl(composerM326constructorimpl, modifierMaterializeModifier, companion3.getSetModifier());
            Density density = (Density) composerStartRestartGroup.consume(CompositionLocalsKt.getLocalDensity());
            composerStartRestartGroup.startReplaceGroup(1320991263);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("androidx.compose.foundation.layout.<get-safeDrawing> (WindowInsets.android.kt:205)");
            }
            WindowInsetsHolder.Companion companion4 = WindowInsetsHolder.Companion;
            UnionInsets unionInsets = WindowInsetsHolder.Companion.current(composerStartRestartGroup).safeDrawing;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(Dp.m739constructorimpl(-density.mo55toDpu2uoSUM(unionInsets.getLeft(density, (LayoutDirection) composerStartRestartGroup.consume(CompositionLocalsKt.LocalLayoutDirection)))))) << 32) | (((long) Float.floatToRawIntBits(Dp.m739constructorimpl(-density.mo55toDpu2uoSUM(unionInsets.getTop(density))))) & 4294967295L);
            composerStartRestartGroup.endReplaceGroup();
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            Object obj = objRememberedValue2;
            if (objRememberedValue2 == companion2.getEmpty()) {
                EditTileKt$$ExternalSyntheticLambda10 editTileKt$$ExternalSyntheticLambda10 = new EditTileKt$$ExternalSyntheticLambda10(1);
                editTileKt$$ExternalSyntheticLambda10.f$0 = mutableState;
                VarHandle.storeStoreFence();
                composerStartRestartGroup.updateRememberedValue(editTileKt$$ExternalSyntheticLambda10);
                obj = editTileKt$$ExternalSyntheticLambda10;
            }
            Function0 function0 = (Function0) obj;
            IconButtonDefaults iconButtonDefaults = IconButtonDefaults.INSTANCE;
            long j = Color.Transparent;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("androidx.compose.material3.MaterialTheme.<get-colorScheme> (MaterialTheme.kt:122)");
            }
            StaticProvidableCompositionLocal staticProvidableCompositionLocal = ColorSchemeKt.LocalColorScheme;
            ColorScheme colorScheme = (ColorScheme) composerStartRestartGroup.consume(staticProvidableCompositionLocal);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            IconButtonKt.IconButton(1572870, 54, IconButtonDefaults.m266iconButtonColorsro_MJ88(j, colorScheme.onSurface, composerStartRestartGroup, 12), composerStartRestartGroup, null, null, function0, ComposableSingletons$EditTileKt.f47lambda$1928287428, false);
            boolean zBooleanValue = ((Boolean) mutableState.getValue()).booleanValue();
            RoundedCornerShape roundedCornerShapeM181RoundedCornerShape0680j_4 = RoundedCornerShapeKt.m181RoundedCornerShape0680j_4(Dp.m739constructorimpl(26));
            Modifier modifierM138requiredWidthInVpY3zN4$default = SizeKt.m138requiredWidthInVpY3zN4$default(TestTagKt.testTag(companion, "OptionsDropdown"), Dp.m739constructorimpl(216));
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("androidx.compose.material3.MaterialTheme.<get-colorScheme> (MaterialTheme.kt:122)");
            }
            ColorScheme colorScheme2 = (ColorScheme) composerStartRestartGroup.consume(staticProvidableCompositionLocal);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            long j2 = colorScheme2.surfaceBright;
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            Object obj2 = objRememberedValue3;
            if (objRememberedValue3 == companion2.getEmpty()) {
                EditTileKt$$ExternalSyntheticLambda10 editTileKt$$ExternalSyntheticLambda102 = new EditTileKt$$ExternalSyntheticLambda10(2);
                editTileKt$$ExternalSyntheticLambda102.f$0 = mutableState;
                VarHandle.storeStoreFence();
                composerStartRestartGroup.updateRememberedValue(editTileKt$$ExternalSyntheticLambda102);
                obj2 = editTileKt$$ExternalSyntheticLambda102;
            }
            EditTileKt$$ExternalSyntheticLambda29 editTileKt$$ExternalSyntheticLambda29 = new EditTileKt$$ExternalSyntheticLambda29(i4);
            editTileKt$$ExternalSyntheticLambda29.f$0 = snapshotStateList;
            VarHandle.storeStoreFence();
            ComposableLambda composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-976459243, true, editTileKt$$ExternalSyntheticLambda29, composerStartRestartGroup, 54);
            Composer composer3 = composerStartRestartGroup;
            modifier = companion;
            i2 = 0;
            AndroidMenu_androidKt.m242DropdownMenuIlH_yew(zBooleanValue, (Function0) obj2, modifierM138requiredWidthInVpY3zN4$default, jFloatToRawIntBits, null, null, roundedCornerShapeM181RoundedCornerShape0680j_4, j2, 0.0f, 0.0f, composableLambdaRememberComposableLambda, composer3, 432, 1840);
            composer3.endNode();
            composer2 = composer3;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
                composer2 = composer3;
            }
        } else {
            i2 = 0;
            composerStartRestartGroup.skipToGroupEnd();
            composer2 = composerStartRestartGroup;
        }
        Modifier modifier2 = modifier;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            EditTileKt$$ExternalSyntheticLambda30 editTileKt$$ExternalSyntheticLambda30 = new EditTileKt$$ExternalSyntheticLambda30(i2);
            editTileKt$$ExternalSyntheticLambda30.f$0 = snapshotStateList;
            editTileKt$$ExternalSyntheticLambda30.f$1 = modifier2;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(editTileKt$$ExternalSyntheticLambda30);
        }
    }
}
