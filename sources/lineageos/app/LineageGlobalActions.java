package lineageos.app;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.ServiceManager;
import lineageos.app.ILineageGlobalActions;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class LineageGlobalActions {
    public static LineageGlobalActions sLineageGlobalActionsInstance;
    public static ILineageGlobalActions sService;

    public static ILineageGlobalActions getService() throws RemoteException {
        ILineageGlobalActions iLineageGlobalActions;
        ILineageGlobalActions iLineageGlobalActions2 = sService;
        if (iLineageGlobalActions2 != null) {
            return iLineageGlobalActions2;
        }
        IBinder service = ServiceManager.getService("lineageglobalactions");
        int i = ILineageGlobalActions.Stub.$r8$clinit;
        if (service == null) {
            iLineageGlobalActions = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = service.queryLocalInterface("lineageos.app.ILineageGlobalActions");
            if (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof ILineageGlobalActions)) {
                ILineageGlobalActions.Stub.Proxy proxy = new ILineageGlobalActions.Stub.Proxy();
                proxy.mRemote = service;
                iLineageGlobalActions = proxy;
            } else {
                iLineageGlobalActions = (ILineageGlobalActions) iInterfaceQueryLocalInterface;
            }
        }
        sService = iLineageGlobalActions;
        if (iLineageGlobalActions != null) {
            return iLineageGlobalActions;
        }
        throw new RemoteException("Couldn't get lineageglobalactions on binder");
    }

    public static String[] getUserActionsArray() {
        try {
            ILineageGlobalActions.Stub.Proxy proxy = (ILineageGlobalActions.Stub.Proxy) getService();
            Parcel parcelObtain = Parcel.obtain(proxy.mRemote);
            Parcel parcelObtain2 = Parcel.obtain();
            try {
                parcelObtain.writeInterfaceToken("lineageos.app.ILineageGlobalActions");
                proxy.mRemote.transact(3, parcelObtain, parcelObtain2, 0);
                parcelObtain2.readException();
                return parcelObtain2.createStringArray();
            } finally {
                parcelObtain2.recycle();
                parcelObtain.recycle();
            }
        } catch (RemoteException e) {
            throw e.rethrowFromSystemServer();
        }
    }
}
