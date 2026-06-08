package com.android.systemui.animation.back;

import android.view.View;
import android.window.OnBackInvokedDispatcher;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class OnBackAnimationCallbackExtensionKt$registerOnBackInvokedCallbackOnViewAttached$1 implements View.OnAttachStateChangeListener {
    public /* synthetic */ OnBackAnimationCallbackExtensionKt$onBackAnimationCallbackFrom$4 $onBackAnimationCallback;
    public /* synthetic */ OnBackInvokedDispatcher $onBackInvokedDispatcher;
    public /* synthetic */ View $this_registerOnBackInvokedCallbackOnViewAttached;

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        this.$onBackInvokedDispatcher.registerOnBackInvokedCallback(0, this.$onBackAnimationCallback);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        this.$this_registerOnBackInvokedCallbackOnViewAttached.removeOnAttachStateChangeListener(this);
        this.$onBackInvokedDispatcher.unregisterOnBackInvokedCallback(this.$onBackAnimationCallback);
    }
}
