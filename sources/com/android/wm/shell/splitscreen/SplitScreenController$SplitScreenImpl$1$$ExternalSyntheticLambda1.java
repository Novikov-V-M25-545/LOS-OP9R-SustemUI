package com.android.wm.shell.splitscreen;

import android.graphics.Rect;
import com.android.wm.shell.splitscreen.SplitScreen;
import com.android.wm.shell.splitscreen.SplitScreenController;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class SplitScreenController$SplitScreenImpl$1$$ExternalSyntheticLambda1 implements Runnable {
    public /* synthetic */ SplitScreenController.SplitScreenImpl.AnonymousClass1 f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ Rect f$2;
    public /* synthetic */ Rect f$3;
    public /* synthetic */ Rect f$4;

    @Override // java.lang.Runnable
    public final void run() {
        SplitScreenController.SplitScreenImpl.AnonymousClass1 anonymousClass1 = this.f$0;
        int i = this.f$1;
        ((SplitScreen.SplitScreenListener) anonymousClass1.this$1.mExecutors.keyAt(i)).onSplitBoundsChanged(this.f$2, this.f$3, this.f$4);
    }
}
