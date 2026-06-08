package com.android.wm.shell.onehanded;

import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class OneHandedState {
    public static int sCurrentState;
    public List mStateChangeListeners;

    public final void setState(int i) {
        sCurrentState = i;
        if (this.mStateChangeListeners.isEmpty()) {
            return;
        }
        List list = this.mStateChangeListeners;
        OneHandedState$$ExternalSyntheticLambda0 oneHandedState$$ExternalSyntheticLambda0 = new OneHandedState$$ExternalSyntheticLambda0();
        oneHandedState$$ExternalSyntheticLambda0.f$0 = i;
        VarHandle.storeStoreFence();
        ((ArrayList) list).forEach(oneHandedState$$ExternalSyntheticLambda0);
    }
}
