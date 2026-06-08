package com.android.systemui.dreams.homecontrols.shared;

import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class IHomeControlsRemoteProxy$Stub$Proxy implements IHomeControlsRemoteProxy {
    public IBinder mRemote;

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.mRemote;
    }

    @Override // com.android.systemui.dreams.homecontrols.shared.IHomeControlsRemoteProxy
    public final void registerListenerForCurrentUser(IOnControlsSettingsChangeListener iOnControlsSettingsChangeListener) {
        Parcel parcelObtain = Parcel.obtain(this.mRemote);
        try {
            parcelObtain.writeInterfaceToken("com.android.systemui.dreams.homecontrols.shared.IHomeControlsRemoteProxy");
            parcelObtain.writeStrongInterface(iOnControlsSettingsChangeListener);
            this.mRemote.transact(1, parcelObtain, null, 1);
        } finally {
            parcelObtain.recycle();
        }
    }

    @Override // com.android.systemui.dreams.homecontrols.shared.IHomeControlsRemoteProxy
    public final void unregisterListenerForCurrentUser(IOnControlsSettingsChangeListener iOnControlsSettingsChangeListener) {
        Parcel parcelObtain = Parcel.obtain(this.mRemote);
        try {
            parcelObtain.writeInterfaceToken("com.android.systemui.dreams.homecontrols.shared.IHomeControlsRemoteProxy");
            parcelObtain.writeStrongInterface(iOnControlsSettingsChangeListener);
            this.mRemote.transact(2, parcelObtain, null, 1);
        } finally {
            parcelObtain.recycle();
        }
    }
}
