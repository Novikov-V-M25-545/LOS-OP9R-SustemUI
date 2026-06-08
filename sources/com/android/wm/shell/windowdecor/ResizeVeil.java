package com.android.wm.shell.windowdecor;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.app.ActivityManager;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Trace;
import android.view.Choreographer;
import android.view.Display;
import android.view.LayoutInflater;
import android.view.SurfaceControl;
import android.view.SurfaceControlViewHost;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.WindowlessWindowManager;
import android.widget.ImageView;
import android.window.InputTransferToken;
import androidx.appcompat.view.menu.SubMenuBuilder$$ExternalSyntheticOutline0;
import androidx.compose.material3.ColorScheme;
import androidx.compose.material3.DynamicTonalPaletteKt;
import androidx.compose.ui.graphics.ColorKt;
import com.android.wm.shell.R;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.windowdecor.WindowDecoration;
import com.android.wm.shell.windowdecor.common.DecorThemeUtil;
import com.android.wm.shell.windowdecor.common.WindowDecorTaskResourceLoader;
import com.android.wm.shell.windowdecor.common.WindowDecorTaskResourceLoaderImpl;
import java.lang.invoke.VarHandle;
import java.util.function.Supplier;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ResizeVeil {
    public SurfaceControl backgroundSurface;
    public final Context context;
    public final ColorScheme darkColors;
    public final DecorThemeUtil decorThemeUtil;
    public Display display;
    public final DisplayController displayController;
    public ValueAnimator iconAnimator;
    public int iconSize;
    public SurfaceControl iconSurface;
    public ImageView iconView;
    public boolean isVisible;
    public final ColorScheme lightColors;
    public Job loadAppInfoJob;
    public final CoroutineScope mainScope;
    public final ResizeVeil$onDisplaysChangedListener$1 onDisplaysChangedListener;
    public SurfaceControl parentSurface;
    public View rootView;
    public final AnonymousClass1 surfaceControlBuilderFactory;
    public final Supplier surfaceControlTransactionSupplier;
    public final AnonymousClass1 surfaceControlViewHostFactory;
    public final WindowDecorTaskResourceLoader taskResourceLoader;
    public ValueAnimator veilAnimator;
    public SurfaceControl veilSurface;
    public SurfaceControlViewHost viewHost;

    /* JADX INFO: renamed from: com.android.wm.shell.windowdecor.ResizeVeil$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements WindowDecoration.SurfaceControlViewHostFactory {
    }

    /* JADX INFO: renamed from: com.android.wm.shell.windowdecor.ResizeVeil$setupResizeVeil$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C08771 extends SuspendLambda implements Function2 {
        final /* synthetic */ ActivityManager.RunningTaskInfo $taskInfo;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C08771(ActivityManager.RunningTaskInfo runningTaskInfo, Continuation continuation) {
            super(2, continuation);
            this.$taskInfo = runningTaskInfo;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            C08771 c08771 = ResizeVeil.this.new C08771(this.$taskInfo, continuation);
            c08771.L$0 = obj;
            return c08771;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C08771) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            Unit unit = Unit.INSTANCE;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                if (!CoroutineScopeKt.isActive(coroutineScope)) {
                    return unit;
                }
                WindowDecorTaskResourceLoader windowDecorTaskResourceLoader = ResizeVeil.this.taskResourceLoader;
                ActivityManager.RunningTaskInfo runningTaskInfo = this.$taskInfo;
                this.L$0 = null;
                this.label = 1;
                obj = ((WindowDecorTaskResourceLoaderImpl) windowDecorTaskResourceLoader).getVeilIcon(runningTaskInfo, this);
                if (obj == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            Bitmap bitmap = (Bitmap) obj;
            ImageView imageView = ResizeVeil.this.iconView;
            (imageView != null ? imageView : null).setImageBitmap(bitmap);
            return unit;
        }
    }

    /* JADX INFO: renamed from: com.android.wm.shell.windowdecor.ResizeVeil$showVeil$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class RunnableC08781 implements Runnable {
        public /* synthetic */ ResizeVeil this$0;

        @Override // java.lang.Runnable
        public final void run() {
            View view = this.this$0.rootView;
            if (view == null) {
                view = null;
            }
            view.requestAccessibilityFocus();
        }
    }

    public ResizeVeil(Context context, DisplayController displayController, WindowDecorTaskResourceLoader windowDecorTaskResourceLoader, CoroutineScope coroutineScope, SurfaceControl surfaceControl, Supplier supplier, ActivityManager.RunningTaskInfo runningTaskInfo) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        AnonymousClass1 anonymousClass12 = new AnonymousClass1();
        this.context = context;
        this.displayController = displayController;
        this.taskResourceLoader = windowDecorTaskResourceLoader;
        this.mainScope = coroutineScope;
        this.parentSurface = surfaceControl;
        this.surfaceControlTransactionSupplier = supplier;
        this.surfaceControlBuilderFactory = anonymousClass1;
        this.surfaceControlViewHostFactory = anonymousClass12;
        this.decorThemeUtil = new DecorThemeUtil(context);
        this.lightColors = DynamicTonalPaletteKt.dynamicLightColorScheme(context);
        this.darkColors = DynamicTonalPaletteKt.dynamicDarkColorScheme(context);
        ResizeVeil$onDisplaysChangedListener$1 resizeVeil$onDisplaysChangedListener$1 = new ResizeVeil$onDisplaysChangedListener$1();
        resizeVeil$onDisplaysChangedListener$1.$taskInfo = runningTaskInfo;
        resizeVeil$onDisplaysChangedListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.onDisplaysChangedListener = resizeVeil$onDisplaysChangedListener$1;
        setupResizeVeil(runningTaskInfo);
    }

    public final void cancelAnimation() {
        ValueAnimator valueAnimator = this.veilAnimator;
        if (valueAnimator != null) {
            valueAnimator.removeAllUpdateListeners();
        }
        ValueAnimator valueAnimator2 = this.veilAnimator;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
        this.veilAnimator = null;
        ValueAnimator valueAnimator3 = this.iconAnimator;
        if (valueAnimator3 != null) {
            valueAnimator3.removeAllUpdateListeners();
        }
        ValueAnimator valueAnimator4 = this.iconAnimator;
        if (valueAnimator4 != null) {
            valueAnimator4.cancel();
        }
        this.iconAnimator = null;
    }

    public final void dispose() {
        cancelAnimation();
        this.isVisible = false;
        Job job = this.loadAppInfoJob;
        if (job != null) {
            job.cancel(null);
        }
        SurfaceControlViewHost surfaceControlViewHost = this.viewHost;
        if (surfaceControlViewHost != null) {
            surfaceControlViewHost.release();
        }
        this.viewHost = null;
        SurfaceControl.Transaction transaction = (SurfaceControl.Transaction) this.surfaceControlTransactionSupplier.get();
        SurfaceControl surfaceControl = this.backgroundSurface;
        if (surfaceControl != null) {
            transaction.remove(surfaceControl);
        }
        this.backgroundSurface = null;
        SurfaceControl surfaceControl2 = this.iconSurface;
        if (surfaceControl2 != null) {
            transaction.remove(surfaceControl2);
        }
        this.iconSurface = null;
        SurfaceControl surfaceControl3 = this.veilSurface;
        if (surfaceControl3 != null) {
            transaction.remove(surfaceControl3);
        }
        this.veilSurface = null;
        transaction.apply();
        this.displayController.removeDisplayWindowListener(this.onDisplaysChangedListener);
    }

    public final void hideVeil() {
        if (this.isVisible) {
            cancelAnimation();
            final SurfaceControl surfaceControl = this.backgroundSurface;
            final SurfaceControl surfaceControl2 = this.iconSurface;
            if (surfaceControl == null || surfaceControl2 == null) {
                return;
            }
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
            valueAnimatorOfFloat.setDuration(200L);
            valueAnimatorOfFloat.setStartDelay(33L);
            final int i = 0;
            ResizeVeil$hideVeil$1$1 resizeVeil$hideVeil$1$1 = new ResizeVeil$hideVeil$1$1(0);
            resizeVeil$hideVeil$1$1.this$0 = this;
            resizeVeil$hideVeil$1$1.$background = surfaceControl;
            resizeVeil$hideVeil$1$1.$this_apply = valueAnimatorOfFloat;
            VarHandle.storeStoreFence();
            valueAnimatorOfFloat.addUpdateListener(resizeVeil$hideVeil$1$1);
            valueAnimatorOfFloat.addListener(new AnimatorListenerAdapter(this) { // from class: com.android.wm.shell.windowdecor.ResizeVeil$hideVeil$1$2
                public final /* synthetic */ ResizeVeil this$0;

                {
                    this.this$0 = this;
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animator) {
                    switch (i) {
                        case 0:
                            onAnimationEnd(animator);
                            break;
                        default:
                            onAnimationEnd(animator);
                            break;
                    }
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    switch (i) {
                        case 0:
                            ((SurfaceControl.Transaction) this.this$0.surfaceControlTransactionSupplier.get()).hide(surfaceControl).apply();
                            break;
                        default:
                            ((SurfaceControl.Transaction) this.this$0.surfaceControlTransactionSupplier.get()).hide(surfaceControl).apply();
                            break;
                    }
                }
            });
            this.veilAnimator = valueAnimatorOfFloat;
            ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(1.0f, 0.0f);
            valueAnimatorOfFloat2.setDuration(50L);
            final int i2 = 1;
            ResizeVeil$hideVeil$1$1 resizeVeil$hideVeil$1$12 = new ResizeVeil$hideVeil$1$1(1);
            resizeVeil$hideVeil$1$12.this$0 = this;
            resizeVeil$hideVeil$1$12.$background = surfaceControl2;
            resizeVeil$hideVeil$1$12.$this_apply = valueAnimatorOfFloat2;
            VarHandle.storeStoreFence();
            valueAnimatorOfFloat2.addUpdateListener(resizeVeil$hideVeil$1$12);
            valueAnimatorOfFloat2.addListener(new AnimatorListenerAdapter(this) { // from class: com.android.wm.shell.windowdecor.ResizeVeil$hideVeil$1$2
                public final /* synthetic */ ResizeVeil this$0;

                {
                    this.this$0 = this;
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animator) {
                    switch (i2) {
                        case 0:
                            onAnimationEnd(animator);
                            break;
                        default:
                            onAnimationEnd(animator);
                            break;
                    }
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    switch (i2) {
                        case 0:
                            ((SurfaceControl.Transaction) this.this$0.surfaceControlTransactionSupplier.get()).hide(surfaceControl2).apply();
                            break;
                        default:
                            ((SurfaceControl.Transaction) this.this$0.surfaceControlTransactionSupplier.get()).hide(surfaceControl2).apply();
                            break;
                    }
                }
            });
            this.iconAnimator = valueAnimatorOfFloat2;
            ValueAnimator valueAnimator = this.veilAnimator;
            if (valueAnimator != null) {
                valueAnimator.start();
            }
            ValueAnimator valueAnimator2 = this.iconAnimator;
            if (valueAnimator2 != null) {
                valueAnimator2.start();
            }
            this.isVisible = false;
        }
    }

    public final void relayout(Rect rect, SurfaceControl.Transaction transaction) {
        float f = 2;
        PointF pointF = new PointF((rect.width() / f) - (this.iconSize / f), (rect.height() / f) - (this.iconSize / f));
        SurfaceControl surfaceControl = this.veilSurface;
        SurfaceControl surfaceControl2 = this.iconSurface;
        if (surfaceControl == null || surfaceControl2 == null) {
            return;
        }
        transaction.setWindowCrop(surfaceControl, rect.width(), rect.height()).setPosition(surfaceControl2, pointF.x, pointF.y).setPosition(this.parentSurface, rect.left, rect.top).setWindowCrop(this.parentSurface, rect.width(), rect.height()).setFrameTimeline(Choreographer.getInstance().getVsyncId());
    }

    public final void setupResizeVeil(ActivityManager.RunningTaskInfo runningTaskInfo) {
        int i = runningTaskInfo.displayId;
        DisplayController displayController = this.displayController;
        Display display = displayController.mDisplayManager.getDisplay(i);
        this.display = display;
        if (display == null) {
            displayController.addDisplayWindowListener(this.onDisplaysChangedListener);
            return;
        }
        Trace.beginSection("ResizeVeil#setupResizeVeil");
        this.veilSurface = new SurfaceControl.Builder().setName(SubMenuBuilder$$ExternalSyntheticOutline0.m(runningTaskInfo.taskId, "Resize veil of Task=")).setContainerLayer().setHidden(true).setParent(this.parentSurface).setCallsite("ResizeVeil#setupResizeVeil").build();
        this.backgroundSurface = new SurfaceControl.Builder().setName(SubMenuBuilder$$ExternalSyntheticOutline0.m(runningTaskInfo.taskId, "Resize veil background of Task=")).setColorLayer().setHidden(true).setParent(this.veilSurface).setCallsite("ResizeVeil#setupResizeVeil").build();
        this.iconSurface = new SurfaceControl.Builder().setName(SubMenuBuilder$$ExternalSyntheticOutline0.m(runningTaskInfo.taskId, "Resize veil icon of Task=")).setContainerLayer().setHidden(true).setParent(this.veilSurface).setCallsite("ResizeVeil#setupResizeVeil").build();
        this.iconSize = this.context.getResources().getDimensionPixelSize(R.dimen.desktop_mode_resize_veil_icon_size);
        View viewInflate = LayoutInflater.from(this.context).inflate(R.layout.desktop_mode_resize_veil, (ViewGroup) null);
        this.rootView = viewInflate;
        if (viewInflate == null) {
            viewInflate = null;
        }
        this.iconView = (ImageView) viewInflate.requireViewById(R.id.veil_application_icon);
        int i2 = this.iconSize;
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(i2, i2, 2, 8, -2);
        layoutParams.setTitle("Resize veil icon window of Task=" + runningTaskInfo.taskId);
        layoutParams.inputFeatures = 1;
        layoutParams.setTrustedOverlay();
        SurfaceControlViewHost surfaceControlViewHost = new SurfaceControlViewHost(this.context, this.display, new WindowlessWindowManager(runningTaskInfo.configuration, this.iconSurface, (InputTransferToken) null), "ResizeVeil");
        this.viewHost = surfaceControlViewHost;
        View view = this.rootView;
        if (view == null) {
            view = null;
        }
        surfaceControlViewHost.setView(view, layoutParams);
        this.loadAppInfoJob = BuildersKt.launch$default(this.mainScope, null, null, new C08771(runningTaskInfo, null), 3);
        Trace.endSection();
    }

    public final void showVeil(SurfaceControl.Transaction transaction, SurfaceControl surfaceControl, Rect rect, ActivityManager.RunningTaskInfo runningTaskInfo, boolean z) {
        if (this.viewHost == null || this.isVisible) {
            transaction.apply();
            return;
        }
        final SurfaceControl surfaceControl2 = this.backgroundSurface;
        final SurfaceControl surfaceControl3 = this.iconSurface;
        if (surfaceControl2 == null || surfaceControl3 == null) {
            return;
        }
        updateTransactionWithShowVeil(transaction, surfaceControl, rect, runningTaskInfo, z);
        View view = this.rootView;
        if (view == null) {
            view = null;
        }
        RunnableC08781 runnableC08781 = new RunnableC08781();
        runnableC08781.this$0 = this;
        VarHandle.storeStoreFence();
        view.post(runnableC08781);
        if (!z) {
            transaction.apply();
            return;
        }
        cancelAnimation();
        final SurfaceControl.Transaction transaction2 = (SurfaceControl.Transaction) this.surfaceControlTransactionSupplier.get();
        final SurfaceControl.Transaction transaction3 = (SurfaceControl.Transaction) this.surfaceControlTransactionSupplier.get();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(50L);
        final int i = 0;
        ResizeVeil$showVeil$2$1 resizeVeil$showVeil$2$1 = new ResizeVeil$showVeil$2$1(0);
        resizeVeil$showVeil$2$1.$veilAnimT = transaction2;
        resizeVeil$showVeil$2$1.$background = surfaceControl2;
        resizeVeil$showVeil$2$1.$this_apply = valueAnimatorOfFloat;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat.addUpdateListener(resizeVeil$showVeil$2$1);
        valueAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.android.wm.shell.windowdecor.ResizeVeil$showVeil$2$2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
                switch (i) {
                    case 0:
                        onAnimationEnd(animator);
                        break;
                    default:
                        onAnimationEnd(animator);
                        break;
                }
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                switch (i) {
                    case 0:
                        transaction2.setAlpha(surfaceControl2, 1.0f).apply();
                        break;
                    default:
                        transaction2.setAlpha(surfaceControl2, 1.0f).apply();
                        break;
                }
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
                switch (i) {
                    case 0:
                        transaction2.show(surfaceControl2).setAlpha(surfaceControl2, 0.0f).apply();
                        break;
                    default:
                        transaction2.show(surfaceControl2).setAlpha(surfaceControl2, 0.0f).apply();
                        break;
                }
            }
        });
        this.veilAnimator = valueAnimatorOfFloat;
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat2.setDuration(50L);
        valueAnimatorOfFloat2.setStartDelay(33L);
        final int i2 = 1;
        ResizeVeil$showVeil$2$1 resizeVeil$showVeil$2$12 = new ResizeVeil$showVeil$2$1(1);
        resizeVeil$showVeil$2$12.$veilAnimT = transaction3;
        resizeVeil$showVeil$2$12.$background = surfaceControl3;
        resizeVeil$showVeil$2$12.$this_apply = valueAnimatorOfFloat2;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat2.addUpdateListener(resizeVeil$showVeil$2$12);
        valueAnimatorOfFloat2.addListener(new AnimatorListenerAdapter() { // from class: com.android.wm.shell.windowdecor.ResizeVeil$showVeil$2$2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
                switch (i2) {
                    case 0:
                        onAnimationEnd(animator);
                        break;
                    default:
                        onAnimationEnd(animator);
                        break;
                }
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                switch (i2) {
                    case 0:
                        transaction3.setAlpha(surfaceControl3, 1.0f).apply();
                        break;
                    default:
                        transaction3.setAlpha(surfaceControl3, 1.0f).apply();
                        break;
                }
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
                switch (i2) {
                    case 0:
                        transaction3.show(surfaceControl3).setAlpha(surfaceControl3, 0.0f).apply();
                        break;
                    default:
                        transaction3.show(surfaceControl3).setAlpha(surfaceControl3, 0.0f).apply();
                        break;
                }
            }
        });
        this.iconAnimator = valueAnimatorOfFloat2;
        transaction.hide(surfaceControl3).hide(surfaceControl2).apply();
        ValueAnimator valueAnimator = this.veilAnimator;
        if (valueAnimator != null) {
            valueAnimator.start();
        }
        ValueAnimator valueAnimator2 = this.iconAnimator;
        if (valueAnimator2 != null) {
            valueAnimator2.start();
        }
    }

    public final void updateTransactionWithShowVeil(SurfaceControl.Transaction transaction, SurfaceControl surfaceControl, Rect rect, ActivityManager.RunningTaskInfo runningTaskInfo, boolean z) {
        long j;
        if (this.viewHost == null || this.isVisible) {
            return;
        }
        this.isVisible = true;
        SurfaceControl surfaceControl2 = this.backgroundSurface;
        SurfaceControl surfaceControl3 = this.iconSurface;
        SurfaceControl surfaceControl4 = this.veilSurface;
        if (surfaceControl2 == null || surfaceControl3 == null || surfaceControl4 == null) {
            return;
        }
        if (!Intrinsics.areEqual(surfaceControl, this.parentSurface)) {
            transaction.reparent(surfaceControl4, surfaceControl);
            this.parentSurface = surfaceControl;
        }
        cancelAnimation();
        int iOrdinal = this.decorThemeUtil.getAppTheme(runningTaskInfo).ordinal();
        if (iOrdinal == 0) {
            j = this.lightColors.surfaceContainer;
        } else {
            if (iOrdinal != 1) {
                throw new NoWhenBranchMatchedException();
            }
            j = this.darkColors.surfaceContainer;
        }
        transaction.show(surfaceControl4).setLayer(surfaceControl4, 60000).setLayer(surfaceControl3, 1).setLayer(surfaceControl2, 0).setColor(surfaceControl2, Color.valueOf(ColorKt.m445toArgb8_81llA(j)).getComponents());
        relayout(rect, transaction);
        if (z) {
            return;
        }
        transaction.show(surfaceControl3).show(surfaceControl2).setAlpha(surfaceControl3, 1.0f).setAlpha(surfaceControl2, 1.0f);
    }

    public static /* synthetic */ void getIconView$annotations() {
    }
}
