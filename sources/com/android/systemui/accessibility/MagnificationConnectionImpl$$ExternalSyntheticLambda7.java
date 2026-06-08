package com.android.systemui.accessibility;

import com.android.systemui.accessibility.MagnificationImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class MagnificationConnectionImpl$$ExternalSyntheticLambda7 implements Runnable {
    public /* synthetic */ MagnificationConnectionImpl f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ int f$2;

    @Override // java.lang.Runnable
    public final void run() {
        MagnificationConnectionImpl magnificationConnectionImpl = this.f$0;
        int i = this.f$1;
        int i2 = this.f$2;
        MagnificationImpl.AnonymousClass1 anonymousClass1 = magnificationConnectionImpl.mMagnification.mHandler;
        if (anonymousClass1.hasMessages(1)) {
            return;
        }
        anonymousClass1.sendMessageDelayed(anonymousClass1.obtainMessage(1, i, i2), 300L);
    }
}
