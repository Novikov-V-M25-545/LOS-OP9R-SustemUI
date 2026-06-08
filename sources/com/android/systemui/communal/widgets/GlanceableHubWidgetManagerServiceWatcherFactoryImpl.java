package com.android.systemui.communal.widgets;

import android.content.Context;
import android.os.Handler;
import com.android.server.servicewatcher.ServiceWatcher;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class GlanceableHubWidgetManagerServiceWatcherFactoryImpl {
    public final Context context;
    public final Handler handler;
    public final ServiceWatcher.ServiceSupplier supplier;

    public GlanceableHubWidgetManagerServiceWatcherFactoryImpl(Context context, Handler handler, ServiceWatcher.ServiceSupplier serviceSupplier) {
        this.context = context;
        this.handler = handler;
        this.supplier = serviceSupplier;
    }
}
