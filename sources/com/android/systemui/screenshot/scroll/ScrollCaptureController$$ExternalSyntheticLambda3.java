package com.android.systemui.screenshot.scroll;

import android.view.ScrollCaptureResponse;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import androidx.concurrent.futures.ResolvableFuture;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ScrollCaptureController$$ExternalSyntheticLambda3 implements CallbackToFutureAdapter.Resolver {
    public /* synthetic */ ScrollCaptureController f$0;
    public /* synthetic */ ScrollCaptureResponse f$1;

    @Override // androidx.concurrent.futures.CallbackToFutureAdapter.Resolver
    public final Object attachCompleter(CallbackToFutureAdapter.Completer completer) {
        ScrollCaptureController scrollCaptureController = this.f$0;
        ScrollCaptureResponse scrollCaptureResponse = this.f$1;
        scrollCaptureController.mCaptureCompleter = completer;
        scrollCaptureController.mWindowOwner = scrollCaptureResponse.getPackageName();
        CallbackToFutureAdapter.Completer completer2 = scrollCaptureController.mCaptureCompleter;
        ScrollCaptureController$$ExternalSyntheticLambda0 scrollCaptureController$$ExternalSyntheticLambda0 = new ScrollCaptureController$$ExternalSyntheticLambda0(3);
        scrollCaptureController$$ExternalSyntheticLambda0.f$0 = scrollCaptureController;
        VarHandle.storeStoreFence();
        Executor executor = scrollCaptureController.mBgExecutor;
        ResolvableFuture resolvableFuture = completer2.cancellationFuture;
        if (resolvableFuture != null) {
            resolvableFuture.addListener(scrollCaptureController$$ExternalSyntheticLambda0, executor);
        }
        Executor executor2 = scrollCaptureController.mBgExecutor;
        ScrollCaptureController$$ExternalSyntheticLambda5 scrollCaptureController$$ExternalSyntheticLambda5 = new ScrollCaptureController$$ExternalSyntheticLambda5();
        scrollCaptureController$$ExternalSyntheticLambda5.f$0 = scrollCaptureController;
        scrollCaptureController$$ExternalSyntheticLambda5.f$1 = scrollCaptureResponse;
        VarHandle.storeStoreFence();
        executor2.execute(scrollCaptureController$$ExternalSyntheticLambda5);
        return "<batch scroll capture>";
    }
}
