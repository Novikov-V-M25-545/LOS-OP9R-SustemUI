package com.android.app.viewcapture;

import android.media.permission.SafeCloseable;
import android.view.View;
import com.android.app.viewcapture.ViewCapture;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ViewCapture$$ExternalSyntheticLambda8 implements SafeCloseable {
    public /* synthetic */ ViewCapture f$0;
    public /* synthetic */ ViewCapture.WindowListener f$1;

    public final void close() {
        ViewCapture viewCapture = this.f$0;
        ViewCapture.WindowListener windowListener = this.f$1;
        viewCapture.getClass();
        View view = windowListener.mRoot;
        if (view != null && view.getContext() != null) {
            windowListener.mRoot.getContext().unregisterComponentCallbacks(windowListener);
        }
        viewCapture.mListeners.remove(windowListener);
        windowListener.detachFromRoot();
    }
}
