package com.android.systemui.volume.panel.component.mediaoutput.domain.interactor;

import android.media.MediaMetadata;
import android.media.session.MediaController;
import android.media.session.PlaybackState;
import android.os.Bundle;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.volume.panel.component.mediaoutput.domain.model.MediaControllerChangeModel;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.ProducerCoroutine;
import kotlinx.coroutines.channels.ProducerScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MediaControllerCallbackProducer extends MediaController.Callback {
    public ProducerScope producingScope;

    /* JADX INFO: renamed from: com.android.systemui.volume.panel.component.mediaoutput.domain.interactor.MediaControllerCallbackProducer$send$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ MediaControllerChangeModel $change;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(MediaControllerChangeModel mediaControllerChangeModel, Continuation continuation) {
            super(2, continuation);
            this.$change = mediaControllerChangeModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return MediaControllerCallbackProducer.this.new AnonymousClass1(this.$change, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ProducerScope producerScope = MediaControllerCallbackProducer.this.producingScope;
                MediaControllerChangeModel mediaControllerChangeModel = this.$change;
                this.label = 1;
                if (((ProducerCoroutine) producerScope)._channel.send(mediaControllerChangeModel, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    @Override // android.media.session.MediaController.Callback
    public final void onAudioInfoChanged(MediaController.PlaybackInfo playbackInfo) {
        send(new MediaControllerChangeModel.AudioInfoChanged(playbackInfo));
    }

    @Override // android.media.session.MediaController.Callback
    public final void onExtrasChanged(Bundle bundle) {
        MediaControllerChangeModel.ExtrasChanged extrasChanged = new MediaControllerChangeModel.ExtrasChanged();
        extrasChanged.extras = bundle;
        VarHandle.storeStoreFence();
        send(extrasChanged);
    }

    @Override // android.media.session.MediaController.Callback
    public final void onMetadataChanged(MediaMetadata mediaMetadata) {
        MediaControllerChangeModel.MetadataChanged metadataChanged = new MediaControllerChangeModel.MetadataChanged();
        metadataChanged.metadata = mediaMetadata;
        VarHandle.storeStoreFence();
        send(metadataChanged);
    }

    @Override // android.media.session.MediaController.Callback
    public final void onPlaybackStateChanged(PlaybackState playbackState) {
        send(new MediaControllerChangeModel.PlaybackStateChanged(playbackState));
    }

    @Override // android.media.session.MediaController.Callback
    public final void onQueueChanged(List list) {
        MediaControllerChangeModel.QueueChanged queueChanged = new MediaControllerChangeModel.QueueChanged();
        queueChanged.queue = list;
        VarHandle.storeStoreFence();
        send(queueChanged);
    }

    @Override // android.media.session.MediaController.Callback
    public final void onQueueTitleChanged(CharSequence charSequence) {
        MediaControllerChangeModel.QueueTitleChanged queueTitleChanged = new MediaControllerChangeModel.QueueTitleChanged();
        queueTitleChanged.title = charSequence;
        VarHandle.storeStoreFence();
        send(queueTitleChanged);
    }

    @Override // android.media.session.MediaController.Callback
    public final void onSessionDestroyed() {
        send(MediaControllerChangeModel.SessionDestroyed.INSTANCE);
    }

    @Override // android.media.session.MediaController.Callback
    public final void onSessionEvent(String str, Bundle bundle) {
        MediaControllerChangeModel.SessionEvent sessionEvent = new MediaControllerChangeModel.SessionEvent();
        sessionEvent.event = str;
        sessionEvent.extras = bundle;
        VarHandle.storeStoreFence();
        send(sessionEvent);
    }

    public final void send(MediaControllerChangeModel mediaControllerChangeModel) {
        CoroutineTracingKt.launchTraced$default(this.producingScope, null, null, null, new AnonymousClass1(mediaControllerChangeModel, null), 7);
    }
}
