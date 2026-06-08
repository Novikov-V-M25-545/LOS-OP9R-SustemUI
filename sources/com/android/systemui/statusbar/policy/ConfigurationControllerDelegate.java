package com.android.systemui.statusbar.policy;

import android.content.res.Configuration;
import com.android.systemui.statusbar.phone.ConfigurationControllerImpl;
import com.android.systemui.statusbar.policy.ConfigurationController;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ConfigurationControllerDelegate implements ConfigurationController {
    public ConfigurationControllerImpl delegate;

    @Override // com.android.systemui.statusbar.phone.ConfigurationForwarder
    public final void dispatchOnMovedToDisplay(int i, Configuration configuration) {
        ConfigurationControllerImpl configurationControllerImpl = this.delegate;
        if (configurationControllerImpl == null) {
            configurationControllerImpl = null;
        }
        configurationControllerImpl.dispatchOnMovedToDisplay(i, configuration);
    }

    @Override // com.android.systemui.statusbar.policy.ConfigurationController
    public final String getNightModeName() {
        ConfigurationControllerImpl configurationControllerImpl = this.delegate;
        if (configurationControllerImpl == null) {
            configurationControllerImpl = null;
        }
        return configurationControllerImpl.getNightModeName();
    }

    @Override // com.android.systemui.statusbar.policy.ConfigurationController
    public final boolean isLayoutRtl() {
        ConfigurationControllerImpl configurationControllerImpl = this.delegate;
        if (configurationControllerImpl == null) {
            configurationControllerImpl = null;
        }
        return configurationControllerImpl.isLayoutRtl();
    }

    @Override // com.android.systemui.statusbar.policy.ConfigurationController
    public final void notifyThemeChanged() {
        ConfigurationControllerImpl configurationControllerImpl = this.delegate;
        if (configurationControllerImpl == null) {
            configurationControllerImpl = null;
        }
        configurationControllerImpl.notifyThemeChanged();
    }

    @Override // com.android.systemui.statusbar.phone.ConfigurationForwarder
    public final void onConfigurationChanged(Configuration configuration) {
        ConfigurationControllerImpl configurationControllerImpl = this.delegate;
        if (configurationControllerImpl == null) {
            configurationControllerImpl = null;
        }
        configurationControllerImpl.onConfigurationChanged(configuration);
    }

    @Override // com.android.systemui.statusbar.policy.CallbackController
    public final void addCallback(ConfigurationController.ConfigurationListener configurationListener) {
        ConfigurationControllerImpl configurationControllerImpl = this.delegate;
        if (configurationControllerImpl == null) {
            configurationControllerImpl = null;
        }
        configurationControllerImpl.getClass();
        configurationControllerImpl.addCallback(configurationListener);
    }

    @Override // com.android.systemui.statusbar.policy.CallbackController
    public final void removeCallback(ConfigurationController.ConfigurationListener configurationListener) {
        ConfigurationControllerImpl configurationControllerImpl = this.delegate;
        if (configurationControllerImpl == null) {
            configurationControllerImpl = null;
        }
        configurationControllerImpl.getClass();
        configurationControllerImpl.removeCallback(configurationListener);
    }
}
