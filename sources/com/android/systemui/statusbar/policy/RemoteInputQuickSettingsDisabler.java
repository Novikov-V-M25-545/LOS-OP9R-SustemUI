package com.android.systemui.statusbar.policy;

import android.content.Context;
import android.content.res.Configuration;
import com.android.systemui.statusbar.CommandQueue;
import com.android.systemui.statusbar.policy.ConfigurationController;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class RemoteInputQuickSettingsDisabler implements ConfigurationController.ConfigurationListener {
    public final CommandQueue commandQueue;
    public final Context context;
    public boolean isLandscape;
    public boolean remoteInputActive;
    public boolean shouldUseSplitNotificationShade;
    public final SplitShadeStateControllerImpl splitShadeStateController;

    public RemoteInputQuickSettingsDisabler(Context context, CommandQueue commandQueue, SplitShadeStateControllerImpl splitShadeStateControllerImpl, ConfigurationController configurationController) {
        this.context = context;
        this.commandQueue = commandQueue;
        this.splitShadeStateController = splitShadeStateControllerImpl;
        this.isLandscape = context.getResources().getConfiguration().orientation == 2;
        this.shouldUseSplitNotificationShade = splitShadeStateControllerImpl.shouldUseSplitNotificationShade(context.getResources());
        configurationController.addCallback(this);
    }

    public final int adjustDisableFlags(int i) {
        return (this.remoteInputActive && this.isLandscape && !this.shouldUseSplitNotificationShade) ? i | 1 : i;
    }

    @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
    public final void onConfigChanged(Configuration configuration) {
        boolean z = false;
        boolean z2 = configuration.orientation == 2;
        if (z2 != this.isLandscape) {
            this.isLandscape = z2;
            z = true;
        }
        boolean zShouldUseSplitNotificationShade = this.splitShadeStateController.shouldUseSplitNotificationShade(this.context.getResources());
        if (zShouldUseSplitNotificationShade != this.shouldUseSplitNotificationShade) {
            this.shouldUseSplitNotificationShade = zShouldUseSplitNotificationShade;
            z = true;
        }
        if (z) {
            this.commandQueue.recomputeDisableFlags(this.context.getDisplayId(), true);
        }
    }
}
