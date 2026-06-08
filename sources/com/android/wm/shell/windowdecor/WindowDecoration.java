package com.android.wm.shell.windowdecor;

import android.app.ActivityManager;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Region;
import android.gui.BorderSettings;
import android.gui.BoxShadowSettings;
import android.os.Binder;
import android.os.Handler;
import android.os.Trace;
import android.view.Display;
import android.view.InsetsState;
import android.view.LayoutInflater;
import android.view.SurfaceControl;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.window.DesktopExperienceFlags;
import android.window.WindowContainerTransaction;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.common.HandlerExecutor;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.desktopmode.DesktopModeEventLogger;
import com.android.wm.shell.transition.Transitions;
import com.android.wm.shell.windowdecor.common.viewhost.WindowDecorViewHost;
import com.android.wm.shell.windowdecor.common.viewhost.WindowDecorViewHostSupplier;
import com.android.wm.shell.windowdecor.extension.InsetsStateKt;
import java.lang.invoke.VarHandle;
import java.util.function.BiFunction;
import java.util.function.Supplier;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class WindowDecoration implements AutoCloseable {
    public final ShellExecutor mBgExecutor;
    public final Context mContext;
    public Context mDecorWindowContext;
    public SurfaceControl mDecorationContainerSurface;
    public final DesktopModeEventLogger mDesktopModeEventLogger;
    public Display mDisplay;
    public final DisplayController mDisplayController;
    public final Region mExclusionRegion;
    public final Handler mHandler;
    public boolean mHasGlobalFocus;
    public boolean mIsCaptionVisible;
    public boolean mIsKeyguardVisibleAndOccluded;
    public boolean mIsStatusBarVisible;
    public int mLayoutResId;
    public final AnonymousClass1 mOnDisplaysChangedListener;
    public final Binder mOwner;
    public final Supplier mSurfaceControlBuilderSupplier;
    public final Supplier mSurfaceControlSupplier;
    public final Supplier mSurfaceControlTransactionSupplier;
    public final SurfaceControlViewHostFactory mSurfaceControlViewHostFactory;
    public TaskPositioner mTaskDragResizer;
    public ActivityManager.RunningTaskInfo mTaskInfo;
    public final ShellTaskOrganizer mTaskOrganizer;
    private SurfaceControl mTaskSurface;
    public final float[] mTmpColor;
    public final Transitions mTransitions;
    public final Context mUserContext;
    public WindowDecorViewHost mViewHost;
    public final Supplier mWindowContainerTransactionSupplier;
    public Configuration mWindowDecorConfig;
    public final WindowDecorViewHostSupplier mWindowDecorViewHostSupplier;
    public WindowDecorationInsets mWindowDecorationInsets;

    /* JADX INFO: renamed from: com.android.wm.shell.windowdecor.WindowDecoration$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements DisplayController.OnDisplaysChangedListener {
        public /* synthetic */ WindowDecoration this$0;

        @Override // com.android.wm.shell.common.DisplayController.OnDisplaysChangedListener
        public final void onDisplayAdded(int i) {
            WindowDecoration windowDecoration = this.this$0;
            if (windowDecoration.mTaskInfo.displayId != i) {
                return;
            }
            windowDecoration.mDisplayController.removeDisplayWindowListener(this);
            windowDecoration.relayout(windowDecoration.mTaskInfo, windowDecoration.mHasGlobalFocus, windowDecoration.mExclusionRegion);
        }
    }

    /* JADX INFO: renamed from: com.android.wm.shell.windowdecor.WindowDecoration$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements SurfaceControlViewHostFactory {
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class RelayoutParams {
        public boolean mApplyStartTransactionOnDraw;
        public boolean mAsyncViewHost;
        public int mCaptionTopPadding;
        public int mCaptionWidthId;
        public boolean mHasGlobalFocus;
        public boolean mInSyncWithTransition;
        public int mInputFeatures;
        public int mInsetSourceFlags;
        public boolean mIsCaptionVisible;
        public int mLayoutResId;
        public ActivityManager.RunningTaskInfo mRunningTaskInfo;
        public boolean mSetTaskVisibilityPositionAndCrop;
        public boolean mShouldSetAppBounds;
        public boolean mShouldSetBackground;
        public Configuration mWindowDecorConfig;
        public BiFunction mCaptionHeightCalculator = new WindowDecoration$RelayoutParams$$ExternalSyntheticLambda0();
        public Supplier mOccludingElementsCalculator = new WindowDecoration$RelayoutParams$$ExternalSyntheticLambda1(0);
        public boolean mIsInsetSource = true;
        public final Region mDisplayExclusionRegion = Region.obtain();
        public int mShadowRadius = -1;
        public int mCornerRadius = -1;
        public int mShadowRadiusId = 0;
        public int mCornerRadiusId = 0;
        public int mBorderSettingsId = 0;
        public int[] mBoxShadowSettingsIds = null;

        public final void reset() {
            this.mLayoutResId = 0;
            this.mCaptionHeightCalculator = new WindowDecoration$RelayoutParams$$ExternalSyntheticLambda0();
            this.mOccludingElementsCalculator = new WindowDecoration$RelayoutParams$$ExternalSyntheticLambda1(1);
            this.mCaptionWidthId = 0;
            this.mInputFeatures = 0;
            this.mIsInsetSource = true;
            this.mInsetSourceFlags = 0;
            this.mDisplayExclusionRegion.setEmpty();
            this.mBorderSettingsId = 0;
            this.mBoxShadowSettingsIds = null;
            if (DesktopExperienceFlags.ENABLE_DYNAMIC_RADIUS_COMPUTATION_BUGFIX.isTrue()) {
                this.mShadowRadiusId = 0;
                this.mCornerRadiusId = 0;
            } else {
                this.mShadowRadius = -1;
                this.mCornerRadius = -1;
            }
            this.mCaptionTopPadding = 0;
            this.mIsCaptionVisible = false;
            this.mApplyStartTransactionOnDraw = false;
            this.mSetTaskVisibilityPositionAndCrop = false;
            this.mWindowDecorConfig = null;
            this.mAsyncViewHost = false;
            this.mHasGlobalFocus = false;
            this.mShouldSetAppBounds = false;
            this.mShouldSetBackground = false;
            this.mInSyncWithTransition = false;
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class RelayoutResult {
        public BorderSettings mBorderSettings;
        public BoxShadowSettings mBoxShadowSettings;
        public int mCaptionHeight;
        public int mCaptionTopPadding;
        public int mCaptionWidth;
        public int mCaptionX;
        public int mCornerRadius;
        public final Region mCustomizableCaptionRegion = Region.obtain();
        public int mHeight;
        public View mRootView;
        public int mShadowRadius;
        public int mWidth;
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface SurfaceControlViewHostFactory {
    }

    public WindowDecoration(Context context, Handler handler, Transitions transitions, Context context2, DisplayController displayController, ShellTaskOrganizer shellTaskOrganizer, ActivityManager.RunningTaskInfo runningTaskInfo, SurfaceControl surfaceControl, Supplier supplier, Supplier supplier2, Supplier supplier3, Supplier supplier4, SurfaceControlViewHostFactory surfaceControlViewHostFactory, WindowDecorViewHostSupplier windowDecorViewHostSupplier, DesktopModeEventLogger desktopModeEventLogger, ShellExecutor shellExecutor) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mOnDisplaysChangedListener = anonymousClass1;
        this.mExclusionRegion = Region.obtain();
        this.mOwner = new Binder();
        this.mTmpColor = new float[3];
        this.mContext = context;
        this.mHandler = handler;
        this.mTransitions = transitions;
        this.mUserContext = context2;
        this.mDisplayController = displayController;
        this.mTaskOrganizer = shellTaskOrganizer;
        this.mTaskInfo = runningTaskInfo;
        SurfaceControl surfaceControl2 = (SurfaceControl) supplier4.get();
        surfaceControl2.copyFrom(surfaceControl, "WindowDecoration");
        this.mTaskSurface = surfaceControl2;
        this.mDesktopModeEventLogger = desktopModeEventLogger;
        this.mSurfaceControlSupplier = supplier4;
        this.mSurfaceControlBuilderSupplier = supplier;
        this.mSurfaceControlTransactionSupplier = supplier2;
        this.mWindowContainerTransactionSupplier = supplier3;
        this.mSurfaceControlViewHostFactory = surfaceControlViewHostFactory;
        this.mWindowDecorViewHostSupplier = windowDecorViewHostSupplier;
        this.mDisplay = displayController.mDisplayManager.getDisplay(this.mTaskInfo.displayId);
        InsetsState insetsState = displayController.getInsetsState(this.mTaskInfo.displayId);
        this.mIsStatusBarVisible = insetsState != null && InsetsStateKt.isVisible(WindowInsets.Type.statusBars(), insetsState);
        this.mBgExecutor = shellExecutor;
    }

    public static int loadDimensionPixelSize(int i, Resources resources) {
        if (i == 0) {
            return 0;
        }
        return resources.getDimensionPixelSize(i);
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        Trace.beginSection("WindowDecoration#close");
        this.mDisplayController.removeDisplayWindowListener(this.mOnDisplaysChangedListener);
        TaskPositioner taskPositioner = this.mTaskDragResizer;
        if (taskPositioner != null) {
            taskPositioner.close();
        }
        WindowContainerTransaction windowContainerTransaction = (WindowContainerTransaction) this.mWindowContainerTransactionSupplier.get();
        releaseViews(windowContainerTransaction);
        if (!DesktopExperienceFlags.ENABLE_DESKTOP_WINDOWING_PIP.isTrue() || windowContainerTransaction.isEmpty()) {
            this.mTaskOrganizer.applyTransaction(windowContainerTransaction);
        } else {
            Handler handler = this.mHandler;
            WindowDecoration$$ExternalSyntheticLambda0 windowDecoration$$ExternalSyntheticLambda0 = new WindowDecoration$$ExternalSyntheticLambda0(0);
            windowDecoration$$ExternalSyntheticLambda0.f$0 = this;
            windowDecoration$$ExternalSyntheticLambda0.f$1 = windowContainerTransaction;
            VarHandle.storeStoreFence();
            handler.post(windowDecoration$$ExternalSyntheticLambda0);
        }
        this.mTaskSurface.release();
        Trace.endSection();
    }

    public abstract int getCaptionViewId();

    public final SurfaceControl getLeash() {
        return this.mTaskSurface;
    }

    public View inflateLayout(Context context, int i) {
        return LayoutInflater.from(context).inflate(i, (ViewGroup) null);
    }

    public abstract void relayout(ActivityManager.RunningTaskInfo runningTaskInfo, boolean z, Region region);

    /* JADX WARN: Removed duplicated region for block: B:134:0x03b2  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x03d8  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x03e1  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x040e  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x042b  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0441  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0458  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x047e  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0506  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x051e  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0169  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void relayout(com.android.wm.shell.windowdecor.WindowDecoration.RelayoutParams r28, android.view.SurfaceControl.Transaction r29, android.view.SurfaceControl.Transaction r30, android.window.WindowContainerTransaction r31, android.view.View r32, android.view.SurfaceControl r33, com.android.wm.shell.windowdecor.WindowDecoration.RelayoutResult r34) {
        /*
            Method dump skipped, instruction units count: 1355
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.windowdecor.WindowDecoration.relayout(com.android.wm.shell.windowdecor.WindowDecoration$RelayoutParams, android.view.SurfaceControl$Transaction, android.view.SurfaceControl$Transaction, android.window.WindowContainerTransaction, android.view.View, android.view.SurfaceControl, com.android.wm.shell.windowdecor.WindowDecoration$RelayoutResult):void");
    }

    public void releaseViews(WindowContainerTransaction windowContainerTransaction) {
        SurfaceControl.Transaction transaction = (SurfaceControl.Transaction) this.mSurfaceControlTransactionSupplier.get();
        int i = 1;
        int i2 = 0;
        if (this.mViewHost != null) {
            synchronized (this.mTaskOrganizer) {
                this.mWindowDecorViewHostSupplier.release(this.mViewHost, transaction);
            }
            this.mViewHost = null;
            ShellExecutor shellExecutor = this.mBgExecutor;
            WindowDecoration$$ExternalSyntheticLambda1 windowDecoration$$ExternalSyntheticLambda1 = new WindowDecoration$$ExternalSyntheticLambda1(i2);
            windowDecoration$$ExternalSyntheticLambda1.f$0 = this;
            VarHandle.storeStoreFence();
            ((HandlerExecutor) shellExecutor).execute(windowDecoration$$ExternalSyntheticLambda1);
            i2 = 1;
        }
        SurfaceControl surfaceControl = this.mDecorationContainerSurface;
        if (surfaceControl != null) {
            transaction.remove(surfaceControl);
            this.mDecorationContainerSurface = null;
        } else {
            i = i2;
        }
        if (i != 0) {
            transaction.apply();
        }
        WindowDecorationInsets windowDecorationInsets = this.mWindowDecorationInsets;
        if (windowDecorationInsets != null) {
            windowDecorationInsets.remove(windowContainerTransaction);
            this.mWindowDecorationInsets = null;
        }
    }
}
