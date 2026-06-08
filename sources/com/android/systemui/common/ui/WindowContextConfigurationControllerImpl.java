package com.android.systemui.common.ui;

import android.content.res.Configuration;
import android.window.WindowContext;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.android.systemui.statusbar.policy.ConfigurationControllerDelegate;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class WindowContextConfigurationControllerImpl implements ConfigurationController {
    public WindowContextConfigurationControllerImpl$componentCallback$1 componentCallback;
    public ConfigurationControllerDelegate configurationForwarder;
    public ConfigurationControllerDelegate delegate;
    public WindowContext windowContext;

    @Override // com.android.systemui.statusbar.policy.CallbackController
    public final void addCallback(Object obj) {
        this.delegate.addCallback((ConfigurationController.ConfigurationListener) obj);
    }

    @Override // com.android.systemui.statusbar.phone.ConfigurationForwarder
    public final void dispatchOnMovedToDisplay(int i, Configuration configuration) {
        this.delegate.dispatchOnMovedToDisplay(i, configuration);
    }

    @Override // com.android.systemui.statusbar.policy.ConfigurationController
    public final String getNightModeName() {
        return this.delegate.getNightModeName();
    }

    @Override // com.android.systemui.statusbar.policy.ConfigurationController
    public final boolean isLayoutRtl() {
        return this.delegate.isLayoutRtl();
    }

    @Override // com.android.systemui.statusbar.policy.ConfigurationController
    public final void notifyThemeChanged() {
        this.delegate.notifyThemeChanged();
    }

    @Override // com.android.systemui.statusbar.phone.ConfigurationForwarder
    public final void onConfigurationChanged(Configuration configuration) {
        this.delegate.onConfigurationChanged(configuration);
    }

    @Override // com.android.systemui.statusbar.policy.CallbackController
    public final void removeCallback(Object obj) {
        this.delegate.removeCallback((ConfigurationController.ConfigurationListener) obj);
    }
}
