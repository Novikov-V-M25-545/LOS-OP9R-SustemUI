package com.android.systemui.media.controls.domain.pipeline;

import android.media.session.MediaController;
import android.media.session.PlaybackState;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MediaActionsKt$getCustomAction$1 implements Runnable {
    public /* synthetic */ MediaController $controller;
    public /* synthetic */ PlaybackState.CustomAction $customAction;

    @Override // java.lang.Runnable
    public final void run() {
        MediaController.TransportControls transportControls = this.$controller.getTransportControls();
        PlaybackState.CustomAction customAction = this.$customAction;
        transportControls.sendCustomAction(customAction, customAction.getExtras());
    }
}
