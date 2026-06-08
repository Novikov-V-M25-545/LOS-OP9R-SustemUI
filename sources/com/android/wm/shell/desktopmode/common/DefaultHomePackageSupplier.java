package com.android.wm.shell.desktopmode.common;

import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;
import java.util.ArrayList;
import java.util.function.Supplier;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DefaultHomePackageSupplier extends BroadcastReceiver implements Supplier {
    public Context context;
    public String defaultHomePackage;
    public boolean isSetupWizard;
    public Handler mainHandler;

    /* JADX INFO: renamed from: com.android.wm.shell.desktopmode.common.DefaultHomePackageSupplier$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ DefaultHomePackageSupplier this$0;

        @Override // java.lang.Runnable
        public final void run() {
            DefaultHomePackageSupplier defaultHomePackageSupplier = this.this$0;
            defaultHomePackageSupplier.context.registerReceiver(defaultHomePackageSupplier, new IntentFilter("android.intent.action.ACTION_PREFERRED_ACTIVITY_CHANGED"), null, defaultHomePackageSupplier.mainHandler);
        }
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        if (this.isSetupWizard) {
            return null;
        }
        String str = this.defaultHomePackage;
        return str == null ? updateDefaultHomePackage() : str;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        updateDefaultHomePackage();
    }

    public final String updateDefaultHomePackage() {
        ComponentName homeActivities = this.context.getPackageManager().getHomeActivities(new ArrayList());
        String packageName = homeActivities != null ? homeActivities.getPackageName() : null;
        this.defaultHomePackage = packageName;
        this.isSetupWizard = (packageName == null || this.context.getPackageManager().resolveActivity(new Intent().setPackage(this.defaultHomePackage).addCategory("android.intent.category.SETUP_WIZARD"), 1048576) == null) ? false : true;
        return this.defaultHomePackage;
    }
}
