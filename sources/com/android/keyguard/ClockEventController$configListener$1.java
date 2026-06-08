package com.android.keyguard;

import com.android.systemui.log.core.Logger;
import com.android.systemui.statusbar.policy.ConfigurationController;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ClockEventController$configListener$1 implements ConfigurationController.ConfigurationListener {
    public /* synthetic */ ClockEventController this$0;

    @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
    public final void onDensityOrFontScaleChanged() {
        ClockEventController clockEventController = this.this$0;
        Logger.i$default(clockEventController.logger, "onDensityOrFontScaleChanged", null, 2, null);
        clockEventController.updateFontSizes();
    }

    @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
    public final void onThemeChanged() {
        ClockEventController clockEventController = this.this$0;
        Logger.i$default(clockEventController.logger, "onThemeChanged", null, 2, null);
        clockEventController.updateColors();
    }
}
