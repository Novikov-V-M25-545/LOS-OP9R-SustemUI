package com.android.systemui.screencapture.record.smallscreen.player.ui.compose;

import android.view.Surface;
import androidx.compose.foundation.BaseAndroidExternalSurfaceState$dispatchSurfaceCreated$1$receiver$1;
import com.android.systemui.screencapture.record.smallscreen.player.ui.viewmodel.VideoPlayerViewModel;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function5;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class VideoPlayer$Content$1$1$1$1$1 extends SuspendLambda implements Function5 {
    final /* synthetic */ VideoPlayerViewModel $playerViewModel;
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoPlayer$Content$1$1$1$1$1(VideoPlayerViewModel videoPlayerViewModel, Continuation continuation) {
        super(5, continuation);
        this.$playerViewModel = videoPlayerViewModel;
    }

    @Override // kotlin.jvm.functions.Function5
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        ((Number) obj3).intValue();
        ((Number) obj4).intValue();
        VideoPlayer$Content$1$1$1$1$1 videoPlayer$Content$1$1$1$1$1 = new VideoPlayer$Content$1$1$1$1$1(this.$playerViewModel, (Continuation) obj5);
        videoPlayer$Content$1$1$1$1$1.L$0 = (BaseAndroidExternalSurfaceState$dispatchSurfaceCreated$1$receiver$1) obj;
        videoPlayer$Content$1$1$1$1$1.L$1 = (Surface) obj2;
        return videoPlayer$Content$1$1$1$1$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        BaseAndroidExternalSurfaceState$dispatchSurfaceCreated$1$receiver$1 baseAndroidExternalSurfaceState$dispatchSurfaceCreated$1$receiver$1 = (BaseAndroidExternalSurfaceState$dispatchSurfaceCreated$1$receiver$1) this.L$0;
        Surface surface = (Surface) this.L$1;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            VideoPlayerViewModel videoPlayerViewModel = this.$playerViewModel;
            this.L$0 = baseAndroidExternalSurfaceState$dispatchSurfaceCreated$1$receiver$1;
            this.L$1 = surface;
            this.label = 1;
            if (videoPlayerViewModel.onSurfaceCreated(surface, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        VideoPlayerViewModel videoPlayerViewModel2 = this.$playerViewModel;
        VideoPlayer$$ExternalSyntheticLambda1 videoPlayer$$ExternalSyntheticLambda1 = new VideoPlayer$$ExternalSyntheticLambda1(1);
        videoPlayer$$ExternalSyntheticLambda1.f$0 = videoPlayerViewModel2;
        VarHandle.storeStoreFence();
        baseAndroidExternalSurfaceState$dispatchSurfaceCreated$1$receiver$1.$$delegate_0.onSurfaceDestroyed = videoPlayer$$ExternalSyntheticLambda1;
        return Unit.INSTANCE;
    }
}
