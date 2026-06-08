package com.android.systemui.authentication.data.repository;

import android.content.IntentFilter;
import android.os.UserHandle;
import com.android.systemui.broadcast.BroadcastDispatcher;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class AuthenticationRepositoryImpl$special$$inlined$flatMapLatest$1 extends SuspendLambda implements Function3 {
    final /* synthetic */ BroadcastDispatcher $broadcastDispatcher$inlined;
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AuthenticationRepositoryImpl$special$$inlined$flatMapLatest$1(Continuation continuation, BroadcastDispatcher broadcastDispatcher) {
        super(3, continuation);
        this.$broadcastDispatcher$inlined = broadcastDispatcher;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        AuthenticationRepositoryImpl$special$$inlined$flatMapLatest$1 authenticationRepositoryImpl$special$$inlined$flatMapLatest$1 = new AuthenticationRepositoryImpl$special$$inlined$flatMapLatest$1((Continuation) obj3, this.$broadcastDispatcher$inlined);
        authenticationRepositoryImpl$special$$inlined$flatMapLatest$1.L$0 = (FlowCollector) obj;
        authenticationRepositoryImpl$special$$inlined$flatMapLatest$1.L$1 = obj2;
        return authenticationRepositoryImpl$special$$inlined$flatMapLatest$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        FlowCollector flowCollector = (FlowCollector) this.L$0;
        Object obj2 = this.L$1;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        Unit unit = Unit.INSTANCE;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return unit;
        }
        ResultKt.throwOnFailure(obj);
        int iIntValue = ((Number) obj2).intValue();
        FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1 flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1OnStart = FlowKt.onStart(BroadcastDispatcher.broadcastFlow$default(this.$broadcastDispatcher$inlined, new IntentFilter("android.app.action.DEVICE_POLICY_MANAGER_STATE_CHANGED"), UserHandle.of(iIntValue), 12), new AuthenticationRepositoryImpl$authenticationMethod$2$1(2, null));
        this.L$0 = null;
        this.L$1 = null;
        this.label = 1;
        FlowKt.ensureActive(flowCollector);
        AuthenticationRepositoryImpl$authenticationMethod$lambda$1$$inlined$map$1$2 authenticationRepositoryImpl$authenticationMethod$lambda$1$$inlined$map$1$2 = new AuthenticationRepositoryImpl$authenticationMethod$lambda$1$$inlined$map$1$2();
        authenticationRepositoryImpl$authenticationMethod$lambda$1$$inlined$map$1$2.$this_unsafeFlow = flowCollector;
        authenticationRepositoryImpl$authenticationMethod$lambda$1$$inlined$map$1$2.$selectedUserId$inlined = iIntValue;
        VarHandle.storeStoreFence();
        Object objCollect = flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1OnStart.collect(authenticationRepositoryImpl$authenticationMethod$lambda$1$$inlined$map$1$2, this);
        if (objCollect != coroutineSingletons) {
            objCollect = unit;
        }
        if (objCollect != coroutineSingletons) {
            objCollect = unit;
        }
        return objCollect == coroutineSingletons ? coroutineSingletons : unit;
    }
}
