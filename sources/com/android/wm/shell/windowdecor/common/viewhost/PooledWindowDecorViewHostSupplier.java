package com.android.wm.shell.windowdecor.common.viewhost;

import android.content.Context;
import android.os.Trace;
import android.util.Pools;
import android.view.Display;
import android.view.SurfaceControl;
import android.widget.FrameLayout;
import android.window.DesktopExperienceFlags;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.shared.desktopmode.DesktopState;
import java.lang.invoke.VarHandle;
import java.util.HashMap;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class PooledWindowDecorViewHostSupplier implements WindowDecorViewHostSupplier {
    public Context context;
    public DesktopState desktopState;
    public DisplayController displayController;
    public HashMap displayPools;
    public boolean enablePerDisplayPool;
    public CoroutineScope mainScope;
    public int maxPoolSize;
    public int nextDecorViewHostId;
    public Pools.Pool pool;
    public int preWarmSize;

    /* JADX INFO: renamed from: com.android.wm.shell.windowdecor.common.viewhost.PooledWindowDecorViewHostSupplier$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final /* synthetic */ class AnonymousClass2 implements Runnable {
        public /* synthetic */ PooledWindowDecorViewHostSupplier $tmp0;

        @Override // java.lang.Runnable
        public final void run() {
            PooledWindowDecorViewHostSupplier pooledWindowDecorViewHostSupplier = this.$tmp0;
            if (!pooledWindowDecorViewHostSupplier.enablePerDisplayPool) {
                int i = pooledWindowDecorViewHostSupplier.preWarmSize;
                if (i <= 0) {
                    return;
                }
                BuildersKt.launch$default(pooledWindowDecorViewHostSupplier.mainScope, null, null, new PooledWindowDecorViewHostSupplier$preWarmViewHosts$1(pooledWindowDecorViewHostSupplier, 0, i, null), 3);
                return;
            }
            DisplayController displayController = pooledWindowDecorViewHostSupplier.displayController;
            PooledWindowDecorViewHostSupplier$onShellInit$1 pooledWindowDecorViewHostSupplier$onShellInit$1 = new PooledWindowDecorViewHostSupplier$onShellInit$1();
            pooledWindowDecorViewHostSupplier$onShellInit$1.this$0 = pooledWindowDecorViewHostSupplier;
            VarHandle.storeStoreFence();
            displayController.addDisplayWindowListener(pooledWindowDecorViewHostSupplier$onShellInit$1);
        }
    }

    @Override // com.android.wm.shell.windowdecor.common.viewhost.WindowDecorViewHostSupplier
    public final WindowDecorViewHost acquire(Context context, Display display) {
        WindowDecorViewHost windowDecorViewHost;
        if (this.enablePerDisplayPool) {
            Pools.Pool pool = (Pools.Pool) this.displayPools.get(Integer.valueOf(display.getDisplayId()));
            windowDecorViewHost = pool != null ? (WindowDecorViewHost) pool.acquire() : null;
        } else {
            windowDecorViewHost = (WindowDecorViewHost) this.pool.acquire();
        }
        if (windowDecorViewHost != null) {
            return windowDecorViewHost;
        }
        Trace.beginSection("PooledWindowDecorViewHostSupplier#acquire-newInstance");
        CoroutineScope coroutineScope = this.mainScope;
        int i = this.nextDecorViewHostId;
        this.nextDecorViewHostId = i + 1;
        ReusableWindowDecorViewHost reusableWindowDecorViewHost = new ReusableWindowDecorViewHost(context, coroutineScope, display, i, new SurfaceControlViewHostAdapter(context, display), new FrameLayout(context));
        Trace.endSection();
        return reusableWindowDecorViewHost;
    }

    @Override // com.android.wm.shell.windowdecor.common.viewhost.WindowDecorViewHostSupplier
    public final void release(WindowDecorViewHost windowDecorViewHost, SurfaceControl.Transaction transaction) {
        if (DesktopExperienceFlags.ENABLE_CLEAR_REUSABLE_SCVH_ON_RELEASE.isTrue()) {
            windowDecorViewHost.reset();
        }
        Pools.Pool pool = this.enablePerDisplayPool ? (Pools.Pool) this.displayPools.get(Integer.valueOf(windowDecorViewHost.getDisplayId())) : this.pool;
        if (pool == null || !pool.release(windowDecorViewHost)) {
            windowDecorViewHost.release(transaction);
        }
    }
}
