package com.android.settingslib.media;

import android.media.RoutingChangeInfo;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class SuggestedDeviceConnectionManager$connect$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ Function2 $callback;
    final /* synthetic */ RoutingChangeInfo $routingChangeInfo;
    final /* synthetic */ SuggestedDeviceState $suggestedDeviceState;
    int label;
    final /* synthetic */ SuggestedDeviceConnectionManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SuggestedDeviceConnectionManager$connect$1(SuggestedDeviceConnectionManager suggestedDeviceConnectionManager, SuggestedDeviceState suggestedDeviceState, RoutingChangeInfo routingChangeInfo, Function2 function2, Continuation continuation) {
        super(2, continuation);
        this.this$0 = suggestedDeviceConnectionManager;
        this.$suggestedDeviceState = suggestedDeviceState;
        this.$routingChangeInfo = routingChangeInfo;
        this.$callback = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new SuggestedDeviceConnectionManager$connect$1(this.this$0, this.$suggestedDeviceState, this.$routingChangeInfo, this.$callback, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SuggestedDeviceConnectionManager$connect$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                SuggestedDeviceConnectionManager suggestedDeviceConnectionManager = this.this$0;
                SuggestedDeviceState suggestedDeviceState = this.$suggestedDeviceState;
                RoutingChangeInfo routingChangeInfo = this.$routingChangeInfo;
                this.label = 1;
                int i2 = SuggestedDeviceConnectionManager.$r8$clinit;
                suggestedDeviceConnectionManager.getClass();
                obj = CoroutineScopeKt.coroutineScope(this, new SuggestedDeviceConnectionManager$awaitConnect$2(suggestedDeviceState, suggestedDeviceConnectionManager, routingChangeInfo, null));
                if (obj == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            this.$callback.invoke(this.$suggestedDeviceState, Boolean.valueOf(((Boolean) obj).booleanValue()));
            this.this$0.isConnectInProgress.set(false);
            return Unit.INSTANCE;
        } catch (Throwable th) {
            this.this$0.isConnectInProgress.set(false);
            throw th;
        }
    }
}
