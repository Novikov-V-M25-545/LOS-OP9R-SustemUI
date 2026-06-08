package com.android.systemui.util.animation;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PointF;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import com.android.systemui.animation.LaunchableView;
import com.android.systemui.animation.LaunchableViewDelegate;
import com.android.systemui.statusbar.CrossFadeHelper;
import java.lang.invoke.VarHandle;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class TransitionLayout extends ConstraintLayout implements LaunchableView {
    public final Rect boundsRect;
    public TransitionViewState currentState;
    public final LaunchableViewDelegate delegate;
    public int desiredMeasureHeight;
    public int desiredMeasureWidth;
    public boolean isPreDrawApplicatorRegistered;
    public boolean measureAsConstraint;
    public final Set originalGoneChildrenSet;
    public final Map originalViewAlphas;
    public final TransitionLayout$preDrawApplicator$1 preDrawApplicator;
    public boolean updateScheduled;

    public TransitionLayout(Context context) {
        this(context, null, 0, 6, null);
    }

    public final void applyCurrentState() {
        int childCount = getChildCount();
        PointF pointF = this.currentState.contentTranslation;
        int i = (int) pointF.x;
        int i2 = (int) pointF.y;
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            WidgetState widgetState = (WidgetState) this.currentState.widgetStates.get(Integer.valueOf(childAt.getId()));
            if (widgetState != null) {
                Integer numValueOf = (!(childAt instanceof TextView) || widgetState.width >= widgetState.measureWidth) ? null : Integer.valueOf(((TextView) childAt).getLayout().getParagraphDirection(0) == -1 ? widgetState.measureWidth - widgetState.width : 0);
                if (childAt.getMeasuredWidth() != widgetState.measureWidth || childAt.getMeasuredHeight() != widgetState.measureHeight) {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(widgetState.measureWidth, 1073741824), View.MeasureSpec.makeMeasureSpec(widgetState.measureHeight, 1073741824));
                    childAt.layout(0, 0, childAt.getMeasuredWidth(), childAt.getMeasuredHeight());
                }
                int iIntValue = numValueOf != null ? numValueOf.intValue() : 0;
                int i4 = (((int) widgetState.x) + i) - iIntValue;
                int i5 = ((int) widgetState.y) + i2;
                boolean z = numValueOf != null;
                childAt.setLeftTopRightBottom(i4, i5, (z ? widgetState.measureWidth : widgetState.width) + i4, (z ? widgetState.measureHeight : widgetState.height) + i5);
                childAt.setScaleX(widgetState.scale);
                childAt.setScaleY(widgetState.scale);
                Rect clipBounds = childAt.getClipBounds();
                if (clipBounds == null) {
                    clipBounds = new Rect();
                }
                clipBounds.set(iIntValue, 0, widgetState.width + iIntValue, widgetState.height);
                childAt.setClipBounds(clipBounds);
                CrossFadeHelper.fadeIn(childAt, widgetState.alpha, false);
                childAt.setVisibility((widgetState.gone || widgetState.alpha == 0.0f) ? 4 : 0);
            }
        }
        int left = getLeft();
        int top = getTop();
        TransitionViewState transitionViewState = this.currentState;
        setLeftTopRightBottom(left, top, transitionViewState.width + left, transitionViewState.height + top);
        this.boundsRect.set(0, 0, getWidth(), getHeight());
        setTranslationX(this.currentState.translation.x);
        setTranslationY(this.currentState.translation.y);
        CrossFadeHelper.fadeIn(this, this.currentState.alpha, false);
    }

    public final TransitionViewState calculateViewState(MeasurementInput measurementInput, ConstraintSet constraintSet, TransitionViewState transitionViewState) {
        int childCount = getChildCount();
        int i = 0;
        while (true) {
            float fFloatValue = 1.0f;
            if (i >= childCount) {
                break;
            }
            View childAt = getChildAt(i);
            if (this.originalGoneChildrenSet.contains(Integer.valueOf(childAt.getId()))) {
                childAt.setVisibility(8);
            }
            Float f = (Float) this.originalViewAlphas.get(Integer.valueOf(childAt.getId()));
            if (f != null) {
                fFloatValue = f.floatValue();
            }
            childAt.setAlpha(fFloatValue);
            i++;
        }
        constraintSet.applyTo(this);
        int measuredHeight = getMeasuredHeight();
        int measuredWidth = getMeasuredWidth();
        this.measureAsConstraint = true;
        measure(measurementInput.widthMeasureSpec, measurementInput.heightMeasureSpec);
        int left = getLeft();
        int top = getTop();
        layout(left, top, getMeasuredWidth() + left, getMeasuredHeight() + top);
        this.measureAsConstraint = false;
        int childCount2 = getChildCount();
        for (int i2 = 0; i2 < childCount2; i2++) {
            View childAt2 = getChildAt(i2);
            Map map = transitionViewState.widgetStates;
            Integer numValueOf = Integer.valueOf(childAt2.getId());
            Object widgetState = map.get(numValueOf);
            if (widgetState == null) {
                widgetState = new WidgetState(384);
                map.put(numValueOf, widgetState);
            }
            WidgetState widgetState2 = (WidgetState) widgetState;
            boolean z = childAt2.getVisibility() == 8;
            widgetState2.gone = z;
            if (z) {
                ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) childAt2.getLayoutParams();
                widgetState2.x = layoutParams.mWidget.getX();
                widgetState2.y = layoutParams.mWidget.getY();
                widgetState2.width = layoutParams.mWidget.getWidth();
                int height = layoutParams.mWidget.getHeight();
                widgetState2.height = height;
                widgetState2.measureHeight = height;
                widgetState2.measureWidth = widgetState2.width;
                widgetState2.alpha = 0.0f;
                widgetState2.scale = 0.0f;
            } else {
                widgetState2.x = childAt2.getLeft();
                widgetState2.y = childAt2.getTop();
                widgetState2.width = childAt2.getWidth();
                int height2 = childAt2.getHeight();
                widgetState2.height = height2;
                widgetState2.measureWidth = widgetState2.width;
                widgetState2.measureHeight = height2;
                widgetState2.gone = childAt2.getVisibility() == 8;
                widgetState2.alpha = childAt2.getAlpha();
                widgetState2.scale = 1.0f;
            }
        }
        transitionViewState.width = getMeasuredWidth();
        int measuredHeight2 = getMeasuredHeight();
        transitionViewState.height = measuredHeight2;
        transitionViewState.measureWidth = transitionViewState.width;
        transitionViewState.measureHeight = measuredHeight2;
        transitionViewState.translation.set(0.0f, 0.0f);
        transitionViewState.contentTranslation.set(0.0f, 0.0f);
        transitionViewState.alpha = 1.0f;
        int childCount3 = getChildCount();
        for (int i3 = 0; i3 < childCount3; i3++) {
            View childAt3 = getChildAt(i3);
            WidgetState widgetState3 = (WidgetState) this.currentState.widgetStates.get(Integer.valueOf(childAt3.getId()));
            childAt3.setVisibility((widgetState3 == null || widgetState3.gone) ? 4 : 0);
        }
        setMeasuredDimension(measuredWidth, measuredHeight);
        if (!this.updateScheduled) {
            this.updateScheduled = true;
            if (!this.isPreDrawApplicatorRegistered) {
                getViewTreeObserver().addOnPreDrawListener(this.preDrawApplicator);
                this.isPreDrawApplicatorRegistered = true;
            }
        }
        return transitionViewState;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        canvas.clipRect(this.boundsRect);
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.isPreDrawApplicatorRegistered) {
            getViewTreeObserver().removeOnPreDrawListener(this.preDrawApplicator);
            this.isPreDrawApplicatorRegistered = false;
        }
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt.getId() == -1) {
                childAt.setId(i);
            }
            if (childAt.getVisibility() == 8) {
                this.originalGoneChildrenSet.add(Integer.valueOf(childAt.getId()));
            }
            this.originalViewAlphas.put(Integer.valueOf(childAt.getId()), Float.valueOf(childAt.getAlpha()));
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        if (this.measureAsConstraint) {
            super.onLayout(z, getLeft(), getTop(), getRight(), getBottom());
            return;
        }
        int childCount = getChildCount();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            childAt.layout(0, 0, childAt.getMeasuredWidth(), childAt.getMeasuredHeight());
        }
        applyCurrentState();
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        if (this.measureAsConstraint) {
            super.onMeasure(i, i2);
            return;
        }
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            WidgetState widgetState = (WidgetState) this.currentState.widgetStates.get(Integer.valueOf(childAt.getId()));
            if (widgetState != null) {
                childAt.measure(View.MeasureSpec.makeMeasureSpec(widgetState.measureWidth, 1073741824), View.MeasureSpec.makeMeasureSpec(widgetState.measureHeight, 1073741824));
            }
        }
        setMeasuredDimension(this.desiredMeasureWidth, this.desiredMeasureHeight);
    }

    @Override // com.android.systemui.animation.LaunchableView
    public final void setShouldBlockVisibilityChanges(boolean z) {
        this.delegate.setShouldBlockVisibilityChanges(z);
    }

    @Override // android.view.View
    public final void setVisibility(int i) {
        this.delegate.setVisibility(i);
    }

    public TransitionLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
    }

    public /* synthetic */ TransitionLayout(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public TransitionLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.boundsRect = new Rect();
        this.originalGoneChildrenSet = new LinkedHashSet();
        this.originalViewAlphas = new LinkedHashMap();
        this.currentState = new TransitionViewState();
        TransitionLayout$$ExternalSyntheticLambda0 transitionLayout$$ExternalSyntheticLambda0 = new TransitionLayout$$ExternalSyntheticLambda0();
        transitionLayout$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.delegate = new LaunchableViewDelegate(this, transitionLayout$$ExternalSyntheticLambda0);
        new LinkedHashMap();
        new PointF();
        new PointF();
        TransitionLayout$preDrawApplicator$1 transitionLayout$preDrawApplicator$1 = new TransitionLayout$preDrawApplicator$1();
        transitionLayout$preDrawApplicator$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.preDrawApplicator = transitionLayout$preDrawApplicator$1;
    }
}
