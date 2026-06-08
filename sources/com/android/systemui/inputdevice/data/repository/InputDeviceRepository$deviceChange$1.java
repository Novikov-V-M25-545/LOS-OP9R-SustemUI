package com.android.systemui.inputdevice.data.repository;

import androidx.compose.foundation.gestures.MouseWheelScrollingLogic$$ExternalSyntheticOutline0;
import com.android.systemui.inputdevice.data.repository.InputDeviceRepository;
import java.lang.invoke.VarHandle;
import java.util.Set;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class InputDeviceRepository$deviceChange$1 extends SuspendLambda implements Function2 {
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ InputDeviceRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InputDeviceRepository$deviceChange$1(InputDeviceRepository inputDeviceRepository, Continuation continuation) {
        super(2, continuation);
        this.this$0 = inputDeviceRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        InputDeviceRepository$deviceChange$1 inputDeviceRepository$deviceChange$1 = new InputDeviceRepository$deviceChange$1(this.this$0, continuation);
        inputDeviceRepository$deviceChange$1.L$0 = obj;
        return inputDeviceRepository$deviceChange$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((InputDeviceRepository$deviceChange$1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ProducerScope producerScope = (ProducerScope) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            Ref$ObjectRef ref$ObjectRefM = MouseWheelScrollingLogic$$ExternalSyntheticOutline0.m(obj);
            Set set = ArraysKt.toSet(this.this$0.inputManager.getInputDeviceIds());
            ref$ObjectRefM.element = set;
            InputDeviceRepository inputDeviceRepository = this.this$0;
            InputDeviceRepository$deviceChange$1$listener$1 inputDeviceRepository$deviceChange$1$listener$1 = new InputDeviceRepository$deviceChange$1$listener$1();
            inputDeviceRepository$deviceChange$1$listener$1.$connectedDevices = ref$ObjectRefM;
            inputDeviceRepository$deviceChange$1$listener$1.this$0 = inputDeviceRepository;
            inputDeviceRepository$deviceChange$1$listener$1.$$this$conflatedCallbackFlow = producerScope;
            VarHandle.storeStoreFence();
            InputDeviceRepository.access$sendWithLogging(inputDeviceRepository, producerScope, new Pair(set, InputDeviceRepository.FreshStart.INSTANCE));
            InputDeviceRepository inputDeviceRepository2 = this.this$0;
            inputDeviceRepository2.inputManager.registerInputDeviceListener(inputDeviceRepository$deviceChange$1$listener$1, inputDeviceRepository2.backgroundHandler);
            InputDeviceRepository inputDeviceRepository3 = this.this$0;
            InputDeviceRepository$deviceChange$1$$ExternalSyntheticLambda0 inputDeviceRepository$deviceChange$1$$ExternalSyntheticLambda0 = new InputDeviceRepository$deviceChange$1$$ExternalSyntheticLambda0();
            inputDeviceRepository$deviceChange$1$$ExternalSyntheticLambda0.f$0 = inputDeviceRepository3;
            inputDeviceRepository$deviceChange$1$$ExternalSyntheticLambda0.f$1 = inputDeviceRepository$deviceChange$1$listener$1;
            VarHandle.storeStoreFence();
            this.L$0 = null;
            this.L$1 = null;
            this.L$2 = null;
            this.label = 1;
            if (ProduceKt.awaitClose(producerScope, inputDeviceRepository$deviceChange$1$$ExternalSyntheticLambda0, this) == coroutineSingletons) {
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
