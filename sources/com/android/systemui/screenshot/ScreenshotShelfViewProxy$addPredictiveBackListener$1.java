package com.android.systemui.screenshot;

import android.view.View;
import android.window.OnBackInvokedDispatcher;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ScreenshotShelfViewProxy$addPredictiveBackListener$1 implements View.OnAttachStateChangeListener {
    public /* synthetic */ ScreenshotShelfViewProxy$addPredictiveBackListener$onBackInvokedCallback$1 $onBackInvokedCallback;
    public /* synthetic */ ScreenshotShelfViewProxy this$0;

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        Reflection.getOrCreateKotlinClass(ScreenshotShelfViewProxy$addPredictiveBackListener$1.class).getSimpleName();
        OnBackInvokedDispatcher onBackInvokedDispatcherFindOnBackInvokedDispatcher = this.this$0.view.findOnBackInvokedDispatcher();
        if (onBackInvokedDispatcherFindOnBackInvokedDispatcher != null) {
            onBackInvokedDispatcherFindOnBackInvokedDispatcher.registerOnBackInvokedCallback(0, this.$onBackInvokedCallback);
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        Reflection.getOrCreateKotlinClass(ScreenshotShelfViewProxy$addPredictiveBackListener$1.class).getSimpleName();
        OnBackInvokedDispatcher onBackInvokedDispatcherFindOnBackInvokedDispatcher = view.findOnBackInvokedDispatcher();
        if (onBackInvokedDispatcherFindOnBackInvokedDispatcher != null) {
            onBackInvokedDispatcherFindOnBackInvokedDispatcher.unregisterOnBackInvokedCallback(this.$onBackInvokedCallback);
        }
    }
}
