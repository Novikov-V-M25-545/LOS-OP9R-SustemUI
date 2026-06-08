package com.android.systemui.unfold.progress;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import com.android.systemui.unfold.UnfoldTransitionProgressProvider;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class UnfoldTransitionProgressForwarder extends Binder implements UnfoldTransitionProgressProvider.TransitionProgressListener, IInterface {
    public IUnfoldTransitionListener$Stub$Proxy remoteListener;

    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        IUnfoldTransitionListener$Stub$Proxy iUnfoldTransitionListener$Stub$Proxy;
        if (i >= 1 && i <= 16777215) {
            parcel.enforceInterface("com.android.systemui.unfold.progress.IUnfoldAnimation");
        }
        if (i == 1598968902) {
            parcel2.writeString("com.android.systemui.unfold.progress.IUnfoldAnimation");
            return true;
        }
        if (i != 1) {
            return super.onTransact(i, parcel, parcel2, i2);
        }
        IBinder strongBinder = parcel.readStrongBinder();
        if (strongBinder == null) {
            iUnfoldTransitionListener$Stub$Proxy = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.android.systemui.unfold.progress.IUnfoldTransitionListener");
            if (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IUnfoldTransitionListener$Stub$Proxy)) {
                IUnfoldTransitionListener$Stub$Proxy iUnfoldTransitionListener$Stub$Proxy2 = new IUnfoldTransitionListener$Stub$Proxy();
                iUnfoldTransitionListener$Stub$Proxy2.mRemote = strongBinder;
                iUnfoldTransitionListener$Stub$Proxy = iUnfoldTransitionListener$Stub$Proxy2;
            } else {
                iUnfoldTransitionListener$Stub$Proxy = (IUnfoldTransitionListener$Stub$Proxy) iInterfaceQueryLocalInterface;
            }
        }
        parcel.enforceNoDataAvail();
        this.remoteListener = iUnfoldTransitionListener$Stub$Proxy;
        return true;
    }

    @Override // com.android.systemui.unfold.UnfoldTransitionProgressProvider.TransitionProgressListener
    public final void onTransitionFinished() {
        try {
            Log.d("UnfoldTransitionProgressForwarder", "onTransitionFinished");
            IUnfoldTransitionListener$Stub$Proxy iUnfoldTransitionListener$Stub$Proxy = this.remoteListener;
            if (iUnfoldTransitionListener$Stub$Proxy != null) {
                Parcel parcelObtain = Parcel.obtain(iUnfoldTransitionListener$Stub$Proxy.mRemote);
                try {
                    parcelObtain.writeInterfaceToken("com.android.systemui.unfold.progress.IUnfoldTransitionListener");
                    iUnfoldTransitionListener$Stub$Proxy.mRemote.transact(4, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }
        } catch (RemoteException e) {
            Log.e("UnfoldTransitionProgressForwarder", "Failed call onTransitionFinished", e);
        }
    }

    @Override // com.android.systemui.unfold.UnfoldTransitionProgressProvider.TransitionProgressListener
    public final void onTransitionProgress(float f) {
        try {
            IUnfoldTransitionListener$Stub$Proxy iUnfoldTransitionListener$Stub$Proxy = this.remoteListener;
            if (iUnfoldTransitionListener$Stub$Proxy != null) {
                Parcel parcelObtain = Parcel.obtain(iUnfoldTransitionListener$Stub$Proxy.mRemote);
                try {
                    parcelObtain.writeInterfaceToken("com.android.systemui.unfold.progress.IUnfoldTransitionListener");
                    parcelObtain.writeFloat(f);
                    iUnfoldTransitionListener$Stub$Proxy.mRemote.transact(3, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }
        } catch (RemoteException e) {
            Log.e("UnfoldTransitionProgressForwarder", "Failed call onTransitionProgress", e);
        }
    }

    @Override // com.android.systemui.unfold.UnfoldTransitionProgressProvider.TransitionProgressListener
    public final void onTransitionStarted() {
        try {
            Log.d("UnfoldTransitionProgressForwarder", "onTransitionStarted");
            IUnfoldTransitionListener$Stub$Proxy iUnfoldTransitionListener$Stub$Proxy = this.remoteListener;
            if (iUnfoldTransitionListener$Stub$Proxy != null) {
                Parcel parcelObtain = Parcel.obtain(iUnfoldTransitionListener$Stub$Proxy.mRemote);
                try {
                    parcelObtain.writeInterfaceToken("com.android.systemui.unfold.progress.IUnfoldTransitionListener");
                    iUnfoldTransitionListener$Stub$Proxy.mRemote.transact(2, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }
        } catch (RemoteException e) {
            Log.e("UnfoldTransitionProgressForwarder", "Failed call onTransitionStarted", e);
        }
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }
}
