package com.android.systemui.screenrecord.domain.interactor;

import android.content.Context;
import android.content.Intent;
import com.android.systemui.animation.AnimatedDialog$$ExternalSyntheticLambda4;
import com.android.systemui.screenrecord.domain.interactor.ScreenRecordingServiceInteractor;
import com.android.systemui.screenrecord.service.ScreenRecordingService;
import com.android.systemui.user.data.model.SelectedUserModel;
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
final class ScreenRecordingServiceInteractor$bindService$1 extends SuspendLambda implements Function2 {
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    final /* synthetic */ ScreenRecordingServiceInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScreenRecordingServiceInteractor$bindService$1(ScreenRecordingServiceInteractor screenRecordingServiceInteractor, Continuation continuation) {
        super(2, continuation);
        this.this$0 = screenRecordingServiceInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        ScreenRecordingServiceInteractor$bindService$1 screenRecordingServiceInteractor$bindService$1 = new ScreenRecordingServiceInteractor$bindService$1(this.this$0, continuation);
        screenRecordingServiceInteractor$bindService$1.L$0 = obj;
        return screenRecordingServiceInteractor$bindService$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ScreenRecordingServiceInteractor$bindService$1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ProducerScope producerScope = (ProducerScope) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Context contextCreateContextAsUser = this.this$0.context.createContextAsUser(((SelectedUserModel) this.this$0.userRepository.selectedUser.$$delegate_0.getValue()).userInfo.getUserHandle(), 0);
            Intent intent = new Intent(contextCreateContextAsUser, (Class<?>) ScreenRecordingService.class);
            ScreenRecordingServiceInteractor$bindService$1$$ExternalSyntheticLambda0 screenRecordingServiceInteractor$bindService$1$$ExternalSyntheticLambda0 = new ScreenRecordingServiceInteractor$bindService$1$$ExternalSyntheticLambda0();
            screenRecordingServiceInteractor$bindService$1$$ExternalSyntheticLambda0.f$0 = producerScope;
            VarHandle.storeStoreFence();
            ScreenRecordingServiceInteractor.Connection connection = new ScreenRecordingServiceInteractor.Connection();
            connection.onServiceReceived = screenRecordingServiceInteractor$bindService$1$$ExternalSyntheticLambda0;
            VarHandle.storeStoreFence();
            contextCreateContextAsUser.bindService(intent, connection, 1);
            AnimatedDialog$$ExternalSyntheticLambda4 animatedDialog$$ExternalSyntheticLambda4 = new AnimatedDialog$$ExternalSyntheticLambda4();
            this.L$0 = null;
            this.L$1 = null;
            this.L$2 = null;
            this.L$3 = null;
            this.label = 1;
            if (ProduceKt.awaitClose(producerScope, animatedDialog$$ExternalSyntheticLambda4, this) == coroutineSingletons) {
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
