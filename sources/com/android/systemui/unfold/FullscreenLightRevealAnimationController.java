package com.android.systemui.unfold;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Trace;
import android.view.DisplayInfo;
import android.view.SurfaceControl;
import android.view.SurfaceControlViewHost;
import android.view.SurfaceSession;
import android.view.WindowManager;
import android.view.WindowlessWindowManager;
import android.window.InputTransferToken;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.settings.DisplayTracker;
import com.android.systemui.statusbar.LightRevealEffect;
import com.android.systemui.statusbar.LightRevealScrim;
import com.android.systemui.unfold.updates.RotationChangeProvider;
import com.android.systemui.util.concurrency.ExecutorImpl;
import com.android.systemui.util.concurrency.ThreadFactoryImpl;
import com.android.wm.shell.common.HandlerExecutor;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.displayareahelper.DisplayAreaHelperController;
import com.android.wm.shell.displayareahelper.DisplayAreaHelperController$$ExternalSyntheticLambda0;
import java.lang.invoke.VarHandle;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.Executor;
import java.util.function.Consumer;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.ExecutorsKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class FullscreenLightRevealAnimationController {
    public CoroutineScope applicationScope;
    public ExecutorImpl bgExecutor;
    public Handler bgHandler;
    public Context context;
    public int currentRotation;
    public Optional displayAreaHelper;
    public Function1 displaySelector;
    public DisplayTracker displayTracker;
    public Executor executor;
    public List internalDisplayInfos;
    public boolean isTouchBlocked;
    public Function1 lightRevealEffectFactory;
    public String overlayTitle;
    public SurfaceControlViewHost root;
    public RotationChangeProvider rotationChangeProvider;
    public RotationWatcher rotationWatcher;
    public LightRevealScrim scrimView;
    public ThreadFactoryImpl threadFactory;
    public WindowlessWindowManager wwm;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class RotationWatcher implements RotationChangeProvider.RotationListener {
        public /* synthetic */ FullscreenLightRevealAnimationController this$0;

        @Override // com.android.systemui.unfold.updates.RotationChangeProvider.RotationListener
        public final void onRotationChanged(int i) {
            FullscreenLightRevealAnimationController fullscreenLightRevealAnimationController = this.this$0;
            boolean zIsTagEnabled = Trace.isTagEnabled(4096L);
            if (zIsTagEnabled) {
                Trace.traceBegin(4096L, "FullscreenLightRevealAnimation#onRotationChanged");
            }
            try {
                fullscreenLightRevealAnimationController.ensureInBackground();
                if (fullscreenLightRevealAnimationController.currentRotation != i) {
                    fullscreenLightRevealAnimationController.currentRotation = i;
                    LightRevealScrim lightRevealScrim = fullscreenLightRevealAnimationController.scrimView;
                    if (lightRevealScrim != null) {
                        lightRevealScrim.setRevealEffect((LightRevealEffect) fullscreenLightRevealAnimationController.lightRevealEffectFactory.invoke(Integer.valueOf(i)));
                    }
                    SurfaceControlViewHost surfaceControlViewHost = fullscreenLightRevealAnimationController.root;
                    if (surfaceControlViewHost != null) {
                        surfaceControlViewHost.relayout(fullscreenLightRevealAnimationController.getLayoutParams());
                    }
                }
                if (zIsTagEnabled) {
                    Trace.traceEnd(4096L);
                }
            } catch (Throwable th) {
                if (zIsTagEnabled) {
                    Trace.traceEnd(4096L);
                }
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.unfold.FullscreenLightRevealAnimationController$init$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements Consumer {
        public /* synthetic */ FullscreenLightRevealAnimationController this$0;

        /* JADX INFO: renamed from: com.android.systemui.unfold.FullscreenLightRevealAnimationController$init$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class C04631 extends SuspendLambda implements Function2 {
            final /* synthetic */ SurfaceControl.Builder $builder;
            int label;
            final /* synthetic */ FullscreenLightRevealAnimationController this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C04631(SurfaceControl.Builder builder, FullscreenLightRevealAnimationController fullscreenLightRevealAnimationController, Continuation continuation) {
                super(2, continuation);
                this.$builder = builder;
                this.this$0 = fullscreenLightRevealAnimationController;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C04631(this.$builder, this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                C04631 c04631 = (C04631) create((CoroutineScope) obj, (Continuation) obj2);
                Unit unit = Unit.INSTANCE;
                c04631.invokeSuspend(unit);
                return unit;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                SurfaceControl surfaceControlBuild = this.$builder.build();
                new SurfaceControl.Transaction().setLayer(surfaceControlBuild, 2147483646).show(surfaceControlBuild).apply();
                this.this$0.wwm = new WindowlessWindowManager(this.this$0.context.getResources().getConfiguration(), surfaceControlBuild, (InputTransferToken) null);
                return Unit.INSTANCE;
            }
        }

        @Override // java.util.function.Consumer
        public final void accept(Object obj) {
            FullscreenLightRevealAnimationController fullscreenLightRevealAnimationController = this.this$0;
            CoroutineTracingKt.launchTraced$default(fullscreenLightRevealAnimationController.applicationScope, null, ExecutorsKt.from(fullscreenLightRevealAnimationController.executor), null, new C04631((SurfaceControl.Builder) obj, this.this$0, null), 5);
        }
    }

    public final void addOverlay(float f, Runnable runnable) {
        if (this.wwm == null) {
            if (runnable != null) {
                runnable.run();
                return;
            }
            return;
        }
        ensureInBackground();
        ensureOverlayRemoved();
        WindowlessWindowManager windowlessWindowManager = this.wwm;
        if (windowlessWindowManager == null) {
            windowlessWindowManager = null;
        }
        ExecutorImpl executorImpl = this.bgExecutor;
        if (executorImpl == null) {
            executorImpl = null;
        }
        Context context = this.context;
        SurfaceControlViewHost surfaceControlViewHost = new SurfaceControlViewHost(context, context.getDisplay(), windowlessWindowManager, "FullscreenLightRevealAnimationController");
        WindowManager.LayoutParams layoutParams = getLayoutParams();
        LightRevealScrim lightRevealScrim = new LightRevealScrim(this.context, null, Integer.valueOf(layoutParams.width), Integer.valueOf(layoutParams.height));
        lightRevealScrim.setRevealEffect((LightRevealEffect) this.lightRevealEffectFactory.invoke(Integer.valueOf(this.currentRotation)));
        lightRevealScrim.setRevealAmount(f);
        surfaceControlViewHost.setView(lightRevealScrim, layoutParams);
        if (runnable != null) {
            Trace.beginAsyncSection("FullscreenLightRevealAnimation#relayout", 0);
            FullscreenLightRevealAnimationController$prepareOverlay$1 fullscreenLightRevealAnimationController$prepareOverlay$1 = new FullscreenLightRevealAnimationController$prepareOverlay$1();
            fullscreenLightRevealAnimationController$prepareOverlay$1.$bgExecutor = executorImpl;
            fullscreenLightRevealAnimationController$prepareOverlay$1.$onOverlayReady = runnable;
            VarHandle.storeStoreFence();
            surfaceControlViewHost.relayout(layoutParams, fullscreenLightRevealAnimationController$prepareOverlay$1);
        }
        this.root = surfaceControlViewHost;
        this.scrimView = lightRevealScrim;
    }

    public final void ensureInBackground() {
        if (!Intrinsics.areEqual(Looper.myLooper(), this.bgHandler.getLooper())) {
            throw new IllegalStateException("Not being executed in the background!");
        }
    }

    public final void ensureOverlayRemoved() {
        ensureInBackground();
        boolean zIsTagEnabled = Trace.isTagEnabled(4096L);
        if (zIsTagEnabled) {
            Trace.traceBegin(4096L, "ensureOverlayRemoved");
        }
        try {
            SurfaceControlViewHost surfaceControlViewHost = this.root;
            if (surfaceControlViewHost != null) {
                surfaceControlViewHost.release();
            }
            this.root = null;
            this.scrimView = null;
            if (zIsTagEnabled) {
                Trace.traceEnd(4096L);
            }
        } catch (Throwable th) {
            if (zIsTagEnabled) {
                Trace.traceEnd(4096L);
            }
            throw th;
        }
    }

    public final WindowManager.LayoutParams getLayoutParams() {
        DisplayInfo displayInfo = (DisplayInfo) this.displaySelector.invoke(this.internalDisplayInfos);
        if (displayInfo == null) {
            throw new IllegalArgumentException("No internal displays found!");
        }
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        int i = this.currentRotation;
        if (i == 0 || i == 2) {
            layoutParams.height = displayInfo.getNaturalHeight();
            layoutParams.width = displayInfo.getNaturalWidth();
        } else {
            layoutParams.height = displayInfo.getNaturalWidth();
            layoutParams.width = displayInfo.getNaturalHeight();
        }
        layoutParams.format = -3;
        layoutParams.type = 2026;
        layoutParams.setTitle(this.overlayTitle);
        layoutParams.layoutInDisplayCutoutMode = 3;
        layoutParams.setFitInsetsTypes(0);
        layoutParams.flags = 24;
        layoutParams.setTrustedOverlay();
        layoutParams.packageName = this.context.getOpPackageName();
        return layoutParams;
    }

    public final void init() {
        this.bgExecutor = new ExecutorImpl(this.bgHandler.getLooper());
        this.rotationChangeProvider.addCallback((RotationChangeProvider.RotationListener) this.rotationWatcher);
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        SurfaceControl.Builder name = new SurfaceControl.Builder(new SurfaceSession()).setContainerLayer().setName("FoldUnfoldAnimationContainer");
        DisplayAreaHelperController displayAreaHelperController = (DisplayAreaHelperController) this.displayAreaHelper.get();
        this.displayTracker.getClass();
        ShellExecutor shellExecutor = displayAreaHelperController.mExecutor;
        DisplayAreaHelperController$$ExternalSyntheticLambda0 displayAreaHelperController$$ExternalSyntheticLambda0 = new DisplayAreaHelperController$$ExternalSyntheticLambda0();
        displayAreaHelperController$$ExternalSyntheticLambda0.f$0 = displayAreaHelperController;
        displayAreaHelperController$$ExternalSyntheticLambda0.f$2 = name;
        displayAreaHelperController$$ExternalSyntheticLambda0.f$3 = anonymousClass1;
        VarHandle.storeStoreFence();
        ((HandlerExecutor) shellExecutor).execute(displayAreaHelperController$$ExternalSyntheticLambda0);
    }
}
