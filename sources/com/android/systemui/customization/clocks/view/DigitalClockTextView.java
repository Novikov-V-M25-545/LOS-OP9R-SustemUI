package com.android.systemui.customization.clocks.view;

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.os.VibrationEffect;
import android.os.Vibrator;
import android.text.Layout;
import android.text.TextPaint;
import android.util.Log;
import android.util.MathUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.animation.Interpolator;
import android.view.animation.PathInterpolator;
import android.widget.TextView;
import androidx.compose.animation.FlingCalculator$FlingInfo$$ExternalSyntheticOutline0;
import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import androidx.compose.foundation.content.MediaType$$ExternalSyntheticOutline0;
import androidx.compose.foundation.shape.DpCornerSize$$ExternalSyntheticOutline0;
import androidx.media3.common.TrackGroup$$ExternalSyntheticOutline0;
import androidx.room.TriggerBasedInvalidationTracker$$ExternalSyntheticOutline0;
import com.android.app.animation.Interpolators;
import com.android.systemui.animation.AxisDefinition;
import com.android.systemui.animation.GSFAxes;
import com.android.systemui.animation.TextAnimator;
import com.android.systemui.customization.clocks.ClockContext;
import com.android.systemui.customization.clocks.ClockLogger;
import com.android.systemui.customization.clocks.ClockLogger$$ExternalSyntheticLambda0;
import com.android.systemui.customization.clocks.DigitTranslateAnimator;
import com.android.systemui.customization.clocks.FontTextStyle;
import com.android.systemui.customization.clocks.TypefaceCache$getVariantCache$1;
import com.android.systemui.customization.clocks.utils.PaintUtils;
import com.android.systemui.log.LogcatOnlyMessageBuffer;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.log.core.Logger;
import com.android.systemui.plugins.keyguard.VPoint;
import com.android.systemui.plugins.keyguard.VPointF;
import com.android.systemui.plugins.keyguard.VRectF;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockAxisStyle;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockViewIds;
import com.android.systemui.shared.clocks.view.FlexClockTextView;
import com.android.systemui.shared.clocks.view.FlexClockViewGroup;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.math.MathKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class DigitalClockTextView extends TextView {
    public static final long AXIS_CHANGE_ANIMATION_DURATION;
    public static final Interpolator AXIS_CHANGE_INTERPOLATOR;
    public static final long CHARGE_ANIMATION_DURATION;
    public static final List CHARGE_DISTS;
    public static final PathInterpolator CHARGE_INTERPOLATOR;
    public static final long FIDGET_ANIMATION_DURATION;
    public static final List FIDGET_DISTS;
    public static final VibrationEffect FIDGET_HAPTICS;
    public static final PathInterpolator FIDGET_INTERPOLATOR;
    public static final String TAG;
    public DigitalClockTextView$animatorListener$1 animatorListener;
    public int aodColor;
    public Interpolator aodDozingInterpolator;
    public float aodFontSizePx;
    public FontTextStyle aodStyle;
    public ClockContext clockCtx;
    public DigitTranslateAnimator digitTranslateAnimator;
    public float dozeFraction;
    public Float drawnProgress;
    public FontVariations fontVariations;
    public HorizontalAlignment horizontalAlignment;
    public Thread initThread;
    public boolean isAnimationEnabled;
    public boolean isLargeClock;
    public float lastUnconstrainedTextSize;
    public long layoutBounds;
    public TextPaint lockScreenPaint;
    public int lockscreenColor;
    public ClockLogger logger;
    public long maxSingleDigitSize;
    public long maxSize;
    public int measuredBaseline;
    public Function1 onViewBoundsChanged;
    public Function1 onViewMaxSizeChanged;
    public long prevTextBounds;
    public long targetTextBounds;
    public TextAnimator textAnimator;
    public long textBounds;
    public FontTextStyle textStyle;
    public TypefaceCache$getVariantCache$1 typefaceCache;
    public VerticalAlignment verticalAlignment;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AxisAnimation {
        public final String axisKey;
        public final float distance;
        public final float midpoint;

        public AxisAnimation(AxisDefinition axisDefinition, float f) {
            float f2 = (axisDefinition.maxValue + axisDefinition.minValue) / 2.0f;
            this.axisKey = axisDefinition.tag;
            this.distance = f;
            this.midpoint = f2;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof AxisAnimation)) {
                return false;
            }
            AxisAnimation axisAnimation = (AxisAnimation) obj;
            return Intrinsics.areEqual(this.axisKey, axisAnimation.axisKey) && Float.compare(this.distance, axisAnimation.distance) == 0 && Float.compare(this.midpoint, axisAnimation.midpoint) == 0;
        }

        public final int hashCode() {
            return Float.hashCode(this.midpoint) + FlingCalculator$FlingInfo$$ExternalSyntheticOutline0.m(this.axisKey.hashCode() * 31, this.distance, 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("AxisAnimation(axisKey=");
            sb.append(this.axisKey);
            sb.append(", distance=");
            sb.append(this.distance);
            sb.append(", midpoint=");
            return DpCornerSize$$ExternalSyntheticOutline0.m(sb, this.midpoint, ")");
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class FontVariations {
        public String chargeDoze;
        public String chargeLockscreen;
        public String doze;
        public String fidget;
        public String lockscreen;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof FontVariations)) {
                return false;
            }
            FontVariations fontVariations = (FontVariations) obj;
            return Intrinsics.areEqual(this.lockscreen, fontVariations.lockscreen) && Intrinsics.areEqual(this.doze, fontVariations.doze) && Intrinsics.areEqual(this.chargeLockscreen, fontVariations.chargeLockscreen) && Intrinsics.areEqual(this.chargeDoze, fontVariations.chargeDoze) && Intrinsics.areEqual(this.fidget, fontVariations.fidget);
        }

        public final int hashCode() {
            return this.fidget.hashCode() + PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(this.lockscreen.hashCode() * 31, this.doze, 31), this.chargeLockscreen, 31), this.chargeDoze, 31);
        }

        public final String toString() {
            String str = this.lockscreen;
            String str2 = this.doze;
            String str3 = this.chargeLockscreen;
            String str4 = this.chargeDoze;
            String str5 = this.fidget;
            StringBuilder sbM = TrackGroup$$ExternalSyntheticOutline0.m("FontVariations(lockscreen=", str, ", doze=", str2, ", chargeLockscreen=");
            TriggerBasedInvalidationTracker$$ExternalSyntheticOutline0.m(sbM, str3, ", chargeDoze=", str4, ", fidget=");
            return MediaType$$ExternalSyntheticOutline0.m(sbM, str5, ")");
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.customization.clocks.view.DigitalClockTextView$animateCharge$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements Runnable {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ DigitalClockTextView this$0;

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            switch (this.$r8$classId) {
                case 0:
                    FlexClockTextView flexClockTextView = (FlexClockTextView) this.this$0;
                    TextAnimator textAnimator = flexClockTextView.textAnimator;
                    if (textAnimator == null) {
                        textAnimator = null;
                    }
                    FontVariations fontVariations = flexClockTextView.fontVariations;
                    textAnimator.setTextStyle(new TextAnimator.Style(!((flexClockTextView.dozeFraction > 0.0f ? 1 : (flexClockTextView.dozeFraction == 0.0f ? 0 : -1)) == 0) ? fontVariations.doze : fontVariations.lockscreen, null, null, 14), new TextAnimator.Animation(((FlexClockTextView) this.this$0).isAnimationEnabled, DigitalClockTextView.CHARGE_ANIMATION_DURATION, DigitalClockTextView.CHARGE_INTERPOLATOR, null, 18));
                    break;
                default:
                    DigitalClockTextView digitalClockTextView = this.this$0;
                    TextAnimator textAnimator2 = digitalClockTextView.textAnimator;
                    if (textAnimator2 == null) {
                        textAnimator2 = null;
                    }
                    textAnimator2.setTextStyle(new TextAnimator.Style(digitalClockTextView.fontVariations.lockscreen, null, null, 14), new TextAnimator.Animation(this.this$0.isAnimationEnabled, DigitalClockTextView.FIDGET_ANIMATION_DURATION, DigitalClockTextView.FIDGET_INTERPOLATOR, null, 18));
                    break;
            }
        }
    }

    static {
        String simpleName = Reflection.getOrCreateKotlinClass(DigitalClockTextView.class).getSimpleName();
        simpleName.getClass();
        TAG = simpleName;
        new Paint().setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        FIDGET_HAPTICS = VibrationEffect.startComposition().addPrimitive(2, 1.0f, 0).compose();
        CHARGE_ANIMATION_DURATION = 400L;
        CHARGE_INTERPOLATOR = new PathInterpolator(0.26873f, 0.0f, 0.45042f, 1.0f);
        AxisDefinition axisDefinition = GSFAxes.WEIGHT;
        AxisAnimation axisAnimation = new AxisAnimation(axisDefinition, 400.0f);
        AxisDefinition axisDefinition2 = GSFAxes.WIDTH;
        AxisAnimation axisAnimation2 = new AxisAnimation(axisDefinition2, 0.0f);
        AxisDefinition axisDefinition3 = GSFAxes.ROUND;
        AxisAnimation axisAnimation3 = new AxisAnimation(axisDefinition3, 0.0f);
        AxisDefinition axisDefinition4 = GSFAxes.SLANT;
        CHARGE_DISTS = Arrays.asList(axisAnimation, axisAnimation2, axisAnimation3, new AxisAnimation(axisDefinition4, 0.0f));
        AXIS_CHANGE_ANIMATION_DURATION = 400L;
        AXIS_CHANGE_INTERPOLATOR = Interpolators.EMPHASIZED;
        FIDGET_ANIMATION_DURATION = 250L;
        FIDGET_INTERPOLATOR = new PathInterpolator(0.26873f, 0.0f, 0.45042f, 1.0f);
        FIDGET_DISTS = Arrays.asList(new AxisAnimation(axisDefinition, 200.0f), new AxisAnimation(axisDefinition2, 10.0f), new AxisAnimation(axisDefinition3, 0.0f), new AxisAnimation(axisDefinition4, 0.0f));
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0027 A[PHI: r3
  0x0027: PHI (r3v7 java.lang.Float) = (r3v2 java.lang.Float), (r3v5 java.lang.Float) binds: [B:15:0x0025, B:22:0x0034] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void applyTextSize$default(com.android.systemui.customization.clocks.view.DigitalClockTextView r4, java.lang.Float r5) {
        /*
            r4.getClass()
            float r5 = r5.floatValue()
            r4.lastUnconstrainedTextSize = r5
            com.android.systemui.customization.clocks.FontTextStyle r0 = r4.textStyle
            r1 = 0
            if (r0 == 0) goto Lf
            goto L10
        Lf:
            r0 = r1
        L10:
            java.lang.Float r0 = r0.fontSizeScale
            r2 = 1065353216(0x3f800000, float:1.0)
            if (r0 == 0) goto L1b
            float r0 = r0.floatValue()
            goto L1c
        L1b:
            r0 = r2
        L1c:
            float r0 = r0 * r5
            com.android.systemui.customization.clocks.FontTextStyle r3 = r4.aodStyle
            if (r3 == 0) goto L22
            goto L23
        L22:
            r3 = r1
        L23:
            java.lang.Float r3 = r3.fontSizeScale
            if (r3 == 0) goto L2c
        L27:
            float r2 = r3.floatValue()
            goto L37
        L2c:
            com.android.systemui.customization.clocks.FontTextStyle r3 = r4.textStyle
            if (r3 == 0) goto L31
            goto L32
        L31:
            r3 = r1
        L32:
            java.lang.Float r3 = r3.fontSizeScale
            if (r3 == 0) goto L37
            goto L27
        L37:
            float r5 = r5 * r2
            r4.aodFontSizePx = r5
            r5 = 0
            int r2 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r2 <= 0) goto L5d
            r2 = 0
            r4.setTextSize(r2, r0)
            android.text.TextPaint r0 = r4.lockScreenPaint
            float r2 = r4.getTextSize()
            r0.setTextSize(r2)
            android.graphics.Rect r0 = com.android.systemui.customization.clocks.utils.PaintUtils.tempRect
            android.text.TextPaint r0 = r4.lockScreenPaint
            java.lang.CharSequence r2 = r4.getText()
            long r2 = com.android.systemui.customization.clocks.utils.PaintUtils.m965getTextBoundsiONtfk4(r0, r2)
            r4.textBounds = r2
            r4.updateAnimationTextBounds()
        L5d:
            long r2 = r4.textBounds
            com.android.systemui.plugins.keyguard.VRectF.m2493getHeightimpl(r2)
            android.text.TextPaint r0 = r4.lockScreenPaint
            r0.getStrokeWidth()
            android.text.TextPaint r0 = r4.lockScreenPaint
            r0.setStrokeWidth(r5)
            r4.recomputeMaxTextSize()
            com.android.systemui.animation.TextAnimator r5 = r4.textAnimator
            if (r5 == 0) goto L8b
            com.android.systemui.animation.TextAnimator$Style r0 = new com.android.systemui.animation.TextAnimator$Style
            android.text.TextPaint r4 = r4.lockScreenPaint
            float r4 = r4.getTextSize()
            java.lang.Float r4 = java.lang.Float.valueOf(r4)
            r2 = 13
            r0.<init>(r1, r4, r1, r2)
            java.lang.String r4 = com.android.systemui.animation.TextAnimator.TAG
            com.android.systemui.animation.TextAnimator$Animation r4 = com.android.systemui.animation.TextAnimator.Animation.DISABLED
            r5.setTextStyle(r0, r4)
        L8b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.customization.clocks.view.DigitalClockTextView.applyTextSize$default(com.android.systemui.customization.clocks.view.DigitalClockTextView, java.lang.Float):void");
    }

    public static ClockAxisStyle buildAnimationTargetVariation(List list, ClockAxisStyle clockAxisStyle) {
        Object next;
        Iterable<Map.Entry> items = clockAxisStyle.getItems();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(items, 10));
        for (Map.Entry entry : items) {
            String str = (String) entry.getKey();
            float fFloatValue = ((Number) entry.getValue()).floatValue();
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (Intrinsics.areEqual(((AxisAnimation) next).axisKey, str)) {
                    break;
                }
            }
            AxisAnimation axisAnimation = (AxisAnimation) next;
            if (axisAnimation != null) {
                fFloatValue += axisAnimation.distance * (fFloatValue > axisAnimation.midpoint ? -1 : 1);
            }
            arrayList.add(new Pair(str, Float.valueOf(fFloatValue)));
        }
        return new ClockAxisStyle(MapsKt.toMap(arrayList));
    }

    /* JADX INFO: renamed from: getInterpolatedTextBounds-qMwHgNY$default, reason: not valid java name */
    public static long m966getInterpolatedTextBoundsqMwHgNY$default(DigitalClockTextView digitalClockTextView) {
        TextAnimator textAnimator = digitalClockTextView.textAnimator;
        if (textAnimator == null) {
            textAnimator = null;
        }
        return digitalClockTextView.m969getInterpolatedTextBoundsqMwHgNY(textAnimator.textInterpolator.progress);
    }

    public final void animateCharge() {
        TextAnimator textAnimator = this.textAnimator;
        if (textAnimator != null) {
            ValueAnimator valueAnimator = textAnimator.animator;
            int i = 0;
            if (valueAnimator != null ? valueAnimator.isRunning() : false) {
                return;
            }
            ClockLogger logger = getLogger();
            logger.getClass();
            Logger.d$default(logger, "animateCharge()", null, 2, null);
            TextAnimator textAnimator2 = this.textAnimator;
            if (textAnimator2 == null) {
                textAnimator2 = null;
            }
            FontVariations fontVariations = this.fontVariations;
            TextAnimator.Style style = new TextAnimator.Style(!((this.dozeFraction > 0.0f ? 1 : (this.dozeFraction == 0.0f ? 0 : -1)) == 0) ? fontVariations.chargeDoze : fontVariations.chargeLockscreen, null, null, 14);
            boolean z = this.isAnimationEnabled;
            long j = CHARGE_ANIMATION_DURATION;
            PathInterpolator pathInterpolator = CHARGE_INTERPOLATOR;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(i);
            anonymousClass1.this$0 = (FlexClockTextView) this;
            VarHandle.storeStoreFence();
            textAnimator2.setTextStyle(style, new TextAnimator.Animation(z, j, pathInterpolator, anonymousClass1, 2));
        }
    }

    public final void animateDoze(boolean z, boolean z2) {
        if (this.textAnimator == null) {
            return;
        }
        ClockLogger logger = getLogger();
        logger.getClass();
        LogMessage logMessageObtain = logger.getBuffer().obtain(logger.getTag(), LogLevel.DEBUG, new ClockLogger$$ExternalSyntheticLambda0(4), null);
        logMessageObtain.setBool1(z);
        logMessageObtain.setBool2(z2);
        logger.getBuffer().commit(logMessageObtain);
        TextAnimator textAnimator = this.textAnimator;
        if (textAnimator == null) {
            textAnimator = null;
        }
        FontVariations fontVariations = this.fontVariations;
        TextAnimator.Style style = new TextAnimator.Style(z ? fontVariations.doze : fontVariations.lockscreen, Float.valueOf(z ? this.aodFontSizePx : this.lockScreenPaint.getTextSize()), Integer.valueOf(z ? this.aodColor : this.lockscreenColor), 8);
        boolean z3 = z2 && this.isAnimationEnabled;
        FontTextStyle fontTextStyle = this.aodStyle;
        if (fontTextStyle == null) {
            fontTextStyle = null;
        }
        textAnimator.setTextStyle(style, new TextAnimator.Animation(z3, fontTextStyle.transitionDuration, this.aodDozingInterpolator, null, 18));
        if (z2) {
            return;
        }
        requestLayout();
        ViewParent parent = getParent();
        FlexClockViewGroup flexClockViewGroup = parent instanceof FlexClockViewGroup ? (FlexClockViewGroup) parent : null;
        if (flexClockViewGroup != null) {
            flexClockViewGroup.requestLayout();
        }
    }

    /* JADX INFO: renamed from: animateFidget-wKagnMU, reason: not valid java name */
    public final boolean m967animateFidgetwKagnMU(long j, boolean z) {
        TextAnimator textAnimator = this.textAnimator;
        if (textAnimator != null) {
            ValueAnimator valueAnimator = textAnimator.animator;
            if (!(valueAnimator != null ? valueAnimator.isRunning() : false)) {
                int i = 1;
                if (z) {
                    if (getVisibility() != 0) {
                        getLogger().m963animateFidgetwKagnMU(j, true);
                        return false;
                    }
                    if (!VRectF.m2487containsaWL2NMY(m966getInterpolatedTextBoundsqMwHgNY$default(this), j)) {
                        getLogger().m963animateFidgetwKagnMU(j, true);
                        return false;
                    }
                }
                getLogger().m963animateFidgetwKagnMU(j, false);
                Vibrator vibrator = this.clockCtx.vibrator;
                if (vibrator != null) {
                    vibrator.vibrate(FIDGET_HAPTICS);
                }
                TextAnimator textAnimator2 = this.textAnimator;
                if (textAnimator2 == null) {
                    textAnimator2 = null;
                }
                TextAnimator.Style style = new TextAnimator.Style(this.fontVariations.fidget, null, null, 14);
                boolean z2 = this.isAnimationEnabled;
                long j2 = FIDGET_ANIMATION_DURATION;
                PathInterpolator pathInterpolator = FIDGET_INTERPOLATOR;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(i);
                anonymousClass1.this$0 = this;
                VarHandle.storeStoreFence();
                textAnimator2.setTextStyle(style, new TextAnimator.Animation(z2, j2, pathInterpolator, anonymousClass1, 2));
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: computeMeasuredSize-TBZEFW4, reason: not valid java name */
    public final long m968computeMeasuredSizeTBZEFW4(int i, int i2, long j) {
        float fM2498getWidthimpl;
        float strokeWidth;
        long jM2353constructorimpl = VPoint.m2353constructorimpl(View.MeasureSpec.getMode(i), View.MeasureSpec.getMode(i2));
        if (VPoint.m2361getXimpl(jM2353constructorimpl) == 1073741824) {
            fM2498getWidthimpl = View.MeasureSpec.getSize(i);
        } else {
            fM2498getWidthimpl = VRectF.m2498getWidthimpl(j) + (this.lockScreenPaint.getStrokeWidth() * 2);
        }
        if (VPoint.m2362getYimpl(jM2353constructorimpl) == 1073741824) {
            strokeWidth = View.MeasureSpec.getSize(i2);
        } else {
            strokeWidth = (this.lockScreenPaint.getStrokeWidth() * 2) + VRectF.m2493getHeightimpl(j);
        }
        return VPointF.m2400constructorimpl(fM2498getWidthimpl, strokeWidth);
    }

    /* JADX INFO: renamed from: getInterpolatedTextBounds-qMwHgNY, reason: not valid java name */
    public final long m969getInterpolatedTextBoundsqMwHgNY(float f) {
        if (f <= 0.0f) {
            return this.prevTextBounds;
        }
        TextAnimator textAnimator = this.textAnimator;
        if (textAnimator == null) {
            textAnimator = null;
        }
        ValueAnimator valueAnimator = textAnimator.animator;
        if (!(valueAnimator != null ? valueAnimator.isRunning() : false) || f >= 1.0f) {
            return this.targetTextBounds;
        }
        return VRectF.m2481constructorimpl(MathUtils.lerp(VRectF.m2494getLeftimpl(this.prevTextBounds), VRectF.m2494getLeftimpl(this.targetTextBounds), f), MathUtils.lerp(VRectF.m2497getTopimpl(this.prevTextBounds), VRectF.m2497getTopimpl(this.targetTextBounds), f), MathUtils.lerp(VRectF.m2495getRightimpl(this.prevTextBounds), VRectF.m2495getRightimpl(this.targetTextBounds), f), MathUtils.lerp(VRectF.m2491getBottomimpl(this.prevTextBounds), VRectF.m2491getBottomimpl(this.targetTextBounds), f));
    }

    public final ClockLogger getLogger() {
        ClockLogger clockLogger = this.logger;
        if (clockLogger != null) {
            return clockLogger;
        }
        LogcatOnlyMessageBuffer logcatOnlyMessageBuffer = ClockLogger.DEFAULT_MESSAGE_BUFFER;
        return ClockLogger.INIT_LOGGER;
    }

    @Override // android.view.View
    public final void invalidate() {
        getLogger().invalidate();
        super.invalidate();
        ViewParent parent = getParent();
        FlexClockViewGroup flexClockViewGroup = parent instanceof FlexClockViewGroup ? (FlexClockViewGroup) parent : null;
        if (flexClockViewGroup != null) {
            flexClockViewGroup.invalidate();
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        float fM2494getLeftimpl;
        float fM2497getTopimpl;
        float fM2491getBottomimpl;
        float fM2415getYimpl;
        float fM2495getRightimpl;
        float fM2414getXimpl;
        ClockLogger logger = getLogger();
        TextAnimator textAnimator = this.textAnimator;
        if (textAnimator == null) {
            textAnimator = null;
        }
        String str = textAnimator.textInterpolator.shapedText;
        logger.getClass();
        int i = 0;
        LogMessage logMessageObtain = logger.getBuffer().obtain(logger.getTag(), LogLevel.DEBUG, new ClockLogger$$ExternalSyntheticLambda0(i), null);
        if (str == null) {
            str = "";
        }
        logMessageObtain.setStr1(str);
        logger.getBuffer().commit(logMessageObtain);
        TextAnimator textAnimator2 = this.textAnimator;
        if (textAnimator2 == null) {
            textAnimator2 = null;
        }
        float f = textAnimator2.textInterpolator.progress;
        long jM969getInterpolatedTextBoundsqMwHgNY = m969getInterpolatedTextBoundsqMwHgNY(f);
        if (!Intrinsics.areEqual(f, this.drawnProgress)) {
            this.drawnProgress = Float.valueOf(f);
            long jM968computeMeasuredSizeTBZEFW4 = m968computeMeasuredSizeTBZEFW4(getMeasuredWidthAndState(), getMeasuredHeightAndState(), jM969getInterpolatedTextBoundsqMwHgNY);
            m970setInterpolatedSizeapCf4as(getMeasuredWidthAndState(), getMeasuredHeightAndState(), jM968computeMeasuredSizeTBZEFW4);
            ViewParent parent = getParent();
            FlexClockViewGroup flexClockViewGroup = parent instanceof FlexClockViewGroup ? (FlexClockViewGroup) parent : null;
            if (flexClockViewGroup != null) {
                flexClockViewGroup.getMeasuredWidthAndState();
                flexClockViewGroup.getMeasuredHeightAndState();
                flexClockViewGroup.updateMeasuredSize(false);
                flexClockViewGroup.updateLocation();
            } else {
                int iOrdinal = this.horizontalAlignment.resolveXAlignment(this).ordinal();
                if (iOrdinal != 0) {
                    if (iOrdinal == 1) {
                        fM2495getRightimpl = VRectF.m2495getRightimpl(this.layoutBounds);
                        fM2414getXimpl = VPointF.m2414getXimpl(jM968computeMeasuredSizeTBZEFW4);
                    } else {
                        if (iOrdinal != 2) {
                            throw new NoWhenBranchMatchedException();
                        }
                        fM2495getRightimpl = VPointF.m2414getXimpl(VRectF.m2492getCenterksJYWW8(this.layoutBounds));
                        fM2414getXimpl = VPointF.m2414getXimpl(jM968computeMeasuredSizeTBZEFW4) / 2.0f;
                    }
                    fM2494getLeftimpl = fM2495getRightimpl - fM2414getXimpl;
                } else {
                    fM2494getLeftimpl = VRectF.m2494getLeftimpl(this.layoutBounds);
                }
                int iOrdinal2 = this.verticalAlignment.ordinal();
                if (iOrdinal2 != 0) {
                    if (iOrdinal2 == 1) {
                        fM2491getBottomimpl = VRectF.m2491getBottomimpl(this.layoutBounds);
                        fM2415getYimpl = VPointF.m2415getYimpl(jM968computeMeasuredSizeTBZEFW4);
                    } else {
                        if (iOrdinal2 != 2 && iOrdinal2 != 3) {
                            throw new NoWhenBranchMatchedException();
                        }
                        fM2491getBottomimpl = VPointF.m2415getYimpl(VRectF.m2492getCenterksJYWW8(this.layoutBounds));
                        float fM2415getYimpl2 = VPointF.m2415getYimpl(jM968computeMeasuredSizeTBZEFW4);
                        fM2415getYimpl = fM2415getYimpl2 / 2.0f;
                    }
                    fM2497getTopimpl = fM2491getBottomimpl - fM2415getYimpl;
                } else {
                    fM2497getTopimpl = VRectF.m2497getTopimpl(this.layoutBounds);
                }
                long jM2507fromTopLeftxhIAdCI = VRectF.Companion.m2507fromTopLeftxhIAdCI(VPointF.m2400constructorimpl(fM2494getLeftimpl, fM2497getTopimpl), jM968computeMeasuredSizeTBZEFW4);
                setFrame(MathKt.roundToInt(VRectF.m2494getLeftimpl(jM2507fromTopLeftxhIAdCI)), MathKt.roundToInt(VRectF.m2497getTopimpl(jM2507fromTopLeftxhIAdCI)), MathKt.roundToInt(VRectF.m2495getRightimpl(jM2507fromTopLeftxhIAdCI)), MathKt.roundToInt(VRectF.m2491getBottomimpl(jM2507fromTopLeftxhIAdCI)));
                Function1 function1 = this.onViewBoundsChanged;
                if (function1 != null) {
                    function1.invoke(VRectF.m2480boximpl(jM2507fromTopLeftxhIAdCI));
                }
                ClockLogger logger2 = getLogger();
                LogMessage logMessageObtain2 = logger2.getBuffer().obtain(logger2.getTag(), LogLevel.DEBUG, new DigitalClockTextView$$ExternalSyntheticLambda1(i), null);
                logMessageObtain2.setLong1(VRectF.m2500toLongimpl(jM2507fromTopLeftxhIAdCI));
                logger2.getBuffer().commit(logMessageObtain2);
                VRectF.m2480boximpl(jM2507fromTopLeftxhIAdCI);
            }
        }
        DigitalClockTextView$$ExternalSyntheticLambda0 digitalClockTextView$$ExternalSyntheticLambda0 = new DigitalClockTextView$$ExternalSyntheticLambda0();
        digitalClockTextView$$ExternalSyntheticLambda0.f$0 = this;
        digitalClockTextView$$ExternalSyntheticLambda0.f$1 = canvas;
        digitalClockTextView$$ExternalSyntheticLambda0.f$2 = jM969getInterpolatedTextBoundsqMwHgNY;
        VarHandle.storeStoreFence();
        int iSave = canvas.save();
        digitalClockTextView$$ExternalSyntheticLambda0.invoke(canvas);
        canvas.restoreToCount(iSave);
    }

    @Override // android.widget.TextView, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        getLogger().onLayout(z, i, i2, i3, i4);
        this.layoutBounds = VRectF.m2481constructorimpl(i, i2, i3, i4);
    }

    @Override // android.widget.TextView, android.view.View
    public final void onMeasure(int i, int i2) {
        getLogger().onMeasure(i, i2);
        super.onMeasure(i, i2);
        Layout layout = getLayout();
        if (layout != null) {
            TextAnimator textAnimator = this.textAnimator;
            if (textAnimator == null) {
                this.textAnimator = new TextAnimator(layout, this.typefaceCache, this.animatorListener);
                setInterpolatorPaint();
            } else {
                textAnimator.updateLayout(layout, -1.0f);
            }
            this.measuredBaseline = layout.getLineBaseline(0);
        } else {
            Thread threadCurrentThread = Thread.currentThread();
            Log.wtf(TAG, "TextView.getLayout() is null after measure! currentThread=" + threadCurrentThread + "; initThread=" + this.initThread);
        }
        m970setInterpolatedSizeapCf4as(i, i2, m968computeMeasuredSizeTBZEFW4(i, i2, m966getInterpolatedTextBoundsqMwHgNY$default(this)));
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (super.onTouchEvent(motionEvent)) {
            return true;
        }
        if (motionEvent.getAction() != 0) {
            return false;
        }
        long jM2400constructorimpl = VPointF.m2400constructorimpl(motionEvent.getX(), motionEvent.getY());
        ViewParent parent = getParent();
        FlexClockViewGroup flexClockViewGroup = parent instanceof FlexClockViewGroup ? (FlexClockViewGroup) parent : null;
        return flexClockViewGroup != null ? flexClockViewGroup.m2566animateFidgetwKagnMU(jM2400constructorimpl, false) : m967animateFidgetwKagnMU(jM2400constructorimpl, false);
    }

    public final void recomputeMaxTextSize() {
        long jM2496getSizeksJYWW8;
        this.maxSingleDigitSize = VPointF.m2402constructorimpl(-1);
        for (int i = 0; i < 10; i++) {
            Rect rect = PaintUtils.tempRect;
            this.maxSingleDigitSize = VPointF.Companion.m2443maxGUw2cu0(this.maxSingleDigitSize, VRectF.m2496getSizeksJYWW8(PaintUtils.m965getTextBoundsiONtfk4(this.lockScreenPaint, String.valueOf(i))));
        }
        this.maxSingleDigitSize = VPointF.m2424plusP4Swj8A(this.maxSingleDigitSize, this.lockScreenPaint.getStrokeWidth() * 2);
        int id = getId();
        ClockViewIds clockViewIds = ClockViewIds.INSTANCE;
        if (id == clockViewIds.getHOUR_FIRST_DIGIT() || id == clockViewIds.getHOUR_SECOND_DIGIT() || id == clockViewIds.getMINUTE_FIRST_DIGIT() || id == clockViewIds.getMINUTE_SECOND_DIGIT()) {
            jM2496getSizeksJYWW8 = this.maxSingleDigitSize;
        } else if (id == clockViewIds.getHOUR_DIGIT_PAIR() || id == clockViewIds.getMINUTE_DIGIT_PAIR()) {
            Rect rect2 = PaintUtils.tempRect;
            jM2496getSizeksJYWW8 = VRectF.m2496getSizeksJYWW8(PaintUtils.m965getTextBoundsiONtfk4(this.lockScreenPaint, "00"));
        } else if (id == clockViewIds.getTIME_FULL_FORMAT()) {
            Rect rect3 = PaintUtils.tempRect;
            jM2496getSizeksJYWW8 = VRectF.m2496getSizeksJYWW8(PaintUtils.m965getTextBoundsiONtfk4(this.lockScreenPaint, "00:00"));
        } else {
            jM2496getSizeksJYWW8 = VPointF.m2402constructorimpl(-1);
        }
        this.maxSize = jM2496getSizeksJYWW8;
        Function1 function1 = this.onViewMaxSizeChanged;
        if (function1 != null) {
            function1.invoke(VPointF.m2396boximpl(jM2496getSizeksJYWW8));
        }
    }

    @Override // android.view.View
    public final void setAlpha(float f) {
        getLogger().setAlpha(f);
        super.setAlpha(f);
    }

    /* JADX INFO: renamed from: setInterpolatedSize-apCf4as, reason: not valid java name */
    public final void m970setInterpolatedSizeapCf4as(int i, int i2, long j) {
        long jM2353constructorimpl = VPoint.m2353constructorimpl(View.MeasureSpec.getMode(i), View.MeasureSpec.getMode(i2));
        setMeasuredDimension(View.MeasureSpec.makeMeasureSpec(MathKt.roundToInt(VPointF.m2414getXimpl(j)), VPoint.m2361getXimpl(jM2353constructorimpl)), View.MeasureSpec.makeMeasureSpec(MathKt.roundToInt(VPointF.m2415getYimpl(j)), VPoint.m2362getYimpl(jM2353constructorimpl)));
        ClockLogger logger = getLogger();
        DigitalClockTextView$$ExternalSyntheticLambda1 digitalClockTextView$$ExternalSyntheticLambda1 = new DigitalClockTextView$$ExternalSyntheticLambda1(1);
        LogMessage logMessageObtain = logger.getBuffer().obtain(logger.getTag(), LogLevel.DEBUG, digitalClockTextView$$ExternalSyntheticLambda1, null);
        logMessageObtain.setLong1(VPointF.m2432toLongimpl(j));
        logMessageObtain.setLong2(VPoint.m2376toLongimpl(jM2353constructorimpl));
        logger.getBuffer().commit(logMessageObtain);
    }

    public final void setInterpolatorPaint() {
        TextAnimator textAnimator = this.textAnimator;
        if (textAnimator != null) {
            textAnimator.textInterpolator.targetPaint.set(this.lockScreenPaint);
            TextAnimator textAnimator2 = this.textAnimator;
            if (textAnimator2 == null) {
                textAnimator2 = null;
            }
            textAnimator2.textInterpolator.onTargetPaintModified();
            TextAnimator textAnimator3 = this.textAnimator;
            (textAnimator3 != null ? textAnimator3 : null).setTextStyle(new TextAnimator.Style(this.fontVariations.lockscreen, Float.valueOf(this.lockScreenPaint.getTextSize()), Integer.valueOf(this.lockscreenColor), 8), TextAnimator.Animation.DISABLED);
        }
    }

    @Override // android.view.View
    public final void setVisibility(int i) {
        getLogger().setVisibility(i);
        super.setVisibility(i);
    }

    public final void updateAnimationTextBounds() {
        this.drawnProgress = null;
        TextAnimator textAnimator = this.textAnimator;
        if (textAnimator == null) {
            long j = this.textBounds;
            this.prevTextBounds = j;
            this.targetTextBounds = j;
        } else {
            Rect rect = PaintUtils.tempRect;
            this.prevTextBounds = PaintUtils.m965getTextBoundsiONtfk4(textAnimator.textInterpolator.basePaint, getText());
            TextAnimator textAnimator2 = this.textAnimator;
            this.targetTextBounds = PaintUtils.m965getTextBoundsiONtfk4((textAnimator2 != null ? textAnimator2 : null).textInterpolator.targetPaint, getText());
        }
    }

    public final void updateAxes(ClockAxisStyle clockAxisStyle, boolean z) {
        this.fontVariations = FlexClockTextView.buildFontVariations(clockAxisStyle, clockAxisStyle.copyWith(((FlexClockTextView) this).getFixedAodAxes()));
        ClockLogger logger = getLogger();
        FontVariations fontVariations = this.fontVariations;
        String str = fontVariations.lockscreen;
        String str2 = fontVariations.doze;
        logger.getClass();
        LogMessage logMessageObtain = logger.getBuffer().obtain(logger.getTag(), LogLevel.INFO, new ClockLogger$$ExternalSyntheticLambda0(8), null);
        logMessageObtain.setStr1(str);
        logMessageObtain.setStr2(str2);
        logMessageObtain.setBool1(z);
        logger.getBuffer().commit(logMessageObtain);
        this.lockScreenPaint.setTypeface(this.typefaceCache.getTypefaceForVariant(this.fontVariations.lockscreen));
        setTypeface(this.lockScreenPaint.getTypeface());
        Rect rect = PaintUtils.tempRect;
        this.textBounds = PaintUtils.m965getTextBoundsiONtfk4(this.lockScreenPaint, getText());
        updateAnimationTextBounds();
        TextAnimator textAnimator = this.textAnimator;
        if (textAnimator == null) {
            textAnimator = null;
        }
        textAnimator.setTextStyle(new TextAnimator.Style(this.fontVariations.lockscreen, null, null, 14), new TextAnimator.Animation(z && this.isAnimationEnabled, AXIS_CHANGE_ANIMATION_DURATION, AXIS_CHANGE_INTERPOLATOR, null, 18));
        measure(0, 0);
        recomputeMaxTextSize();
        requestLayout();
        invalidate();
    }

    public final void updateColor(int i, int i2) {
        this.lockscreenColor = i;
        this.aodColor = i2;
        this.lockScreenPaint.setColor(i);
        if (this.dozeFraction < 1.0f) {
            TextAnimator textAnimator = this.textAnimator;
            if (textAnimator == null) {
                textAnimator = null;
            }
            TextAnimator.Style style = new TextAnimator.Style(null, null, Integer.valueOf(i), 11);
            String str = TextAnimator.TAG;
            textAnimator.setTextStyle(style, TextAnimator.Animation.DISABLED);
        }
        invalidate();
    }

    public static /* synthetic */ void getFontSizeAdjustFactor$annotations() {
    }

    public static /* synthetic */ void getTextAnimator$annotations() {
    }
}
