package com.android.systemui.topwindoweffects.data.repository;

import android.app.role.RoleManager;
import android.os.UserHandle;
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
/* JADX INFO: loaded from: classes2.dex */
final class InvocationEffectPreferencesImpl$activeUserOrAssistantChanged$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ Executor $executor;
    final /* synthetic */ RoleManager $roleManager;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ InvocationEffectPreferencesImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InvocationEffectPreferencesImpl$activeUserOrAssistantChanged$1(RoleManager roleManager, Executor executor, InvocationEffectPreferencesImpl invocationEffectPreferencesImpl, Continuation continuation) {
        super(2, continuation);
        this.$roleManager = roleManager;
        this.$executor = executor;
        this.this$0 = invocationEffectPreferencesImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        InvocationEffectPreferencesImpl$activeUserOrAssistantChanged$1 invocationEffectPreferencesImpl$activeUserOrAssistantChanged$1 = new InvocationEffectPreferencesImpl$activeUserOrAssistantChanged$1(this.$roleManager, this.$executor, this.this$0, continuation);
        invocationEffectPreferencesImpl$activeUserOrAssistantChanged$1.L$0 = obj;
        return invocationEffectPreferencesImpl$activeUserOrAssistantChanged$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((InvocationEffectPreferencesImpl$activeUserOrAssistantChanged$1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ProducerScope producerScope = (ProducerScope) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            RoleManager roleManager = this.$roleManager;
            InvocationEffectPreferencesImpl invocationEffectPreferencesImpl = this.this$0;
            InvocationEffectPreferencesImpl$activeUserOrAssistantChanged$1$listener$1 invocationEffectPreferencesImpl$activeUserOrAssistantChanged$1$listener$1 = new InvocationEffectPreferencesImpl$activeUserOrAssistantChanged$1$listener$1();
            invocationEffectPreferencesImpl$activeUserOrAssistantChanged$1$listener$1.$$this$conflatedCallbackFlow = producerScope;
            invocationEffectPreferencesImpl$activeUserOrAssistantChanged$1$listener$1.$roleManager = roleManager;
            invocationEffectPreferencesImpl$activeUserOrAssistantChanged$1$listener$1.this$0 = invocationEffectPreferencesImpl;
            VarHandle.storeStoreFence();
            roleManager.addOnRoleHoldersChangedListenerAsUser(this.$executor, invocationEffectPreferencesImpl$activeUserOrAssistantChanged$1$listener$1, UserHandle.ALL);
            RoleManager roleManager2 = this.$roleManager;
            InvocationEffectPreferencesImpl$activeUserOrAssistantChanged$1$$ExternalSyntheticLambda0 invocationEffectPreferencesImpl$activeUserOrAssistantChanged$1$$ExternalSyntheticLambda0 = new InvocationEffectPreferencesImpl$activeUserOrAssistantChanged$1$$ExternalSyntheticLambda0(0);
            invocationEffectPreferencesImpl$activeUserOrAssistantChanged$1$$ExternalSyntheticLambda0.f$0 = roleManager2;
            invocationEffectPreferencesImpl$activeUserOrAssistantChanged$1$$ExternalSyntheticLambda0.f$1 = invocationEffectPreferencesImpl$activeUserOrAssistantChanged$1$listener$1;
            VarHandle.storeStoreFence();
            this.L$0 = null;
            this.L$1 = null;
            this.label = 1;
            if (ProduceKt.awaitClose(producerScope, invocationEffectPreferencesImpl$activeUserOrAssistantChanged$1$$ExternalSyntheticLambda0, this) == coroutineSingletons) {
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
