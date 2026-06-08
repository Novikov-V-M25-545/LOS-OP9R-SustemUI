package com.android.systemui.dreams.homecontrols.shared;

import android.content.ComponentName;
import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class IOnControlsSettingsChangeListener$Stub$Proxy implements IOnControlsSettingsChangeListener {
    public IBinder mRemote;

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.mRemote;
    }

    @Override // com.android.systemui.dreams.homecontrols.shared.IOnControlsSettingsChangeListener
    public final void onControlsSettingsChanged(ComponentName componentName, boolean z) {
        Parcel parcelObtain = Parcel.obtain(this.mRemote);
        try {
            parcelObtain.writeInterfaceToken("com.android.systemui.dreams.homecontrols.shared.IOnControlsSettingsChangeListener");
            parcelObtain.writeTypedObject(componentName, 0);
            parcelObtain.writeBoolean(z);
            this.mRemote.transact(1, parcelObtain, null, 1);
        } finally {
            parcelObtain.recycle();
        }
    }
}
