package com.android.systemui.media.controls.ui.controller;

import android.content.res.Configuration;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.android.wm.shell.R;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MediaHierarchyManager$setUpListenersAndCallbacks$1 implements ConfigurationController.ConfigurationListener {
    public /* synthetic */ MediaHierarchyManager this$0;

    @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
    public final void onConfigChanged(Configuration configuration) {
        MediaHierarchyManager mediaHierarchyManager = this.this$0;
        mediaHierarchyManager.distanceForFullShadeTransition = mediaHierarchyManager.context.getResources().getDimensionPixelSize(R.dimen.lockscreen_shade_media_transition_distance);
        mediaHierarchyManager.inSplitShade = mediaHierarchyManager.splitShadeStateController.shouldUseSplitNotificationShade(mediaHierarchyManager.context.getResources());
        mediaHierarchyManager.updateDesiredLocation(true, true);
    }
}
