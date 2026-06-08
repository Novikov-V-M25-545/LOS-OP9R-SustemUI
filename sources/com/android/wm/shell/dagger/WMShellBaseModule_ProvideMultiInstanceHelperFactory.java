package com.android.wm.shell.dagger;

import android.content.Context;
import android.content.pm.PackageManager;
import com.android.wm.shell.R;
import com.android.wm.shell.common.MultiInstanceHelper;
import com.android.wm.shell.sysui.ShellCommandHandler;
import com.android.wm.shell.sysui.ShellInit;
import dagger.internal.Provider;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class WMShellBaseModule_ProvideMultiInstanceHelperFactory implements Provider {
    public static MultiInstanceHelper provideMultiInstanceHelper(Context context, ShellInit shellInit, ShellCommandHandler shellCommandHandler) {
        PackageManager packageManager = context.getPackageManager();
        String[] stringArray = context.getResources().getStringArray(R.array.config_appsSupportMultiInstancesSplit);
        MultiInstanceHelper multiInstanceHelper = new MultiInstanceHelper();
        multiInstanceHelper.context = context;
        multiInstanceHelper.packageManager = packageManager;
        multiInstanceHelper.staticAppsSupportingMultiInstance = stringArray;
        multiInstanceHelper.shellCommandHandler = shellCommandHandler;
        MultiInstanceHelper.AnonymousClass1 anonymousClass1 = new MultiInstanceHelper.AnonymousClass1();
        anonymousClass1.$tmp0 = multiInstanceHelper;
        VarHandle.storeStoreFence();
        shellInit.addInitCallback(anonymousClass1, multiInstanceHelper);
        VarHandle.storeStoreFence();
        return multiInstanceHelper;
    }
}
