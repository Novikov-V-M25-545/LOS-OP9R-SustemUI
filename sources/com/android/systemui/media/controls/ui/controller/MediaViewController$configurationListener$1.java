package com.android.systemui.media.controls.ui.controller;

import android.content.res.Configuration;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.android.systemui.util.animation.TransitionLayout;
import com.android.wm.shell.R;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MediaViewController$configurationListener$1 implements ConfigurationController.ConfigurationListener {
    public int lastOrientation;
    public /* synthetic */ MediaViewController this$0;

    @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
    public final void onConfigChanged(Configuration configuration) {
        if (configuration != null) {
            MediaViewController mediaViewController = this.this$0;
            TransitionLayout transitionLayout = mediaViewController.transitionLayout;
            if (transitionLayout == null || transitionLayout.getRawLayoutDirection() != configuration.getLayoutDirection()) {
                TransitionLayout transitionLayout2 = mediaViewController.transitionLayout;
                if (transitionLayout2 != null) {
                    transitionLayout2.setLayoutDirection(configuration.getLayoutDirection());
                }
                mediaViewController.refreshState();
            }
            int i = configuration.orientation;
            if (this.lastOrientation != i) {
                this.lastOrientation = i;
                mediaViewController.setBackgroundHeights(mediaViewController.context.getResources().getDimensionPixelSize(R.dimen.qs_media_session_height_expanded));
            }
            mediaViewController.refreshState();
        }
    }
}
