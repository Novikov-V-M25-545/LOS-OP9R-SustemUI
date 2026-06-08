package com.android.wm.shell.recents;

import com.android.wm.shell.common.SingleInstanceRemoteListener;
import com.android.wm.shell.recents.RecentTasksController;
import com.android.wm.shell.recents.RecentTasksController.IRecentTasksImpl.AnonymousClass1;
import java.lang.invoke.VarHandle;
import java.util.function.Supplier;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class RecentTasksController$$ExternalSyntheticLambda4 implements Supplier {
    public /* synthetic */ RecentTasksController f$0;

    @Override // java.util.function.Supplier
    public final Object get() {
        RecentTasksController recentTasksController = this.f$0;
        RecentTasksController.IRecentTasksImpl iRecentTasksImpl = new RecentTasksController.IRecentTasksImpl();
        iRecentTasksImpl.attachInterface(iRecentTasksImpl, "com.android.wm.shell.recents.IRecentTasks");
        iRecentTasksImpl.mRecentTasksListener = iRecentTasksImpl.new AnonymousClass1();
        iRecentTasksImpl.mController = recentTasksController;
        RecentTasksController$$ExternalSyntheticLambda6 recentTasksController$$ExternalSyntheticLambda6 = new RecentTasksController$$ExternalSyntheticLambda6(1);
        recentTasksController$$ExternalSyntheticLambda6.f$0 = iRecentTasksImpl;
        VarHandle.storeStoreFence();
        iRecentTasksImpl.mListener = new SingleInstanceRemoteListener(recentTasksController, recentTasksController$$ExternalSyntheticLambda6, new RecentTasksController$IRecentTasksImpl$$ExternalSyntheticLambda3());
        VarHandle.storeStoreFence();
        return iRecentTasksImpl;
    }
}
