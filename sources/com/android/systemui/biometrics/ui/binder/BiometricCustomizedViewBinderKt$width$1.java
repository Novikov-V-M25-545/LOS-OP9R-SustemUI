package com.android.systemui.biometrics.ui.binder;

import android.view.View;
import android.view.ViewTreeObserver;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class BiometricCustomizedViewBinderKt$width$1 implements ViewTreeObserver.OnGlobalLayoutListener {
    public /* synthetic */ BiometricCustomizedViewBinder$bind$1$$ExternalSyntheticLambda0 $function;
    public /* synthetic */ View $this_width;

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        if (this.$this_width.getMeasuredWidth() > 0) {
            this.$this_width.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        }
        this.$function.invoke(Integer.valueOf(this.$this_width.getMeasuredWidth()));
    }
}
