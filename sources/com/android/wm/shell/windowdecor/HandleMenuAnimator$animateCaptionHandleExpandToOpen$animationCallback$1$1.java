package com.android.wm.shell.windowdecor;

import com.android.wm.shell.R;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class HandleMenuAnimator$animateCaptionHandleExpandToOpen$animationCallback$1$1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ HandleMenuAnimator this$0;

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                this.this$0.appInfoPill.requireViewById(R.id.collapse_menu_button).sendAccessibilityEvent(8);
                break;
            default:
                this.this$0.appInfoPill.requireViewById(R.id.collapse_menu_button).sendAccessibilityEvent(8);
                break;
        }
    }
}
