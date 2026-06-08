package com.android.wm.shell.pip.phone;

import com.android.wm.shell.pip.phone.PipController;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class PipController$4$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ PipController$4$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                PipController pipController = ((PipController.AnonymousClass4) obj).this$0;
                pipController.onDisplayChangedUncheck(pipController.mDisplayController.getDisplayLayout(pipController.mPipDisplayLayoutState.mDisplayId), false);
                break;
            default:
                PipTouchHandler pipTouchHandler = ((PipController.PipImpl) obj).this$0.mTouchHandler;
                if (!pipTouchHandler.mTouchState.mIsUserInteracting) {
                    pipTouchHandler.mMenuController.showMenuInternal$1(1, pipTouchHandler.mPipBoundsState.getBounds(), false, pipTouchHandler.willResizeMenu(), false);
                }
                break;
        }
    }
}
