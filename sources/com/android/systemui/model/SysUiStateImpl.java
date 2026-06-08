package com.android.systemui.model;

import com.android.systemui.dump.DumpManager;
import com.android.systemui.shade.shared.flag.ShadeWindowGoesAround;
import com.android.systemui.shared.system.QuickStepContract;
import dalvik.annotation.optimization.NeverCompile;
import java.io.PrintWriter;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public class SysUiStateImpl implements SysUiState {
    public long _flags;
    public final int displayId;
    public final DumpManager dumpManager;
    public final StateChange stateChange = new StateChange();
    public final SysUIStateDispatcher stateDispatcher;

    public SysUiStateImpl(int i, SceneContainerPluginImpl sceneContainerPluginImpl, DumpManager dumpManager, SysUIStateDispatcher sysUIStateDispatcher) {
        this.displayId = i;
        this.dumpManager = dumpManager;
        this.stateDispatcher = sysUIStateDispatcher;
    }

    @Override // com.android.systemui.model.SysUiState
    public void commitUpdate() {
        long flags = getFlags();
        StateChange stateChange = this.stateChange;
        long j = (flags | stateChange.flagsToSet) & (~stateChange.flagsToClear);
        if (j != getFlags()) {
            this._flags = j;
            this.stateDispatcher.dispatchSysUIStateChange(getDisplayId(), j);
        }
        stateChange.flagsToSet = 0L;
        stateChange.flagsToClear = 0L;
    }

    @Override // com.android.systemui.model.SysUiState
    public void destroy() {
        this.dumpManager.unregisterDumpable("SysUiStateImpl-ForDisplay=" + getDisplayId());
    }

    @Override // com.android.systemui.Dumpable
    @NeverCompile
    public final void dump(PrintWriter printWriter, String[] strArr) {
        printWriter.println("SysUiState state:");
        printWriter.print("  mSysUiStateFlags=");
        printWriter.println(getFlags());
        printWriter.println("    " + QuickStepContract.getSystemUiStateString(getFlags()));
        printWriter.print("    backGestureDisabled=");
        boolean z = false;
        printWriter.println(QuickStepContract.isBackGestureDisabled(getFlags(), false));
        printWriter.print("    assistantGestureDisabled=");
        long flags = getFlags();
        if ((131072 & flags) != 0) {
            flags &= -3;
        }
        if ((3083 & flags) != 0 || ((4 & flags) != 0 && (flags & 64) == 0)) {
            z = true;
        }
        printWriter.println(z);
        printWriter.print("    pendingStateChanges=");
        printWriter.println(this.stateChange.toString());
    }

    @Override // com.android.systemui.model.SysUiState
    public int getDisplayId() {
        return this.displayId;
    }

    @Override // com.android.systemui.model.SysUiState
    public long getFlags() {
        return this._flags;
    }

    @Override // com.android.systemui.model.SysUiState
    public SysUiState setFlag(long j, boolean z) {
        if (ShadeWindowGoesAround.FLAG.isTrue() && Long.bitCount(j) > 1) {
            throw new IllegalStateException("Flags should be a single bit.");
        }
        this.stateChange.setFlag(j, z);
        return this;
    }

    public void start() {
        this.dumpManager.registerNormalDumpable("SysUiStateImpl-ForDisplay=" + getDisplayId(), this);
    }
}
