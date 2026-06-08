package com.android.wm.shell.pip.phone;

import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class PipAccessibilityInteractionConnection$$ExternalSyntheticLambda0 implements Consumer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ PipAccessibilityInteractionConnection f$0;

    public /* synthetic */ PipAccessibilityInteractionConnection$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i = this.$r8$classId;
        PipAccessibilityInteractionConnection pipAccessibilityInteractionConnection = this.f$0;
        switch (i) {
            case 0:
                pipAccessibilityInteractionConnection.mMotionHelper.synchronizePinnedStackBounds();
                pipAccessibilityInteractionConnection.mUpdateMovementBoundCallback.run();
                break;
            default:
                pipAccessibilityInteractionConnection.mMotionHelper.synchronizePinnedStackBounds();
                pipAccessibilityInteractionConnection.mUpdateMovementBoundCallback.run();
                break;
        }
    }
}
