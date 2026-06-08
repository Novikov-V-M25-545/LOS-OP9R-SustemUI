package com.android.systemui.shared.recents.utilities;

import android.view.View;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ViewRippler {
    public AnonymousClass1 mRipple;
    public View mRoot;

    /* JADX INFO: renamed from: com.android.systemui.shared.recents.utilities.ViewRippler$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ ViewRippler this$0;

        @Override // java.lang.Runnable
        public final void run() {
            if (this.this$0.mRoot.isAttachedToWindow()) {
                this.this$0.mRoot.setPressed(true);
                this.this$0.mRoot.setPressed(false);
            }
        }
    }
}
