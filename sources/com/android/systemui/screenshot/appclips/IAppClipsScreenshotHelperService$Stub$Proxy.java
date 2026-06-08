package com.android.systemui.screenshot.appclips;

import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class IAppClipsScreenshotHelperService$Stub$Proxy implements IAppClipsScreenshotHelperService {
    public IBinder mRemote;

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.mRemote;
    }

    @Override // com.android.systemui.screenshot.appclips.IAppClipsScreenshotHelperService
    public final ScreenshotHardwareBufferInternal takeScreenshot(int i) {
        Parcel parcelObtain = Parcel.obtain(this.mRemote);
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.android.systemui.screenshot.appclips.IAppClipsScreenshotHelperService");
            parcelObtain.writeInt(i);
            this.mRemote.transact(1, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            return (ScreenshotHardwareBufferInternal) parcelObtain2.readTypedObject(ScreenshotHardwareBufferInternal.CREATOR);
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }
}
