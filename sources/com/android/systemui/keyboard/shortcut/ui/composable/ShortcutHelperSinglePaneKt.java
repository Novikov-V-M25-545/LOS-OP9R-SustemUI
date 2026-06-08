package com.android.systemui.keyboard.shortcut.ui.composable;

import androidx.compose.animation.AnimatedContentKt$$ExternalSyntheticOutline0;
import androidx.compose.animation.CrossfadeKt$Crossfade$5$1$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.material3.ColorScheme;
import androidx.compose.material3.ColorSchemeKt;
import androidx.compose.material3.DividerKt;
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
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.unit.Dp;
import com.android.systemui.bouncer.ui.composable.ComposableSingletons$PinInputDisplayKt$$ExternalSyntheticOutline0;
import com.android.systemui.keyboard.shortcut.shared.model.Shortcut;
import com.android.systemui.keyboard.shortcut.shared.model.ShortcutCategoryType;
import com.android.systemui.keyboard.shortcut.shared.model.ShortcutSubCategory;
import com.android.systemui.keyboard.shortcut.ui.model.ShortcutCategoryUi;
import com.android.systemui.keyboard.shortcut.ui.model.ShortcutsUiState;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import lineageos.hardware.LineageHardwareManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class ShortcutHelperSinglePaneKt {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [androidx.compose.runtime.Composer] */
    /* JADX WARN: Type inference failed for: r12v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v3, types: [com.android.systemui.keyboard.shortcut.ui.composable.ShortcutHelperSinglePaneKt$$ExternalSyntheticLambda6, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v4 */
    public static final void CategoriesPanelSinglePane(ShortcutsUiState.Active active, ShortcutCategoryType shortcutCategoryType, Function1 function1, Composer composer, int i) {
        int i2;
        ?? StartRestartGroup = composer.startRestartGroup(-1218050284);
        if ((i & 6) == 0) {
            i2 = (StartRestartGroup.changedInstance(active) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? StartRestartGroup.changed(shortcutCategoryType) : StartRestartGroup.changedInstance(shortcutCategoryType) ? 32 : 16;
        }
        int i3 = i & 384;
        int i4 = LineageHardwareManager.FEATURE_SUNLIGHT_ENHANCEMENT;
        if (i3 == 0) {
            i2 |= StartRestartGroup.changedInstance(function1) ? 256 : 128;
        }
        if (StartRestartGroup.shouldExecute((i2 & 147) != 146, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.keyboard.shortcut.ui.composable.CategoriesPanelSinglePane (ShortcutHelperSinglePane.kt:99)");
            }
            Arrangement.SpacedAligned spacedAlignedM = ComposableSingletons$PinInputDisplayKt$$ExternalSyntheticOutline0.m(2, Arrangement.INSTANCE);
            Modifier.Companion companion = Modifier.Companion;
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(spacedAlignedM, Alignment.Companion.getStart(), StartRestartGroup, 6);
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(StartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = StartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(StartRestartGroup, companion);
            ComposeUiNode.Companion companion2 = ComposeUiNode.Companion;
            Function0 constructor = companion2.getConstructor();
            if (StartRestartGroup.getApplier() == null) {
                ComposablesKt.invalidApplier();
                throw null;
            }
            StartRestartGroup.startReusableNode();
            if (StartRestartGroup.getInserting()) {
                StartRestartGroup.createNode(constructor);
            } else {
                StartRestartGroup.useNode();
            }
            Composer composerM326constructorimpl = Updater.m326constructorimpl(StartRestartGroup);
            Function2 function2M = CrossfadeKt$Crossfade$5$1$$ExternalSyntheticOutline0.m(companion2, composerM326constructorimpl, measurePolicyColumnMeasurePolicy, composerM326constructorimpl, currentCompositionLocalMap);
            if (composerM326constructorimpl.getInserting() || !Intrinsics.areEqual(composerM326constructorimpl.rememberedValue(), Integer.valueOf(iHashCode))) {
                AnimatedContentKt$$ExternalSyntheticOutline0.m(iHashCode, composerM326constructorimpl, iHashCode, function2M);
            }
            AnimatedContentKt$$ExternalSyntheticOutline0.m(companion2, composerM326constructorimpl, modifierMaterializeModifier, StartRestartGroup, 1323981732);
            List list = active.shortcutCategories;
            int size = list.size();
            int i5 = 0;
            while (i5 < size) {
                ShortcutCategoryUi shortcutCategoryUi = (ShortcutCategoryUi) list.get(i5);
                boolean zAreEqual = Intrinsics.areEqual(shortcutCategoryType, shortcutCategoryUi.type);
                Shape shape = active.shortcutCategories.size() == 1 ? ShortcutHelperSinglePane$Shapes.singlePaneSingleCategory : i5 == 0 ? ShortcutHelperSinglePane$Shapes.singlePaneFirstCategory : i5 == CollectionsKt__CollectionsKt.getLastIndex(active.shortcutCategories) ? ShortcutHelperSinglePane$Shapes.singlePaneLastCategory : ShortcutHelperSinglePane$Shapes.singlePaneCategory;
                int i6 = size;
                String str = active.searchQuery;
                boolean zChanged = ((i2 & 896) == i4) | StartRestartGroup.changed(zAreEqual) | StartRestartGroup.changedInstance(shortcutCategoryUi);
                ?? RememberedValue = StartRestartGroup.rememberedValue();
                if (zChanged || RememberedValue == Composer.Companion.getEmpty()) {
                    RememberedValue = new ShortcutHelperSinglePaneKt$$ExternalSyntheticLambda6();
                    RememberedValue.f$0 = function1;
                    RememberedValue.f$1 = zAreEqual;
                    RememberedValue.f$2 = shortcutCategoryUi;
                    VarHandle.storeStoreFence();
                    StartRestartGroup.updateRememberedValue(RememberedValue);
                }
                CategoryItemSinglePane(str, shortcutCategoryUi, zAreEqual, (Function0) RememberedValue, shape, StartRestartGroup, 0);
                i5++;
                size = i6;
                i4 = LineageHardwareManager.FEATURE_SUNLIGHT_ENHANCEMENT;
            }
            if (AnimatedContentKt$$ExternalSyntheticOutline0.m(StartRestartGroup)) {
                ComposerKt.traceEventEnd();
            }
        } else {
            StartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = StartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ShortcutHelperSinglePaneKt$$ExternalSyntheticLambda7 shortcutHelperSinglePaneKt$$ExternalSyntheticLambda7 = new ShortcutHelperSinglePaneKt$$ExternalSyntheticLambda7();
            shortcutHelperSinglePaneKt$$ExternalSyntheticLambda7.f$0 = active;
            shortcutHelperSinglePaneKt$$ExternalSyntheticLambda7.f$1 = shortcutCategoryType;
            shortcutHelperSinglePaneKt$$ExternalSyntheticLambda7.f$2 = function1;
            shortcutHelperSinglePaneKt$$ExternalSyntheticLambda7.f$3 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(shortcutHelperSinglePaneKt$$ExternalSyntheticLambda7);
        }
    }

    public static final void CategoryItemSinglePane(String str, ShortcutCategoryUi shortcutCategoryUi, boolean z, Function0 function0, Shape shape, Composer composer, int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(-2028162576);
        int i2 = i | (composerStartRestartGroup.changed(str) ? 4 : 2) | (composerStartRestartGroup.changedInstance(shortcutCategoryUi) ? 32 : 16) | (composerStartRestartGroup.changed(z) ? LineageHardwareManager.FEATURE_SUNLIGHT_ENHANCEMENT : 128) | (composerStartRestartGroup.changedInstance(function0) ? LineageHardwareManager.FEATURE_TOUCH_HOVERING : LineageHardwareManager.FEATURE_VIBRATOR) | (composerStartRestartGroup.changed(shape) ? LineageHardwareManager.FEATURE_READING_ENHANCEMENT : LineageHardwareManager.FEATURE_DISPLAY_MODES);
        if (composerStartRestartGroup.shouldExecute((i2 & 9363) != 9362, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.keyboard.shortcut.ui.composable.CategoryItemSinglePane (ShortcutHelperSinglePane.kt:139)");
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("androidx.compose.material3.MaterialTheme.<get-colorScheme> (MaterialTheme.kt:122)");
            }
            ColorScheme colorScheme = (ColorScheme) composerStartRestartGroup.consume(ColorSchemeKt.LocalColorScheme);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            long j = colorScheme.surfaceBright;
            ShortcutHelperSinglePaneKt$$ExternalSyntheticLambda8 shortcutHelperSinglePaneKt$$ExternalSyntheticLambda8 = new ShortcutHelperSinglePaneKt$$ExternalSyntheticLambda8();
            shortcutHelperSinglePaneKt$$ExternalSyntheticLambda8.f$0 = z;
            shortcutHelperSinglePaneKt$$ExternalSyntheticLambda8.f$1 = shortcutCategoryUi;
            shortcutHelperSinglePaneKt$$ExternalSyntheticLambda8.f$2 = str;
            VarHandle.storeStoreFence();
            SurfaceKt.m301Surfaceo_FOJdg(function0, null, false, shape, j, 0L, 0.0f, null, null, ComposableLambdaKt.rememberComposableLambda(-1254134789, true, shortcutHelperSinglePaneKt$$ExternalSyntheticLambda8, composerStartRestartGroup, 54), composerStartRestartGroup, ((i2 >> 9) & 14) | ((i2 >> 3) & 7168), 998);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ShortcutHelperSinglePaneKt$$ExternalSyntheticLambda9 shortcutHelperSinglePaneKt$$ExternalSyntheticLambda9 = new ShortcutHelperSinglePaneKt$$ExternalSyntheticLambda9();
            shortcutHelperSinglePaneKt$$ExternalSyntheticLambda9.f$0 = str;
            shortcutHelperSinglePaneKt$$ExternalSyntheticLambda9.f$1 = shortcutCategoryUi;
            shortcutHelperSinglePaneKt$$ExternalSyntheticLambda9.f$2 = z;
            shortcutHelperSinglePaneKt$$ExternalSyntheticLambda9.f$3 = function0;
            shortcutHelperSinglePaneKt$$ExternalSyntheticLambda9.f$4 = shape;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(shortcutHelperSinglePaneKt$$ExternalSyntheticLambda9);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0078  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void RotatingExpandCollapseIcon(boolean r9, androidx.compose.runtime.Composer r10, int r11) {
        /*
            Method dump skipped, instruction units count: 248
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyboard.shortcut.ui.composable.ShortcutHelperSinglePaneKt.RotatingExpandCollapseIcon(boolean, androidx.compose.runtime.Composer, int):void");
    }

    public static final void ShortcutCategoryDetailsSinglePane(String str, ShortcutCategoryUi shortcutCategoryUi, Composer composer, int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(-927134276);
        int i2 = i | (composerStartRestartGroup.changed(str) ? 4 : 2) | (composerStartRestartGroup.changedInstance(shortcutCategoryUi) ? 32 : 16);
        if (composerStartRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.keyboard.shortcut.ui.composable.ShortcutCategoryDetailsSinglePane (ShortcutHelperSinglePane.kt:190)");
            }
            Modifier modifierM126paddingVpY3zN4$default = PaddingKt.m126paddingVpY3zN4$default(Modifier.Companion, Dp.m739constructorimpl(16), 0.0f, 2, null);
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.Companion.getStart(), composerStartRestartGroup, 0);
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM126paddingVpY3zN4$default);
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
            AnimatedContentKt$$ExternalSyntheticOutline0.m(companion, composerM326constructorimpl, modifierMaterializeModifier, composerStartRestartGroup, 56510736);
            List list = shortcutCategoryUi.subCategories;
            int size = list.size();
            for (int i3 = 0; i3 < size; i3++) {
                ShortcutSubCategorySinglePane(str, (ShortcutSubCategory) list.get(i3), composerStartRestartGroup, i2 & 14);
            }
            if (AnimatedContentKt$$ExternalSyntheticOutline0.m(composerStartRestartGroup)) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ShortcutHelperSinglePaneKt$$ExternalSyntheticLambda3 shortcutHelperSinglePaneKt$$ExternalSyntheticLambda3 = new ShortcutHelperSinglePaneKt$$ExternalSyntheticLambda3(0);
            shortcutHelperSinglePaneKt$$ExternalSyntheticLambda3.f$0 = str;
            shortcutHelperSinglePaneKt$$ExternalSyntheticLambda3.f$1 = shortcutCategoryUi;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(shortcutHelperSinglePaneKt$$ExternalSyntheticLambda3);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:72:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01e8  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x021e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void ShortcutHelperSinglePane(com.android.systemui.keyboard.shortcut.ui.model.ShortcutsUiState.Active r26, kotlin.jvm.functions.Function1 r27, com.android.systemui.keyboard.shortcut.shared.model.ShortcutCategoryType r28, kotlin.jvm.functions.Function1 r29, kotlin.jvm.functions.Function0 r30, androidx.compose.ui.Modifier r31, androidx.compose.runtime.Composer r32, int r33) {
        /*
            Method dump skipped, instruction units count: 585
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyboard.shortcut.ui.composable.ShortcutHelperSinglePaneKt.ShortcutHelperSinglePane(com.android.systemui.keyboard.shortcut.ui.model.ShortcutsUiState$Active, kotlin.jvm.functions.Function1, com.android.systemui.keyboard.shortcut.shared.model.ShortcutCategoryType, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, int):void");
    }

    public static final void ShortcutSubCategorySinglePane(String str, ShortcutSubCategory shortcutSubCategory, Composer composer, int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(-159867108);
        int i2 = i | (composerStartRestartGroup.changed(str) ? 4 : 2) | (composerStartRestartGroup.changedInstance(shortcutSubCategory) ? 32 : 16);
        if (composerStartRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.keyboard.shortcut.ui.composable.ShortcutSubCategorySinglePane (ShortcutHelperSinglePane.kt:199)");
            }
            ShortcutHelperSharedComponentsKt.SubCategoryTitle(shortcutSubCategory.label, null, composerStartRestartGroup, 0, 2);
            List list = shortcutSubCategory.shortcuts;
            int size = list.size();
            for (int i3 = 0; i3 < size; i3++) {
                Shortcut shortcut = (Shortcut) list.get(i3);
                if (i3 > 0) {
                    composerStartRestartGroup.startReplaceGroup(1476389112);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart("androidx.compose.material3.MaterialTheme.<get-colorScheme> (MaterialTheme.kt:122)");
                    }
                    ColorScheme colorScheme = (ColorScheme) composerStartRestartGroup.consume(ColorSchemeKt.LocalColorScheme);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    DividerKt.m261HorizontalDivider9IZ8Weo(null, 0.0f, colorScheme.surfaceContainerHigh, composerStartRestartGroup, 0, 3);
                } else {
                    composerStartRestartGroup.startReplaceGroup(1468479865);
                }
                composerStartRestartGroup.endReplaceGroup();
                ShortcutHelperSharedComponentsKt.Shortcut(PaddingKt.m126paddingVpY3zN4$default(Modifier.Companion, 0.0f, Dp.m739constructorimpl(24), 1, null), str, shortcut, false, false, null, composerStartRestartGroup, ((i2 << 3) & 112) | 6, 56);
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ShortcutHelperSinglePaneKt$$ExternalSyntheticLambda3 shortcutHelperSinglePaneKt$$ExternalSyntheticLambda3 = new ShortcutHelperSinglePaneKt$$ExternalSyntheticLambda3(1);
            shortcutHelperSinglePaneKt$$ExternalSyntheticLambda3.f$0 = str;
            shortcutHelperSinglePaneKt$$ExternalSyntheticLambda3.f$1 = shortcutSubCategory;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(shortcutHelperSinglePaneKt$$ExternalSyntheticLambda3);
        }
    }
}
