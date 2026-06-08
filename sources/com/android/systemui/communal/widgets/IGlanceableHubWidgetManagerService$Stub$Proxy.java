package com.android.systemui.communal.widgets;

import android.content.ComponentName;
import android.os.IBinder;
import android.os.Parcel;
import android.os.UserHandle;
import com.android.systemui.communal.widgets.IGlanceableHubWidgetManagerService;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class IGlanceableHubWidgetManagerService$Stub$Proxy implements IGlanceableHubWidgetManagerService {
    public IBinder mRemote;

    @Override // com.android.systemui.communal.widgets.IGlanceableHubWidgetManagerService
    public final void addWidget(ComponentName componentName, UserHandle userHandle, int i, IGlanceableHubWidgetManagerService.IConfigureWidgetCallback iConfigureWidgetCallback) {
        Parcel parcelObtain = Parcel.obtain(this.mRemote);
        try {
            parcelObtain.writeInterfaceToken("com.android.systemui.communal.widgets.IGlanceableHubWidgetManagerService");
            parcelObtain.writeTypedObject(componentName, 0);
            parcelObtain.writeTypedObject(userHandle, 0);
            parcelObtain.writeInt(i);
            parcelObtain.writeStrongInterface(iConfigureWidgetCallback);
            this.mRemote.transact(5, parcelObtain, null, 1);
        } finally {
            parcelObtain.recycle();
        }
    }

    @Override // com.android.systemui.communal.widgets.IGlanceableHubWidgetManagerService
    public final void addWidgetsListener(IGlanceableHubWidgetManagerService.IGlanceableHubWidgetsListener iGlanceableHubWidgetsListener) {
        Parcel parcelObtain = Parcel.obtain(this.mRemote);
        try {
            parcelObtain.writeInterfaceToken("com.android.systemui.communal.widgets.IGlanceableHubWidgetManagerService");
            parcelObtain.writeStrongInterface(iGlanceableHubWidgetsListener);
            this.mRemote.transact(1, parcelObtain, null, 1);
        } finally {
            parcelObtain.recycle();
        }
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.mRemote;
    }

    @Override // com.android.systemui.communal.widgets.IGlanceableHubWidgetManagerService
    public final void deleteWidget(int i) {
        Parcel parcelObtain = Parcel.obtain(this.mRemote);
        try {
            parcelObtain.writeInterfaceToken("com.android.systemui.communal.widgets.IGlanceableHubWidgetManagerService");
            parcelObtain.writeInt(i);
            this.mRemote.transact(6, parcelObtain, null, 1);
        } finally {
            parcelObtain.recycle();
        }
    }

    @Override // com.android.systemui.communal.widgets.IGlanceableHubWidgetManagerService
    public final void removeWidgetsListener(IGlanceableHubWidgetManagerService.IGlanceableHubWidgetsListener iGlanceableHubWidgetsListener) {
        Parcel parcelObtain = Parcel.obtain(this.mRemote);
        try {
            parcelObtain.writeInterfaceToken("com.android.systemui.communal.widgets.IGlanceableHubWidgetManagerService");
            parcelObtain.writeStrongInterface(iGlanceableHubWidgetsListener);
            this.mRemote.transact(2, parcelObtain, null, 1);
        } finally {
            parcelObtain.recycle();
        }
    }

    @Override // com.android.systemui.communal.widgets.IGlanceableHubWidgetManagerService
    public final void resizeWidget(int i, int i2, int[] iArr, int[] iArr2) {
        Parcel parcelObtain = Parcel.obtain(this.mRemote);
        try {
            parcelObtain.writeInterfaceToken("com.android.systemui.communal.widgets.IGlanceableHubWidgetManagerService");
            parcelObtain.writeInt(i);
            parcelObtain.writeInt(i2);
            parcelObtain.writeIntArray(iArr);
            parcelObtain.writeIntArray(iArr2);
            this.mRemote.transact(8, parcelObtain, null, 1);
        } finally {
            parcelObtain.recycle();
        }
    }

    @Override // com.android.systemui.communal.widgets.IGlanceableHubWidgetManagerService
    public final void updateWidgetOrder(int[] iArr, int[] iArr2) {
        Parcel parcelObtain = Parcel.obtain(this.mRemote);
        try {
            parcelObtain.writeInterfaceToken("com.android.systemui.communal.widgets.IGlanceableHubWidgetManagerService");
            parcelObtain.writeIntArray(iArr);
            parcelObtain.writeIntArray(iArr2);
            this.mRemote.transact(7, parcelObtain, null, 1);
        } finally {
            parcelObtain.recycle();
        }
    }
}
