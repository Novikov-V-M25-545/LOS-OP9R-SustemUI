package com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel;

import com.android.systemui.statusbar.pipeline.mobile.data.model.NetworkNameModel;
import com.android.systemui.statusbar.pipeline.mobile.domain.model.SignalIconModel;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class CellularIconViewModel$contentDescription$1 extends SuspendLambda implements Function3 {
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;
    final /* synthetic */ CellularIconViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CellularIconViewModel$contentDescription$1(CellularIconViewModel cellularIconViewModel, Continuation continuation) {
        super(3, continuation);
        this.this$0 = cellularIconViewModel;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        CellularIconViewModel$contentDescription$1 cellularIconViewModel$contentDescription$1 = new CellularIconViewModel$contentDescription$1(this.this$0, (Continuation) obj3);
        cellularIconViewModel$contentDescription$1.L$0 = (SignalIconModel) obj;
        cellularIconViewModel$contentDescription$1.L$1 = (NetworkNameModel) obj2;
        return cellularIconViewModel$contentDescription$1.invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0052  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r5) {
        /*
            r4 = this;
            java.lang.Object r0 = r4.L$0
            com.android.systemui.statusbar.pipeline.mobile.domain.model.SignalIconModel r0 = (com.android.systemui.statusbar.pipeline.mobile.domain.model.SignalIconModel) r0
            java.lang.Object r1 = r4.L$1
            com.android.systemui.statusbar.pipeline.mobile.data.model.NetworkNameModel r1 = (com.android.systemui.statusbar.pipeline.mobile.data.model.NetworkNameModel) r1
            kotlin.coroutines.intrinsics.CoroutineSingletons r2 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r4.label
            if (r2 != 0) goto L5b
            kotlin.ResultKt.throwOnFailure(r5)
            boolean r5 = r0 instanceof com.android.systemui.statusbar.pipeline.mobile.domain.model.SignalIconModel.Cellular
            if (r5 == 0) goto L59
            com.android.systemui.statusbar.pipeline.mobile.ui.model.MobileContentDescription$Cellular r5 = new com.android.systemui.statusbar.pipeline.mobile.ui.model.MobileContentDescription$Cellular
            java.lang.String r1 = r1.getName()
            com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.CellularIconViewModel r4 = r4.this$0
            com.android.systemui.statusbar.pipeline.mobile.domain.model.SignalIconModel$Cellular r0 = (com.android.systemui.statusbar.pipeline.mobile.domain.model.SignalIconModel.Cellular) r0
            r4.getClass()
            int r4 = r0.level
            int r0 = r0.numberOfLevels
            if (r4 == 0) goto L52
            r2 = 1
            if (r4 == r2) goto L4e
            r2 = 2
            if (r4 == r2) goto L4a
            r2 = 3
            if (r4 == r2) goto L46
            r2 = 4
            r3 = 6
            if (r4 == r2) goto L3c
            r2 = 5
            if (r4 == r2) goto L39
            goto L52
        L39:
            if (r0 != r3) goto L52
            goto L42
        L3c:
            if (r0 != r3) goto L42
            r4 = 2131951794(0x7f1300b2, float:1.9540013E38)
            goto L55
        L42:
            r4 = 2131951921(0x7f130131, float:1.954027E38)
            goto L55
        L46:
            r4 = 2131951933(0x7f13013d, float:1.9540294E38)
            goto L55
        L4a:
            r4 = 2131951936(0x7f130140, float:1.95403E38)
            goto L55
        L4e:
            r4 = 2131951848(0x7f1300e8, float:1.9540122E38)
            goto L55
        L52:
            r4 = 2131951843(0x7f1300e3, float:1.9540112E38)
        L55:
            r5.<init>(r1, r4)
            return r5
        L59:
            r4 = 0
            return r4
        L5b:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.CellularIconViewModel$contentDescription$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
