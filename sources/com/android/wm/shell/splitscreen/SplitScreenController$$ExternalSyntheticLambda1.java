package com.android.wm.shell.splitscreen;

import com.android.wm.shell.common.SingleInstanceRemoteListener;
import com.android.wm.shell.splitscreen.SplitScreenController;
import java.lang.invoke.VarHandle;
import java.util.function.Supplier;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class SplitScreenController$$ExternalSyntheticLambda1 implements Supplier {
    public /* synthetic */ SplitScreenController f$0;

    @Override // java.util.function.Supplier
    public final Object get() {
        SplitScreenController splitScreenController = this.f$0;
        SplitScreenController.ISplitScreenImpl iSplitScreenImpl = new SplitScreenController.ISplitScreenImpl();
        iSplitScreenImpl.attachInterface(iSplitScreenImpl, "com.android.wm.shell.splitscreen.ISplitScreen");
        SplitScreenController.ISplitScreenImpl.AnonymousClass1 anonymousClass1 = new SplitScreenController.ISplitScreenImpl.AnonymousClass1();
        anonymousClass1.this$0 = iSplitScreenImpl;
        VarHandle.storeStoreFence();
        iSplitScreenImpl.mSplitScreenListener = anonymousClass1;
        SplitScreenController.ISplitScreenImpl.AnonymousClass2 anonymousClass2 = new SplitScreenController.ISplitScreenImpl.AnonymousClass2();
        anonymousClass2.this$0 = iSplitScreenImpl;
        VarHandle.storeStoreFence();
        iSplitScreenImpl.mSplitSelectListener = anonymousClass2;
        iSplitScreenImpl.mController = splitScreenController;
        SplitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda3 splitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda3 = new SplitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda3(0);
        splitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda3.f$0 = iSplitScreenImpl;
        VarHandle.storeStoreFence();
        SplitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda3 splitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda32 = new SplitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda3(1);
        splitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda32.f$0 = iSplitScreenImpl;
        VarHandle.storeStoreFence();
        iSplitScreenImpl.mListener = new SingleInstanceRemoteListener(splitScreenController, splitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda3, splitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda32);
        SplitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda3 splitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda33 = new SplitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda3(2);
        splitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda33.f$0 = iSplitScreenImpl;
        VarHandle.storeStoreFence();
        SplitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda3 splitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda34 = new SplitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda3(3);
        splitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda34.f$0 = iSplitScreenImpl;
        VarHandle.storeStoreFence();
        iSplitScreenImpl.mSelectListener = new SingleInstanceRemoteListener(splitScreenController, splitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda33, splitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda34);
        VarHandle.storeStoreFence();
        return iSplitScreenImpl;
    }
}
