package com.android.systemui.screenshot;

import android.net.Uri;
import android.os.UserManager;
import android.util.Log;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import com.android.internal.logging.UiEventLogger;
import com.android.systemui.screenshot.ImageExporter;
import com.android.systemui.screenshot.ScreenshotNotificationsController;
import com.android.systemui.screenshot.TakeScreenshotService;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.util.UUID;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class HeadlessScreenshotHandler implements ScreenshotHandler {
    public ImageExporter imageExporter;
    public Executor mainExecutor;
    public ScreenshotNotificationsController.Factory notificationsControllerFactory;
    public UiEventLogger uiEventLogger;
    public UserManager userManager;

    /* JADX INFO: renamed from: com.android.systemui.screenshot.HeadlessScreenshotHandler$handleScreenshot$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ TakeScreenshotExecutorImpl$sam$java_util_function_Consumer$0 $finisher;
        public /* synthetic */ CallbackToFutureAdapter.SafeFuture $future;
        public /* synthetic */ TakeScreenshotService.RequestCallback $requestCallback;
        public /* synthetic */ ScreenshotData $screenshot;
        public /* synthetic */ HeadlessScreenshotHandler this$0;

        @Override // java.lang.Runnable
        public final void run() {
            try {
                ImageExporter.Result result = (ImageExporter.Result) this.$future.delegate.get();
                Log.d("HeadlessScreenshotHandler", "Saved screenshot: " + result);
                HeadlessScreenshotHandler.access$logScreenshotResultStatus(this.this$0, result.uri, this.$screenshot);
                this.$finisher.accept(result.uri);
                this.$requestCallback.onFinish();
            } catch (Exception e) {
                Log.d("HeadlessScreenshotHandler", "Failed to store screenshot", e);
                this.$finisher.accept(null);
                this.$requestCallback.reportError();
            }
        }
    }

    public static final void access$logScreenshotResultStatus(HeadlessScreenshotHandler headlessScreenshotHandler, Uri uri, ScreenshotData screenshotData) {
        if (uri == null) {
            headlessScreenshotHandler.uiEventLogger.log(ScreenshotEvent.SCREENSHOT_NOT_SAVED, 0, screenshotData.getPackageNameString());
            headlessScreenshotHandler.notificationsControllerFactory.create(screenshotData.displayId).notifyScreenshotError(R.string.screenshot_failed_to_save_text);
        } else {
            headlessScreenshotHandler.uiEventLogger.log(ScreenshotEvent.SCREENSHOT_SAVED, 0, screenshotData.getPackageNameString());
            if (headlessScreenshotHandler.userManager.isManagedProfile(screenshotData.userHandle.getIdentifier())) {
                headlessScreenshotHandler.uiEventLogger.log(ScreenshotEvent.SCREENSHOT_SAVED_TO_WORK_PROFILE, 0, screenshotData.getPackageNameString());
            }
        }
    }

    @Override // com.android.systemui.screenshot.ScreenshotHandler
    public final void handleScreenshot(ScreenshotData screenshotData, TakeScreenshotExecutorImpl$sam$java_util_function_Consumer$0 takeScreenshotExecutorImpl$sam$java_util_function_Consumer$0, TakeScreenshotService.RequestCallback requestCallback) {
        if (screenshotData.bitmap == null) {
            Log.e("HeadlessScreenshotHandler", "handleScreenshot: Screenshot bitmap was null");
            this.notificationsControllerFactory.create(screenshotData.displayId).notifyScreenshotError(R.string.screenshot_failed_to_capture_text);
            requestCallback.reportError();
            return;
        }
        CallbackToFutureAdapter.SafeFuture safeFutureExport = this.imageExporter.export(Executors.newSingleThreadExecutor(), UUID.randomUUID(), screenshotData.bitmap, screenshotData.userHandle, screenshotData.displayId, null);
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$future = safeFutureExport;
        anonymousClass1.this$0 = this;
        anonymousClass1.$screenshot = screenshotData;
        anonymousClass1.$finisher = takeScreenshotExecutorImpl$sam$java_util_function_Consumer$0;
        anonymousClass1.$requestCallback = requestCallback;
        VarHandle.storeStoreFence();
        safeFutureExport.delegate.addListener(anonymousClass1, this.mainExecutor);
    }
}
