package com.android.systemui.slice;

import androidx.slice.Slice;
import androidx.slice.SliceViewManager;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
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
public final class SliceViewManagerExtKt$sliceForUri$1$callback$1 implements SliceViewManager.SliceCallback {
    public /* synthetic */ ProducerScope $$this$conflatedCallbackFlow;

    /* JADX INFO: renamed from: com.android.systemui.slice.SliceViewManagerExtKt$sliceForUri$1$callback$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ ProducerScope $$this$conflatedCallbackFlow;
        final /* synthetic */ Slice $it;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(ProducerScope producerScope, Slice slice, Continuation continuation) {
            super(2, continuation);
            this.$$this$conflatedCallbackFlow = producerScope;
            this.$it = slice;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.$$this$conflatedCallbackFlow, this.$it, continuation);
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
                ProducerScope producerScope = this.$$this$conflatedCallbackFlow;
                Slice slice = this.$it;
                this.label = 1;
                if (((ProducerCoroutine) producerScope)._channel.send(slice, this) == coroutineSingletons) {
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

    @Override // androidx.slice.SliceViewManager.SliceCallback
    public final void onSliceUpdated(Slice slice) {
        ProducerScope producerScope = this.$$this$conflatedCallbackFlow;
        CoroutineTracingKt.launchTraced$default(producerScope, null, null, null, new AnonymousClass1(producerScope, slice, null), 7);
    }
}
