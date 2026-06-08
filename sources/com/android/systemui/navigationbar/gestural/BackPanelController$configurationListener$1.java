package com.android.systemui.navigationbar.gestural;

import android.content.res.Configuration;
import com.android.systemui.statusbar.policy.ConfigurationController;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class BackPanelController$configurationListener$1 implements ConfigurationController.ConfigurationListener {
    public /* synthetic */ BackPanelController this$0;

    @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
    public final void onConfigChanged(Configuration configuration) {
        this.this$0.updateConfiguration$1();
    }

    @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
    public final void onLayoutDirectionChanged(boolean z) {
        BackPanel backPanel = (BackPanel) this.this$0.mView;
        if (backPanel.arrowsPointLeft != z) {
            backPanel.invalidate();
            backPanel.arrowsPointLeft = z;
        }
    }
}
