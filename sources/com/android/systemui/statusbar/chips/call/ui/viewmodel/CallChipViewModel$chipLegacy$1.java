package com.android.systemui.statusbar.chips.call.ui.viewmodel;

import com.android.systemui.statusbar.notification.domain.model.TopPinnedState;
import com.android.systemui.statusbar.phone.ongoingcall.shared.model.OngoingCallModel;
import com.android.systemui.util.time.SystemClock;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class CallChipViewModel$chipLegacy$1 extends SuspendLambda implements Function3 {
    final /* synthetic */ SystemClock $systemClock;
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;
    final /* synthetic */ CallChipViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CallChipViewModel$chipLegacy$1(CallChipViewModel callChipViewModel, SystemClock systemClock, Continuation continuation) {
        super(3, continuation);
        this.this$0 = callChipViewModel;
        this.$systemClock = systemClock;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        CallChipViewModel$chipLegacy$1 callChipViewModel$chipLegacy$1 = new CallChipViewModel$chipLegacy$1(this.this$0, this.$systemClock, (Continuation) obj3);
        callChipViewModel$chipLegacy$1.L$0 = (OngoingCallModel) obj;
        callChipViewModel$chipLegacy$1.L$1 = (TopPinnedState) obj2;
        return callChipViewModel$chipLegacy$1.invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x008e  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        /*
            Method dump skipped, instruction units count: 260
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.chips.call.ui.viewmodel.CallChipViewModel$chipLegacy$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
