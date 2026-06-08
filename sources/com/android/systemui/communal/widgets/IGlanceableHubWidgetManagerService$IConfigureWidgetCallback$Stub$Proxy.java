package com.android.systemui.communal.widgets;

import android.os.IBinder;
import android.os.Parcel;
import com.android.systemui.communal.widgets.IGlanceableHubWidgetManagerService;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class IGlanceableHubWidgetManagerService$IConfigureWidgetCallback$Stub$Proxy implements IGlanceableHubWidgetManagerService.IConfigureWidgetCallback {
    public IBinder mRemote;

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.mRemote;
    }

    @Override // com.android.systemui.communal.widgets.IGlanceableHubWidgetManagerService.IConfigureWidgetCallback
    public final void onConfigureWidget(int i, IGlanceableHubWidgetManagerService.IConfigureWidgetCallback.IResultReceiver iResultReceiver) {
        Parcel parcelObtain = Parcel.obtain(this.mRemote);
        try {
            parcelObtain.writeInterfaceToken("com.android.systemui.communal.widgets.IGlanceableHubWidgetManagerService.IConfigureWidgetCallback");
            parcelObtain.writeInt(i);
            parcelObtain.writeStrongInterface(iResultReceiver);
            this.mRemote.transact(1, parcelObtain, null, 1);
        } finally {
            parcelObtain.recycle();
        }
    }
}
