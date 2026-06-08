package com.android.systemui.animation;

import android.content.ComponentName;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Insets;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.StateListDrawable;
import android.util.Log;
import android.view.GhostView;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import com.android.internal.jank.InteractionJankMonitor;
import com.android.systemui.animation.ActivityTransitionAnimator;
import com.android.systemui.animation.TransitionAnimator;
import java.lang.invoke.VarHandle;
import java.util.LinkedList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.math.MathKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public class GhostedViewTransitionAnimatorController implements ActivityTransitionAnimator.Controller {
    public static final /* synthetic */ int $r8$clinit = 0;
    public final View _ghostedView;
    public final Drawable background;
    public WrappedDrawable backgroundDrawable;
    public final Lazy backgroundInsets$delegate;
    public FrameLayout backgroundView;
    public final ComponentName component;
    public final GhostedViewTransitionAnimatorController$detachListener$1 detachListener;
    public GhostView ghostView;
    public final Matrix ghostViewMatrix;
    public final int[] ghostedViewLocation;
    public final TransitionAnimator.State ghostedViewState;
    public final float[] initialGhostViewMatrixValues;
    public final InteractionJankMonitor interactionJankMonitor;
    public final boolean isEphemeral;
    public final boolean isLaunching;
    public final Integer launchCujType;
    public final Integer returnCujType;
    public int startBackgroundAlpha;
    public final int[] transitionContainerLocation;
    public final ActivityTransitionAnimator.TransitionCookie transitionCookie;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public abstract class Companion {
        public static GradientDrawable findGradientDrawable(Drawable drawable) {
            if (drawable instanceof GradientDrawable) {
                return (GradientDrawable) drawable;
            }
            if (drawable instanceof InsetDrawable) {
                Drawable drawable2 = ((InsetDrawable) drawable).getDrawable();
                if (drawable2 != null) {
                    return findGradientDrawable(drawable2);
                }
                return null;
            }
            if (drawable instanceof LayerDrawable) {
                LayerDrawable layerDrawable = (LayerDrawable) drawable;
                int numberOfLayers = layerDrawable.getNumberOfLayers();
                for (int i = 0; i < numberOfLayers; i++) {
                    GradientDrawable gradientDrawableFindGradientDrawable = findGradientDrawable(layerDrawable.getDrawable(i));
                    if (gradientDrawableFindGradientDrawable != null) {
                        return gradientDrawableFindGradientDrawable;
                    }
                }
            }
            if (drawable instanceof StateListDrawable) {
                return findGradientDrawable(((StateListDrawable) drawable).getCurrent());
            }
            return null;
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class WrappedDrawable extends Drawable {
        public float[] cornerRadii;
        public int currentAlpha;
        public Rect previousBounds;
        public float[] previousCornerRadii;
        public Drawable wrapped;

        public static void applyBackgroundRadii(Drawable drawable, float[] fArr) {
            if (drawable instanceof GradientDrawable) {
                ((GradientDrawable) drawable).setCornerRadii(fArr);
                return;
            }
            if (drawable instanceof InsetDrawable) {
                Drawable drawable2 = ((InsetDrawable) drawable).getDrawable();
                if (drawable2 != null) {
                    applyBackgroundRadii(drawable2, fArr);
                    return;
                }
                return;
            }
            if (drawable instanceof LayerDrawable) {
                LayerDrawable layerDrawable = (LayerDrawable) drawable;
                int numberOfLayers = layerDrawable.getNumberOfLayers();
                for (int i = 0; i < numberOfLayers; i++) {
                    applyBackgroundRadii(layerDrawable.getDrawable(i), fArr);
                }
            }
        }

        @Override // android.graphics.drawable.Drawable
        public final void draw(Canvas canvas) {
            Drawable drawable;
            Drawable drawable2;
            Drawable drawable3 = this.wrapped;
            if (drawable3 == null) {
                return;
            }
            drawable3.copyBounds(this.previousBounds);
            drawable3.setAlpha(this.currentAlpha);
            drawable3.setBounds(getBounds());
            if (this.cornerRadii[0] >= 0.0f && (drawable2 = this.wrapped) != null) {
                GradientDrawable gradientDrawableFindGradientDrawable = Companion.findGradientDrawable(drawable2);
                if (gradientDrawableFindGradientDrawable != null) {
                    float[] cornerRadii = gradientDrawableFindGradientDrawable.getCornerRadii();
                    if (cornerRadii != null) {
                        System.arraycopy(cornerRadii, 0, this.previousCornerRadii, 0, (6 & 8) != 0 ? cornerRadii.length : 6);
                    } else {
                        float cornerRadius = gradientDrawableFindGradientDrawable.getCornerRadius();
                        float[] fArr = this.previousCornerRadii;
                        fArr[0] = cornerRadius;
                        fArr[1] = cornerRadius;
                        fArr[2] = cornerRadius;
                        fArr[3] = cornerRadius;
                        fArr[4] = cornerRadius;
                        fArr[5] = cornerRadius;
                        fArr[6] = cornerRadius;
                        fArr[7] = cornerRadius;
                    }
                }
                applyBackgroundRadii(this.wrapped, this.cornerRadii);
            }
            drawable3.draw(canvas);
            drawable3.setAlpha(0);
            drawable3.setBounds(this.previousBounds);
            if (this.cornerRadii[0] < 0.0f || (drawable = this.wrapped) == null) {
                return;
            }
            applyBackgroundRadii(drawable, this.previousCornerRadii);
        }

        @Override // android.graphics.drawable.Drawable
        public final int getAlpha() {
            return this.currentAlpha;
        }

        @Override // android.graphics.drawable.Drawable
        public final int getOpacity() {
            Drawable drawable = this.wrapped;
            if (drawable == null) {
                return -2;
            }
            int alpha = drawable.getAlpha();
            drawable.setAlpha(this.currentAlpha);
            int opacity = drawable.getOpacity();
            drawable.setAlpha(alpha);
            return opacity;
        }

        @Override // android.graphics.drawable.Drawable
        public final void setAlpha(int i) {
            if (i != this.currentAlpha) {
                this.currentAlpha = i;
                invalidateSelf();
            }
        }

        @Override // android.graphics.drawable.Drawable
        public final void setColorFilter(ColorFilter colorFilter) {
            Drawable drawable = this.wrapped;
            if (drawable != null) {
                drawable.setColorFilter(colorFilter);
            }
        }
    }

    public GhostedViewTransitionAnimatorController(View view, Integer num, ActivityTransitionAnimator.TransitionCookie transitionCookie, Integer num2, boolean z, int i) {
        Drawable background = null;
        Integer num3 = (i & 2) != 0 ? null : num;
        ActivityTransitionAnimator.TransitionCookie transitionCookie2 = (i & 4) != 0 ? null : transitionCookie;
        Integer num4 = (i & 16) != 0 ? null : num2;
        boolean z2 = (i & 32) != 0 ? false : z;
        InteractionJankMonitor interactionJankMonitor = InteractionJankMonitor.getInstance();
        this.launchCujType = num3;
        this.transitionCookie = transitionCookie2;
        this.component = null;
        this.returnCujType = num4;
        this.isEphemeral = z2;
        this.interactionJankMonitor = interactionJankMonitor;
        this.isLaunching = true;
        this.transitionContainerLocation = new int[2];
        float[] fArr = new float[9];
        for (int i2 = 0; i2 < 9; i2++) {
            fArr[i2] = 0.0f;
        }
        this.initialGhostViewMatrixValues = fArr;
        this.ghostViewMatrix = new Matrix();
        GhostedViewTransitionAnimatorController$$ExternalSyntheticLambda0 ghostedViewTransitionAnimatorController$$ExternalSyntheticLambda0 = new GhostedViewTransitionAnimatorController$$ExternalSyntheticLambda0();
        ghostedViewTransitionAnimatorController$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.backgroundInsets$delegate = LazyKt__LazyJVMKt.lazy(ghostedViewTransitionAnimatorController$$ExternalSyntheticLambda0);
        this.startBackgroundAlpha = 255;
        this.ghostedViewLocation = new int[2];
        this.ghostedViewState = new TransitionAnimator.State(0, 0, 0, 0, 0.0f, 0.0f, 63);
        GhostedViewTransitionAnimatorController$detachListener$1 ghostedViewTransitionAnimatorController$detachListener$1 = new GhostedViewTransitionAnimatorController$detachListener$1();
        ghostedViewTransitionAnimatorController$detachListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.detachListener = ghostedViewTransitionAnimatorController$detachListener$1;
        this._ghostedView = view;
        if (!(view instanceof LaunchableView)) {
            throw new IllegalArgumentException("A GhostedViewLaunchAnimatorController was created from a View that does not implement LaunchableView. This can lead to subtle bugs where the visibility of the View we are launching from is not what we expected.");
        }
        view.getClass();
        if (view.getBackground() == null) {
            LinkedList linkedList = new LinkedList();
            linkedList.add(view);
            while (true) {
                if (linkedList.isEmpty()) {
                    break;
                }
                View view2 = (View) linkedList.remove(0);
                if (view2.getBackground() != null) {
                    background = view2.getBackground();
                    break;
                } else if (view2 instanceof ViewGroup) {
                    ViewGroup viewGroup = (ViewGroup) view2;
                    int childCount = viewGroup.getChildCount();
                    for (int i3 = 0; i3 < childCount; i3++) {
                        linkedList.add(viewGroup.getChildAt(i3));
                    }
                }
            }
        } else {
            background = view.getBackground();
        }
        this.background = background;
        if (this.isEphemeral) {
            View view3 = this._ghostedView;
            view3.getClass();
            view3.addOnAttachStateChangeListener(this.detachListener);
        }
    }

    @Override // com.android.systemui.animation.TransitionAnimator.Controller
    public final TransitionAnimator.State createAnimatorState() {
        TransitionAnimator.State state = new TransitionAnimator.State(0, 0, 0, 0, getCurrentTopCornerRadius(), getCurrentBottomCornerRadius(), 15);
        fillGhostedViewState(state);
        return state;
    }

    public final void fillGhostedViewState(TransitionAnimator.State state) {
        Rect rect;
        View view = this._ghostedView;
        view.getClass();
        int[] iArr = this.ghostedViewLocation;
        view.getLocationOnScreen(iArr);
        Insets insets = (Insets) this.backgroundInsets$delegate.getValue();
        View view2 = this._ghostedView;
        view2.getClass();
        if (view2 instanceof LaunchableView) {
            KeyEvent.Callback callback = this._ghostedView;
            callback.getClass();
            rect = ((LaunchableView) callback).getPaddingForLaunchAnimation();
        } else {
            rect = new Rect();
        }
        int i = iArr[1];
        state.top = insets.top + i + rect.top;
        View view3 = this._ghostedView;
        view3.getClass();
        float height = view3.getHeight();
        View view4 = this._ghostedView;
        view4.getClass();
        state.bottom = ((MathKt.roundToInt(view4.getScaleY() * height) + i) - insets.bottom) + rect.bottom;
        int i2 = iArr[0];
        state.left = insets.left + i2 + rect.left;
        View view5 = this._ghostedView;
        view5.getClass();
        float width = view5.getWidth();
        View view6 = this._ghostedView;
        view6.getClass();
        state.right = ((MathKt.roundToInt(view6.getScaleX() * width) + i2) - insets.right) + rect.right;
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
    public final ComponentName getComponent() {
        return this.component;
    }

    public float getCurrentBottomCornerRadius() {
        GradientDrawable gradientDrawableFindGradientDrawable;
        Drawable drawable = this.background;
        if (drawable == null || (gradientDrawableFindGradientDrawable = Companion.findGradientDrawable(drawable)) == null) {
            return 0.0f;
        }
        float[] cornerRadii = gradientDrawableFindGradientDrawable.getCornerRadii();
        float cornerRadius = cornerRadii != null ? cornerRadii[4] : gradientDrawableFindGradientDrawable.getCornerRadius();
        View view = this._ghostedView;
        view.getClass();
        return view.getScaleX() * cornerRadius;
    }

    public float getCurrentTopCornerRadius() {
        GradientDrawable gradientDrawableFindGradientDrawable;
        Drawable drawable = this.background;
        if (drawable == null || (gradientDrawableFindGradientDrawable = Companion.findGradientDrawable(drawable)) == null) {
            return 0.0f;
        }
        float[] cornerRadii = gradientDrawableFindGradientDrawable.getCornerRadii();
        float cornerRadius = cornerRadii != null ? cornerRadii[0] : gradientDrawableFindGradientDrawable.getCornerRadius();
        View view = this._ghostedView;
        view.getClass();
        return view.getScaleX() * cornerRadius;
    }

    @Override // com.android.systemui.animation.TransitionAnimator.Controller
    public final ViewGroup getTransitionContainer() {
        View view = this._ghostedView;
        view.getClass();
        return (ViewGroup) view.getRootView();
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
    public final ActivityTransitionAnimator.TransitionCookie getTransitionCookie() {
        return this.transitionCookie;
    }

    @Override // com.android.systemui.animation.TransitionAnimator.Controller
    public final boolean isLaunching() {
        return this.isLaunching;
    }

    @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
    public final void onDispose() {
        View view = this._ghostedView;
        view.getClass();
        view.removeOnAttachStateChangeListener(this.detachListener);
    }

    @Override // com.android.systemui.animation.TransitionAnimator.Controller
    public final void onTransitionAnimationEnd(boolean z) {
        Drawable drawable;
        if (this.ghostView == null) {
            return;
        }
        Integer num = this.isLaunching ? this.launchCujType : this.returnCujType;
        if (num != null) {
            this.interactionJankMonitor.end(num.intValue());
        }
        WrappedDrawable wrappedDrawable = this.backgroundDrawable;
        if (wrappedDrawable != null && (drawable = wrappedDrawable.wrapped) != null) {
            drawable.setAlpha(this.startBackgroundAlpha);
        }
        View view = this._ghostedView;
        view.getClass();
        GhostView.removeGhost(view);
        FrameLayout frameLayout = this.backgroundView;
        if (frameLayout != null) {
            getTransitionContainer().getOverlay().remove(frameLayout);
        }
        View view2 = this._ghostedView;
        view2.getClass();
        if (view2 instanceof LaunchableView) {
            KeyEvent.Callback callback = this._ghostedView;
            callback.getClass();
            ((LaunchableView) callback).setShouldBlockVisibilityChanges(false);
            KeyEvent.Callback callback2 = this._ghostedView;
            callback2.getClass();
            ((LaunchableView) callback2).onActivityLaunchAnimationEnd();
        } else {
            View view3 = this._ghostedView;
            view3.getClass();
            view3.setVisibility(4);
            View view4 = this._ghostedView;
            view4.getClass();
            view4.setVisibility(0);
            View view5 = this._ghostedView;
            view5.getClass();
            view5.invalidate();
        }
        if (this.isEphemeral) {
            onDispose();
        }
    }

    @Override // com.android.systemui.animation.TransitionAnimator.Controller
    public final void onTransitionAnimationProgress(TransitionAnimator.State state, float f, float f2) {
        GhostView ghostView = this.ghostView;
        if (ghostView == null) {
            return;
        }
        FrameLayout frameLayout = this.backgroundView;
        frameLayout.getClass();
        if (state.visible) {
            View view = this._ghostedView;
            view.getClass();
            if (view.isAttachedToWindow()) {
                if (ghostView.getVisibility() == 4) {
                    ghostView.setVisibility(0);
                    frameLayout.setVisibility(0);
                }
                TransitionAnimator.State state2 = this.ghostedViewState;
                fillGhostedViewState(state2);
                int i = state.left - state2.left;
                int i2 = state.right - state2.right;
                int i3 = state.top - state2.top;
                int i4 = state.bottom - state2.bottom;
                float fMin = Math.min(state.getWidth() / state2.getWidth(), state.getHeight() / state2.getHeight());
                View view2 = this._ghostedView;
                view2.getClass();
                if (view2.getParent() instanceof ViewGroup) {
                    View view3 = this._ghostedView;
                    view3.getClass();
                    GhostView.calculateMatrix(view3, getTransitionContainer(), this.ghostViewMatrix);
                }
                ViewGroup transitionContainer = getTransitionContainer();
                int[] iArr = this.transitionContainerLocation;
                transitionContainer.getLocationOnScreen(iArr);
                this.ghostViewMatrix.postScale(fMin, fMin, state2.getCenterX() - iArr[0], state2.getCenterY() - iArr[1]);
                this.ghostViewMatrix.postTranslate((i + i2) / 2.0f, (i3 + i4) / 2.0f);
                ghostView.setAnimationMatrix(this.ghostViewMatrix);
                Insets insets = (Insets) this.backgroundInsets$delegate.getValue();
                int i5 = state.top - insets.top;
                int i6 = state.left - insets.left;
                int i7 = state.right + insets.right;
                int i8 = state.bottom + insets.bottom;
                frameLayout.setTop(i5 - iArr[1]);
                frameLayout.setBottom(i8 - iArr[1]);
                frameLayout.setLeft(i6 - iArr[0]);
                frameLayout.setRight(i7 - iArr[0]);
                WrappedDrawable wrappedDrawable = this.backgroundDrawable;
                wrappedDrawable.getClass();
                if (wrappedDrawable.wrapped != null) {
                    float f3 = state.topCornerRadius;
                    float f4 = state.bottomCornerRadius;
                    WrappedDrawable wrappedDrawable2 = this.backgroundDrawable;
                    if (wrappedDrawable2 != null) {
                        float[] fArr = wrappedDrawable2.cornerRadii;
                        fArr[0] = f3;
                        fArr[1] = f3;
                        fArr[2] = f3;
                        fArr[3] = f3;
                        fArr[4] = f4;
                        fArr[5] = f4;
                        fArr[6] = f4;
                        fArr[7] = f4;
                        wrappedDrawable2.invalidateSelf();
                        return;
                    }
                    return;
                }
                return;
            }
        }
        if (ghostView.getVisibility() == 0) {
            ghostView.setVisibility(4);
            View view4 = this._ghostedView;
            view4.getClass();
            view4.setTransitionVisibility(4);
            frameLayout.setVisibility(4);
        }
    }

    @Override // com.android.systemui.animation.TransitionAnimator.Controller
    public final void onTransitionAnimationStart(boolean z) {
        Matrix animationMatrix;
        ViewParent parent;
        View view = this._ghostedView;
        view.getClass();
        if (!(view.getParent() instanceof ViewGroup)) {
            Log.w("GhostedViewTransitionAnimatorController", "Skipping animation as ghostedView is not attached to a ViewGroup");
            return;
        }
        FrameLayout frameLayout = new FrameLayout(getTransitionContainer().getContext());
        getTransitionContainer().getOverlay().add(frameLayout);
        this.backgroundView = frameLayout;
        Drawable drawable = this.background;
        this.startBackgroundAlpha = drawable != null ? drawable.getAlpha() : 255;
        Drawable drawable2 = this.background;
        WrappedDrawable wrappedDrawable = new WrappedDrawable();
        wrappedDrawable.wrapped = drawable2;
        wrappedDrawable.currentAlpha = 255;
        wrappedDrawable.previousBounds = new Rect();
        float[] fArr = new float[8];
        for (int i = 0; i < 8; i++) {
            fArr[i] = -1.0f;
        }
        wrappedDrawable.cornerRadii = fArr;
        wrappedDrawable.previousCornerRadii = new float[8];
        VarHandle.storeStoreFence();
        this.backgroundDrawable = wrappedDrawable;
        FrameLayout frameLayout2 = this.backgroundView;
        if (frameLayout2 != null) {
            frameLayout2.setBackground(wrappedDrawable);
        }
        KeyEvent.Callback callback = this._ghostedView;
        callback.getClass();
        LaunchableView launchableView = callback instanceof LaunchableView ? (LaunchableView) callback : null;
        if (launchableView != null) {
            launchableView.setShouldBlockVisibilityChanges(true);
        }
        try {
            View view2 = this._ghostedView;
            view2.getClass();
            this.ghostView = GhostView.addGhost(view2, getTransitionContainer());
        } catch (Exception e) {
            Log.e("GhostedViewTransitionAnimatorController", "Failed to create ghostView", e);
        }
        GhostView ghostView = this.ghostView;
        ViewParent parent2 = (ghostView == null || (parent = ghostView.getParent()) == null) ? null : parent.getParent();
        ViewGroup viewGroup = parent2 instanceof ViewGroup ? (ViewGroup) parent2 : null;
        if (viewGroup != null) {
            viewGroup.setClipChildren(false);
            viewGroup.setClipToPadding(false);
        }
        GhostView ghostView2 = this.ghostView;
        if (ghostView2 == null || (animationMatrix = ghostView2.getAnimationMatrix()) == null) {
            animationMatrix = Matrix.IDENTITY_MATRIX;
        }
        animationMatrix.getValues(this.initialGhostViewMatrixValues);
        Integer num = this.isLaunching ? this.launchCujType : this.returnCujType;
        if (num != null) {
            int iIntValue = num.intValue();
            InteractionJankMonitor interactionJankMonitor = this.interactionJankMonitor;
            View view3 = this._ghostedView;
            view3.getClass();
            interactionJankMonitor.begin(view3, iIntValue);
        }
    }

    @Override // com.android.systemui.animation.TransitionAnimator.Controller
    public final void setTransitionContainer(ViewGroup viewGroup) {
    }
}
