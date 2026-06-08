package com.android.systemui.settings;

import android.os.IRemoteCallback;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class UserTrackerImpl$registerUserSwitchObserver$1$onUserSwitching$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ int $newUserId;
    final /* synthetic */ IRemoteCallback $reply;
    int label;
    final /* synthetic */ UserTrackerImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UserTrackerImpl$registerUserSwitchObserver$1$onUserSwitching$1(UserTrackerImpl userTrackerImpl, int i, IRemoteCallback iRemoteCallback, Continuation continuation) {
        super(2, continuation);
        this.this$0 = userTrackerImpl;
        this.$newUserId = i;
        this.$reply = iRemoteCallback;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new UserTrackerImpl$registerUserSwitchObserver$1$onUserSwitching$1(this.this$0, this.$newUserId, this.$reply, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((UserTrackerImpl$registerUserSwitchObserver$1$onUserSwitching$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        Unit unit = Unit.INSTANCE;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            UserTrackerImpl userTrackerImpl = this.this$0;
            int i2 = this.$newUserId;
            IRemoteCallback iRemoteCallback = this.$reply;
            UserTrackerImpl$registerUserSwitchObserver$1$onUserSwitching$1$$ExternalSyntheticLambda0 userTrackerImpl$registerUserSwitchObserver$1$onUserSwitching$1$$ExternalSyntheticLambda0 = new UserTrackerImpl$registerUserSwitchObserver$1$onUserSwitching$1$$ExternalSyntheticLambda0();
            userTrackerImpl$registerUserSwitchObserver$1$onUserSwitching$1$$ExternalSyntheticLambda0.f$0 = iRemoteCallback;
            VarHandle.storeStoreFence();
            this.label = 1;
            userTrackerImpl.getClass();
            Object objCoroutineScope = CoroutineScopeKt.coroutineScope(this, new UserTrackerImpl$handleUserSwitchingCoroutines$2(i2, userTrackerImpl, userTrackerImpl$registerUserSwitchObserver$1$onUserSwitching$1$$ExternalSyntheticLambda0, null));
            if (objCoroutineScope != coroutineSingletons) {
                objCoroutineScope = unit;
            }
            if (objCoroutineScope == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return unit;
    }
}
