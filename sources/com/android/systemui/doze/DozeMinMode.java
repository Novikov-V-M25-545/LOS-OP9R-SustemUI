package com.android.systemui.doze;

import com.android.systemui.doze.DozeMachine;
import com.android.systemui.minmode.MinModeManagerImpl;
import java.io.PrintWriter;
import java.util.Optional;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DozeMinMode implements DozeMachine.Part {
    public MinModeEventListener mMinModeEventListener;
    public Optional mMinModeManager;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class MinModeEventListener {
        public boolean mRegistered;
        public /* synthetic */ DozeMinMode this$0;
    }

    static {
        boolean z = DozeService.DEBUG;
    }

    @Override // com.android.systemui.doze.DozeMachine.Part
    public final void dump(PrintWriter printWriter) {
        printWriter.println("DozeMinMode:");
        printWriter.println(" minModeState=0");
    }

    @Override // com.android.systemui.doze.DozeMachine.Part
    public final void transitionTo(DozeMachine.State state, DozeMachine.State state2) {
        MinModeEventListener minModeEventListener = this.mMinModeEventListener;
        int iOrdinal = state2.ordinal();
        if (iOrdinal == 1) {
            DozeMinMode dozeMinMode = minModeEventListener.this$0;
            if (minModeEventListener.mRegistered) {
                return;
            }
            if (dozeMinMode.mMinModeManager.isPresent()) {
                ((MinModeManagerImpl) dozeMinMode.mMinModeManager.get()).getClass();
            }
            minModeEventListener.mRegistered = true;
            return;
        }
        if (iOrdinal != 11) {
            return;
        }
        DozeMinMode dozeMinMode2 = minModeEventListener.this$0;
        if (minModeEventListener.mRegistered) {
            if (dozeMinMode2.mMinModeManager.isPresent()) {
                ((MinModeManagerImpl) dozeMinMode2.mMinModeManager.get()).getClass();
            }
            minModeEventListener.mRegistered = false;
        }
    }

    @Override // com.android.systemui.doze.DozeMachine.Part
    public final void setDozeMachine(DozeMachine dozeMachine) {
    }
}
