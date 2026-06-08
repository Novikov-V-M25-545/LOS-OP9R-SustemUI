package com.android.wm.shell.desktopmode;

import kotlin.Unit;
import kotlin.coroutines.SafeContinuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DesktopTasksController$createDeskSuspending$2$1 implements Function1 {
    public /* synthetic */ SafeContinuation $cont;
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ DesktopTasksController$createDeskSuspending$2$1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                this.$cont.resumeWith(Integer.valueOf(((Number) obj).intValue()));
                break;
            default:
                this.$cont.resumeWith((Integer) obj);
                break;
        }
        return Unit.INSTANCE;
    }
}
