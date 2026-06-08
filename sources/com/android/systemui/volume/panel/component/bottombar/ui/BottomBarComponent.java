package com.android.systemui.volume.panel.component.bottombar.ui;

import androidx.compose.animation.AnimatedContentKt$$ExternalSyntheticOutline0;
import androidx.compose.animation.CrossfadeKt$Crossfade$5$1$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.RowKt;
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
import com.android.compose.PlatformButtonsKt;
import com.android.systemui.volume.panel.component.bottombar.ui.viewmodel.BottomBarViewModel;
import com.android.systemui.volume.panel.ui.composable.ComposeVolumePanelUiComponent;
import com.android.systemui.volume.panel.ui.composable.VolumePanelComposeScope;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReference;
import kotlin.jvm.internal.Intrinsics;
import lineageos.hardware.LineageHardwareManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class BottomBarComponent implements ComposeVolumePanelUiComponent {
    public BottomBarViewModel viewModel;

    @Override // com.android.systemui.volume.panel.ui.composable.ComposeVolumePanelUiComponent
    public final void Content(VolumePanelComposeScope volumePanelComposeScope, Modifier modifier, Composer composer, int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(695359912);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(volumePanelComposeScope) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(modifier) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(this) ? LineageHardwareManager.FEATURE_SUNLIGHT_ENHANCEMENT : 128;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 147) != 146, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.volume.panel.component.bottombar.ui.BottomBarComponent.Content (BottomBarComponent.kt:45)");
            }
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(SizeKt.m133heightInVpY3zN4$default(modifier, Dp.m739constructorimpl(volumePanelComposeScope.state.isLargeScreen ? 54 : 48), 0.0f, 2, null), 0.0f, 1, null);
            Arrangement.HorizontalOrVertical spaceBetween = Arrangement.INSTANCE.getSpaceBetween();
            Alignment.Companion.getClass();
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(spaceBetween, Alignment.Companion.CenterVertically, composerStartRestartGroup, 54);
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
            Function2 function2M = CrossfadeKt$Crossfade$5$1$$ExternalSyntheticOutline0.m(companion, composerM326constructorimpl, measurePolicyRowMeasurePolicy, composerM326constructorimpl, currentCompositionLocalMap);
            if (composerM326constructorimpl.getInserting() || !Intrinsics.areEqual(composerM326constructorimpl.rememberedValue(), Integer.valueOf(iHashCode))) {
                AnimatedContentKt$$ExternalSyntheticOutline0.m(iHashCode, composerM326constructorimpl, iHashCode, function2M);
            }
            Updater.m327setimpl(composerM326constructorimpl, modifierMaterializeModifier, companion.getSetModifier());
            BottomBarViewModel bottomBarViewModel = this.viewModel;
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(bottomBarViewModel);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.Companion.getEmpty()) {
                BottomBarComponent$Content$1$1$1 bottomBarComponent$Content$1$1$1 = new BottomBarComponent$Content$1$1$1(0, bottomBarViewModel, BottomBarViewModel.class, "onSettingsClicked", "onSettingsClicked()V", 0);
                composerStartRestartGroup.updateRememberedValue(bottomBarComponent$Content$1$1$1);
                objRememberedValue = bottomBarComponent$Content$1$1$1;
            }
            PlatformButtonsKt.PlatformOutlinedButton((Function0) ((FunctionReference) objRememberedValue), null, false, null, null, ComposableSingletons$BottomBarComponentKt.lambda$714543523, composerStartRestartGroup, 196608, 30);
            BottomBarViewModel bottomBarViewModel2 = this.viewModel;
            boolean zChangedInstance2 = composerStartRestartGroup.changedInstance(bottomBarViewModel2);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance2 || objRememberedValue2 == Composer.Companion.getEmpty()) {
                BottomBarComponent$Content$1$2$1 bottomBarComponent$Content$1$2$1 = new BottomBarComponent$Content$1$2$1(0, bottomBarViewModel2, BottomBarViewModel.class, "onDoneClicked", "onDoneClicked()V", 0);
                composerStartRestartGroup.updateRememberedValue(bottomBarComponent$Content$1$2$1);
                objRememberedValue2 = bottomBarComponent$Content$1$2$1;
            }
            PlatformButtonsKt.PlatformButton((Function0) ((FunctionReference) objRememberedValue2), null, false, null, null, null, ComposableSingletons$BottomBarComponentKt.lambda$3420420, composerStartRestartGroup, 1572864, 62);
            composerStartRestartGroup = composerStartRestartGroup;
            composerStartRestartGroup.endNode();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            BottomBarComponent$$ExternalSyntheticLambda0 bottomBarComponent$$ExternalSyntheticLambda0 = new BottomBarComponent$$ExternalSyntheticLambda0();
            bottomBarComponent$$ExternalSyntheticLambda0.f$0 = this;
            bottomBarComponent$$ExternalSyntheticLambda0.f$1 = volumePanelComposeScope;
            bottomBarComponent$$ExternalSyntheticLambda0.f$2 = modifier;
            bottomBarComponent$$ExternalSyntheticLambda0.f$3 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(bottomBarComponent$$ExternalSyntheticLambda0);
        }
    }
}
