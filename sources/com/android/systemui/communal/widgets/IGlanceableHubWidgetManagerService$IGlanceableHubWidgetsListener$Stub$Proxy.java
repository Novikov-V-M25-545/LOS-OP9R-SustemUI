package com.android.systemui.communal.widgets;

import android.os.IBinder;
import android.os.Parcel;
import com.android.systemui.communal.widgets.IGlanceableHubWidgetManagerService;
import java.util.List;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class IGlanceableHubWidgetManagerService$IGlanceableHubWidgetsListener$Stub$Proxy implements IGlanceableHubWidgetManagerService.IGlanceableHubWidgetsListener {
    public IBinder mRemote;

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.mRemote;
    }

    @Override // com.android.systemui.communal.widgets.IGlanceableHubWidgetManagerService.IGlanceableHubWidgetsListener
    public final void onWidgetsUpdated(List list) {
        Parcel parcelObtain = Parcel.obtain(this.mRemote);
        try {
            parcelObtain.writeInterfaceToken("com.android.systemui.communal.widgets.IGlanceableHubWidgetManagerService.IGlanceableHubWidgetsListener");
            parcelObtain.writeTypedList(list, 0);
            this.mRemote.transact(1, parcelObtain, null, 1);
        } finally {
            parcelObtain.recycle();
        }
    }
}
