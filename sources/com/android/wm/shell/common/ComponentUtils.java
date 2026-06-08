package com.android.wm.shell.common;

import android.content.ComponentName;
import android.content.Intent;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ComponentUtils {
    public static final String getPackageName(Intent intent) {
        ComponentName component;
        String packageName;
        if (intent != null && (component = intent.getComponent()) != null && (packageName = component.getPackageName()) != null) {
            return packageName;
        }
        if (intent != null) {
            return intent.getPackage();
        }
        return null;
    }
}
