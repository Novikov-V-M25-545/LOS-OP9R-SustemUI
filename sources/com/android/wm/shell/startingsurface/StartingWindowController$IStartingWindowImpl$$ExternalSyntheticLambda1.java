package com.android.wm.shell.startingsurface;

import com.android.internal.util.function.TriConsumer;
import com.android.wm.shell.common.SingleInstanceRemoteListener;
import com.android.wm.shell.startingsurface.StartingWindowController;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class StartingWindowController$IStartingWindowImpl$$ExternalSyntheticLambda1 implements TriConsumer {
    public /* synthetic */ StartingWindowController.IStartingWindowImpl f$0;

    public final void accept(Object obj, Object obj2, Object obj3) {
        SingleInstanceRemoteListener singleInstanceRemoteListener = this.f$0.mListener;
        StartingWindowController$IStartingWindowImpl$$ExternalSyntheticLambda4 startingWindowController$IStartingWindowImpl$$ExternalSyntheticLambda4 = new StartingWindowController$IStartingWindowImpl$$ExternalSyntheticLambda4();
        startingWindowController$IStartingWindowImpl$$ExternalSyntheticLambda4.f$0 = (Integer) obj;
        startingWindowController$IStartingWindowImpl$$ExternalSyntheticLambda4.f$1 = (Integer) obj2;
        startingWindowController$IStartingWindowImpl$$ExternalSyntheticLambda4.f$2 = (Integer) obj3;
        VarHandle.storeStoreFence();
        singleInstanceRemoteListener.call(startingWindowController$IStartingWindowImpl$$ExternalSyntheticLambda4);
    }
}
