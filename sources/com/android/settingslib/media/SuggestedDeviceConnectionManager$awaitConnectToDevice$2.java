package com.android.settingslib.media;

import android.media.RoutingChangeInfo;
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
final class SuggestedDeviceConnectionManager$awaitConnectToDevice$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ Ref$ObjectRef $callback;
    final /* synthetic */ String $deviceId;
    final /* synthetic */ MediaDevice $deviceToConnect;
    final /* synthetic */ RoutingChangeInfo $routingChangeInfo;
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;
    final /* synthetic */ SuggestedDeviceConnectionManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SuggestedDeviceConnectionManager$awaitConnectToDevice$2(Ref$ObjectRef ref$ObjectRef, SuggestedDeviceConnectionManager suggestedDeviceConnectionManager, MediaDevice mediaDevice, RoutingChangeInfo routingChangeInfo, String str, Continuation continuation) {
        super(2, continuation);
        this.$callback = ref$ObjectRef;
        this.this$0 = suggestedDeviceConnectionManager;
        this.$deviceToConnect = mediaDevice;
        this.$routingChangeInfo = routingChangeInfo;
        this.$deviceId = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new SuggestedDeviceConnectionManager$awaitConnectToDevice$2(this.$callback, this.this$0, this.$deviceToConnect, this.$routingChangeInfo, this.$deviceId, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SuggestedDeviceConnectionManager$awaitConnectToDevice$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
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
        MediaDevice mediaDevice = this.$deviceToConnect;
        RoutingChangeInfo routingChangeInfo = this.$routingChangeInfo;
        String str = this.$deviceId;
        this.L$0 = ref$ObjectRef;
        this.L$1 = suggestedDeviceConnectionManager;
        this.L$2 = mediaDevice;
        this.L$3 = routingChangeInfo;
        this.L$4 = str;
        this.I$0 = 0;
        this.label = 1;
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(1, IntrinsicsKt__IntrinsicsJvmKt.intercepted(this));
        cancellableContinuationImpl.initCancellability();
        SuggestedDeviceConnectionManager$awaitConnectToDevice$2$1$1 suggestedDeviceConnectionManager$awaitConnectToDevice$2$1$1 = new SuggestedDeviceConnectionManager$awaitConnectToDevice$2$1$1();
        suggestedDeviceConnectionManager$awaitConnectToDevice$2$1$1.this$0 = suggestedDeviceConnectionManager;
        suggestedDeviceConnectionManager$awaitConnectToDevice$2$1$1.$deviceId = str;
        suggestedDeviceConnectionManager$awaitConnectToDevice$2$1$1.$continuation = cancellableContinuationImpl;
        VarHandle.storeStoreFence();
        ref$ObjectRef.element = suggestedDeviceConnectionManager$awaitConnectToDevice$2$1$1;
        suggestedDeviceConnectionManager.localMediaManager.registerCallback(suggestedDeviceConnectionManager$awaitConnectToDevice$2$1$1);
        suggestedDeviceConnectionManager.localMediaManager.connectDevice(mediaDevice, routingChangeInfo);
        Object result = cancellableContinuationImpl.getResult();
        return result == coroutineSingletons ? coroutineSingletons : result;
    }
}
