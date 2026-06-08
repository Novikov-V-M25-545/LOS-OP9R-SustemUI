package com.android.wm.shell.freeform;

import android.app.ActivityManager;
import android.os.IBinder;
import com.android.wm.shell.desktopmode.DesktopInOrderTransitionObserver;
import com.android.wm.shell.desktopmode.DesktopTaskChangeListener;
import com.android.wm.shell.desktopmode.multidesks.DesksTransitionObserver;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class FreeformTaskTransitionObserver$$ExternalSyntheticLambda15 implements Consumer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ FreeformTaskTransitionObserver$$ExternalSyntheticLambda15(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i = this.$r8$classId;
        Object obj2 = this.f$0;
        switch (i) {
            case 0:
                ((DesksTransitionObserver) obj).onTransitionFinished((IBinder) obj2);
                break;
            case 1:
                ((DesktopInOrderTransitionObserver) obj).onTransitionStarting((IBinder) obj2);
                break;
            default:
                ((DesktopTaskChangeListener) obj).onTaskMovingToBack((ActivityManager.RunningTaskInfo) obj2);
                break;
        }
    }
}
