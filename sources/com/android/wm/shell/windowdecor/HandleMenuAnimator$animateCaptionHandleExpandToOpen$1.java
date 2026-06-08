package com.android.wm.shell.windowdecor;

import android.view.View;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class HandleMenuAnimator$animateCaptionHandleExpandToOpen$1 implements View.OnAttachStateChangeListener {
    public /* synthetic */ Function0 $animationCallback;
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ HandleMenuAnimator this$0;

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        switch (this.$r8$classId) {
            case 0:
                this.this$0.runAnimations((HandleMenuAnimator$$ExternalSyntheticLambda0) this.$animationCallback);
                this.this$0.handleMenu.removeOnAttachStateChangeListener(this);
                break;
            default:
                this.this$0.runAnimations((HandleMenuAnimator$$ExternalSyntheticLambda0) this.$animationCallback);
                this.this$0.handleMenu.removeOnAttachStateChangeListener(this);
                break;
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        int i = this.$r8$classId;
    }

    private final void onViewDetachedFromWindow$com$android$wm$shell$windowdecor$HandleMenuAnimator$animateCaptionHandleExpandToOpen$1(View view) {
    }

    private final void onViewDetachedFromWindow$com$android$wm$shell$windowdecor$HandleMenuAnimator$animateCaptionHeaderExpandToOpen$1(View view) {
    }
}
