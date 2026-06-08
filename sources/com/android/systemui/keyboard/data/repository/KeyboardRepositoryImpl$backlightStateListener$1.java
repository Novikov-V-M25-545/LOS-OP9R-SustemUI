package com.android.systemui.keyboard.data.repository;

import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class KeyboardRepositoryImpl$backlightStateListener$1 extends SuspendLambda implements Function2 {
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ KeyboardRepositoryImpl this$0;

    /* JADX INFO: renamed from: com.android.systemui.keyboard.data.repository.KeyboardRepositoryImpl$backlightStateListener$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final /* synthetic */ class AnonymousClass1 implements Executor {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            runnable.run();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KeyboardRepositoryImpl$backlightStateListener$1(KeyboardRepositoryImpl keyboardRepositoryImpl, Continuation continuation) {
        super(2, continuation);
        this.this$0 = keyboardRepositoryImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        KeyboardRepositoryImpl$backlightStateListener$1 keyboardRepositoryImpl$backlightStateListener$1 = new KeyboardRepositoryImpl$backlightStateListener$1(this.this$0, continuation);
        keyboardRepositoryImpl$backlightStateListener$1.L$0 = obj;
        return keyboardRepositoryImpl$backlightStateListener$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((KeyboardRepositoryImpl$backlightStateListener$1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ProducerScope producerScope = (ProducerScope) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            KeyboardRepositoryImpl keyboardRepositoryImpl = this.this$0;
            KeyboardRepositoryImpl$backlightStateListener$1$listener$1 keyboardRepositoryImpl$backlightStateListener$1$listener$1 = new KeyboardRepositoryImpl$backlightStateListener$1$listener$1();
            keyboardRepositoryImpl$backlightStateListener$1$listener$1.this$0 = keyboardRepositoryImpl;
            keyboardRepositoryImpl$backlightStateListener$1$listener$1.$$this$conflatedCallbackFlow = producerScope;
            VarHandle.storeStoreFence();
            keyboardRepositoryImpl.inputManager.registerKeyboardBacklightListener(AnonymousClass1.INSTANCE, keyboardRepositoryImpl$backlightStateListener$1$listener$1);
            KeyboardRepositoryImpl keyboardRepositoryImpl2 = this.this$0;
            KeyboardRepositoryImpl$backlightStateListener$1$$ExternalSyntheticLambda0 keyboardRepositoryImpl$backlightStateListener$1$$ExternalSyntheticLambda0 = new KeyboardRepositoryImpl$backlightStateListener$1$$ExternalSyntheticLambda0();
            keyboardRepositoryImpl$backlightStateListener$1$$ExternalSyntheticLambda0.f$0 = keyboardRepositoryImpl2;
            keyboardRepositoryImpl$backlightStateListener$1$$ExternalSyntheticLambda0.f$1 = keyboardRepositoryImpl$backlightStateListener$1$listener$1;
            VarHandle.storeStoreFence();
            this.L$0 = null;
            this.L$1 = null;
            this.label = 1;
            if (ProduceKt.awaitClose(producerScope, keyboardRepositoryImpl$backlightStateListener$1$$ExternalSyntheticLambda0, this) == coroutineSingletons) {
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
