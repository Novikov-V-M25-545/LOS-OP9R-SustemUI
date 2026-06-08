package com.android.settingslib.core.instrumentation;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class SettingsJankMonitor$detectToggleJank$1 implements Runnable {
    public static final SettingsJankMonitor$detectToggleJank$1 INSTANCE = new SettingsJankMonitor$detectToggleJank$1();

    @Override // java.lang.Runnable
    public final void run() {
        SettingsJankMonitor.jankMonitor.end(57);
    }
}
