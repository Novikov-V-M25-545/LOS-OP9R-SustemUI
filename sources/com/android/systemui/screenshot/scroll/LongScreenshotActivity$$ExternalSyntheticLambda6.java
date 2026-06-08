package com.android.systemui.screenshot.scroll;

import android.content.ContentProvider;
import android.net.Uri;
import android.os.Process;
import android.util.Log;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import com.android.systemui.screenshot.ActionIntentCreator;
import com.android.systemui.screenshot.ImageExporter;
import com.android.systemui.screenshot.scroll.LongScreenshotActivity;
import java.lang.invoke.VarHandle;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class LongScreenshotActivity$$ExternalSyntheticLambda6 implements Runnable {
    public /* synthetic */ LongScreenshotActivity f$0;
    public /* synthetic */ LongScreenshotActivity.PendingAction f$1;
    public /* synthetic */ CallbackToFutureAdapter.SafeFuture f$2;

    @Override // java.lang.Runnable
    public final void run() {
        LongScreenshotActivity longScreenshotActivity = this.f$0;
        LongScreenshotActivity.PendingAction pendingAction = this.f$1;
        CallbackToFutureAdapter.SafeFuture safeFuture = this.f$2;
        ActionIntentCreator actionIntentCreator = longScreenshotActivity.mActionIntentCreator;
        int i = 1;
        longScreenshotActivity.setButtonsEnabled(true);
        try {
            Uri uriWithoutUserId = ContentProvider.getUriWithoutUserId(((ImageExporter.Result) safeFuture.delegate.get()).uri);
            Log.e("Screenshot", pendingAction + " uri=" + uriWithoutUserId);
            int iOrdinal = pendingAction.ordinal();
            if (iOrdinal == 0) {
                actionIntentCreator.getClass();
                longScreenshotActivity.mActionExecutor.launchIntentAsync(ActionIntentCreator.createShare(uriWithoutUserId, null, null), longScreenshotActivity.mScreenshotUserHandle);
                return;
            }
            if (iOrdinal != 1) {
                if (iOrdinal != 2) {
                    return;
                }
                longScreenshotActivity.finishAndRemoveTask();
            } else {
                if (longScreenshotActivity.mScreenshotUserHandle != Process.myUserHandle()) {
                    LongScreenshotActivity$$ExternalSyntheticLambda8 longScreenshotActivity$$ExternalSyntheticLambda8 = new LongScreenshotActivity$$ExternalSyntheticLambda8(0);
                    longScreenshotActivity$$ExternalSyntheticLambda8.f$0 = longScreenshotActivity;
                    VarHandle.storeStoreFence();
                    actionIntentCreator.createEdit(uriWithoutUserId, longScreenshotActivity$$ExternalSyntheticLambda8);
                    return;
                }
                LongScreenshotActivity$$ExternalSyntheticLambda8 longScreenshotActivity$$ExternalSyntheticLambda82 = new LongScreenshotActivity$$ExternalSyntheticLambda8(i);
                longScreenshotActivity$$ExternalSyntheticLambda82.f$0 = longScreenshotActivity;
                VarHandle.storeStoreFence();
                actionIntentCreator.createEdit(uriWithoutUserId, longScreenshotActivity$$ExternalSyntheticLambda82);
            }
        } catch (InterruptedException | CancellationException | ExecutionException e) {
            Log.e("Screenshot", "failed to export", e);
        }
    }
}
