package com.android.wm.shell.windowdecor.common.viewhost;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Region;
import android.os.Trace;
import android.view.Display;
import android.view.SurfaceControl;
import android.view.SurfaceControlViewHost;
import android.view.View;
import android.view.WindowManager;
import android.widget.FrameLayout;
import androidx.compose.foundation.gestures.ContentInViewNode$Request$$ExternalSyntheticOutline0;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.HexExtensionsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.StandaloneCoroutine;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ReusableWindowDecorViewHost implements WindowDecorViewHost {
    public final Context context;
    public StandaloneCoroutine currentUpdateJob;
    public final WindowManager.LayoutParams defaultLayoutParams;
    public final Display display;
    public final CoroutineScope mainScope;
    public final FrameLayout rootView;
    public final SurfaceControlViewHostAdapter viewHostAdapter;

    /* JADX INFO: renamed from: com.android.wm.shell.windowdecor.common.viewhost.ReusableWindowDecorViewHost$updateViewAsync$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ WindowManager.LayoutParams $attrs;
        final /* synthetic */ Configuration $configuration;
        final /* synthetic */ Region $touchableRegion;
        final /* synthetic */ View $view;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(View view, WindowManager.LayoutParams layoutParams, Configuration configuration, Region region, Continuation continuation) {
            super(2, continuation);
            this.$view = view;
            this.$attrs = layoutParams;
            this.$configuration = configuration;
            this.$touchableRegion = region;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return ReusableWindowDecorViewHost.this.new AnonymousClass1(this.$view, this.$attrs, this.$configuration, this.$touchableRegion, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            AnonymousClass1 anonymousClass1 = (AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2);
            Unit unit = Unit.INSTANCE;
            anonymousClass1.invokeSuspend(unit);
            return unit;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            ReusableWindowDecorViewHost.this.updateViewHost$1(this.$view, this.$attrs, this.$configuration, this.$touchableRegion, null);
            return Unit.INSTANCE;
        }
    }

    public ReusableWindowDecorViewHost(Context context, CoroutineScope coroutineScope, Display display, int i, SurfaceControlViewHostAdapter surfaceControlViewHostAdapter, FrameLayout frameLayout) {
        this.context = context;
        this.mainScope = coroutineScope;
        this.display = display;
        this.viewHostAdapter = surfaceControlViewHostAdapter;
        this.rootView = frameLayout;
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(0, 0, 2, 8, -2);
        layoutParams.setTitle("View root of ReusableWindowDecorViewHost#" + i);
        layoutParams.setTrustedOverlay();
        this.defaultLayoutParams = layoutParams;
    }

    @Override // com.android.wm.shell.windowdecor.common.viewhost.WindowDecorViewHost
    public final int getDisplayId() {
        return this.display.getDisplayId();
    }

    @Override // com.android.wm.shell.windowdecor.common.viewhost.WindowDecorViewHost
    public final SurfaceControl getSurfaceControl() {
        return this.viewHostAdapter.rootSurface;
    }

    @Override // com.android.wm.shell.windowdecor.common.viewhost.WindowDecorViewHost
    public final void release(SurfaceControl.Transaction transaction) {
        StandaloneCoroutine standaloneCoroutine = this.currentUpdateJob;
        if (standaloneCoroutine != null) {
            standaloneCoroutine.cancel(null);
        }
        this.currentUpdateJob = null;
        SurfaceControlViewHostAdapter surfaceControlViewHostAdapter = this.viewHostAdapter;
        SurfaceControlViewHost surfaceControlViewHost = surfaceControlViewHostAdapter.viewHost;
        if (surfaceControlViewHost != null) {
            surfaceControlViewHost.release();
        }
        transaction.remove(surfaceControlViewHostAdapter.rootSurface);
    }

    @Override // com.android.wm.shell.windowdecor.common.viewhost.WindowDecorViewHost
    public final void reset() {
        boolean zIsTagEnabled = Trace.isTagEnabled(32L);
        if (zIsTagEnabled) {
            Trace.traceBegin(32L, "ReusableWindowDecorViewHost#reset");
        }
        try {
            StandaloneCoroutine standaloneCoroutine = this.currentUpdateJob;
            if (standaloneCoroutine != null) {
                standaloneCoroutine.cancel(null);
            }
            this.currentUpdateJob = null;
            updateViewHost$1(null, this.defaultLayoutParams, this.context.getResources().getConfiguration(), null, null);
            if (zIsTagEnabled) {
                Trace.traceEnd(32L);
            }
        } finally {
        }
    }

    public final String toString() {
        return ContentInViewNode$Request$$ExternalSyntheticOutline0.m("ReusableWindowDecorViewHost(rootView=", HexExtensionsKt.toHexString$default(System.identityHashCode(this.rootView)), ")");
    }

    @Override // com.android.wm.shell.windowdecor.common.viewhost.WindowDecorViewHost
    public final void updateView(View view, WindowManager.LayoutParams layoutParams, Configuration configuration, Region region, SurfaceControl.Transaction transaction) {
        androidx.tracing.Trace.beginSection("ReusableWindowDecorViewHost#updateView");
        StandaloneCoroutine standaloneCoroutine = this.currentUpdateJob;
        if (standaloneCoroutine != null) {
            standaloneCoroutine.cancel(null);
        }
        this.currentUpdateJob = null;
        updateViewHost$1(view, layoutParams, configuration, region, transaction);
        Trace.endSection();
    }

    @Override // com.android.wm.shell.windowdecor.common.viewhost.WindowDecorViewHost
    public final void updateViewAsync(View view, WindowManager.LayoutParams layoutParams, Configuration configuration, Region region) {
        androidx.tracing.Trace.beginSection("ReusableWindowDecorViewHost#updateViewAsync");
        StandaloneCoroutine standaloneCoroutine = this.currentUpdateJob;
        if (standaloneCoroutine != null) {
            standaloneCoroutine.cancel(null);
        }
        this.currentUpdateJob = null;
        this.currentUpdateJob = BuildersKt.launch$default(this.mainScope, null, null, new AnonymousClass1(view, layoutParams, configuration, region, null), 3);
        Trace.endSection();
    }

    public final void updateViewHost$1(View view, WindowManager.LayoutParams layoutParams, Configuration configuration, Region region, SurfaceControl.Transaction transaction) {
        androidx.tracing.Trace.beginSection("ReusableWindowDecorViewHost#updateViewHost");
        this.rootView.setLayoutDirection(configuration.getLayoutDirection());
        SurfaceControlViewHostAdapter surfaceControlViewHostAdapter = this.viewHostAdapter;
        surfaceControlViewHostAdapter.prepareViewHost(configuration, region);
        if (transaction != null) {
            surfaceControlViewHostAdapter.requireViewHost().getRootSurfaceControl().applyTransactionOnDraw(transaction);
        }
        if (view == null) {
            this.rootView.removeAllViews();
        } else if (!Intrinsics.areEqual(view.getParent(), this.rootView)) {
            this.rootView.removeAllViews();
            this.rootView.addView(view);
        }
        surfaceControlViewHostAdapter.updateView(this.rootView, layoutParams);
        Trace.endSection();
    }

    public static /* synthetic */ void getDefaultLayoutParams$annotations() {
    }
}
