package com.android.wm.shell.dagger;

import android.util.SparseArray;
import com.android.wm.shell.desktopmode.desktopwallpaperactivity.DesktopWallpaperActivityTokenProvider;
import dagger.internal.Provider;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class WMShellModule_ProvideDesktopWallpaperActivityTokenProviderFactory implements Provider {
    public static DesktopWallpaperActivityTokenProvider provideDesktopWallpaperActivityTokenProvider() {
        DesktopWallpaperActivityTokenProvider desktopWallpaperActivityTokenProvider = new DesktopWallpaperActivityTokenProvider();
        desktopWallpaperActivityTokenProvider.wallpaperActivityTokenByDisplayId = new SparseArray();
        VarHandle.storeStoreFence();
        return desktopWallpaperActivityTokenProvider;
    }
}
