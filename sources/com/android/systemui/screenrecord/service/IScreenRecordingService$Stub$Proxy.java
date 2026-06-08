package com.android.systemui.screenrecord.service;

import android.os.IBinder;
import android.os.Parcel;
import com.android.systemui.mediaprojection.MediaProjectionCaptureTarget;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class IScreenRecordingService$Stub$Proxy implements IScreenRecordingService {
    public IBinder mRemote;

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.mRemote;
    }

    @Override // com.android.systemui.screenrecord.service.IScreenRecordingService
    public final void setCallback(IScreenRecordingServiceCallback iScreenRecordingServiceCallback) {
        Parcel parcelObtain = Parcel.obtain(this.mRemote);
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.android.systemui.screenrecord.service.IScreenRecordingService");
            parcelObtain.writeStrongInterface(iScreenRecordingServiceCallback);
            this.mRemote.transact(1, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.android.systemui.screenrecord.service.IScreenRecordingService
    public final void startRecording(MediaProjectionCaptureTarget mediaProjectionCaptureTarget, int i, int i2, boolean z, boolean z2, boolean z3, boolean z4) {
        Parcel parcelObtain = Parcel.obtain(this.mRemote);
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.android.systemui.screenrecord.service.IScreenRecordingService");
            parcelObtain.writeTypedObject(mediaProjectionCaptureTarget, 0);
            parcelObtain.writeInt(i);
            parcelObtain.writeInt(i2);
            parcelObtain.writeBoolean(z);
            parcelObtain.writeBoolean(z2);
            parcelObtain.writeBoolean(z3);
            parcelObtain.writeBoolean(z4);
            this.mRemote.transact(3, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.android.systemui.screenrecord.service.IScreenRecordingService
    public final void stopRecording(int i) {
        Parcel parcelObtain = Parcel.obtain(this.mRemote);
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.android.systemui.screenrecord.service.IScreenRecordingService");
            parcelObtain.writeInt(i);
            this.mRemote.transact(2, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }
}
