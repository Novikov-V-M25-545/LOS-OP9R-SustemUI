package com.android.wm.shell.common.pip;

import com.android.wm.shell.common.pip.PipAppOpsListener;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class PipAppOpsListener$mAppOpsChangedListener$1$1$1 implements Runnable {
    public /* synthetic */ PipAppOpsListener.Callback $it;

    @Override // java.lang.Runnable
    public final void run() {
        this.$it.dismissPip();
    }
}
