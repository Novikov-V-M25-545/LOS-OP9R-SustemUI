package com.android.systemui.shared.clocks;

import com.android.systemui.plugins.keyguard.VPointF;
import com.android.systemui.plugins.keyguard.VRectF;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockEventListeners;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class FlexClockController$initialize$1$1 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ FlexClockController this$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        switch (i) {
            case 0:
                long jM2504unboximpl = ((VRectF) obj).m2504unboximpl();
                ClockEventListeners clockEventListeners = this.this$0.eventListeners;
                FlexClockController$initialize$1$1$$ExternalSyntheticLambda0 flexClockController$initialize$1$1$$ExternalSyntheticLambda0 = new FlexClockController$initialize$1$1$$ExternalSyntheticLambda0(0);
                flexClockController$initialize$1$1$$ExternalSyntheticLambda0.f$0 = jM2504unboximpl;
                VarHandle.storeStoreFence();
                clockEventListeners.fire(flexClockController$initialize$1$1$$ExternalSyntheticLambda0);
                break;
            case 1:
                long jM2436unboximpl = ((VPointF) obj).m2436unboximpl();
                ClockEventListeners clockEventListeners2 = this.this$0.eventListeners;
                FlexClockController$initialize$1$1$$ExternalSyntheticLambda0 flexClockController$initialize$1$1$$ExternalSyntheticLambda02 = new FlexClockController$initialize$1$1$$ExternalSyntheticLambda0(1);
                flexClockController$initialize$1$1$$ExternalSyntheticLambda02.f$0 = jM2436unboximpl;
                VarHandle.storeStoreFence();
                clockEventListeners2.fire(flexClockController$initialize$1$1$$ExternalSyntheticLambda02);
                break;
            case 2:
                long jM2504unboximpl2 = ((VRectF) obj).m2504unboximpl();
                ClockEventListeners clockEventListeners3 = this.this$0.eventListeners;
                FlexClockController$initialize$1$1$$ExternalSyntheticLambda0 flexClockController$initialize$1$1$$ExternalSyntheticLambda03 = new FlexClockController$initialize$1$1$$ExternalSyntheticLambda0(2);
                flexClockController$initialize$1$1$$ExternalSyntheticLambda03.f$0 = jM2504unboximpl2;
                VarHandle.storeStoreFence();
                clockEventListeners3.fire(flexClockController$initialize$1$1$$ExternalSyntheticLambda03);
                break;
            default:
                long jM2436unboximpl2 = ((VPointF) obj).m2436unboximpl();
                ClockEventListeners clockEventListeners4 = this.this$0.eventListeners;
                FlexClockController$initialize$1$1$$ExternalSyntheticLambda0 flexClockController$initialize$1$1$$ExternalSyntheticLambda04 = new FlexClockController$initialize$1$1$$ExternalSyntheticLambda0(3);
                flexClockController$initialize$1$1$$ExternalSyntheticLambda04.f$0 = jM2436unboximpl2;
                VarHandle.storeStoreFence();
                clockEventListeners4.fire(flexClockController$initialize$1$1$$ExternalSyntheticLambda04);
                break;
        }
        return unit;
    }
}
