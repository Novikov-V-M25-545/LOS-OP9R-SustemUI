package com.android.systemui.volume.panel.component.mediaoutput.domain.interactor;

import android.media.session.MediaController;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.internal.ChannelLimitedFlowMerge;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MediaOutputInteractor$special$$inlined$flatMapLatest$1 extends SuspendLambda implements Function3 {
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ MediaOutputInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaOutputInteractor$special$$inlined$flatMapLatest$1(MediaOutputInteractor mediaOutputInteractor, Continuation continuation) {
        super(3, continuation);
        this.this$0 = mediaOutputInteractor;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        MediaOutputInteractor$special$$inlined$flatMapLatest$1 mediaOutputInteractor$special$$inlined$flatMapLatest$1 = new MediaOutputInteractor$special$$inlined$flatMapLatest$1(this.this$0, (Continuation) obj3);
        mediaOutputInteractor$special$$inlined$flatMapLatest$1.L$0 = (FlowCollector) obj;
        mediaOutputInteractor$special$$inlined$flatMapLatest$1.L$1 = obj2;
        return mediaOutputInteractor$special$$inlined$flatMapLatest$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Flow flowOnStart;
        FlowCollector flowCollector = (FlowCollector) this.L$0;
        Object obj2 = this.L$1;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        int i2 = 1;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            List<MediaController> list = (List) obj2;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            for (MediaController mediaController : list) {
                MediaOutputInteractor mediaOutputInteractor = this.this$0;
                if (mediaController == null) {
                    mediaOutputInteractor.getClass();
                    flowOnStart = FlowKt.flowOf(null);
                } else {
                    MediaControllerInteractorImpl mediaControllerInteractorImpl = mediaOutputInteractor.mediaControllerInteractor;
                    mediaControllerInteractorImpl.getClass();
                    Flow flowFlowOn = FlowKt.flowOn(FlowConflatedKt.conflatedCallbackFlow(new MediaControllerInteractorImpl$stateChanges$1(mediaController, mediaControllerInteractorImpl, null)), mediaControllerInteractorImpl.backgroundCoroutineContext);
                    MediaOutputInteractor$special$$inlined$map$1 mediaOutputInteractor$special$$inlined$map$1 = new MediaOutputInteractor$special$$inlined$map$1(2);
                    mediaOutputInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = flowFlowOn;
                    mediaOutputInteractor$special$$inlined$map$1.this$0 = mediaController;
                    VarHandle.storeStoreFence();
                    flowOnStart = FlowKt.onStart(mediaOutputInteractor$special$$inlined$map$1, new MediaOutputInteractor$stateChanges$2(mediaController, null));
                }
                arrayList.add(flowOnStart);
            }
            ChannelLimitedFlowMerge channelLimitedFlowMergeMerge = FlowKt.merge(arrayList);
            MediaOutputInteractor$special$$inlined$map$1 mediaOutputInteractor$special$$inlined$map$12 = new MediaOutputInteractor$special$$inlined$map$1(i2);
            mediaOutputInteractor$special$$inlined$map$12.$this_unsafeTransform$inlined = channelLimitedFlowMergeMerge;
            mediaOutputInteractor$special$$inlined$map$12.this$0 = list;
            VarHandle.storeStoreFence();
            FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1 flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1OnStart = FlowKt.onStart(mediaOutputInteractor$special$$inlined$map$12, new MediaOutputInteractor$activeMediaControllers$1$3(list, null));
            this.L$0 = null;
            this.L$1 = null;
            this.label = 1;
            if (FlowKt.emitAll(flowCollector, flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1OnStart, this) == coroutineSingletons) {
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
