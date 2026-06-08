package com.android.wm.shell.pip2.phone;

import com.android.wm.shell.common.SingleInstanceRemoteListener;
import com.android.wm.shell.pip2.phone.PipController;
import java.lang.invoke.VarHandle;
import java.util.function.Supplier;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class PipController$$ExternalSyntheticLambda2 implements Supplier {
    public /* synthetic */ PipController f$0;

    @Override // java.util.function.Supplier
    public final Object get() {
        PipController pipController = this.f$0;
        PipController.IPipImpl iPipImpl = new PipController.IPipImpl();
        PipController.IPipImpl.AnonymousClass1 anonymousClass1 = new PipController.IPipImpl.AnonymousClass1();
        anonymousClass1.this$0 = iPipImpl;
        VarHandle.storeStoreFence();
        iPipImpl.mPipAnimationListener = anonymousClass1;
        iPipImpl.mController = pipController;
        PipController$IPipImpl$$ExternalSyntheticLambda5 pipController$IPipImpl$$ExternalSyntheticLambda5 = new PipController$IPipImpl$$ExternalSyntheticLambda5();
        pipController$IPipImpl$$ExternalSyntheticLambda5.f$0 = iPipImpl;
        VarHandle.storeStoreFence();
        iPipImpl.mListener = new SingleInstanceRemoteListener(pipController, pipController$IPipImpl$$ExternalSyntheticLambda5, new PipController$IPipImpl$$ExternalSyntheticLambda6());
        VarHandle.storeStoreFence();
        return iPipImpl;
    }
}
