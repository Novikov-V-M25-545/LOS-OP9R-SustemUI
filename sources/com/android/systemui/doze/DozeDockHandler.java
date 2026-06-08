package com.android.systemui.doze;

import com.android.systemui.dock.DockManager;
import com.android.systemui.doze.DozeMachine;
import java.io.PrintWriter;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DozeDockHandler implements DozeMachine.Part {
    public DockEventListener mDockEventListener;
    public DockManager mDockManager;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class DockEventListener implements DockManager.DockEventListener {
        public boolean mRegistered;
        public /* synthetic */ DozeDockHandler this$0;
    }

    static {
        boolean z = DozeService.DEBUG;
    }

    @Override // com.android.systemui.doze.DozeMachine.Part
    public final void dump(PrintWriter printWriter) {
        printWriter.println("DozeDockHandler:");
        printWriter.println(" dockState=0");
    }

    @Override // com.android.systemui.doze.DozeMachine.Part
    public final void transitionTo(DozeMachine.State state, DozeMachine.State state2) {
        DockEventListener dockEventListener = this.mDockEventListener;
        int iOrdinal = state2.ordinal();
        if (iOrdinal == 1) {
            if (dockEventListener.mRegistered) {
                return;
            }
            dockEventListener.mRegistered = true;
        } else if (iOrdinal == 11 && dockEventListener.mRegistered) {
            dockEventListener.mRegistered = false;
        }
    }

    @Override // com.android.systemui.doze.DozeMachine.Part
    public final void setDozeMachine(DozeMachine dozeMachine) {
    }
}
