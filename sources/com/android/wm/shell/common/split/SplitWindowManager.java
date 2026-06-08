package com.android.wm.shell.common.split;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Rect;
import android.graphics.Region;
import android.os.Binder;
import android.view.IWindow;
import android.view.InsetsState;
import android.view.LayoutInflater;
import android.view.SurfaceControl;
import android.view.SurfaceControlViewHost;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.WindowlessWindowManager;
import com.android.wm.shell.R;
import com.android.wm.shell.common.SyncTransactionQueue;
import com.android.wm.shell.shared.desktopmode.DesktopState;
import com.android.wm.shell.splitscreen.StageCoordinator;
import com.android.wm.shell.splitscreen.StageCoordinator$$ExternalSyntheticLambda1;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class SplitWindowManager extends WindowlessWindowManager {
    public Context mContext;
    public DividerView mDividerView;
    public boolean mLastDividerHandleHidden;
    public boolean mLastDividerInteractive;
    public SurfaceControl mLeash;
    public StageCoordinator.AnonymousClass1 mParentContainerCallbacks;
    public SurfaceControl.Transaction mSyncTransaction;
    public SurfaceControlViewHost mViewHost;
    public String mWindowName;

    public final SurfaceControl getParentSurface(IWindow iWindow, WindowManager.LayoutParams layoutParams) {
        SurfaceControl.Builder callsite = new SurfaceControl.Builder().setContainerLayer().setName("SplitWindowManager").setHidden(true).setCallsite("SplitWindowManager#attachToParentSurface");
        callsite.setParent(StageCoordinator.this.mSplitMultiDisplayHelper.getDisplayRootTaskLeash());
        this.mLeash = callsite.build();
        StageCoordinator.AnonymousClass1 anonymousClass1 = this.mParentContainerCallbacks;
        StageCoordinator stageCoordinator = StageCoordinator.this;
        if (stageCoordinator.mDividerVisible) {
            SyncTransactionQueue syncTransactionQueue = stageCoordinator.mSyncQueue;
            StageCoordinator$$ExternalSyntheticLambda1 stageCoordinator$$ExternalSyntheticLambda1 = new StageCoordinator$$ExternalSyntheticLambda1(2);
            stageCoordinator$$ExternalSyntheticLambda1.f$0 = anonymousClass1;
            VarHandle.storeStoreFence();
            syncTransactionQueue.runInSync(stageCoordinator$$ExternalSyntheticLambda1);
        }
        return this.mLeash;
    }

    public final SurfaceControl getSurfaceControl(IWindow iWindow) {
        return super.getSurfaceControl(iWindow);
    }

    public final void init(SplitLayout splitLayout, InsetsState insetsState, boolean z, DesktopState desktopState) {
        if (this.mDividerView != null || this.mViewHost != null) {
            throw new UnsupportedOperationException("Try to inflate divider view again without release first");
        }
        Context context = this.mContext;
        this.mViewHost = new SurfaceControlViewHost(context, context.getDisplay(), this, "SplitWindowManager");
        this.mDividerView = (DividerView) LayoutInflater.from(this.mContext).inflate(R.layout.split_divider, (ViewGroup) null);
        Rect rect = new Rect(splitLayout.mDividerBounds);
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(rect.width(), rect.height(), 2034, 262184, -3);
        layoutParams.token = new Binder();
        layoutParams.setTitle(this.mWindowName);
        layoutParams.privateFlags |= 536870976;
        layoutParams.accessibilityTitle = this.mContext.getResources().getString(R.string.accessibility_divider);
        this.mViewHost.setView(this.mDividerView, layoutParams);
        DividerView dividerView = this.mDividerView;
        dividerView.mSplitLayout = splitLayout;
        dividerView.mSplitWindowManager = this;
        dividerView.mDividerBounds.set(splitLayout.mDividerBounds);
        dividerView.onInsetsChanged(insetsState, false);
        boolean z2 = dividerView.mSplitLayout.mIsLeftRightSplit;
        DividerHandleView dividerHandleView = dividerView.mHandle;
        dividerHandleView.mIsLeftRightSplit = z2;
        dividerHandleView.updateDimens();
        dividerView.mCorners.mIsLeftRightSplit = z2;
        dividerView.mTooltip.mIsLeftRightSplit = z2;
        Resources resources = dividerView.getResources();
        int i = R.dimen.split_divider_handle_region_width;
        dividerView.mHandleRegionWidth = resources.getDimensionPixelSize(z2 ? R.dimen.split_divider_handle_region_height : R.dimen.split_divider_handle_region_width);
        Resources resources2 = dividerView.getResources();
        if (!z2) {
            i = desktopState.canEnterDesktopMode() ? R.dimen.desktop_mode_portrait_split_divider_handle_region_height : R.dimen.split_divider_handle_region_height;
        }
        dividerView.mHandleRegionHeight = resources2.getDimensionPixelSize(i);
        if (z) {
            this.mDividerView.setInteractive(this.mLastDividerInteractive, "restore_setup", this.mLastDividerHandleHidden);
        }
    }

    public final void release(SurfaceControl.Transaction transaction) {
        DividerView dividerView = this.mDividerView;
        if (dividerView != null) {
            this.mLastDividerInteractive = dividerView.mInteractive;
            this.mLastDividerHandleHidden = dividerView.mHideHandle;
            this.mDividerView = null;
        }
        SurfaceControlViewHost surfaceControlViewHost = this.mViewHost;
        if (surfaceControlViewHost != null) {
            this.mSyncTransaction = transaction;
            surfaceControlViewHost.release();
            this.mSyncTransaction = null;
            this.mViewHost = null;
        }
        SurfaceControl surfaceControl = this.mLeash;
        if (surfaceControl != null) {
            if (transaction == null) {
                new SurfaceControl.Transaction().remove(this.mLeash).apply();
            } else {
                transaction.remove(surfaceControl);
            }
            this.mLeash = null;
        }
    }

    public final void removeSurface(SurfaceControl surfaceControl) {
        SurfaceControl.Transaction transaction = this.mSyncTransaction;
        if (transaction != null) {
            transaction.remove(surfaceControl);
        } else {
            super.removeSurface(surfaceControl);
        }
    }

    public final void setConfiguration(Configuration configuration) {
        super.setConfiguration(configuration);
        this.mContext = this.mContext.createConfigurationContext(configuration);
    }

    public final void setTouchRegion(Rect rect) {
        SurfaceControlViewHost surfaceControlViewHost = this.mViewHost;
        if (surfaceControlViewHost != null) {
            setTouchRegion(surfaceControlViewHost.getWindowToken().asBinder(), new Region(rect));
        }
    }
}
