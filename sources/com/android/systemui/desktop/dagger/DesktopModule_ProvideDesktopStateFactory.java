package com.android.systemui.desktop.dagger;

import android.content.Context;
import com.android.wm.shell.shared.desktopmode.DesktopStateImpl;
import dagger.internal.Provider;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class DesktopModule_ProvideDesktopStateFactory implements Provider {
    public static DesktopStateImpl provideDesktopState(DesktopModule desktopModule, Context context) {
        desktopModule.getClass();
        return new DesktopStateImpl(context);
    }
}
