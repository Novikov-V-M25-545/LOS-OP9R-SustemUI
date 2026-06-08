package com.android.wm.shell.pip.phone;

import android.window.WindowContainerTransaction;
import com.android.wm.shell.common.DisplayLayout;
import com.android.wm.shell.common.pip.PipBoundsState;
import com.android.wm.shell.common.pip.PipDisplayLayoutState;
import com.android.wm.shell.pip.PipTransitionState;
import com.android.wm.shell.pip.phone.PipController;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class PipController$$ExternalSyntheticLambda10 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ PipController$$ExternalSyntheticLambda10(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                PipController pipController = (PipController) this.f$0;
                DisplayLayout displayLayout = (DisplayLayout) this.f$1;
                PipDisplayLayoutState pipDisplayLayoutState = pipController.mPipDisplayLayoutState;
                boolean z = pipDisplayLayoutState.getDisplayLayout().mRotation != displayLayout.mRotation;
                pipDisplayLayoutState.mDisplayLayout.set(displayLayout);
                WindowContainerTransaction windowContainerTransaction = z ? new WindowContainerTransaction() : null;
                pipController.updateMovementBounds(null, z, false, false, windowContainerTransaction);
                if (windowContainerTransaction != null) {
                    pipController.mPipTaskOrganizer.applyFinishBoundsResize(windowContainerTransaction, 1, false);
                }
                break;
            case 1:
                PipController.PipImpl pipImpl = (PipController.PipImpl) this.f$0;
                Consumer consumer = (Consumer) this.f$1;
                PipController pipController2 = pipImpl.this$0;
                if (consumer != null) {
                    pipController2.mOnIsInPipStateChangedListeners.add(consumer);
                    consumer.accept(Boolean.valueOf(PipTransitionState.isInPip(pipController2.mPipTransitionState.mState)));
                }
                break;
            case 2:
                PipController.PipImpl pipImpl2 = (PipController.PipImpl) this.f$0;
                Consumer consumer2 = (Consumer) this.f$1;
                PipBoundsState pipBoundsState = pipImpl2.this$0.mPipBoundsState;
                if (consumer2 == null) {
                    pipBoundsState.getClass();
                } else {
                    pipBoundsState.mOnPipExclusionBoundsChangeCallbacks.remove(consumer2);
                }
                break;
            case 3:
                PipController.PipImpl pipImpl3 = (PipController.PipImpl) this.f$0;
                Consumer consumer3 = (Consumer) this.f$1;
                PipBoundsState pipBoundsState2 = pipImpl3.this$0.mPipBoundsState;
                if (consumer3 == null) {
                    pipBoundsState2.getClass();
                } else {
                    pipBoundsState2.mOnPipExclusionBoundsChangeCallbacks.add(consumer3);
                    consumer3.accept(pipBoundsState2.getBounds());
                }
                break;
            default:
                PipController.PipImpl pipImpl4 = (PipController.PipImpl) this.f$0;
                Consumer consumer4 = (Consumer) this.f$1;
                PipController pipController3 = pipImpl4.this$0;
                if (consumer4 == null) {
                    pipController3.getClass();
                } else {
                    pipController3.mOnIsInPipStateChangedListeners.remove(consumer4);
                }
                break;
        }
    }
}
