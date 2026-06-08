package com.android.systemui.statusbar.phone;

import android.window.DesktopExperienceFlags;
import com.android.systemui.display.data.repository.PerDisplayStore;
import com.android.systemui.display.data.repository.SingleDisplayStore;
import com.android.systemui.statusbar.core.StatusBarConnectedDisplays;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class SingleDisplayAutoHideControllerStore implements AutoHideControllerStore, PerDisplayStore {
    public final /* synthetic */ SingleDisplayStore $$delegate_0;

    public SingleDisplayAutoHideControllerStore(AutoHideController autoHideController) {
        this.$$delegate_0 = new SingleDisplayStore(autoHideController);
        DesktopExperienceFlags.DesktopExperienceFlag desktopExperienceFlag = StatusBarConnectedDisplays.FLAG;
        if (StatusBarConnectedDisplays.FLAG.isTrue()) {
            throw new IllegalStateException("Legacy code path not supported when com.android.systemui.shared.status_bar_connected_displays is enabled.".toString());
        }
    }

    @Override // com.android.systemui.display.data.repository.PerDisplayStore
    public final Object forDisplay(int i) {
        return (AutoHideController) this.$$delegate_0.defaultDisplay;
    }
}
