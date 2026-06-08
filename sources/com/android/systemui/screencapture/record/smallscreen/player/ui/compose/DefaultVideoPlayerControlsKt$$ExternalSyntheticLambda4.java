package com.android.systemui.screencapture.record.smallscreen.player.ui.compose;

import android.media.MediaPlayer;
import com.android.systemui.screencapture.record.smallscreen.player.ui.viewmodel.VideoPlayerControlsViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class DefaultVideoPlayerControlsKt$$ExternalSyntheticLambda4 implements Function0 {
    public /* synthetic */ VideoPlayerControlsViewModel f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        VideoPlayerControlsViewModel videoPlayerControlsViewModel = this.f$0;
        Boolean bool = videoPlayerControlsViewModel.wasPlayingBeforeSeek;
        if (bool != null) {
            boolean zBooleanValue = bool.booleanValue();
            MediaPlayer mediaPlayer = videoPlayerControlsViewModel.mediaPlayer;
            try {
                if (zBooleanValue) {
                    mediaPlayer.start();
                } else {
                    mediaPlayer.pause();
                }
            } catch (IllegalStateException unused) {
            }
        }
        videoPlayerControlsViewModel.wasPlayingBeforeSeek = null;
        return Unit.INSTANCE;
    }
}
