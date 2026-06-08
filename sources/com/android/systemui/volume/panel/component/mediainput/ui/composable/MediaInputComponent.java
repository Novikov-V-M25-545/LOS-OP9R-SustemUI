package com.android.systemui.volume.panel.component.mediainput.ui.composable;

import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.ui.Modifier;
import com.android.systemui.volume.panel.ui.composable.ComposeVolumePanelUiComponent;
import com.android.systemui.volume.panel.ui.composable.VolumePanelComposeScope;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MediaInputComponent implements ComposeVolumePanelUiComponent {
    @Override // com.android.systemui.volume.panel.ui.composable.ComposeVolumePanelUiComponent
    public final void Content(VolumePanelComposeScope volumePanelComposeScope, Modifier modifier, Composer composer, int i) {
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1914682249);
        int i2 = i & 1;
        if (composerStartRestartGroup.shouldExecute(i2 != 0, i2)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.volume.panel.component.mediainput.ui.composable.MediaInputComponent.Content (MediaInputComponent.kt:32)");
            }
            composer2 = composerStartRestartGroup;
            TextKt.m310TextNvy7gAk("Media Input", null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, composer2, 6, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            MediaInputComponent$$ExternalSyntheticLambda0 mediaInputComponent$$ExternalSyntheticLambda0 = new MediaInputComponent$$ExternalSyntheticLambda0();
            mediaInputComponent$$ExternalSyntheticLambda0.f$0 = this;
            mediaInputComponent$$ExternalSyntheticLambda0.f$1 = volumePanelComposeScope;
            mediaInputComponent$$ExternalSyntheticLambda0.f$2 = modifier;
            mediaInputComponent$$ExternalSyntheticLambda0.f$3 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(mediaInputComponent$$ExternalSyntheticLambda0);
        }
    }
}
