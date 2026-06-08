package com.android.systemui.screenshot;

import android.os.Handler;
import android.os.Message;
import android.os.Messenger;
import android.util.Log;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.internal.util.ScreenshotRequest;
import com.android.systemui.screenshot.TakeScreenshotService;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class TakeScreenshotService$$ExternalSyntheticLambda0 implements Handler.Callback {
    public /* synthetic */ TakeScreenshotService f$0;

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        TakeScreenshotService takeScreenshotService = this.f$0;
        int i = TakeScreenshotService.$r8$clinit;
        Messenger messenger = message.replyTo;
        TakeScreenshotService$$ExternalSyntheticLambda1 takeScreenshotService$$ExternalSyntheticLambda1 = new TakeScreenshotService$$ExternalSyntheticLambda1();
        takeScreenshotService$$ExternalSyntheticLambda1.f$0 = messenger;
        VarHandle.storeStoreFence();
        TakeScreenshotService.RequestCallbackImpl requestCallbackImpl = new TakeScreenshotService.RequestCallbackImpl();
        requestCallbackImpl.mReplyTo = messenger;
        VarHandle.storeStoreFence();
        ScreenshotRequest screenshotRequest = (ScreenshotRequest) message.obj;
        if (!takeScreenshotService.mUserManager.isUserUnlocked()) {
            Log.w("Screenshot", "Skipping screenshot because storage is locked!");
            takeScreenshotService.logFailedRequest(screenshotRequest);
            takeScreenshotService.mNotificationsController.notifyScreenshotError(R.string.screenshot_failed_to_save_user_locked_text);
            requestCallbackImpl.reportError();
            return true;
        }
        if (!takeScreenshotService.mDevicePolicyManager.getScreenCaptureDisabled(null, -1)) {
            Log.d("Screenshot", "Processing screenshot data");
            TakeScreenshotExecutorImpl takeScreenshotExecutorImpl = (TakeScreenshotExecutorImpl) takeScreenshotService.mTakeScreenshotExecutor;
            CoroutineTracingKt.launchTraced$default(takeScreenshotExecutorImpl.mainScope, null, null, null, new TakeScreenshotExecutorImpl$executeScreenshotsAsync$1(takeScreenshotExecutorImpl, screenshotRequest, requestCallbackImpl, takeScreenshotService$$ExternalSyntheticLambda1, null), 7);
            return true;
        }
        Executor executor = takeScreenshotService.mBgExecutor;
        TakeScreenshotService$$ExternalSyntheticLambda2 takeScreenshotService$$ExternalSyntheticLambda2 = new TakeScreenshotService$$ExternalSyntheticLambda2();
        takeScreenshotService$$ExternalSyntheticLambda2.f$0 = takeScreenshotService;
        takeScreenshotService$$ExternalSyntheticLambda2.f$1 = screenshotRequest;
        takeScreenshotService$$ExternalSyntheticLambda2.f$2 = requestCallbackImpl;
        VarHandle.storeStoreFence();
        executor.execute(takeScreenshotService$$ExternalSyntheticLambda2);
        return true;
    }
}
