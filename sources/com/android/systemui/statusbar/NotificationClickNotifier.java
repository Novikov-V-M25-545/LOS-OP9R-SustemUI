package com.android.systemui.statusbar;

import android.os.RemoteException;
import com.android.internal.statusbar.IStatusBarService;
import com.android.internal.statusbar.NotificationVisibility;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class NotificationClickNotifier {
    public final Executor backgroundExecutor;
    public final IStatusBarService barService;
    public final List listeners = new ArrayList();
    public final Executor mainExecutor;

    /* JADX INFO: renamed from: com.android.systemui.statusbar.NotificationClickNotifier$onNotificationClick$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ String $key;
        public /* synthetic */ NotificationClickNotifier this$0;

        @Override // java.lang.Runnable
        public final void run() {
            NotificationClickNotifier notificationClickNotifier = this.this$0;
            String str = this.$key;
            Iterator it = notificationClickNotifier.listeners.iterator();
            while (it.hasNext()) {
                ((NotificationInteractionTracker) it.next()).interactions.put(str, Boolean.TRUE);
            }
        }
    }

    public NotificationClickNotifier(IStatusBarService iStatusBarService, Executor executor, Executor executor2) {
        this.barService = iStatusBarService;
        this.mainExecutor = executor;
        this.backgroundExecutor = executor2;
    }

    public final void onNotificationClick(String str, NotificationVisibility notificationVisibility) {
        try {
            this.barService.onNotificationClick(str, notificationVisibility);
        } catch (RemoteException unused) {
        }
        Executor executor = this.mainExecutor;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        anonymousClass1.$key = str;
        VarHandle.storeStoreFence();
        executor.execute(anonymousClass1);
    }
}
