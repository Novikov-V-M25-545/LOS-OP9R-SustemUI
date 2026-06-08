package com.android.systemui.statusbar.ui.viewmodel;

import com.android.systemui.statusbar.policy.BatteryController;
import com.android.systemui.statusbar.policy.BatteryControllerImpl;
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
final class KeyguardStatusBarViewModel$isBatteryCharging$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ BatteryController $batteryController;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KeyguardStatusBarViewModel$isBatteryCharging$1(BatteryController batteryController, Continuation continuation) {
        super(2, continuation);
        this.$batteryController = batteryController;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        KeyguardStatusBarViewModel$isBatteryCharging$1 keyguardStatusBarViewModel$isBatteryCharging$1 = new KeyguardStatusBarViewModel$isBatteryCharging$1(this.$batteryController, continuation);
        keyguardStatusBarViewModel$isBatteryCharging$1.L$0 = obj;
        return keyguardStatusBarViewModel$isBatteryCharging$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((KeyguardStatusBarViewModel$isBatteryCharging$1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ProducerScope producerScope = (ProducerScope) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            KeyguardStatusBarViewModel$isBatteryCharging$1$callback$1 keyguardStatusBarViewModel$isBatteryCharging$1$callback$1 = new KeyguardStatusBarViewModel$isBatteryCharging$1$callback$1();
            keyguardStatusBarViewModel$isBatteryCharging$1$callback$1.$$this$conflatedCallbackFlow = producerScope;
            VarHandle.storeStoreFence();
            ((BatteryControllerImpl) this.$batteryController).addCallback(keyguardStatusBarViewModel$isBatteryCharging$1$callback$1);
            BatteryController batteryController = this.$batteryController;
            KeyguardStatusBarViewModel$isBatteryCharging$1$$ExternalSyntheticLambda0 keyguardStatusBarViewModel$isBatteryCharging$1$$ExternalSyntheticLambda0 = new KeyguardStatusBarViewModel$isBatteryCharging$1$$ExternalSyntheticLambda0();
            keyguardStatusBarViewModel$isBatteryCharging$1$$ExternalSyntheticLambda0.f$0 = batteryController;
            keyguardStatusBarViewModel$isBatteryCharging$1$$ExternalSyntheticLambda0.f$1 = keyguardStatusBarViewModel$isBatteryCharging$1$callback$1;
            VarHandle.storeStoreFence();
            this.L$0 = null;
            this.L$1 = null;
            this.label = 1;
            if (ProduceKt.awaitClose(producerScope, keyguardStatusBarViewModel$isBatteryCharging$1$$ExternalSyntheticLambda0, this) == coroutineSingletons) {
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
