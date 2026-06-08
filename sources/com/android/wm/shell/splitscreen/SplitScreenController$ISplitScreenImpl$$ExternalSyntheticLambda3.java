package com.android.wm.shell.splitscreen;

import com.android.wm.shell.splitscreen.SplitScreenController;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class SplitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda3 implements Consumer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ SplitScreenController.ISplitScreenImpl f$0;

    public /* synthetic */ SplitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda3(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i = this.$r8$classId;
        SplitScreenController.ISplitScreenImpl iSplitScreenImpl = this.f$0;
        SplitScreenController splitScreenController = (SplitScreenController) obj;
        switch (i) {
            case 0:
                SplitScreenController.ISplitScreenImpl.AnonymousClass1 anonymousClass1 = iSplitScreenImpl.mSplitScreenListener;
                StageCoordinator stageCoordinator = splitScreenController.mStageCoordinator;
                if (!stageCoordinator.mListeners.contains(anonymousClass1)) {
                    stageCoordinator.mListeners.add(anonymousClass1);
                    stageCoordinator.sendStatusToListener(anonymousClass1);
                    break;
                }
                break;
            case 1:
                splitScreenController.mStageCoordinator.mListeners.remove(iSplitScreenImpl.mSplitScreenListener);
                break;
            case 2:
                splitScreenController.mStageCoordinator.mSelectListeners.add(iSplitScreenImpl.mSplitSelectListener);
                break;
            case 3:
                splitScreenController.mStageCoordinator.mSelectListeners.remove(iSplitScreenImpl.mSplitSelectListener);
                break;
            case 4:
                iSplitScreenImpl.mListener.unregister();
                break;
            default:
                iSplitScreenImpl.mSelectListener.unregister();
                break;
        }
    }
}
