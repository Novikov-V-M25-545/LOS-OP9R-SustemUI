package com.android.wm.shell.recents;

import android.graphics.Rect;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.view.RemoteAnimationTarget;
import android.window.TaskSnapshot;
import android.window.TransitionInfo;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class IRecentsAnimationRunner$Stub$Proxy implements IRecentsAnimationRunner {
    public IBinder mRemote;

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.mRemote;
    }

    public final void onAnimationCanceled(int[] iArr, TaskSnapshot[] taskSnapshotArr) {
        Parcel parcelObtain = Parcel.obtain(this.mRemote);
        try {
            parcelObtain.writeInterfaceToken("com.android.wm.shell.recents.IRecentsAnimationRunner");
            parcelObtain.writeIntArray(iArr);
            parcelObtain.writeTypedArray(taskSnapshotArr, 0);
            this.mRemote.transact(2, parcelObtain, null, 1);
        } finally {
            parcelObtain.recycle();
        }
    }

    public final void onAnimationStart(IRecentsAnimationController$Stub iRecentsAnimationController$Stub, RemoteAnimationTarget[] remoteAnimationTargetArr, RemoteAnimationTarget[] remoteAnimationTargetArr2, Rect rect, Bundle bundle, TransitionInfo transitionInfo) {
        Parcel parcelObtain = Parcel.obtain(this.mRemote);
        try {
            parcelObtain.writeInterfaceToken("com.android.wm.shell.recents.IRecentsAnimationRunner");
            parcelObtain.writeStrongInterface(iRecentsAnimationController$Stub);
            parcelObtain.writeTypedArray(remoteAnimationTargetArr, 0);
            parcelObtain.writeTypedArray(remoteAnimationTargetArr2, 0);
            parcelObtain.writeTypedObject(rect, 0);
            parcelObtain.writeTypedObject(bundle, 0);
            parcelObtain.writeTypedObject(transitionInfo, 0);
            this.mRemote.transact(3, parcelObtain, null, 1);
        } finally {
            parcelObtain.recycle();
        }
    }
}
