package com.android.wm.shell.startingsurface;

import com.android.wm.shell.common.SingleInstanceRemoteListener;
import com.android.wm.shell.startingsurface.StartingWindowController;
import java.lang.invoke.VarHandle;
import java.util.function.Supplier;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class StartingWindowController$$ExternalSyntheticLambda9 implements Supplier {
    public /* synthetic */ StartingWindowController f$0;

    @Override // java.util.function.Supplier
    public final Object get() {
        StartingWindowController startingWindowController = this.f$0;
        StartingWindowController.IStartingWindowImpl iStartingWindowImpl = new StartingWindowController.IStartingWindowImpl();
        iStartingWindowImpl.attachInterface(iStartingWindowImpl, "com.android.wm.shell.startingsurface.IStartingWindow");
        StartingWindowController$IStartingWindowImpl$$ExternalSyntheticLambda1 startingWindowController$IStartingWindowImpl$$ExternalSyntheticLambda1 = new StartingWindowController$IStartingWindowImpl$$ExternalSyntheticLambda1();
        startingWindowController$IStartingWindowImpl$$ExternalSyntheticLambda1.f$0 = iStartingWindowImpl;
        VarHandle.storeStoreFence();
        iStartingWindowImpl.mStartingWindowListener = startingWindowController$IStartingWindowImpl$$ExternalSyntheticLambda1;
        iStartingWindowImpl.mController = startingWindowController;
        StartingWindowController$IStartingWindowImpl$$ExternalSyntheticLambda2 startingWindowController$IStartingWindowImpl$$ExternalSyntheticLambda2 = new StartingWindowController$IStartingWindowImpl$$ExternalSyntheticLambda2();
        startingWindowController$IStartingWindowImpl$$ExternalSyntheticLambda2.f$0 = iStartingWindowImpl;
        VarHandle.storeStoreFence();
        iStartingWindowImpl.mListener = new SingleInstanceRemoteListener(startingWindowController, startingWindowController$IStartingWindowImpl$$ExternalSyntheticLambda2, new StartingWindowController$IStartingWindowImpl$$ExternalSyntheticLambda3());
        VarHandle.storeStoreFence();
        return iStartingWindowImpl;
    }
}
