package com.android.systemui.screencapture.record.smallscreen.player.ui.viewmodel;

import android.media.MediaPlayer;
import androidx.compose.foundation.text.input.internal.AndroidLegacyPlatformTextInputServiceAdapter$startInput$2$1$1$$ExternalSyntheticOutline0;
import com.android.systemui.kairos.BuildScopeKt;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.channels.ProducerScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class VideoPlayerControlsViewModelKt$currentPositionFlow$seeking$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ MediaPlayer $this_currentPositionFlow;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoPlayerControlsViewModelKt$currentPositionFlow$seeking$1(MediaPlayer mediaPlayer, Continuation continuation) {
        super(2, continuation);
        this.$this_currentPositionFlow = mediaPlayer;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        VideoPlayerControlsViewModelKt$currentPositionFlow$seeking$1 videoPlayerControlsViewModelKt$currentPositionFlow$seeking$1 = new VideoPlayerControlsViewModelKt$currentPositionFlow$seeking$1(this.$this_currentPositionFlow, continuation);
        videoPlayerControlsViewModelKt$currentPositionFlow$seeking$1.L$0 = obj;
        return videoPlayerControlsViewModelKt$currentPositionFlow$seeking$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ((VideoPlayerControlsViewModelKt$currentPositionFlow$seeking$1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        return CoroutineSingletons.COROUTINE_SUSPENDED;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ProducerScope producerScope = (ProducerScope) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            throw AndroidLegacyPlatformTextInputServiceAdapter$startInput$2$1$1$$ExternalSyntheticOutline0.m(obj);
        }
        ResultKt.throwOnFailure(obj);
        VideoPlayerControlsViewModelKt$currentPositionFlow$seeking$1$listener$1 videoPlayerControlsViewModelKt$currentPositionFlow$seeking$1$listener$1 = new VideoPlayerControlsViewModelKt$currentPositionFlow$seeking$1$listener$1();
        videoPlayerControlsViewModelKt$currentPositionFlow$seeking$1$listener$1.$$this$conflatedCallbackFlow = producerScope;
        VarHandle.storeStoreFence();
        this.$this_currentPositionFlow.setOnSeekCompleteListener(videoPlayerControlsViewModelKt$currentPositionFlow$seeking$1$listener$1);
        MediaPlayer mediaPlayer = this.$this_currentPositionFlow;
        VideoPlayerControlsViewModelKt$onComplete$1$$ExternalSyntheticLambda0 videoPlayerControlsViewModelKt$onComplete$1$$ExternalSyntheticLambda0 = new VideoPlayerControlsViewModelKt$onComplete$1$$ExternalSyntheticLambda0(1);
        videoPlayerControlsViewModelKt$onComplete$1$$ExternalSyntheticLambda0.f$0 = mediaPlayer;
        VarHandle.storeStoreFence();
        this.L$0 = null;
        this.L$1 = null;
        this.label = 1;
        BuildScopeKt.awaitClose(videoPlayerControlsViewModelKt$onComplete$1$$ExternalSyntheticLambda0, this);
        return coroutineSingletons;
    }
}
