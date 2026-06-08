package androidx.room;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.util.Log;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class MultiInstanceInvalidationClient$serviceConnection$1 implements ServiceConnection {
    public /* synthetic */ MultiInstanceInvalidationClient this$0;

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        IMultiInstanceInvalidationService iMultiInstanceInvalidationService;
        MultiInstanceInvalidationClient multiInstanceInvalidationClient = this.this$0;
        int i = MultiInstanceInvalidationService$binder$1.$r8$clinit;
        if (iBinder == null) {
            iMultiInstanceInvalidationService = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(IMultiInstanceInvalidationService.DESCRIPTOR);
            if (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IMultiInstanceInvalidationService)) {
                IMultiInstanceInvalidationService$Stub$Proxy iMultiInstanceInvalidationService$Stub$Proxy = new IMultiInstanceInvalidationService$Stub$Proxy();
                iMultiInstanceInvalidationService$Stub$Proxy.mRemote = iBinder;
                iMultiInstanceInvalidationService = iMultiInstanceInvalidationService$Stub$Proxy;
            } else {
                iMultiInstanceInvalidationService = (IMultiInstanceInvalidationService) iInterfaceQueryLocalInterface;
            }
        }
        multiInstanceInvalidationClient.invalidationService = iMultiInstanceInvalidationService;
        MultiInstanceInvalidationClient multiInstanceInvalidationClient2 = this.this$0;
        try {
            IMultiInstanceInvalidationService iMultiInstanceInvalidationService2 = multiInstanceInvalidationClient2.invalidationService;
            if (iMultiInstanceInvalidationService2 != null) {
                multiInstanceInvalidationClient2.clientId = iMultiInstanceInvalidationService2.registerCallback(multiInstanceInvalidationClient2.invalidationCallback, multiInstanceInvalidationClient2.name);
            }
        } catch (RemoteException e) {
            Log.w("ROOM", "Cannot register multi-instance invalidation callback", e);
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        this.this$0.invalidationService = null;
    }
}
