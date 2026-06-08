package com.android.systemui.communal.widgets;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.android.systemui.communal.widgets.IGlanceableHubWidgetManagerService;
import kotlinx.coroutines.BuildersKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class GlanceableHubWidgetManager$createIConfigureWidgetCallback$1$1 extends Binder implements IGlanceableHubWidgetManagerService.IConfigureWidgetCallback {
    public final /* synthetic */ WidgetConfigurator $configurator;
    public final /* synthetic */ GlanceableHubWidgetManager this$0;

    public GlanceableHubWidgetManager$createIConfigureWidgetCallback$1$1(GlanceableHubWidgetManager glanceableHubWidgetManager, WidgetConfigurator widgetConfigurator) {
        this.this$0 = glanceableHubWidgetManager;
        this.$configurator = widgetConfigurator;
        attachInterface(this, "com.android.systemui.communal.widgets.IGlanceableHubWidgetManagerService.IConfigureWidgetCallback");
    }

    @Override // com.android.systemui.communal.widgets.IGlanceableHubWidgetManagerService.IConfigureWidgetCallback
    public final void onConfigureWidget(int i, IGlanceableHubWidgetManagerService.IConfigureWidgetCallback.IResultReceiver iResultReceiver) {
        GlanceableHubWidgetManager glanceableHubWidgetManager = this.this$0;
        BuildersKt.launch$default(glanceableHubWidgetManager.bgScope, null, null, new GlanceableHubWidgetManager$createIConfigureWidgetCallback$1$1$onConfigureWidget$1(this.$configurator, i, iResultReceiver, glanceableHubWidgetManager, null), 3);
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        IGlanceableHubWidgetManagerService.IConfigureWidgetCallback.IResultReceiver iResultReceiver;
        if (i >= 1 && i <= 16777215) {
            parcel.enforceInterface("com.android.systemui.communal.widgets.IGlanceableHubWidgetManagerService.IConfigureWidgetCallback");
        }
        if (i == 1598968902) {
            parcel2.writeString("com.android.systemui.communal.widgets.IGlanceableHubWidgetManagerService.IConfigureWidgetCallback");
            return true;
        }
        if (i != 1) {
            return super.onTransact(i, parcel, parcel2, i2);
        }
        int i3 = parcel.readInt();
        IBinder strongBinder = parcel.readStrongBinder();
        if (strongBinder == null) {
            iResultReceiver = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.android.systemui.communal.widgets.IGlanceableHubWidgetManagerService.IConfigureWidgetCallback.IResultReceiver");
            if (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IGlanceableHubWidgetManagerService.IConfigureWidgetCallback.IResultReceiver)) {
                IGlanceableHubWidgetManagerService$IConfigureWidgetCallback$IResultReceiver$Stub$Proxy iGlanceableHubWidgetManagerService$IConfigureWidgetCallback$IResultReceiver$Stub$Proxy = new IGlanceableHubWidgetManagerService$IConfigureWidgetCallback$IResultReceiver$Stub$Proxy();
                iGlanceableHubWidgetManagerService$IConfigureWidgetCallback$IResultReceiver$Stub$Proxy.mRemote = strongBinder;
                iResultReceiver = iGlanceableHubWidgetManagerService$IConfigureWidgetCallback$IResultReceiver$Stub$Proxy;
            } else {
                iResultReceiver = (IGlanceableHubWidgetManagerService.IConfigureWidgetCallback.IResultReceiver) iInterfaceQueryLocalInterface;
            }
        }
        parcel.enforceNoDataAvail();
        onConfigureWidget(i3, iResultReceiver);
        return true;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }
}
