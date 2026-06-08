package com.android.systemui.communal.widgets;

import android.os.Binder;
import android.os.IBinder;
import android.os.Parcel;
import com.android.systemui.communal.widgets.IGlanceableHubWidgetManagerService;
import kotlinx.coroutines.CompletableDeferredImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class GlanceableHubWidgetManagerService$addWidgetInternal$configurator$1$1$resultReceiver$1 extends Binder implements IGlanceableHubWidgetManagerService.IConfigureWidgetCallback.IResultReceiver {
    public final /* synthetic */ CompletableDeferredImpl $result;

    public GlanceableHubWidgetManagerService$addWidgetInternal$configurator$1$1$resultReceiver$1(CompletableDeferredImpl completableDeferredImpl) {
        this.$result = completableDeferredImpl;
        attachInterface(this, "com.android.systemui.communal.widgets.IGlanceableHubWidgetManagerService.IConfigureWidgetCallback.IResultReceiver");
    }

    @Override // com.android.systemui.communal.widgets.IGlanceableHubWidgetManagerService.IConfigureWidgetCallback.IResultReceiver
    public final void onResult(boolean z) {
        this.$result.makeCompleting$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host(Boolean.valueOf(z));
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        if (i >= 1 && i <= 16777215) {
            parcel.enforceInterface("com.android.systemui.communal.widgets.IGlanceableHubWidgetManagerService.IConfigureWidgetCallback.IResultReceiver");
        }
        if (i == 1598968902) {
            parcel2.writeString("com.android.systemui.communal.widgets.IGlanceableHubWidgetManagerService.IConfigureWidgetCallback.IResultReceiver");
            return true;
        }
        if (i != 1) {
            return super.onTransact(i, parcel, parcel2, i2);
        }
        boolean z = parcel.readBoolean();
        parcel.enforceNoDataAvail();
        onResult(z);
        parcel2.writeNoException();
        return true;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }
}
