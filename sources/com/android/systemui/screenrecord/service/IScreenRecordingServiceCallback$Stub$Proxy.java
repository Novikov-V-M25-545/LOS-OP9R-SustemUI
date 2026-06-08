package com.android.systemui.screenrecord.service;

import android.graphics.drawable.Icon;
import android.net.Uri;
import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class IScreenRecordingServiceCallback$Stub$Proxy implements IScreenRecordingServiceCallback {
    public IBinder mRemote;

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.mRemote;
    }

    @Override // com.android.systemui.screenrecord.service.IScreenRecordingServiceCallback
    public final void onRecordingInterrupted(int i, int i2) {
        Parcel parcelObtain = Parcel.obtain(this.mRemote);
        try {
            parcelObtain.writeInterfaceToken("com.android.systemui.screenrecord.service.IScreenRecordingServiceCallback");
            parcelObtain.writeInt(i);
            parcelObtain.writeInt(i2);
            this.mRemote.transact(2, parcelObtain, null, 1);
        } finally {
            parcelObtain.recycle();
        }
    }

    @Override // com.android.systemui.screenrecord.service.IScreenRecordingServiceCallback
    public final void onRecordingSaved(Uri uri, Icon icon) {
        Parcel parcelObtain = Parcel.obtain(this.mRemote);
        try {
            parcelObtain.writeInterfaceToken("com.android.systemui.screenrecord.service.IScreenRecordingServiceCallback");
            parcelObtain.writeTypedObject(uri, 0);
            parcelObtain.writeTypedObject(icon, 0);
            this.mRemote.transact(3, parcelObtain, null, 1);
        } finally {
            parcelObtain.recycle();
        }
    }

    @Override // com.android.systemui.screenrecord.service.IScreenRecordingServiceCallback
    public final void onRecordingStarted() {
        Parcel parcelObtain = Parcel.obtain(this.mRemote);
        try {
            parcelObtain.writeInterfaceToken("com.android.systemui.screenrecord.service.IScreenRecordingServiceCallback");
            this.mRemote.transact(1, parcelObtain, null, 1);
        } finally {
            parcelObtain.recycle();
        }
    }
}
