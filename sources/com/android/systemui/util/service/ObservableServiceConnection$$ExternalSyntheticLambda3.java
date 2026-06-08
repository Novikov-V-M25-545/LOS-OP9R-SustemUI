package com.android.systemui.util.service;

import android.os.IBinder;
import android.os.IInterface;
import android.util.Log;
import com.android.systemui.dagger.DaggerReferenceGlobalRootComponent;
import com.android.systemui.dreams.homecontrols.service.HomeControlsRemoteProxy;
import com.android.systemui.dreams.homecontrols.shared.IHomeControlsRemoteProxy;
import com.android.systemui.dreams.homecontrols.shared.IHomeControlsRemoteProxy$Stub$Proxy;
import com.android.systemui.dreams.homecontrols.system.HomeControlsRemoteServiceBinder;
import com.android.systemui.util.service.ObservableServiceConnection;
import java.lang.invoke.VarHandle;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ObservableServiceConnection$$ExternalSyntheticLambda3 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ObservableServiceConnection f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ ObservableServiceConnection$$ExternalSyntheticLambda3(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        IHomeControlsRemoteProxy iHomeControlsRemoteProxy;
        int i = 0;
        switch (this.$r8$classId) {
            case 0:
                ObservableServiceConnection observableServiceConnection = this.f$0;
                ObservableServiceConnection.Callback callback = (ObservableServiceConnection.Callback) this.f$1;
                ArrayList arrayList = observableServiceConnection.mCallbacks;
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    if (((WeakReference) obj).get() == callback) {
                        break;
                    }
                }
                observableServiceConnection.mCallbacks.add(new WeakReference(callback));
                HomeControlsRemoteProxy homeControlsRemoteProxy = observableServiceConnection.mProxy;
                if (homeControlsRemoteProxy != null) {
                    callback.onConnected(homeControlsRemoteProxy);
                } else if (observableServiceConnection.mLastDisconnectReason.isPresent()) {
                    callback.onDisconnected(((Integer) observableServiceConnection.mLastDisconnectReason.get()).intValue());
                }
                break;
            case 1:
                ObservableServiceConnection observableServiceConnection2 = this.f$0;
                ObservableServiceConnection.Callback callback2 = (ObservableServiceConnection.Callback) this.f$1;
                ArrayList arrayList2 = observableServiceConnection2.mCallbacks;
                ObservableServiceConnection$$ExternalSyntheticLambda12 observableServiceConnection$$ExternalSyntheticLambda12 = new ObservableServiceConnection$$ExternalSyntheticLambda12();
                observableServiceConnection$$ExternalSyntheticLambda12.f$0 = callback2;
                VarHandle.storeStoreFence();
                arrayList2.removeIf(observableServiceConnection$$ExternalSyntheticLambda12);
                break;
            default:
                ObservableServiceConnection observableServiceConnection3 = this.f$0;
                IBinder iBinder = (IBinder) this.f$1;
                if (ObservableServiceConnection.DEBUG) {
                    Log.d("ObservableSvcConn", "onServiceConnected");
                }
                DaggerReferenceGlobalRootComponent.HomeControlsRemoteServiceComponentImpl.SwitchingProvider.AnonymousClass1 anonymousClass1 = observableServiceConnection3.mTransformer.$factory;
                int i2 = HomeControlsRemoteServiceBinder.$r8$clinit;
                if (iBinder == null) {
                    iHomeControlsRemoteProxy = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.android.systemui.dreams.homecontrols.shared.IHomeControlsRemoteProxy");
                    if (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IHomeControlsRemoteProxy)) {
                        IHomeControlsRemoteProxy$Stub$Proxy iHomeControlsRemoteProxy$Stub$Proxy = new IHomeControlsRemoteProxy$Stub$Proxy();
                        iHomeControlsRemoteProxy$Stub$Proxy.mRemote = iBinder;
                        iHomeControlsRemoteProxy = iHomeControlsRemoteProxy$Stub$Proxy;
                    } else {
                        iHomeControlsRemoteProxy = (IHomeControlsRemoteProxy) iInterfaceQueryLocalInterface;
                    }
                }
                observableServiceConnection3.mProxy = anonymousClass1.create(iHomeControlsRemoteProxy);
                ObservableServiceConnection$$ExternalSyntheticLambda5 observableServiceConnection$$ExternalSyntheticLambda5 = new ObservableServiceConnection$$ExternalSyntheticLambda5(0);
                observableServiceConnection$$ExternalSyntheticLambda5.f$0 = observableServiceConnection3;
                VarHandle.storeStoreFence();
                observableServiceConnection3.applyToCallbacksLocked(observableServiceConnection$$ExternalSyntheticLambda5);
                break;
        }
    }
}
