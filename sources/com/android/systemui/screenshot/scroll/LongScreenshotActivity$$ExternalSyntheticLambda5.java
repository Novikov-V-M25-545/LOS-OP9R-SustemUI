package com.android.systemui.screenshot.scroll;

import android.util.Log;
import java.io.File;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class LongScreenshotActivity$$ExternalSyntheticLambda5 implements Runnable {
    public /* synthetic */ LongScreenshotActivity f$0;

    @Override // java.lang.Runnable
    public final void run() {
        LongScreenshotActivity longScreenshotActivity = this.f$0;
        int i = LongScreenshotActivity.$r8$clinit;
        try {
            longScreenshotActivity.mSavedImagePath = (File) longScreenshotActivity.mCacheSaveFuture.delegate.get();
        } catch (InterruptedException | CancellationException | ExecutionException e) {
            Log.e("Screenshot", "Error saving temp image file", e);
            longScreenshotActivity.finishAndRemoveTask();
        }
    }
}
