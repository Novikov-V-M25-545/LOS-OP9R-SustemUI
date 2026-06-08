package com.android.systemui.volume.panel.ui.composable;

import androidx.compose.animation.AnimatedContentKt;
import androidx.compose.animation.AnimatedContentKt$$ExternalSyntheticOutline0;
import androidx.compose.animation.AnimatedVisibilityKt;
import androidx.compose.animation.CrossfadeKt$Crossfade$5$1$$ExternalSyntheticOutline0;
import androidx.compose.animation.EnterTransition;
import androidx.compose.animation.ExitTransition;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.material3.SwitchKt$$ExternalSyntheticOutline0;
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
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.unit.Dp;
import com.android.systemui.volume.panel.ui.layout.ComponentsLayout;
import com.android.systemui.volume.panel.ui.viewmodel.ComponentState;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import lineageos.hardware.LineageHardwareManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class HorizontalVolumePanelContentKt {
    /* JADX WARN: Multi-variable type inference failed */
    public static final void HorizontalVolumePanelContent(VolumePanelComposeScope volumePanelComposeScope, ComponentsLayout componentsLayout, Modifier modifier, Composer composer, int i) {
        ColumnScopeInstance columnScopeInstance;
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1334321093);
        int i3 = (i & 6) == 0 ? (composerStartRestartGroup.changed(volumePanelComposeScope) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(componentsLayout) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= composerStartRestartGroup.changed(modifier) ? LineageHardwareManager.FEATURE_SUNLIGHT_ENHANCEMENT : 128;
        }
        int i4 = 0;
        if (composerStartRestartGroup.shouldExecute((i3 & 147) != 146, i3 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.volume.panel.ui.composable.HorizontalVolumePanelContent (HorizontalVolumePanelContent.kt:36)");
            }
            float fM739constructorimpl = Dp.m739constructorimpl(20);
            Arrangement.INSTANCE.getClass();
            Arrangement.SpacedAligned spacedAlignedM96spacedBy0680j_4 = Arrangement.m96spacedBy0680j_4(fM739constructorimpl);
            Alignment.Companion companion = Alignment.Companion;
            char c = 6;
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(spacedAlignedM96spacedBy0680j_4, companion.getTop(), composerStartRestartGroup, 6);
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier);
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
            Function2 function2M = CrossfadeKt$Crossfade$5$1$$ExternalSyntheticOutline0.m(companion2, composerM326constructorimpl, measurePolicyRowMeasurePolicy, composerM326constructorimpl, currentCompositionLocalMap);
            if (composerM326constructorimpl.getInserting() || !Intrinsics.areEqual(composerM326constructorimpl.rememberedValue(), Integer.valueOf(iHashCode))) {
                AnimatedContentKt$$ExternalSyntheticOutline0.m(iHashCode, composerM326constructorimpl, iHashCode, function2M);
            }
            Updater.m327setimpl(composerM326constructorimpl, modifierMaterializeModifier, companion2.getSetModifier());
            Modifier.Companion companion3 = Modifier.Companion;
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            Modifier modifierVerticalScroll$default = ScrollKt.verticalScroll$default(RowScope.weight$default(rowScopeInstance, companion3, 1.0f, false, 2, null), ScrollKt.rememberScrollState(composerStartRestartGroup), false, 14);
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.m96spacedBy0680j_4(fM739constructorimpl), companion.getStart(), composerStartRestartGroup, 6);
            int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierVerticalScroll$default);
            Function0 constructor2 = companion2.getConstructor();
            if (composerStartRestartGroup.getApplier() == null) {
                ComposablesKt.invalidApplier();
                throw null;
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor2);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM326constructorimpl2 = Updater.m326constructorimpl(composerStartRestartGroup);
            Function2 function2M2 = CrossfadeKt$Crossfade$5$1$$ExternalSyntheticOutline0.m(companion2, composerM326constructorimpl2, measurePolicyColumnMeasurePolicy, composerM326constructorimpl2, currentCompositionLocalMap2);
            if (composerM326constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM326constructorimpl2.rememberedValue(), Integer.valueOf(iHashCode2))) {
                AnimatedContentKt$$ExternalSyntheticOutline0.m(iHashCode2, composerM326constructorimpl2, iHashCode2, function2M2);
            }
            AnimatedContentKt$$ExternalSyntheticOutline0.m(companion2, composerM326constructorimpl2, modifierMaterializeModifier2, composerStartRestartGroup, -2089830899);
            Iterator it = componentsLayout.contentComponents.iterator();
            while (true) {
                boolean zHasNext = it.hasNext();
                columnScopeInstance = ColumnScopeInstance.INSTANCE;
                i2 = 54;
                if (!zHasNext) {
                    break;
                }
                ComponentState componentState = (ComponentState) it.next();
                boolean z = componentState.isVisible;
                HorizontalVolumePanelContentKt$$ExternalSyntheticLambda0 horizontalVolumePanelContentKt$$ExternalSyntheticLambda0 = new HorizontalVolumePanelContentKt$$ExternalSyntheticLambda0(i4);
                horizontalVolumePanelContentKt$$ExternalSyntheticLambda0.f$0 = componentState;
                horizontalVolumePanelContentKt$$ExternalSyntheticLambda0.f$1 = volumePanelComposeScope;
                VarHandle.storeStoreFence();
                AnimatedVisibilityKt.AnimatedVisibility(columnScopeInstance, z, (Modifier) null, (EnterTransition) null, (ExitTransition) null, (String) null, ComposableLambdaKt.rememberComposableLambda(-872588377, true, horizontalVolumePanelContentKt$$ExternalSyntheticLambda0, composerStartRestartGroup, 54), composerStartRestartGroup, 1572870, 30);
                i4 = i4;
                c = 6;
            }
            boolean z2 = i4;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.endNode();
            Modifier modifierVerticalScroll$default2 = ScrollKt.verticalScroll$default(RowScope.weight$default(rowScopeInstance, Modifier.Companion, 1.0f, false, 2, null), ScrollKt.rememberScrollState(composerStartRestartGroup), z2, 14);
            Arrangement arrangement = Arrangement.INSTANCE;
            Alignment.Companion companion4 = Alignment.Companion;
            Alignment.Vertical top = companion4.getTop();
            arrangement.getClass();
            MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(Arrangement.m98spacedByD5KLDUw(fM739constructorimpl, top), companion4.getStart(), composerStartRestartGroup, 6);
            int iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, z2 ? 1 : 0));
            CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierVerticalScroll$default2);
            ComposeUiNode.Companion companion5 = ComposeUiNode.Companion;
            Function0 constructor3 = companion5.getConstructor();
            if (composerStartRestartGroup.getApplier() == null) {
                ComposablesKt.invalidApplier();
                throw null;
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor3);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM326constructorimpl3 = Updater.m326constructorimpl(composerStartRestartGroup);
            Function2 function2M3 = CrossfadeKt$Crossfade$5$1$$ExternalSyntheticOutline0.m(companion5, composerM326constructorimpl3, measurePolicyColumnMeasurePolicy2, composerM326constructorimpl3, currentCompositionLocalMap3);
            if (composerM326constructorimpl3.getInserting() || !Intrinsics.areEqual(composerM326constructorimpl3.rememberedValue(), Integer.valueOf(iHashCode3))) {
                AnimatedContentKt$$ExternalSyntheticOutline0.m(iHashCode3, composerM326constructorimpl3, iHashCode3, function2M3);
            }
            AnimatedContentKt$$ExternalSyntheticOutline0.m(companion5, composerM326constructorimpl3, modifierMaterializeModifier3, composerStartRestartGroup, -1723965697);
            for (ComponentState componentState2 : componentsLayout.headerComponents) {
                boolean z3 = componentState2.isVisible;
                HorizontalVolumePanelContentKt$$ExternalSyntheticLambda0 horizontalVolumePanelContentKt$$ExternalSyntheticLambda02 = new HorizontalVolumePanelContentKt$$ExternalSyntheticLambda0(1);
                horizontalVolumePanelContentKt$$ExternalSyntheticLambda02.f$0 = componentState2;
                horizontalVolumePanelContentKt$$ExternalSyntheticLambda02.f$1 = volumePanelComposeScope;
                VarHandle.storeStoreFence();
                AnimatedVisibilityKt.AnimatedVisibility(columnScopeInstance, z3, (Modifier) null, (EnterTransition) null, (ExitTransition) null, (String) null, ComposableLambdaKt.rememberComposableLambda(-1685962416, true, horizontalVolumePanelContentKt$$ExternalSyntheticLambda02, composerStartRestartGroup, i2), composerStartRestartGroup, 1572870, 30);
                i2 = i2;
            }
            composerStartRestartGroup.endReplaceGroup();
            List list = componentsLayout.footerComponents;
            HorizontalVolumePanelContentKt$$ExternalSyntheticLambda2 horizontalVolumePanelContentKt$$ExternalSyntheticLambda2 = new HorizontalVolumePanelContentKt$$ExternalSyntheticLambda2();
            horizontalVolumePanelContentKt$$ExternalSyntheticLambda2.f$0 = fM739constructorimpl;
            horizontalVolumePanelContentKt$$ExternalSyntheticLambda2.f$1 = volumePanelComposeScope;
            VarHandle.storeStoreFence();
            AnimatedContentKt.AnimatedContent(list, null, null, null, "FooterComponentAnimation", null, ComposableLambdaKt.rememberComposableLambda(-788015821, true, horizontalVolumePanelContentKt$$ExternalSyntheticLambda2, composerStartRestartGroup, i2), composerStartRestartGroup, 1597440, 46);
            if (SwitchKt$$ExternalSyntheticOutline0.m(composerStartRestartGroup)) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            HorizontalVolumePanelContentKt$$ExternalSyntheticLambda3 horizontalVolumePanelContentKt$$ExternalSyntheticLambda3 = new HorizontalVolumePanelContentKt$$ExternalSyntheticLambda3();
            horizontalVolumePanelContentKt$$ExternalSyntheticLambda3.f$0 = volumePanelComposeScope;
            horizontalVolumePanelContentKt$$ExternalSyntheticLambda3.f$1 = componentsLayout;
            horizontalVolumePanelContentKt$$ExternalSyntheticLambda3.f$2 = modifier;
            horizontalVolumePanelContentKt$$ExternalSyntheticLambda3.f$3 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(horizontalVolumePanelContentKt$$ExternalSyntheticLambda3);
        }
    }
}
