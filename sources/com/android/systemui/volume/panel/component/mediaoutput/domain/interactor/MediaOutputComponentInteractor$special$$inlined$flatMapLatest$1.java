package com.android.systemui.volume.panel.component.mediaoutput.domain.interactor;

import com.android.systemui.volume.panel.component.mediaoutput.shared.model.MediaDeviceSession;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MediaOutputComponentInteractor$special$$inlined$flatMapLatest$1 extends SuspendLambda implements Function3 {
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ MediaOutputComponentInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaOutputComponentInteractor$special$$inlined$flatMapLatest$1(MediaOutputComponentInteractor mediaOutputComponentInteractor, Continuation continuation) {
        super(3, continuation);
        this.this$0 = mediaOutputComponentInteractor;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        MediaOutputComponentInteractor$special$$inlined$flatMapLatest$1 mediaOutputComponentInteractor$special$$inlined$flatMapLatest$1 = new MediaOutputComponentInteractor$special$$inlined$flatMapLatest$1(this.this$0, (Continuation) obj3);
        mediaOutputComponentInteractor$special$$inlined$flatMapLatest$1.L$0 = (FlowCollector) obj;
        mediaOutputComponentInteractor$special$$inlined$flatMapLatest$1.L$1 = obj2;
        return mediaOutputComponentInteractor$special$$inlined$flatMapLatest$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Flow flowFlowOf;
        FlowCollector flowCollector = (FlowCollector) this.L$0;
        Object obj2 = this.L$1;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            MediaDeviceSession mediaDeviceSession = (MediaDeviceSession) obj2;
            if (mediaDeviceSession == null) {
                flowFlowOf = FlowKt.flowOf(null);
            } else {
                MediaDeviceSessionInteractor$playbackInfo$$inlined$map$1 mediaDeviceSessionInteractor$playbackInfo$$inlined$map$1PlaybackState = this.this$0.mediaDeviceSessionInteractor.playbackState(mediaDeviceSession);
                MediaOutputComponentInteractor$sessionWithPlaybackState$lambda$2$$inlined$mapNotNull$1 mediaOutputComponentInteractor$sessionWithPlaybackState$lambda$2$$inlined$mapNotNull$1 = new MediaOutputComponentInteractor$sessionWithPlaybackState$lambda$2$$inlined$mapNotNull$1();
                mediaOutputComponentInteractor$sessionWithPlaybackState$lambda$2$$inlined$mapNotNull$1.$this_unsafeTransform$inlined = mediaDeviceSessionInteractor$playbackInfo$$inlined$map$1PlaybackState;
                mediaOutputComponentInteractor$sessionWithPlaybackState$lambda$2$$inlined$mapNotNull$1.$session$inlined = mediaDeviceSession;
                VarHandle.storeStoreFence();
                flowFlowOf = mediaOutputComponentInteractor$sessionWithPlaybackState$lambda$2$$inlined$mapNotNull$1;
            }
            this.L$0 = null;
            this.L$1 = null;
            this.label = 1;
            if (FlowKt.emitAll(flowCollector, flowFlowOf, this) == coroutineSingletons) {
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
