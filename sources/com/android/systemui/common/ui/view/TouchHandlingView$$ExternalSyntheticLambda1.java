package com.android.systemui.common.ui.view;

import com.android.systemui.common.ui.view.TouchHandlingView;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class TouchHandlingView$$ExternalSyntheticLambda1 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ TouchHandlingView f$0;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        TouchHandlingView touchHandlingView = this.f$0;
        switch (i) {
            case 0:
                long jLongValue = ((Long) obj2).longValue();
                Object obj3 = new Object();
                touchHandlingView.getHandler().postDelayed((Runnable) obj, obj3, jLongValue);
                TouchHandlingView$interactionHandler$2$1$1 touchHandlingView$interactionHandler$2$1$1 = new TouchHandlingView$interactionHandler$2$1$1();
                touchHandlingView$interactionHandler$2$1$1.this$0 = touchHandlingView;
                touchHandlingView$interactionHandler$2$1$1.$dispatchToken = obj3;
                VarHandle.storeStoreFence();
                break;
            case 1:
                ((Integer) obj).getClass();
                ((Integer) obj2).getClass();
                TouchHandlingView.Listener listener = touchHandlingView.listener;
                if (listener != null) {
                    listener.onLongPressDetected(touchHandlingView, false);
                }
                break;
            default:
                int iIntValue = ((Integer) obj).intValue();
                int iIntValue2 = ((Integer) obj2).intValue();
                TouchHandlingView.Listener listener2 = touchHandlingView.listener;
                if (listener2 != null) {
                    listener2.onSingleTapDetected(iIntValue, iIntValue2);
                }
                break;
        }
        return unit;
    }
}
