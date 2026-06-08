package com.android.systemui.statusbar.phone;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Icon;
import android.service.notification.StatusBarNotification;
import android.util.AttributeSet;
import android.util.Property;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import androidx.collection.ArrayMap;
import androidx.collection.ArraySet;
import androidx.constraintlayout.widget.ConstraintSet;
import com.android.app.animation.Interpolators;
import com.android.internal.statusbar.StatusBarIcon;
import com.android.settingslib.Utils;
import com.android.systemui.statusbar.StatusBarIconView;
import com.android.systemui.statusbar.notification.stack.AnimationFilter;
import com.android.systemui.statusbar.notification.stack.AnimationProperties;
import com.android.systemui.statusbar.notification.stack.ViewState;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.util.HashMap;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public class NotificationIconContainer extends ViewGroup {
    public static final AnonymousClass1 ADD_ICON_PROPERTIES;
    public static final AnonymousClass1 DOT_ANIMATION_PROPERTIES;
    public static final AnonymousClass1 ICON_ANIMATION_PROPERTIES;
    public static final AnonymousClass1 UNISOLATION_PROPERTY = null;
    public static final AnonymousClass1 UNISOLATION_PROPERTY_OTHERS = null;
    public static final AnonymousClass1 sTempProperties;
    public final int[] mAbsolutePosition;
    public int mActualLayoutWidth;
    public final float mActualPaddingEnd;
    public final float mActualPaddingStart;
    public int mAddAnimationStartIndex;
    public boolean mAnimationsEnabled;
    public int mCannedAnimationStartIndex;
    public boolean mChangingViewPositions;
    public int mFirstOverflowIndex;
    public IconState mFirstVisibleIconState;
    public int mIconSize;
    public final HashMap mIconStates;
    public boolean mIsShowingOverflowDot;
    public boolean mIsStaticLayout;
    public int mMaxIcons;
    public boolean mOverrideIconColor;
    public ArrayMap mReplacingIcons;
    public int mThemedTextColorPrimary;
    public boolean mUseIncreasedIconScale;
    public float mVisualOverflowStart;
    public boolean mWasOverflowForced;

    /* JADX INFO: renamed from: com.android.systemui.statusbar.phone.NotificationIconContainer$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 extends AnimationProperties {
        public final /* synthetic */ int $r8$classId;
        public AnimationFilter mAnimationFilter;

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        @Override // com.android.systemui.statusbar.notification.stack.AnimationProperties
        public final AnimationFilter getAnimationFilter() {
            switch (this.$r8$classId) {
            }
            return this.mAnimationFilter;
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class IconState extends ViewState {
        public float clampedAppearAmount;
        public float iconAppearAmount;
        public boolean justAdded;
        public boolean justReplaced;
        public final NotificationIconContainer$IconState$$ExternalSyntheticLambda0 mCannedAnimationEndListener;
        public final View mView;
        public boolean needsCannedAnimation;
        public boolean noAnimations;
        public int visibleState;

        public IconState(View view) {
            super(false);
            this.iconAppearAmount = 1.0f;
            this.clampedAppearAmount = 1.0f;
            this.justAdded = true;
            this.mView = view;
            NotificationIconContainer$IconState$$ExternalSyntheticLambda0 notificationIconContainer$IconState$$ExternalSyntheticLambda0 = new NotificationIconContainer$IconState$$ExternalSyntheticLambda0();
            notificationIconContainer$IconState$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            this.mCannedAnimationEndListener = notificationIconContainer$IconState$$ExternalSyntheticLambda0;
        }

        @Override // com.android.systemui.statusbar.notification.stack.ViewState
        public final void applyToView(View view) {
            boolean z;
            AnonymousClass1 anonymousClass1;
            if (view instanceof StatusBarIconView) {
                StatusBarIconView statusBarIconView = (StatusBarIconView) view;
                int i = this.visibleState;
                boolean z2 = (i == 2 && statusBarIconView.mVisibleState == 1) || (i == 1 && statusBarIconView.mVisibleState == 2);
                AnonymousClass1 anonymousClass12 = NotificationIconContainer.DOT_ANIMATION_PROPERTIES;
                NotificationIconContainer notificationIconContainer = NotificationIconContainer.this;
                boolean z3 = (!notificationIconContainer.mAnimationsEnabled || this.noAnimations || z2) ? false : true;
                if (z3) {
                    if (this.justAdded || this.justReplaced) {
                        super.applyToView(statusBarIconView);
                        if (this.justAdded && this.iconAppearAmount != 0.0f) {
                            statusBarIconView.setAlpha(0.0f);
                            statusBarIconView.setVisibleState(2, false, null);
                            anonymousClass1 = NotificationIconContainer.ADD_ICON_PROPERTIES;
                            z = true;
                        }
                        z = false;
                        anonymousClass1 = null;
                    } else {
                        if (i != statusBarIconView.mVisibleState) {
                            anonymousClass1 = NotificationIconContainer.DOT_ANIMATION_PROPERTIES;
                            z = true;
                        }
                        z = false;
                        anonymousClass1 = null;
                    }
                    if (!z && notificationIconContainer.mAddAnimationStartIndex >= 0 && notificationIconContainer.indexOfChild(view) >= notificationIconContainer.mAddAnimationStartIndex && (statusBarIconView.mVisibleState != 2 || this.visibleState != 2)) {
                        anonymousClass1 = NotificationIconContainer.DOT_ANIMATION_PROPERTIES;
                        z = true;
                    }
                    if (this.needsCannedAnimation) {
                        AnonymousClass1 anonymousClass13 = NotificationIconContainer.sTempProperties;
                        AnimationFilter animationFilter = anonymousClass13.mAnimationFilter;
                        animationFilter.reset();
                        AnonymousClass1 anonymousClass14 = NotificationIconContainer.ICON_ANIMATION_PROPERTIES;
                        animationFilter.combineFilter(anonymousClass14.mAnimationFilter);
                        anonymousClass13.mInterpolatorMap = null;
                        android.util.ArrayMap arrayMap = anonymousClass14.mInterpolatorMap;
                        if (arrayMap != null) {
                            anonymousClass13.mInterpolatorMap = new android.util.ArrayMap();
                            anonymousClass13.mInterpolatorMap.putAll(arrayMap);
                        }
                        anonymousClass13.setCustomInterpolator(View.TRANSLATION_Y, statusBarIconView.mShowsConversation ? Interpolators.ICON_OVERSHOT_LESS : Interpolators.ICON_OVERSHOT);
                        anonymousClass13.mAnimationEndAction = this.mCannedAnimationEndListener;
                        if (anonymousClass1 != null) {
                            animationFilter.combineFilter(anonymousClass1.getAnimationFilter());
                            android.util.ArrayMap arrayMap2 = anonymousClass1.mInterpolatorMap;
                            if (arrayMap2 != null) {
                                if (anonymousClass13.mInterpolatorMap == null) {
                                    anonymousClass13.mInterpolatorMap = new android.util.ArrayMap();
                                }
                                anonymousClass13.mInterpolatorMap.putAll(arrayMap2);
                            }
                        }
                        anonymousClass13.duration = 100L;
                        notificationIconContainer.mCannedAnimationStartIndex = notificationIconContainer.indexOfChild(view);
                        anonymousClass1 = anonymousClass13;
                        z = true;
                    }
                    if (!z && notificationIconContainer.mCannedAnimationStartIndex >= 0 && notificationIconContainer.indexOfChild(view) > notificationIconContainer.mCannedAnimationStartIndex && (statusBarIconView.mVisibleState != 2 || this.visibleState != 2)) {
                        anonymousClass1 = NotificationIconContainer.sTempProperties;
                        AnimationFilter animationFilter2 = anonymousClass1.mAnimationFilter;
                        animationFilter2.reset();
                        animationFilter2.animateX = true;
                        anonymousClass1.mInterpolatorMap = null;
                        anonymousClass1.duration = 100L;
                        z = true;
                    }
                } else {
                    z = false;
                    anonymousClass1 = null;
                }
                statusBarIconView.setVisibleState(this.visibleState, z3, null);
                if (notificationIconContainer.mOverrideIconColor) {
                    int i2 = notificationIconContainer.mThemedTextColorPrimary;
                    boolean z4 = this.needsCannedAnimation && z3;
                    if (statusBarIconView.mIconColor != i2) {
                        statusBarIconView.mIconColor = i2;
                        ValueAnimator valueAnimator = statusBarIconView.mColorAnimator;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                        }
                        int i3 = statusBarIconView.mCurrentSetColor;
                        if (i3 != i2) {
                            if (!z4 || i3 == 0) {
                                statusBarIconView.mCurrentSetColor = i2;
                                statusBarIconView.updateIconColor();
                            } else {
                                statusBarIconView.mAnimationStartColor = i3;
                                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                                statusBarIconView.mColorAnimator = valueAnimatorOfFloat;
                                valueAnimatorOfFloat.setInterpolator(Interpolators.FAST_OUT_SLOW_IN);
                                statusBarIconView.mColorAnimator.setDuration(100L);
                                statusBarIconView.mColorAnimator.addUpdateListener(statusBarIconView.mColorUpdater);
                                statusBarIconView.mColorAnimator.addListener(new AnimatorListenerAdapter() { // from class: com.android.systemui.statusbar.StatusBarIconView.3
                                    public AnonymousClass3() {
                                    }

                                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                    public final void onAnimationEnd(Animator animator) {
                                        StatusBarIconView statusBarIconView2 = StatusBarIconView.this;
                                        statusBarIconView2.mColorAnimator = null;
                                        statusBarIconView2.mAnimationStartColor = 0;
                                    }
                                });
                                statusBarIconView.mColorAnimator.start();
                            }
                        }
                    }
                }
                if (z) {
                    animateTo(statusBarIconView, anonymousClass1);
                } else {
                    super.applyToView(view);
                }
                NotificationIconContainer.sTempProperties.mAnimationEndAction = null;
            }
            this.justAdded = false;
            this.justReplaced = false;
            this.needsCannedAnimation = false;
        }

        @Override // com.android.systemui.statusbar.notification.stack.ViewState
        public final void initFrom(View view) {
            super.initFrom(view);
            if (view instanceof StatusBarIconView) {
            }
        }
    }

    static {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(0);
        AnimationFilter animationFilter = new AnimationFilter();
        animationFilter.animateX = true;
        anonymousClass1.mAnimationFilter = animationFilter;
        VarHandle.storeStoreFence();
        anonymousClass1.duration = 200L;
        DOT_ANIMATION_PROPERTIES = anonymousClass1;
        AnonymousClass1 anonymousClass12 = new AnonymousClass1(1);
        AnimationFilter animationFilter2 = new AnimationFilter();
        animationFilter2.animateX = true;
        animationFilter2.animateY = true;
        animationFilter2.animateAlpha = true;
        Property property = View.SCALE_X;
        ArraySet arraySet = animationFilter2.mAnimatedProperties;
        arraySet.add(property);
        arraySet.add(View.SCALE_Y);
        anonymousClass12.mAnimationFilter = animationFilter2;
        VarHandle.storeStoreFence();
        anonymousClass12.duration = 100L;
        ICON_ANIMATION_PROPERTIES = anonymousClass12;
        AnonymousClass1 anonymousClass13 = new AnonymousClass1(2);
        anonymousClass13.mAnimationFilter = new AnimationFilter();
        VarHandle.storeStoreFence();
        sTempProperties = anonymousClass13;
        AnonymousClass1 anonymousClass14 = new AnonymousClass1(3);
        AnimationFilter animationFilter3 = new AnimationFilter();
        animationFilter3.animateAlpha = true;
        anonymousClass14.mAnimationFilter = animationFilter3;
        VarHandle.storeStoreFence();
        anonymousClass14.duration = 200L;
        anonymousClass14.delay = 50L;
        ADD_ICON_PROPERTIES = anonymousClass14;
        AnonymousClass1 anonymousClass15 = new AnonymousClass1(4);
        AnimationFilter animationFilter4 = new AnimationFilter();
        animationFilter4.animateAlpha = true;
        anonymousClass15.mAnimationFilter = animationFilter4;
        VarHandle.storeStoreFence();
        anonymousClass15.duration = 110L;
        AnonymousClass1 anonymousClass16 = new AnonymousClass1(5);
        AnimationFilter animationFilter5 = new AnimationFilter();
        animationFilter5.animateX = true;
        anonymousClass16.mAnimationFilter = animationFilter5;
        VarHandle.storeStoreFence();
        anonymousClass16.duration = 110L;
    }

    public NotificationIconContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mMaxIcons = Integer.MAX_VALUE;
        this.mIsStaticLayout = true;
        this.mIconStates = new HashMap();
        this.mActualLayoutWidth = ConstraintSet.Layout.UNSET_GONE_MARGIN;
        this.mActualPaddingEnd = -2.1474836E9f;
        this.mActualPaddingStart = -2.1474836E9f;
        this.mAddAnimationStartIndex = -1;
        this.mCannedAnimationStartIndex = -1;
        this.mAnimationsEnabled = true;
        this.mAbsolutePosition = new int[2];
        initResources();
        setWillNotDraw(true);
    }

    public final void applyIconStates() {
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            ViewState viewState = (ViewState) this.mIconStates.get(childAt);
            if (viewState != null) {
                viewState.applyToView(childAt);
            }
        }
        this.mAddAnimationStartIndex = -1;
        this.mCannedAnimationStartIndex = -1;
    }

    public final void calculateIconXTranslations() {
        float leftBound = getLeftBound();
        this.mFirstOverflowIndex = -1;
        this.mIsShowingOverflowDot = false;
        this.mWasOverflowForced = false;
        int childCount = getChildCount();
        int i = this.mMaxIcons;
        float rightBound = getRightBound();
        this.mVisualOverflowStart = 0.0f;
        this.mFirstVisibleIconState = null;
        int i2 = 0;
        while (true) {
            boolean z = true;
            if (i2 >= childCount) {
                break;
            }
            View childAt = getChildAt(i2);
            IconState iconState = (IconState) this.mIconStates.get(childAt);
            float iconScaleIncreased = 1.0f;
            if (iconState.iconAppearAmount == 1.0f) {
                iconState.setXTranslation(leftBound);
            }
            if (this.mFirstVisibleIconState == null) {
                this.mFirstVisibleIconState = iconState;
            }
            iconState.visibleState = iconState.hidden ? 2 : 0;
            boolean zShouldForceOverflow = shouldForceOverflow(i2, iconState.iconAppearAmount, i);
            if (!zShouldForceOverflow) {
                if (!isOverflowing(i2 == childCount + (-1), leftBound, rightBound, this.mIconSize)) {
                    z = false;
                }
            }
            if (this.mFirstOverflowIndex == -1 && z) {
                this.mFirstOverflowIndex = i2;
                this.mWasOverflowForced = zShouldForceOverflow;
                this.mVisualOverflowStart = leftBound;
            }
            if (this.mUseIncreasedIconScale && (childAt instanceof StatusBarIconView)) {
                iconScaleIncreased = ((StatusBarIconView) childAt).getIconScaleIncreased();
            }
            leftBound += iconState.iconAppearAmount * childAt.getWidth() * iconScaleIncreased;
            i2++;
        }
        int i3 = this.mFirstOverflowIndex;
        if (i3 != -1) {
            float f = this.mVisualOverflowStart;
            while (i3 < childCount) {
                IconState iconState2 = (IconState) this.mIconStates.get(getChildAt(i3));
                iconState2.setXTranslation(f);
                boolean z2 = i3 == childCount + (-1);
                if (this.mIsShowingOverflowDot) {
                    iconState2.visibleState = z2 ? 1 : 2;
                } else if (iconState2.iconAppearAmount >= 0.8f || !z2) {
                    iconState2.visibleState = !z2 ? 2 : 1;
                    this.mIsShowingOverflowDot = true;
                } else {
                    iconState2.visibleState = 0;
                }
                i3++;
            }
        } else if (childCount > 0) {
            this.mFirstVisibleIconState = (IconState) this.mIconStates.get(getChildAt(0));
        }
        if (isLayoutRtl()) {
            for (int i4 = 0; i4 < childCount; i4++) {
                View childAt2 = getChildAt(i4);
                IconState iconState3 = (IconState) this.mIconStates.get(childAt2);
                iconState3.setXTranslation(getRtlIconTranslationX(iconState3, childAt2));
            }
        }
    }

    public final float getActualPaddingEnd() {
        float f = this.mActualPaddingEnd;
        return f == -2.1474836E9f ? getPaddingEnd() : f;
    }

    public final float getActualPaddingStart() {
        float f = this.mActualPaddingStart;
        return f == -2.1474836E9f ? getPaddingStart() : f;
    }

    public final int getActualWidth() {
        int i = this.mActualLayoutWidth;
        return i == Integer.MIN_VALUE ? getWidth() : i;
    }

    public float getLeftBound() {
        return getActualPaddingStart();
    }

    public float getRightBound() {
        return getActualWidth() - getActualPaddingEnd();
    }

    public float getRtlIconTranslationX(IconState iconState, View view) {
        return (getWidth() - iconState.mXTranslation) - view.getWidth();
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    public final void initResources() {
        getResources().getDimensionPixelSize(R.dimen.overflow_icon_dot_padding);
        getResources().getDimensionPixelSize(R.dimen.overflow_dot_radius);
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(getContext(), android.R.style.Theme.DeviceDefault.DayNight);
        this.mThemedTextColorPrimary = Utils.getColorAttr(android.R.attr.textColorPrimary, contextThemeWrapper).getDefaultColor();
        Utils.getColorAttr(android.R.attr.textColorPrimaryInverse, contextThemeWrapper).getDefaultColor();
    }

    public boolean isOverflowing(boolean z, float f, float f2, float f3) {
        return z ? f + f3 > f2 : (f3 * 2.0f) + f > f2;
    }

    public final boolean isReplacingIcon(View view) {
        StatusBarIcon statusBarIcon;
        if (!(view instanceof StatusBarIconView)) {
            return false;
        }
        StatusBarIconView statusBarIconView = (StatusBarIconView) view;
        Icon icon = statusBarIconView.mIcon.icon;
        StatusBarNotification statusBarNotification = statusBarIconView.mNotification;
        String groupKey = statusBarNotification != null ? statusBarNotification.getGroupKey() : null;
        ArrayMap arrayMap = this.mReplacingIcons;
        return (arrayMap == null || (statusBarIcon = (StatusBarIcon) arrayMap.get(groupKey)) == null || !icon.sameAs(statusBarIcon.icon)) ? false : true;
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        initResources();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        Paint paint = new Paint();
        paint.setColor(-65536);
        paint.setStyle(Paint.Style.STROKE);
        canvas.drawRect(getActualPaddingStart(), 0.0f, getRightBound(), getHeight(), paint);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        float height = getHeight() / 2.0f;
        this.mIconSize = 0;
        for (int i5 = 0; i5 < getChildCount(); i5++) {
            View childAt = getChildAt(i5);
            int measuredWidth = childAt.getMeasuredWidth();
            int measuredHeight = childAt.getMeasuredHeight();
            int i6 = (int) (height - (measuredHeight / 2.0f));
            childAt.layout(0, i6, measuredWidth, measuredHeight + i6);
            if (i5 == 0) {
                setIconSize(childAt.getWidth());
            }
        }
        getLocationOnScreen(this.mAbsolutePosition);
        if (this.mIsStaticLayout) {
            resetViewStates();
            calculateIconXTranslations();
            applyIconStates();
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int childCount = getChildCount();
        int i3 = this.mMaxIcons;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 0);
        int actualPaddingEnd = (int) (getActualPaddingEnd() + getActualPaddingStart());
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = getChildAt(i4);
            measureChild(childAt, iMakeMeasureSpec, i2);
            if (i4 <= i3) {
                actualPaddingEnd = childAt.getMeasuredWidth() + actualPaddingEnd;
            }
        }
        setMeasuredDimension(ViewGroup.resolveSize(actualPaddingEnd, i), View.MeasureSpec.getSize(i2));
    }

    @Override // android.view.ViewGroup
    public final void onViewAdded(View view) {
        super.onViewAdded(view);
        boolean zIsReplacingIcon = isReplacingIcon(view);
        if (!this.mChangingViewPositions) {
            IconState iconState = new IconState(view);
            if (zIsReplacingIcon) {
                iconState.justAdded = false;
                iconState.justReplaced = true;
            }
            this.mIconStates.put(view, iconState);
        }
        int iIndexOfChild = indexOfChild(view);
        if (iIndexOfChild < getChildCount() - 1 && !zIsReplacingIcon && ((IconState) this.mIconStates.get(getChildAt(iIndexOfChild + 1))).iconAppearAmount > 0.0f) {
            int i = this.mAddAnimationStartIndex;
            if (i < 0) {
                this.mAddAnimationStartIndex = iIndexOfChild;
            } else {
                this.mAddAnimationStartIndex = Math.min(i, iIndexOfChild);
            }
        }
        if (!(view instanceof StatusBarIconView) || this.mChangingViewPositions) {
            return;
        }
        ((StatusBarIconView) view).updateIconDimens();
    }

    @Override // android.view.ViewGroup
    public final void onViewRemoved(View view) {
        super.onViewRemoved(view);
        if (view instanceof StatusBarIconView) {
            boolean zIsReplacingIcon = isReplacingIcon(view);
            StatusBarIconView statusBarIconView = (StatusBarIconView) view;
            if (this.mAnimationsEnabled && statusBarIconView.mVisibleState != 2 && view.getVisibility() == 0 && zIsReplacingIcon) {
                float translationX = statusBarIconView.getTranslationX();
                int childCount = 0;
                while (true) {
                    if (childCount >= getChildCount()) {
                        childCount = getChildCount();
                        break;
                    } else if (getChildAt(childCount).getTranslationX() > translationX) {
                        break;
                    } else {
                        childCount++;
                    }
                }
                int i = this.mAddAnimationStartIndex;
                if (i < 0) {
                    this.mAddAnimationStartIndex = childCount;
                } else {
                    this.mAddAnimationStartIndex = Math.min(i, childCount);
                }
            }
            if (this.mChangingViewPositions) {
                return;
            }
            this.mIconStates.remove(view);
            if (this.mAnimationsEnabled && !zIsReplacingIcon) {
                addTransientView(statusBarIconView, 0);
                NotificationIconContainer$$ExternalSyntheticLambda0 notificationIconContainer$$ExternalSyntheticLambda0 = new NotificationIconContainer$$ExternalSyntheticLambda0();
                notificationIconContainer$$ExternalSyntheticLambda0.f$0 = this;
                notificationIconContainer$$ExternalSyntheticLambda0.f$1 = statusBarIconView;
                VarHandle.storeStoreFence();
                statusBarIconView.setVisibleState(2, true, notificationIconContainer$$ExternalSyntheticLambda0);
            }
        }
    }

    public final void resetViewStates() {
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            ViewState viewState = (ViewState) this.mIconStates.get(childAt);
            viewState.initFrom(childAt);
            viewState.setAlpha(1.0f);
            viewState.hidden = false;
        }
    }

    public final void setAnimationsEnabled(boolean z) {
        if (!z && this.mAnimationsEnabled) {
            for (int i = 0; i < getChildCount(); i++) {
                View childAt = getChildAt(i);
                ViewState viewState = (ViewState) this.mIconStates.get(childAt);
                if (viewState != null) {
                    viewState.cancelAnimations(childAt);
                    viewState.applyToView(childAt);
                }
            }
        }
        this.mAnimationsEnabled = z;
    }

    public void setIconSize(int i) {
        this.mIconSize = i;
    }

    public boolean shouldForceOverflow(int i, float f, int i2) {
        return i >= i2 && f > 0.0f;
    }

    @Override // android.view.View
    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append(" { overrideIconColor=");
        sb.append(this.mOverrideIconColor);
        sb.append(", maxIcons=");
        sb.append(this.mMaxIcons);
        sb.append(", isStaticLayout=");
        sb.append(this.mIsStaticLayout);
        sb.append(", iconSize=");
        sb.append(this.mIconSize);
        sb.append(", rightBound=");
        sb.append(getRightBound());
        sb.append(", themedTextColorPrimary=#");
        sb.append(Integer.toHexString(this.mThemedTextColorPrimary));
        sb.append(", showingOverflowDot=");
        sb.append(this.mIsShowingOverflowDot);
        sb.append(", firstOverflowIndex=");
        sb.append(this.mFirstOverflowIndex);
        sb.append(", wasOverflowForced=");
        return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(sb, this.mWasOverflowForced, " }");
    }
}
