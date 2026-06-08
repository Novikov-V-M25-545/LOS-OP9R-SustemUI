package com.android.systemui.media.controls.ui.controller;

import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageButton;
import com.android.internal.logging.InstanceId;
import com.android.systemui.media.controls.util.MediaUiEvent;
import com.android.systemui.media.controls.util.MediaUiEventLogger;
import com.android.wm.shell.R;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class MediaControlPanel$$ExternalSyntheticLambda18 implements View.OnClickListener {
    public /* synthetic */ MediaControlPanel f$0;
    public /* synthetic */ ImageButton f$1;
    public /* synthetic */ Runnable f$2;
    public /* synthetic */ Drawable f$3;
    public /* synthetic */ Drawable f$4;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        MediaControlPanel mediaControlPanel = this.f$0;
        ImageButton imageButton = this.f$1;
        Runnable runnable = this.f$2;
        Object obj = this.f$3;
        Object obj2 = this.f$4;
        if (mediaControlPanel.mFalsingManager.isFalseTap(2)) {
            return;
        }
        MediaUiEventLogger mediaUiEventLogger = mediaControlPanel.mLogger;
        int id = imageButton.getId();
        int i = mediaControlPanel.mUid;
        String str = mediaControlPanel.mPackageName;
        InstanceId instanceId = mediaControlPanel.mInstanceId;
        mediaUiEventLogger.getClass();
        mediaUiEventLogger.logger.logWithInstanceId(id == R.id.actionPlayPause ? MediaUiEvent.TAP_ACTION_PLAY_PAUSE : id == R.id.actionPrev ? MediaUiEvent.TAP_ACTION_PREV : id == R.id.actionNext ? MediaUiEvent.TAP_ACTION_NEXT : MediaUiEvent.TAP_ACTION_OTHER, i, str, instanceId);
        mediaControlPanel.mWasPlaying = mediaControlPanel.isPlaying();
        mediaControlPanel.mButtonClicked = true;
        runnable.run();
        mediaControlPanel.mMultiRippleController.play(mediaControlPanel.createTouchRippleAnimation(imageButton));
        if (obj instanceof Animatable) {
            ((Animatable) obj).start();
        }
        if (obj2 instanceof Animatable) {
            ((Animatable) obj2).start();
        }
    }
}
