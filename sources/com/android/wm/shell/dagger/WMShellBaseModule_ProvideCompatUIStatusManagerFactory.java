package com.android.wm.shell.dagger;

import android.content.Context;
import android.window.DesktopModeFlags;
import com.android.wm.shell.compatui.CompatUIStatusManager;
import com.android.wm.shell.compatui.CompatUIStatusManager$$ExternalSyntheticLambda0;
import dagger.internal.Provider;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class WMShellBaseModule_ProvideCompatUIStatusManagerFactory implements Provider {
    public static CompatUIStatusManager provideCompatUIStatusManager(Context context) {
        if (!DesktopModeFlags.ENABLE_DESKTOP_COMPAT_UI_VISIBILITY_STATUS.isTrue()) {
            return new CompatUIStatusManager(new CompatUIStatusManager$$ExternalSyntheticLambda0());
        }
        WMShellBaseModule$$ExternalSyntheticLambda10 wMShellBaseModule$$ExternalSyntheticLambda10 = new WMShellBaseModule$$ExternalSyntheticLambda10();
        wMShellBaseModule$$ExternalSyntheticLambda10.f$0 = context;
        VarHandle.storeStoreFence();
        return new CompatUIStatusManager(wMShellBaseModule$$ExternalSyntheticLambda10);
    }
}
