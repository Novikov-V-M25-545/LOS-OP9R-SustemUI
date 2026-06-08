package com.android.systemui.keyboard.shortcut.ui.composable;

import androidx.compose.animation.AnimatedContentKt$$ExternalSyntheticOutline0;
import androidx.compose.animation.CrossfadeKt$Crossfade$5$1$$ExternalSyntheticOutline0;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.ColorSchemeKt;
import androidx.compose.material3.ContentColorKt;
import androidx.compose.material3.DefaultDrawerItemsColor;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.NavigationDrawerItemDefaults;
import androidx.compose.material3.SurfaceKt;
import androidx.compose.material3.tokens.NavigationDrawerTokens;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.DynamicProvidableCompositionLocal;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.DensityKt;
import androidx.compose.ui.unit.Dp;
import com.android.systemui.keyboard.shortcut.shared.model.ShortcutCategoryType;
import com.android.systemui.keyboard.shortcut.ui.model.IconSource;
import com.android.systemui.keyboard.shortcut.ui.model.ShortcutCategoryUi;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import lineageos.hardware.LineageHardwareManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class ShortcutHelperStartSidePanelKt {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [androidx.compose.runtime.Composer] */
    /* JADX WARN: Type inference failed for: r7v3, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v4, types: [com.android.systemui.keyboard.shortcut.ui.composable.ShortcutHelperStartSidePanelKt$$ExternalSyntheticLambda5, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v5 */
    public static final void CategoriesPanelTwoPane(List list, ShortcutCategoryType shortcutCategoryType, Function1 function1, Composer composer, int i) {
        ?? StartRestartGroup = composer.startRestartGroup(-787085919);
        int i2 = (StartRestartGroup.changedInstance(list) ? 4 : 2) | i | (StartRestartGroup.changed(shortcutCategoryType) ? 32 : 16) | (StartRestartGroup.changedInstance(function1) ? 256 : 128);
        if (StartRestartGroup.shouldExecute((i2 & 147) != 146, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.keyboard.shortcut.ui.composable.CategoriesPanelTwoPane (ShortcutHelperStartSidePanel.kt:83)");
            }
            Modifier.Companion companion = Modifier.Companion;
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.Companion.getStart(), StartRestartGroup, 0);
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
            AnimatedContentKt$$ExternalSyntheticOutline0.m(companion2, composerM326constructorimpl, modifierMaterializeModifier, StartRestartGroup, 1166091000);
            int size = list.size();
            for (int i3 = 0; i3 < size; i3++) {
                ShortcutCategoryUi shortcutCategoryUi = (ShortcutCategoryUi) list.get(i3);
                String str = shortcutCategoryUi.label;
                IconSource iconSource = shortcutCategoryUi.iconSource;
                boolean zAreEqual = Intrinsics.areEqual(shortcutCategoryType, shortcutCategoryUi.type);
                boolean zChangedInstance = ((i2 & 896) == 256) | StartRestartGroup.changedInstance(shortcutCategoryUi);
                ?? RememberedValue = StartRestartGroup.rememberedValue();
                if (zChangedInstance || RememberedValue == Composer.Companion.getEmpty()) {
                    RememberedValue = new ShortcutHelperStartSidePanelKt$$ExternalSyntheticLambda5();
                    RememberedValue.f$0 = function1;
                    RememberedValue.f$1 = shortcutCategoryUi;
                    VarHandle.storeStoreFence();
                    StartRestartGroup.updateRememberedValue(RememberedValue);
                }
                CategoryItemTwoPane(str, iconSource, zAreEqual, (Function0) RememberedValue, null, StartRestartGroup, 0);
            }
            if (AnimatedContentKt$$ExternalSyntheticOutline0.m(StartRestartGroup)) {
                ComposerKt.traceEventEnd();
            }
        } else {
            StartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = StartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ShortcutHelperStartSidePanelKt$$ExternalSyntheticLambda6 shortcutHelperStartSidePanelKt$$ExternalSyntheticLambda6 = new ShortcutHelperStartSidePanelKt$$ExternalSyntheticLambda6();
            shortcutHelperStartSidePanelKt$$ExternalSyntheticLambda6.f$0 = list;
            shortcutHelperStartSidePanelKt$$ExternalSyntheticLambda6.f$1 = shortcutCategoryType;
            shortcutHelperStartSidePanelKt$$ExternalSyntheticLambda6.f$2 = function1;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(shortcutHelperStartSidePanelKt$$ExternalSyntheticLambda6);
        }
    }

    public static final void CategoryItemTwoPane(String str, IconSource iconSource, boolean z, Function0 function0, DefaultDrawerItemsColor defaultDrawerItemsColor, Composer composer, int i) {
        String str2;
        DefaultDrawerItemsColor defaultDrawerItemsColor2;
        DefaultDrawerItemsColor defaultDrawerItemsColor3;
        Composer composerStartRestartGroup = composer.startRestartGroup(-175166660);
        int i2 = i | (composerStartRestartGroup.changed(str) ? 4 : 2) | (composerStartRestartGroup.changedInstance(iconSource) ? 32 : 16) | (composerStartRestartGroup.changed(z) ? LineageHardwareManager.FEATURE_SUNLIGHT_ENHANCEMENT : 128) | (composerStartRestartGroup.changedInstance(function0) ? LineageHardwareManager.FEATURE_TOUCH_HOVERING : LineageHardwareManager.FEATURE_VIBRATOR) | LineageHardwareManager.FEATURE_DISPLAY_MODES;
        if (composerStartRestartGroup.shouldExecute((i2 & 9363) != 9362, i2 & 1)) {
            composerStartRestartGroup.startDefaults();
            if ((i & 1) == 0 || composerStartRestartGroup.getDefaultsInvalid()) {
                int i3 = NavigationDrawerItemDefaults.$r8$clinit;
                long j = Color.Transparent;
                long value = ColorSchemeKt.getValue(NavigationDrawerTokens.ActiveIndicatorColor, composerStartRestartGroup);
                long value2 = ColorSchemeKt.getValue(NavigationDrawerTokens.ActiveIconColor, composerStartRestartGroup);
                long value3 = ColorSchemeKt.getValue(NavigationDrawerTokens.InactiveIconColor, composerStartRestartGroup);
                long value4 = ColorSchemeKt.getValue(NavigationDrawerTokens.ActiveLabelTextColor, composerStartRestartGroup);
                long value5 = ColorSchemeKt.getValue(NavigationDrawerTokens.InactiveLabelTextColor, composerStartRestartGroup);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart("androidx.compose.material3.NavigationDrawerItemDefaults.colors (NavigationDrawer.kt:1172)");
                }
                defaultDrawerItemsColor3 = new DefaultDrawerItemsColor();
                defaultDrawerItemsColor3.selectedIconColor = value2;
                defaultDrawerItemsColor3.unselectedIconColor = value3;
                defaultDrawerItemsColor3.selectedTextColor = value4;
                defaultDrawerItemsColor3.unselectedTextColor = value5;
                defaultDrawerItemsColor3.selectedContainerColor = value;
                defaultDrawerItemsColor3.unselectedContainerColor = j;
                defaultDrawerItemsColor3.selectedBadgeColor = value4;
                defaultDrawerItemsColor3.unselectedBadgeColor = value5;
                VarHandle.storeStoreFence();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                defaultDrawerItemsColor3 = defaultDrawerItemsColor;
            }
            composerStartRestartGroup.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.keyboard.shortcut.ui.composable.CategoryItemTwoPane (ShortcutHelperStartSidePanel.kt:105)");
            }
            Modifier.Companion companion = Modifier.Companion;
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            Composer.Companion companion2 = Composer.Companion;
            if (objRememberedValue == companion2.getEmpty()) {
                objRememberedValue = new ShortcutHelperStartSidePanelKt$$ExternalSyntheticLambda0();
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(SizeKt.m133heightInVpY3zN4$default(SemanticsModifierKt.semantics(companion, false, (Function1) objRememberedValue), Dp.m739constructorimpl(64), 0.0f, 2, null), 0.0f, 1, null);
            float f = 28;
            RoundedCornerShape roundedCornerShapeM181RoundedCornerShape0680j_4 = RoundedCornerShapeKt.m181RoundedCornerShape0680j_4(Dp.m739constructorimpl(f));
            defaultDrawerItemsColor3.getClass();
            composerStartRestartGroup.startReplaceGroup(-433512770);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("androidx.compose.material3.DefaultDrawerItemsColor.containerColor (NavigationDrawer.kt:1242)");
            }
            MutableState mutableStateRememberUpdatedState = SnapshotStateKt.rememberUpdatedState(Color.m434boximpl(z ? defaultDrawerItemsColor3.selectedContainerColor : defaultDrawerItemsColor3.unselectedContainerColor), composerStartRestartGroup);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            composerStartRestartGroup.endReplaceGroup();
            long j2 = ((Color) mutableStateRememberUpdatedState.getValue()).value;
            InteractionsConfig interactionsConfig = new InteractionsConfig(MaterialTheme.getColorScheme(composerStartRestartGroup).onSurface, MaterialTheme.getColorScheme(composerStartRestartGroup).onSurface, MaterialTheme.getColorScheme(composerStartRestartGroup).secondary, Dp.m739constructorimpl(3), Dp.m739constructorimpl(2), Dp.m739constructorimpl(f), Dp.m739constructorimpl(33), 0.0f, 1536);
            ShortcutHelperStartSidePanelKt$$ExternalSyntheticLambda1 shortcutHelperStartSidePanelKt$$ExternalSyntheticLambda1 = new ShortcutHelperStartSidePanelKt$$ExternalSyntheticLambda1();
            shortcutHelperStartSidePanelKt$$ExternalSyntheticLambda1.f$0 = defaultDrawerItemsColor3;
            shortcutHelperStartSidePanelKt$$ExternalSyntheticLambda1.f$1 = z;
            shortcutHelperStartSidePanelKt$$ExternalSyntheticLambda1.f$2 = iconSource;
            str2 = str;
            shortcutHelperStartSidePanelKt$$ExternalSyntheticLambda1.f$3 = str2;
            VarHandle.storeStoreFence();
            ComposableLambda composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(1634048937, true, shortcutHelperStartSidePanelKt$$ExternalSyntheticLambda1, composerStartRestartGroup, 54);
            long jM257contentColorForek8zF_U = ColorSchemeKt.m257contentColorForek8zF_U(j2, composerStartRestartGroup);
            float f2 = 0;
            float fM739constructorimpl = Dp.m739constructorimpl(f2);
            float fM739constructorimpl2 = Dp.m739constructorimpl(f2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.keyboard.shortcut.ui.composable.SelectableShortcutSurface (Surfaces.kt:106)");
            }
            composerStartRestartGroup.startReplaceGroup(1862464014);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == companion2.getEmpty()) {
                objRememberedValue2 = InteractionSourceKt.MutableInteractionSource();
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            composerStartRestartGroup.endReplaceGroup();
            DynamicProvidableCompositionLocal dynamicProvidableCompositionLocal = SurfaceKt.LocalAbsoluteTonalElevation;
            float fM739constructorimpl3 = Dp.m739constructorimpl(((Dp) composerStartRestartGroup.consume(dynamicProvidableCompositionLocal)).value + fM739constructorimpl);
            DefaultDrawerItemsColor defaultDrawerItemsColor4 = defaultDrawerItemsColor3;
            ProvidedValue[] providedValueArr = {ContentColorKt.LocalContentColor.provides(Color.m434boximpl(jM257contentColorForek8zF_U)), dynamicProvidableCompositionLocal.provides(Dp.m738boximpl(fM739constructorimpl3))};
            SurfacesKt$$ExternalSyntheticLambda0 surfacesKt$$ExternalSyntheticLambda0 = new SurfacesKt$$ExternalSyntheticLambda0();
            surfacesKt$$ExternalSyntheticLambda0.f$0 = (MutableInteractionSource) objRememberedValue2;
            surfacesKt$$ExternalSyntheticLambda0.f$1 = modifierFillMaxWidth$default;
            surfacesKt$$ExternalSyntheticLambda0.f$2 = roundedCornerShapeM181RoundedCornerShape0680j_4;
            surfacesKt$$ExternalSyntheticLambda0.f$3 = j2;
            surfacesKt$$ExternalSyntheticLambda0.f$4 = fM739constructorimpl3;
            surfacesKt$$ExternalSyntheticLambda0.f$6 = z;
            surfacesKt$$ExternalSyntheticLambda0.f$7 = interactionsConfig;
            surfacesKt$$ExternalSyntheticLambda0.f$9 = function0;
            surfacesKt$$ExternalSyntheticLambda0.f$10 = fM739constructorimpl2;
            surfacesKt$$ExternalSyntheticLambda0.f$11 = composableLambdaRememberComposableLambda;
            VarHandle.storeStoreFence();
            CompositionLocalKt.CompositionLocalProvider(providedValueArr, ComposableLambdaKt.rememberComposableLambda(247649261, true, surfacesKt$$ExternalSyntheticLambda0, composerStartRestartGroup, 54), composerStartRestartGroup, 56);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            defaultDrawerItemsColor2 = defaultDrawerItemsColor4;
        } else {
            str2 = str;
            composerStartRestartGroup.skipToGroupEnd();
            defaultDrawerItemsColor2 = defaultDrawerItemsColor;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ShortcutHelperStartSidePanelKt$$ExternalSyntheticLambda2 shortcutHelperStartSidePanelKt$$ExternalSyntheticLambda2 = new ShortcutHelperStartSidePanelKt$$ExternalSyntheticLambda2();
            shortcutHelperStartSidePanelKt$$ExternalSyntheticLambda2.f$0 = str2;
            shortcutHelperStartSidePanelKt$$ExternalSyntheticLambda2.f$1 = iconSource;
            shortcutHelperStartSidePanelKt$$ExternalSyntheticLambda2.f$2 = z;
            shortcutHelperStartSidePanelKt$$ExternalSyntheticLambda2.f$3 = function0;
            shortcutHelperStartSidePanelKt$$ExternalSyntheticLambda2.f$4 = defaultDrawerItemsColor2;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(shortcutHelperStartSidePanelKt$$ExternalSyntheticLambda2);
        }
    }

    public static final void StartSidePanel(Function1 function1, Modifier modifier, List list, Function0 function0, ShortcutCategoryType shortcutCategoryType, Function1 function12, Composer composer, int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-263918350);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(function1) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(modifier) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(list) ? LineageHardwareManager.FEATURE_SUNLIGHT_ENHANCEMENT : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function0) ? LineageHardwareManager.FEATURE_TOUCH_HOVERING : LineageHardwareManager.FEATURE_VIBRATOR;
        }
        if ((i & 24576) == 0) {
            i2 |= (32768 & i) == 0 ? composerStartRestartGroup.changed(shortcutCategoryType) : composerStartRestartGroup.changedInstance(shortcutCategoryType) ? LineageHardwareManager.FEATURE_READING_ENHANCEMENT : LineageHardwareManager.FEATURE_DISPLAY_MODES;
        }
        if ((196608 & i) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function12) ? LineageHardwareManager.FEATURE_COLOR_BALANCE : 65536;
        }
        if (composerStartRestartGroup.shouldExecute((74899 & i2) != 74898, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.keyboard.shortcut.ui.composable.StartSidePanel (ShortcutHelperStartSidePanel.kt:59)");
            }
            ProvidedValue providedValueProvides = CompositionLocalsKt.getLocalDensity().provides(DensityKt.Density(((Density) composerStartRestartGroup.consume(CompositionLocalsKt.getLocalDensity())).getDensity(), RangesKt.coerceIn(((Density) composerStartRestartGroup.consume(CompositionLocalsKt.getLocalDensity())).getFontScale(), 1.0f, 1.5f)));
            ShortcutHelperStartSidePanelKt$$ExternalSyntheticLambda3 shortcutHelperStartSidePanelKt$$ExternalSyntheticLambda3 = new ShortcutHelperStartSidePanelKt$$ExternalSyntheticLambda3();
            shortcutHelperStartSidePanelKt$$ExternalSyntheticLambda3.f$0 = modifier;
            shortcutHelperStartSidePanelKt$$ExternalSyntheticLambda3.f$1 = function1;
            shortcutHelperStartSidePanelKt$$ExternalSyntheticLambda3.f$2 = list;
            shortcutHelperStartSidePanelKt$$ExternalSyntheticLambda3.f$3 = shortcutCategoryType;
            shortcutHelperStartSidePanelKt$$ExternalSyntheticLambda3.f$4 = function12;
            shortcutHelperStartSidePanelKt$$ExternalSyntheticLambda3.f$5 = function0;
            VarHandle.storeStoreFence();
            CompositionLocalKt.CompositionLocalProvider(providedValueProvides, ComposableLambdaKt.rememberComposableLambda(-1840500686, true, shortcutHelperStartSidePanelKt$$ExternalSyntheticLambda3, composerStartRestartGroup, 54), composerStartRestartGroup, 56);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ShortcutHelperStartSidePanelKt$$ExternalSyntheticLambda4 shortcutHelperStartSidePanelKt$$ExternalSyntheticLambda4 = new ShortcutHelperStartSidePanelKt$$ExternalSyntheticLambda4();
            shortcutHelperStartSidePanelKt$$ExternalSyntheticLambda4.f$0 = function1;
            shortcutHelperStartSidePanelKt$$ExternalSyntheticLambda4.f$1 = modifier;
            shortcutHelperStartSidePanelKt$$ExternalSyntheticLambda4.f$2 = list;
            shortcutHelperStartSidePanelKt$$ExternalSyntheticLambda4.f$3 = function0;
            shortcutHelperStartSidePanelKt$$ExternalSyntheticLambda4.f$4 = shortcutCategoryType;
            shortcutHelperStartSidePanelKt$$ExternalSyntheticLambda4.f$5 = function12;
            shortcutHelperStartSidePanelKt$$ExternalSyntheticLambda4.f$6 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(shortcutHelperStartSidePanelKt$$ExternalSyntheticLambda4);
        }
    }
}
