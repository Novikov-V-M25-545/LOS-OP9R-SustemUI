package com.android.wm.shell.dagger;

import android.content.Context;
import android.util.Pools;
import android.window.DesktopExperienceFlags;
import android.window.DesktopModeFlags;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.shared.desktopmode.DesktopConfig;
import com.android.wm.shell.shared.desktopmode.DesktopConfigImpl;
import com.android.wm.shell.shared.desktopmode.DesktopState;
import com.android.wm.shell.sysui.ShellInit;
import com.android.wm.shell.windowdecor.common.viewhost.DefaultWindowDecorViewHostSupplier;
import com.android.wm.shell.windowdecor.common.viewhost.PooledWindowDecorViewHostSupplier;
import com.android.wm.shell.windowdecor.common.viewhost.WindowDecorViewHostSupplier;
import dagger.internal.Provider;
import java.lang.invoke.VarHandle;
import java.util.HashMap;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class WMShellModule_ProvideWindowDecorViewHostSupplierFactory implements Provider {
    public static WindowDecorViewHostSupplier provideWindowDecorViewHostSupplier(Context context, CoroutineScope coroutineScope, ShellInit shellInit, DisplayController displayController, DesktopState desktopState, DesktopConfig desktopConfig) {
        int i;
        DesktopConfigImpl desktopConfigImpl = (DesktopConfigImpl) desktopConfig;
        desktopConfigImpl.getClass();
        int i2 = 0;
        if (DesktopModeFlags.ENABLE_DESKTOP_WINDOWING_SCVH_CACHE.isTrue() && (i = desktopConfigImpl.maxTaskLimit) > 0) {
            i2 = i;
        }
        int i3 = desktopConfigImpl.windowDecorPreWarmSize;
        if (!desktopState.canEnterDesktopModeOrShowAppHandle() || i2 <= 0) {
            DefaultWindowDecorViewHostSupplier defaultWindowDecorViewHostSupplier = new DefaultWindowDecorViewHostSupplier();
            defaultWindowDecorViewHostSupplier.mainScope = coroutineScope;
            VarHandle.storeStoreFence();
            return defaultWindowDecorViewHostSupplier;
        }
        PooledWindowDecorViewHostSupplier pooledWindowDecorViewHostSupplier = new PooledWindowDecorViewHostSupplier();
        pooledWindowDecorViewHostSupplier.context = context;
        pooledWindowDecorViewHostSupplier.mainScope = coroutineScope;
        pooledWindowDecorViewHostSupplier.desktopState = desktopState;
        pooledWindowDecorViewHostSupplier.displayController = displayController;
        pooledWindowDecorViewHostSupplier.maxPoolSize = i2;
        pooledWindowDecorViewHostSupplier.preWarmSize = i3;
        pooledWindowDecorViewHostSupplier.pool = new Pools.SynchronizedPool(i2);
        pooledWindowDecorViewHostSupplier.displayPools = new HashMap();
        pooledWindowDecorViewHostSupplier.enablePerDisplayPool = DesktopExperienceFlags.ENABLE_PER_DISPLAY_WINDOW_DECOR_VIEW_HOST_POOL.isTrue();
        if (i3 > i2) {
            throw new IllegalArgumentException("Pre-warm size should not exceed pool size");
        }
        PooledWindowDecorViewHostSupplier.AnonymousClass2 anonymousClass2 = new PooledWindowDecorViewHostSupplier.AnonymousClass2();
        anonymousClass2.$tmp0 = pooledWindowDecorViewHostSupplier;
        VarHandle.storeStoreFence();
        shellInit.addInitCallback(anonymousClass2, pooledWindowDecorViewHostSupplier);
        VarHandle.storeStoreFence();
        return pooledWindowDecorViewHostSupplier;
    }
}
