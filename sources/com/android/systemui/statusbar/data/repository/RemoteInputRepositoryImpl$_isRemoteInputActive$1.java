package com.android.systemui.statusbar.data.repository;

import com.android.systemui.statusbar.NotificationRemoteInputManager;
import com.android.systemui.statusbar.RemoteInputController;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerCoroutine;
import kotlinx.coroutines.channels.ProducerScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class RemoteInputRepositoryImpl$_isRemoteInputActive$1 extends SuspendLambda implements Function2 {
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ RemoteInputRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RemoteInputRepositoryImpl$_isRemoteInputActive$1(RemoteInputRepositoryImpl remoteInputRepositoryImpl, Continuation continuation) {
        super(2, continuation);
        this.this$0 = remoteInputRepositoryImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        RemoteInputRepositoryImpl$_isRemoteInputActive$1 remoteInputRepositoryImpl$_isRemoteInputActive$1 = new RemoteInputRepositoryImpl$_isRemoteInputActive$1(this.this$0, continuation);
        remoteInputRepositoryImpl$_isRemoteInputActive$1.L$0 = obj;
        return remoteInputRepositoryImpl$_isRemoteInputActive$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((RemoteInputRepositoryImpl$_isRemoteInputActive$1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ProducerScope producerScope = (ProducerScope) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            RemoteInputRepositoryImpl$_isRemoteInputActive$1$callback$1 remoteInputRepositoryImpl$_isRemoteInputActive$1$callback$1 = new RemoteInputRepositoryImpl$_isRemoteInputActive$1$callback$1();
            remoteInputRepositoryImpl$_isRemoteInputActive$1$callback$1.$$this$conflatedCallbackFlow = producerScope;
            VarHandle.storeStoreFence();
            ProducerCoroutine producerCoroutine = (ProducerCoroutine) producerScope;
            producerCoroutine.mo2676trySendJP2dKIU(Boolean.valueOf(this.this$0.notificationRemoteInputManager.isRemoteInputActive()));
            NotificationRemoteInputManager notificationRemoteInputManager = this.this$0.notificationRemoteInputManager;
            RemoteInputController remoteInputController = notificationRemoteInputManager.mRemoteInputController;
            if (remoteInputController != null) {
                remoteInputController.mCallbacks.add(remoteInputRepositoryImpl$_isRemoteInputActive$1$callback$1);
            } else {
                notificationRemoteInputManager.mControllerCallbacks.add(remoteInputRepositoryImpl$_isRemoteInputActive$1$callback$1);
            }
            RemoteInputRepositoryImpl remoteInputRepositoryImpl = this.this$0;
            RemoteInputRepositoryImpl$_isRemoteInputActive$1$$ExternalSyntheticLambda0 remoteInputRepositoryImpl$_isRemoteInputActive$1$$ExternalSyntheticLambda0 = new RemoteInputRepositoryImpl$_isRemoteInputActive$1$$ExternalSyntheticLambda0();
            remoteInputRepositoryImpl$_isRemoteInputActive$1$$ExternalSyntheticLambda0.f$0 = remoteInputRepositoryImpl;
            remoteInputRepositoryImpl$_isRemoteInputActive$1$$ExternalSyntheticLambda0.f$1 = remoteInputRepositoryImpl$_isRemoteInputActive$1$callback$1;
            VarHandle.storeStoreFence();
            this.L$0 = null;
            this.L$1 = null;
            this.label = 1;
            if (ProduceKt.awaitClose(producerCoroutine, remoteInputRepositoryImpl$_isRemoteInputActive$1$$ExternalSyntheticLambda0, this) == coroutineSingletons) {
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
