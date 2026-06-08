package com.android.systemui.qs.composefragment.viewmodel;

import com.android.systemui.media.controls.ui.view.MediaHost;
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
final class QSFragmentComposeViewModelKt$mediaHostVisible$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ MediaHost $mediaHost;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QSFragmentComposeViewModelKt$mediaHostVisible$2(MediaHost mediaHost, Continuation continuation) {
        super(2, continuation);
        this.$mediaHost = mediaHost;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        QSFragmentComposeViewModelKt$mediaHostVisible$2 qSFragmentComposeViewModelKt$mediaHostVisible$2 = new QSFragmentComposeViewModelKt$mediaHostVisible$2(this.$mediaHost, continuation);
        qSFragmentComposeViewModelKt$mediaHostVisible$2.L$0 = obj;
        return qSFragmentComposeViewModelKt$mediaHostVisible$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((QSFragmentComposeViewModelKt$mediaHostVisible$2) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ProducerScope producerScope = (ProducerScope) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            QSFragmentComposeViewModelKt$mediaHostVisible$2$$ExternalSyntheticLambda0 qSFragmentComposeViewModelKt$mediaHostVisible$2$$ExternalSyntheticLambda0 = new QSFragmentComposeViewModelKt$mediaHostVisible$2$$ExternalSyntheticLambda0();
            qSFragmentComposeViewModelKt$mediaHostVisible$2$$ExternalSyntheticLambda0.f$0 = producerScope;
            VarHandle.storeStoreFence();
            this.$mediaHost.visibleChangedListeners.add(qSFragmentComposeViewModelKt$mediaHostVisible$2$$ExternalSyntheticLambda0);
            MediaHost mediaHost = this.$mediaHost;
            QSFragmentComposeViewModelKt$mediaHostVisible$2$$ExternalSyntheticLambda1 qSFragmentComposeViewModelKt$mediaHostVisible$2$$ExternalSyntheticLambda1 = new QSFragmentComposeViewModelKt$mediaHostVisible$2$$ExternalSyntheticLambda1();
            qSFragmentComposeViewModelKt$mediaHostVisible$2$$ExternalSyntheticLambda1.f$0 = mediaHost;
            qSFragmentComposeViewModelKt$mediaHostVisible$2$$ExternalSyntheticLambda1.f$1 = qSFragmentComposeViewModelKt$mediaHostVisible$2$$ExternalSyntheticLambda0;
            VarHandle.storeStoreFence();
            this.L$0 = null;
            this.L$1 = null;
            this.label = 1;
            if (ProduceKt.awaitClose(producerScope, qSFragmentComposeViewModelKt$mediaHostVisible$2$$ExternalSyntheticLambda1, this) == coroutineSingletons) {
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
