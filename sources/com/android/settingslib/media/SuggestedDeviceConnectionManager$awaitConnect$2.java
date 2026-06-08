package com.android.settingslib.media;

import android.media.RoutingChangeInfo;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class SuggestedDeviceConnectionManager$awaitConnect$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ RoutingChangeInfo $routingChangeInfo;
    final /* synthetic */ SuggestedDeviceState $suggestedDeviceState;
    int I$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    final /* synthetic */ SuggestedDeviceConnectionManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SuggestedDeviceConnectionManager$awaitConnect$2(SuggestedDeviceState suggestedDeviceState, SuggestedDeviceConnectionManager suggestedDeviceConnectionManager, RoutingChangeInfo routingChangeInfo, Continuation continuation) {
        super(2, continuation);
        this.$suggestedDeviceState = suggestedDeviceState;
        this.this$0 = suggestedDeviceConnectionManager;
        this.$routingChangeInfo = routingChangeInfo;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        SuggestedDeviceConnectionManager$awaitConnect$2 suggestedDeviceConnectionManager$awaitConnect$2 = new SuggestedDeviceConnectionManager$awaitConnect$2(this.$suggestedDeviceState, this.this$0, this.$routingChangeInfo, continuation);
        suggestedDeviceConnectionManager$awaitConnect$2.L$0 = obj;
        return suggestedDeviceConnectionManager$awaitConnect$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SuggestedDeviceConnectionManager$awaitConnect$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x00c6, code lost:
    
        if (r12 == r3) goto L31;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 220
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.settingslib.media.SuggestedDeviceConnectionManager$awaitConnect$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
