package com.android.wm.shell.splitscreen;

import android.graphics.Insets;
import android.graphics.Rect;
import android.os.Binder;
import android.view.WindowInsets;
import android.window.DisplayAreaInfo;
import android.window.WindowContainerToken;
import android.window.WindowContainerTransaction;
import com.android.internal.protolog.ProtoLog;
import com.android.wm.shell.RootDisplayAreaOrganizer;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.common.split.SplitState;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class SplitStatusBarHider {
    public int currentSplitState = -1;
    public final WindowContainerToken displayToken;
    public boolean isLeftRightSplit;
    public boolean isSplitVisible;
    public int statusBarHeight;
    public boolean statusBarImmersiveForSplit;
    public final Binder systemBarOwner;
    public final ShellTaskOrganizer taskOrganizer;

    public SplitStatusBarHider(ShellTaskOrganizer shellTaskOrganizer, SplitState splitState, RootDisplayAreaOrganizer rootDisplayAreaOrganizer) {
        this.taskOrganizer = shellTaskOrganizer;
        SplitStatusBarHider$splitStateListener$1 splitStatusBarHider$splitStateListener$1 = new SplitStatusBarHider$splitStateListener$1();
        splitStatusBarHider$splitStateListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.systemBarOwner = new Binder();
        splitState.mListeners.add(splitStatusBarHider$splitStateListener$1);
        WindowContainerToken windowContainerToken = ((DisplayAreaInfo) rootDisplayAreaOrganizer.mDisplayAreasInfo.get(0)).token;
        if (windowContainerToken == null) {
            throw new IllegalStateException("Required value was null.");
        }
        this.displayToken = windowContainerToken;
    }

    public final void updateStatusBarBehavior(int i, boolean z, boolean z2) {
        boolean z3 = z2 && z && (i == 3 || i == 4 || i == 100);
        if (i == this.currentSplitState && z == this.isLeftRightSplit && z2 == this.isSplitVisible && z3 == this.statusBarImmersiveForSplit) {
            ProtoLog.v(ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN, "Updating status bar for split, no change in state", new Object[0]);
            return;
        }
        ShellProtoLogGroup shellProtoLogGroup = ShellProtoLogGroup.WM_SHELL_SPLIT_SCREEN;
        ProtoLog.d(shellProtoLogGroup, "Updating status bar override leftRight=%s currentSplit=%d splitVisible=%s overridden=%s", new Object[]{Boolean.valueOf(this.isLeftRightSplit), Integer.valueOf(this.currentSplitState), Boolean.valueOf(this.isSplitVisible), Boolean.valueOf(this.statusBarImmersiveForSplit)});
        this.isLeftRightSplit = z;
        this.currentSplitState = i;
        this.isSplitVisible = z2;
        if (z3 == this.statusBarImmersiveForSplit) {
            ProtoLog.d(shellProtoLogGroup, "No change in status bar override state", new Object[0]);
            return;
        }
        ProtoLog.d(shellProtoLogGroup, "Updating status bar override to %s", new Object[]{Boolean.valueOf(z3)});
        WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
        if (z3) {
            WindowContainerToken windowContainerToken = this.displayToken;
            windowContainerTransaction.addInsetsSource(windowContainerToken == null ? null : windowContainerToken, this.systemBarOwner, 0, WindowInsets.Type.captionBar(), Insets.of(0, this.statusBarHeight, 0, 0), (Rect[]) null, 4);
            WindowContainerToken windowContainerToken2 = this.displayToken;
            windowContainerTransaction.setSystemBarVisibilityOverride(windowContainerToken2 != null ? windowContainerToken2 : null, this.systemBarOwner, WindowInsets.Type.navigationBars() | WindowInsets.Type.captionBar(), WindowInsets.Type.statusBars());
        } else {
            WindowContainerToken windowContainerToken3 = this.displayToken;
            if (windowContainerToken3 == null) {
                windowContainerToken3 = null;
            }
            windowContainerTransaction.removeInsetsSource(windowContainerToken3, this.systemBarOwner, 0, WindowInsets.Type.captionBar());
            WindowContainerToken windowContainerToken4 = this.displayToken;
            windowContainerTransaction.setSystemBarVisibilityOverride(windowContainerToken4 != null ? windowContainerToken4 : null, this.systemBarOwner, 0, 0);
        }
        this.taskOrganizer.applyTransaction(windowContainerTransaction);
        this.statusBarImmersiveForSplit = z3;
    }
}
