package com.android.systemui.volume.panel.component.volume.ui.composable;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.unit.Dp;
import com.android.compose.PlatformSliderColors;
import com.android.compose.grid.GridsKt;
import java.lang.invoke.VarHandle;
import java.util.List;
import lineageos.hardware.LineageHardwareManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class GridVolumeSlidersKt {
    public static final void GridVolumeSliders(List list, PlatformSliderColors platformSliderColors, Modifier modifier, Composer composer, int i) {
        Modifier modifier2;
        Composer composerStartRestartGroup = composer.startRestartGroup(1558765346);
        int i2 = (composerStartRestartGroup.changedInstance(list) ? 4 : 2) | i | (composerStartRestartGroup.changed(platformSliderColors) ? 32 : 16) | (composerStartRestartGroup.changed(modifier) ? LineageHardwareManager.FEATURE_SUNLIGHT_ENHANCEMENT : 128);
        if (composerStartRestartGroup.shouldExecute((i2 & 147) != 146, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.volume.panel.component.volume.ui.composable.GridVolumeSliders (GridVolumeSliders.kt:32)");
            }
            if (list.isEmpty()) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            float fM739constructorimpl = Dp.m739constructorimpl(16);
            float fM739constructorimpl2 = Dp.m739constructorimpl(24);
            GridVolumeSlidersKt$$ExternalSyntheticLambda0 gridVolumeSlidersKt$$ExternalSyntheticLambda0 = new GridVolumeSlidersKt$$ExternalSyntheticLambda0();
            gridVolumeSlidersKt$$ExternalSyntheticLambda0.f$0 = list;
            gridVolumeSlidersKt$$ExternalSyntheticLambda0.f$1 = platformSliderColors;
            VarHandle.storeStoreFence();
            modifier2 = modifier;
            GridsKt.m853VerticalGridvz2T9sI(2, modifier2, fM739constructorimpl, fM739constructorimpl2, ComposableLambdaKt.rememberComposableLambda(-826494507, true, gridVolumeSlidersKt$$ExternalSyntheticLambda0, composerStartRestartGroup, 54), composerStartRestartGroup, ((i2 >> 3) & 112) | 28038);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            modifier2 = modifier;
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            GridVolumeSlidersKt$$ExternalSyntheticLambda1 gridVolumeSlidersKt$$ExternalSyntheticLambda1 = new GridVolumeSlidersKt$$ExternalSyntheticLambda1();
            gridVolumeSlidersKt$$ExternalSyntheticLambda1.f$0 = list;
            gridVolumeSlidersKt$$ExternalSyntheticLambda1.f$1 = platformSliderColors;
            gridVolumeSlidersKt$$ExternalSyntheticLambda1.f$2 = modifier2;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(gridVolumeSlidersKt$$ExternalSyntheticLambda1);
        }
    }
}
