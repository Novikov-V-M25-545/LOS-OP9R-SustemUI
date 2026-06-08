package com.android.systemui.volume.panel.ui.composable;

import androidx.compose.animation.AnimatedContentKt$$ExternalSyntheticOutline0;
import androidx.compose.animation.CrossfadeKt$Crossfade$5$1$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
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
import com.android.systemui.bouncer.ui.composable.ComposableSingletons$PinInputDisplayKt$$ExternalSyntheticOutline0;
import com.android.systemui.volume.panel.ui.layout.ComponentsLayout;
import com.android.systemui.volume.panel.ui.viewmodel.ComponentState;
import com.android.systemui.volume.panel.ui.viewmodel.VolumePanelState;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import lineageos.hardware.LineageHardwareManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class VolumePanelRootKt {
    public static final float padding = Dp.m739constructorimpl(24);

    public static final void BottomBar(VolumePanelComposeScope volumePanelComposeScope, ComponentsLayout componentsLayout, Modifier modifier, Composer composer, int i) {
        int i2;
        ComponentState componentState = componentsLayout.bottomBarComponent;
        Composer composerStartRestartGroup = composer.startRestartGroup(54378751);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(volumePanelComposeScope) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(componentsLayout) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changed(modifier) ? LineageHardwareManager.FEATURE_SUNLIGHT_ENHANCEMENT : 128;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 147) != 146, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.volume.panel.ui.composable.BottomBar (VolumePanelRoot.kt:93)");
            }
            if (componentState.isVisible) {
                composerStartRestartGroup.startReplaceGroup(794879538);
                Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, null);
                Alignment.Companion.getClass();
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.Center, false);
                int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierFillMaxWidth$default);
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
                AnimatedContentKt$$ExternalSyntheticOutline0.m(companion, composerM326constructorimpl, modifierMaterializeModifier, composerStartRestartGroup, -508940742);
                componentState.component.Content(volumePanelComposeScope, Modifier.Companion, composerStartRestartGroup, (i2 & 14) | 48);
                composerStartRestartGroup.endReplaceGroup();
                composerStartRestartGroup.endNode();
            } else {
                composerStartRestartGroup.startReplaceGroup(791208611);
            }
            composerStartRestartGroup.endReplaceGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            VolumePanelRootKt$$ExternalSyntheticLambda3 volumePanelRootKt$$ExternalSyntheticLambda3 = new VolumePanelRootKt$$ExternalSyntheticLambda3();
            volumePanelRootKt$$ExternalSyntheticLambda3.f$0 = volumePanelComposeScope;
            volumePanelRootKt$$ExternalSyntheticLambda3.f$1 = componentsLayout;
            volumePanelRootKt$$ExternalSyntheticLambda3.f$2 = modifier;
            volumePanelRootKt$$ExternalSyntheticLambda3.f$3 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(volumePanelRootKt$$ExternalSyntheticLambda3);
        }
    }

    public static final void Components(VolumePanelComposeScope volumePanelComposeScope, ComponentsLayout componentsLayout, Modifier modifier, Composer composer, int i) {
        Arrangement.SpacedAligned spacedAlignedM;
        VolumePanelState volumePanelState = volumePanelComposeScope.state;
        Composer composerStartRestartGroup = composer.startRestartGroup(359173169);
        int i2 = i | (composerStartRestartGroup.changed(volumePanelComposeScope) ? 4 : 2) | (composerStartRestartGroup.changedInstance(componentsLayout) ? 32 : 16) | (composerStartRestartGroup.changed(modifier) ? LineageHardwareManager.FEATURE_SUNLIGHT_ENHANCEMENT : 128);
        if (composerStartRestartGroup.shouldExecute((i2 & 147) != 146, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.volume.panel.ui.composable.Components (VolumePanelRoot.kt:66)");
            }
            if (volumePanelState.isLargeScreen) {
                spacedAlignedM = ComposableSingletons$PinInputDisplayKt$$ExternalSyntheticOutline0.m(20, Arrangement.INSTANCE);
            } else if (volumePanelState.orientation == 1) {
                Arrangement.INSTANCE.getClass();
                spacedAlignedM = Arrangement.m96spacedBy0680j_4(padding);
            } else {
                spacedAlignedM = ComposableSingletons$PinInputDisplayKt$$ExternalSyntheticOutline0.m(4, Arrangement.INSTANCE);
            }
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(spacedAlignedM, Alignment.Companion.getStart(), composerStartRestartGroup, 0);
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
            Function2 function2M = CrossfadeKt$Crossfade$5$1$$ExternalSyntheticOutline0.m(companion, composerM326constructorimpl, measurePolicyColumnMeasurePolicy, composerM326constructorimpl, currentCompositionLocalMap);
            if (composerM326constructorimpl.getInserting() || !Intrinsics.areEqual(composerM326constructorimpl.rememberedValue(), Integer.valueOf(iHashCode))) {
                AnimatedContentKt$$ExternalSyntheticOutline0.m(iHashCode, composerM326constructorimpl, iHashCode, function2M);
            }
            Updater.m327setimpl(composerM326constructorimpl, modifierMaterializeModifier, companion.getSetModifier());
            int i3 = volumePanelState.orientation;
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            if (i3 == 1 || volumePanelState.isLargeScreen) {
                composerStartRestartGroup.startReplaceGroup(1608223250);
                VerticalVolumePanelContentKt.VerticalVolumePanelContent(volumePanelComposeScope, componentsLayout, columnScopeInstance.weight(Modifier.Companion, 1.0f, false), composerStartRestartGroup, i2 & 126);
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(1608397625);
                HorizontalVolumePanelContentKt.HorizontalVolumePanelContent(volumePanelComposeScope, componentsLayout, SizeKt.m133heightInVpY3zN4$default(columnScopeInstance.weight(Modifier.Companion, 1.0f, false), 0.0f, Dp.m739constructorimpl(212), 1, null), composerStartRestartGroup, i2 & 126);
                composerStartRestartGroup.endReplaceGroup();
            }
            BottomBar(volumePanelComposeScope, componentsLayout, Modifier.Companion, composerStartRestartGroup, (i2 & 112) | (i2 & 14) | 384);
            composerStartRestartGroup.endNode();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            VolumePanelRootKt$$ExternalSyntheticLambda2 volumePanelRootKt$$ExternalSyntheticLambda2 = new VolumePanelRootKt$$ExternalSyntheticLambda2();
            volumePanelRootKt$$ExternalSyntheticLambda2.f$0 = volumePanelComposeScope;
            volumePanelRootKt$$ExternalSyntheticLambda2.f$1 = componentsLayout;
            volumePanelRootKt$$ExternalSyntheticLambda2.f$2 = modifier;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(volumePanelRootKt$$ExternalSyntheticLambda2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x009c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void VolumePanelRoot(com.android.systemui.volume.panel.ui.viewmodel.VolumePanelViewModel r7, androidx.compose.ui.Modifier r8, androidx.compose.runtime.Composer r9, int r10, int r11) {
        /*
            Method dump skipped, instruction units count: 231
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.volume.panel.ui.composable.VolumePanelRootKt.VolumePanelRoot(com.android.systemui.volume.panel.ui.viewmodel.VolumePanelViewModel, androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, int, int):void");
    }
}
