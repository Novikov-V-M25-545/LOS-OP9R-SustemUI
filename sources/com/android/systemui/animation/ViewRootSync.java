package com.android.systemui.animation;

import android.view.View;
import android.window.SurfaceSyncGroup;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class ViewRootSync {

    /* JADX INFO: renamed from: com.android.systemui.animation.ViewRootSync$synchronizeNextDraw$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ Function0 $then;

        @Override // java.lang.Runnable
        public final void run() {
            this.$then.invoke();
        }
    }

    public static void synchronizeNextDraw(View view, View view2, Function0 function0) {
        if (!view.isAttachedToWindow() || view.getViewRootImpl() == null || !view2.isAttachedToWindow() || view2.getViewRootImpl() == null || Intrinsics.areEqual(view.getViewRootImpl(), view2.getViewRootImpl())) {
            function0.invoke();
            return;
        }
        SurfaceSyncGroup surfaceSyncGroup = new SurfaceSyncGroup("SysUIAnimation");
        Executor mainExecutor = view.getContext().getMainExecutor();
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$then = function0;
        VarHandle.storeStoreFence();
        surfaceSyncGroup.addSyncCompleteCallback(mainExecutor, anonymousClass1);
        surfaceSyncGroup.add(view.getRootSurfaceControl(), (Runnable) null);
        surfaceSyncGroup.add(view2.getRootSurfaceControl(), (Runnable) null);
        surfaceSyncGroup.markSyncReady();
    }
}
