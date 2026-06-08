package com.android.systemui.media.controls.ui.controller;

import android.content.res.Configuration;
import com.android.systemui.statusbar.policy.ConfigurationController;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class KeyguardMediaController$setUpListenersAndCallbacks$3 implements ConfigurationController.ConfigurationListener {
    public /* synthetic */ KeyguardMediaController this$0;

    @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
    public final void onConfigChanged(Configuration configuration) {
        KeyguardMediaController keyguardMediaController = this.this$0;
        boolean zShouldUseSplitNotificationShade = keyguardMediaController.splitShadeStateController.shouldUseSplitNotificationShade(keyguardMediaController.context.getResources());
        if (keyguardMediaController.useSplitShade == zShouldUseSplitNotificationShade) {
            return;
        }
        keyguardMediaController.useSplitShade = zShouldUseSplitNotificationShade;
        keyguardMediaController.reattachHostView();
        keyguardMediaController.refreshMediaPosition("useSplitShade changed");
    }
}
