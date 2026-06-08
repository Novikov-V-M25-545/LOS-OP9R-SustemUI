package com.android.wm.shell.onehanded;

import java.util.ArrayList;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class OneHandedTimeoutHandler$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ OneHandedTimeoutHandler f$0;

    @Override // java.lang.Runnable
    public final void run() {
        OneHandedTimeoutHandler oneHandedTimeoutHandler = this.f$0;
        for (int size = ((ArrayList) oneHandedTimeoutHandler.mListeners).size() - 1; size >= 0; size--) {
            ((OneHandedController$$ExternalSyntheticLambda10) ((ArrayList) oneHandedTimeoutHandler.mListeners).get(size)).f$0.stopOneHanded(6);
        }
    }
}
