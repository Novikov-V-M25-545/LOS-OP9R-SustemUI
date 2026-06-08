package com.android.systemui.keyguard.ui.binder;

import android.util.Log;
import android.view.View;
import android.view.WindowManager;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class AlternateBouncerViewBinder$removeViewFromWindowManager$1$1 implements View.OnAttachStateChangeListener {
    public /* synthetic */ ConstraintLayout $it;
    public /* synthetic */ AlternateBouncerViewBinder this$0;

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        this.$it.removeOnAttachStateChangeListener(this);
        this.$it.removeOnAttachStateChangeListener(this.this$0.onAttachAddBackGestureHandler);
        Log.d("AlternateBouncerViewBinder", "Removing alternate bouncer view on attached");
        ((WindowManager) this.this$0.windowManager.get()).removeView(this.$it);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
    }
}
