package com.android.app.viewcapture;

import com.android.app.viewcapture.ViewCapture;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ViewCapture$WindowListener$$ExternalSyntheticLambda3 implements Runnable {
    public /* synthetic */ ViewCapture.WindowListener f$0;
    public /* synthetic */ ViewCapture.ViewPropertyRef f$1;
    public /* synthetic */ ViewCapture.ViewPropertyRef f$2;

    @Override // java.lang.Runnable
    public final void run() {
        ViewCapture.WindowListener windowListener = this.f$0;
        ViewCapture.ViewPropertyRef viewPropertyRef = this.f$1;
        this.f$2.next = windowListener.mPool;
        windowListener.mPool = viewPropertyRef;
    }
}
