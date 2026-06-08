package com.google.android.material.loadingindicator;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.widget.ProgressBar;
import com.android.wm.shell.R;
import com.google.android.material.R$styleable;
import com.google.android.material.color.MaterialColors;
import com.google.android.material.internal.ThemeEnforcement;
import com.google.android.material.loadingindicator.LoadingIndicatorDrawingDelegate;
import com.google.android.material.progressindicator.AnimatorDurationScaleProvider;
import com.google.android.material.resources.MaterialAttributes;
import com.google.android.material.theme.overlay.MaterialThemeOverlay;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class LoadingIndicator extends View implements Drawable.Callback {
    public final LoadingIndicatorDrawable drawable;

    public LoadingIndicator(Context context) {
        this(context, null);
    }

    @Override // android.view.View
    public final CharSequence getAccessibilityClassName() {
        return ProgressBar.class.getName();
    }

    @Override // android.view.View, android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        invalidate();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int iSave = canvas.save();
        if (getPaddingLeft() != 0 || getPaddingTop() != 0) {
            canvas.translate(getPaddingLeft(), getPaddingTop());
        }
        if (getPaddingRight() != 0 || getPaddingBottom() != 0) {
            canvas.clipRect(0, 0, getWidth() - (getPaddingRight() + getPaddingLeft()), getHeight() - (getPaddingBottom() + getPaddingTop()));
        }
        this.drawable.draw(canvas);
        canvas.restoreToCount(iSave);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int mode = View.MeasureSpec.getMode(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        LoadingIndicatorDrawingDelegate loadingIndicatorDrawingDelegate = this.drawable.drawingDelegate;
        LoadingIndicatorSpec loadingIndicatorSpec = loadingIndicatorDrawingDelegate.specs;
        int paddingRight = getPaddingRight() + getPaddingLeft() + Math.max(loadingIndicatorSpec.containerHeight, loadingIndicatorSpec.indicatorSize);
        LoadingIndicatorSpec loadingIndicatorSpec2 = loadingIndicatorDrawingDelegate.specs;
        int paddingBottom = getPaddingBottom() + getPaddingTop() + Math.max(loadingIndicatorSpec2.containerWidth, loadingIndicatorSpec2.indicatorSize);
        if (mode == Integer.MIN_VALUE) {
            i = View.MeasureSpec.makeMeasureSpec(Math.min(size, paddingRight), 1073741824);
        } else if (mode == 0) {
            i = View.MeasureSpec.makeMeasureSpec(paddingRight, 1073741824);
        }
        if (mode2 == Integer.MIN_VALUE) {
            i2 = View.MeasureSpec.makeMeasureSpec(Math.min(size2, paddingBottom), 1073741824);
        } else if (mode2 == 0) {
            i2 = View.MeasureSpec.makeMeasureSpec(paddingBottom, 1073741824);
        }
        super.onMeasure(i, i2);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.drawable.setBounds(0, 0, i, i2);
    }

    @Override // android.view.View
    public final void onVisibilityChanged(View view, int i) {
        super.onVisibilityChanged(view, i);
        this.drawable.setVisible(visibleToUser(), false, i == 0);
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        this.drawable.setVisible(visibleToUser(), false, i == 0);
    }

    public void setAnimatorDurationScaleProvider(AnimatorDurationScaleProvider animatorDurationScaleProvider) {
        this.drawable.animatorDurationScaleProvider = animatorDurationScaleProvider;
    }

    public final boolean visibleToUser() {
        if (!isAttachedToWindow() || getWindowVisibility() != 0) {
            return false;
        }
        View view = this;
        while (view.getVisibility() == 0) {
            Object parent = view.getParent();
            if (parent == null) {
                return getWindowVisibility() == 0;
            }
            if (!(parent instanceof View)) {
                return true;
            }
            view = (View) parent;
        }
        return false;
    }

    public LoadingIndicator(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.loadingIndicatorStyle);
    }

    public LoadingIndicator(Context context, AttributeSet attributeSet, int i) {
        super(MaterialThemeOverlay.wrap(context, attributeSet, i, R.style.Widget_Material3_LoadingIndicator), attributeSet, i);
        Context context2 = getContext();
        LoadingIndicatorSpec loadingIndicatorSpec = new LoadingIndicatorSpec();
        loadingIndicatorSpec.indicatorColors = new int[0];
        int dimensionPixelSize = context2.getResources().getDimensionPixelSize(R.dimen.m3_loading_indicator_shape_size);
        int dimensionPixelSize2 = context2.getResources().getDimensionPixelSize(R.dimen.m3_loading_indicator_container_size);
        ThemeEnforcement.checkCompatibleTheme(context2, attributeSet, i, R.style.Widget_Material3_LoadingIndicator);
        int[] iArr = R$styleable.LoadingIndicator;
        ThemeEnforcement.checkTextAppearance(context2, attributeSet, iArr, i, R.style.Widget_Material3_LoadingIndicator, new int[0]);
        TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, iArr, i, R.style.Widget_Material3_LoadingIndicator);
        loadingIndicatorSpec.indicatorSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(4, dimensionPixelSize);
        loadingIndicatorSpec.containerWidth = typedArrayObtainStyledAttributes.getDimensionPixelSize(2, dimensionPixelSize2);
        loadingIndicatorSpec.containerHeight = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, dimensionPixelSize2);
        if (!typedArrayObtainStyledAttributes.hasValue(3)) {
            TypedValue typedValueResolve = MaterialAttributes.resolve(R.attr.colorPrimary, context2);
            Integer numValueOf = typedValueResolve != null ? Integer.valueOf(MaterialColors.resolveColor(context2, typedValueResolve)) : null;
            loadingIndicatorSpec.indicatorColors = new int[]{numValueOf != null ? numValueOf.intValue() : -1};
        } else if (typedArrayObtainStyledAttributes.peekValue(3).type != 1) {
            loadingIndicatorSpec.indicatorColors = new int[]{typedArrayObtainStyledAttributes.getColor(3, -1)};
        } else {
            int[] intArray = context2.getResources().getIntArray(typedArrayObtainStyledAttributes.getResourceId(3, -1));
            loadingIndicatorSpec.indicatorColors = intArray;
            if (intArray.length == 0) {
                throw new IllegalArgumentException("indicatorColors cannot be empty when indicatorColor is not used.");
            }
        }
        loadingIndicatorSpec.containerColor = typedArrayObtainStyledAttributes.getColor(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        LoadingIndicatorDrawingDelegate loadingIndicatorDrawingDelegate = new LoadingIndicatorDrawingDelegate();
        loadingIndicatorDrawingDelegate.indicatorPath = new Path();
        loadingIndicatorDrawingDelegate.indicatorPathTransform = new Matrix();
        loadingIndicatorDrawingDelegate.specs = loadingIndicatorSpec;
        VarHandle.storeStoreFence();
        LoadingIndicatorAnimatorDelegate loadingIndicatorAnimatorDelegate = new LoadingIndicatorAnimatorDelegate();
        loadingIndicatorAnimatorDelegate.specs = loadingIndicatorSpec;
        loadingIndicatorAnimatorDelegate.indicatorState = new LoadingIndicatorDrawingDelegate.IndicatorState();
        LoadingIndicatorDrawable loadingIndicatorDrawable = new LoadingIndicatorDrawable();
        loadingIndicatorDrawable.context = context2;
        loadingIndicatorDrawable.specs = loadingIndicatorSpec;
        loadingIndicatorDrawable.drawingDelegate = loadingIndicatorDrawingDelegate;
        loadingIndicatorDrawable.animatorDelegate = loadingIndicatorAnimatorDelegate;
        loadingIndicatorDrawable.paint = new Paint();
        loadingIndicatorAnimatorDelegate.drawable = loadingIndicatorDrawable;
        loadingIndicatorDrawable.setAlpha(255);
        VarHandle.storeStoreFence();
        this.drawable = loadingIndicatorDrawable;
        loadingIndicatorDrawable.setCallback(this);
        setAnimatorDurationScaleProvider(new AnimatorDurationScaleProvider());
    }
}
