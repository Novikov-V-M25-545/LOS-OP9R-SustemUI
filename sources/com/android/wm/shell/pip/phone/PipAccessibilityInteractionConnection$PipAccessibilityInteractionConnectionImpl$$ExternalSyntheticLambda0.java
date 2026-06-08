package com.android.wm.shell.pip.phone;

import android.os.RemoteException;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.IAccessibilityInteractionConnectionCallback;
import com.android.wm.shell.pip.phone.PipAccessibilityInteractionConnection;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class PipAccessibilityInteractionConnection$PipAccessibilityInteractionConnectionImpl$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ PipAccessibilityInteractionConnection.PipAccessibilityInteractionConnectionImpl f$0;
    public /* synthetic */ long f$1;
    public /* synthetic */ int f$3;
    public /* synthetic */ IAccessibilityInteractionConnectionCallback f$4;

    @Override // java.lang.Runnable
    public final void run() {
        PipAccessibilityInteractionConnection.PipAccessibilityInteractionConnectionImpl pipAccessibilityInteractionConnectionImpl = this.f$0;
        long j = this.f$1;
        try {
            this.f$4.setFindAccessibilityNodeInfosResult(j == AccessibilityNodeInfo.ROOT_NODE_ID ? PipAccessibilityInteractionConnection.this.getNodeList() : null, this.f$3);
        } catch (RemoteException unused) {
        }
    }
}
