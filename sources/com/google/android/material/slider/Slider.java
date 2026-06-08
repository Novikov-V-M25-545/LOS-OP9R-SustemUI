package com.google.android.material.slider;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ViewConfiguration;
import android.view.accessibility.AccessibilityManager;
import androidx.core.app.ActivityCompat;
import androidx.core.view.ViewCompat;
import com.android.wm.shell.R;
import com.google.android.material.R$styleable;
import com.google.android.material.internal.ThemeEnforcement;
import com.google.android.material.resources.MaterialAttributes;
import com.google.android.material.resources.MaterialResources;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.google.android.material.slider.BaseSlider;
import com.google.android.material.theme.overlay.MaterialThemeOverlay;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public class Slider extends BaseSlider {

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface OnChangeListener {
        void onValueChange(BaseSlider baseSlider, float f, boolean z);
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface OnSliderTouchListener {
        void onStartTrackingTouch(BaseSlider baseSlider);

        void onStopTrackingTouch(BaseSlider baseSlider);
    }

    public Slider(Context context) {
        this(context, null);
    }

    public final float getValue() {
        return ((Float) ((ArrayList) getValues()).get(0)).floatValue();
    }

    public final void setValue(float f) {
        Float[] fArr = {Float.valueOf(f)};
        ArrayList arrayList = new ArrayList();
        Collections.addAll(arrayList, fArr);
        setValuesInternal(arrayList);
    }

    public Slider(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.sliderStyle);
    }

    public Slider(Context context, AttributeSet attributeSet, int i) throws Throwable {
        float dimension;
        int i2;
        boolean z;
        super(MaterialThemeOverlay.wrap(context, attributeSet, i, R.style.Widget_MaterialComponents_Slider), attributeSet, i);
        this.labels = new ArrayList();
        this.changeListeners = new ArrayList();
        this.touchListeners = new ArrayList();
        this.labelsAreAnimatedIn = false;
        this.defaultThumbWidth = -1;
        this.defaultThumbTrackGapSize = -1;
        this.centered = false;
        this.trackIconActiveStartMutated = false;
        this.trackIconActiveEndMutated = false;
        this.trackIconInactiveStartMutated = false;
        this.trackIconInactiveEndMutated = false;
        this.thumbIsPressed = false;
        this.values = new ArrayList();
        this.activeThumbIdx = -1;
        this.focusedThumbIdx = -1;
        this.stepSize = 0.0f;
        this.continuousModeTickCount = 0;
        this.isLongPress = false;
        this.trackPath = new Path();
        this.activeTrackRect = new RectF();
        this.inactiveTrackLeftRect = new RectF();
        this.inactiveTrackRightRect = new RectF();
        this.cornerRect = new RectF();
        this.labelRect = new Rect();
        this.iconRectF = new RectF();
        this.iconRect = new Rect();
        this.rotationMatrix = new Matrix();
        MaterialShapeDrawable materialShapeDrawable = new MaterialShapeDrawable();
        this.defaultThumbDrawable = materialShapeDrawable;
        this.customThumbDrawablesForValues = Collections.EMPTY_LIST;
        BaseSlider$$ExternalSyntheticLambda1 baseSlider$$ExternalSyntheticLambda1 = new BaseSlider$$ExternalSyntheticLambda1();
        baseSlider$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        this.onScrollChangedListener = baseSlider$$ExternalSyntheticLambda1;
        BaseSlider$$ExternalSyntheticLambda2 baseSlider$$ExternalSyntheticLambda2 = new BaseSlider$$ExternalSyntheticLambda2();
        baseSlider$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        this.onGlobalLayoutListener = baseSlider$$ExternalSyntheticLambda2;
        BaseSlider$$ExternalSyntheticLambda3 baseSlider$$ExternalSyntheticLambda3 = new BaseSlider$$ExternalSyntheticLambda3();
        baseSlider$$ExternalSyntheticLambda3.f$0 = this;
        VarHandle.storeStoreFence();
        this.resetActiveThumbIndex = baseSlider$$ExternalSyntheticLambda3;
        Context context2 = getContext();
        this.thisAndAncestorsVisible = isShown();
        Paint paint = new Paint();
        this.inactiveTrackPaint = paint;
        Paint paint2 = new Paint();
        this.activeTrackPaint = paint2;
        Paint paint3 = new Paint(1);
        this.thumbPaint = paint3;
        Paint.Style style = Paint.Style.FILL;
        paint3.setStyle(style);
        paint3.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        Paint paint4 = new Paint(1);
        this.haloPaint = paint4;
        paint4.setStyle(style);
        Paint paint5 = new Paint();
        this.inactiveTicksPaint = paint5;
        Paint.Style style2 = Paint.Style.STROKE;
        paint5.setStyle(style2);
        Paint.Cap cap = Paint.Cap.ROUND;
        paint5.setStrokeCap(cap);
        Paint paint6 = new Paint();
        this.activeTicksPaint = paint6;
        paint6.setStyle(style2);
        paint6.setStrokeCap(cap);
        Paint paint7 = new Paint();
        this.stopIndicatorPaint = paint7;
        paint7.setStyle(style);
        paint7.setStrokeCap(cap);
        Resources resources = context2.getResources();
        this.minWidgetThickness = resources.getDimensionPixelSize(R.dimen.mtrl_slider_widget_height);
        int dimensionPixelOffset = resources.getDimensionPixelOffset(R.dimen.mtrl_slider_track_side_padding);
        this.minTrackSidePadding = dimensionPixelOffset;
        this.trackSidePadding = dimensionPixelOffset;
        this.defaultThumbRadius = resources.getDimensionPixelSize(R.dimen.mtrl_slider_thumb_radius);
        this.defaultTrackThickness = resources.getDimensionPixelSize(R.dimen.mtrl_slider_track_height);
        this.defaultTickActiveRadius = resources.getDimensionPixelSize(R.dimen.mtrl_slider_tick_radius);
        this.defaultTickInactiveRadius = resources.getDimensionPixelSize(R.dimen.mtrl_slider_tick_radius);
        this.minTickSpacing = resources.getDimensionPixelSize(R.dimen.mtrl_slider_tick_min_spacing);
        this.labelPadding = resources.getDimensionPixelSize(R.dimen.mtrl_slider_label_padding);
        this.trackIconPadding = resources.getDimensionPixelOffset(R.dimen.m3_slider_track_icon_padding);
        ThemeEnforcement.checkCompatibleTheme(context2, attributeSet, i, R.style.Widget_MaterialComponents_Slider);
        int[] iArr = R$styleable.Slider;
        ThemeEnforcement.checkTextAppearance(context2, attributeSet, iArr, i, R.style.Widget_MaterialComponents_Slider, new int[0]);
        TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, iArr, i, R.style.Widget_MaterialComponents_Slider);
        int i3 = typedArrayObtainStyledAttributes.getInt(2, 0);
        if (this.widgetOrientation != i3) {
            this.widgetOrientation = i3;
            updateWidgetLayout(true);
        }
        this.labelStyle = typedArrayObtainStyledAttributes.getResourceId(11, R.style.Widget_MaterialComponents_Tooltip);
        this.valueFrom = typedArrayObtainStyledAttributes.getFloat(4, 0.0f);
        this.valueTo = typedArrayObtainStyledAttributes.getFloat(5, 1.0f);
        Float[] fArr = {Float.valueOf(this.valueFrom)};
        ArrayList arrayList = new ArrayList();
        Collections.addAll(arrayList, fArr);
        setValuesInternal(arrayList);
        boolean z2 = typedArrayObtainStyledAttributes.getBoolean(6, false);
        if (this.centered != z2) {
            this.centered = z2;
            if (z2) {
                Float[] fArr2 = {Float.valueOf((this.valueFrom + this.valueTo) / 2.0f)};
                ArrayList arrayList2 = new ArrayList();
                Collections.addAll(arrayList2, fArr2);
                setValuesInternal(arrayList2);
            } else {
                Float[] fArr3 = {Float.valueOf(this.valueFrom)};
                ArrayList arrayList3 = new ArrayList();
                Collections.addAll(arrayList3, fArr3);
                setValuesInternal(arrayList3);
            }
            updateWidgetLayout(true);
        }
        this.stepSize = typedArrayObtainStyledAttributes.getFloat(3, 0.0f);
        this.continuousModeTickCount = typedArrayObtainStyledAttributes.getInt(7, 0);
        TypedValue typedValueResolve = MaterialAttributes.resolve(R.attr.minTouchTargetSize, context2);
        if (typedValueResolve != null && typedValueResolve.type == 5) {
            dimension = typedValueResolve.getDimension(context2.getResources().getDisplayMetrics());
        } else {
            dimension = context2.getResources().getDimension(R.dimen.mtrl_min_touch_target_size);
        }
        this.minTouchTargetSize = (int) Math.ceil(typedArrayObtainStyledAttributes.getDimension(12, (int) dimension));
        boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(28);
        int i4 = zHasValue ? 28 : 30;
        int i5 = zHasValue ? 28 : 29;
        ColorStateList colorStateList = MaterialResources.getColorStateList(context2, typedArrayObtainStyledAttributes, i4);
        colorStateList = colorStateList == null ? ActivityCompat.getColorStateList(R.color.material_slider_inactive_track_color, context2) : colorStateList;
        if (!colorStateList.equals(this.trackColorInactive)) {
            this.trackColorInactive = colorStateList;
            paint.setColor(getColorForState(colorStateList));
            invalidate();
        }
        ColorStateList colorStateList2 = MaterialResources.getColorStateList(context2, typedArrayObtainStyledAttributes, i5);
        colorStateList2 = colorStateList2 == null ? ActivityCompat.getColorStateList(R.color.material_slider_active_track_color, context2) : colorStateList2;
        if (!colorStateList2.equals(this.trackColorActive)) {
            this.trackColorActive = colorStateList2;
            paint2.setColor(getColorForState(colorStateList2));
            invalidate();
        }
        materialShapeDrawable.setFillColor(MaterialResources.getColorStateList(context2, typedArrayObtainStyledAttributes, 13));
        if (typedArrayObtainStyledAttributes.hasValue(17)) {
            materialShapeDrawable.setStrokeColor(MaterialResources.getColorStateList(context2, typedArrayObtainStyledAttributes, 17));
            postInvalidate();
        }
        materialShapeDrawable.drawableState.strokeWidth = typedArrayObtainStyledAttributes.getDimension(18, 0.0f);
        materialShapeDrawable.invalidateSelf();
        postInvalidate();
        ColorStateList colorStateList3 = MaterialResources.getColorStateList(context2, typedArrayObtainStyledAttributes, 8);
        colorStateList3 = colorStateList3 == null ? ActivityCompat.getColorStateList(R.color.material_slider_halo_color, context2) : colorStateList3;
        if (!colorStateList3.equals(this.haloColor)) {
            this.haloColor = colorStateList3;
            Drawable background = getBackground();
            if (!shouldDrawCompatHalo() && (background instanceof RippleDrawable)) {
                ((RippleDrawable) background).setColor(colorStateList3);
            } else {
                paint4.setColor(getColorForState(colorStateList3));
                paint4.setAlpha(63);
                invalidate();
            }
        }
        if (typedArrayObtainStyledAttributes.hasValue(26)) {
            i2 = typedArrayObtainStyledAttributes.getInt(26, -1);
        } else {
            i2 = typedArrayObtainStyledAttributes.getBoolean(27, true) ? 0 : 2;
        }
        this.tickVisibilityMode = i2;
        boolean zHasValue2 = typedArrayObtainStyledAttributes.hasValue(21);
        int i6 = zHasValue2 ? 21 : 23;
        int i7 = zHasValue2 ? 21 : 22;
        ColorStateList colorStateList4 = MaterialResources.getColorStateList(context2, typedArrayObtainStyledAttributes, i6);
        colorStateList4 = colorStateList4 == null ? ActivityCompat.getColorStateList(R.color.material_slider_inactive_tick_marks_color, context2) : colorStateList4;
        if (!colorStateList4.equals(this.tickColorInactive)) {
            this.tickColorInactive = colorStateList4;
            paint5.setColor(getColorForState(colorStateList4));
            invalidate();
        }
        ColorStateList colorStateList5 = MaterialResources.getColorStateList(context2, typedArrayObtainStyledAttributes, i7);
        colorStateList5 = colorStateList5 == null ? ActivityCompat.getColorStateList(R.color.material_slider_active_tick_marks_color, context2) : colorStateList5;
        if (!colorStateList5.equals(this.tickColorActive)) {
            this.tickColorActive = colorStateList5;
            paint6.setColor(getColorForState(colorStateList5));
            invalidate();
        }
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(19, 0);
        if (this.thumbTrackGapSize != dimensionPixelSize) {
            this.thumbTrackGapSize = dimensionPixelSize;
            invalidate();
        }
        int dimensionPixelSize2 = typedArrayObtainStyledAttributes.getDimensionPixelSize(41, 0);
        if (this.trackStopIndicatorSize != dimensionPixelSize2) {
            this.trackStopIndicatorSize = dimensionPixelSize2;
            paint7.setStrokeWidth(dimensionPixelSize2);
            invalidate();
        }
        int dimensionPixelSize3 = typedArrayObtainStyledAttributes.getDimensionPixelSize(31, -1);
        if (this.trackCornerSize != dimensionPixelSize3) {
            this.trackCornerSize = dimensionPixelSize3;
            invalidate();
        }
        int dimensionPixelSize4 = typedArrayObtainStyledAttributes.getDimensionPixelSize(40, 0);
        if (this.trackInsideCornerSize != dimensionPixelSize4) {
            this.trackInsideCornerSize = dimensionPixelSize4;
            invalidate();
        }
        Drawable drawable = MaterialResources.getDrawable(context2, typedArrayObtainStyledAttributes, 35);
        if (drawable != this.trackIconActiveStart) {
            this.trackIconActiveStart = drawable;
            this.trackIconActiveStartMutated = false;
            updateTrackIconActiveStart();
            invalidate();
        }
        Drawable drawable2 = MaterialResources.getDrawable(context2, typedArrayObtainStyledAttributes, 34);
        if (drawable2 != this.trackIconActiveEnd) {
            this.trackIconActiveEnd = drawable2;
            this.trackIconActiveEndMutated = false;
            updateTrackIconActiveEnd();
            invalidate();
        }
        ColorStateList colorStateList6 = MaterialResources.getColorStateList(context2, typedArrayObtainStyledAttributes, 33);
        if (colorStateList6 != this.trackIconActiveColor) {
            this.trackIconActiveColor = colorStateList6;
            updateTrackIconActiveStart();
            updateTrackIconActiveEnd();
            invalidate();
        }
        Drawable drawable3 = MaterialResources.getDrawable(context2, typedArrayObtainStyledAttributes, 38);
        if (drawable3 != this.trackIconInactiveStart) {
            this.trackIconInactiveStart = drawable3;
            this.trackIconInactiveStartMutated = false;
            updateTrackIconInactiveStart();
            invalidate();
        }
        Drawable drawable4 = MaterialResources.getDrawable(context2, typedArrayObtainStyledAttributes, 37);
        if (drawable4 != this.trackIconInactiveEnd) {
            this.trackIconInactiveEnd = drawable4;
            this.trackIconInactiveEndMutated = false;
            updateTrackIconInactiveEnd();
            invalidate();
        }
        ColorStateList colorStateList7 = MaterialResources.getColorStateList(context2, typedArrayObtainStyledAttributes, 36);
        if (colorStateList7 != this.trackIconInactiveColor) {
            this.trackIconInactiveColor = colorStateList7;
            updateTrackIconInactiveStart();
            updateTrackIconInactiveEnd();
            invalidate();
        }
        int dimensionPixelSize5 = typedArrayObtainStyledAttributes.getDimensionPixelSize(39, 0);
        if (this.trackIconSize != dimensionPixelSize5) {
            this.trackIconSize = dimensionPixelSize5;
            invalidate();
        }
        int dimensionPixelSize6 = typedArrayObtainStyledAttributes.getDimensionPixelSize(16, 0) * 2;
        int dimensionPixelSize7 = typedArrayObtainStyledAttributes.getDimensionPixelSize(20, dimensionPixelSize6);
        int dimensionPixelSize8 = typedArrayObtainStyledAttributes.getDimensionPixelSize(15, dimensionPixelSize6);
        setThumbWidth(dimensionPixelSize7);
        setThumbHeight(dimensionPixelSize8);
        int dimensionPixelSize9 = typedArrayObtainStyledAttributes.getDimensionPixelSize(9, 0);
        if (dimensionPixelSize9 != this.haloRadius) {
            this.haloRadius = dimensionPixelSize9;
            Drawable background2 = getBackground();
            if (!shouldDrawCompatHalo() && (background2 instanceof RippleDrawable)) {
                ((RippleDrawable) background2).setRadius(this.haloRadius);
            } else {
                postInvalidate();
            }
        }
        materialShapeDrawable.setElevation(typedArrayObtainStyledAttributes.getDimension(14, 0.0f));
        int dimensionPixelSize10 = typedArrayObtainStyledAttributes.getDimensionPixelSize(32, 0);
        if (this.trackThickness != dimensionPixelSize10) {
            this.trackThickness = dimensionPixelSize10;
            paint.setStrokeWidth(dimensionPixelSize10);
            paint2.setStrokeWidth(this.trackThickness);
            updateWidgetLayout(false);
        }
        int dimensionPixelSize11 = typedArrayObtainStyledAttributes.getDimensionPixelSize(24, this.trackStopIndicatorSize / 2);
        if (this.tickActiveRadius != dimensionPixelSize11) {
            this.tickActiveRadius = dimensionPixelSize11;
            paint6.setStrokeWidth(dimensionPixelSize11 * 2);
            updateWidgetLayout(false);
        }
        int dimensionPixelSize12 = typedArrayObtainStyledAttributes.getDimensionPixelSize(25, this.trackStopIndicatorSize / 2);
        if (this.tickInactiveRadius != dimensionPixelSize12) {
            this.tickInactiveRadius = dimensionPixelSize12;
            paint5.setStrokeWidth(dimensionPixelSize12 * 2);
            updateWidgetLayout(false);
        }
        int i8 = typedArrayObtainStyledAttributes.getInt(10, 0);
        if (this.labelBehavior != i8) {
            this.labelBehavior = i8;
            z = true;
            updateWidgetLayout(true);
        } else {
            z = true;
        }
        if (!typedArrayObtainStyledAttributes.getBoolean(0, z)) {
            setEnabled(false);
        }
        typedArrayObtainStyledAttributes.recycle();
        setFocusable(z);
        setClickable(z);
        materialShapeDrawable.setShadowCompatibilityMode();
        this.scaledTouchSlop = ViewConfiguration.get(context2).getScaledTouchSlop();
        BaseSlider.AccessibilityHelper accessibilityHelper = new BaseSlider.AccessibilityHelper(this);
        accessibilityHelper.virtualViewBounds = new Rect();
        accessibilityHelper.slider = this;
        VarHandle.storeStoreFence();
        this.accessibilityHelper = accessibilityHelper;
        ViewCompat.setAccessibilityDelegate(this, accessibilityHelper);
        AccessibilityManager accessibilityManager = (AccessibilityManager) getContext().getSystemService("accessibility");
        this.accessibilityManager = accessibilityManager;
        this.tooltipTimeoutMillis = accessibilityManager.getRecommendedTimeoutMillis(10000, 6);
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, new int[]{android.R.attr.value});
        if (typedArrayObtainStyledAttributes2.hasValue(0)) {
            setValue(typedArrayObtainStyledAttributes2.getFloat(0, 0.0f));
        }
        typedArrayObtainStyledAttributes2.recycle();
    }
}
