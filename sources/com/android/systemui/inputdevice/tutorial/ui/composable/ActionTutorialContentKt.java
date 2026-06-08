package com.android.systemui.inputdevice.tutorial.ui.composable;

import androidx.compose.animation.AnimatedContentKt$$ExternalSyntheticOutline0;
import androidx.compose.animation.CrossfadeKt$Crossfade$5$1$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.unit.Dp;
import androidx.window.core.layout.WindowSizeClass;
import com.android.compose.windowsizeclass.WindowSizeClassKt;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import lineageos.hardware.LineageHardwareManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class ActionTutorialContentKt {
    /* JADX WARN: Removed duplicated region for block: B:101:0x023a  */
    /* JADX WARN: Removed duplicated region for block: B:103:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x022d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void ActionTutorialContent(com.android.systemui.inputdevice.tutorial.ui.composable.TutorialActionState r24, kotlin.jvm.functions.Function0 r25, com.android.systemui.inputdevice.tutorial.ui.composable.TutorialScreenConfig r26, kotlin.jvm.functions.Function1 r27, androidx.compose.runtime.Composer r28, int r29, int r30) {
        /*
            Method dump skipped, instruction units count: 594
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.inputdevice.tutorial.ui.composable.ActionTutorialContentKt.ActionTutorialContent(com.android.systemui.inputdevice.tutorial.ui.composable.TutorialActionState, kotlin.jvm.functions.Function0, com.android.systemui.inputdevice.tutorial.ui.composable.TutorialScreenConfig, kotlin.jvm.functions.Function1, androidx.compose.runtime.Composer, int, int):void");
    }

    public static final void HorizontalDescriptionAndAnimation(TutorialActionState tutorialActionState, TutorialScreenConfig tutorialScreenConfig, boolean z, Modifier modifier, Composer composer, int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-938307334);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? composerStartRestartGroup.changed(tutorialActionState) : composerStartRestartGroup.changedInstance(tutorialActionState) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? composerStartRestartGroup.changed(tutorialScreenConfig) : composerStartRestartGroup.changedInstance(tutorialScreenConfig) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changed(z) ? LineageHardwareManager.FEATURE_SUNLIGHT_ENHANCEMENT : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changed(modifier) ? LineageHardwareManager.FEATURE_TOUCH_HOVERING : LineageHardwareManager.FEATURE_VIBRATOR;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 1171) != 1170, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.inputdevice.tutorial.ui.composable.HorizontalDescriptionAndAnimation (ActionTutorialContent.kt:154)");
            }
            float f = 48;
            Modifier modifierM127paddingqDBjuR0 = PaddingKt.m127paddingqDBjuR0(SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, null), Dp.m739constructorimpl(f), Dp.m739constructorimpl(100), Dp.m739constructorimpl(f), Dp.m739constructorimpl(8));
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.Companion.getTop(), composerStartRestartGroup, 0);
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM127paddingqDBjuR0);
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
            Modifier.Companion companion2 = Modifier.Companion;
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            int i3 = (i2 & 14) | 64 | (i2 & 112);
            TutorialDescription(tutorialActionState, tutorialScreenConfig, z, RowScope.weight$default(rowScopeInstance, companion2, 1.0f, false, 2, null), composerStartRestartGroup, (i2 & 896) | i3);
            SpacerKt.Spacer(SizeKt.m144width3ABfNKs(companion2, Dp.m739constructorimpl(24)), composerStartRestartGroup, 6);
            TutorialAnimationKt.TutorialAnimation(tutorialActionState, tutorialScreenConfig, RowScope.weight$default(rowScopeInstance, companion2, 1.0f, false, 2, null), composerStartRestartGroup, i3);
            composerStartRestartGroup.endNode();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            ActionTutorialContentKt$$ExternalSyntheticLambda2 actionTutorialContentKt$$ExternalSyntheticLambda2 = new ActionTutorialContentKt$$ExternalSyntheticLambda2(1);
            actionTutorialContentKt$$ExternalSyntheticLambda2.f$0 = tutorialActionState;
            actionTutorialContentKt$$ExternalSyntheticLambda2.f$1 = tutorialScreenConfig;
            actionTutorialContentKt$$ExternalSyntheticLambda2.f$2 = z;
            actionTutorialContentKt$$ExternalSyntheticLambda2.f$3 = modifier;
            actionTutorialContentKt$$ExternalSyntheticLambda2.f$4 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(actionTutorialContentKt$$ExternalSyntheticLambda2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x023a  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x024b  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x027c  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01b4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void TutorialDescription(com.android.systemui.inputdevice.tutorial.ui.composable.TutorialActionState r33, com.android.systemui.inputdevice.tutorial.ui.composable.TutorialScreenConfig r34, boolean r35, androidx.compose.ui.Modifier r36, androidx.compose.runtime.Composer r37, int r38) {
        /*
            Method dump skipped, instruction units count: 683
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.inputdevice.tutorial.ui.composable.ActionTutorialContentKt.TutorialDescription(com.android.systemui.inputdevice.tutorial.ui.composable.TutorialActionState, com.android.systemui.inputdevice.tutorial.ui.composable.TutorialScreenConfig, boolean, androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, int):void");
    }

    public static final void VerticalDescriptionAndAnimation(TutorialActionState tutorialActionState, TutorialScreenConfig tutorialScreenConfig, boolean z, Modifier modifier, Composer composer, int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(1284117452);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? composerStartRestartGroup.changed(tutorialActionState) : composerStartRestartGroup.changedInstance(tutorialActionState) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? composerStartRestartGroup.changed(tutorialScreenConfig) : composerStartRestartGroup.changedInstance(tutorialScreenConfig) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changed(z) ? LineageHardwareManager.FEATURE_SUNLIGHT_ENHANCEMENT : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changed(modifier) ? LineageHardwareManager.FEATURE_TOUCH_HOVERING : LineageHardwareManager.FEATURE_VIBRATOR;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 1171) != 1170, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.inputdevice.tutorial.ui.composable.VerticalDescriptionAndAnimation (ActionTutorialContent.kt:171)");
            }
            float fM739constructorimpl = Dp.m739constructorimpl(z ? 24 : 96);
            boolean zIsHeightAtLeastBreakpoint = ((WindowSizeClass) composerStartRestartGroup.consume(WindowSizeClassKt.LocalWindowSizeClass)).isHeightAtLeastBreakpoint(900);
            float f = 0;
            Modifier modifierM127paddingqDBjuR0 = PaddingKt.m127paddingqDBjuR0(SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, null), Dp.m739constructorimpl(f), Dp.m739constructorimpl(100), Dp.m739constructorimpl(f), Dp.m739constructorimpl(8));
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.Companion.getStart(), composerStartRestartGroup, 0);
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM127paddingqDBjuR0);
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
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            if (zIsHeightAtLeastBreakpoint) {
                composerStartRestartGroup.startReplaceGroup(1887783998);
                SpacerKt.Spacer(ColumnScope.weight$default(columnScopeInstance, Modifier.Companion, 0.3f, false, 2, null), composerStartRestartGroup, 0);
            } else {
                composerStartRestartGroup.startReplaceGroup(-1615308436);
            }
            composerStartRestartGroup.endReplaceGroup();
            Modifier.Companion companion2 = Modifier.Companion;
            Modifier modifierM126paddingVpY3zN4$default = PaddingKt.m126paddingVpY3zN4$default(ColumnScope.weight$default(columnScopeInstance, companion2, 1.0f, false, 2, null), fM739constructorimpl, 0.0f, 2, null);
            int i3 = (i2 & 14) | 64 | (i2 & 112);
            TutorialDescription(tutorialActionState, tutorialScreenConfig, z, modifierM126paddingVpY3zN4$default, composerStartRestartGroup, (i2 & 896) | i3);
            TutorialAnimationKt.TutorialAnimation(tutorialActionState, tutorialScreenConfig, SizeKt.fillMaxWidth$default(ColumnScope.weight$default(columnScopeInstance, companion2, 1.8f, false, 2, null), 0.0f, 1, null), composerStartRestartGroup, i3);
            if (zIsHeightAtLeastBreakpoint) {
                composerStartRestartGroup.startReplaceGroup(1887795390);
                SpacerKt.Spacer(ColumnScope.weight$default(columnScopeInstance, companion2, 0.3f, false, 2, null), composerStartRestartGroup, 0);
            } else {
                composerStartRestartGroup.startReplaceGroup(-1615308436);
            }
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
            ActionTutorialContentKt$$ExternalSyntheticLambda2 actionTutorialContentKt$$ExternalSyntheticLambda2 = new ActionTutorialContentKt$$ExternalSyntheticLambda2(0);
            actionTutorialContentKt$$ExternalSyntheticLambda2.f$0 = tutorialActionState;
            actionTutorialContentKt$$ExternalSyntheticLambda2.f$1 = tutorialScreenConfig;
            actionTutorialContentKt$$ExternalSyntheticLambda2.f$2 = z;
            actionTutorialContentKt$$ExternalSyntheticLambda2.f$3 = modifier;
            actionTutorialContentKt$$ExternalSyntheticLambda2.f$4 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(actionTutorialContentKt$$ExternalSyntheticLambda2);
        }
    }
}
