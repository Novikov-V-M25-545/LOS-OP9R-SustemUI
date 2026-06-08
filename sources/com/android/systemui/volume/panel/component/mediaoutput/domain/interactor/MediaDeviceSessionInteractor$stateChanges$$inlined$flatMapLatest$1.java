package com.android.systemui.volume.panel.component.mediaoutput.domain.interactor;

import android.media.session.MediaController;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import com.android.systemui.volume.panel.component.mediaoutput.shared.model.MediaDeviceSession;
import java.util.List;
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
public final class MediaDeviceSessionInteractor$stateChanges$$inlined$flatMapLatest$1 extends SuspendLambda implements Function3 {
    final /* synthetic */ Function3 $onStart$inlined;
    final /* synthetic */ MediaDeviceSession $session$inlined;
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ MediaDeviceSessionInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaDeviceSessionInteractor$stateChanges$$inlined$flatMapLatest$1(Continuation continuation, MediaDeviceSessionInteractor mediaDeviceSessionInteractor, MediaDeviceSession mediaDeviceSession, Function3 function3) {
        super(3, continuation);
        this.this$0 = mediaDeviceSessionInteractor;
        this.$session$inlined = mediaDeviceSession;
        this.$onStart$inlined = function3;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        MediaDeviceSessionInteractor$stateChanges$$inlined$flatMapLatest$1 mediaDeviceSessionInteractor$stateChanges$$inlined$flatMapLatest$1 = new MediaDeviceSessionInteractor$stateChanges$$inlined$flatMapLatest$1((Continuation) obj3, this.this$0, this.$session$inlined, this.$onStart$inlined);
        mediaDeviceSessionInteractor$stateChanges$$inlined$flatMapLatest$1.L$0 = (FlowCollector) obj;
        mediaDeviceSessionInteractor$stateChanges$$inlined$flatMapLatest$1.L$1 = obj2;
        return mediaDeviceSessionInteractor$stateChanges$$inlined$flatMapLatest$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Flow flowOnStart;
        FlowCollector flowCollector = (FlowCollector) this.L$0;
        Object obj2 = this.L$1;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            MediaController mediaControllerAccess$findControllerForSession = MediaDeviceSessionInteractor.access$findControllerForSession(this.this$0, (List) obj2, this.$session$inlined);
            if (mediaControllerAccess$findControllerForSession == null) {
                flowOnStart = FlowKt.flowOf(null);
            } else {
                MediaControllerInteractorImpl mediaControllerInteractorImpl = this.this$0.mediaControllerInteractor;
                mediaControllerInteractorImpl.getClass();
                flowOnStart = FlowKt.onStart(FlowKt.flowOn(FlowConflatedKt.conflatedCallbackFlow(new MediaControllerInteractorImpl$stateChanges$1(mediaControllerAccess$findControllerForSession, mediaControllerInteractorImpl, null)), mediaControllerInteractorImpl.backgroundCoroutineContext), new MediaDeviceSessionInteractor$stateChanges$1$1(this.$onStart$inlined, mediaControllerAccess$findControllerForSession, null));
            }
            this.L$0 = null;
            this.L$1 = null;
            this.label = 1;
            if (FlowKt.emitAll(flowCollector, flowOnStart, this) == coroutineSingletons) {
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
