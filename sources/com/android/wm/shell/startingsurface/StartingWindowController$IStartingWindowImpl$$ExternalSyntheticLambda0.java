package com.android.wm.shell.startingsurface;

import com.android.wm.shell.startingsurface.StartingWindowController;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class StartingWindowController$IStartingWindowImpl$$ExternalSyntheticLambda0 implements Consumer {
    public /* synthetic */ StartingWindowController.IStartingWindowImpl f$0;
    public /* synthetic */ IStartingWindowListener$Stub$Proxy f$1;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        StartingWindowController.IStartingWindowImpl iStartingWindowImpl = this.f$0;
        IStartingWindowListener$Stub$Proxy iStartingWindowListener$Stub$Proxy = this.f$1;
        if (iStartingWindowListener$Stub$Proxy != null) {
            iStartingWindowImpl.mListener.register(iStartingWindowListener$Stub$Proxy);
        } else {
            iStartingWindowImpl.mListener.unregister();
        }
    }
}
