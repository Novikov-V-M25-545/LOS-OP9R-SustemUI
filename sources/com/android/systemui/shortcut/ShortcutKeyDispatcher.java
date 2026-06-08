package com.android.systemui.shortcut;

import android.content.Context;
import android.os.RemoteException;
import android.view.IWindowManager;
import android.view.WindowManagerGlobal;
import com.android.systemui.CoreStartable;
import com.android.systemui.shortcut.ShortcutKeyServiceProxy.H;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ShortcutKeyDispatcher implements CoreStartable {
    public final Context mContext;
    public final ShortcutKeyServiceProxy mShortcutKeyServiceProxy;
    public final IWindowManager mWindowManagerService;

    public ShortcutKeyDispatcher(Context context) {
        ShortcutKeyServiceProxy shortcutKeyServiceProxy = new ShortcutKeyServiceProxy();
        shortcutKeyServiceProxy.mLock = new Object();
        shortcutKeyServiceProxy.mHandler = shortcutKeyServiceProxy.new H();
        shortcutKeyServiceProxy.mCallbacks = this;
        VarHandle.storeStoreFence();
        this.mShortcutKeyServiceProxy = shortcutKeyServiceProxy;
        this.mWindowManagerService = WindowManagerGlobal.getWindowManagerService();
        this.mContext = context;
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        ShortcutKeyServiceProxy shortcutKeyServiceProxy = this.mShortcutKeyServiceProxy;
        try {
            this.mWindowManagerService.registerShortcutKey(281474976710727L, shortcutKeyServiceProxy);
        } catch (RemoteException unused) {
        }
        try {
            this.mWindowManagerService.registerShortcutKey(281474976710728L, shortcutKeyServiceProxy);
        } catch (RemoteException unused2) {
        }
    }
}
