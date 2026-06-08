package com.android.wm.shell.windowdecor.common.viewhost;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Region;
import android.view.Display;
import android.view.SurfaceControl;
import android.view.SurfaceControlViewHost;
import android.view.View;
import android.view.WindowManager;
import androidx.tracing.Trace;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class SurfaceControlViewHostAdapter {
    public final Context context;
    public final Display display;
    public final SurfaceControl rootSurface;
    public final SurfaceControlViewHostAdapter$$ExternalSyntheticLambda0 surfaceControlViewHostFactory;
    public SurfaceControlViewHost viewHost;
    public WindowDecorWindowlessWindowManager wwm;

    public SurfaceControlViewHostAdapter(Context context, Display display) {
        SurfaceControlViewHostAdapter$$ExternalSyntheticLambda0 surfaceControlViewHostAdapter$$ExternalSyntheticLambda0 = new SurfaceControlViewHostAdapter$$ExternalSyntheticLambda0();
        this.context = context;
        this.display = display;
        this.surfaceControlViewHostFactory = surfaceControlViewHostAdapter$$ExternalSyntheticLambda0;
        this.rootSurface = new SurfaceControl.Builder().setName("SurfaceControlViewHostAdapter surface").setContainerLayer().setCallsite("SurfaceControlViewHostAdapter#init").build();
    }

    public final void prepareViewHost(Configuration configuration, Region region) {
        if (this.wwm == null) {
            this.wwm = new WindowDecorWindowlessWindowManager(configuration, this.rootSurface, null);
        }
        if (this.viewHost == null) {
            Context context = this.context;
            Display display = this.display;
            WindowDecorWindowlessWindowManager windowDecorWindowlessWindowManager = this.wwm;
            if (windowDecorWindowlessWindowManager == null) {
                throw new IllegalStateException("Expected non-null windowless window manager");
            }
            this.viewHost = new SurfaceControlViewHost(context, display, windowDecorWindowlessWindowManager, "SurfaceControlViewHostAdapter#prepareViewHost");
        }
        WindowDecorWindowlessWindowManager windowDecorWindowlessWindowManager2 = this.wwm;
        if (windowDecorWindowlessWindowManager2 == null) {
            throw new IllegalStateException("Expected non-null windowless window manager");
        }
        windowDecorWindowlessWindowManager2.setConfiguration(configuration);
        WindowDecorWindowlessWindowManager windowDecorWindowlessWindowManager3 = this.wwm;
        if (windowDecorWindowlessWindowManager3 == null) {
            throw new IllegalStateException("Expected non-null windowless window manager");
        }
        windowDecorWindowlessWindowManager3.setTouchRegion(requireViewHost(), region);
    }

    public final SurfaceControlViewHost requireViewHost() {
        SurfaceControlViewHost surfaceControlViewHost = this.viewHost;
        if (surfaceControlViewHost != null) {
            return surfaceControlViewHost;
        }
        throw new IllegalStateException("Expected non-null view host");
    }

    public final void updateView(View view, WindowManager.LayoutParams layoutParams) {
        if (requireViewHost().getView() == null) {
            Trace.beginSection("SurfaceControlViewHostAdapter#updateView-setView");
            requireViewHost().setView(view, layoutParams);
            android.os.Trace.endSection();
        } else {
            if (!Intrinsics.areEqual(requireViewHost().getView(), view)) {
                throw new IllegalStateException("Changing view is not allowed");
            }
            Trace.beginSection("SurfaceControlViewHostAdapter#updateView-relayout");
            requireViewHost().relayout(layoutParams);
            android.os.Trace.endSection();
        }
    }

    public static /* synthetic */ void getViewHost$annotations() {
    }
}
