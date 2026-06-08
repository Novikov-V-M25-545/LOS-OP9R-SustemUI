package com.android.wm.shell.common;

import android.content.pm.PackageManager;
import java.util.Comparator;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MultiInstanceHelper$dumpSupportedApps$appsWithProperty$1 implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        String className;
        PackageManager.Property property = (PackageManager.Property) obj;
        PackageManager.Property property2 = (PackageManager.Property) obj2;
        if (!Intrinsics.areEqual(property != null ? property.getPackageName() : null, property2 != null ? property2.getPackageName() : null)) {
            String packageName = property != null ? property.getPackageName() : null;
            packageName.getClass();
            className = property2 != null ? property2.getPackageName() : null;
            className.getClass();
            return packageName.compareTo(className);
        }
        if ((property != null ? property.getClassName() : null) != null) {
            String className2 = property.getClassName();
            className2.getClass();
            className = property2 != null ? property2.getClassName() : null;
            className.getClass();
            return className2.compareTo(className);
        }
        if ((property2 != null ? property2.getClassName() : null) == null) {
            return 0;
        }
        String className3 = property2.getClassName();
        className3.getClass();
        className = property != null ? property.getClassName() : null;
        className.getClass();
        return -className3.compareTo(className);
    }
}
