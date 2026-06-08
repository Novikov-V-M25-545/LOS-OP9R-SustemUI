package com.android.systemui.screenshot.proxy;

import android.os.Binder;
import android.os.IBinder;
import android.os.Parcel;
import kotlin.Unit;
import kotlinx.coroutines.CompletableDeferredImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ScreenshotProxyClient$dismissKeyguard$onDoneBinder$1 extends Binder implements IOnDoneCallback {
    public final /* synthetic */ CompletableDeferredImpl $completion;

    public ScreenshotProxyClient$dismissKeyguard$onDoneBinder$1(CompletableDeferredImpl completableDeferredImpl) {
        this.$completion = completableDeferredImpl;
        attachInterface(this, "com.android.systemui.screenshot.proxy.IOnDoneCallback");
    }

    @Override // com.android.systemui.screenshot.proxy.IOnDoneCallback
    public final void onDone() {
        this.$completion.makeCompleting$external__kotlinx_coroutines__linux_glibc_common__kotlinx_coroutines_host(Unit.INSTANCE);
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        if (i >= 1 && i <= 16777215) {
            parcel.enforceInterface("com.android.systemui.screenshot.proxy.IOnDoneCallback");
        }
        if (i == 1598968902) {
            parcel2.writeString("com.android.systemui.screenshot.proxy.IOnDoneCallback");
            return true;
        }
        if (i != 1) {
            return super.onTransact(i, parcel, parcel2, i2);
        }
        parcel.readBoolean();
        parcel.enforceNoDataAvail();
        onDone();
        parcel2.writeNoException();
        return true;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }
}
