package com.android.systemui.screenshot;

import android.window.OnBackInvokedCallback;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ScreenshotShelfViewProxy$addPredictiveBackListener$onBackInvokedCallback$1 implements OnBackInvokedCallback {
    public /* synthetic */ ScreenshotShelfViewProxy$$ExternalSyntheticLambda2 $onDismissRequested;
    public /* synthetic */ ScreenshotShelfViewProxy this$0;

    @Override // android.window.OnBackInvokedCallback
    public final void onBackInvoked() {
        Reflection.getOrCreateKotlinClass(ScreenshotShelfViewProxy.class).getSimpleName();
        this.$onDismissRequested.invoke(ScreenshotEvent.SCREENSHOT_DISMISSED_OTHER);
    }
}
