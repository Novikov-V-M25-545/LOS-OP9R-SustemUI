package com.android.systemui.volume.panel.component.mediaoutput.domain.interactor;

import android.media.session.MediaController;
import com.android.settingslib.volume.data.repository.MediaControllerRepositoryImpl;
import com.android.systemui.volume.panel.component.mediaoutput.domain.model.MediaControllerChangeModel;
import com.android.systemui.volume.panel.component.mediaoutput.shared.model.MediaDeviceSession;
import java.lang.invoke.VarHandle;
import java.util.Collection;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MediaDeviceSessionInteractor {
    public CoroutineContext backgroundCoroutineContext;
    public MediaControllerInteractorImpl mediaControllerInteractor;
    public MediaControllerRepositoryImpl mediaControllerRepository;

    /* JADX INFO: renamed from: com.android.systemui.volume.panel.component.mediaoutput.domain.interactor.MediaDeviceSessionInteractor$playbackInfo$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function3 {
        private /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(3, (Continuation) obj3);
            anonymousClass1.L$0 = (FlowCollector) obj;
            anonymousClass1.L$1 = (MediaController) obj2;
            return anonymousClass1.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            FlowCollector flowCollector = (FlowCollector) this.L$0;
            MediaController mediaController = (MediaController) this.L$1;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                MediaControllerChangeModel.AudioInfoChanged audioInfoChanged = new MediaControllerChangeModel.AudioInfoChanged(mediaController.getPlaybackInfo());
                this.L$0 = null;
                this.L$1 = null;
                this.label = 1;
                if (flowCollector.emit(audioInfoChanged, this) == coroutineSingletons) {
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

    /* JADX INFO: renamed from: com.android.systemui.volume.panel.component.mediaoutput.domain.interactor.MediaDeviceSessionInteractor$playbackState$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C08431 extends SuspendLambda implements Function3 {
        private /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            C08431 c08431 = new C08431(3, (Continuation) obj3);
            c08431.L$0 = (FlowCollector) obj;
            c08431.L$1 = (MediaController) obj2;
            return c08431.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            FlowCollector flowCollector = (FlowCollector) this.L$0;
            MediaController mediaController = (MediaController) this.L$1;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                MediaControllerChangeModel.PlaybackStateChanged playbackStateChanged = new MediaControllerChangeModel.PlaybackStateChanged(mediaController.getPlaybackState());
                this.L$0 = null;
                this.L$1 = null;
                this.label = 1;
                if (flowCollector.emit(playbackStateChanged, this) == coroutineSingletons) {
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

    /* JADX INFO: renamed from: com.android.systemui.volume.panel.component.mediaoutput.domain.interactor.MediaDeviceSessionInteractor$setSessionVolume$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ MediaDeviceSession $mediaDeviceSession;
        final /* synthetic */ int $volume;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(MediaDeviceSession mediaDeviceSession, int i, Continuation continuation) {
            super(2, continuation);
            this.$mediaDeviceSession = mediaDeviceSession;
            this.$volume = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return MediaDeviceSessionInteractor.this.new AnonymousClass2(this.$mediaDeviceSession, this.$volume, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            MediaDeviceSessionInteractor mediaDeviceSessionInteractor = MediaDeviceSessionInteractor.this;
            MediaController mediaControllerAccess$findControllerForSession = MediaDeviceSessionInteractor.access$findControllerForSession(mediaDeviceSessionInteractor, (Collection) mediaDeviceSessionInteractor.mediaControllerRepository.activeSessions.$$delegate_0.getValue(), this.$mediaDeviceSession);
            boolean z = false;
            if (mediaControllerAccess$findControllerForSession != null) {
                mediaControllerAccess$findControllerForSession.setVolumeTo(this.$volume, 0);
                z = true;
            }
            return Boolean.valueOf(z);
        }
    }

    public static final MediaController access$findControllerForSession(MediaDeviceSessionInteractor mediaDeviceSessionInteractor, Collection collection, MediaDeviceSession mediaDeviceSession) {
        Object next;
        mediaDeviceSessionInteractor.getClass();
        Iterator it = collection.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (Intrinsics.areEqual(((MediaController) next).getSessionToken(), mediaDeviceSession.sessionToken)) {
                break;
            }
        }
        return (MediaController) next;
    }

    public final MediaDeviceSessionInteractor$playbackInfo$$inlined$map$1 playbackInfo(MediaDeviceSession mediaDeviceSession) {
        FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1 flowKt__TransformKt$onEach$$inlined$unsafeTransform$1FilterIsInstance = FlowKt.filterIsInstance(FlowKt.flowOn(FlowKt.transformLatest(this.mediaControllerRepository.activeSessions, new MediaDeviceSessionInteractor$stateChanges$$inlined$flatMapLatest$1(null, this, mediaDeviceSession, new AnonymousClass1(3, null))), this.backgroundCoroutineContext), Reflection.getOrCreateKotlinClass(MediaControllerChangeModel.AudioInfoChanged.class));
        MediaDeviceSessionInteractor$playbackInfo$$inlined$map$1 mediaDeviceSessionInteractor$playbackInfo$$inlined$map$1 = new MediaDeviceSessionInteractor$playbackInfo$$inlined$map$1(0);
        mediaDeviceSessionInteractor$playbackInfo$$inlined$map$1.$this_unsafeTransform$inlined = flowKt__TransformKt$onEach$$inlined$unsafeTransform$1FilterIsInstance;
        VarHandle.storeStoreFence();
        return mediaDeviceSessionInteractor$playbackInfo$$inlined$map$1;
    }

    public final MediaDeviceSessionInteractor$playbackInfo$$inlined$map$1 playbackState(MediaDeviceSession mediaDeviceSession) {
        FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1 flowKt__TransformKt$onEach$$inlined$unsafeTransform$1FilterIsInstance = FlowKt.filterIsInstance(FlowKt.flowOn(FlowKt.transformLatest(this.mediaControllerRepository.activeSessions, new MediaDeviceSessionInteractor$stateChanges$$inlined$flatMapLatest$1(null, this, mediaDeviceSession, new C08431(3, null))), this.backgroundCoroutineContext), Reflection.getOrCreateKotlinClass(MediaControllerChangeModel.PlaybackStateChanged.class));
        MediaDeviceSessionInteractor$playbackInfo$$inlined$map$1 mediaDeviceSessionInteractor$playbackInfo$$inlined$map$1 = new MediaDeviceSessionInteractor$playbackInfo$$inlined$map$1(1);
        mediaDeviceSessionInteractor$playbackInfo$$inlined$map$1.$this_unsafeTransform$inlined = flowKt__TransformKt$onEach$$inlined$unsafeTransform$1FilterIsInstance;
        VarHandle.storeStoreFence();
        return mediaDeviceSessionInteractor$playbackInfo$$inlined$map$1;
    }

    public final Object setSessionVolume(MediaDeviceSession mediaDeviceSession, int i, Continuation continuation) {
        return !mediaDeviceSession.canAdjustVolume ? Boolean.FALSE : BuildersKt.withContext(this.backgroundCoroutineContext, new AnonymousClass2(mediaDeviceSession, i, null), continuation);
    }
}
