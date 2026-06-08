package com.android.wm.shell.desktopmode;

import android.app.ActivityManager;
import android.os.IBinder;
import java.lang.invoke.VarHandle;
import java.util.Optional;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class DesktopTasksController$$ExternalSyntheticLambda2 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ DesktopTasksController$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        switch (i) {
            case 0:
                Function1 function1 = (Function1) this.f$0;
                Function1 function12 = (Function1) this.f$1;
                IBinder iBinder = (IBinder) obj;
                if (function1 != null) {
                    function1.invoke(iBinder);
                }
                if (function12 != null) {
                    function12.invoke(iBinder);
                }
                break;
            default:
                DesktopTasksController desktopTasksController = (DesktopTasksController) this.f$0;
                ActivityManager.RunningTaskInfo runningTaskInfo = (ActivityManager.RunningTaskInfo) this.f$1;
                Optional optional = desktopTasksController.desktopTasksLimiter;
                DesktopTasksController$minimizeMultiActivityPipTask$2$1 desktopTasksController$minimizeMultiActivityPipTask$2$1 = new DesktopTasksController$minimizeMultiActivityPipTask$2$1(0);
                desktopTasksController$minimizeMultiActivityPipTask$2$1.$transition = (IBinder) obj;
                desktopTasksController$minimizeMultiActivityPipTask$2$1.$task = runningTaskInfo;
                VarHandle.storeStoreFence();
                optional.ifPresent(desktopTasksController$minimizeMultiActivityPipTask$2$1);
                break;
        }
        return unit;
    }
}
