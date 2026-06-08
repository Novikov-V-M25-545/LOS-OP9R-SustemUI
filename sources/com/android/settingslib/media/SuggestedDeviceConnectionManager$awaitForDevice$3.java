package com.android.settingslib.media;

import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class SuggestedDeviceConnectionManager$awaitForDevice$3 extends SuspendLambda implements Function2 {
    final /* synthetic */ Ref$ObjectRef $callback;
    final /* synthetic */ String $suggestedRouteId;
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ SuggestedDeviceConnectionManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SuggestedDeviceConnectionManager$awaitForDevice$3(Ref$ObjectRef ref$ObjectRef, SuggestedDeviceConnectionManager suggestedDeviceConnectionManager, String str, Continuation continuation) {
        super(2, continuation);
        this.$callback = ref$ObjectRef;
        this.this$0 = suggestedDeviceConnectionManager;
        this.$suggestedRouteId = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new SuggestedDeviceConnectionManager$awaitForDevice$3(this.$callback, this.this$0, this.$suggestedRouteId, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SuggestedDeviceConnectionManager$awaitForDevice$3) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        ResultKt.throwOnFailure(obj);
        Ref$ObjectRef ref$ObjectRef = this.$callback;
        SuggestedDeviceConnectionManager suggestedDeviceConnectionManager = this.this$0;
        String str = this.$suggestedRouteId;
        this.L$0 = ref$ObjectRef;
        this.L$1 = suggestedDeviceConnectionManager;
        this.L$2 = str;
        this.I$0 = 0;
        this.label = 1;
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(1, IntrinsicsKt__IntrinsicsJvmKt.intercepted(this));
        cancellableContinuationImpl.initCancellability();
        SuggestedDeviceConnectionManager$awaitForDevice$3$1$1 suggestedDeviceConnectionManager$awaitForDevice$3$1$1 = new SuggestedDeviceConnectionManager$awaitForDevice$3$1$1();
        suggestedDeviceConnectionManager$awaitForDevice$3$1$1.this$0 = suggestedDeviceConnectionManager;
        suggestedDeviceConnectionManager$awaitForDevice$3$1$1.$suggestedRouteId = str;
        suggestedDeviceConnectionManager$awaitForDevice$3$1$1.$continuation = cancellableContinuationImpl;
        VarHandle.storeStoreFence();
        ref$ObjectRef.element = suggestedDeviceConnectionManager$awaitForDevice$3$1$1;
        suggestedDeviceConnectionManager.localMediaManager.registerCallback(suggestedDeviceConnectionManager$awaitForDevice$3$1$1);
        Object result = cancellableContinuationImpl.getResult();
        return result == coroutineSingletons ? coroutineSingletons : result;
    }
}
