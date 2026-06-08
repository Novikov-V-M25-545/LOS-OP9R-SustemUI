package com.android.wm.shell.dagger;

import android.util.SparseArray;
import com.android.wm.shell.RootDisplayAreaOrganizer;
import com.android.wm.shell.RootDisplayAreaOrganizer$$ExternalSyntheticLambda0;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.sysui.ShellInit;
import dagger.internal.Provider;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class WMShellBaseModule_ProvideRootDisplayAreaOrganizerFactory implements Provider {
    public static RootDisplayAreaOrganizer provideRootDisplayAreaOrganizer(ShellExecutor shellExecutor, ShellInit shellInit) {
        RootDisplayAreaOrganizer rootDisplayAreaOrganizer = new RootDisplayAreaOrganizer(shellExecutor);
        rootDisplayAreaOrganizer.mDisplayAreasInfo = new SparseArray();
        rootDisplayAreaOrganizer.mLeashes = new SparseArray();
        RootDisplayAreaOrganizer$$ExternalSyntheticLambda0 rootDisplayAreaOrganizer$$ExternalSyntheticLambda0 = new RootDisplayAreaOrganizer$$ExternalSyntheticLambda0();
        rootDisplayAreaOrganizer$$ExternalSyntheticLambda0.f$0 = rootDisplayAreaOrganizer;
        VarHandle.storeStoreFence();
        shellInit.addInitCallback(rootDisplayAreaOrganizer$$ExternalSyntheticLambda0, rootDisplayAreaOrganizer);
        VarHandle.storeStoreFence();
        return rootDisplayAreaOrganizer;
    }
}
