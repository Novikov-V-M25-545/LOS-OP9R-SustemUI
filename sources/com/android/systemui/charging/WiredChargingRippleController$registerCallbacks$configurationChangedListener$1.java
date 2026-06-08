package com.android.systemui.charging;

import android.content.res.Configuration;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.android.wm.shell.R;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class WiredChargingRippleController$registerCallbacks$configurationChangedListener$1 implements ConfigurationController.ConfigurationListener {
    public /* synthetic */ WiredChargingRippleController this$0;

    @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
    public final void onConfigChanged(Configuration configuration) {
        WiredChargingRippleController wiredChargingRippleController = this.this$0;
        wiredChargingRippleController.normalizedPortPosX = wiredChargingRippleController.context.getResources().getFloat(R.dimen.physical_charger_port_location_normalized_x);
        wiredChargingRippleController.normalizedPortPosY = wiredChargingRippleController.context.getResources().getFloat(R.dimen.physical_charger_port_location_normalized_y);
    }

    @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
    public final void onThemeChanged() {
        this.this$0.updateRippleColor();
    }

    @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
    public final void onUiModeChanged() {
        this.this$0.updateRippleColor();
    }
}
