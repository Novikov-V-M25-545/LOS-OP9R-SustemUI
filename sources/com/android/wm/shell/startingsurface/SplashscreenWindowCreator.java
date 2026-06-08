package com.android.wm.shell.startingsurface;

import android.graphics.Rect;
import android.os.IBinder;
import android.util.Slog;
import android.util.SparseArray;
import android.view.Choreographer;
import android.view.SurfaceControl;
import android.view.SurfaceControlViewHost;
import android.view.View;
import android.view.WindowManagerGlobal;
import android.window.SplashScreenView;
import android.window.StartingWindowRemovalInfo;
import com.android.internal.protolog.ProtoLogImpl_1322769534;
import com.android.internal.util.ContrastColorUtil;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.startingsurface.StartingSurfaceDrawer;
import java.lang.invoke.VarHandle;
import java.util.function.Supplier;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class SplashscreenWindowCreator extends AbsSplashWindowCreator {
    public SparseArray mAnimatedSplashScreenSurfaceHosts;
    public Choreographer mChoreographer;
    public WindowManagerGlobal mWindowManagerGlobal;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class SplashScreenViewSupplier implements Supplier {
        public boolean mIsViewSet;
        public Runnable mUiThreadInitTask;
        public SplashScreenView mView;

        @Override // java.util.function.Supplier
        public final SplashScreenView get() {
            SplashScreenView splashScreenView;
            synchronized (this) {
                while (!this.mIsViewSet) {
                    try {
                        wait();
                    } catch (InterruptedException unused) {
                    }
                }
                Runnable runnable = this.mUiThreadInitTask;
                if (runnable != null) {
                    runnable.run();
                    this.mUiThreadInitTask = null;
                }
                splashScreenView = this.mView;
            }
            return splashScreenView;
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class SplashWindowRecord extends StartingSurfaceDrawer.StartingWindowRecord {
        public IBinder mAppToken;
        public long mCreateTime;
        public View mRootView;
        public boolean mSetSplashScreen;
        public SplashScreenView mSplashView;
        public int mSuggestType;
        public /* synthetic */ SplashscreenWindowCreator this$0;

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
            SplashscreenWindowCreator splashscreenWindowCreator = this.this$0;
            View view = this.mRootView;
            if (view == null) {
                return true;
            }
            SplashScreenView splashScreenView = this.mSplashView;
            if (splashScreenView == null) {
                Slog.e("ShellStartingWindow", "Found empty splash screen, remove!");
                SplashscreenWindowCreator.m2645$$Nest$mremoveWindowInner(splashscreenWindowCreator, this.mRootView, startingWindowRemovalInfo, false);
                return true;
            }
            if (z || this.mSuggestType == 4) {
                SplashscreenWindowCreator.m2645$$Nest$mremoveWindowInner(splashscreenWindowCreator, view, startingWindowRemovalInfo, false);
            } else if (startingWindowRemovalInfo.playRevealAnimation) {
                SplashscreenContentDrawer splashscreenContentDrawer = splashscreenWindowCreator.mSplashscreenContentDrawer;
                SurfaceControl surfaceControl = startingWindowRemovalInfo.windowAnimationLeash;
                Rect rect = startingWindowRemovalInfo.mainFrame;
                SplashscreenWindowCreator$SplashWindowRecord$$ExternalSyntheticLambda0 splashscreenWindowCreator$SplashWindowRecord$$ExternalSyntheticLambda0 = new SplashscreenWindowCreator$SplashWindowRecord$$ExternalSyntheticLambda0();
                splashscreenWindowCreator$SplashWindowRecord$$ExternalSyntheticLambda0.f$0 = this;
                splashscreenWindowCreator$SplashWindowRecord$$ExternalSyntheticLambda0.f$1 = startingWindowRemovalInfo;
                VarHandle.storeStoreFence();
                splashscreenContentDrawer.applyExitAnimation(splashScreenView, surfaceControl, rect, splashscreenWindowCreator$SplashWindowRecord$$ExternalSyntheticLambda0, this.mCreateTime, startingWindowRemovalInfo.roundedCornerRadius);
            } else {
                SplashscreenWindowCreator.m2645$$Nest$mremoveWindowInner(splashscreenWindowCreator, view, startingWindowRemovalInfo, true);
            }
            return true;
        }
    }

    /* JADX INFO: renamed from: -$$Nest$mremoveWindowInner, reason: not valid java name */
    public static void m2645$$Nest$mremoveWindowInner(SplashscreenWindowCreator splashscreenWindowCreator, View view, StartingWindowRemovalInfo startingWindowRemovalInfo, boolean z) {
        splashscreenWindowCreator.requestTopUi(false);
        SurfaceControl surfaceControl = startingWindowRemovalInfo.windowAnimationLeash;
        if (surfaceControl != null && surfaceControl.isValid()) {
            startingWindowRemovalInfo.windowAnimationLeash.release();
        }
        if (view.getParent() == null) {
            Slog.w("ShellStartingWindow", "This root view has no parent, never been added to a ViewRootImpl?");
            return;
        }
        if (z) {
            view.setVisibility(8);
        }
        splashscreenWindowCreator.mWindowManagerGlobal.removeView(view, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x009c  */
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
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean addWindow(int r17, android.os.IBinder r18, android.view.View r19, android.view.Display r20, android.view.WindowManager.LayoutParams r21, int r22) throws java.lang.Throwable {
        /*
            r16 = this;
            r1 = r16
            r2 = r17
            r3 = r18
            java.lang.String r10 = "view not successfully added to wm, removing view"
            java.lang.String r11 = "ShellStartingWindow"
            android.content.Context r0 = r19.getContext()
            r12 = 0
            r13 = 32
            r15 = 1
            java.lang.String r4 = "addRootView"
            android.os.Trace.traceBegin(r13, r4)     // Catch: java.lang.Throwable -> L40 android.view.WindowManager.BadTokenException -> L44
            android.view.WindowManagerGlobal r4 = r1.mWindowManagerGlobal     // Catch: java.lang.Throwable -> L40 android.view.WindowManager.BadTokenException -> L44
            int r9 = r0.getUserId()     // Catch: java.lang.Throwable -> L40 android.view.WindowManager.BadTokenException -> L44
            r8 = 0
            r5 = r19
            r7 = r20
            r6 = r21
            r4.addView(r5, r6, r7, r8, r9)     // Catch: java.lang.Throwable -> L3c android.view.WindowManager.BadTokenException -> L3e
            android.os.Trace.traceEnd(r13)
            android.view.ViewParent r0 = r5.getParent()
            if (r0 != 0) goto L3a
        L31:
            android.util.Slog.w(r11, r10)
            android.view.WindowManagerGlobal r0 = r1.mWindowManagerGlobal
            r0.removeView(r5, r15)
            goto L6c
        L3a:
            r12 = r15
            goto L6c
        L3c:
            r0 = move-exception
            goto L93
        L3e:
            r0 = move-exception
            goto L47
        L40:
            r0 = move-exception
            r5 = r19
            goto L93
        L44:
            r0 = move-exception
            r5 = r19
        L47:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L3c
            r4.<init>()     // Catch: java.lang.Throwable -> L3c
            r4.append(r3)     // Catch: java.lang.Throwable -> L3c
            java.lang.String r6 = " already running, starting window not displayed. "
            r4.append(r6)     // Catch: java.lang.Throwable -> L3c
            java.lang.String r0 = r0.getMessage()     // Catch: java.lang.Throwable -> L3c
            r4.append(r0)     // Catch: java.lang.Throwable -> L3c
            java.lang.String r0 = r4.toString()     // Catch: java.lang.Throwable -> L3c
            android.util.Slog.w(r11, r0)     // Catch: java.lang.Throwable -> L3c
            android.os.Trace.traceEnd(r13)
            android.view.ViewParent r0 = r5.getParent()
            if (r0 != 0) goto L6c
            goto L31
        L6c:
            if (r12 == 0) goto L92
            com.android.wm.shell.startingsurface.StartingSurfaceDrawer$StartingWindowRecordManager r0 = r1.mStartingWindowRecordManager
            android.window.StartingWindowRemovalInfo r4 = r0.mTmpRemovalInfo
            r4.taskId = r2
            r0.removeWindow(r4, r15)
            com.android.wm.shell.startingsurface.SplashscreenWindowCreator$SplashWindowRecord r4 = new com.android.wm.shell.startingsurface.SplashscreenWindowCreator$SplashWindowRecord
            r4.<init>()
            r4.this$0 = r1
            r4.mAppToken = r3
            r4.mRootView = r5
            r1 = r22
            r4.mSuggestType = r1
            long r5 = android.os.SystemClock.uptimeMillis()
            r4.mCreateTime = r5
            java.lang.invoke.VarHandle.storeStoreFence()
            r0.addRecord(r2, r4)
        L92:
            return r12
        L93:
            android.os.Trace.traceEnd(r13)
            android.view.ViewParent r2 = r5.getParent()
            if (r2 != 0) goto La4
            android.util.Slog.w(r11, r10)
            android.view.WindowManagerGlobal r1 = r1.mWindowManagerGlobal
            r1.removeView(r5, r15)
        La4:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.startingsurface.SplashscreenWindowCreator.addWindow(int, android.os.IBinder, android.view.View, android.view.Display, android.view.WindowManager$LayoutParams, int):boolean");
    }

    public final void onAppSplashScreenViewRemoved(int i, boolean z) {
        SurfaceControlViewHost surfaceControlViewHost = (SurfaceControlViewHost) this.mAnimatedSplashScreenSurfaceHosts.get(i);
        if (surfaceControlViewHost == null) {
            return;
        }
        this.mAnimatedSplashScreenSurfaceHosts.remove(i);
        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_STARTING_WINDOW_enabled[0]) {
            ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_STARTING_WINDOW, -840513847677537573L, 4, z ? "Server cleaned up" : "App removed", Long.valueOf(i));
        }
        SplashScreenView.releaseIconHost(surfaceControlViewHost);
    }

    /* JADX INFO: renamed from: com.android.wm.shell.startingsurface.SplashscreenWindowCreator$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements View.OnAttachStateChangeListener {
        public /* synthetic */ SplashScreenView val$contentView;

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewAttachedToWindow(View view) {
            this.val$contentView.getWindowInsetsController().setSystemBarsAppearance(ContrastColorUtil.isColorLight(this.val$contentView.getInitBackgroundColor()) ? 24 : 0, 24);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewDetachedFromWindow(View view) {
        }
    }
}
