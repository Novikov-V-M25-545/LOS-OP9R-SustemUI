package com.android.wm.shell.startingsurface;

import android.os.IBinder;
import android.window.StartingWindowInfo;
import android.window.StartingWindowRemovalInfo;
import com.android.internal.protolog.ProtoLogImpl_1322769534;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.startingsurface.StartingWindowController;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class StartingWindowController$$ExternalSyntheticLambda7 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ StartingWindowController f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ Object f$2;

    public /* synthetic */ StartingWindowController$$ExternalSyntheticLambda7(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                StartingWindowController startingWindowController = this.f$0;
                int i = this.f$1;
                StartingWindowRemovalInfo startingWindowRemovalInfo = (StartingWindowRemovalInfo) this.f$2;
                StartingWindowController.RemoveStartingObserver removeStartingObserver = startingWindowController.mRemoveStartingObserver;
                StartingWindowController.RemoveStartingObserver.WindowRecord windowRecord = (StartingWindowController.RemoveStartingObserver.WindowRecord) removeStartingObserver.mWindowRecords.get(i);
                if (windowRecord != null) {
                    windowRecord.mStartingWindowRemovalInfo = startingWindowRemovalInfo;
                    if (ProtoLogImpl_1322769534.Cache.WM_SHELL_REMOVE_STARTING_TRACKER_enabled[0]) {
                        ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_REMOVE_STARTING_TRACKER, 501519638054974473L, 1, Long.valueOf(i));
                    }
                    removeStartingObserver.executeRemovalIfPossible(windowRecord);
                    break;
                }
                break;
            default:
                StartingWindowController startingWindowController2 = this.f$0;
                int i2 = this.f$1;
                StartingWindowInfo startingWindowInfo = (StartingWindowInfo) this.f$2;
                StartingWindowController.RemoveStartingObserver removeStartingObserver2 = startingWindowController2.mRemoveStartingObserver;
                IBinder iBinder = startingWindowInfo.appToken;
                StartingWindowController.RemoveStartingObserver.WindowRecord windowRecord2 = (StartingWindowController.RemoveStartingObserver.WindowRecord) removeStartingObserver2.mWindowRecords.get(i2);
                if (windowRecord2 != null) {
                    windowRecord2.mAppTokens.remove(iBinder);
                    if (windowRecord2.mAppTokens.isEmpty()) {
                        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_REMOVE_STARTING_TRACKER_enabled[0]) {
                            ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_REMOVE_STARTING_TRACKER, -3747702897949851737L, 1, Long.valueOf(i2));
                        }
                        removeStartingObserver2.mWindowRecords.remove(i2);
                        break;
                    }
                }
                break;
        }
    }
}
