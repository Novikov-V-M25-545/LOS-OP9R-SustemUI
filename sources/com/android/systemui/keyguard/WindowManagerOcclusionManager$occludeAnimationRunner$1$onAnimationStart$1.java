package com.android.systemui.keyguard;

import android.view.IRemoteAnimationFinishedCallback;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class WindowManagerOcclusionManager$occludeAnimationRunner$1$onAnimationStart$1 extends IRemoteAnimationFinishedCallback.Stub {
    public final /* synthetic */ IRemoteAnimationFinishedCallback $finishedCallback;
    public final /* synthetic */ int $r8$classId;
    public final /* synthetic */ WindowManagerOcclusionManager this$0;

    public /* synthetic */ WindowManagerOcclusionManager$occludeAnimationRunner$1$onAnimationStart$1(IRemoteAnimationFinishedCallback iRemoteAnimationFinishedCallback, WindowManagerOcclusionManager windowManagerOcclusionManager, int i) {
        this.$r8$classId = i;
        this.$finishedCallback = iRemoteAnimationFinishedCallback;
        this.this$0 = windowManagerOcclusionManager;
    }

    public final void onAnimationFinished() {
        switch (this.$r8$classId) {
            case 0:
                IRemoteAnimationFinishedCallback iRemoteAnimationFinishedCallback = this.$finishedCallback;
                if (iRemoteAnimationFinishedCallback != null) {
                    iRemoteAnimationFinishedCallback.onAnimationFinished();
                }
                this.this$0.occludeAnimationFinishedCallback = null;
                break;
            default:
                IRemoteAnimationFinishedCallback iRemoteAnimationFinishedCallback2 = this.$finishedCallback;
                if (iRemoteAnimationFinishedCallback2 != null) {
                    iRemoteAnimationFinishedCallback2.onAnimationFinished();
                }
                this.this$0.unoccludeAnimationFinishedCallback = null;
                break;
        }
    }
}
