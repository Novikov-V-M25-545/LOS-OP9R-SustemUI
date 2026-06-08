package com.android.systemui.statusbar.phone;

import com.android.systemui.plugins.NotificationListenerController;
import com.android.systemui.statusbar.NotificationListener;
import com.android.systemui.statusbar.phone.NotificationListenerWithPlugins;
import java.lang.invoke.VarHandle;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class NotificationListenerWithPlugins$$ExternalSyntheticLambda0 implements Consumer {
    public /* synthetic */ NotificationListener f$0;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        NotificationListener notificationListener = this.f$0;
        NotificationListenerWithPlugins.AnonymousClass1 anonymousClass1 = new NotificationListenerWithPlugins.AnonymousClass1();
        anonymousClass1.this$0 = notificationListener;
        VarHandle.storeStoreFence();
        ((NotificationListenerController) obj).onListenerConnected(anonymousClass1);
    }
}
