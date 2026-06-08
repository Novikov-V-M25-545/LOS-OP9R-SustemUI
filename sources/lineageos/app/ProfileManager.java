package lineageos.app;

import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.os.ServiceManager;
import java.util.UUID;
import lineageos.app.IProfileManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ProfileManager {
    public static ProfileManager sProfileManagerInstance;
    public static IProfileManager sService;

    static {
        UUID.fromString("00000000-0000-0000-0000-000000000000");
    }

    public static IProfileManager getService() throws RemoteException {
        IProfileManager iProfileManager;
        IProfileManager iProfileManager2 = sService;
        if (iProfileManager2 != null) {
            return iProfileManager2;
        }
        IBinder service = ServiceManager.getService("profile");
        int i = IProfileManager.Stub.$r8$clinit;
        if (service == null) {
            iProfileManager = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = service.queryLocalInterface("lineageos.app.IProfileManager");
            if (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IProfileManager)) {
                IProfileManager.Stub.Proxy proxy = new IProfileManager.Stub.Proxy();
                proxy.mRemote = service;
                iProfileManager = proxy;
            } else {
                iProfileManager = (IProfileManager) iInterfaceQueryLocalInterface;
            }
        }
        sService = iProfileManager;
        if (iProfileManager != null) {
            return iProfileManager;
        }
        throw new RemoteException("Couldn't get profile on binder");
    }
}
