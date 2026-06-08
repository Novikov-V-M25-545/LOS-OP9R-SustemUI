package com.android.wm.shell.startingsurface;

import android.view.SurfaceControl;
import com.android.internal.protolog.ProtoLogImpl_1322769534;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.startingsurface.StartingWindowController;
import java.util.ArrayList;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class StartingWindowController$RemoveStartingObserver$$ExternalSyntheticLambda0 implements SurfaceControl.TransactionCommittedListener {
    public /* synthetic */ StartingWindowController.RemoveStartingObserver f$0;
    public /* synthetic */ ArrayList f$1;

    @Override // android.view.SurfaceControl.TransactionCommittedListener
    public final void onTransactionCommitted() {
        StartingWindowController.RemoveStartingObserver removeStartingObserver = this.f$0;
        ArrayList arrayList = this.f$1;
        removeStartingObserver.getClass();
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            int i = ((StartingWindowController.RemoveStartingObserver.WindowRecord) arrayList.get(size)).mTaskId;
            StartingWindowController.RemoveStartingObserver.WindowRecord windowRecord = (StartingWindowController.RemoveStartingObserver.WindowRecord) removeStartingObserver.mWindowRecords.get(i);
            if (windowRecord == null) {
                return;
            }
            if (ProtoLogImpl_1322769534.Cache.WM_SHELL_REMOVE_STARTING_TRACKER_enabled[0]) {
                ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_REMOVE_STARTING_TRACKER, -7004361529552259223L, 1, Long.valueOf(i));
            }
            windowRecord.mTransactionApplied = true;
            removeStartingObserver.executeRemovalIfPossible(windowRecord);
        }
    }
}
