package com.android.wm.shell.pip2.phone;

import com.android.wm.shell.common.pip.IPipAnimationListener$Stub$Proxy;
import com.android.wm.shell.pip2.phone.PipController;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class PipController$IPipImpl$$ExternalSyntheticLambda3 implements Consumer {
    public /* synthetic */ PipController.IPipImpl f$0;
    public /* synthetic */ IPipAnimationListener$Stub$Proxy f$1;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        PipController.IPipImpl iPipImpl = this.f$0;
        IPipAnimationListener$Stub$Proxy iPipAnimationListener$Stub$Proxy = this.f$1;
        if (iPipAnimationListener$Stub$Proxy != null) {
            iPipImpl.mListener.register(iPipAnimationListener$Stub$Proxy);
        } else {
            iPipImpl.mListener.unregister();
        }
    }
}
