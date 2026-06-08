package com.android.wm.shell.common;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import com.android.internal.protolog.ProtoLog;
import com.android.systemui.deviceentry.data.repository.FaceWakeUpTriggersConfigImpl$$ExternalSyntheticOutline0;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.sysui.ShellCommandHandler;
import java.io.PrintWriter;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MultiInstanceHelper implements ShellCommandHandler.ShellCommandActionHandler {
    public Context context;
    public PackageManager packageManager;
    public ShellCommandHandler shellCommandHandler;
    public String[] staticAppsSupportingMultiInstance;

    /* JADX INFO: renamed from: com.android.wm.shell.common.MultiInstanceHelper$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final /* synthetic */ class AnonymousClass1 implements Runnable {
        public /* synthetic */ MultiInstanceHelper $tmp0;

        @Override // java.lang.Runnable
        public final void run() {
            MultiInstanceHelper multiInstanceHelper = this.$tmp0;
            multiInstanceHelper.shellCommandHandler.addCommandCallback("multi-instance", multiInstanceHelper, multiInstanceHelper);
        }
    }

    public static final boolean samePackage(String str, int i, int i2, String str2) {
        return str != null && str.equals(str2) && i == i2;
    }

    @Override // com.android.wm.shell.sysui.ShellCommandHandler.ShellCommandActionHandler
    public final boolean onShellCommand(PrintWriter printWriter, String[] strArr) {
        if (printWriter == null || strArr == null || strArr.length == 0 || !Intrinsics.areEqual(strArr[0], "list")) {
            return false;
        }
        printWriter.println("Static allow list (for all users):");
        for (String str : this.staticAppsSupportingMultiInstance) {
            printWriter.println("  " + str);
        }
        List<PackageManager.Property> listSortedWith = CollectionsKt.sortedWith(CollectionsKt.plus((Iterable) this.packageManager.queryActivityProperty("android.window.PROPERTY_SUPPORTS_MULTI_INSTANCE_SYSTEM_UI"), (Collection) this.packageManager.queryApplicationProperty("android.window.PROPERTY_SUPPORTS_MULTI_INSTANCE_SYSTEM_UI")), new MultiInstanceHelper$dumpSupportedApps$appsWithProperty$1());
        if (listSortedWith.isEmpty()) {
            return true;
        }
        printWriter.println("Apps (User " + this.context.getUserId() + "):");
        for (PackageManager.Property property : listSortedWith) {
            if (property.isBoolean() && property.getBoolean()) {
                if (property.getClassName() != null) {
                    printWriter.println("  " + property.getPackageName() + "/" + property.getClassName());
                } else {
                    FaceWakeUpTriggersConfigImpl$$ExternalSyntheticOutline0.m(printWriter, "  ", property.getPackageName());
                }
            }
        }
        return true;
    }

    @Override // com.android.wm.shell.sysui.ShellCommandHandler.ShellCommandActionHandler
    public final void printShellCommandHelp(String str, PrintWriter printWriter) {
        printWriter.println("    list");
        printWriter.println("       Lists all the packages that support the multiinstance property");
    }

    public final boolean supportsMultiInstanceSplit(int i, ComponentName componentName) {
        PackageManager.Property propertyAsUser;
        if (componentName != null && componentName.getPackageName() != null) {
            String packageName = componentName.getPackageName();
            for (String str : this.staticAppsSupportingMultiInstance) {
                if (Intrinsics.areEqual(str, packageName)) {
                    ProtoLog.v(ShellProtoLogGroup.WM_SHELL, "application=%s in allowlist supports multi-instance", new Object[]{packageName});
                    return true;
                }
            }
            try {
                propertyAsUser = this.packageManager.getPropertyAsUser("android.window.PROPERTY_SUPPORTS_MULTI_INSTANCE_SYSTEM_UI", componentName.getPackageName(), componentName.getClassName(), i);
            } catch (PackageManager.NameNotFoundException unused) {
            }
            if (propertyAsUser.isBoolean()) {
                ProtoLog.v(ShellProtoLogGroup.WM_SHELL, "activity=%s supports multi-instance", new Object[]{componentName});
                return propertyAsUser.getBoolean();
            }
            ProtoLog.w(ShellProtoLogGroup.WM_SHELL, "Warning: property=%s for activity=%s has non-bool type=%d", new Object[]{"android.window.PROPERTY_SUPPORTS_MULTI_INSTANCE_SYSTEM_UI", packageName, Integer.valueOf(propertyAsUser.getType())});
            try {
                PackageManager.Property propertyAsUser2 = this.packageManager.getPropertyAsUser("android.window.PROPERTY_SUPPORTS_MULTI_INSTANCE_SYSTEM_UI", packageName, null, i);
                if (propertyAsUser2.isBoolean()) {
                    ProtoLog.v(ShellProtoLogGroup.WM_SHELL, "application=%s supports multi-instance", new Object[]{packageName});
                    return propertyAsUser2.getBoolean();
                }
                ProtoLog.w(ShellProtoLogGroup.WM_SHELL, "Warning: property=%s for application=%s has non-bool type=%d", new Object[]{"android.window.PROPERTY_SUPPORTS_MULTI_INSTANCE_SYSTEM_UI", packageName, Integer.valueOf(propertyAsUser2.getType())});
            } catch (PackageManager.NameNotFoundException unused2) {
            }
        }
        return false;
    }
}
