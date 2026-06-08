package com.android.wm.shell.back;

import java.io.PrintWriter;
import java.util.function.BiConsumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class BackAnimationController$$ExternalSyntheticLambda6 implements BiConsumer {
    public /* synthetic */ BackAnimationController f$0;

    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) {
        BackAnimationController backAnimationController = this.f$0;
        PrintWriter printWriter = (PrintWriter) obj;
        String str = (String) obj2;
        printWriter.println(str + "BackAnimationController state:");
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append("  mBackGestureStarted=");
        StringBuilder sbM = BackAnimationController$$ExternalSyntheticOutline0.m(BackAnimationController$$ExternalSyntheticOutline0.m(BackAnimationController$$ExternalSyntheticOutline0.m(BackAnimationController$$ExternalSyntheticOutline0.m(sb, backAnimationController.mBackGestureStarted, printWriter, str, "  mPostCommitAnimationInProgress="), backAnimationController.mPostCommitAnimationInProgress, printWriter, str, "  mShouldStartOnNextMoveEvent="), backAnimationController.mShouldStartOnNextMoveEvent, printWriter, str, "  mPointerPilfered="), backAnimationController.mThresholdCrossed, printWriter, str, "  mRequirePointerPilfer=");
        sbM.append(backAnimationController.mRequirePointerPilfer);
        printWriter.println(sbM.toString());
        printWriter.println(str + "  mCurrentTracker state:");
        backAnimationController.mCurrentTracker.dump(printWriter, str + "    ");
        printWriter.println(str + "  mQueuedTracker state:");
        backAnimationController.mQueuedTracker.dump(printWriter, str + "    ");
    }
}
