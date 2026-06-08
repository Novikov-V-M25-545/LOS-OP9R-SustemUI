package com.android.systemui.navigationbar.gestural;

import android.graphics.Region;
import com.android.wm.shell.common.HandlerExecutor;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.desktopmode.DesktopTasksController;
import com.android.wm.shell.desktopmode.DesktopTasksController$DesktopModeImpl$addDeskChangeListener$1;
import com.android.wm.shell.pip.Pip;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class EdgeBackGestureHandler$$ExternalSyntheticLambda2 implements Consumer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ EdgeBackGestureHandler f$0;

    public /* synthetic */ EdgeBackGestureHandler$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i = this.$r8$classId;
        EdgeBackGestureHandler edgeBackGestureHandler = this.f$0;
        switch (i) {
            case 0:
                edgeBackGestureHandler.getClass();
                edgeBackGestureHandler.mIsInPip = ((Boolean) obj).booleanValue();
                break;
            case 1:
                ((Pip) obj).addOnIsInPipStateChangedListener(edgeBackGestureHandler.mOnIsInPipStateChangedListener);
                break;
            case 2:
                EdgeBackGestureHandler$$ExternalSyntheticLambda2 edgeBackGestureHandler$$ExternalSyntheticLambda2 = edgeBackGestureHandler.mDesktopCornersChangedListener;
                Executor executor = edgeBackGestureHandler.mUiThreadContext.executor;
                DesktopTasksController desktopTasksController = ((DesktopTasksController.DesktopModeImpl) obj).this$0;
                ShellExecutor shellExecutor = desktopTasksController.mainExecutor;
                DesktopTasksController$DesktopModeImpl$addDeskChangeListener$1 desktopTasksController$DesktopModeImpl$addDeskChangeListener$1 = new DesktopTasksController$DesktopModeImpl$addDeskChangeListener$1(1);
                desktopTasksController$DesktopModeImpl$addDeskChangeListener$1.this$0 = desktopTasksController;
                desktopTasksController$DesktopModeImpl$addDeskChangeListener$1.$listener = edgeBackGestureHandler$$ExternalSyntheticLambda2;
                desktopTasksController$DesktopModeImpl$addDeskChangeListener$1.$callbackExecutor = executor;
                VarHandle.storeStoreFence();
                ((HandlerExecutor) shellExecutor).execute(desktopTasksController$DesktopModeImpl$addDeskChangeListener$1);
                break;
            case 3:
                edgeBackGestureHandler.mGestureBlockingActivityRunning.set(((Boolean) obj).booleanValue());
                break;
            case 4:
                edgeBackGestureHandler.mDesktopModeExcludeRegion.set((Region) obj);
                break;
            default:
                ((Pip) obj).removeOnIsInPipStateChangedListener(edgeBackGestureHandler.mOnIsInPipStateChangedListener);
                break;
        }
    }
}
