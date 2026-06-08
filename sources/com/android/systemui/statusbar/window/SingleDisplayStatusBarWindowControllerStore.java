package com.android.systemui.statusbar.window;

import android.content.Context;
import android.view.WindowManager;
import android.window.DesktopExperienceFlags;
import com.android.systemui.dagger.DaggerReferenceGlobalRootComponent;
import com.android.systemui.display.data.repository.PerDisplayStore;
import com.android.systemui.display.data.repository.SingleDisplayStore;
import com.android.systemui.statusbar.core.StatusBarConnectedDisplays;
import com.android.systemui.statusbar.data.repository.StatusBarConfigurationController;
import com.android.systemui.statusbar.data.repository.StatusBarConfigurationControllerStore;
import com.android.systemui.statusbar.data.repository.StatusBarContentInsetsProviderStore;
import com.android.systemui.statusbar.layout.StatusBarContentInsetsProvider;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class SingleDisplayStatusBarWindowControllerStore implements StatusBarWindowControllerStore, PerDisplayStore {
    public final /* synthetic */ SingleDisplayStore $$delegate_0;

    public SingleDisplayStatusBarWindowControllerStore(Context context, WindowManager windowManager, DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass8 anonymousClass8, StatusBarConfigurationControllerStore statusBarConfigurationControllerStore, StatusBarContentInsetsProviderStore statusBarContentInsetsProviderStore) {
        this.$$delegate_0 = new SingleDisplayStore(anonymousClass8.create(context, windowManager, (StatusBarConfigurationController) statusBarConfigurationControllerStore.getDefaultDisplay(), (StatusBarContentInsetsProvider) statusBarContentInsetsProviderStore.getDefaultDisplay(), 0));
        DesktopExperienceFlags.DesktopExperienceFlag desktopExperienceFlag = StatusBarConnectedDisplays.FLAG;
        if (StatusBarConnectedDisplays.FLAG.isTrue()) {
            throw new IllegalStateException("Legacy code path not supported when com.android.systemui.shared.status_bar_connected_displays is enabled.".toString());
        }
    }

    @Override // com.android.systemui.display.data.repository.PerDisplayStore
    public final Object forDisplay(int i) {
        return (StatusBarWindowController) this.$$delegate_0.defaultDisplay;
    }

    @Override // com.android.systemui.display.data.repository.PerDisplayStore
    public final Object getDefaultDisplay() {
        return (StatusBarWindowController) this.$$delegate_0.defaultDisplay;
    }
}
