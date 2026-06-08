package com.android.systemui.statusbar.chips.notification.ui.viewmodel;

import com.android.systemui.statusbar.notification.domain.model.TopPinnedState;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class NotifChipsViewModel$chips$1 extends SuspendLambda implements Function3 {
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;
    final /* synthetic */ NotifChipsViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NotifChipsViewModel$chips$1(NotifChipsViewModel notifChipsViewModel, Continuation continuation) {
        super(3, continuation);
        this.this$0 = notifChipsViewModel;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        NotifChipsViewModel$chips$1 notifChipsViewModel$chips$1 = new NotifChipsViewModel$chips$1(this.this$0, (Continuation) obj3);
        notifChipsViewModel$chips$1.L$0 = (List) obj;
        notifChipsViewModel$chips$1.L$1 = (TopPinnedState) obj2;
        return notifChipsViewModel$chips$1.invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0093  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r23) {
        /*
            Method dump skipped, instruction units count: 316
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.chips.notification.ui.viewmodel.NotifChipsViewModel$chips$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
