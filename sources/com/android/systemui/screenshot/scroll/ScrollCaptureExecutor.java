package com.android.systemui.screenshot.scroll;

import android.view.ScrollCaptureResponse;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ScrollCaptureExecutor {
    public boolean isLowRamDevice;
    public CallbackToFutureAdapter.SafeFuture lastScrollCaptureRequest;
    public ScrollCaptureResponse lastScrollCaptureResponse;
    public CallbackToFutureAdapter.SafeFuture longScreenshotFuture;
    public LongScreenshotData longScreenshotHolder;
    public Executor mainExecutor;
    public ScrollCaptureClient scrollCaptureClient;
    public ScrollCaptureController scrollCaptureController;
}
