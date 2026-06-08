package com.android.wm.shell.dagger;

import android.content.Context;
import android.os.Handler;
import com.android.internal.policy.DesktopModeCompatPolicy;
import com.android.wm.shell.desktopmode.common.DefaultHomePackageSupplier;
import com.android.wm.shell.sysui.ShellInit;
import dagger.internal.Provider;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class WMShellBaseModule_ProvideDesktopModeCompatPolicyFactory implements Provider {
    public static DesktopModeCompatPolicy provideDesktopModeCompatPolicy(Context context, ShellInit shellInit, Handler handler) {
        DesktopModeCompatPolicy desktopModeCompatPolicy = new DesktopModeCompatPolicy(context);
        DefaultHomePackageSupplier defaultHomePackageSupplier = new DefaultHomePackageSupplier();
        defaultHomePackageSupplier.context = context;
        defaultHomePackageSupplier.mainHandler = handler;
        DefaultHomePackageSupplier.AnonymousClass1 anonymousClass1 = new DefaultHomePackageSupplier.AnonymousClass1();
        anonymousClass1.this$0 = defaultHomePackageSupplier;
        VarHandle.storeStoreFence();
        shellInit.addInitCallback(anonymousClass1, defaultHomePackageSupplier);
        VarHandle.storeStoreFence();
        desktopModeCompatPolicy.setDefaultHomePackageSupplier(defaultHomePackageSupplier);
        return desktopModeCompatPolicy;
    }
}
