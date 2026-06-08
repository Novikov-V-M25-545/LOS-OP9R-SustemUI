package com.android.wm.shell.dagger;

import android.content.Context;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.common.SyncTransactionQueue;
import com.android.wm.shell.compatui.impl.DefaultCompatUIComponentFactory;
import dagger.internal.Provider;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class WMShellBaseModule_ProvideCompatUIComponentFactoryFactory implements Provider {
    public static DefaultCompatUIComponentFactory provideCompatUIComponentFactory(Context context, SyncTransactionQueue syncTransactionQueue, DisplayController displayController) {
        DefaultCompatUIComponentFactory defaultCompatUIComponentFactory = new DefaultCompatUIComponentFactory();
        VarHandle.storeStoreFence();
        return defaultCompatUIComponentFactory;
    }
}
