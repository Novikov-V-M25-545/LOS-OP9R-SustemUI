package com.android.wm.shell.desktopmode;

import android.app.ActivityManager;
import android.os.IBinder;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class DesktopTasksController$$ExternalSyntheticLambda17 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        Object obj2 = this.f$0;
        switch (i) {
            case 0:
                ((DesktopTasksController) obj2).onTaskInfoChanged((ActivityManager.RunningTaskInfo) obj);
                break;
            default:
                IBinder iBinder = (IBinder) obj;
                Iterator it = ((List) obj2).iterator();
                while (it.hasNext()) {
                    ((Function1) it.next()).invoke(iBinder);
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
