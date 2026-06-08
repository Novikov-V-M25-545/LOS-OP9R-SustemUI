package com.android.systemui.communal.widgets;

import android.content.Context;
import com.android.server.servicewatcher.ServiceWatcher;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.settings.UserTrackerImpl;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class GlanceableHubWidgetManagerServiceSupplier implements ServiceWatcher.ServiceSupplier, UserTracker.Callback {
    public final Executor bgExecutor;
    public final Context context;
    public ServiceWatcher.ServiceChangedListener listener;
    public boolean userAboutToSwitch;
    public final UserTracker userTracker;

    public GlanceableHubWidgetManagerServiceSupplier(Context context, Executor executor, UserTracker userTracker) {
        this.context = context;
        this.bgExecutor = executor;
        this.userTracker = userTracker;
    }

    public final ServiceWatcher.BoundServiceInfo getServiceInfo() {
        return new GlanceableHubWidgetManagerServiceInfo(this.context, ((UserTrackerImpl) this.userTracker).getUserHandle());
    }

    public final boolean hasMatchingService() {
        return !this.userAboutToSwitch && ((UserTrackerImpl) this.userTracker).getUserInfo().isMain();
    }

    @Override // com.android.systemui.settings.UserTracker.Callback
    public final void onBeforeUserSwitching() {
        this.userAboutToSwitch = true;
        ServiceWatcher.ServiceChangedListener serviceChangedListener = this.listener;
        if (serviceChangedListener != null) {
            serviceChangedListener.onServiceChanged();
        }
    }

    @Override // com.android.systemui.settings.UserTracker.Callback
    public final void onUserChanged(int i, Context context) {
        this.userAboutToSwitch = false;
        ServiceWatcher.ServiceChangedListener serviceChangedListener = this.listener;
        if (serviceChangedListener != null) {
            serviceChangedListener.onServiceChanged();
        }
    }

    public final void register(ServiceWatcher.ServiceChangedListener serviceChangedListener) {
        this.listener = serviceChangedListener;
        ((UserTrackerImpl) this.userTracker).addCallback(this, this.bgExecutor);
    }

    public final void unregister() {
        this.listener = null;
        ((UserTrackerImpl) this.userTracker).removeCallback(this);
    }

    public final void alertUnstableService(String str) {
    }
}
