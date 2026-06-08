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
import com.android.systemui.bouncer.ui.composable.ComposableSingletons$PinInputDisplayKt$$ExternalSyntheticOutline0;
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
public abstract class VerticalVolumePanelContentKt {
    public static final void VerticalVolumePanelContent(VolumePanelComposeScope volumePanelComposeScope, ComponentsLayout componentsLayout, Modifier modifier, Composer composer, int i) {
        int i2;
        ColumnScopeInstance columnScopeInstance;
        Composer composerStartRestartGroup = composer.startRestartGroup(2034105147);
        int i3 = (i & 6) == 0 ? (composerStartRestartGroup.changed(volumePanelComposeScope) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(componentsLayout) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= composerStartRestartGroup.changed(modifier) ? LineageHardwareManager.FEATURE_SUNLIGHT_ENHANCEMENT : 128;
        }
        int i4 = 0;
        boolean z = true;
        if (composerStartRestartGroup.shouldExecute((i3 & 147) != 146, i3 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.volume.panel.ui.composable.VerticalVolumePanelContent (VerticalVolumePanelContent.kt:38)");
            }
            Modifier modifierVerticalScroll$default = ScrollKt.verticalScroll$default(modifier, ScrollKt.rememberScrollState(composerStartRestartGroup), false, 14);
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(ComposableSingletons$PinInputDisplayKt$$ExternalSyntheticOutline0.m(20, Arrangement.INSTANCE), Alignment.Companion.getStart(), composerStartRestartGroup, 6);
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierVerticalScroll$default);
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
            composerStartRestartGroup.startReplaceGroup(-1378162976);
            Iterator it = componentsLayout.headerComponents.iterator();
            while (true) {
                boolean zHasNext = it.hasNext();
                i2 = 54;
                columnScopeInstance = ColumnScopeInstance.INSTANCE;
                if (!zHasNext) {
                    break;
                }
                ComponentState componentState = (ComponentState) it.next();
                boolean z2 = componentState.isVisible;
                VerticalVolumePanelContentKt$$ExternalSyntheticLambda0 verticalVolumePanelContentKt$$ExternalSyntheticLambda0 = new VerticalVolumePanelContentKt$$ExternalSyntheticLambda0(i4);
                verticalVolumePanelContentKt$$ExternalSyntheticLambda0.f$0 = componentState;
                verticalVolumePanelContentKt$$ExternalSyntheticLambda0.f$1 = volumePanelComposeScope;
                VarHandle.storeStoreFence();
                AnimatedVisibilityKt.AnimatedVisibility(columnScopeInstance, z2, (Modifier) null, (EnterTransition) null, (ExitTransition) null, (String) null, ComposableLambdaKt.rememberComposableLambda(-1606794357, z, verticalVolumePanelContentKt$$ExternalSyntheticLambda0, composerStartRestartGroup, 54), composerStartRestartGroup, 1572870, 30);
                z = z;
                i4 = 0;
            }
            boolean z3 = z;
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(-1378155679);
            for (Iterator it2 = componentsLayout.contentComponents.iterator(); it2.hasNext(); it2 = it2) {
                ComponentState componentState2 = (ComponentState) it2.next();
                boolean z4 = componentState2.isVisible;
                VerticalVolumePanelContentKt$$ExternalSyntheticLambda0 verticalVolumePanelContentKt$$ExternalSyntheticLambda02 = new VerticalVolumePanelContentKt$$ExternalSyntheticLambda0(z3 ? 1 : 0);
                verticalVolumePanelContentKt$$ExternalSyntheticLambda02.f$0 = componentState2;
                verticalVolumePanelContentKt$$ExternalSyntheticLambda02.f$1 = volumePanelComposeScope;
                VarHandle.storeStoreFence();
                AnimatedVisibilityKt.AnimatedVisibility(columnScopeInstance, z4, (Modifier) null, (EnterTransition) null, (ExitTransition) null, (String) null, ComposableLambdaKt.rememberComposableLambda(-904598156, z3, verticalVolumePanelContentKt$$ExternalSyntheticLambda02, composerStartRestartGroup, i2), composerStartRestartGroup, 1572870, 30);
                i2 = i2;
            }
            int i5 = i2;
            composerStartRestartGroup.endReplaceGroup();
            List list = componentsLayout.footerComponents;
            VerticalVolumePanelContentKt$$ExternalSyntheticLambda2 verticalVolumePanelContentKt$$ExternalSyntheticLambda2 = new VerticalVolumePanelContentKt$$ExternalSyntheticLambda2();
            verticalVolumePanelContentKt$$ExternalSyntheticLambda2.f$0 = volumePanelComposeScope;
            VarHandle.storeStoreFence();
            AnimatedContentKt.AnimatedContent(list, null, null, null, "FooterComponentAnimation", null, ComposableLambdaKt.rememberComposableLambda(991343342, z3, verticalVolumePanelContentKt$$ExternalSyntheticLambda2, composerStartRestartGroup, i5), composerStartRestartGroup, 1597440, 46);
            composerStartRestartGroup.endNode();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            VerticalVolumePanelContentKt$$ExternalSyntheticLambda3 verticalVolumePanelContentKt$$ExternalSyntheticLambda3 = new VerticalVolumePanelContentKt$$ExternalSyntheticLambda3();
            verticalVolumePanelContentKt$$ExternalSyntheticLambda3.f$0 = volumePanelComposeScope;
            verticalVolumePanelContentKt$$ExternalSyntheticLambda3.f$1 = componentsLayout;
            verticalVolumePanelContentKt$$ExternalSyntheticLambda3.f$2 = modifier;
            verticalVolumePanelContentKt$$ExternalSyntheticLambda3.f$3 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(verticalVolumePanelContentKt$$ExternalSyntheticLambda3);
        }
    }
}
