package com.android.systemui.media.controls.ui.controller;

import android.view.View;
import com.android.systemui.media.controls.ui.view.MediaViewHolder;
import com.android.systemui.media.controls.util.MediaUiEvent;
import com.android.systemui.media.controls.util.MediaUiEventLogger;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class MediaControlPanel$$ExternalSyntheticLambda6 implements View.OnLongClickListener {
    public /* synthetic */ MediaControlPanel f$0;

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        MediaControlPanel mediaControlPanel = this.f$0;
        MediaViewController mediaViewController = mediaControlPanel.mMediaViewController;
        if (mediaControlPanel.mFalsingManager.isFalseLongTap(1)) {
            return true;
        }
        if (mediaViewController.isGutsVisible) {
            mediaControlPanel.closeGuts(false);
            return true;
        }
        MediaViewHolder mediaViewHolder = mediaControlPanel.mMediaViewHolder;
        if (mediaViewHolder != null) {
            mediaViewHolder.marquee(true);
        }
        if (!mediaViewController.isGutsVisible) {
            mediaViewController.isGutsVisible = true;
            mediaViewController.animateNextStateChange = true;
            mediaViewController.animationDuration = 234L;
            mediaViewController.animationDelay = 0L;
            mediaViewController.setCurrentState(mediaViewController.currentStartLocation, mediaViewController.currentEndLocation, mediaViewController.currentTransitionProgress, false, true);
        }
        if (mediaControlPanel.mMediaViewHolder != null) {
            mediaControlPanel.bindPlayerContentDescription(mediaControlPanel.mMediaData);
        }
        MediaUiEventLogger mediaUiEventLogger = mediaControlPanel.mLogger;
        mediaUiEventLogger.logger.logWithInstanceId(MediaUiEvent.OPEN_LONG_PRESS, mediaControlPanel.mUid, mediaControlPanel.mPackageName, mediaControlPanel.mInstanceId);
        return true;
    }
}
