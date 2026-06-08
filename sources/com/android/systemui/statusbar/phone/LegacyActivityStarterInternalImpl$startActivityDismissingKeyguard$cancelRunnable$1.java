package com.android.systemui.statusbar.phone;

import com.android.systemui.plugins.ActivityStartOptions;
import com.android.systemui.plugins.ActivityStarter;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class LegacyActivityStarterInternalImpl$startActivityDismissingKeyguard$cancelRunnable$1 implements Runnable {
    public /* synthetic */ ActivityStartOptions $options;

    @Override // java.lang.Runnable
    public final void run() {
        ActivityStarter.Callback callback = this.$options.getCallback();
        if (callback != null) {
            callback.onActivityStarted(-96);
        }
    }
}
