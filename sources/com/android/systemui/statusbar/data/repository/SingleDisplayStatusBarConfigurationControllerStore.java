package com.android.systemui.statusbar.data.repository;

import android.window.DesktopExperienceFlags;
import com.android.systemui.display.data.repository.PerDisplayStore;
import com.android.systemui.display.data.repository.SingleDisplayStore;
import com.android.systemui.statusbar.core.StatusBarConnectedDisplays;
import com.android.systemui.statusbar.policy.ConfigurationController;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class SingleDisplayStatusBarConfigurationControllerStore implements StatusBarConfigurationControllerStore, PerDisplayStore {
    public final /* synthetic */ SingleDisplayStore $$delegate_0;

    public SingleDisplayStatusBarConfigurationControllerStore(ConfigurationController configurationController) {
        this.$$delegate_0 = new SingleDisplayStore((StatusBarConfigurationController) configurationController);
        DesktopExperienceFlags.DesktopExperienceFlag desktopExperienceFlag = StatusBarConnectedDisplays.FLAG;
        if (StatusBarConnectedDisplays.FLAG.isTrue()) {
            throw new IllegalStateException("Legacy code path not supported when com.android.systemui.shared.status_bar_connected_displays is enabled.".toString());
        }
    }

    @Override // com.android.systemui.display.data.repository.PerDisplayStore
    public final Object forDisplay(int i) {
        return (StatusBarConfigurationController) this.$$delegate_0.defaultDisplay;
    }

    @Override // com.android.systemui.display.data.repository.PerDisplayStore
    public final Object getDefaultDisplay() {
        return (StatusBarConfigurationController) this.$$delegate_0.defaultDisplay;
    }
}
