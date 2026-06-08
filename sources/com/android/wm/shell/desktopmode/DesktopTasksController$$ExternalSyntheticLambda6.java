package com.android.wm.shell.desktopmode;

import android.os.IBinder;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class DesktopTasksController$$ExternalSyntheticLambda6 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        ((Integer) obj).getClass();
        switch (i) {
            case 0:
                IBinder iBinder = DesktopTasksController.SYNTHETIC_TRANSITION;
                return Unit.INSTANCE;
            default:
                IBinder iBinder2 = DesktopTasksController.SYNTHETIC_TRANSITION;
                return Boolean.TRUE;
        }
    }
}
