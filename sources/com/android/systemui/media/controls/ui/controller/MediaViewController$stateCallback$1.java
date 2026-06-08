package com.android.systemui.media.controls.ui.controller;

import com.android.systemui.media.controls.ui.controller.MediaHostStatesManager;
import com.android.systemui.media.controls.ui.view.MediaHostState;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MediaViewController$stateCallback$1 implements MediaHostStatesManager.Callback {
    public /* synthetic */ MediaViewController this$0;

    @Override // com.android.systemui.media.controls.ui.controller.MediaHostStatesManager.Callback
    public final void onHostStateChanged(int i, MediaHostState mediaHostState) {
        MediaViewController mediaViewController = this.this$0;
        int i2 = mediaViewController.currentEndLocation;
        if (i == i2 || i == mediaViewController.currentStartLocation) {
            mediaViewController.setCurrentState(mediaViewController.currentStartLocation, i2, mediaViewController.currentTransitionProgress, false, false);
        }
    }
}
