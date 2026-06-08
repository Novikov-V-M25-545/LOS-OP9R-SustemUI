package com.android.systemui.screencapture.record.smallscreen.player.ui.viewmodel;

import android.content.Context;
import android.media.MediaPlayer;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.SnapshotStateKt;
import com.android.systemui.lifecycle.HydratedActivatable;
import com.android.systemui.screencapture.common.ui.viewmodel.DrawableLoaderViewModel;
import com.android.systemui.screencapture.common.ui.viewmodel.DrawableLoaderViewModelImpl;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.internal.ChannelLimitedFlowMerge;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class VideoPlayerControlsViewModel extends HydratedActivatable implements DrawableLoaderViewModel {
    public final DrawableLoaderViewModelImpl drawableLoaderViewModelImpl;
    public final MediaPlayer mediaPlayer;
    public final ParcelableSnapshotMutableState muted$delegate;
    public final ParcelableSnapshotMutableState videoPositionMillis$delegate;
    public Boolean wasPlayingBeforeSeek;

    /* JADX INFO: renamed from: com.android.systemui.screencapture.record.smallscreen.player.ui.viewmodel.VideoPlayerControlsViewModel$onActivated$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.android.systemui.screencapture.record.smallscreen.player.ui.viewmodel.VideoPlayerControlsViewModel$onActivated$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class AnonymousClass1 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ VideoPlayerControlsViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(VideoPlayerControlsViewModel videoPlayerControlsViewModel, Continuation continuation) {
                super(2, continuation);
                this.this$0 = videoPlayerControlsViewModel;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass1(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                AnonymousClass1 anonymousClass1 = (AnonymousClass1) create((Unit) obj, (Continuation) obj2);
                Unit unit = Unit.INSTANCE;
                anonymousClass1.invokeSuspend(unit);
                return unit;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                VideoPlayerControlsViewModel videoPlayerControlsViewModel = this.this$0;
                MediaPlayer mediaPlayer = videoPlayerControlsViewModel.mediaPlayer;
                try {
                    videoPlayerControlsViewModel.mediaPlayer.seekTo(0);
                } catch (IllegalStateException unused) {
                }
                return Unit.INSTANCE;
            }
        }

        public AnonymousClass2(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass2 anonymousClass2 = VideoPlayerControlsViewModel.this.new AnonymousClass2(continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return FlowKt.launchIn(FlowKt.onEach(FlowKt.callbackFlow(new VideoPlayerControlsViewModelKt$onComplete$1(VideoPlayerControlsViewModel.this.mediaPlayer, null)), new AnonymousClass1(VideoPlayerControlsViewModel.this, null)), coroutineScope);
        }
    }

    public VideoPlayerControlsViewModel(MediaPlayer mediaPlayer, DrawableLoaderViewModelImpl drawableLoaderViewModelImpl) {
        super(false);
        this.mediaPlayer = mediaPlayer;
        this.drawableLoaderViewModelImpl = drawableLoaderViewModelImpl;
        int i = Duration.$r8$clinit;
        ChannelLimitedFlowMerge channelLimitedFlowMergeMerge = FlowKt.merge(FlowKt.flow(new VideoPlayerControlsViewModelKt$currentPositionFlow$polling$1(DurationKt.toDuration(10, DurationUnit.MILLISECONDS), null)), FlowConflatedKt.conflatedCallbackFlow(new VideoPlayerControlsViewModelKt$currentPositionFlow$seeking$1(mediaPlayer, null)));
        VideoPlayerControlsViewModelKt$currentPositionFlowHG0u8IE$$inlined$mapNotNull$1 videoPlayerControlsViewModelKt$currentPositionFlowHG0u8IE$$inlined$mapNotNull$1 = new VideoPlayerControlsViewModelKt$currentPositionFlowHG0u8IE$$inlined$mapNotNull$1();
        videoPlayerControlsViewModelKt$currentPositionFlowHG0u8IE$$inlined$mapNotNull$1.$this_unsafeTransform$inlined = channelLimitedFlowMergeMerge;
        videoPlayerControlsViewModelKt$currentPositionFlowHG0u8IE$$inlined$mapNotNull$1.$this_currentPositionFlow$inlined = mediaPlayer;
        VarHandle.storeStoreFence();
        this.videoPositionMillis$delegate = this.hydrator.hydratedStateOf("VideoPlayerControlsViewModel#videoPositionMillis", 0, FlowKt.distinctUntilChanged(videoPlayerControlsViewModelKt$currentPositionFlowHG0u8IE$$inlined$mapNotNull$1));
        this.muted$delegate = SnapshotStateKt.mutableStateOf$default(Boolean.FALSE);
    }

    public final boolean getPlaying() {
        Boolean boolValueOf;
        try {
            boolValueOf = Boolean.valueOf(this.mediaPlayer.isPlaying());
        } catch (IllegalStateException unused) {
            boolValueOf = null;
        }
        if (boolValueOf != null) {
            return boolValueOf.booleanValue();
        }
        return false;
    }

    @Override // com.android.systemui.screencapture.common.ui.viewmodel.DrawableLoaderViewModel
    public final Object loadDrawable(int i, Context context, Continuation continuation) {
        return this.drawableLoaderViewModelImpl.loadDrawable(i, context, continuation);
    }

    @Override // com.android.systemui.lifecycle.HydratedActivatable
    public final Object onActivated(Continuation continuation) {
        Object objCoroutineScope = CoroutineScopeKt.coroutineScope(continuation, new AnonymousClass2(null));
        return objCoroutineScope == CoroutineSingletons.COROUTINE_SUSPENDED ? objCoroutineScope : Unit.INSTANCE;
    }
}
