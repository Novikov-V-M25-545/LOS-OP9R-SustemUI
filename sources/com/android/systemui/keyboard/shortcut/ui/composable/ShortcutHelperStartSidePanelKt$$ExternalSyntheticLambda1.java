package com.android.systemui.keyboard.shortcut.ui.composable;

import androidx.compose.animation.AnimatedContentKt$$ExternalSyntheticOutline0;
import androidx.compose.animation.CrossfadeKt$Crossfade$5$1$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.material3.DefaultDrawerItemsColor;
import androidx.compose.material3.SwitchKt$$ExternalSyntheticOutline0;
import androidx.compose.material3.TextKt;
import androidx.compose.material3.Typography;
import androidx.compose.material3.TypographyKt;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import com.android.systemui.keyboard.shortcut.ui.model.IconSource;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ShortcutHelperStartSidePanelKt$$ExternalSyntheticLambda1 implements Function2 {
    public /* synthetic */ DefaultDrawerItemsColor f$0;
    public /* synthetic */ boolean f$1;
    public /* synthetic */ IconSource f$2;
    public /* synthetic */ String f$3;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        TextStyle textStyleM683copyp1EtxEg$default;
        DefaultDrawerItemsColor defaultDrawerItemsColor = this.f$0;
        boolean z = this.f$1;
        IconSource iconSource = this.f$2;
        String str = this.f$3;
        Composer composer = (Composer) obj;
        int iIntValue = ((Integer) obj2).intValue();
        if (composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.keyboard.shortcut.ui.composable.CategoryItemTwoPane.<anonymous> (ShortcutHelperStartSidePanel.kt:125)");
            }
            Modifier.Companion companion = Modifier.Companion;
            float f = 24;
            Modifier modifierM126paddingVpY3zN4$default = PaddingKt.m126paddingVpY3zN4$default(companion, Dp.m739constructorimpl(f), 0.0f, 2, null);
            Alignment.Companion.getClass();
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.Companion.CenterVertically, composer, 48);
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierM126paddingVpY3zN4$default);
            ComposeUiNode.Companion companion2 = ComposeUiNode.Companion;
            Function0 constructor = companion2.getConstructor();
            if (composer.getApplier() == null) {
                ComposablesKt.invalidApplier();
                throw null;
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor);
            } else {
                composer.useNode();
            }
            Composer composerM326constructorimpl = Updater.m326constructorimpl(composer);
            Function2 function2M = CrossfadeKt$Crossfade$5$1$$ExternalSyntheticOutline0.m(companion2, composerM326constructorimpl, measurePolicyRowMeasurePolicy, composerM326constructorimpl, currentCompositionLocalMap);
            if (composerM326constructorimpl.getInserting() || !Intrinsics.areEqual(composerM326constructorimpl.rememberedValue(), Integer.valueOf(iHashCode))) {
                AnimatedContentKt$$ExternalSyntheticOutline0.m(iHashCode, composerM326constructorimpl, iHashCode, function2M);
            }
            Updater.m327setimpl(composerM326constructorimpl, modifierMaterializeModifier, companion2.getSetModifier());
            Modifier modifierM139size3ABfNKs = SizeKt.m139size3ABfNKs(companion, Dp.m739constructorimpl(f));
            composer.startReplaceGroup(1141354218);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("androidx.compose.material3.DefaultDrawerItemsColor.iconColor (NavigationDrawer.kt:1232)");
            }
            MutableState mutableStateRememberUpdatedState = SnapshotStateKt.rememberUpdatedState(Color.m434boximpl(z ? defaultDrawerItemsColor.selectedIconColor : defaultDrawerItemsColor.unselectedIconColor), composer);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            composer.endReplaceGroup();
            ShortcutHelperSharedComponentsKt.m2302ShortcutCategoryIconww6aTOc(iconSource, modifierM139size3ABfNKs, ((Color) mutableStateRememberUpdatedState.getValue()).value, composer, 432, 0);
            SpacerKt.Spacer(SizeKt.m144width3ABfNKs(companion, Dp.m739constructorimpl(12)), composer, 6);
            Modifier modifierWeight$default = RowScope.weight$default(RowScopeInstance.INSTANCE, companion, 1.0f, false, 2, null);
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.TopStart, false);
            int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer, modifierWeight$default);
            Function0 constructor2 = companion2.getConstructor();
            if (composer.getApplier() == null) {
                ComposablesKt.invalidApplier();
                throw null;
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor2);
            } else {
                composer.useNode();
            }
            Composer composerM326constructorimpl2 = Updater.m326constructorimpl(composer);
            Function2 function2M2 = CrossfadeKt$Crossfade$5$1$$ExternalSyntheticOutline0.m(companion2, composerM326constructorimpl2, measurePolicyMaybeCachedBoxMeasurePolicy, composerM326constructorimpl2, currentCompositionLocalMap2);
            if (composerM326constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM326constructorimpl2.rememberedValue(), Integer.valueOf(iHashCode2))) {
                AnimatedContentKt$$ExternalSyntheticOutline0.m(iHashCode2, composerM326constructorimpl2, iHashCode2, function2M2);
            }
            Updater.m327setimpl(composerM326constructorimpl2, modifierMaterializeModifier2, companion2.getSetModifier());
            long sp = TextUnitKt.getSp(18);
            composer.startReplaceGroup(1275109558);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("androidx.compose.material3.DefaultDrawerItemsColor.textColor (NavigationDrawer.kt:1237)");
            }
            MutableState mutableStateRememberUpdatedState2 = SnapshotStateKt.rememberUpdatedState(Color.m434boximpl(z ? defaultDrawerItemsColor.selectedTextColor : defaultDrawerItemsColor.unselectedTextColor), composer);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            composer.endReplaceGroup();
            long j = ((Color) mutableStateRememberUpdatedState2.getValue()).value;
            if (z) {
                composer.startReplaceGroup(-1645254866);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart("androidx.compose.material3.MaterialTheme.<get-typography> (MaterialTheme.kt:130)");
                }
                Typography typography = (Typography) composer.consume(TypographyKt.LocalTypography);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                textStyleM683copyp1EtxEg$default = TextStyle.m683copyp1EtxEg$default(typography.titleMediumEmphasized, 0L, 0L, null, null, 0L, 0L, null, 12582911);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(-1645059690);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart("androidx.compose.material3.MaterialTheme.<get-typography> (MaterialTheme.kt:130)");
                }
                Typography typography2 = (Typography) composer.consume(TypographyKt.LocalTypography);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                textStyleM683copyp1EtxEg$default = TextStyle.m683copyp1EtxEg$default(typography2.titleMedium, 0L, 0L, null, null, 0L, 0L, null, 12582911);
                composer.endReplaceGroup();
            }
            TextKt.m310TextNvy7gAk(str, null, j, sp, null, 0L, null, 0L, 0, false, 0, 0, textStyleM683copyp1EtxEg$default, composer, 24576, 0, 131050);
            if (SwitchKt$$ExternalSyntheticOutline0.m(composer)) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
