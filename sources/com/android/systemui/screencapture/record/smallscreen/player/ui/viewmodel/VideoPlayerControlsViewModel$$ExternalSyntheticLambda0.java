package com.android.systemui.screencapture.record.smallscreen.player.ui.viewmodel;

import android.media.MediaPlayer;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class VideoPlayerControlsViewModel$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ VideoPlayerControlsViewModel f$0;
    public /* synthetic */ int f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        VideoPlayerControlsViewModel videoPlayerControlsViewModel = this.f$0;
        int i = this.f$1;
        MediaPlayer mediaPlayer = (MediaPlayer) obj;
        if (videoPlayerControlsViewModel.wasPlayingBeforeSeek == null) {
            videoPlayerControlsViewModel.wasPlayingBeforeSeek = Boolean.valueOf(videoPlayerControlsViewModel.getPlaying());
            try {
                videoPlayerControlsViewModel.mediaPlayer.pause();
            } catch (IllegalStateException unused) {
            }
        }
        mediaPlayer.seekTo(i, 3);
        return Unit.INSTANCE;
    }
}
