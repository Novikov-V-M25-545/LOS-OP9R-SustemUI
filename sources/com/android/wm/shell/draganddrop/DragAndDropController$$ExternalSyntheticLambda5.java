package com.android.wm.shell.draganddrop;

import android.os.RemoteException;
import android.util.Log;
import com.android.internal.protolog.ProtoLog;
import com.android.wm.shell.common.HandlerExecutor;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.draganddrop.DragAndDropController;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.sysui.ShellCommandHandler;
import com.android.wm.shell.sysui.ShellController;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class DragAndDropController$$ExternalSyntheticLambda5 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ DragAndDropController f$0;

    public /* synthetic */ DragAndDropController$$ExternalSyntheticLambda5(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        DragAndDropController dragAndDropController = this.f$0;
        switch (i) {
            case 0:
                ShellExecutor shellExecutor = dragAndDropController.mMainExecutor;
                DragAndDropController$$ExternalSyntheticLambda5 dragAndDropController$$ExternalSyntheticLambda5 = new DragAndDropController$$ExternalSyntheticLambda5(1);
                dragAndDropController$$ExternalSyntheticLambda5.f$0 = dragAndDropController;
                VarHandle.storeStoreFence();
                ((HandlerExecutor) shellExecutor).executeDelayed(dragAndDropController$$ExternalSyntheticLambda5, 0L);
                ShellController shellController = dragAndDropController.mShellController;
                DragAndDropController$$ExternalSyntheticLambda8 dragAndDropController$$ExternalSyntheticLambda8 = new DragAndDropController$$ExternalSyntheticLambda8();
                dragAndDropController$$ExternalSyntheticLambda8.f$0 = dragAndDropController;
                VarHandle.storeStoreFence();
                shellController.addExternalInterface("com.android.wm.shell.draganddrop.IDragAndDrop", dragAndDropController$$ExternalSyntheticLambda8, dragAndDropController);
                dragAndDropController.mShellTaskOrganizer.addTaskVanishedListener(dragAndDropController);
                ShellCommandHandler shellCommandHandler = dragAndDropController.mShellCommandHandler;
                DragAndDropController$$ExternalSyntheticLambda9 dragAndDropController$$ExternalSyntheticLambda9 = new DragAndDropController$$ExternalSyntheticLambda9();
                dragAndDropController$$ExternalSyntheticLambda9.f$0 = dragAndDropController;
                VarHandle.storeStoreFence();
                shellCommandHandler.addDumpCallback(dragAndDropController$$ExternalSyntheticLambda9, dragAndDropController);
                GlobalDragListener globalDragListener = dragAndDropController.mGlobalDragListener;
                int i2 = globalDragListener.callback != null ? 0 : 1;
                globalDragListener.callback = dragAndDropController;
                if (i2 != 0) {
                    try {
                        ProtoLog.v(ShellProtoLogGroup.WM_SHELL_DRAG_AND_DROP, "%s unhandled drag listener", new Object[]{"Registering"});
                        globalDragListener.wmService.setGlobalDragListener(globalDragListener.callback != null ? globalDragListener.globalDragListener : null);
                    } catch (RemoteException unused) {
                        Log.e("GlobalDragListener", "Failed to set unhandled drag listener");
                    }
                }
                dragAndDropController.mListeners.add((DragAndDropController.DragAndDropListener) dragAndDropController.mDragToBubbleController.get());
                break;
            default:
                dragAndDropController.mDisplayController.addDisplayWindowListener(dragAndDropController);
                break;
        }
    }
}
