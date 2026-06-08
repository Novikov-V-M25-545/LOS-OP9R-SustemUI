package com.android.app.viewcapture;

import android.view.View;
import com.android.app.viewcapture.ViewCapture;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ViewCapture$$ExternalSyntheticLambda4 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ViewCapture.WindowListener f$0;

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        ViewCapture.WindowListener windowListener = this.f$0;
        switch (i) {
            case 0:
                View view = windowListener.mRoot;
                if (view != null) {
                    view.getViewTreeObserver().removeOnDrawListener(windowListener);
                    windowListener.mRoot = null;
                }
                break;
            case 1:
                if (!windowListener.mRoot.isAttachedToWindow()) {
                    View view2 = windowListener.mRoot;
                    ViewCapture.WindowListener.AnonymousClass1 anonymousClass1 = new ViewCapture.WindowListener.AnonymousClass1();
                    anonymousClass1.this$1 = windowListener;
                    VarHandle.storeStoreFence();
                    view2.addOnAttachStateChangeListener(anonymousClass1);
                } else {
                    View view3 = windowListener.mRoot;
                    if (view3 != null) {
                        view3.getViewTreeObserver().removeOnDrawListener(windowListener);
                        windowListener.mRoot.getViewTreeObserver().addOnDrawListener(windowListener);
                    }
                }
                break;
            default:
                View view4 = windowListener.mRoot;
                if (view4 != null) {
                    view4.getViewTreeObserver().removeOnDrawListener(windowListener);
                }
                break;
        }
    }
}
