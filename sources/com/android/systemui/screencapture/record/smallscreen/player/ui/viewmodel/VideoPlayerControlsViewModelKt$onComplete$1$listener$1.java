package com.android.systemui.screencapture.record.smallscreen.player.ui.viewmodel;

import android.media.MediaPlayer;
import kotlin.Unit;
import kotlinx.coroutines.channels.ProducerCoroutine;
import kotlinx.coroutines.channels.ProducerScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class VideoPlayerControlsViewModelKt$onComplete$1$listener$1 implements MediaPlayer.OnCompletionListener {
    public /* synthetic */ ProducerScope $$this$callbackFlow;

    @Override // android.media.MediaPlayer.OnCompletionListener
    public final void onCompletion(MediaPlayer mediaPlayer) {
        ((ProducerCoroutine) this.$$this$callbackFlow).mo2676trySendJP2dKIU(Unit.INSTANCE);
    }
}
