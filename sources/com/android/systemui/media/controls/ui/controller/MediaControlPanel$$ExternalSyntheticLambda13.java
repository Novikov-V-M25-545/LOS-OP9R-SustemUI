package com.android.systemui.media.controls.ui.controller;

import android.view.View;
import android.widget.ImageButton;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class MediaControlPanel$$ExternalSyntheticLambda13 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ MediaControlPanel f$0;
    public /* synthetic */ ImageButton f$1;

    public /* synthetic */ MediaControlPanel$$ExternalSyntheticLambda13(int i) {
        this.$r8$classId = i;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.$r8$classId) {
            case 0:
                MediaControlPanel mediaControlPanel = this.f$0;
                ImageButton imageButton = this.f$1;
                mediaControlPanel.mMediaCarouselController.mediaCarouselScrollHandler.scrollByStep(-1);
                mediaControlPanel.mMultiRippleController.play(mediaControlPanel.createTouchRippleAnimation(imageButton));
                break;
            default:
                MediaControlPanel mediaControlPanel2 = this.f$0;
                ImageButton imageButton2 = this.f$1;
                mediaControlPanel2.mMediaCarouselController.mediaCarouselScrollHandler.scrollByStep(1);
                mediaControlPanel2.mMultiRippleController.play(mediaControlPanel2.createTouchRippleAnimation(imageButton2));
                break;
        }
    }
}
