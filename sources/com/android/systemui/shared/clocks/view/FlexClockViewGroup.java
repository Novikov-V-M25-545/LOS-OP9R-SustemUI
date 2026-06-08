package com.android.systemui.shared.clocks.view;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.icu.text.NumberFormat;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import androidx.core.view.ViewGroupKt;
import com.android.app.animation.Interpolators;
import com.android.systemui.customization.clocks.ClockLogger;
import com.android.systemui.customization.clocks.ClockLogger$$ExternalSyntheticLambda0;
import com.android.systemui.customization.clocks.DigitTranslateAnimator;
import com.android.systemui.customization.clocks.DigitTranslateAnimator$bounceAnimator$1$1;
import com.android.systemui.customization.clocks.R$dimen;
import com.android.systemui.log.LogcatOnlyMessageBuffer;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.log.core.Logger;
import com.android.systemui.plugins.keyguard.VPointF;
import com.android.systemui.plugins.keyguard.VRectF;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockViewIds;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.math.MathKt;
import kotlin.sequences.SequencesKt;
import kotlin.sequences.SequencesKt___SequencesKt$$ExternalSyntheticLambda0;
import kotlin.sequences.TransformingSequence;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class FlexClockViewGroup extends ViewGroup {
    public static final Set NON_MONO_VERTICAL_NUMERIC_LINE_SPACING_LANGUAGES;
    public static final float STEP_ANIMATION_TIME;
    public static final List STEP_LEFT_DELAYS;
    public static final List STEP_RIGHT_DELAYS;
    public List _childViews;
    public long aodTranslate;
    public Map digitOffsets;
    public float dozeFraction;
    public boolean isAnimationEnabled;
    public boolean isDozeReadyToAnimate;
    public boolean isReactiveTouchInteractionEnabled;
    public long layoutBounds;
    public long lockscreenTranslate;
    public ClockLogger logger;
    public long maxChildSize;
    public FlexClockViewGroup$$ExternalSyntheticLambda1 onAnimateDoze;
    public Function1 onViewBoundsChanged;
    public Function1 onViewMaxSizeChanged;
    public static final Interpolator STEP_INTERPOLATOR = Interpolators.EMPHASIZED;
    public static final float STEP_DIGIT_DELAY = 0.033f;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public abstract class Companion {
        /* JADX INFO: renamed from: updateDirectionalTargetTranslate-3VAJFok, reason: not valid java name */
        public static long m2567updateDirectionalTargetTranslate3VAJFok(int i, long j) {
            ClockViewIds clockViewIds = ClockViewIds.INSTANCE;
            return VPointF.m2431timesity_Jpo(j, i == clockViewIds.getHOUR_FIRST_DIGIT() ? VPointF.m2404constructorimpl(-1, -1) : i == clockViewIds.getHOUR_SECOND_DIGIT() ? VPointF.m2404constructorimpl(1, -1) : i == clockViewIds.getMINUTE_FIRST_DIGIT() ? VPointF.m2404constructorimpl(-1, 1) : i == clockViewIds.getMINUTE_SECOND_DIGIT() ? VPointF.m2404constructorimpl(1, 1) : i == clockViewIds.getHOUR_DIGIT_PAIR() ? VPointF.m2404constructorimpl(-1, -1) : i == clockViewIds.getMINUTE_DIGIT_PAIR() ? VPointF.m2404constructorimpl(-1, 1) : VPointF.m2404constructorimpl(1, 1));
        }
    }

    static {
        List listAsList = Arrays.asList(0, 1, 2, 3);
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listAsList, 10));
        Iterator it = listAsList.iterator();
        while (it.hasNext()) {
            arrayList.add(Float.valueOf(((Number) it.next()).intValue() * STEP_DIGIT_DELAY));
        }
        STEP_LEFT_DELAYS = arrayList;
        List listAsList2 = Arrays.asList(1, 0, 3, 2);
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listAsList2, 10));
        Iterator it2 = listAsList2.iterator();
        while (it2.hasNext()) {
            arrayList2.add(Float.valueOf(((Number) it2.next()).intValue() * STEP_DIGIT_DELAY));
        }
        STEP_RIGHT_DELAYS = arrayList2;
        Iterator it3 = STEP_LEFT_DELAYS.iterator();
        if (!it3.hasNext()) {
            throw new NoSuchElementException();
        }
        float fFloatValue = ((Number) it3.next()).floatValue();
        while (it3.hasNext()) {
            fFloatValue = Math.max(fFloatValue, ((Number) it3.next()).floatValue());
        }
        STEP_ANIMATION_TIME = 1.0f - fFloatValue;
        NON_MONO_VERTICAL_NUMERIC_LINE_SPACING_LANGUAGES = Collections.singleton("my");
    }

    public static final void animateDoze$executeDozeAnimation(FlexClockViewGroup flexClockViewGroup, boolean z, boolean z2) {
        Iterator it = flexClockViewGroup.getChildViews().iterator();
        while (it.hasNext()) {
            ((FlexClockTextView) it.next()).animateDoze(z, z2);
        }
        if (VPointF.m2414getXimpl(flexClockViewGroup.maxChildSize) < 0.0f || VPointF.m2415getYimpl(flexClockViewGroup.maxChildSize) < 0.0f) {
            flexClockViewGroup.measure(0, 0);
        }
        Iterator it2 = flexClockViewGroup.getChildViews().iterator();
        while (it2.hasNext()) {
            DigitTranslateAnimator digitTranslateAnimator = ((FlexClockTextView) it2.next()).digitTranslateAnimator;
            if (digitTranslateAnimator != null) {
                if (z) {
                    DigitTranslateAnimator.m964animatePositionu3Bl9h0$default(digitTranslateAnimator, z2 && flexClockViewGroup.isAnimationEnabled, 800L, Interpolators.EMPHASIZED, Companion.m2567updateDirectionalTargetTranslate3VAJFok(flexClockViewGroup.getId(), flexClockViewGroup.aodTranslate), null, 2);
                } else {
                    DigitTranslateAnimator.m964animatePositionu3Bl9h0$default(digitTranslateAnimator, z2 && flexClockViewGroup.isAnimationEnabled, 800L, Interpolators.EMPHASIZED, Companion.m2567updateDirectionalTargetTranslate3VAJFok(flexClockViewGroup.getId(), flexClockViewGroup.lockscreenTranslate), null, 34);
                }
            }
        }
    }

    public static void updateLocale(Locale locale) {
        Set set = NON_MONO_VERTICAL_NUMERIC_LINE_SPACING_LANGUAGES;
        if ((set instanceof Collection) && set.isEmpty()) {
            return;
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            long j = 1234567890;
            if (Intrinsics.areEqual(NumberFormat.getInstance(locale).format(j), NumberFormat.getInstance(Locale.forLanguageTag((String) it.next())).format(j))) {
                return;
            }
        }
    }

    /* JADX INFO: renamed from: animateFidget-wKagnMU, reason: not valid java name */
    public final boolean m2566animateFidgetwKagnMU(long j, boolean z) {
        if (z) {
            if (getVisibility() != 0) {
                getLogger().m963animateFidgetwKagnMU(j, true);
                return false;
            }
            if (!VRectF.m2487containsaWL2NMY(VRectF.m2481constructorimpl(getLeft(), getTop(), getRight(), getBottom()), j)) {
                getLogger().m963animateFidgetwKagnMU(j, true);
                return false;
            }
        }
        Iterator it = getChildViews().iterator();
        while (it.hasNext()) {
            ((FlexClockTextView) it.next()).m967animateFidgetwKagnMU(j, false);
        }
        return true;
    }

    public final List getChildViews() {
        List list = this._childViews;
        if (list != null) {
            return list;
        }
        List list2 = SequencesKt.toList(SequencesKt.filterNot(new TransformingSequence(ViewGroupKt.getChildren(this), new FlexClockViewGroup$$ExternalSyntheticLambda0()), new SequencesKt___SequencesKt$$ExternalSyntheticLambda0()));
        this._childViews = list2;
        return list2;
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
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        ClockLogger logger = getLogger();
        logger.getClass();
        Logger.d$default(logger, "onDraw()", null, 2, null);
        for (FlexClockTextView flexClockTextView : getChildViews()) {
            int iSave = canvas.save();
            canvas.translate(((Number) this.digitOffsets.getOrDefault(Integer.valueOf(flexClockTextView.getId()), Float.valueOf(0.0f))).floatValue(), 0.0f);
            canvas.translate(flexClockTextView.getLeft(), flexClockTextView.getTop());
            flexClockTextView.draw(canvas);
            canvas.restoreToCount(iSave);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        getLogger().onLayout(z, i, i2, i3, i4);
        this.layoutBounds = VRectF.m2481constructorimpl(i, i2, i3, i4);
        updateChildFrames(true);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        getLogger().onMeasure(i, i2);
        updateMeasuredSize(true);
        this.isDozeReadyToAnimate = true;
        FlexClockViewGroup$$ExternalSyntheticLambda1 flexClockViewGroup$$ExternalSyntheticLambda1 = this.onAnimateDoze;
        if (flexClockViewGroup$$ExternalSyntheticLambda1 != null) {
            flexClockViewGroup$$ExternalSyntheticLambda1.invoke();
        }
        this.onAnimateDoze = null;
    }

    @Override // android.view.ViewGroup
    public final void onViewAdded(View view) {
        if (view == null) {
            return;
        }
        ClockLogger logger = getLogger();
        logger.getClass();
        LogMessage logMessageObtain = logger.getBuffer().obtain(logger.getTag(), LogLevel.DEBUG, new ClockLogger$$ExternalSyntheticLambda0(5), null);
        String simpleName = Reflection.getOrCreateKotlinClass(view.getClass()).getSimpleName();
        simpleName.getClass();
        logMessageObtain.setStr1(simpleName);
        logMessageObtain.setInt1(view.getId());
        logger.getBuffer().commit(logMessageObtain);
        super.onViewAdded(view);
        FlexClockTextView flexClockTextView = view instanceof FlexClockTextView ? (FlexClockTextView) view : null;
        if (flexClockTextView != null) {
            FlexClockViewGroup$onViewAdded$1$1 flexClockViewGroup$onViewAdded$1$1 = new FlexClockViewGroup$onViewAdded$1$1(0);
            flexClockViewGroup$onViewAdded$1$1.this$0 = this;
            VarHandle.storeStoreFence();
            final DigitTranslateAnimator digitTranslateAnimator = new DigitTranslateAnimator();
            digitTranslateAnimator.updateCallback = flexClockViewGroup$onViewAdded$1$1;
            VPointF.Companion companion = VPointF.Companion;
            digitTranslateAnimator.currentTranslation = companion.m2442getZEROksJYWW8();
            digitTranslateAnimator.baseTranslation = companion.m2442getZEROksJYWW8();
            digitTranslateAnimator.targetTranslation = companion.m2442getZEROksJYWW8();
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f);
            DigitTranslateAnimator$bounceAnimator$1$1 digitTranslateAnimator$bounceAnimator$1$1 = new DigitTranslateAnimator$bounceAnimator$1$1();
            digitTranslateAnimator$bounceAnimator$1$1.this$0 = digitTranslateAnimator;
            VarHandle.storeStoreFence();
            valueAnimatorOfFloat.addUpdateListener(digitTranslateAnimator$bounceAnimator$1$1);
            valueAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.android.systemui.customization.clocks.DigitTranslateAnimator$bounceAnimator$1$2
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animator) {
                    DigitTranslateAnimator digitTranslateAnimator2 = digitTranslateAnimator;
                    digitTranslateAnimator2.baseTranslation = digitTranslateAnimator2.currentTranslation;
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    DigitTranslateAnimator digitTranslateAnimator2 = digitTranslateAnimator;
                    digitTranslateAnimator2.baseTranslation = digitTranslateAnimator2.currentTranslation;
                }
            });
            digitTranslateAnimator.bounceAnimator = valueAnimatorOfFloat;
            VarHandle.storeStoreFence();
            flexClockTextView.digitTranslateAnimator = digitTranslateAnimator;
            FlexClockViewGroup$onViewAdded$1$1 flexClockViewGroup$onViewAdded$1$12 = new FlexClockViewGroup$onViewAdded$1$1(1);
            flexClockViewGroup$onViewAdded$1$12.this$0 = this;
            VarHandle.storeStoreFence();
            flexClockTextView.onViewMaxSizeChanged = flexClockViewGroup$onViewAdded$1$12;
        }
        view.setWillNotDraw(true);
        this._childViews = null;
    }

    @Override // android.view.ViewGroup
    public final void onViewRemoved(View view) {
        super.onViewRemoved(view);
        this._childViews = null;
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        ClockLogger logger = getLogger();
        View view = logger.view;
        if (view != null && !view.isLayoutRequested()) {
            Logger.d$default(logger, "requestLayout()", null, 2, null);
        }
        super.requestLayout();
    }

    @Override // android.view.View
    public final void setAlpha(float f) {
        getLogger().setAlpha(f);
        super.setAlpha(f);
    }

    @Override // android.view.View
    public final void setVisibility(int i) {
        getLogger().setVisibility(i);
        super.setVisibility(i);
    }

    public final void updateChildFrames(boolean z) {
        int dimensionPixelSize = getContext().getResources().getDimensionPixelSize(R$dimen.clock_vertical_digit_buffer);
        for (FlexClockTextView flexClockTextView : getChildViews()) {
            long j = this.maxChildSize;
            int id = flexClockTextView.getId();
            ClockViewIds clockViewIds = ClockViewIds.INSTANCE;
            long jM2400constructorimpl = (id == clockViewIds.getHOUR_DIGIT_PAIR() || id == clockViewIds.getHOUR_FIRST_DIGIT()) ? VPointF.Companion.m2442getZEROksJYWW8() : id == clockViewIds.getHOUR_SECOND_DIGIT() ? VPointF.m2400constructorimpl(VPointF.m2414getXimpl(j), 0.0f) : (id == clockViewIds.getMINUTE_DIGIT_PAIR() || id == clockViewIds.getMINUTE_FIRST_DIGIT()) ? VPointF.m2400constructorimpl(0.0f, VPointF.m2415getYimpl(j) + dimensionPixelSize) : id == clockViewIds.getMINUTE_SECOND_DIGIT() ? VPointF.m2400constructorimpl(VPointF.m2414getXimpl(j), VPointF.m2415getYimpl(j) + dimensionPixelSize) : VPointF.Companion.m2442getZEROksJYWW8();
            long jM2404constructorimpl = VPointF.m2404constructorimpl(flexClockTextView.getMeasuredWidth(), flexClockTextView.getMeasuredHeight());
            long jM2427plusity_Jpo = VPointF.m2427plusity_Jpo(VPointF.m2427plusity_Jpo(jM2400constructorimpl, VPointF.m2395absksJYWW8(this.aodTranslate)), VPointF.m2400constructorimpl((getChildViews().size() < 4 ? getMeasuredWidth() / 2.0f : getMeasuredWidth() / 4.0f) - (VPointF.m2414getXimpl(jM2404constructorimpl) / 2.0f), 0.0f));
            (z ? new FlexClockViewGroup$updateChildFrames$1$setPos$1(4, flexClockTextView, FlexClockTextView.class, "layout", "layout(IIII)V", 0) : new FlexClockViewGroup$updateChildFrames$1$setPos$2(4, flexClockTextView, FlexClockTextView.class, "setLeftTopRightBottom", "setLeftTopRightBottom(IIII)V", 0)).invoke(Integer.valueOf(MathKt.roundToInt(VPointF.m2414getXimpl(jM2427plusity_Jpo))), Integer.valueOf(MathKt.roundToInt(VPointF.m2415getYimpl(jM2427plusity_Jpo))), Integer.valueOf(MathKt.roundToInt(VPointF.m2414getXimpl(jM2404constructorimpl) + VPointF.m2414getXimpl(jM2427plusity_Jpo))), Integer.valueOf(MathKt.roundToInt(VPointF.m2415getYimpl(jM2404constructorimpl) + VPointF.m2415getYimpl(jM2427plusity_Jpo))));
        }
    }

    public final void updateLocation() {
        long jM2505fromCenterxhIAdCI = VRectF.Companion.m2505fromCenterxhIAdCI(VRectF.m2492getCenterksJYWW8(this.layoutBounds), VPointF.m2404constructorimpl(getMeasuredWidth(), getMeasuredHeight()));
        setFrame(MathKt.roundToInt(VRectF.m2494getLeftimpl(jM2505fromCenterxhIAdCI)), MathKt.roundToInt(VRectF.m2497getTopimpl(jM2505fromCenterxhIAdCI)), MathKt.roundToInt(VRectF.m2495getRightimpl(jM2505fromCenterxhIAdCI)), MathKt.roundToInt(VRectF.m2491getBottomimpl(jM2505fromCenterxhIAdCI)));
        updateChildFrames(false);
        Function1 function1 = this.onViewBoundsChanged;
        if (function1 != null) {
            function1.invoke(VRectF.m2480boximpl(jM2505fromCenterxhIAdCI));
        }
    }

    public final void updateMeasuredSize(boolean z) {
        this.maxChildSize = VPointF.m2399constructorimpl(-1.0f);
        for (FlexClockTextView flexClockTextView : getChildViews()) {
            if (z) {
                flexClockTextView.measure(0, 0);
            }
            this.maxChildSize = VPointF.Companion.m2443maxGUw2cu0(this.maxChildSize, VPointF.m2404constructorimpl(flexClockTextView.getMeasuredWidth(), flexClockTextView.getMeasuredHeight()));
        }
        this.aodTranslate = VPointF.Companion.m2442getZEROksJYWW8();
        long jM2427plusity_Jpo = VPointF.m2427plusity_Jpo(VPointF.m2431timesity_Jpo(VPointF.m2427plusity_Jpo(this.maxChildSize, VPointF.m2395absksJYWW8(this.aodTranslate)), VPointF.m2400constructorimpl(getChildViews().size() < 4 ? 1.0f : 2.0f, 2.0f)), VPointF.m2401constructorimpl(0.0f, getContext().getResources().getDimensionPixelSize(R$dimen.clock_vertical_digit_buffer)));
        setMeasuredDimension(MathKt.roundToInt(VPointF.m2414getXimpl(jM2427plusity_Jpo)), MathKt.roundToInt(VPointF.m2415getYimpl(jM2427plusity_Jpo)));
    }

    public static /* synthetic */ void isAnimationEnabled$annotations() {
    }
}
