package com.google.android.material.slider;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.Log;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewGroupOverlay;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.SeekBar;
import androidx.appcompat.view.menu.CascadingMenuPopup$$ExternalSyntheticOutline0;
import androidx.appcompat.widget.AppCompatTextHelper$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.CubicBezierEasing$$ExternalSyntheticOutline0;
import androidx.compose.foundation.shape.DpCornerSize$$ExternalSyntheticOutline0;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.core.graphics.ColorUtils;
import androidx.core.math.MathUtils;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.customview.widget.ExploreByTouchHelper;
import com.android.wm.shell.R;
import com.google.android.material.R$styleable;
import com.google.android.material.animation.AnimationUtils;
import com.google.android.material.color.MaterialColors;
import com.google.android.material.internal.TextDrawableHelper;
import com.google.android.material.internal.ThemeEnforcement;
import com.google.android.material.internal.ViewUtils;
import com.google.android.material.motion.MotionUtils;
import com.google.android.material.resources.MaterialAttributes;
import com.google.android.material.resources.MaterialResources;
import com.google.android.material.resources.TextAppearance;
import com.google.android.material.shape.AbsoluteCornerSize;
import com.google.android.material.shape.CornerTreatment;
import com.google.android.material.shape.EdgeTreatment;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.google.android.material.shape.MaterialShapeUtils;
import com.google.android.material.shape.ShapeAppearanceModel;
import com.google.android.material.slider.Slider;
import com.google.android.material.tooltip.TooltipDrawable;
import java.lang.invoke.VarHandle;
import java.lang.ref.WeakReference;
import java.math.BigDecimal;
import java.math.MathContext;
import java.text.NumberFormat;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.WeakHashMap;
import lineageos.hardware.LineageHardwareManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class BaseSlider extends View {
    public static final /* synthetic */ int $r8$clinit = 0;
    public AccessibilityEventSender accessibilityEventSender;
    public AccessibilityHelper accessibilityHelper;
    public AccessibilityManager accessibilityManager;
    public int activeThumbIdx;
    public Paint activeTicksPaint;
    public Paint activeTrackPaint;
    public RectF activeTrackRect;
    public boolean centered;
    public List changeListeners;
    public int continuousModeTickCount;
    public RectF cornerRect;
    public List customThumbDrawablesForValues;
    public MaterialShapeDrawable defaultThumbDrawable;
    public int defaultThumbRadius;
    public int defaultThumbTrackGapSize;
    public int defaultThumbWidth;
    public int defaultTickActiveRadius;
    public int defaultTickInactiveRadius;
    public int defaultTrackThickness;
    public boolean dirtyConfig;
    public int focusedThumbIdx;
    public boolean forceDrawCompatHalo;
    public ColorStateList haloColor;
    public Paint haloPaint;
    public int haloRadius;
    public Rect iconRect;
    public RectF iconRectF;
    public Paint inactiveTicksPaint;
    public RectF inactiveTrackLeftRect;
    public Paint inactiveTrackPaint;
    public RectF inactiveTrackRightRect;
    public boolean isLongPress;
    public int labelBehavior;
    public int labelPadding;
    public Rect labelRect;
    public int labelStyle;
    public List labels;
    public boolean labelsAreAnimatedIn;
    public ValueAnimator labelsInAnimator;
    public ValueAnimator labelsOutAnimator;
    public MotionEvent lastEvent;
    public int minTickSpacing;
    public int minTouchTargetSize;
    public int minTrackSidePadding;
    public int minWidgetThickness;
    public BaseSlider$$ExternalSyntheticLambda2 onGlobalLayoutListener;
    public BaseSlider$$ExternalSyntheticLambda1 onScrollChangedListener;
    public BaseSlider$$ExternalSyntheticLambda3 resetActiveThumbIndex;
    public Matrix rotationMatrix;
    public int scaledTouchSlop;
    public float stepSize;
    public Paint stopIndicatorPaint;
    public boolean thisAndAncestorsVisible;
    public int thumbHeight;
    public boolean thumbIsPressed;
    public Paint thumbPaint;
    public int thumbTrackGapSize;
    public int thumbWidth;
    public int tickActiveRadius;
    public ColorStateList tickColorActive;
    public ColorStateList tickColorInactive;
    public int tickInactiveRadius;
    public int tickVisibilityMode;
    public float[] ticksCoordinates;
    public int tooltipTimeoutMillis;
    public float touchDownAxis1;
    public float touchDownAxis2;
    public List touchListeners;
    public float touchPosition;
    public ColorStateList trackColorActive;
    public ColorStateList trackColorInactive;
    public int trackCornerSize;
    public ColorStateList trackIconActiveColor;
    public Drawable trackIconActiveEnd;
    public boolean trackIconActiveEndMutated;
    public Drawable trackIconActiveStart;
    public boolean trackIconActiveStartMutated;
    public ColorStateList trackIconInactiveColor;
    public Drawable trackIconInactiveEnd;
    public boolean trackIconInactiveEndMutated;
    public Drawable trackIconInactiveStart;
    public boolean trackIconInactiveStartMutated;
    public int trackIconPadding;
    public int trackIconSize;
    public int trackInsideCornerSize;
    public Path trackPath;
    public int trackSidePadding;
    public int trackStopIndicatorSize;
    public int trackThickness;
    public int trackWidth;
    public float valueFrom;
    public float valueTo;
    public ArrayList values;
    public int widgetOrientation;
    public int widgetThickness;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AccessibilityEventSender implements Runnable {
        public /* synthetic */ BaseSlider this$0;
        public int virtualViewId;

        @Override // java.lang.Runnable
        public final void run() {
            this.this$0.accessibilityHelper.sendEventForVirtualView(this.virtualViewId, 4);
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AccessibilityHelper extends ExploreByTouchHelper {
        public Slider slider;
        public Rect virtualViewBounds;

        @Override // androidx.customview.widget.ExploreByTouchHelper
        public final int getVirtualViewAt(float f, float f2) {
            Slider slider = this.slider;
            for (int i = 0; i < ((ArrayList) slider.getValues()).size(); i++) {
                slider.updateBoundsForVirtualViewId(i, this.virtualViewBounds);
                if (this.virtualViewBounds.contains((int) f, (int) f2)) {
                    return i;
                }
            }
            return -1;
        }

        @Override // androidx.customview.widget.ExploreByTouchHelper
        public final void getVisibleVirtualViews(List list) {
            for (int i = 0; i < ((ArrayList) this.slider.getValues()).size(); i++) {
                list.add(Integer.valueOf(i));
            }
        }

        @Override // androidx.customview.widget.ExploreByTouchHelper
        public final boolean onPerformActionForVirtualView(int i, int i2, Bundle bundle) {
            Slider slider = this.slider;
            if (!slider.isEnabled()) {
                return false;
            }
            if (i2 != 4096 && i2 != 8192) {
                if (i2 != 16908349 || bundle == null || !bundle.containsKey("android.view.accessibility.action.ARGUMENT_PROGRESS_VALUE") || !slider.snapThumbToValue(bundle.getFloat("android.view.accessibility.action.ARGUMENT_PROGRESS_VALUE"), i)) {
                    return false;
                }
                slider.updateHaloHotspot();
                slider.postInvalidate();
                invalidateVirtualView(i);
                return true;
            }
            float fRound = slider.stepSize;
            if (fRound == 0.0f) {
                fRound = 1.0f;
            }
            if ((slider.valueTo - slider.valueFrom) / fRound > 20) {
                fRound *= Math.round(r1 / r4);
            }
            if (i2 == 8192) {
                fRound = -fRound;
            }
            if (slider.isRtl()) {
                fRound = -fRound;
            }
            if (!slider.snapThumbToValue(MathUtils.clamp(((Float) ((ArrayList) slider.getValues()).get(i)).floatValue() + fRound, slider.valueFrom, slider.valueTo), i)) {
                return false;
            }
            slider.activeThumbIdx = i;
            slider.removeCallbacks(slider.resetActiveThumbIndex);
            slider.postDelayed(slider.resetActiveThumbIndex, slider.tooltipTimeoutMillis);
            slider.updateHaloHotspot();
            slider.postInvalidate();
            invalidateVirtualView(i);
            return true;
        }

        @Override // androidx.customview.widget.ExploreByTouchHelper
        public final void onPopulateNodeForVirtualView(int i, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
            accessibilityNodeInfoCompat.addAction(AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_SET_PROGRESS);
            Slider slider = this.slider;
            ArrayList arrayList = (ArrayList) slider.getValues();
            Float f = (Float) arrayList.get(i);
            float fFloatValue = f.floatValue();
            float fFloatValue2 = slider.valueFrom;
            float fFloatValue3 = slider.valueTo;
            if (slider.isEnabled()) {
                if (fFloatValue > fFloatValue2) {
                    accessibilityNodeInfoCompat.addAction(LineageHardwareManager.FEATURE_DISPLAY_MODES);
                }
                if (fFloatValue < fFloatValue3) {
                    accessibilityNodeInfoCompat.addAction(LineageHardwareManager.FEATURE_AUTO_CONTRAST);
                }
            }
            NumberFormat numberInstance = NumberFormat.getNumberInstance();
            numberInstance.setMaximumFractionDigits(2);
            try {
                fFloatValue2 = numberInstance.parse(numberInstance.format(fFloatValue2)).floatValue();
                fFloatValue3 = numberInstance.parse(numberInstance.format(fFloatValue3)).floatValue();
                fFloatValue = numberInstance.parse(numberInstance.format(fFloatValue)).floatValue();
            } catch (ParseException unused) {
                int i2 = BaseSlider.$r8$clinit;
                Log.w("BaseSlider", "Error parsing value(" + f + "), valueFrom(" + fFloatValue2 + "), and valueTo(" + fFloatValue3 + ") into a float.");
            }
            accessibilityNodeInfoCompat.mInfo.setRangeInfo(AccessibilityNodeInfo.RangeInfo.obtain(1, fFloatValue2, fFloatValue3, fFloatValue));
            accessibilityNodeInfoCompat.setClassName(SeekBar.class.getName());
            StringBuilder sb = new StringBuilder();
            if (slider.getContentDescription() != null) {
                sb.append(slider.getContentDescription());
                sb.append(",");
            }
            String str = String.format(((float) ((int) fFloatValue)) == fFloatValue ? "%.0f" : "%.2f", Float.valueOf(fFloatValue));
            String string = slider.getContext().getString(R.string.material_slider_value);
            if (arrayList.size() > 1) {
                string = i == ((ArrayList) slider.getValues()).size() - 1 ? slider.getContext().getString(R.string.material_slider_range_end) : i == 0 ? slider.getContext().getString(R.string.material_slider_range_start) : "";
            }
            WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
            CharSequence stateDescription = ViewCompat.Api30Impl.getStateDescription(slider);
            if (TextUtils.isEmpty(stateDescription)) {
                Locale.getDefault();
                sb.append(string + ", " + str);
            } else {
                accessibilityNodeInfoCompat.setStateDescription(stateDescription);
            }
            accessibilityNodeInfoCompat.mInfo.setContentDescription(sb.toString());
            slider.updateBoundsForVirtualViewId(i, this.virtualViewBounds);
            accessibilityNodeInfoCompat.mInfo.setBoundsInParent(this.virtualViewBounds);
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class FullCornerDirection {
        public static final /* synthetic */ FullCornerDirection[] $VALUES;
        public static final FullCornerDirection LEFT;
        public static final FullCornerDirection NONE;
        public static final FullCornerDirection RIGHT;

        /* JADX INFO: Fake field, exist only in values array */
        FullCornerDirection EF0;

        static {
            FullCornerDirection fullCornerDirection = new FullCornerDirection("BOTH", 0);
            FullCornerDirection fullCornerDirection2 = new FullCornerDirection("LEFT", 1);
            LEFT = fullCornerDirection2;
            FullCornerDirection fullCornerDirection3 = new FullCornerDirection("RIGHT", 2);
            RIGHT = fullCornerDirection3;
            FullCornerDirection fullCornerDirection4 = new FullCornerDirection("NONE", 3);
            NONE = fullCornerDirection4;
            $VALUES = new FullCornerDirection[]{fullCornerDirection, fullCornerDirection2, fullCornerDirection3, fullCornerDirection4};
        }

        public static FullCornerDirection valueOf(String str) {
            return (FullCornerDirection) Enum.valueOf(FullCornerDirection.class, str);
        }

        public static FullCornerDirection[] values() {
            return (FullCornerDirection[]) $VALUES.clone();
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class SliderState extends View.BaseSavedState {
        public static final Parcelable.Creator CREATOR = new AnonymousClass1();
        public boolean hasFocus;
        public float stepSize;
        public float valueFrom;
        public float valueTo;
        public ArrayList values;

        /* JADX INFO: renamed from: com.google.android.material.slider.BaseSlider$SliderState$1, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class AnonymousClass1 implements Parcelable.Creator {
            @Override // android.os.Parcelable.Creator
            public final Object createFromParcel(Parcel parcel) {
                SliderState sliderState = new SliderState(parcel);
                sliderState.valueFrom = parcel.readFloat();
                sliderState.valueTo = parcel.readFloat();
                ArrayList arrayList = new ArrayList();
                sliderState.values = arrayList;
                parcel.readList(arrayList, Float.class.getClassLoader());
                sliderState.stepSize = parcel.readFloat();
                sliderState.hasFocus = parcel.createBooleanArray()[0];
                return sliderState;
            }

            @Override // android.os.Parcelable.Creator
            public final Object[] newArray(int i) {
                return new SliderState[i];
            }
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeFloat(this.valueFrom);
            parcel.writeFloat(this.valueTo);
            parcel.writeList(this.values);
            parcel.writeFloat(this.stepSize);
            parcel.writeBooleanArray(new boolean[]{this.hasFocus});
        }
    }

    public final void adjustCustomThumbDrawableBounds(Drawable drawable) {
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        if (intrinsicWidth == -1 && intrinsicHeight == -1) {
            drawable.setBounds(0, 0, this.thumbWidth, this.thumbHeight);
        } else {
            float fMax = Math.max(this.thumbWidth, this.thumbHeight) / Math.max(intrinsicWidth, intrinsicHeight);
            drawable.setBounds(0, 0, (int) (intrinsicWidth * fMax), (int) (intrinsicHeight * fMax));
        }
    }

    public final void calculateBoundsAndDrawTrackIcon(Canvas canvas, RectF rectF, Drawable drawable, boolean z) {
        if (drawable != null) {
            RectF rectF2 = this.iconRectF;
            int i = this.trackIconSize;
            int i2 = this.trackIconPadding;
            if (rectF.right - rectF.left >= (i2 * 2) + i) {
                float f = z ^ (isRtl() || isVertical()) ? rectF.left + i2 : (rectF.right - i2) - i;
                float f2 = i;
                float fCalculateTrackCenter = calculateTrackCenter() - (f2 / 2.0f);
                rectF2.set(f, fCalculateTrackCenter, f + f2, f2 + fCalculateTrackCenter);
            } else {
                rectF2.setEmpty();
            }
            if (this.iconRectF.isEmpty()) {
                return;
            }
            RectF rectF3 = this.iconRectF;
            if (isVertical()) {
                this.rotationMatrix.mapRect(rectF3);
            }
            rectF3.round(this.iconRect);
            drawable.setBounds(this.iconRect);
            drawable.draw(canvas);
        }
    }

    public final int calculateTrackCenter() {
        int i = this.widgetThickness / 2;
        int i2 = this.labelBehavior;
        return i + ((i2 == 1 || i2 == 3) ? ((TooltipDrawable) ((ArrayList) this.labels).get(0)).getIntrinsicHeight() : 0);
    }

    public final ValueAnimator createLabelAnimator(boolean z) {
        int iResolveThemeDuration;
        TimeInterpolator timeInterpolatorResolveThemeInterpolator;
        float fFloatValue = z ? 0.0f : 1.0f;
        ValueAnimator valueAnimator = z ? this.labelsOutAnimator : this.labelsInAnimator;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(fFloatValue, z ? 1.0f : 0.0f);
        if (z) {
            iResolveThemeDuration = MotionUtils.resolveThemeDuration(R.attr.motionDurationMedium4, 83, getContext());
            timeInterpolatorResolveThemeInterpolator = MotionUtils.resolveThemeInterpolator(getContext(), R.attr.motionEasingEmphasizedInterpolator, AnimationUtils.DECELERATE_INTERPOLATOR);
        } else {
            iResolveThemeDuration = MotionUtils.resolveThemeDuration(R.attr.motionDurationShort3, 117, getContext());
            timeInterpolatorResolveThemeInterpolator = MotionUtils.resolveThemeInterpolator(getContext(), R.attr.motionEasingEmphasizedAccelerateInterpolator, AnimationUtils.FAST_OUT_LINEAR_IN_INTERPOLATOR);
        }
        valueAnimatorOfFloat.setDuration(iResolveThemeDuration);
        valueAnimatorOfFloat.setInterpolator(timeInterpolatorResolveThemeInterpolator);
        BaseSlider$$ExternalSyntheticLambda0 baseSlider$$ExternalSyntheticLambda0 = new BaseSlider$$ExternalSyntheticLambda0();
        baseSlider$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat.addUpdateListener(baseSlider$$ExternalSyntheticLambda0);
        return valueAnimatorOfFloat;
    }

    @Override // android.view.View
    public final boolean dispatchHoverEvent(MotionEvent motionEvent) {
        return this.accessibilityHelper.dispatchHoverEvent(motionEvent) || super.dispatchHoverEvent(motionEvent);
    }

    public final void drawInactiveTrackSection(float f, float f2, float f3, float f4, Canvas canvas, RectF rectF, FullCornerDirection fullCornerDirection) {
        if (f2 - f > getTrackCornerSize() - this.thumbTrackGapSize) {
            rectF.set(f, f3, f2, f4);
        } else {
            rectF.setEmpty();
        }
        updateTrack(canvas, this.inactiveTrackPaint, rectF, getTrackCornerSize(), fullCornerDirection);
    }

    public final void drawStopIndicator(Canvas canvas, float f, float f2) {
        ArrayList arrayList = this.values;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            float fValueToX = valueToX(((Float) obj).floatValue());
            float f3 = (this.thumbWidth / 2.0f) + this.thumbTrackGapSize;
            if (f >= fValueToX - f3 && f <= fValueToX + f3) {
                return;
            }
        }
        if (isVertical()) {
            canvas.drawPoint(f2, f, this.stopIndicatorPaint);
        } else {
            canvas.drawPoint(f, f2, this.stopIndicatorPaint);
        }
    }

    public final void drawThumbDrawable(Canvas canvas, int i, int i2, float f, Drawable drawable) {
        canvas.save();
        if (isVertical()) {
            canvas.concat(this.rotationMatrix);
        }
        canvas.translate((this.trackSidePadding + ((int) (normalizeValue(f) * i))) - (drawable.getBounds().width() / 2.0f), i2 - (drawable.getBounds().height() / 2.0f));
        drawable.draw(canvas);
        canvas.restore();
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0064  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void drawTicks(int r6, int r7, android.graphics.Canvas r8, android.graphics.Paint r9) {
        /*
            r5 = this;
        L0:
            if (r6 >= r7) goto L72
            boolean r0 = r5.isVertical()
            if (r0 == 0) goto Lf
            float[] r0 = r5.ticksCoordinates
            int r1 = r6 + 1
            r0 = r0[r1]
            goto L13
        Lf:
            float[] r0 = r5.ticksCoordinates
            r0 = r0[r6]
        L13:
            int r1 = r5.thumbTrackGapSize
            float r1 = (float) r1
            int r2 = r5.thumbWidth
            float r2 = (float) r2
            r3 = 1073741824(0x40000000, float:2.0)
            float r2 = r2 / r3
            float r2 = r2 + r1
            java.util.ArrayList r1 = r5.values
            java.util.Iterator r1 = r1.iterator()
            boolean r4 = r1.hasNext()
            if (r4 == 0) goto L43
            java.lang.Object r1 = r1.next()
            java.lang.Float r1 = (java.lang.Float) r1
            float r1 = r1.floatValue()
            float r1 = r5.valueToX(r1)
            float r4 = r1 - r2
            int r4 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r4 < 0) goto L43
            float r1 = r1 + r2
            int r1 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r1 > 0) goto L43
            goto L6f
        L43:
            boolean r1 = r5.centered
            if (r1 == 0) goto L64
            int r1 = r5.thumbTrackGapSize
            float r1 = (float) r1
            int r2 = r5.thumbWidth
            float r2 = (float) r2
            float r2 = r2 / r3
            float r2 = r2 + r1
            int r1 = r5.trackWidth
            int r4 = r5.trackSidePadding
            int r4 = r4 * 2
            int r4 = r4 + r1
            float r1 = (float) r4
            float r1 = r1 / r3
            float r3 = r1 - r2
            int r3 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r3 < 0) goto L64
            float r1 = r1 + r2
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 > 0) goto L64
            goto L6f
        L64:
            float[] r0 = r5.ticksCoordinates
            r1 = r0[r6]
            int r2 = r6 + 1
            r0 = r0[r2]
            r8.drawPoint(r1, r0, r9)
        L6f:
            int r6 = r6 + 2
            goto L0
        L72:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.slider.BaseSlider.drawTicks(int, int, android.graphics.Canvas, android.graphics.Paint):void");
    }

    public final void drawTrackIcons(Canvas canvas, RectF rectF, RectF rectF2) {
        if (this.trackIconActiveStart == null && this.trackIconActiveEnd == null && this.trackIconInactiveStart == null && this.trackIconInactiveEnd == null) {
            return;
        }
        if (this.values.size() > 1) {
            Log.w("BaseSlider", "Track icons can only be used when only 1 thumb is present.");
        }
        calculateBoundsAndDrawTrackIcon(canvas, rectF, this.trackIconActiveStart, true);
        calculateBoundsAndDrawTrackIcon(canvas, rectF2, this.trackIconInactiveStart, true);
        calculateBoundsAndDrawTrackIcon(canvas, rectF, this.trackIconActiveEnd, false);
        calculateBoundsAndDrawTrackIcon(canvas, rectF2, this.trackIconInactiveEnd, false);
    }

    @Override // android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        this.inactiveTrackPaint.setColor(getColorForState(this.trackColorInactive));
        this.activeTrackPaint.setColor(getColorForState(this.trackColorActive));
        this.inactiveTicksPaint.setColor(getColorForState(this.tickColorInactive));
        this.activeTicksPaint.setColor(getColorForState(this.tickColorActive));
        this.stopIndicatorPaint.setColor(getColorForState(this.tickColorInactive));
        for (TooltipDrawable tooltipDrawable : this.labels) {
            if (tooltipDrawable.isStateful()) {
                tooltipDrawable.setState(getDrawableState());
            }
        }
        if (this.defaultThumbDrawable.isStateful()) {
            this.defaultThumbDrawable.setState(getDrawableState());
        }
        this.haloPaint.setColor(getColorForState(this.haloColor));
        this.haloPaint.setAlpha(63);
    }

    public final void ensureLabelsAdded() {
        if (!this.labelsAreAnimatedIn) {
            this.labelsAreAnimatedIn = true;
            ValueAnimator valueAnimatorCreateLabelAnimator = createLabelAnimator(true);
            this.labelsInAnimator = valueAnimatorCreateLabelAnimator;
            this.labelsOutAnimator = null;
            valueAnimatorCreateLabelAnimator.start();
        }
        Iterator it = this.labels.iterator();
        for (int i = 0; i < this.values.size() && it.hasNext(); i++) {
            if (i != this.focusedThumbIdx) {
                setValueForLabel((TooltipDrawable) it.next(), ((Float) this.values.get(i)).floatValue());
            }
        }
        if (!it.hasNext()) {
            throw new IllegalStateException(String.format("Not enough labels(%d) to display all the values(%d)", Integer.valueOf(((ArrayList) this.labels).size()), Integer.valueOf(this.values.size())));
        }
        setValueForLabel((TooltipDrawable) it.next(), ((Float) this.values.get(this.focusedThumbIdx)).floatValue());
    }

    public final void ensureLabelsRemoved() {
        if (this.labelsAreAnimatedIn) {
            this.labelsAreAnimatedIn = false;
            ValueAnimator valueAnimatorCreateLabelAnimator = createLabelAnimator(false);
            this.labelsOutAnimator = valueAnimatorCreateLabelAnimator;
            this.labelsInAnimator = null;
            valueAnimatorCreateLabelAnimator.addListener(new AnimatorListenerAdapter() { // from class: com.google.android.material.slider.BaseSlider.1
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    super.onAnimationEnd(animator);
                    ViewGroup contentView = ViewUtils.getContentView(BaseSlider.this);
                    ViewGroupOverlay overlay = contentView != null ? contentView.getOverlay() : null;
                    Iterator it = BaseSlider.this.labels.iterator();
                    while (it.hasNext()) {
                        overlay.remove((TooltipDrawable) it.next());
                    }
                }
            });
            this.labelsOutAnimator.start();
        }
    }

    public void forceDrawCompatHalo(boolean z) {
        this.forceDrawCompatHalo = z;
    }

    @Override // android.view.View
    public final CharSequence getAccessibilityClassName() {
        return SeekBar.class.getName();
    }

    public final int getAccessibilityFocusedVirtualViewId() {
        return this.accessibilityHelper.mAccessibilityFocusedVirtualViewId;
    }

    public final float[] getActiveRange() {
        float fFloatValue = ((Float) this.values.get(0)).floatValue();
        float fFloatValue2 = ((Float) CascadingMenuPopup$$ExternalSyntheticOutline0.m(this.values, 1)).floatValue();
        if (this.values.size() == 1) {
            fFloatValue = this.valueFrom;
        }
        float fNormalizeValue = normalizeValue(fFloatValue);
        float fNormalizeValue2 = normalizeValue(fFloatValue2);
        if (this.centered) {
            float fMin = Math.min(0.5f, fNormalizeValue2);
            fNormalizeValue2 = Math.max(0.5f, fNormalizeValue2);
            fNormalizeValue = fMin;
        }
        return (this.centered || !(isRtl() || isVertical())) ? new float[]{fNormalizeValue, fNormalizeValue2} : new float[]{fNormalizeValue2, fNormalizeValue};
    }

    public final int getColorForState(ColorStateList colorStateList) {
        return colorStateList.getColorForState(getDrawableState(), colorStateList.getDefaultColor());
    }

    public final int getTrackCornerSize() {
        int i = this.trackCornerSize;
        return i == -1 ? this.trackThickness / 2 : i;
    }

    public final List getValues() {
        return new ArrayList(this.values);
    }

    public final boolean isPotentialHorizontalScroll(MotionEvent motionEvent) {
        if (motionEvent.getToolType(0) != 3) {
            for (ViewParent parent = getParent(); parent instanceof ViewGroup; parent = parent.getParent()) {
                ViewGroup viewGroup = (ViewGroup) parent;
                if ((viewGroup.canScrollHorizontally(1) || viewGroup.canScrollHorizontally(-1)) && viewGroup.shouldDelayChildPressedState()) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean isPotentialVerticalScroll(MotionEvent motionEvent) {
        if (motionEvent.getToolType(0) != 3) {
            for (ViewParent parent = getParent(); parent instanceof ViewGroup; parent = parent.getParent()) {
                ViewGroup viewGroup = (ViewGroup) parent;
                if ((viewGroup.canScrollVertically(1) || viewGroup.canScrollVertically(-1)) && viewGroup.shouldDelayChildPressedState()) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean isRtl() {
        return getLayoutDirection() == 1;
    }

    public final boolean isVertical() {
        return this.widgetOrientation == 1;
    }

    public final boolean moveFocus(int i) {
        int i2 = this.focusedThumbIdx;
        long j = ((long) i2) + ((long) i);
        long size = this.values.size() - 1;
        if (j < 0) {
            j = 0;
        } else if (j > size) {
            j = size;
        }
        int i3 = (int) j;
        this.focusedThumbIdx = i3;
        if (i3 == i2) {
            return false;
        }
        if (this.activeThumbIdx != -1) {
            this.activeThumbIdx = i3;
        }
        updateHaloHotspot();
        postInvalidate();
        return true;
    }

    public final void moveFocusInAbsoluteDirection(int i) {
        if (isRtl() || isVertical()) {
            i = i == Integer.MIN_VALUE ? Integer.MAX_VALUE : -i;
        }
        moveFocus(i);
    }

    public final float normalizeValue(float f) {
        float f2 = this.valueFrom;
        float f3 = (f - f2) / (this.valueTo - f2);
        return (isRtl() || isVertical()) ? 1.0f - f3 : f3;
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.thisAndAncestorsVisible = isShown();
        getViewTreeObserver().addOnScrollChangedListener(this.onScrollChangedListener);
        getViewTreeObserver().addOnGlobalLayoutListener(this.onGlobalLayoutListener);
        for (TooltipDrawable tooltipDrawable : this.labels) {
            ViewGroup contentView = ViewUtils.getContentView(this);
            if (contentView == null) {
                tooltipDrawable.getClass();
            } else {
                tooltipDrawable.getClass();
                int[] iArr = new int[2];
                contentView.getLocationOnScreen(iArr);
                tooltipDrawable.locationOnScreenX = iArr[0];
                contentView.getWindowVisibleDisplayFrame(tooltipDrawable.displayFrame);
                contentView.addOnLayoutChangeListener(tooltipDrawable.attachedViewLayoutChangeListener);
            }
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        AccessibilityEventSender accessibilityEventSender = this.accessibilityEventSender;
        if (accessibilityEventSender != null) {
            removeCallbacks(accessibilityEventSender);
        }
        this.labelsAreAnimatedIn = false;
        for (TooltipDrawable tooltipDrawable : this.labels) {
            ViewGroup contentView = ViewUtils.getContentView(this);
            ViewGroupOverlay overlay = contentView != null ? contentView.getOverlay() : null;
            if (overlay != null) {
                overlay.remove(tooltipDrawable);
                ViewGroup contentView2 = ViewUtils.getContentView(this);
                if (contentView2 == null) {
                    tooltipDrawable.getClass();
                } else {
                    contentView2.removeOnLayoutChangeListener(tooltipDrawable.attachedViewLayoutChangeListener);
                }
            }
        }
        getViewTreeObserver().removeOnScrollChangedListener(this.onScrollChangedListener);
        getViewTreeObserver().removeOnGlobalLayoutListener(this.onGlobalLayoutListener);
        super.onDetachedFromWindow();
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0135  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void onDraw(android.graphics.Canvas r17) {
        /*
            Method dump skipped, instruction units count: 683
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.slider.BaseSlider.onDraw(android.graphics.Canvas):void");
    }

    @Override // android.view.View
    public final void onFocusChanged(boolean z, int i, Rect rect) {
        super.onFocusChanged(z, i, rect);
        if (!z) {
            this.activeThumbIdx = -1;
            this.accessibilityHelper.clearKeyboardFocusForVirtualView(this.focusedThumbIdx);
            return;
        }
        if (i == 1) {
            moveFocus(Integer.MAX_VALUE);
        } else if (i == 2) {
            moveFocus(ConstraintSet.Layout.UNSET_GONE_MARGIN);
        } else if (i == 17) {
            moveFocusInAbsoluteDirection(Integer.MAX_VALUE);
        } else if (i == 66) {
            moveFocusInAbsoluteDirection(ConstraintSet.Layout.UNSET_GONE_MARGIN);
        }
        this.accessibilityHelper.requestKeyboardFocusForVirtualView(this.focusedThumbIdx);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setVisibleToUser(false);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x004d  */
    @Override // android.view.View, android.view.KeyEvent.Callback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean onKeyDown(int r14, android.view.KeyEvent r15) {
        /*
            Method dump skipped, instruction units count: 352
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.slider.BaseSlider.onKeyDown(int, android.view.KeyEvent):boolean");
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyUp(int i, KeyEvent keyEvent) {
        this.isLongPress = false;
        return super.onKeyUp(i, keyEvent);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int i3 = this.labelBehavior;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(this.widgetThickness + ((i3 == 1 || i3 == 3) ? ((TooltipDrawable) ((ArrayList) this.labels).get(0)).getIntrinsicHeight() : 0), 1073741824);
        if (isVertical()) {
            super.onMeasure(iMakeMeasureSpec, i2);
        } else {
            super.onMeasure(i, iMakeMeasureSpec);
        }
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) throws Throwable {
        SliderState sliderState = (SliderState) parcelable;
        super.onRestoreInstanceState(sliderState.getSuperState());
        this.valueFrom = sliderState.valueFrom;
        this.valueTo = sliderState.valueTo;
        setValuesInternal(sliderState.values);
        this.stepSize = sliderState.stepSize;
        if (sliderState.hasFocus) {
            requestFocus();
        }
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        SliderState sliderState = new SliderState(super.onSaveInstanceState());
        sliderState.valueFrom = this.valueFrom;
        sliderState.valueTo = this.valueTo;
        sliderState.values = new ArrayList(this.values);
        sliderState.stepSize = this.stepSize;
        sliderState.hasFocus = hasFocus();
        return sliderState;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        if (isVertical()) {
            i = i2;
        }
        this.trackWidth = Math.max(i - (this.trackSidePadding * 2), 0);
        updateTicksCoordinates();
        updateHaloHotspot();
    }

    public final void onStartTrackingTouch() {
        Iterator it = this.touchListeners.iterator();
        while (it.hasNext()) {
            ((Slider.OnSliderTouchListener) it.next()).onStartTrackingTouch(this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x00b5  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean onTouchEvent(android.view.MotionEvent r8) {
        /*
            Method dump skipped, instruction units count: 394
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.slider.BaseSlider.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.View
    public final void onVisibilityAggregated(boolean z) {
        super.onVisibilityAggregated(z);
        this.thisAndAncestorsVisible = z;
    }

    @Override // android.view.View
    public final void onVisibilityChanged(View view, int i) {
        super.onVisibilityChanged(view, i);
        if (i != 0) {
            ViewGroup contentView = ViewUtils.getContentView(this);
            ViewGroupOverlay overlay = contentView != null ? contentView.getOverlay() : null;
            if (overlay == null) {
                return;
            }
            Iterator it = this.labels.iterator();
            while (it.hasNext()) {
                overlay.remove((TooltipDrawable) it.next());
            }
        }
    }

    @Override // android.view.View
    public final void setEnabled(boolean z) {
        super.setEnabled(z);
        setLayerType(z ? 0 : 2, null);
    }

    public final void setStepSize(float f) {
        if (f < 0.0f) {
            float f2 = this.valueFrom;
            throw new IllegalArgumentException(DpCornerSize$$ExternalSyntheticOutline0.m(CubicBezierEasing$$ExternalSyntheticOutline0.m("The stepSize(", f, ") must be 0, or a factor of the valueFrom(", f2, ")-valueTo("), this.valueTo, ") range"));
        }
        if (this.stepSize != f) {
            this.stepSize = f;
            this.dirtyConfig = true;
            postInvalidate();
        }
    }

    public final void setThumbHeight(int i) {
        if (i == this.thumbHeight) {
            return;
        }
        this.thumbHeight = i;
        this.defaultThumbDrawable.setBounds(0, 0, this.thumbWidth, i);
        Iterator it = this.customThumbDrawablesForValues.iterator();
        while (it.hasNext()) {
            adjustCustomThumbDrawableBounds((Drawable) it.next());
        }
        updateWidgetLayout(false);
    }

    public final void setThumbWidth(int i) {
        if (i == this.thumbWidth) {
            return;
        }
        this.thumbWidth = i;
        MaterialShapeDrawable materialShapeDrawable = this.defaultThumbDrawable;
        EdgeTreatment edgeTreatment = new EdgeTreatment();
        EdgeTreatment edgeTreatment2 = new EdgeTreatment();
        EdgeTreatment edgeTreatment3 = new EdgeTreatment();
        EdgeTreatment edgeTreatment4 = new EdgeTreatment();
        float f = this.thumbWidth / 2.0f;
        CornerTreatment cornerTreatmentCreateCornerTreatment = MaterialShapeUtils.createCornerTreatment(0);
        AbsoluteCornerSize absoluteCornerSize = new AbsoluteCornerSize(f);
        AbsoluteCornerSize absoluteCornerSize2 = new AbsoluteCornerSize(f);
        AbsoluteCornerSize absoluteCornerSize3 = new AbsoluteCornerSize(f);
        AbsoluteCornerSize absoluteCornerSize4 = new AbsoluteCornerSize(f);
        ShapeAppearanceModel shapeAppearanceModel = new ShapeAppearanceModel();
        shapeAppearanceModel.topLeftCorner = cornerTreatmentCreateCornerTreatment;
        shapeAppearanceModel.topRightCorner = cornerTreatmentCreateCornerTreatment;
        shapeAppearanceModel.bottomRightCorner = cornerTreatmentCreateCornerTreatment;
        shapeAppearanceModel.bottomLeftCorner = cornerTreatmentCreateCornerTreatment;
        shapeAppearanceModel.topLeftCornerSize = absoluteCornerSize;
        shapeAppearanceModel.topRightCornerSize = absoluteCornerSize2;
        shapeAppearanceModel.bottomRightCornerSize = absoluteCornerSize3;
        shapeAppearanceModel.bottomLeftCornerSize = absoluteCornerSize4;
        shapeAppearanceModel.topEdge = edgeTreatment;
        shapeAppearanceModel.rightEdge = edgeTreatment2;
        shapeAppearanceModel.bottomEdge = edgeTreatment3;
        shapeAppearanceModel.leftEdge = edgeTreatment4;
        materialShapeDrawable.setShapeAppearanceModel(shapeAppearanceModel);
        this.defaultThumbDrawable.setBounds(0, 0, this.thumbWidth, this.thumbHeight);
        Iterator it = this.customThumbDrawablesForValues.iterator();
        while (it.hasNext()) {
            adjustCustomThumbDrawableBounds((Drawable) it.next());
        }
        updateWidgetLayout(false);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00d1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void setValueForLabel(com.google.android.material.tooltip.TooltipDrawable r5, float r6) {
        /*
            Method dump skipped, instruction units count: 214
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.slider.BaseSlider.setValueForLabel(com.google.android.material.tooltip.TooltipDrawable, float):void");
    }

    public final void setValuesInternal(ArrayList arrayList) throws Throwable {
        ViewGroup contentView;
        int resourceId;
        if (arrayList.isEmpty()) {
            throw new IllegalArgumentException("At least one value must be set");
        }
        Collections.sort(arrayList);
        if (this.values.size() == arrayList.size() && this.values.equals(arrayList)) {
            return;
        }
        this.values = arrayList;
        this.dirtyConfig = true;
        this.focusedThumbIdx = 0;
        updateHaloHotspot();
        if (((ArrayList) this.labels).size() > this.values.size()) {
            List<TooltipDrawable> listSubList = this.labels.subList(this.values.size(), ((ArrayList) this.labels).size());
            for (TooltipDrawable tooltipDrawable : listSubList) {
                if (isAttachedToWindow()) {
                    ViewGroup contentView2 = ViewUtils.getContentView(this);
                    ViewGroupOverlay overlay = contentView2 != null ? contentView2.getOverlay() : null;
                    if (overlay != null) {
                        overlay.remove(tooltipDrawable);
                        ViewGroup contentView3 = ViewUtils.getContentView(this);
                        if (contentView3 == null) {
                            tooltipDrawable.getClass();
                        } else {
                            contentView3.removeOnLayoutChangeListener(tooltipDrawable.attachedViewLayoutChangeListener);
                        }
                    }
                }
            }
            listSubList.clear();
        }
        while (((ArrayList) this.labels).size() < this.values.size()) {
            Context context = getContext();
            int i = this.labelStyle;
            TooltipDrawable tooltipDrawable2 = new TooltipDrawable(context, null, 0, i);
            tooltipDrawable2.fontMetrics = new Paint.FontMetrics();
            TextDrawableHelper textDrawableHelper = new TextDrawableHelper();
            TextPaint textPaint = new TextPaint(1);
            textDrawableHelper.textPaint = textPaint;
            TextDrawableHelper.AnonymousClass1 anonymousClass1 = new TextDrawableHelper.AnonymousClass1();
            anonymousClass1.this$0 = textDrawableHelper;
            VarHandle.storeStoreFence();
            textDrawableHelper.fontCallback = anonymousClass1;
            textDrawableHelper.textSizeDirty = true;
            textDrawableHelper.delegate = new WeakReference(null);
            textDrawableHelper.delegate = new WeakReference(tooltipDrawable2);
            VarHandle.storeStoreFence();
            tooltipDrawable2.textDrawableHelper = textDrawableHelper;
            TooltipDrawable.AnonymousClass1 anonymousClass12 = new TooltipDrawable.AnonymousClass1();
            anonymousClass12.this$0 = tooltipDrawable2;
            VarHandle.storeStoreFence();
            tooltipDrawable2.attachedViewLayoutChangeListener = anonymousClass12;
            Rect rect = new Rect();
            tooltipDrawable2.displayFrame = rect;
            tooltipDrawable2.tooltipScaleX = 1.0f;
            tooltipDrawable2.tooltipScaleY = 1.0f;
            tooltipDrawable2.tooltipPivotX = 0.5f;
            tooltipDrawable2.tooltipPivotY = 0.5f;
            tooltipDrawable2.labelOpacity = 1.0f;
            tooltipDrawable2.context = context;
            textPaint.density = context.getResources().getDisplayMetrics().density;
            textPaint.setTextAlign(Paint.Align.CENTER);
            VarHandle.storeStoreFence();
            ThemeEnforcement.checkCompatibleTheme(context, null, 0, i);
            int[] iArr = R$styleable.Tooltip;
            ThemeEnforcement.checkTextAppearance(context, null, iArr, 0, i, new int[0]);
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(null, iArr, 0, i);
            tooltipDrawable2.arrowSize = context.getResources().getDimensionPixelSize(R.dimen.mtrl_tooltip_arrowSize);
            boolean z = typedArrayObtainStyledAttributes.getBoolean(8, true);
            tooltipDrawable2.showMarker = z;
            if (z) {
                ShapeAppearanceModel.Builder builder = tooltipDrawable2.drawableState.shapeAppearanceModel.toBuilder();
                builder.bottomEdge = tooltipDrawable2.createMarkerEdge();
                tooltipDrawable2.setShapeAppearanceModel(builder.build());
            } else {
                tooltipDrawable2.arrowSize = 0;
            }
            CharSequence text = typedArrayObtainStyledAttributes.getText(6);
            if (!TextUtils.equals(tooltipDrawable2.text, text)) {
                tooltipDrawable2.text = text;
                textDrawableHelper.textSizeDirty = true;
                tooltipDrawable2.invalidateSelf();
            }
            TextAppearance textAppearance = (!typedArrayObtainStyledAttributes.hasValue(0) || (resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0)) == 0) ? null : new TextAppearance(resourceId, context);
            if (textAppearance != null && typedArrayObtainStyledAttributes.hasValue(1)) {
                textAppearance.textColor = MaterialResources.getColorStateList(context, typedArrayObtainStyledAttributes, 1);
            }
            if (textDrawableHelper.textAppearance != textAppearance) {
                textDrawableHelper.textAppearance = textAppearance;
                if (textAppearance != null) {
                    textAppearance.updateMeasureState(context, textPaint, anonymousClass1);
                    TooltipDrawable tooltipDrawable3 = (TooltipDrawable) textDrawableHelper.delegate.get();
                    if (tooltipDrawable3 != null) {
                        textPaint.drawableState = tooltipDrawable3.getState();
                    }
                    textAppearance.updateDrawState(context, textPaint, anonymousClass1);
                    textDrawableHelper.textSizeDirty = true;
                }
                TooltipDrawable tooltipDrawable4 = (TooltipDrawable) textDrawableHelper.delegate.get();
                if (tooltipDrawable4 != null) {
                    tooltipDrawable4.invalidateSelf();
                    tooltipDrawable4.onStateChange(tooltipDrawable4.getState());
                }
            }
            String canonicalName = TooltipDrawable.class.getCanonicalName();
            TypedValue typedValueResolve = MaterialAttributes.resolve(R.attr.colorOnBackground, context);
            if (typedValueResolve == null) {
                throw new IllegalArgumentException(String.format("%1$s requires a value for the %2$s attribute to be set in your app theme. You can either set the attribute in your theme or update your theme to inherit from Theme.MaterialComponents (or a descendant).", canonicalName, context.getResources().getResourceName(R.attr.colorOnBackground)));
            }
            int iResolveColor = MaterialColors.resolveColor(context, typedValueResolve);
            String canonicalName2 = TooltipDrawable.class.getCanonicalName();
            TypedValue typedValueResolve2 = MaterialAttributes.resolve(android.R.attr.colorBackground, context);
            if (typedValueResolve2 == null) {
                throw new IllegalArgumentException(String.format("%1$s requires a value for the %2$s attribute to be set in your app theme. You can either set the attribute in your theme or update your theme to inherit from Theme.MaterialComponents (or a descendant).", canonicalName2, context.getResources().getResourceName(android.R.attr.colorBackground)));
            }
            tooltipDrawable2.setFillColor(ColorStateList.valueOf(typedArrayObtainStyledAttributes.getColor(7, ColorUtils.compositeColors(ColorUtils.setAlphaComponent(iResolveColor, 153), ColorUtils.setAlphaComponent(MaterialColors.resolveColor(context, typedValueResolve2), 229)))));
            String canonicalName3 = TooltipDrawable.class.getCanonicalName();
            TypedValue typedValueResolve3 = MaterialAttributes.resolve(R.attr.colorSurface, context);
            if (typedValueResolve3 == null) {
                throw new IllegalArgumentException(String.format("%1$s requires a value for the %2$s attribute to be set in your app theme. You can either set the attribute in your theme or update your theme to inherit from Theme.MaterialComponents (or a descendant).", canonicalName3, context.getResources().getResourceName(R.attr.colorSurface)));
            }
            tooltipDrawable2.setStrokeColor(ColorStateList.valueOf(MaterialColors.resolveColor(context, typedValueResolve3)));
            tooltipDrawable2.padding = typedArrayObtainStyledAttributes.getDimensionPixelSize(2, 0);
            tooltipDrawable2.minWidth = typedArrayObtainStyledAttributes.getDimensionPixelSize(4, 0);
            tooltipDrawable2.minHeight = typedArrayObtainStyledAttributes.getDimensionPixelSize(5, 0);
            tooltipDrawable2.layoutMargin = typedArrayObtainStyledAttributes.getDimensionPixelSize(3, 0);
            typedArrayObtainStyledAttributes.recycle();
            this.labels.add(tooltipDrawable2);
            if (isAttachedToWindow() && (contentView = ViewUtils.getContentView(this)) != null) {
                int[] iArr2 = new int[2];
                contentView.getLocationOnScreen(iArr2);
                tooltipDrawable2.locationOnScreenX = iArr2[0];
                contentView.getWindowVisibleDisplayFrame(rect);
                contentView.addOnLayoutChangeListener(anonymousClass12);
            }
        }
        int i2 = ((ArrayList) this.labels).size() == 1 ? 0 : 1;
        for (TooltipDrawable tooltipDrawable5 : this.labels) {
            tooltipDrawable5.drawableState.strokeWidth = i2;
            tooltipDrawable5.invalidateSelf();
        }
        for (Slider.OnChangeListener onChangeListener : this.changeListeners) {
            ArrayList arrayList2 = this.values;
            int size = arrayList2.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList2.get(i3);
                i3++;
                onChangeListener.onValueChange(this, ((Float) obj).floatValue(), false);
            }
        }
        postInvalidate();
    }

    public final boolean shouldDrawCompatHalo() {
        return this.forceDrawCompatHalo || !(getBackground() instanceof RippleDrawable);
    }

    public final boolean snapThumbToValue(float f, int i) {
        this.focusedThumbIdx = i;
        if (Math.abs(f - ((Float) this.values.get(i)).floatValue()) < 1.0E-4d) {
            return false;
        }
        float f2 = (isRtl() || isVertical()) ? -0.0f : 0.0f;
        int i2 = i + 1;
        int i3 = i - 1;
        this.values.set(i, Float.valueOf(MathUtils.clamp(f, i3 < 0 ? this.valueFrom : f2 + ((Float) this.values.get(i3)).floatValue(), i2 >= this.values.size() ? this.valueTo : ((Float) this.values.get(i2)).floatValue() - f2)));
        Iterator it = this.changeListeners.iterator();
        while (it.hasNext()) {
            ((Slider.OnChangeListener) it.next()).onValueChange(this, ((Float) this.values.get(i)).floatValue(), true);
        }
        AccessibilityManager accessibilityManager = this.accessibilityManager;
        if (accessibilityManager != null && accessibilityManager.isEnabled()) {
            Runnable runnable = this.accessibilityEventSender;
            if (runnable == null) {
                AccessibilityEventSender accessibilityEventSender = new AccessibilityEventSender();
                accessibilityEventSender.this$0 = this;
                accessibilityEventSender.virtualViewId = -1;
                VarHandle.storeStoreFence();
                this.accessibilityEventSender = accessibilityEventSender;
            } else {
                removeCallbacks(runnable);
            }
            AccessibilityEventSender accessibilityEventSender2 = this.accessibilityEventSender;
            accessibilityEventSender2.virtualViewId = i;
            postDelayed(accessibilityEventSender2, 200L);
        }
        return true;
    }

    public final void snapTouchPosition() {
        double dRound;
        float f = this.touchPosition;
        float f2 = this.stepSize;
        if (f2 > 0.0f) {
            int i = (int) ((this.valueTo - this.valueFrom) / f2);
            dRound = ((double) Math.round(f * i)) / ((double) i);
        } else {
            dRound = f;
        }
        if (isRtl() || isVertical()) {
            dRound = 1.0d - dRound;
        }
        float f3 = this.valueTo;
        float f4 = this.valueFrom;
        snapThumbToValue((float) ((dRound * ((double) (f3 - f4))) + ((double) f4)), this.activeThumbIdx);
    }

    public final void updateBoundsForVirtualViewId(int i, Rect rect) {
        int iNormalizeValue = this.trackSidePadding + ((int) (normalizeValue(((Float) ((ArrayList) getValues()).get(i)).floatValue()) * this.trackWidth));
        int iCalculateTrackCenter = calculateTrackCenter();
        int iMax = Math.max(this.thumbWidth / 2, this.minTouchTargetSize / 2);
        int iMax2 = Math.max(this.thumbHeight / 2, this.minTouchTargetSize / 2);
        RectF rectF = new RectF(iNormalizeValue - iMax, iCalculateTrackCenter - iMax2, iNormalizeValue + iMax, iCalculateTrackCenter + iMax2);
        if (isVertical()) {
            this.rotationMatrix.mapRect(rectF);
        }
        rect.set((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
    }

    public final void updateHaloHotspot() {
        if (shouldDrawCompatHalo() || getMeasuredWidth() <= 0) {
            return;
        }
        Drawable background = getBackground();
        if (background instanceof RippleDrawable) {
            float fNormalizeValue = (normalizeValue(((Float) this.values.get(this.focusedThumbIdx)).floatValue()) * this.trackWidth) + this.trackSidePadding;
            int iCalculateTrackCenter = calculateTrackCenter();
            int i = this.haloRadius;
            float[] fArr = {fNormalizeValue - i, iCalculateTrackCenter - i, fNormalizeValue + i, iCalculateTrackCenter + i};
            if (isVertical()) {
                this.rotationMatrix.mapPoints(fArr);
            }
            background.setHotspotBounds((int) fArr[0], (int) fArr[1], (int) fArr[2], (int) fArr[3]);
        }
    }

    public final void updateLabels() {
        float f;
        boolean zIsVertical = isVertical();
        boolean zIsRtl = isRtl();
        float f2 = 0.5f;
        if (zIsVertical && zIsRtl) {
            f = 0.5f;
            f2 = -0.2f;
        } else {
            f = 1.2f;
            if (zIsVertical) {
                f2 = 1.2f;
                f = 0.5f;
            }
        }
        for (TooltipDrawable tooltipDrawable : this.labels) {
            tooltipDrawable.tooltipPivotX = f2;
            tooltipDrawable.tooltipPivotY = f;
            tooltipDrawable.invalidateSelf();
        }
        int i = this.labelBehavior;
        if (i == 0 || i == 1) {
            if (this.activeThumbIdx == -1 || !isEnabled()) {
                ensureLabelsRemoved();
                return;
            } else {
                ensureLabelsAdded();
                return;
            }
        }
        if (i == 2) {
            ensureLabelsRemoved();
            return;
        }
        if (i != 3) {
            throw new IllegalArgumentException("Unexpected labelBehavior: " + this.labelBehavior);
        }
        if (isEnabled()) {
            Rect rect = new Rect();
            ViewUtils.getContentView(this).getHitRect(rect);
            if (getLocalVisibleRect(rect) && this.thisAndAncestorsVisible) {
                ensureLabelsAdded();
                return;
            }
        }
        ensureLabelsRemoved();
    }

    public final void updateThumbWidthWhenPressed() {
        int i = this.thumbTrackGapSize;
        if (i > 0) {
            int i2 = this.thumbWidth;
            this.defaultThumbWidth = i2;
            this.defaultThumbTrackGapSize = i;
            int iRound = Math.round(i2 * 0.5f);
            int i3 = this.thumbWidth - iRound;
            setThumbWidth(iRound);
            int i4 = this.thumbTrackGapSize;
            int i5 = i4 - (i3 / 2);
            if (i4 == i5) {
                return;
            }
            this.thumbTrackGapSize = i5;
            invalidate();
        }
    }

    public final void updateTicksCoordinates() {
        int iMin;
        validateConfigurationIfDirty();
        float f = this.stepSize;
        if (f <= 0.0f) {
            updateTicksCoordinates(this.continuousModeTickCount);
            return;
        }
        int i = this.tickVisibilityMode;
        if (i != 0) {
            iMin = 0;
            if (i == 1) {
                int i2 = (int) (((this.valueTo - this.valueFrom) / f) + 1.0f);
                if (i2 <= (this.trackWidth / this.minTickSpacing) + 1) {
                    iMin = i2;
                }
            } else if (i != 2) {
                throw new IllegalStateException("Unexpected tickVisibilityMode: " + this.tickVisibilityMode);
            }
        } else {
            iMin = Math.min((int) (((this.valueTo - this.valueFrom) / f) + 1.0f), (this.trackWidth / this.minTickSpacing) + 1);
        }
        updateTicksCoordinates(iMin);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x009c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void updateTrack(android.graphics.Canvas r18, android.graphics.Paint r19, android.graphics.RectF r20, float r21, com.google.android.material.slider.BaseSlider.FullCornerDirection r22) {
        /*
            Method dump skipped, instruction units count: 398
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.slider.BaseSlider.updateTrack(android.graphics.Canvas, android.graphics.Paint, android.graphics.RectF, float, com.google.android.material.slider.BaseSlider$FullCornerDirection):void");
    }

    public final void updateTrackIconActiveEnd() {
        Drawable drawable = this.trackIconActiveEnd;
        if (drawable != null) {
            if (!this.trackIconActiveEndMutated && this.trackIconActiveColor != null) {
                this.trackIconActiveEnd = drawable.mutate();
                this.trackIconActiveEndMutated = true;
            }
            if (this.trackIconActiveEndMutated) {
                this.trackIconActiveEnd.setTintList(this.trackIconActiveColor);
            }
        }
    }

    public final void updateTrackIconActiveStart() {
        Drawable drawable = this.trackIconActiveStart;
        if (drawable != null) {
            if (!this.trackIconActiveStartMutated && this.trackIconActiveColor != null) {
                this.trackIconActiveStart = drawable.mutate();
                this.trackIconActiveStartMutated = true;
            }
            if (this.trackIconActiveStartMutated) {
                this.trackIconActiveStart.setTintList(this.trackIconActiveColor);
            }
        }
    }

    public final void updateTrackIconInactiveEnd() {
        Drawable drawable = this.trackIconInactiveEnd;
        if (drawable != null) {
            if (!this.trackIconInactiveEndMutated && this.trackIconInactiveColor != null) {
                this.trackIconInactiveEnd = drawable.mutate();
                this.trackIconInactiveEndMutated = true;
            }
            if (this.trackIconInactiveEndMutated) {
                this.trackIconInactiveEnd.setTintList(this.trackIconInactiveColor);
            }
        }
    }

    public final void updateTrackIconInactiveStart() {
        Drawable drawable = this.trackIconInactiveStart;
        if (drawable != null) {
            if (!this.trackIconInactiveStartMutated && this.trackIconInactiveColor != null) {
                this.trackIconInactiveStart = drawable.mutate();
                this.trackIconInactiveStartMutated = true;
            }
            if (this.trackIconInactiveStartMutated) {
                this.trackIconInactiveStart.setTintList(this.trackIconInactiveColor);
            }
        }
    }

    public final void updateWidgetLayout(boolean z) {
        int paddingTop;
        int paddingBottom;
        boolean z2;
        if (isVertical()) {
            paddingTop = getPaddingLeft();
            paddingBottom = getPaddingRight();
        } else {
            paddingTop = getPaddingTop();
            paddingBottom = getPaddingBottom();
        }
        int i = paddingBottom + paddingTop;
        int iMax = Math.max(this.minWidgetThickness, Math.max(this.trackThickness + i, this.thumbHeight + i));
        boolean z3 = true;
        if (iMax == this.widgetThickness) {
            z2 = false;
        } else {
            this.widgetThickness = iMax;
            z2 = true;
        }
        int iMax2 = Math.max(Math.max(Math.max((this.thumbWidth / 2) - this.defaultThumbRadius, 0), Math.max((this.trackThickness - this.defaultTrackThickness) / 2, 0)), Math.max(Math.max(this.tickActiveRadius - this.defaultTickActiveRadius, 0), Math.max(this.tickInactiveRadius - this.defaultTickInactiveRadius, 0))) + this.minTrackSidePadding;
        if (this.trackSidePadding == iMax2) {
            z3 = false;
        } else {
            this.trackSidePadding = iMax2;
            if (isLaidOut()) {
                this.trackWidth = Math.max((isVertical() ? getHeight() : getWidth()) - (this.trackSidePadding * 2), 0);
                updateTicksCoordinates();
            }
        }
        if (isVertical()) {
            float fCalculateTrackCenter = calculateTrackCenter();
            this.rotationMatrix.reset();
            this.rotationMatrix.setRotate(90.0f, fCalculateTrackCenter, fCalculateTrackCenter);
        }
        if (z2 || z) {
            requestLayout();
        } else if (z3) {
            postInvalidate();
        }
    }

    public final void validateConfigurationIfDirty() {
        if (this.dirtyConfig) {
            float f = this.valueFrom;
            float f2 = this.valueTo;
            if (f >= f2) {
                throw new IllegalStateException(AppCompatTextHelper$$ExternalSyntheticOutline0.m("valueFrom(", f, ") must be smaller than valueTo(", f2, ")"));
            }
            ArrayList arrayList = this.values;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                Float f3 = (Float) obj;
                if (f3.floatValue() < this.valueFrom || f3.floatValue() > this.valueTo) {
                    float f4 = this.valueFrom;
                    float f5 = this.valueTo;
                    StringBuilder sb = new StringBuilder("Slider value(");
                    sb.append(f3);
                    sb.append(") must be greater or equal to valueFrom(");
                    sb.append(f4);
                    sb.append("), and lower or equal to valueTo(");
                    throw new IllegalStateException(DpCornerSize$$ExternalSyntheticOutline0.m(sb, f5, ")"));
                }
                if (this.stepSize > 0.0f && !valueLandsOnTick(f3.floatValue())) {
                    float f6 = this.valueFrom;
                    float f7 = this.stepSize;
                    throw new IllegalStateException("Value(" + f3 + ") must be equal to valueFrom(" + f6 + ") plus a multiple of stepSize(" + f7 + ") when using stepSize(" + f7 + ")");
                }
            }
            if (this.stepSize > 0.0f && !valueLandsOnTick(this.valueTo)) {
                throw new IllegalStateException(DpCornerSize$$ExternalSyntheticOutline0.m(CubicBezierEasing$$ExternalSyntheticOutline0.m("The stepSize(", this.stepSize, ") must be 0, or a factor of the valueFrom(", this.valueFrom, ")-valueTo("), this.valueTo, ") range"));
            }
            float f8 = this.stepSize;
            if (f8 != 0.0f) {
                if (((int) f8) != f8) {
                    Log.w("BaseSlider", "Floating point value used for stepSize(" + f8 + "). Using floats can have rounding errors which may result in incorrect values. Instead, consider using integers with a custom LabelFormatter to display the value correctly.");
                }
                float f9 = this.valueFrom;
                if (((int) f9) != f9) {
                    Log.w("BaseSlider", "Floating point value used for valueFrom(" + f9 + "). Using floats can have rounding errors which may result in incorrect values. Instead, consider using integers with a custom LabelFormatter to display the value correctly.");
                }
                float f10 = this.valueTo;
                if (((int) f10) != f10) {
                    Log.w("BaseSlider", "Floating point value used for valueTo(" + f10 + "). Using floats can have rounding errors which may result in incorrect values. Instead, consider using integers with a custom LabelFormatter to display the value correctly.");
                }
            }
            this.dirtyConfig = false;
        }
    }

    public final boolean valueLandsOnTick(float f) {
        BigDecimal bigDecimal = new BigDecimal(Float.toString(f));
        BigDecimal bigDecimal2 = new BigDecimal(Float.toString(this.valueFrom));
        MathContext mathContext = MathContext.DECIMAL64;
        double dDoubleValue = new BigDecimal(Double.toString(bigDecimal.subtract(bigDecimal2, mathContext).doubleValue())).divide(new BigDecimal(Float.toString(this.stepSize)), mathContext).doubleValue();
        return Math.abs(((double) Math.round(dDoubleValue)) - dDoubleValue) < 1.0E-4d;
    }

    public final float valueToX(float f) {
        return (normalizeValue(f) * this.trackWidth) + this.trackSidePadding;
    }

    public final void updateTicksCoordinates(int i) {
        if (i == 0) {
            this.ticksCoordinates = null;
            return;
        }
        float[] fArr = this.ticksCoordinates;
        if (fArr == null || fArr.length != i * 2) {
            this.ticksCoordinates = new float[i * 2];
        }
        float f = this.trackWidth / (i - 1);
        float fCalculateTrackCenter = calculateTrackCenter();
        for (int i2 = 0; i2 < i * 2; i2 += 2) {
            float[] fArr2 = this.ticksCoordinates;
            fArr2[i2] = ((i2 / 2.0f) * f) + this.trackSidePadding;
            fArr2[i2 + 1] = fCalculateTrackCenter;
        }
        if (isVertical()) {
            this.rotationMatrix.mapPoints(this.ticksCoordinates);
        }
    }
}
