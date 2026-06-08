package com.android.systemui.qs.panels.ui.viewmodel;

import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class MediaInRowInLandscapeViewModel$isMediaVisible$2 extends SuspendLambda implements Function2 {
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ MediaInRowInLandscapeViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaInRowInLandscapeViewModel$isMediaVisible$2(MediaInRowInLandscapeViewModel mediaInRowInLandscapeViewModel, Continuation continuation) {
        super(2, continuation);
        this.this$0 = mediaInRowInLandscapeViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        MediaInRowInLandscapeViewModel$isMediaVisible$2 mediaInRowInLandscapeViewModel$isMediaVisible$2 = new MediaInRowInLandscapeViewModel$isMediaVisible$2(this.this$0, continuation);
        mediaInRowInLandscapeViewModel$isMediaVisible$2.L$0 = obj;
        return mediaInRowInLandscapeViewModel$isMediaVisible$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MediaInRowInLandscapeViewModel$isMediaVisible$2) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ProducerScope producerScope = (ProducerScope) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            MediaInRowInLandscapeViewModel mediaInRowInLandscapeViewModel = this.this$0;
            MediaInRowInLandscapeViewModel$isMediaVisible$2$callback$1 mediaInRowInLandscapeViewModel$isMediaVisible$2$callback$1 = new MediaInRowInLandscapeViewModel$isMediaVisible$2$callback$1();
            mediaInRowInLandscapeViewModel$isMediaVisible$2$callback$1.this$0 = mediaInRowInLandscapeViewModel;
            mediaInRowInLandscapeViewModel$isMediaVisible$2$callback$1.$$this$conflatedCallbackFlow = producerScope;
            VarHandle.storeStoreFence();
            mediaInRowInLandscapeViewModel.mediaHostStatesManager.callbacks.add(mediaInRowInLandscapeViewModel$isMediaVisible$2$callback$1);
            MediaInRowInLandscapeViewModel mediaInRowInLandscapeViewModel2 = this.this$0;
            MediaInRowInLandscapeViewModel$isMediaVisible$2$$ExternalSyntheticLambda0 mediaInRowInLandscapeViewModel$isMediaVisible$2$$ExternalSyntheticLambda0 = new MediaInRowInLandscapeViewModel$isMediaVisible$2$$ExternalSyntheticLambda0();
            mediaInRowInLandscapeViewModel$isMediaVisible$2$$ExternalSyntheticLambda0.f$0 = mediaInRowInLandscapeViewModel2;
            mediaInRowInLandscapeViewModel$isMediaVisible$2$$ExternalSyntheticLambda0.f$1 = mediaInRowInLandscapeViewModel$isMediaVisible$2$callback$1;
            VarHandle.storeStoreFence();
            this.L$0 = null;
            this.L$1 = null;
            this.label = 1;
            if (ProduceKt.awaitClose(producerScope, mediaInRowInLandscapeViewModel$isMediaVisible$2$$ExternalSyntheticLambda0, this) == coroutineSingletons) {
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
