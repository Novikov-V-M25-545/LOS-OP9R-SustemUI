package com.android.wm.shell.recents;

import com.android.wm.shell.recents.RecentTasksController;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class RecentTasksController$IRecentTasksImpl$$ExternalSyntheticLambda4 implements Consumer {
    public /* synthetic */ RecentTasksController.IRecentTasksImpl f$0;
    public /* synthetic */ IRecentTasksListener f$1;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        RecentTasksController.IRecentTasksImpl iRecentTasksImpl = this.f$0;
        iRecentTasksImpl.mListener.register(this.f$1);
    }
}
