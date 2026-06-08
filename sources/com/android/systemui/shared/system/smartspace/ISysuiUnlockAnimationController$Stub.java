package com.android.systemui.shared.system.smartspace;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ISysuiUnlockAnimationController$Stub extends Binder implements IInterface {
    public ISysuiUnlockAnimationController$Stub() {
        attachInterface(this, "com.android.systemui.shared.system.smartspace.ISysuiUnlockAnimationController");
    }

    public abstract void onLauncherSmartspaceStateUpdated(SmartspaceState smartspaceState);

    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        ILauncherUnlockAnimationController$Stub$Proxy iLauncherUnlockAnimationController$Stub$Proxy;
        if (i >= 1 && i <= 16777215) {
            parcel.enforceInterface("com.android.systemui.shared.system.smartspace.ISysuiUnlockAnimationController");
        }
        if (i == 1598968902) {
            parcel2.writeString("com.android.systemui.shared.system.smartspace.ISysuiUnlockAnimationController");
            return true;
        }
        if (i != 1) {
            if (i != 2) {
                return super.onTransact(i, parcel, parcel2, i2);
            }
            SmartspaceState smartspaceState = (SmartspaceState) parcel.readTypedObject(SmartspaceState.CREATOR);
            parcel.enforceNoDataAvail();
            onLauncherSmartspaceStateUpdated(smartspaceState);
            return true;
        }
        String string = parcel.readString();
        IBinder strongBinder = parcel.readStrongBinder();
        if (strongBinder == null) {
            iLauncherUnlockAnimationController$Stub$Proxy = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.android.systemui.shared.system.smartspace.ILauncherUnlockAnimationController");
            if (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof ILauncherUnlockAnimationController$Stub$Proxy)) {
                ILauncherUnlockAnimationController$Stub$Proxy iLauncherUnlockAnimationController$Stub$Proxy2 = new ILauncherUnlockAnimationController$Stub$Proxy();
                iLauncherUnlockAnimationController$Stub$Proxy2.mRemote = strongBinder;
                iLauncherUnlockAnimationController$Stub$Proxy = iLauncherUnlockAnimationController$Stub$Proxy2;
            } else {
                iLauncherUnlockAnimationController$Stub$Proxy = (ILauncherUnlockAnimationController$Stub$Proxy) iInterfaceQueryLocalInterface;
            }
        }
        parcel.enforceNoDataAvail();
        setLauncherUnlockController(string, iLauncherUnlockAnimationController$Stub$Proxy);
        return true;
    }

    public abstract void setLauncherUnlockController(String str, ILauncherUnlockAnimationController$Stub$Proxy iLauncherUnlockAnimationController$Stub$Proxy);

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }
}
