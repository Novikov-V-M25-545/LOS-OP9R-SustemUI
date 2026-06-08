package com.android.systemui.media.controls.ui.controller;

import android.animation.ValueAnimator;
import com.android.systemui.media.controls.shared.model.MediaButton;
import com.android.systemui.media.controls.shared.model.MediaData;
import com.android.systemui.surfaceeffects.loadingeffect.LoadingEffect;
import java.lang.invoke.VarHandle;
import java.util.List;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class MediaControlPanel$$ExternalSyntheticLambda5 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ MediaControlPanel$$ExternalSyntheticLambda5(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                MediaControlPanel mediaControlPanel = (MediaControlPanel) obj;
                if (!mediaControlPanel.mMetadataAnimationHandler.isRunning()) {
                    mediaControlPanel.mMediaViewController.refreshState();
                }
                break;
            case 1:
                MediaControlPanel mediaControlPanel2 = (MediaControlPanel) obj;
                MediaData mediaData = mediaControlPanel2.mMediaData;
                MediaButton mediaButton = mediaData.semanticActions;
                mediaControlPanel2.bindScrubbingTime(mediaData);
                List list = MediaControlPanel.SEMANTIC_ACTIONS_HIDE_WHEN_SCRUBBING;
                MediaControlPanel$$ExternalSyntheticLambda22 mediaControlPanel$$ExternalSyntheticLambda22 = new MediaControlPanel$$ExternalSyntheticLambda22();
                mediaControlPanel$$ExternalSyntheticLambda22.f$0 = mediaControlPanel2;
                mediaControlPanel$$ExternalSyntheticLambda22.f$1 = mediaButton;
                VarHandle.storeStoreFence();
                list.forEach(mediaControlPanel$$ExternalSyntheticLambda22);
                if (!mediaControlPanel2.mMetadataAnimationHandler.isRunning()) {
                    mediaControlPanel2.mMediaViewController.refreshState();
                }
                break;
            default:
                LoadingEffect loadingEffect = (LoadingEffect) obj;
                if (loadingEffect.state == LoadingEffect.AnimationState.MAIN) {
                    ValueAnimator valueAnimator = loadingEffect.currentAnimator;
                    if (valueAnimator != null) {
                        valueAnimator.pause();
                    }
                    loadingEffect.currentAnimator = null;
                    loadingEffect.playEaseOut();
                }
                break;
        }
    }
}
