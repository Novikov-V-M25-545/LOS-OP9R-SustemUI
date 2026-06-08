package com.android.systemui.screencapture.record.smallscreen.player.ui.viewmodel;

import android.media.AudioAttributes;
import android.media.MediaPlayer;
import java.io.IOException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class VideoPlayerViewModel$createPlayer$2 extends SuspendLambda implements Function2 {
    int label;
    final /* synthetic */ VideoPlayerViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoPlayerViewModel$createPlayer$2(VideoPlayerViewModel videoPlayerViewModel, Continuation continuation) {
        super(2, continuation);
        this.this$0 = videoPlayerViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new VideoPlayerViewModel$createPlayer$2(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((VideoPlayerViewModel$createPlayer$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws IOException {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        MediaPlayer mediaPlayer = new MediaPlayer(this.this$0.context);
        VideoPlayerViewModel videoPlayerViewModel = this.this$0;
        mediaPlayer.setAudioAttributes(new AudioAttributes.Builder().setContentType(3).setUsage(1).build());
        mediaPlayer.setDataSource(videoPlayerViewModel.context, videoPlayerViewModel.uri);
        mediaPlayer.prepare();
        mediaPlayer.setVideoScalingMode(1);
        mediaPlayer.setVolume(1.0f);
        mediaPlayer.seekTo(0);
        return mediaPlayer;
    }
}
