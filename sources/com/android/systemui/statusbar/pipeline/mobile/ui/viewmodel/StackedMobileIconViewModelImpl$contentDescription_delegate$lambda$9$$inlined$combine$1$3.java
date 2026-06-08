package com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel;

import com.android.systemui.statusbar.pipeline.mobile.ui.model.MobileContentDescription$Cellular;
import java.util.ArrayList;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class StackedMobileIconViewModelImpl$contentDescription_delegate$lambda$9$$inlined$combine$1$3 extends SuspendLambda implements Function3 {
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ StackedMobileIconViewModelImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StackedMobileIconViewModelImpl$contentDescription_delegate$lambda$9$$inlined$combine$1$3(StackedMobileIconViewModelImpl stackedMobileIconViewModelImpl, Continuation continuation) {
        super(3, continuation);
        this.this$0 = stackedMobileIconViewModelImpl;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        StackedMobileIconViewModelImpl$contentDescription_delegate$lambda$9$$inlined$combine$1$3 stackedMobileIconViewModelImpl$contentDescription_delegate$lambda$9$$inlined$combine$1$3 = new StackedMobileIconViewModelImpl$contentDescription_delegate$lambda$9$$inlined$combine$1$3(this.this$0, (Continuation) obj3);
        stackedMobileIconViewModelImpl$contentDescription_delegate$lambda$9$$inlined$combine$1$3.L$0 = (FlowCollector) obj;
        stackedMobileIconViewModelImpl$contentDescription_delegate$lambda$9$$inlined$combine$1$3.L$1 = (Object[]) obj2;
        return stackedMobileIconViewModelImpl$contentDescription_delegate$lambda$9$$inlined$combine$1$3.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        FlowCollector flowCollector = (FlowCollector) this.L$0;
        Object[] objArr = (Object[]) this.L$1;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            MobileContentDescription$Cellular[] mobileContentDescription$CellularArr = (MobileContentDescription$Cellular[]) objArr;
            ArrayList arrayList = new ArrayList(mobileContentDescription$CellularArr.length);
            int length = mobileContentDescription$CellularArr.length;
            int i2 = 0;
            while (true) {
                String strLoadContentDescription = null;
                if (i2 >= length) {
                    break;
                }
                MobileContentDescription$Cellular mobileContentDescription$Cellular = mobileContentDescription$CellularArr[i2];
                if (mobileContentDescription$Cellular != null) {
                    strLoadContentDescription = mobileContentDescription$Cellular.loadContentDescription(this.this$0.context);
                }
                arrayList.add(strLoadContentDescription);
                i2++;
            }
            this.L$0 = null;
            this.L$1 = null;
            this.label = 1;
            if (flowCollector.emit(arrayList, this) == coroutineSingletons) {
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
