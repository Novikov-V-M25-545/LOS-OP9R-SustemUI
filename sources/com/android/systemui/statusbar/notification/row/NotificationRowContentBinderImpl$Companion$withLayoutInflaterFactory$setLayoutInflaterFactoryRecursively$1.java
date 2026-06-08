package com.android.systemui.statusbar.notification.row;

import android.widget.RemoteViews;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class NotificationRowContentBinderImpl$Companion$withLayoutInflaterFactory$setLayoutInflaterFactoryRecursively$1 implements Consumer {
    public /* synthetic */ NotifLayoutInflaterFactory $layoutInflaterFactory;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        ((RemoteViews) obj).setLayoutInflaterFactory(this.$layoutInflaterFactory);
    }
}
