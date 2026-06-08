package com.android.systemui.wallet.controller;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import java.util.ArrayList;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class WalletContextualLocationsService$binder$1 extends Binder implements IInterface {
    public final /* synthetic */ WalletContextualLocationsService this$0;

    public WalletContextualLocationsService$binder$1(WalletContextualLocationsService walletContextualLocationsService) {
        this.this$0 = walletContextualLocationsService;
        attachInterface(this, "com.android.systemui.wallet.controller.IWalletContextualLocationsService");
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0054  */
    @Override // android.os.Binder
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean onTransact(int r12, android.os.Parcel r13, android.os.Parcel r14, int r15) {
        /*
            r11 = this;
            com.android.systemui.wallet.controller.WalletContextualLocationsService r0 = r11.this$0
            int r1 = com.android.systemui.wallet.controller.WalletContextualLocationsService.$r8$clinit
            r0.getClass()
            int r1 = android.os.Binder.getCallingUid()
            long r2 = android.os.Binder.clearCallingIdentity()
            android.content.pm.PackageManager r4 = r0.getPackageManager()     // Catch: java.lang.Throwable -> L31
            java.lang.String[] r1 = r4.getPackagesForUid(r1)     // Catch: java.lang.Throwable -> L31
            r4 = 0
            if (r1 == 0) goto L5c
            int r5 = r1.length     // Catch: java.lang.Throwable -> L31
            if (r5 != 0) goto L1e
            goto L5c
        L1e:
            java.lang.Class<android.app.role.RoleManager> r5 = android.app.role.RoleManager.class
            java.lang.Object r5 = r0.getSystemService(r5)     // Catch: java.lang.Throwable -> L31
            android.app.role.RoleManager r5 = (android.app.role.RoleManager) r5     // Catch: java.lang.Throwable -> L31
            if (r5 == 0) goto L33
            java.lang.String r6 = "android.app.role.SYSTEM_UI_INTELLIGENCE"
            java.util.List r5 = r5.getRoleHolders(r6)     // Catch: java.lang.Throwable -> L31
            if (r5 != 0) goto L35
            goto L33
        L31:
            r11 = move-exception
            goto L6e
        L33:
            kotlin.collections.EmptyList r5 = kotlin.collections.EmptyList.INSTANCE     // Catch: java.lang.Throwable -> L31
        L35:
            int r6 = r1.length     // Catch: java.lang.Throwable -> L31
            r7 = r4
        L37:
            if (r7 >= r6) goto L5c
            r8 = r1[r7]     // Catch: java.lang.Throwable -> L31
            boolean r9 = r5.contains(r8)     // Catch: java.lang.Throwable -> L31
            r10 = 1
            if (r9 == 0) goto L54
            android.content.pm.PackageManager r9 = r0.getPackageManager()     // Catch: java.lang.Throwable -> L31 android.content.pm.PackageManager.NameNotFoundException -> L4f
            android.content.pm.ApplicationInfo r8 = r9.getApplicationInfo(r8, r4)     // Catch: java.lang.Throwable -> L31 android.content.pm.PackageManager.NameNotFoundException -> L4f
            boolean r8 = r8.isPrivilegedApp()     // Catch: java.lang.Throwable -> L31 android.content.pm.PackageManager.NameNotFoundException -> L4f
            goto L50
        L4f:
            r8 = r4
        L50:
            if (r8 == 0) goto L54
            r8 = r10
            goto L55
        L54:
            r8 = r4
        L55:
            if (r8 == 0) goto L59
            r4 = r10
            goto L5c
        L59:
            int r7 = r7 + 1
            goto L37
        L5c:
            android.os.Binder.restoreCallingIdentity(r2)
            if (r4 == 0) goto L66
            boolean r11 = r11.onTransact$com$android$systemui$wallet$controller$IWalletContextualLocationsService$Stub(r12, r13, r14, r15)
            return r11
        L66:
            java.lang.SecurityException r11 = new java.lang.SecurityException
            java.lang.String r12 = "Caller is not allowed."
            r11.<init>(r12)
            throw r11
        L6e:
            android.os.Binder.restoreCallingIdentity(r2)
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.wallet.controller.WalletContextualLocationsService$binder$1.onTransact(int, android.os.Parcel, android.os.Parcel, int):boolean");
    }

    public final boolean onTransact$com$android$systemui$wallet$controller$IWalletContextualLocationsService$Stub(int i, Parcel parcel, Parcel parcel2, int i2) {
        IWalletCardsUpdatedListener iWalletCardsUpdatedListener;
        if (i >= 1 && i <= 16777215) {
            parcel.enforceInterface("com.android.systemui.wallet.controller.IWalletContextualLocationsService");
        }
        if (i == 1598968902) {
            parcel2.writeString("com.android.systemui.wallet.controller.IWalletContextualLocationsService");
            return true;
        }
        if (i == 1) {
            IBinder strongBinder = parcel.readStrongBinder();
            if (strongBinder == null) {
                iWalletCardsUpdatedListener = null;
            } else {
                IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.android.systemui.wallet.controller.IWalletCardsUpdatedListener");
                if (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IWalletCardsUpdatedListener)) {
                    IWalletCardsUpdatedListener$Stub$Proxy iWalletCardsUpdatedListener$Stub$Proxy = new IWalletCardsUpdatedListener$Stub$Proxy();
                    iWalletCardsUpdatedListener$Stub$Proxy.mRemote = strongBinder;
                    iWalletCardsUpdatedListener = iWalletCardsUpdatedListener$Stub$Proxy;
                } else {
                    iWalletCardsUpdatedListener = (IWalletCardsUpdatedListener) iInterfaceQueryLocalInterface;
                }
            }
            parcel.enforceNoDataAvail();
            this.this$0.addWalletCardsUpdatedListenerInternal(iWalletCardsUpdatedListener);
            parcel2.writeNoException();
        } else {
            if (i != 2) {
                return super.onTransact(i, parcel, parcel2, i2);
            }
            ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
            parcel.enforceNoDataAvail();
            this.this$0.onWalletContextualLocationsStateUpdatedInternal(arrayListCreateStringArrayList);
            parcel2.writeNoException();
        }
        return true;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }
}
