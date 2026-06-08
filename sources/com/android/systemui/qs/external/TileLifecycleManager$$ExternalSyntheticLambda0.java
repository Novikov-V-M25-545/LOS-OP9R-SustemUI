package com.android.systemui.qs.external;

import android.app.ActivityManager;
import android.util.Log;
import com.android.systemui.util.concurrency.DelayableExecutor;
import com.android.systemui.util.time.impl.SystemClockImpl;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class TileLifecycleManager$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ TileLifecycleManager f$0;

    public /* synthetic */ TileLifecycleManager$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // java.lang.Runnable
    public final void run() {
        long j;
        int i = this.$r8$classId;
        int i2 = 1;
        TileLifecycleManager tileLifecycleManager = this.f$0;
        switch (i) {
            case 0:
                if (tileLifecycleManager.mBound.get()) {
                    if (tileLifecycleManager.mDebug) {
                        Log.d("TileLifecycleManager", "Trying to rebind " + tileLifecycleManager.mIntent.getComponent());
                    }
                    tileLifecycleManager.setBindService(true);
                }
                break;
            case 1:
                if (tileLifecycleManager.mBound.get()) {
                    tileLifecycleManager.setBindService(true);
                }
                tileLifecycleManager.isDeathRebindScheduled.set(false);
                break;
            case 2:
                if (tileLifecycleManager.mIsBound.get()) {
                    if (tileLifecycleManager.mDebug) {
                        Log.d("TileLifecycleManager", "handleDeath " + tileLifecycleManager.mIntent.getComponent());
                    }
                    tileLifecycleManager.unbindService();
                    if (tileLifecycleManager.mBound.get() && tileLifecycleManager.checkComponentState() && tileLifecycleManager.isDeathRebindScheduled.compareAndSet(false, true)) {
                        DelayableExecutor delayableExecutor = tileLifecycleManager.mExecutor;
                        TileLifecycleManager$$ExternalSyntheticLambda0 tileLifecycleManager$$ExternalSyntheticLambda0 = new TileLifecycleManager$$ExternalSyntheticLambda0(i2);
                        tileLifecycleManager$$ExternalSyntheticLambda0.f$0 = tileLifecycleManager;
                        VarHandle.storeStoreFence();
                        ((SystemClockImpl) tileLifecycleManager.mSystemClock).getClass();
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
                        tileLifecycleManager.mActivityManager.getMemoryInfo(memoryInfo);
                        if (memoryInfo.lowMemory) {
                            j = 20000;
                        } else {
                            j = (!tileLifecycleManager.isActiveTile() || (jCurrentTimeMillis - tileLifecycleManager.mLastRebind < 5000)) ? 5000L : 1000L;
                            tileLifecycleManager.mLastRebind = jCurrentTimeMillis;
                        }
                        if (tileLifecycleManager.mDebug) {
                            Log.i("TileLifecycleManager", "Rebinding with a delay=" + j + " - " + tileLifecycleManager.mIntent.getComponent());
                        }
                        delayableExecutor.executeDelayed(tileLifecycleManager$$ExternalSyntheticLambda0, j);
                        break;
                    }
                }
                break;
            case 3:
                tileLifecycleManager.mUnbindImmediate.set(true);
                tileLifecycleManager.setBindService(true);
                break;
            default:
                if (tileLifecycleManager.mUnbindImmediate.get()) {
                    tileLifecycleManager.mUnbindImmediate.set(false);
                    tileLifecycleManager.setBindService(false);
                }
                break;
        }
    }
}
