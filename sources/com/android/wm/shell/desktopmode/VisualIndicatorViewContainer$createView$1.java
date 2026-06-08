package com.android.wm.shell.desktopmode;

import android.app.ActivityManager;
import android.content.Context;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.SurfaceControl;
import android.view.SurfaceControlViewHost;
import android.view.View;
import android.view.WindowManager;
import android.view.WindowlessWindowManager;
import android.window.DesktopExperienceFlags;
import android.window.InputTransferToken;
import com.android.wm.shell.common.DisplayLayout;
import com.android.wm.shell.common.HandlerExecutor;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.desktopmode.VisualIndicatorViewContainer;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class VisualIndicatorViewContainer$createView$1 implements Runnable {
    public /* synthetic */ Context $context;
    public /* synthetic */ Display $display;
    public /* synthetic */ DisplayLayout $layout;
    public /* synthetic */ ActivityManager.RunningTaskInfo $taskInfo;
    public /* synthetic */ SurfaceControl $taskSurface;
    public /* synthetic */ VisualIndicatorViewContainer this$0;

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        int i2;
        SurfaceControlViewHost surfaceControlViewHost;
        DisplayMetrics displayMetrics = this.$context.getResources().getDisplayMetrics();
        if (DesktopExperienceFlags.ENABLE_BUG_FIXES_FOR_SECONDARY_DISPLAY.isTrue()) {
            DisplayLayout displayLayout = this.$layout;
            i = displayLayout.mWidth;
            i2 = displayLayout.mHeight;
        } else {
            i = displayMetrics.widthPixels;
            i2 = displayMetrics.heightPixels;
        }
        int i3 = i2;
        int i4 = i;
        this.this$0.indicatorView = new View(this.$context);
        SurfaceControl surfaceControlBuild = this.this$0.indicatorBuilder.setName("Desktop Mode Visual Indicator").setContainerLayer().setCallsite("DesktopModeVisualIndicator.createView").build();
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(i4, i3, 2, 8, -2);
        layoutParams.setTitle("Desktop Mode Visual Indicator");
        layoutParams.setTrustedOverlay();
        layoutParams.inputFeatures |= 1;
        WindowlessWindowManager windowlessWindowManager = new WindowlessWindowManager(this.$taskInfo.configuration, surfaceControlBuild, (InputTransferToken) null);
        VisualIndicatorViewContainer visualIndicatorViewContainer = this.this$0;
        VisualIndicatorViewContainer.AnonymousClass1 anonymousClass1 = visualIndicatorViewContainer.surfaceControlViewHostFactory;
        Context context = this.$context;
        Display display = this.$display;
        anonymousClass1.getClass();
        visualIndicatorViewContainer.indicatorViewHost = new SurfaceControlViewHost(context, display, windowlessWindowManager, "VisualIndicatorViewContainer");
        VisualIndicatorViewContainer visualIndicatorViewContainer2 = this.this$0;
        View view = visualIndicatorViewContainer2.indicatorView;
        if (view != null && (surfaceControlViewHost = visualIndicatorViewContainer2.indicatorViewHost) != null) {
            surfaceControlViewHost.setView(view, layoutParams);
        }
        VisualIndicatorViewContainer visualIndicatorViewContainer3 = this.this$0;
        SurfaceControl surfaceControl = this.$taskSurface;
        ShellExecutor shellExecutor = visualIndicatorViewContainer3.mainExecutor;
        VisualIndicatorViewContainer$showIndicator$1 visualIndicatorViewContainer$showIndicator$1 = new VisualIndicatorViewContainer$showIndicator$1();
        visualIndicatorViewContainer$showIndicator$1.this$0 = visualIndicatorViewContainer3;
        visualIndicatorViewContainer$showIndicator$1.$leash = surfaceControlBuild;
        visualIndicatorViewContainer$showIndicator$1.$taskSurface = surfaceControl;
        VarHandle.storeStoreFence();
        ((HandlerExecutor) shellExecutor).execute(visualIndicatorViewContainer$showIndicator$1);
    }
}
