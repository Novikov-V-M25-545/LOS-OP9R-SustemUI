package com.android.wm.shell.windowdecor;

import android.app.ActivityManager;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.drawable.GradientDrawable;
import android.os.Handler;
import android.util.Size;
import android.view.Choreographer;
import android.view.InsetsState;
import android.view.SurfaceControl;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.WindowInsets;
import android.view.WindowManagerGlobal;
import android.window.DesktopExperienceFlags;
import android.window.DesktopModeFlags;
import android.window.WindowContainerTransaction;
import com.android.wm.shell.R;
import com.android.wm.shell.common.HandlerExecutor;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.desktopmode.DesktopModeEventLogger;
import com.android.wm.shell.shared.desktopmode.DesktopConfig;
import com.android.wm.shell.shared.desktopmode.DesktopConfigImpl;
import com.android.wm.shell.windowdecor.DragResizeWindowGeometry;
import com.android.wm.shell.windowdecor.WindowDecoration;
import com.android.wm.shell.windowdecor.extension.TaskInfoKt;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class CaptionWindowDecoration extends WindowDecoration {
    public Choreographer mChoreographer;
    public DesktopConfig mDesktopConfig;
    public TaskPositioner mDragPositioningCallback;
    public DragResizeInputListener mDragResizeListener;
    public Handler mHandler;
    public ShellExecutor mMainExecutor;
    public View.OnClickListener mOnCaptionButtonClickListener;
    public View.OnTouchListener mOnCaptionTouchListener;
    public WindowDecoration.RelayoutParams mRelayoutParams;
    public WindowDecoration.RelayoutResult mResult;

    public static void updateRelayoutParams(WindowDecoration.RelayoutParams relayoutParams, Context context, ActivityManager.RunningTaskInfo runningTaskInfo, boolean z, boolean z2, boolean z3, boolean z4, InsetsState insetsState, boolean z5, Region region, boolean z6, boolean z7) {
        relayoutParams.reset();
        relayoutParams.mRunningTaskInfo = runningTaskInfo;
        relayoutParams.mLayoutResId = R.layout.caption_window_decor;
        relayoutParams.mCaptionHeightCalculator = new CaptionWindowDecoration$$ExternalSyntheticLambda1();
        boolean zIsTrue = DesktopExperienceFlags.ENABLE_DYNAMIC_RADIUS_COMPUTATION_BUGFIX.isTrue();
        int i = R.dimen.freeform_decor_shadow_unfocused_thickness;
        if (zIsTrue) {
            if (z5) {
                i = R.dimen.freeform_decor_shadow_focused_thickness;
            }
            relayoutParams.mShadowRadiusId = i;
        } else {
            relayoutParams.mShadowRadius = z5 ? context.getResources().getDimensionPixelSize(R.dimen.freeform_decor_shadow_focused_thickness) : context.getResources().getDimensionPixelSize(R.dimen.freeform_decor_shadow_unfocused_thickness);
        }
        relayoutParams.mApplyStartTransactionOnDraw = z;
        relayoutParams.mSetTaskVisibilityPositionAndCrop = z2;
        relayoutParams.mIsCaptionVisible = runningTaskInfo.isFreeform() || (z3 && !z4);
        relayoutParams.mDisplayExclusionRegion.set(region);
        relayoutParams.mInSyncWithTransition = z7;
        if (TaskInfoKt.isTransparentCaptionBarAppearance(runningTaskInfo)) {
            relayoutParams.mInputFeatures |= 4;
        }
        CaptionWindowDecoration$$ExternalSyntheticLambda0 captionWindowDecoration$$ExternalSyntheticLambda0 = new CaptionWindowDecoration$$ExternalSyntheticLambda0();
        captionWindowDecoration$$ExternalSyntheticLambda0.f$0 = context;
        VarHandle.storeStoreFence();
        relayoutParams.mOccludingElementsCalculator = captionWindowDecoration$$ExternalSyntheticLambda0;
        Rect bounds = runningTaskInfo.getConfiguration().windowConfiguration.getBounds();
        relayoutParams.mCaptionTopPadding = relayoutParams.mRunningTaskInfo.isFreeform() ? 0 : insetsState.calculateInsets(bounds, bounds, WindowInsets.Type.systemBars() & (~WindowInsets.Type.captionBar()), false).top;
        relayoutParams.mShouldSetBackground = z6;
    }

    @Override // com.android.wm.shell.windowdecor.WindowDecoration, java.lang.AutoCloseable
    public final void close() {
        DragResizeInputListener dragResizeInputListener = this.mDragResizeListener;
        if (dragResizeInputListener != null) {
            dragResizeInputListener.close();
            this.mDragResizeListener = null;
        }
        super.close();
    }

    @Override // com.android.wm.shell.windowdecor.WindowDecoration
    public final int getCaptionViewId() {
        return R.id.caption;
    }

    @Override // com.android.wm.shell.windowdecor.WindowDecoration
    public final void relayout(ActivityManager.RunningTaskInfo runningTaskInfo, boolean z, Region region) {
        SurfaceControl.Transaction transaction = new SurfaceControl.Transaction();
        relayout(runningTaskInfo, transaction, transaction, true, this.mTaskDragResizer.isResizingOrAnimating(), z, region, false);
    }

    public final void setCaptionColor(int i) {
        View view = this.mResult.mRootView;
        if (view == null) {
            return;
        }
        View viewFindViewById = ((WindowDecorLinearLayout) view).findViewById(R.id.caption);
        ((GradientDrawable) viewFindViewById.getBackground()).setColor(i);
        ColorStateList colorStateList = viewFindViewById.getResources().getColorStateList(((double) Color.valueOf(i).luminance()) < 0.5d ? R.color.decor_button_light_color : R.color.decor_button_dark_color, null);
        viewFindViewById.findViewById(R.id.back_button).setBackgroundTintList(colorStateList);
        viewFindViewById.findViewById(R.id.minimize_window).setBackgroundTintList(colorStateList);
        viewFindViewById.findViewById(R.id.maximize_window).setBackgroundTintList(colorStateList);
        viewFindViewById.findViewById(R.id.close_window).setBackgroundTintList(colorStateList);
    }

    public final void relayout(ActivityManager.RunningTaskInfo runningTaskInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, boolean z, boolean z2, boolean z3, Region region, boolean z4) {
        boolean z5;
        boolean z6 = runningTaskInfo.getWindowingMode() == 5;
        if (DesktopModeFlags.ENABLE_WINDOWING_SCALED_RESIZING.isTrue()) {
            z5 = z6;
        } else {
            z5 = z6 && runningTaskInfo.isResizeable;
        }
        WindowDecorLinearLayout windowDecorLinearLayout = (WindowDecorLinearLayout) this.mResult.mRootView;
        SurfaceControl surfaceControl = this.mDecorationContainerSurface;
        WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
        updateRelayoutParams(this.mRelayoutParams, this.mContext, runningTaskInfo, z, z2, this.mIsStatusBarVisible, this.mIsKeyguardVisibleAndOccluded, this.mDisplayController.getInsetsState(runningTaskInfo.displayId), z3, region, ((DesktopConfigImpl) this.mDesktopConfig).shouldSetBackground(runningTaskInfo), z4);
        relayout(this.mRelayoutParams, transaction, transaction2, windowContainerTransaction, windowDecorLinearLayout, getLeash(), this.mResult);
        ShellExecutor shellExecutor = this.mBgExecutor;
        CaptionWindowDecoration$$ExternalSyntheticLambda2 captionWindowDecoration$$ExternalSyntheticLambda2 = new CaptionWindowDecoration$$ExternalSyntheticLambda2();
        captionWindowDecoration$$ExternalSyntheticLambda2.f$0 = this;
        captionWindowDecoration$$ExternalSyntheticLambda2.f$1 = windowContainerTransaction;
        VarHandle.storeStoreFence();
        ((HandlerExecutor) shellExecutor).execute(captionWindowDecoration$$ExternalSyntheticLambda2);
        View view = this.mResult.mRootView;
        if (view == null) {
            return;
        }
        if (windowDecorLinearLayout != view) {
            View viewFindViewById = ((WindowDecorLinearLayout) view).findViewById(R.id.caption);
            viewFindViewById.setOnTouchListener(this.mOnCaptionTouchListener);
            viewFindViewById.findViewById(R.id.close_window).setOnClickListener(this.mOnCaptionButtonClickListener);
            viewFindViewById.findViewById(R.id.back_button).setOnClickListener(this.mOnCaptionButtonClickListener);
            viewFindViewById.findViewById(R.id.minimize_window).setOnClickListener(this.mOnCaptionButtonClickListener);
            viewFindViewById.findViewById(R.id.maximize_window).setOnClickListener(this.mOnCaptionButtonClickListener);
        }
        View view2 = this.mResult.mRootView;
        if (TaskInfoKt.isTransparentCaptionBarAppearance(runningTaskInfo)) {
            setCaptionColor(0);
        } else {
            setCaptionColor(runningTaskInfo.taskDescription.getStatusBarColor());
        }
        view2.findViewById(R.id.maximize_window).setBackgroundResource(runningTaskInfo.getWindowingMode() == 1 ? R.drawable.decor_restore_button_dark : R.drawable.decor_maximize_button_dark);
        if (!z5) {
            DragResizeInputListener dragResizeInputListener = this.mDragResizeListener;
            if (dragResizeInputListener == null) {
                return;
            }
            dragResizeInputListener.close();
            this.mDragResizeListener = null;
            return;
        }
        if (surfaceControl != this.mDecorationContainerSurface || this.mDragResizeListener == null) {
            DragResizeInputListener dragResizeInputListener2 = this.mDragResizeListener;
            if (dragResizeInputListener2 != null) {
                dragResizeInputListener2.close();
                this.mDragResizeListener = null;
            }
            this.mDragResizeListener = new DragResizeInputListener(this.mContext, WindowManagerGlobal.getWindowSession(), this.mMainExecutor, DesktopModeFlags.ENABLE_DRAG_RESIZE_SET_UP_IN_BG_THREAD.isTrue() ? this.mBgExecutor : this.mMainExecutor, this.mTaskInfo, this.mHandler, this.mChoreographer, this.mDisplay.getDisplayId(), this.mDecorationContainerSurface, this.mDragPositioningCallback, this.mSurfaceControlBuilderSupplier, this.mSurfaceControlTransactionSupplier, this.mDisplayController, new DesktopModeEventLogger());
        }
        DragResizeInputListener dragResizeInputListener3 = this.mDragResizeListener;
        int scaledTouchSlop = ViewConfiguration.get(((WindowDecorLinearLayout) this.mResult.mRootView).getContext()).getScaledTouchSlop();
        Resources resources = ((WindowDecorLinearLayout) this.mResult.mRootView).getResources();
        WindowDecoration.RelayoutResult relayoutResult = this.mResult;
        DragResizeWindowGeometry dragResizeWindowGeometry = new DragResizeWindowGeometry(0, new Size(relayoutResult.mWidth, relayoutResult.mHeight), DragResizeWindowGeometry.getResizeEdgeHandleSize(resources), resources.getDimensionPixelSize(R.dimen.freeform_edge_handle_inset), resources.getDimensionPixelSize(R.dimen.freeform_resize_corner), resources.getDimensionPixelSize(R.dimen.desktop_mode_corner_resize_large), DragResizeWindowGeometry.DisabledEdge.NONE);
        CaptionWindowDecoration$$ExternalSyntheticLambda3 captionWindowDecoration$$ExternalSyntheticLambda3 = new CaptionWindowDecoration$$ExternalSyntheticLambda3();
        captionWindowDecoration$$ExternalSyntheticLambda3.f$0 = this;
        captionWindowDecoration$$ExternalSyntheticLambda3.f$1 = dragResizeWindowGeometry;
        captionWindowDecoration$$ExternalSyntheticLambda3.f$2 = scaledTouchSlop;
        VarHandle.storeStoreFence();
        if (dragResizeInputListener3.mInputEventReceiver != null) {
            captionWindowDecoration$$ExternalSyntheticLambda3.run();
        } else {
            dragResizeInputListener3.mOnInitializedCallbacks.add(captionWindowDecoration$$ExternalSyntheticLambda3);
        }
    }
}
