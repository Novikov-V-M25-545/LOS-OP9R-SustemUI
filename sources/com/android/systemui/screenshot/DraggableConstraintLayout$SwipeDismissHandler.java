package com.android.systemui.screenshot;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.util.DisplayMetrics;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import com.android.systemui.clipboardoverlay.ClipboardOverlayView;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DraggableConstraintLayout$SwipeDismissHandler implements View.OnTouchListener {
    public int mDirectionX;
    public ValueAnimator mDismissAnimation;
    public DisplayMetrics mDisplayMetrics;
    public GestureDetector mGestureDetector;
    public float mPreviousX;
    public float mStartX;
    public ClipboardOverlayView mView;
    public /* synthetic */ ClipboardOverlayView this$0;

    /* JADX INFO: renamed from: com.android.systemui.screenshot.DraggableConstraintLayout$SwipeDismissHandler$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 extends AnimatorListenerAdapter {
        public boolean mCancelled;

        public AnonymousClass1() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animator) {
            super.onAnimationCancel(animator);
            this.mCancelled = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            if (this.mCancelled) {
                return;
            }
            DraggableConstraintLayout$SwipeDismissHandler.this.this$0.mCallbacks.onDismissComplete();
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class SwipeDismissGestureListener extends GestureDetector.SimpleOnGestureListener {
        public SwipeDismissGestureListener() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
            if (DraggableConstraintLayout$SwipeDismissHandler.this.mView.getTranslationX() * f <= 0.0f) {
                return false;
            }
            ValueAnimator valueAnimator = DraggableConstraintLayout$SwipeDismissHandler.this.mDismissAnimation;
            if (valueAnimator != null && valueAnimator.isRunning()) {
                return false;
            }
            ValueAnimator valueAnimatorCreateSwipeDismissAnimation = DraggableConstraintLayout$SwipeDismissHandler.this.createSwipeDismissAnimation(f / 1000.0f);
            DraggableConstraintLayout$SwipeDismissHandler.this.this$0.mCallbacks.onSwipeDismissInitiated(valueAnimatorCreateSwipeDismissAnimation);
            DraggableConstraintLayout$SwipeDismissHandler draggableConstraintLayout$SwipeDismissHandler = DraggableConstraintLayout$SwipeDismissHandler.this;
            draggableConstraintLayout$SwipeDismissHandler.mDismissAnimation = valueAnimatorCreateSwipeDismissAnimation;
            valueAnimatorCreateSwipeDismissAnimation.addListener(draggableConstraintLayout$SwipeDismissHandler.new AnonymousClass1());
            draggableConstraintLayout$SwipeDismissHandler.mDismissAnimation.start();
            return true;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
            DraggableConstraintLayout$SwipeDismissHandler.this.mView.setTranslationX(motionEvent2.getRawX() - DraggableConstraintLayout$SwipeDismissHandler.this.mStartX);
            DraggableConstraintLayout$SwipeDismissHandler draggableConstraintLayout$SwipeDismissHandler = DraggableConstraintLayout$SwipeDismissHandler.this;
            float rawX = motionEvent2.getRawX();
            DraggableConstraintLayout$SwipeDismissHandler draggableConstraintLayout$SwipeDismissHandler2 = DraggableConstraintLayout$SwipeDismissHandler.this;
            draggableConstraintLayout$SwipeDismissHandler.mDirectionX = rawX < draggableConstraintLayout$SwipeDismissHandler2.mPreviousX ? -1 : 1;
            draggableConstraintLayout$SwipeDismissHandler2.mPreviousX = motionEvent2.getRawX();
            return true;
        }
    }

    public final ValueAnimator createSwipeDismissAnimation(float f) {
        int right;
        float fMin = Math.min(3.0f, Math.max(1.0f, f));
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        float translationX = this.mView.getTranslationX();
        int layoutDirection = this.mView.getContext().getResources().getConfiguration().getLayoutDirection();
        if (translationX > 0.0f || (translationX == 0.0f && layoutDirection == 1)) {
            right = this.mDisplayMetrics.widthPixels;
        } else {
            View viewFindViewById = this.this$0.findViewById(R.id.actions_container_background);
            right = (viewFindViewById == null ? 0 : viewFindViewById.getRight()) * (-1);
        }
        float f2 = right - translationX;
        float fMin2 = Math.min(Math.abs(f2), FloatingWindowUtil.dpToPx(this.mDisplayMetrics, 400.0f));
        float fCopySign = Math.copySign(fMin2, f2);
        DraggableConstraintLayout$SwipeDismissHandler$$ExternalSyntheticLambda0 draggableConstraintLayout$SwipeDismissHandler$$ExternalSyntheticLambda0 = new DraggableConstraintLayout$SwipeDismissHandler$$ExternalSyntheticLambda0();
        draggableConstraintLayout$SwipeDismissHandler$$ExternalSyntheticLambda0.f$0 = this;
        draggableConstraintLayout$SwipeDismissHandler$$ExternalSyntheticLambda0.f$1 = translationX;
        draggableConstraintLayout$SwipeDismissHandler$$ExternalSyntheticLambda0.f$2 = fCopySign;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat.addUpdateListener(draggableConstraintLayout$SwipeDismissHandler$$ExternalSyntheticLambda0);
        valueAnimatorOfFloat.setDuration((long) Math.abs(fMin2 / fMin));
        return valueAnimatorOfFloat;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        boolean zOnTouchEvent = this.mGestureDetector.onTouchEvent(motionEvent);
        this.this$0.mCallbacks.onInteraction();
        if (motionEvent.getActionMasked() == 0) {
            float rawX = motionEvent.getRawX();
            this.mStartX = rawX;
            this.mPreviousX = rawX;
            return true;
        }
        if (motionEvent.getActionMasked() != 1) {
            return zOnTouchEvent;
        }
        ValueAnimator valueAnimator = this.mDismissAnimation;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            return true;
        }
        float translationX = this.mView.getTranslationX();
        if (this.mDirectionX * translationX > 0.0f && Math.abs(translationX) >= FloatingWindowUtil.dpToPx(this.mDisplayMetrics, 20.0f)) {
            ValueAnimator valueAnimatorCreateSwipeDismissAnimation = createSwipeDismissAnimation(FloatingWindowUtil.dpToPx(this.mDisplayMetrics, 1.0f));
            this.this$0.mCallbacks.onSwipeDismissInitiated(valueAnimatorCreateSwipeDismissAnimation);
            this.mDismissAnimation = valueAnimatorCreateSwipeDismissAnimation;
            valueAnimatorCreateSwipeDismissAnimation.addListener(new AnonymousClass1());
            this.mDismissAnimation.start();
            return true;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        float translationX2 = this.mView.getTranslationX();
        DraggableConstraintLayout$SwipeDismissHandler$$ExternalSyntheticLambda1 draggableConstraintLayout$SwipeDismissHandler$$ExternalSyntheticLambda1 = new DraggableConstraintLayout$SwipeDismissHandler$$ExternalSyntheticLambda1();
        draggableConstraintLayout$SwipeDismissHandler$$ExternalSyntheticLambda1.f$0 = this;
        draggableConstraintLayout$SwipeDismissHandler$$ExternalSyntheticLambda1.f$1 = translationX2;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat.addUpdateListener(draggableConstraintLayout$SwipeDismissHandler$$ExternalSyntheticLambda1);
        valueAnimatorOfFloat.start();
        return true;
    }
}
