package com.android.wm.shell.desktopmode.data;

import android.graphics.Rect;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class DesktopRepository$$ExternalSyntheticLambda3 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ int f$0;
    public /* synthetic */ Object f$1;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                int i = this.f$0;
                Ref$ObjectRef ref$ObjectRef = (Ref$ObjectRef) this.f$1;
                Integer num = (Integer) obj;
                num.intValue();
                if (((Desk) obj2).activeTasks.contains(Integer.valueOf(i))) {
                    ref$ObjectRef.element = num;
                }
                break;
            default:
                int i2 = this.f$0;
                Rect rect = (Rect) this.f$1;
                ((Integer) obj).intValue();
                Desk desk = (Desk) obj2;
                desk.freeformTasksInZOrder.remove(Integer.valueOf(i2));
                Rect rect2 = (Rect) desk.boundsByTaskId.get(Integer.valueOf(i2));
                if (rect2 != null) {
                    rect.set(rect2);
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
