package com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel;

import com.android.systemui.log.table.TableLogBuffer;
import com.android.systemui.log.table.TableLogBufferImpl;
import com.android.systemui.statusbar.pipeline.mobile.ui.model.DualSim;
import com.android.systemui.statusbar.pipeline.mobile.ui.model.DualSimKt$$ExternalSyntheticLambda0;
import com.android.systemui.statusbar.pipeline.mobile.ui.model.DualSimKt$$ExternalSyntheticLambda1;
import com.android.systemui.statusbar.pipeline.mobile.ui.model.DualSimKt$$ExternalSyntheticLambda2;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class StackedMobileIconViewModelImpl$dualSim$2 extends SuspendLambda implements Function3 {
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;
    final /* synthetic */ StackedMobileIconViewModelImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StackedMobileIconViewModelImpl$dualSim$2(StackedMobileIconViewModelImpl stackedMobileIconViewModelImpl, Continuation continuation) {
        super(3, continuation);
        this.this$0 = stackedMobileIconViewModelImpl;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        StackedMobileIconViewModelImpl$dualSim$2 stackedMobileIconViewModelImpl$dualSim$2 = new StackedMobileIconViewModelImpl$dualSim$2(this.this$0, (Continuation) obj3);
        stackedMobileIconViewModelImpl$dualSim$2.L$0 = (DualSim) obj;
        stackedMobileIconViewModelImpl$dualSim$2.L$1 = (DualSim) obj2;
        return stackedMobileIconViewModelImpl$dualSim$2.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        DualSim dualSim = (DualSim) this.L$0;
        DualSim dualSim2 = (DualSim) this.L$1;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        TableLogBuffer tableLogBuffer = this.this$0.tableLogger;
        if (dualSim != null && dualSim2 != null) {
            DualSimKt$$ExternalSyntheticLambda0 dualSimKt$$ExternalSyntheticLambda0 = new DualSimKt$$ExternalSyntheticLambda0();
            dualSimKt$$ExternalSyntheticLambda0.f$0 = dualSim2;
            dualSimKt$$ExternalSyntheticLambda0.f$1 = dualSim;
            VarHandle.storeStoreFence();
            ((TableLogBufferImpl) tableLogBuffer).logChange("", false, dualSimKt$$ExternalSyntheticLambda0);
            return dualSim2;
        }
        if (dualSim != null || dualSim2 == null) {
            if (dualSim != null) {
                ((TableLogBufferImpl) tableLogBuffer).logChange("", false, new DualSimKt$$ExternalSyntheticLambda2());
            }
            return dualSim2;
        }
        DualSimKt$$ExternalSyntheticLambda1 dualSimKt$$ExternalSyntheticLambda1 = new DualSimKt$$ExternalSyntheticLambda1();
        dualSimKt$$ExternalSyntheticLambda1.f$0 = dualSim2;
        VarHandle.storeStoreFence();
        ((TableLogBufferImpl) tableLogBuffer).logChange("", false, dualSimKt$$ExternalSyntheticLambda1);
        return dualSim2;
    }
}
