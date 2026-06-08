package com.android.wm.shell.desktopmode;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.RectEvaluator;
import android.animation.ValueAnimator;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.view.SurfaceControl;
import android.view.SurfaceControlViewHost;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import com.android.wm.shell.R;
import com.android.wm.shell.common.DisplayLayout;
import com.android.wm.shell.common.HandlerExecutor;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.common.SyncTransactionQueue;
import com.android.wm.shell.desktopmode.DesktopModeVisualIndicator;
import com.android.wm.shell.desktopmode.DesktopTasksController;
import com.android.wm.shell.shared.bubbles.BubbleDropTargetBoundsProvider;
import com.android.wm.shell.windowdecor.WindowDecoration;
import com.android.wm.shell.windowdecor.tiling.SnapEventHandler;
import java.lang.invoke.VarHandle;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class VisualIndicatorViewContainer {
    public BubbleDropTargetBoundsProvider bubbleBoundsProvider;
    public ShellExecutor desktopExecutor;
    public SurfaceControl.Builder indicatorBuilder;
    public SurfaceControl indicatorLeash;
    public View indicatorView;
    public SurfaceControlViewHost indicatorViewHost;
    public boolean isReleased;
    public ShellExecutor mainExecutor;
    public SnapEventHandler snapEventHandler;
    public AnonymousClass1 surfaceControlViewHostFactory;
    public SyncTransactionQueue syncQueue;

    /* JADX INFO: renamed from: com.android.wm.shell.desktopmode.VisualIndicatorViewContainer$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements WindowDecoration.SurfaceControlViewHostFactory {
    }

    /* JADX INFO: renamed from: com.android.wm.shell.desktopmode.VisualIndicatorViewContainer$fadeOutIndicator$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class RunnableC08641 implements Runnable {
        public /* synthetic */ DesktopModeVisualIndicator.IndicatorType $currentType;
        public /* synthetic */ int $displayId;
        public /* synthetic */ Runnable $finishCallback;
        public /* synthetic */ DisplayLayout $layout;
        public /* synthetic */ SnapEventHandler $snapEventHandler;
        public /* synthetic */ VisualIndicatorViewContainer this$0;

        @Override // java.lang.Runnable
        public final void run() {
            final VisualIndicatorViewContainer visualIndicatorViewContainer = this.this$0;
            View view = visualIndicatorViewContainer.indicatorView;
            if (view != null) {
                DesktopModeVisualIndicator.IndicatorType indicatorType = this.$currentType;
                DisplayLayout displayLayout = this.$layout;
                int i = this.$displayId;
                SnapEventHandler snapEventHandler = this.$snapEventHandler;
                final Runnable runnable = this.$finishCallback;
                DesktopModeVisualIndicator.IndicatorType indicatorTypeValueOf = DesktopModeVisualIndicator.IndicatorType.valueOf(indicatorType.name());
                int i2 = VisualIndicatorAnimator.$r8$clinit;
                Rect indicatorBounds = VisualIndicatorAnimator.Companion.getIndicatorBounds(displayLayout, indicatorTypeValueOf, visualIndicatorViewContainer.bubbleBoundsProvider, i, snapEventHandler);
                Rect minBounds = VisualIndicatorAnimator.Companion.getMinBounds(indicatorBounds);
                view.getBackground().setBounds(indicatorBounds);
                VisualIndicatorAnimator visualIndicatorAnimator = new VisualIndicatorAnimator(view, indicatorBounds, minBounds);
                visualIndicatorAnimator.setInterpolator(new DecelerateInterpolator());
                VisualIndicatorAnimator.Companion.setupIndicatorAnimation(visualIndicatorAnimator, VisualIndicatorAnimator.AlphaAnimType.ALPHA_FADE_OUT_ANIM);
                visualIndicatorAnimator.addListener(new AnimatorListenerAdapter() { // from class: com.android.wm.shell.desktopmode.VisualIndicatorViewContainer$fadeOutIndicator$1$1$1
                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animator) {
                        Runnable runnable2 = runnable;
                        if (runnable2 != null) {
                            ((HandlerExecutor) visualIndicatorViewContainer.mainExecutor).execute(runnable2);
                        }
                    }
                });
                visualIndicatorAnimator.start();
            }
        }
    }

    public final void fadeInIndicatorInternal(DisplayLayout displayLayout, DesktopModeVisualIndicator.IndicatorType indicatorType, int i, SnapEventHandler snapEventHandler) {
        ((HandlerExecutor) this.desktopExecutor).assertCurrentThread();
        View view = this.indicatorView;
        if (view != null) {
            view.setBackgroundResource(R.drawable.desktop_windowing_transition_background);
            int i2 = VisualIndicatorAnimator.$r8$clinit;
            Rect indicatorBounds = VisualIndicatorAnimator.Companion.getIndicatorBounds(displayLayout, indicatorType, this.bubbleBoundsProvider, i, snapEventHandler);
            Rect minBounds = VisualIndicatorAnimator.Companion.getMinBounds(indicatorBounds);
            view.getBackground().setBounds(minBounds);
            VisualIndicatorAnimator visualIndicatorAnimator = new VisualIndicatorAnimator(view, minBounds, indicatorBounds);
            visualIndicatorAnimator.setInterpolator(new DecelerateInterpolator());
            VisualIndicatorAnimator.Companion.setupIndicatorAnimation(visualIndicatorAnimator, VisualIndicatorAnimator.AlphaAnimType.ALPHA_FADE_IN_ANIM);
            visualIndicatorAnimator.start();
        }
    }

    public final void fadeOutIndicator(DisplayLayout displayLayout, DesktopModeVisualIndicator.IndicatorType indicatorType, DesktopTasksController.AnonymousClass1 anonymousClass1, int i, SnapEventHandler snapEventHandler) {
        if (indicatorType == DesktopModeVisualIndicator.IndicatorType.NO_INDICATOR) {
            if (anonymousClass1 != null) {
                anonymousClass1.run();
                return;
            }
            return;
        }
        ShellExecutor shellExecutor = this.desktopExecutor;
        RunnableC08641 runnableC08641 = new RunnableC08641();
        runnableC08641.this$0 = this;
        runnableC08641.$currentType = indicatorType;
        runnableC08641.$layout = displayLayout;
        runnableC08641.$displayId = i;
        runnableC08641.$snapEventHandler = snapEventHandler;
        runnableC08641.$finishCallback = anonymousClass1;
        VarHandle.storeStoreFence();
        ((HandlerExecutor) shellExecutor).execute(runnableC08641);
    }

    public final Rect getIndicatorBounds() {
        Drawable background;
        Rect bounds;
        View view = this.indicatorView;
        return (view == null || (background = view.getBackground()) == null || (bounds = background.getBounds()) == null) ? new Rect() : bounds;
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class VisualIndicatorAnimator extends ValueAnimator {
        public static final /* synthetic */ int $r8$clinit = 0;
        public final Rect indicatorEndBounds;
        public final Rect indicatorStartBounds;
        public final View indicatorView;
        public final RectEvaluator mRectEvaluator;

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class AlphaAnimType {
            public static final /* synthetic */ AlphaAnimType[] $VALUES;
            public static final AlphaAnimType ALPHA_FADE_IN_ANIM;
            public static final AlphaAnimType ALPHA_FADE_OUT_ANIM;
            public static final AlphaAnimType ALPHA_NO_CHANGE_ANIM;

            static {
                AlphaAnimType alphaAnimType = new AlphaAnimType("ALPHA_FADE_IN_ANIM", 0);
                ALPHA_FADE_IN_ANIM = alphaAnimType;
                AlphaAnimType alphaAnimType2 = new AlphaAnimType("ALPHA_FADE_OUT_ANIM", 1);
                ALPHA_FADE_OUT_ANIM = alphaAnimType2;
                AlphaAnimType alphaAnimType3 = new AlphaAnimType("ALPHA_NO_CHANGE_ANIM", 2);
                ALPHA_NO_CHANGE_ANIM = alphaAnimType3;
                AlphaAnimType[] alphaAnimTypeArr = {alphaAnimType, alphaAnimType2, alphaAnimType3};
                $VALUES = alphaAnimTypeArr;
                EnumEntriesKt.enumEntries(alphaAnimTypeArr);
            }

            public static AlphaAnimType valueOf(String str) {
                return (AlphaAnimType) Enum.valueOf(AlphaAnimType.class, str);
            }

            public static AlphaAnimType[] values() {
                return (AlphaAnimType[]) $VALUES.clone();
            }
        }

        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public abstract class Companion {
            /* JADX WARN: Removed duplicated region for block: B:29:0x00a7  */
            /* JADX WARN: Removed duplicated region for block: B:45:0x0121  */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public static android.graphics.Rect getIndicatorBounds(com.android.wm.shell.common.DisplayLayout r8, com.android.wm.shell.desktopmode.DesktopModeVisualIndicator.IndicatorType r9, com.android.wm.shell.shared.bubbles.BubbleDropTargetBoundsProvider r10, int r11, com.android.wm.shell.windowdecor.tiling.SnapEventHandler r12) {
                /*
                    Method dump skipped, instruction units count: 396
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.desktopmode.VisualIndicatorViewContainer.VisualIndicatorAnimator.Companion.getIndicatorBounds(com.android.wm.shell.common.DisplayLayout, com.android.wm.shell.desktopmode.DesktopModeVisualIndicator$IndicatorType, com.android.wm.shell.shared.bubbles.BubbleDropTargetBoundsProvider, int, com.android.wm.shell.windowdecor.tiling.SnapEventHandler):android.graphics.Rect");
            }

            public static Rect getMinBounds(Rect rect) {
                return new Rect((int) ((rect.width() * 0.015f) + rect.left), (int) ((rect.height() * 0.015f) + rect.top), (int) (rect.right - (rect.width() * 0.015f)), (int) (rect.bottom - (rect.height() * 0.015f)));
            }

            public static void setupIndicatorAnimation(final VisualIndicatorAnimator visualIndicatorAnimator, AlphaAnimType alphaAnimType) {
                VisualIndicatorViewContainer$VisualIndicatorAnimator$Companion$setupIndicatorAnimation$1 visualIndicatorViewContainer$VisualIndicatorAnimator$Companion$setupIndicatorAnimation$1 = new VisualIndicatorViewContainer$VisualIndicatorAnimator$Companion$setupIndicatorAnimation$1();
                visualIndicatorViewContainer$VisualIndicatorAnimator$Companion$setupIndicatorAnimation$1.$animator = visualIndicatorAnimator;
                visualIndicatorViewContainer$VisualIndicatorAnimator$Companion$setupIndicatorAnimation$1.$animType = alphaAnimType;
                VarHandle.storeStoreFence();
                visualIndicatorAnimator.addUpdateListener(visualIndicatorViewContainer$VisualIndicatorAnimator$Companion$setupIndicatorAnimation$1);
                visualIndicatorAnimator.addListener(new AnimatorListenerAdapter() { // from class: com.android.wm.shell.desktopmode.VisualIndicatorViewContainer$VisualIndicatorAnimator$Companion$setupIndicatorAnimation$2
                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animator) {
                        visualIndicatorAnimator.indicatorView.getBackground().setBounds(visualIndicatorAnimator.indicatorEndBounds);
                    }
                });
                visualIndicatorAnimator.setDuration(200L);
            }
        }

        public VisualIndicatorAnimator(View view, Rect rect, Rect rect2) {
            this.indicatorView = view;
            this.indicatorStartBounds = new Rect(rect);
            this.indicatorEndBounds = rect2;
            setFloatValues(0.0f, 1.0f);
            this.mRectEvaluator = new RectEvaluator(new Rect());
        }

        public static final void access$updateIndicatorAlpha(VisualIndicatorAnimator visualIndicatorAnimator, float f, View view) {
            LayerDrawable layerDrawable = (LayerDrawable) (view != null ? view.getBackground() : null);
            float f2 = 255 * f;
            layerDrawable.findDrawableByLayerId(R.id.indicator_stroke).setAlpha((int) f2);
            layerDrawable.findDrawableByLayerId(R.id.indicator_solid).setAlpha((int) (f2 * 0.35f));
        }

        public static /* synthetic */ void getIndicatorEndBounds$annotations() {
        }

        public static /* synthetic */ void getIndicatorStartBounds$annotations() {
        }
    }

    public static /* synthetic */ void getIndicatorView$annotations() {
    }
}
