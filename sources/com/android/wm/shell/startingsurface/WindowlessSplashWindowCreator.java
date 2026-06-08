package com.android.wm.shell.startingsurface;

import android.graphics.Rect;
import android.view.SurfaceControl;
import android.view.SurfaceControlViewHost;
import android.window.SplashScreenView;
import android.window.StartingWindowRemovalInfo;
import com.android.wm.shell.shared.TransactionPool;
import com.android.wm.shell.startingsurface.StartingSurfaceDrawer;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class WindowlessSplashWindowCreator extends AbsSplashWindowCreator {
    public TransactionPool mTransactionPool;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class SplashWindowRecord extends StartingSurfaceDrawer.StartingWindowRecord {
        public SurfaceControl mChildSurface;
        public long mCreateTime;
        public SplashScreenView mSplashView;
        public SurfaceControlViewHost mViewHost;
        public /* synthetic */ WindowlessSplashWindowCreator this$0;

        public final void release() {
            WindowlessSplashWindowCreator windowlessSplashWindowCreator = this.this$0;
            if (this.mChildSurface != null) {
                SurfaceControl.Transaction transactionAcquire = windowlessSplashWindowCreator.mTransactionPool.acquire();
                transactionAcquire.remove(this.mChildSurface).apply();
                windowlessSplashWindowCreator.mTransactionPool.release(transactionAcquire);
                this.mChildSurface = null;
            }
            SurfaceControlViewHost surfaceControlViewHost = this.mViewHost;
            if (surfaceControlViewHost != null) {
                surfaceControlViewHost.release();
                this.mViewHost = null;
            }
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
        @Override // com.android.wm.shell.startingsurface.StartingSurfaceDrawer.StartingWindowRecord
        public final boolean removeIfPossible(StartingWindowRemovalInfo startingWindowRemovalInfo, boolean z) {
            if (z) {
                release();
                return true;
            }
            SplashscreenContentDrawer splashscreenContentDrawer = this.this$0.mSplashscreenContentDrawer;
            SplashScreenView splashScreenView = this.mSplashView;
            SurfaceControl surfaceControl = startingWindowRemovalInfo.windowAnimationLeash;
            Rect rect = startingWindowRemovalInfo.mainFrame;
            WindowlessSplashWindowCreator$SplashWindowRecord$$ExternalSyntheticLambda0 windowlessSplashWindowCreator$SplashWindowRecord$$ExternalSyntheticLambda0 = new WindowlessSplashWindowCreator$SplashWindowRecord$$ExternalSyntheticLambda0();
            windowlessSplashWindowCreator$SplashWindowRecord$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            splashscreenContentDrawer.applyExitAnimation(splashScreenView, surfaceControl, rect, windowlessSplashWindowCreator$SplashWindowRecord$$ExternalSyntheticLambda0, this.mCreateTime, 0.0f);
            return true;
        }
    }
}
