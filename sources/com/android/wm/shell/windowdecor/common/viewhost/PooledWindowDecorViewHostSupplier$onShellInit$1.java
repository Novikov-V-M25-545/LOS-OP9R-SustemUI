package com.android.wm.shell.windowdecor.common.viewhost;

import android.util.Pools;
import android.view.SurfaceControl;
import com.android.wm.shell.common.DisplayController;
import kotlinx.coroutines.BuildersKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class PooledWindowDecorViewHostSupplier$onShellInit$1 implements DisplayController.OnDisplaysChangedListener {
    public /* synthetic */ PooledWindowDecorViewHostSupplier this$0;

    @Override // com.android.wm.shell.common.DisplayController.OnDisplaysChangedListener
    public final void onDisplayAdded(int i) {
        PooledWindowDecorViewHostSupplier pooledWindowDecorViewHostSupplier = this.this$0;
        int i2 = pooledWindowDecorViewHostSupplier.preWarmSize;
        if (pooledWindowDecorViewHostSupplier.displayPools.containsKey(Integer.valueOf(i))) {
            return;
        }
        pooledWindowDecorViewHostSupplier.displayPools.put(Integer.valueOf(i), new Pools.SynchronizedPool(pooledWindowDecorViewHostSupplier.maxPoolSize));
        if (i2 <= 0 || !pooledWindowDecorViewHostSupplier.desktopState.isDesktopModeSupportedOnDisplay(i)) {
            return;
        }
        BuildersKt.launch$default(pooledWindowDecorViewHostSupplier.mainScope, null, null, new PooledWindowDecorViewHostSupplier$preWarmViewHosts$1(pooledWindowDecorViewHostSupplier, i, i2, null), 3);
    }

    @Override // com.android.wm.shell.common.DisplayController.OnDisplaysChangedListener
    public final void onDisplayRemoved(int i) {
        Pools.Pool pool = (Pools.Pool) this.this$0.displayPools.remove(Integer.valueOf(i));
        WindowDecorViewHost windowDecorViewHost = pool != null ? (WindowDecorViewHost) pool.acquire() : null;
        SurfaceControl.Transaction transaction = new SurfaceControl.Transaction();
        while (windowDecorViewHost != null) {
            windowDecorViewHost.release(transaction);
            windowDecorViewHost = pool != null ? (WindowDecorViewHost) pool.acquire() : null;
        }
        transaction.apply();
    }
}
