package com.android.wm.shell.dagger;

import android.content.Context;
import android.util.SparseArray;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.apptoweb.AppToWebGenericLinksParser;
import com.android.wm.shell.apptoweb.AppToWebRepositoryImpl;
import com.android.wm.shell.apptoweb.AssistContentRequester;
import com.android.wm.shell.sysui.ShellInit;
import dagger.internal.Provider;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class WMShellModule_ProvideAppToWebRepositoryImplFactory implements Provider {
    public static AppToWebRepositoryImpl provideAppToWebRepositoryImpl(Context context, AssistContentRequester assistContentRequester, AppToWebGenericLinksParser appToWebGenericLinksParser, ShellTaskOrganizer shellTaskOrganizer, ShellInit shellInit) {
        AppToWebRepositoryImpl appToWebRepositoryImpl = new AppToWebRepositoryImpl();
        appToWebRepositoryImpl.context = context;
        appToWebRepositoryImpl.assistContentRequester = assistContentRequester;
        appToWebRepositoryImpl.genericLinksParser = appToWebGenericLinksParser;
        appToWebRepositoryImpl.appToWebDataByTask = new SparseArray();
        AppToWebRepositoryImpl.AnonymousClass1 anonymousClass1 = new AppToWebRepositoryImpl.AnonymousClass1();
        anonymousClass1.$shellTaskOrganizer = shellTaskOrganizer;
        anonymousClass1.this$0 = appToWebRepositoryImpl;
        VarHandle.storeStoreFence();
        shellInit.addInitCallback(anonymousClass1, appToWebRepositoryImpl);
        VarHandle.storeStoreFence();
        return appToWebRepositoryImpl;
    }
}
