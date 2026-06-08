package com.android.systemui.user.data.repository;

import com.android.systemui.user.data.model.SelectedUserModel;
import com.android.systemui.user.data.model.SelectionStatus;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class UserRepositoryImpl$isPolicyManagerLogoutEnabled$1 extends SuspendLambda implements Function2 {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ UserRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UserRepositoryImpl$isPolicyManagerLogoutEnabled$1(UserRepositoryImpl userRepositoryImpl, Continuation continuation) {
        super(2, continuation);
        this.this$0 = userRepositoryImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        UserRepositoryImpl$isPolicyManagerLogoutEnabled$1 userRepositoryImpl$isPolicyManagerLogoutEnabled$1 = new UserRepositoryImpl$isPolicyManagerLogoutEnabled$1(this.this$0, continuation);
        userRepositoryImpl$isPolicyManagerLogoutEnabled$1.L$0 = obj;
        return userRepositoryImpl$isPolicyManagerLogoutEnabled$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((UserRepositoryImpl$isPolicyManagerLogoutEnabled$1) create((SelectedUserModel) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        SelectedUserModel selectedUserModel = (SelectedUserModel) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        if (selectedUserModel.selectionStatus != SelectionStatus.SELECTION_COMPLETE) {
            return FlowKt.flowOf(Boolean.FALSE);
        }
        UserRepositoryImpl userRepositoryImpl = this.this$0;
        FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1 flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1 = userRepositoryImpl.devicePolicyManagerStateChangeEvents;
        UserRepositoryImpl$special$$inlined$map$1 userRepositoryImpl$special$$inlined$map$1 = new UserRepositoryImpl$special$$inlined$map$1(1);
        userRepositoryImpl$special$$inlined$map$1.$this_unsafeTransform$inlined = flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1;
        userRepositoryImpl$special$$inlined$map$1.this$0 = userRepositoryImpl;
        VarHandle.storeStoreFence();
        return FlowKt.flowOn(userRepositoryImpl$special$$inlined$map$1, userRepositoryImpl.backgroundDispatcher);
    }
}
