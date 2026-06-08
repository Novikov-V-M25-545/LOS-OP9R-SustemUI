package com.android.systemui.communal.widgets;

import android.appwidget.AppWidgetEvent;
import android.appwidget.AppWidgetHost;
import android.appwidget.AppWidgetProviderInfo;
import android.os.Parcel;
import android.os.RemoteException;
import android.widget.RemoteViews;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.log.core.Logger;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class GlanceableHubWidgetManagerService$createListener$1 implements AppWidgetHost.AppWidgetHostListener {
    public /* synthetic */ IGlanceableHubWidgetManagerService$IAppWidgetHostListener$Stub$Proxy $listener;
    public /* synthetic */ GlanceableHubWidgetManagerService this$0;

    public final AppWidgetEvent collectWidgetEvent() {
        try {
            return this.$listener.collectWidgetEvent();
        } catch (RemoteException e) {
            Logger logger = this.this$0.logger;
            GlanceableHubWidgetManagerService$$ExternalSyntheticLambda0 glanceableHubWidgetManagerService$$ExternalSyntheticLambda0 = new GlanceableHubWidgetManagerService$$ExternalSyntheticLambda0(4);
            LogMessage logMessageObtain = logger.getBuffer().obtain(logger.getTag(), LogLevel.ERROR, glanceableHubWidgetManagerService$$ExternalSyntheticLambda0, null);
            logMessageObtain.setStr1(e.getLocalizedMessage());
            logger.getBuffer().commit(logMessageObtain);
            return null;
        }
    }

    public final void onUpdateProviderInfo(AppWidgetProviderInfo appWidgetProviderInfo) {
        try {
            IGlanceableHubWidgetManagerService$IAppWidgetHostListener$Stub$Proxy iGlanceableHubWidgetManagerService$IAppWidgetHostListener$Stub$Proxy = this.$listener;
            Parcel parcelObtain = Parcel.obtain(iGlanceableHubWidgetManagerService$IAppWidgetHostListener$Stub$Proxy.mRemote);
            try {
                parcelObtain.writeInterfaceToken("com.android.systemui.communal.widgets.IGlanceableHubWidgetManagerService.IAppWidgetHostListener");
                parcelObtain.writeTypedObject(appWidgetProviderInfo, 0);
                iGlanceableHubWidgetManagerService$IAppWidgetHostListener$Stub$Proxy.mRemote.transact(1, parcelObtain, null, 1);
            } finally {
                parcelObtain.recycle();
            }
        } catch (RemoteException e) {
            Logger logger = this.this$0.logger;
            GlanceableHubWidgetManagerService$$ExternalSyntheticLambda0 glanceableHubWidgetManagerService$$ExternalSyntheticLambda0 = new GlanceableHubWidgetManagerService$$ExternalSyntheticLambda0(5);
            LogMessage logMessageObtain = logger.getBuffer().obtain(logger.getTag(), LogLevel.ERROR, glanceableHubWidgetManagerService$$ExternalSyntheticLambda0, null);
            logMessageObtain.setStr1(e.getLocalizedMessage());
            logger.getBuffer().commit(logMessageObtain);
        }
    }

    public final void onViewDataChanged(int i) {
        try {
            IGlanceableHubWidgetManagerService$IAppWidgetHostListener$Stub$Proxy iGlanceableHubWidgetManagerService$IAppWidgetHostListener$Stub$Proxy = this.$listener;
            Parcel parcelObtain = Parcel.obtain(iGlanceableHubWidgetManagerService$IAppWidgetHostListener$Stub$Proxy.mRemote);
            try {
                parcelObtain.writeInterfaceToken("com.android.systemui.communal.widgets.IGlanceableHubWidgetManagerService.IAppWidgetHostListener");
                parcelObtain.writeInt(i);
                iGlanceableHubWidgetManagerService$IAppWidgetHostListener$Stub$Proxy.mRemote.transact(4, parcelObtain, null, 1);
            } finally {
                parcelObtain.recycle();
            }
        } catch (RemoteException e) {
            Logger logger = this.this$0.logger;
            GlanceableHubWidgetManagerService$$ExternalSyntheticLambda0 glanceableHubWidgetManagerService$$ExternalSyntheticLambda0 = new GlanceableHubWidgetManagerService$$ExternalSyntheticLambda0(6);
            LogMessage logMessageObtain = logger.getBuffer().obtain(logger.getTag(), LogLevel.ERROR, glanceableHubWidgetManagerService$$ExternalSyntheticLambda0, null);
            logMessageObtain.setStr1(e.getLocalizedMessage());
            logger.getBuffer().commit(logMessageObtain);
        }
    }

    public final void updateAppWidget(RemoteViews remoteViews) {
        try {
            IGlanceableHubWidgetManagerService$IAppWidgetHostListener$Stub$Proxy iGlanceableHubWidgetManagerService$IAppWidgetHostListener$Stub$Proxy = this.$listener;
            Parcel parcelObtain = Parcel.obtain(iGlanceableHubWidgetManagerService$IAppWidgetHostListener$Stub$Proxy.mRemote);
            try {
                parcelObtain.writeInterfaceToken("com.android.systemui.communal.widgets.IGlanceableHubWidgetManagerService.IAppWidgetHostListener");
                parcelObtain.writeTypedObject(remoteViews, 0);
                iGlanceableHubWidgetManagerService$IAppWidgetHostListener$Stub$Proxy.mRemote.transact(2, parcelObtain, null, 1);
            } finally {
                parcelObtain.recycle();
            }
        } catch (RemoteException e) {
            Logger logger = this.this$0.logger;
            GlanceableHubWidgetManagerService$$ExternalSyntheticLambda0 glanceableHubWidgetManagerService$$ExternalSyntheticLambda0 = new GlanceableHubWidgetManagerService$$ExternalSyntheticLambda0(3);
            LogMessage logMessageObtain = logger.getBuffer().obtain(logger.getTag(), LogLevel.ERROR, glanceableHubWidgetManagerService$$ExternalSyntheticLambda0, null);
            logMessageObtain.setStr1(e.getLocalizedMessage());
            logger.getBuffer().commit(logMessageObtain);
        }
    }

    public final void updateAppWidgetDeferred(String str, int i) {
        try {
            IGlanceableHubWidgetManagerService$IAppWidgetHostListener$Stub$Proxy iGlanceableHubWidgetManagerService$IAppWidgetHostListener$Stub$Proxy = this.$listener;
            Parcel parcelObtain = Parcel.obtain(iGlanceableHubWidgetManagerService$IAppWidgetHostListener$Stub$Proxy.mRemote);
            try {
                parcelObtain.writeInterfaceToken("com.android.systemui.communal.widgets.IGlanceableHubWidgetManagerService.IAppWidgetHostListener");
                parcelObtain.writeString(str);
                parcelObtain.writeInt(i);
                iGlanceableHubWidgetManagerService$IAppWidgetHostListener$Stub$Proxy.mRemote.transact(3, parcelObtain, null, 1);
            } finally {
                parcelObtain.recycle();
            }
        } catch (RemoteException e) {
            Logger logger = this.this$0.logger;
            GlanceableHubWidgetManagerService$$ExternalSyntheticLambda0 glanceableHubWidgetManagerService$$ExternalSyntheticLambda0 = new GlanceableHubWidgetManagerService$$ExternalSyntheticLambda0(7);
            LogMessage logMessageObtain = logger.getBuffer().obtain(logger.getTag(), LogLevel.ERROR, glanceableHubWidgetManagerService$$ExternalSyntheticLambda0, null);
            logMessageObtain.setStr1(e.getLocalizedMessage());
            logger.getBuffer().commit(logMessageObtain);
        }
    }
}
