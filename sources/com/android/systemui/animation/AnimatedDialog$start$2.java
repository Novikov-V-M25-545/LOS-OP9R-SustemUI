package com.android.systemui.animation;

import android.view.View;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class AnimatedDialog$start$2 implements View.OnLayoutChangeListener {
    public /* synthetic */ Object $dialogContentWithBackground;
    public /* synthetic */ AnimatedDialog this$0;

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        ((View) this.$dialogContentWithBackground).removeOnLayoutChangeListener(this);
        AnimatedDialog animatedDialog = this.this$0;
        animatedDialog.isOriginalDialogViewLaidOut = true;
        animatedDialog.maybeStartLaunchAnimation();
    }
}
