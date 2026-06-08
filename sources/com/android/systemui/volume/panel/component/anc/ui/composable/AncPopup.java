package com.android.systemui.volume.panel.component.anc.ui.composable;

import androidx.compose.foundation.BasicMarqueeKt;
import androidx.compose.material3.TextKt;
import androidx.compose.material3.Typography;
import androidx.compose.material3.TypographyKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.text.style.TextAlign;
import com.android.internal.logging.UiEventLogger;
import com.android.systemui.volume.panel.component.anc.ui.viewmodel.AncViewModel;
import com.android.systemui.volume.panel.component.popup.ui.composable.VolumePanelPopup;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class AncPopup {
    public UiEventLogger uiEventLogger;
    public AncViewModel viewModel;
    public VolumePanelPopup volumePanelPopup;

    /* JADX WARN: Removed duplicated region for block: B:32:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00ea  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void Content(com.android.systemui.statusbar.phone.SystemUIDialog r21, androidx.compose.runtime.Composer r22, int r23) {
        /*
            Method dump skipped, instruction units count: 375
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.volume.panel.component.anc.ui.composable.AncPopup.Content(com.android.systemui.statusbar.phone.SystemUIDialog, androidx.compose.runtime.Composer, int):void");
    }

    public final void Title(Composer composer, int i) {
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(1967543205);
        int i2 = i & 1;
        if (composerStartRestartGroup.shouldExecute(i2 != 0, i2)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.volume.panel.component.anc.ui.composable.AncPopup.Title (AncPopup.kt:57)");
            }
            Modifier modifierM33basicMarquee1Mj1MLw$default = BasicMarqueeKt.m33basicMarquee1Mj1MLw$default(Modifier.Companion, 0, 0, 63);
            String strStringResource = StringResources_androidKt.stringResource(composerStartRestartGroup, R.string.volume_panel_noise_control_title);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("androidx.compose.material3.MaterialTheme.<get-typography> (MaterialTheme.kt:130)");
            }
            Typography typography = (Typography) composerStartRestartGroup.consume(TypographyKt.LocalTypography);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            composer2 = composerStartRestartGroup;
            TextKt.m310TextNvy7gAk(strStringResource, modifierM33basicMarquee1Mj1MLw$default, 0L, 0L, null, 0L, TextAlign.m712boximpl(3), 0L, 0, false, 1, 0, typography.titleMedium, composer2, 48, 24576, 113660);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            AncPopup$$ExternalSyntheticLambda7 ancPopup$$ExternalSyntheticLambda7 = new AncPopup$$ExternalSyntheticLambda7();
            ancPopup$$ExternalSyntheticLambda7.f$0 = this;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(ancPopup$$ExternalSyntheticLambda7);
        }
    }
}
