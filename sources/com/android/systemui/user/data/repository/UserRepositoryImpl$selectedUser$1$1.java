package com.android.systemui.user.data.repository;

import com.android.systemui.biometrics.data.repository.FacePropertyRepositoryImpl$cameraInfo$1$callback$1$$ExternalSyntheticOutline0;
import com.android.systemui.settings.UserTrackerImpl;
import com.android.systemui.user.data.model.SelectedUserModel;
import com.android.systemui.user.data.model.SelectionStatus;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.ExecutorsKt;
import kotlinx.coroutines.channels.ChannelResult;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerCoroutine;
import kotlinx.coroutines.channels.ProducerScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class UserRepositoryImpl$selectedUser$1$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ Ref$ObjectRef $currentSelectionStatus;
    final /* synthetic */ UserRepositoryImpl $this_run;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UserRepositoryImpl$selectedUser$1$1(UserRepositoryImpl userRepositoryImpl, Ref$ObjectRef ref$ObjectRef, Continuation continuation) {
        super(2, continuation);
        this.$this_run = userRepositoryImpl;
        this.$currentSelectionStatus = ref$ObjectRef;
    }

    public static final void invokeSuspend$send(Ref$ObjectRef ref$ObjectRef, ProducerScope producerScope, UserRepositoryImpl userRepositoryImpl, SelectionStatus selectionStatus) {
        ref$ObjectRef.element = selectionStatus;
        Object objMo2676trySendJP2dKIU = ((ProducerCoroutine) producerScope)._channel.mo2676trySendJP2dKIU(new SelectedUserModel(((UserTrackerImpl) userRepositoryImpl.tracker).getUserInfo(), selectionStatus));
        if (objMo2676trySendJP2dKIU instanceof ChannelResult.Failed) {
            FacePropertyRepositoryImpl$cameraInfo$1$callback$1$$ExternalSyntheticOutline0.m("Failed to send ", "updated state", " - downstream canceled or failed.", "UserRepository", ChannelResult.m2678exceptionOrNullimpl(objMo2676trySendJP2dKIU));
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        UserRepositoryImpl$selectedUser$1$1 userRepositoryImpl$selectedUser$1$1 = new UserRepositoryImpl$selectedUser$1$1(this.$this_run, this.$currentSelectionStatus, continuation);
        userRepositoryImpl$selectedUser$1$1.L$0 = obj;
        return userRepositoryImpl$selectedUser$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((UserRepositoryImpl$selectedUser$1$1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ProducerScope producerScope = (ProducerScope) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Ref$ObjectRef ref$ObjectRef = this.$currentSelectionStatus;
            UserRepositoryImpl userRepositoryImpl = this.$this_run;
            UserRepositoryImpl$selectedUser$1$1$callback$1 userRepositoryImpl$selectedUser$1$1$callback$1 = new UserRepositoryImpl$selectedUser$1$1$callback$1();
            userRepositoryImpl$selectedUser$1$1$callback$1.$currentSelectionStatus = ref$ObjectRef;
            userRepositoryImpl$selectedUser$1$1$callback$1.$$this$conflatedCallbackFlow = producerScope;
            userRepositoryImpl$selectedUser$1$1$callback$1.$this_run = userRepositoryImpl;
            VarHandle.storeStoreFence();
            ((UserTrackerImpl) userRepositoryImpl.tracker).addCallback(userRepositoryImpl$selectedUser$1$1$callback$1, ExecutorsKt.asExecutor(userRepositoryImpl.mainDispatcher));
            Ref$ObjectRef ref$ObjectRef2 = this.$currentSelectionStatus;
            invokeSuspend$send(ref$ObjectRef2, producerScope, this.$this_run, (SelectionStatus) ref$ObjectRef2.element);
            UserRepositoryImpl userRepositoryImpl2 = this.$this_run;
            UserRepositoryImpl$selectedUser$1$1$$ExternalSyntheticLambda0 userRepositoryImpl$selectedUser$1$1$$ExternalSyntheticLambda0 = new UserRepositoryImpl$selectedUser$1$1$$ExternalSyntheticLambda0();
            userRepositoryImpl$selectedUser$1$1$$ExternalSyntheticLambda0.f$0 = userRepositoryImpl2;
            userRepositoryImpl$selectedUser$1$1$$ExternalSyntheticLambda0.f$1 = userRepositoryImpl$selectedUser$1$1$callback$1;
            VarHandle.storeStoreFence();
            this.L$0 = null;
            this.L$1 = null;
            this.label = 1;
            if (ProduceKt.awaitClose(producerScope, userRepositoryImpl$selectedUser$1$1$$ExternalSyntheticLambda0, this) == coroutineSingletons) {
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
