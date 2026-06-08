package com.android.systemui.screenshot;

import android.animation.Animator;
import android.content.res.Configuration;
import android.os.UserHandle;
import android.view.ViewRootImpl;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.UUID;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ScreenshotController$enqueueScrollCaptureRequest$1 implements Runnable {
    public /* synthetic */ UserHandle $owner;
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ UUID $requestId;
    public /* synthetic */ ScreenshotController this$0;

    /* JADX INFO: renamed from: com.android.systemui.screenshot.ScreenshotController$enqueueScrollCaptureRequest$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements ViewRootImpl.ActivityConfigCallback {
        public /* synthetic */ UserHandle $owner;
        public /* synthetic */ UUID $requestId;
        public /* synthetic */ ScreenshotController this$0;

        public final void onConfigurationChanged(Configuration configuration, int i) {
            ScreenshotController screenshotController = this.this$0;
            if (screenshotController.configChanges.applyNewConfig(screenshotController.context.getResources())) {
                Iterator it = this.this$0.actionsController.actionProviders.values().iterator();
                while (it.hasNext()) {
                    ((DefaultScreenshotActionsProvider) it.next()).onScrollClick = null;
                }
                ScreenshotController screenshotController2 = this.this$0;
                TimeoutHandler timeoutHandler = screenshotController2.screenshotHandler;
                UUID uuid = this.$requestId;
                UserHandle userHandle = this.$owner;
                ScreenshotController$enqueueScrollCaptureRequest$1 screenshotController$enqueueScrollCaptureRequest$1 = new ScreenshotController$enqueueScrollCaptureRequest$1(1);
                screenshotController$enqueueScrollCaptureRequest$1.this$0 = screenshotController2;
                screenshotController$enqueueScrollCaptureRequest$1.$requestId = uuid;
                screenshotController$enqueueScrollCaptureRequest$1.$owner = userHandle;
                VarHandle.storeStoreFence();
                timeoutHandler.postDelayed(screenshotController$enqueueScrollCaptureRequest$1, 150L);
                ScreenshotController screenshotController3 = this.this$0;
                ScreenshotShelfViewProxy screenshotShelfViewProxy = screenshotController3.viewProxy;
                screenshotShelfViewProxy.view.updateInsets(screenshotController3.window.windowManager.getCurrentWindowMetrics().getWindowInsets());
                Animator animator = this.this$0.screenshotAnimation;
                if (animator == null || !animator.isRunning()) {
                    return;
                }
                animator.end();
            }
        }
    }

    public /* synthetic */ ScreenshotController$enqueueScrollCaptureRequest$1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                ScreenshotController.access$requestScrollCapture(this.this$0, this.$requestId, this.$owner);
                ScreenshotController screenshotController = this.this$0;
                ScreenshotWindow screenshotWindow = screenshotController.window;
                UUID uuid = this.$requestId;
                UserHandle userHandle = this.$owner;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1();
                anonymousClass1.this$0 = screenshotController;
                anonymousClass1.$requestId = uuid;
                anonymousClass1.$owner = userHandle;
                VarHandle.storeStoreFence();
                screenshotWindow.window.peekDecorView().getViewRootImpl().setActivityConfigCallback(anonymousClass1);
                break;
            default:
                ScreenshotController.access$requestScrollCapture(this.this$0, this.$requestId, this.$owner);
                break;
        }
    }
}
