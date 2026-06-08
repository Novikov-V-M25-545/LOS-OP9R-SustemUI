package com.android.systemui.window.ui;

import android.os.Trace;
import android.util.Log;
import android.view.Choreographer;
import android.view.View;
import com.android.app.tracing.TrackGroupUtils;
import com.android.systemui.scene.ui.view.WindowRootView;
import com.android.systemui.statusbar.BlurUtils;
import com.android.systemui.statusbar.NotificationShadeDepthController;
import com.android.systemui.window.ui.viewmodel.WindowRootViewModel;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.Ref$FloatRef;
import kotlin.jvm.internal.Ref$IntRef;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class WindowRootViewBinder$bind$1$2$2$newFrameCallback$1 implements Choreographer.FrameCallback {
    public /* synthetic */ BlurUtils $blurUtils;
    public /* synthetic */ Ref$BooleanRef $lastScheduleSurfaceOpaqueness;
    public /* synthetic */ Ref$IntRef $lastScheduledBlurRadius;
    public /* synthetic */ Ref$FloatRef $lastScheduledBlurScale;
    public /* synthetic */ WindowRootView $view;
    public /* synthetic */ WindowRootViewModel $viewModel;
    public /* synthetic */ Ref$BooleanRef $wasUpdateScheduledForThisFrame;

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        this.$wasUpdateScheduledForThisFrame.element = false;
        int i = this.$lastScheduledBlurRadius.element;
        float f = this.$lastScheduledBlurScale.element;
        BlurUtils blurUtils = this.$blurUtils;
        View rootView = this.$view.getRootView();
        blurUtils.applyBlur(rootView != null ? rootView.getViewRootImpl() : null, i, this.$lastScheduleSurfaceOpaqueness.element, f);
        Trace.traceCounter(4096L, TrackGroupUtils.trackGroup("windowBlur", "appliedBlurRadius"), i);
        WindowRootViewModel windowRootViewModel = this.$viewModel;
        boolean z = this.$lastScheduleSurfaceOpaqueness.element;
        if (WindowRootViewModel.isLoggable) {
            windowRootViewModel.getClass();
            Log.d("WindowRootViewModel", "blur applied for radius blurRadius: " + i + ", isSurfaceOpaque: " + z);
        }
        NotificationShadeDepthController.AnonymousClass1 anonymousClass1 = windowRootViewModel.blurInteractor.repository.blurAppliedListener;
        if (anonymousClass1 != null) {
            anonymousClass1.accept(Integer.valueOf(i));
        }
    }
}
