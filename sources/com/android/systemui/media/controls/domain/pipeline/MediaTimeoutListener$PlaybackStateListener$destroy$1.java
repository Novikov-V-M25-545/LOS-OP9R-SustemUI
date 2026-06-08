package com.android.systemui.media.controls.domain.pipeline;

import android.media.session.MediaController;
import com.android.systemui.media.controls.domain.pipeline.MediaTimeoutListener;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MediaTimeoutListener$PlaybackStateListener$destroy$1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ MediaTimeoutListener.PlaybackStateListener this$0;

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                MediaTimeoutListener.PlaybackStateListener playbackStateListener = this.this$0;
                MediaController mediaController = playbackStateListener.mediaController;
                if (mediaController != null) {
                    mediaController.unregisterCallback(playbackStateListener);
                }
                break;
            case 1:
                MediaTimeoutListener.PlaybackStateListener playbackStateListener2 = this.this$0;
                MediaController mediaController2 = playbackStateListener2.mediaController;
                if (mediaController2 != null) {
                    mediaController2.unregisterCallback(playbackStateListener2);
                }
                break;
            default:
                this.this$0.doTimeout();
                break;
        }
    }
}
