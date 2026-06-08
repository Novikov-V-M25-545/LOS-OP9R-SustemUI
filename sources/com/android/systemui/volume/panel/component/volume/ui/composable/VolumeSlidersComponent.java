package com.android.systemui.volume.panel.component.volume.ui.composable;

import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.ui.Modifier;
import androidx.lifecycle.compose.FlowExtKt;
import com.android.compose.PlatformSliderDefaults;
import com.android.systemui.volume.panel.component.volume.ui.viewmodel.AudioVolumeComponentViewModel;
import com.android.systemui.volume.panel.component.volume.ui.viewmodel.SlidersExpandableViewModel;
import com.android.systemui.volume.panel.ui.composable.ComposeVolumePanelUiComponent;
import com.android.systemui.volume.panel.ui.composable.VolumePanelComposeScope;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReference;
import kotlinx.coroutines.flow.FlowKt;
import lineageos.hardware.LineageHardwareManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class VolumeSlidersComponent implements ComposeVolumePanelUiComponent {
    public AudioVolumeComponentViewModel viewModel;

    @Override // com.android.systemui.volume.panel.ui.composable.ComposeVolumePanelUiComponent
    public final void Content(VolumePanelComposeScope volumePanelComposeScope, Modifier modifier, Composer composer, int i) {
        int i2;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        VolumeSlidersComponent$$ExternalSyntheticLambda0 volumeSlidersComponent$$ExternalSyntheticLambda0;
        AudioVolumeComponentViewModel audioVolumeComponentViewModel = this.viewModel;
        Composer composerStartRestartGroup = composer.startRestartGroup(1711119471);
        int i3 = 2;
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
        int i4 = 0;
        int i5 = 1;
        if (composerStartRestartGroup.shouldExecute((i2 & 147) != 146, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.volume.panel.component.volume.ui.composable.VolumeSlidersComponent.Content (VolumeSlidersComponent.kt:39)");
            }
            MutableState mutableStateCollectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(audioVolumeComponentViewModel.sliderViewModels, composerStartRestartGroup);
            if (((List) mutableStateCollectAsStateWithLifecycle.getValue()).isEmpty()) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup == null) {
                    return;
                } else {
                    volumeSlidersComponent$$ExternalSyntheticLambda0 = new VolumeSlidersComponent$$ExternalSyntheticLambda0(i4);
                }
            } else {
                if (volumePanelComposeScope.state.isLargeScreen) {
                    composerStartRestartGroup.startReplaceGroup(-1006365661);
                    GridVolumeSlidersKt.GridVolumeSliders((List) mutableStateCollectAsStateWithLifecycle.getValue(), PlatformSliderDefaults.defaultPlatformSliderColors(composerStartRestartGroup), SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, null), composerStartRestartGroup, 0);
                    composerStartRestartGroup.endReplaceGroup();
                } else {
                    composerStartRestartGroup.startReplaceGroup(-1006100642);
                    MutableState mutableStateCollectAsStateWithLifecycle2 = FlowExtKt.collectAsStateWithLifecycle(volumePanelComposeScope.state.orientation == 1 ? audioVolumeComponentViewModel.portraitExpandable : FlowKt.flowOf(SlidersExpandableViewModel.Fixed.INSTANCE), SlidersExpandableViewModel.Unavailable.INSTANCE, composerStartRestartGroup, 48);
                    if (((SlidersExpandableViewModel) mutableStateCollectAsStateWithLifecycle2.getValue()) instanceof SlidersExpandableViewModel.Unavailable) {
                        composerStartRestartGroup.endReplaceGroup();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup == null) {
                            return;
                        } else {
                            volumeSlidersComponent$$ExternalSyntheticLambda0 = new VolumeSlidersComponent$$ExternalSyntheticLambda0(i5);
                        }
                    } else {
                        SlidersExpandableViewModel slidersExpandableViewModel = (SlidersExpandableViewModel) mutableStateCollectAsStateWithLifecycle2.getValue();
                        SlidersExpandableViewModel.Expandable expandable = slidersExpandableViewModel instanceof SlidersExpandableViewModel.Expandable ? (SlidersExpandableViewModel.Expandable) slidersExpandableViewModel : null;
                        boolean z = expandable != null ? expandable.isExpanded : true;
                        List list = (List) mutableStateCollectAsStateWithLifecycle.getValue();
                        AudioVolumeComponentViewModel audioVolumeComponentViewModel2 = this.viewModel;
                        boolean zChangedInstance = composerStartRestartGroup.changedInstance(audioVolumeComponentViewModel2);
                        Object objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (zChangedInstance || objRememberedValue == Composer.Companion.getEmpty()) {
                            VolumeSlidersComponent$Content$3$1 volumeSlidersComponent$Content$3$1 = new VolumeSlidersComponent$Content$3$1(1, audioVolumeComponentViewModel2, AudioVolumeComponentViewModel.class, "onExpandedChanged", "onExpandedChanged(Z)V", 0);
                            composerStartRestartGroup.updateRememberedValue(volumeSlidersComponent$Content$3$1);
                            objRememberedValue = volumeSlidersComponent$Content$3$1;
                        }
                        ColumnVolumeSlidersKt.ColumnVolumeSliders(list, z, (Function1) ((FunctionReference) objRememberedValue), PlatformSliderDefaults.defaultPlatformSliderColors(composerStartRestartGroup), ((SlidersExpandableViewModel) mutableStateCollectAsStateWithLifecycle2.getValue()) instanceof SlidersExpandableViewModel.Expandable, SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, null), composerStartRestartGroup, 0);
                        composerStartRestartGroup.endReplaceGroup();
                    }
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            volumeSlidersComponent$$ExternalSyntheticLambda0.f$0 = this;
            volumeSlidersComponent$$ExternalSyntheticLambda0.f$1 = volumePanelComposeScope;
            volumeSlidersComponent$$ExternalSyntheticLambda0.f$2 = modifier;
            volumeSlidersComponent$$ExternalSyntheticLambda0.f$3 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(volumeSlidersComponent$$ExternalSyntheticLambda0);
        }
        composerStartRestartGroup.skipToGroupEnd();
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            volumeSlidersComponent$$ExternalSyntheticLambda0 = new VolumeSlidersComponent$$ExternalSyntheticLambda0(i3);
            volumeSlidersComponent$$ExternalSyntheticLambda0.f$0 = this;
            volumeSlidersComponent$$ExternalSyntheticLambda0.f$1 = volumePanelComposeScope;
            volumeSlidersComponent$$ExternalSyntheticLambda0.f$2 = modifier;
            volumeSlidersComponent$$ExternalSyntheticLambda0.f$3 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(volumeSlidersComponent$$ExternalSyntheticLambda0);
        }
    }
}
