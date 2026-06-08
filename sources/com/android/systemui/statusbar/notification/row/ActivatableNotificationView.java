package com.android.systemui.statusbar.notification.row;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Path;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.util.AttributeSet;
import android.util.IndentingPrintWriter;
import android.util.MathUtils;
import android.view.Choreographer;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.view.animation.Interpolator;
import android.widget.FrameLayout;
import androidx.compose.animation.AndroidFlingSpline$$ExternalSyntheticOutline0;
import com.android.app.animation.Interpolators;
import com.android.internal.jank.InteractionJankMonitor;
import com.android.systemui.Gefingerpoken;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.shade.DispatchTouchLogger;
import com.android.systemui.shade.DispatchTouchLogger$$ExternalSyntheticLambda0;
import com.android.systemui.shade.TouchLogger;
import com.android.systemui.statusbar.notification.FakeShadowView;
import com.android.systemui.statusbar.notification.NotificationUtils;
import com.android.systemui.statusbar.notification.RoundableState;
import com.android.systemui.statusbar.notification.SourceType$Companion$from$1;
import com.android.systemui.statusbar.notification.row.ExpandableView;
import com.android.systemui.statusbar.notification.stack.NotificationChildrenContainer;
import com.android.systemui.util.DumpUtilsKt;
import com.android.wm.shell.R;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ActivatableNotificationView extends ExpandableView {
    public static final Path EMPTY_PATH = new Path();
    public boolean mAlwaysRoundBothCorners;
    public float mAnimationTranslationY;
    public float mAppearAnimationFraction;
    public float mAppearAnimationTranslation;
    public ValueAnimator mAppearAnimator;
    public ValueAnimator mBackgroundColorAnimator;
    public NotificationBackgroundView mBackgroundNormal;
    public int mBgTint;
    public Interpolator mCurrentAppearInterpolator;
    public int mCurrentBackgroundTint;
    public boolean mDismissUsingRowTranslationX;
    public boolean mDismissed;
    public boolean mDrawingAppearAnimation;
    public FakeShadowView mFakeShadow;
    public boolean mHasCustomOutline;
    public boolean mIsBlurSupported;
    public boolean mIsHeadsUpAnimation;
    public boolean mIsHeadsUpCycling;
    public long mLastActionUpTime;
    public int mNormalColor;
    public int mNormalRippleColor;
    public final Set mOnDetachResetRoundness;
    public boolean mOnKeyguard;
    public int mOpaqueColor;
    public float mOutlineAlpha;
    public Rect mOutlineRect;
    public float mOverrideAmount;
    public int mOverrideTint;
    public ExpandableOutlineView$1 mProvider;
    public boolean mRefocusOnDismiss;
    public RoundableState mRoundableState;
    public boolean mShadowHidden;
    public int mStartTint;
    public Point mTargetPoint;
    public int mTargetTint;
    public int mTintedRippleColor;
    public float[] mTmpCornerRadii;
    public Path mTmpPath;
    public Gefingerpoken mTouchHandler;

    /* JADX INFO: renamed from: -$$Nest$mgetCujType, reason: not valid java name */
    public static int m2577$$Nest$mgetCujType(ActivatableNotificationView activatableNotificationView, boolean z) {
        return activatableNotificationView.mIsHeadsUpAnimation ? z ? 12 : 13 : z ? 14 : 15;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v5, types: [android.view.ViewOutlineProvider, com.android.systemui.statusbar.notification.row.ExpandableOutlineView$1] */
    public ActivatableNotificationView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mOutlineRect = new Rect();
        this.mOutlineAlpha = -1.0f;
        this.mTmpPath = new Path();
        this.mDismissUsingRowTranslationX = true;
        this.mTmpCornerRadii = new float[8];
        ?? r4 = new ViewOutlineProvider() { // from class: com.android.systemui.statusbar.notification.row.ExpandableOutlineView$1
            /* JADX WARN: Removed duplicated region for block: B:13:0x004e  */
            @Override // android.view.ViewOutlineProvider
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final void getOutline(android.view.View r5, android.graphics.Outline r6) {
                /*
                    r4 = this;
                    com.android.systemui.statusbar.notification.row.ActivatableNotificationView r5 = r4.this$0
                    boolean r0 = r5.mHasCustomOutline
                    r1 = 0
                    if (r0 != 0) goto L4e
                    boolean r5 = r5.hasRoundedCorner()
                    if (r5 != 0) goto L4e
                    com.android.systemui.statusbar.notification.row.ActivatableNotificationView r5 = r4.this$0
                    boolean r0 = r5.mAlwaysRoundBothCorners
                    if (r0 != 0) goto L4e
                    boolean r0 = r5.mDismissUsingRowTranslationX
                    if (r0 != 0) goto L1d
                    float r5 = r5.getTranslation()
                    int r5 = (int) r5
                    goto L1e
                L1d:
                    r5 = r1
                L1e:
                    int r0 = java.lang.Math.max(r5, r1)
                    com.android.systemui.statusbar.notification.row.ActivatableNotificationView r2 = r4.this$0
                    int r3 = r2.mClipTopAmount
                    int r2 = r2.mTopOverlap
                    int r2 = java.lang.Math.max(r3, r2)
                    com.android.systemui.statusbar.notification.row.ActivatableNotificationView r3 = r4.this$0
                    int r3 = r3.getWidth()
                    int r5 = java.lang.Math.min(r5, r1)
                    int r5 = r5 + r3
                    com.android.systemui.statusbar.notification.row.ActivatableNotificationView r1 = r4.this$0
                    int r3 = r1.mClipBottomAmount
                    int r1 = r1.mBottomOverlap
                    int r1 = java.lang.Math.max(r3, r1)
                    com.android.systemui.statusbar.notification.row.ActivatableNotificationView r3 = r4.this$0
                    int r3 = r3.mActualHeight
                    int r3 = r3 - r1
                    int r1 = java.lang.Math.max(r3, r2)
                    r6.setRect(r0, r2, r5, r1)
                    goto L59
                L4e:
                    com.android.systemui.statusbar.notification.row.ActivatableNotificationView r5 = r4.this$0
                    android.graphics.Path r5 = r5.getClipPath(r1)
                    if (r5 == 0) goto L59
                    r6.setPath(r5)
                L59:
                    com.android.systemui.statusbar.notification.row.ActivatableNotificationView r4 = r4.this$0
                    float r4 = r4.mOutlineAlpha
                    r6.setAlpha(r4)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.notification.row.ExpandableOutlineView$1.getOutline(android.view.View, android.graphics.Outline):void");
            }
        };
        this.mProvider = r4;
        setOutlineProvider(r4);
        this.mAlwaysRoundBothCorners = getResources().getBoolean(R.bool.config_clipNotificationsToOutline);
        float fCalculateMaxRadius = calculateMaxRadius();
        RoundableState roundableState = this.mRoundableState;
        if (roundableState == null) {
            this.mRoundableState = new RoundableState(this, this, fCalculateMaxRadius);
        } else if (roundableState.maxRadius != fCalculateMaxRadius) {
            roundableState.maxRadius = fCalculateMaxRadius;
            roundableState.roundable.applyRoundnessAndInvalidate();
        }
        setClipToOutline(this.mAlwaysRoundBothCorners);
        this.mOnDetachResetRoundness = new HashSet();
        this.mBgTint = 0;
        this.mAppearAnimationFraction = -1.0f;
        setClipChildren(false);
        setClipToPadding(false);
        updateColors$2();
    }

    @Override // com.android.systemui.statusbar.notification.Roundable
    public void applyRoundnessAndInvalidate() {
        this.mBackgroundNormal.setRadius(getTopCornerRadius(), getBottomCornerRadius());
        invalidateOutline();
        super.applyRoundnessAndInvalidate();
    }

    public final int calculateBgColor(boolean z, boolean z2) {
        int i;
        return (!z2 || this.mOverrideTint == 0) ? (!z || (i = this.mBgTint) == 0) ? usesTransparentBackground() ? this.mNormalColor : this.mOpaqueColor : i : NotificationUtils.interpolateColors(calculateBgColor(z, false), this.mOverrideAmount, this.mOverrideTint);
    }

    public float calculateMaxRadius() {
        return this.mAlwaysRoundBothCorners ? getResources().getDimension(R.dimen.notification_shadow_radius) : r0.getDimensionPixelSize(R.dimen.notification_corner_radius);
    }

    public boolean childNeedsClipping(View view) {
        return (view instanceof NotificationBackgroundView) && isClippingNeeded();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        if (this.mDrawingAppearAnimation) {
            canvas.save();
            canvas.translate(0.0f, this.mAppearAnimationTranslation);
        }
        super.dispatchDraw(canvas);
        if (this.mDrawingAppearAnimation) {
            canvas.restore();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        String simpleName = getClass().getSimpleName();
        boolean zDispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
        DispatchTouchLogger dispatchTouchLogger = TouchLogger.touchLogger;
        if (dispatchTouchLogger != null) {
            LogBuffer logBuffer = dispatchTouchLogger.buffer;
            LogLevel logLevel = LogLevel.DEBUG;
            DispatchTouchLogger$$ExternalSyntheticLambda0 dispatchTouchLogger$$ExternalSyntheticLambda0 = new DispatchTouchLogger$$ExternalSyntheticLambda0();
            dispatchTouchLogger$$ExternalSyntheticLambda0.f$0 = dispatchTouchLogger;
            VarHandle.storeStoreFence();
            LogMessage logMessageObtain = logBuffer.obtain("systemui.shade.touch", logLevel, dispatchTouchLogger$$ExternalSyntheticLambda0, null);
            LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
            logMessageImpl.str1 = simpleName;
            logMessageImpl.int1 = motionEvent.getAction();
            logMessageImpl.long1 = motionEvent.getDownTime();
            logMessageImpl.bool1 = zDispatchTouchEvent;
            logBuffer.commit(logMessageObtain);
        }
        return zDispatchTouchEvent;
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        Path customClipPath;
        canvas.save();
        Path path = null;
        if (childNeedsClipping(view)) {
            customClipPath = getCustomClipPath(view);
            if (customClipPath == null) {
                customClipPath = getClipPath(false);
            }
            if (this.mDismissUsingRowTranslationX && (view instanceof NotificationChildrenContainer)) {
                path = customClipPath;
                customClipPath = null;
            }
        } else {
            customClipPath = null;
        }
        if (view instanceof NotificationChildrenContainer) {
            NotificationChildrenContainer notificationChildrenContainer = (NotificationChildrenContainer) view;
            notificationChildrenContainer.mChildClipPath = path;
            notificationChildrenContainer.invalidate();
        }
        if (customClipPath != null) {
            canvas.clipPath(customClipPath);
        }
        boolean zDrawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return zDrawChild;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        NotificationBackgroundView notificationBackgroundView = this.mBackgroundNormal;
        int[] drawableState = getDrawableState();
        Drawable drawable = notificationBackgroundView.mBackground;
        if (drawable == null || !drawable.isStateful()) {
            return;
        }
        notificationBackgroundView.mBackground.setState(drawableState);
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableView, com.android.systemui.Dumpable
    public void dump(PrintWriter printWriter, String[] strArr) {
        IndentingPrintWriter indentingPrintWriterAsIndenting = DumpUtilsKt.asIndenting(DumpUtilsKt.asIndenting(printWriter));
        super.dump(indentingPrintWriterAsIndenting, strArr);
        ExpandableOutlineView$$ExternalSyntheticLambda0 expandableOutlineView$$ExternalSyntheticLambda0 = new ExpandableOutlineView$$ExternalSyntheticLambda0();
        expandableOutlineView$$ExternalSyntheticLambda0.f$0 = this;
        expandableOutlineView$$ExternalSyntheticLambda0.f$1 = indentingPrintWriterAsIndenting;
        VarHandle.storeStoreFence();
        DumpUtilsKt.withIncreasedIndent(indentingPrintWriterAsIndenting, expandableOutlineView$$ExternalSyntheticLambda0);
    }

    public final void enableAppearDrawing(boolean z) {
        if (z != this.mDrawingAppearAnimation) {
            this.mDrawingAppearAnimation = z;
            if (!z) {
                setContentAlpha$1(1.0f);
                this.mAppearAnimationFraction = -1.0f;
                this.mHasCustomOutline = false;
                applyRoundnessAndInvalidate();
            }
            invalidate();
        }
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableView, com.android.systemui.statusbar.notification.Roundable
    public final int getClipHeight() {
        return this.mHasCustomOutline ? this.mOutlineRect.height() : super.getClipHeight();
    }

    public final Path getClipPath(boolean z) {
        int iMax;
        int iMax2;
        int iMax3;
        int iMin;
        float topCornerRadius = this.mAlwaysRoundBothCorners ? this.mRoundableState.maxRadius : getTopCornerRadius();
        if (this.mHasCustomOutline) {
            Rect rect = this.mOutlineRect;
            iMax = rect.left;
            iMax2 = rect.top;
            int i = rect.right;
            iMax3 = rect.bottom;
            iMin = i;
        } else {
            int translation = (this.mDismissUsingRowTranslationX || z) ? 0 : (int) getTranslation();
            int i2 = (int) (this.mExtraWidthForClipping / 2.0f);
            iMax = Math.max(translation, 0) - i2;
            iMax2 = Math.max(this.mClipTopAmount, this.mTopOverlap);
            iMin = Math.min(translation, 0) + getWidth() + i2;
            iMax3 = Math.max(this.mMinimumHeightForClipping, Math.max(this.mActualHeight - Math.max(this.mClipBottomAmount, this.mBottomOverlap), (int) (iMax2 + topCornerRadius)));
        }
        if (iMax3 - iMax2 == 0) {
            return EMPTY_PATH;
        }
        float bottomCornerRadius = this.mAlwaysRoundBothCorners ? this.mRoundableState.maxRadius : getBottomCornerRadius();
        Path path = this.mTmpPath;
        path.reset();
        float[] fArr = this.mTmpCornerRadii;
        fArr[0] = topCornerRadius;
        fArr[1] = topCornerRadius;
        fArr[2] = topCornerRadius;
        fArr[3] = topCornerRadius;
        fArr[4] = bottomCornerRadius;
        fArr[5] = bottomCornerRadius;
        fArr[6] = bottomCornerRadius;
        fArr[7] = bottomCornerRadius;
        path.addRoundRect(iMax, iMax2, iMin, iMax3, fArr, Path.Direction.CW);
        return this.mTmpPath;
    }

    public abstract View getContentView();

    public Path getCustomClipPath(View view) {
        return null;
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableView
    public int getHeadsUpHeightWithoutHeader() {
        return getHeight();
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableView
    public final float getOutlineAlpha() {
        return this.mOutlineAlpha;
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableView
    public final int getOutlineTranslation() {
        if (this.mHasCustomOutline) {
            return this.mOutlineRect.left;
        }
        if (this.mDismissUsingRowTranslationX) {
            return 0;
        }
        return (int) getTranslation();
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableView, com.android.systemui.statusbar.notification.Roundable
    public final RoundableState getRoundableState() {
        return this.mRoundableState;
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableView
    public final boolean isBackgroundOpaque() {
        return Color.alpha(this.mCurrentBackgroundTint) == 255;
    }

    public final boolean isClippingNeeded() {
        return this.mAlwaysRoundBothCorners || this.mHasCustomOutline || ((getTranslation() > 0.0f ? 1 : (getTranslation() == 0.0f ? 0 : -1)) != 0 && !this.mDismissUsingRowTranslationX);
    }

    public boolean needsOutline() {
        return isChildInGroup() ? isGroupExpanded$1() && !isGroupExpansionChanging() : (isSummaryWithChildren() && isGroupExpanded$1() && !isGroupExpansionChanging()) ? false : true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.mOnDetachResetRoundness.isEmpty()) {
            return;
        }
        Iterator it = ((HashSet) this.mOnDetachResetRoundness).iterator();
        while (it.hasNext()) {
            requestRoundnessReset((SourceType$Companion$from$1) it.next());
        }
        this.mOnDetachResetRoundness.clear();
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        this.mBackgroundNormal = (NotificationBackgroundView) findViewById(R.id.backgroundNormal);
        FakeShadowView fakeShadowView = (FakeShadowView) findViewById(R.id.fake_shadow);
        this.mFakeShadow = fakeShadowView;
        this.mShadowHidden = fakeShadowView.getVisibility() != 0;
        this.mBackgroundNormal.setCustomBackground$1();
        updateBackgroundTint();
        if (0.7f != this.mOutlineAlpha) {
            this.mOutlineAlpha = 0.7f;
            applyRoundnessAndInvalidate();
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        Gefingerpoken gefingerpoken = this.mTouchHandler;
        if (gefingerpoken == null || !gefingerpoken.onInterceptTouchEvent(motionEvent)) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        return true;
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableView, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        setPivotX(getWidth() / 2);
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableView
    public void performAddAnimation(long j, long j2, boolean z, boolean z2, Runnable runnable) {
        enableAppearDrawing(true);
        this.mIsHeadsUpAnimation = z;
        this.mIsHeadsUpCycling = z2;
        if (this.mDrawingAppearAnimation) {
            startAppearAnimation(true, z ? 0.0f : -1.0f, j, j2, null, null, null, ExpandableView.ClipSide.BOTTOM);
        }
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableView
    public long performRemoveAnimation(long j, float f, boolean z, boolean z2, Runnable runnable, Runnable runnable2, AnimatorListenerAdapter animatorListenerAdapter, ExpandableView.ClipSide clipSide) {
        enableAppearDrawing(true);
        this.mIsHeadsUpAnimation = z;
        this.mIsHeadsUpCycling = z2;
        if (this.mDrawingAppearAnimation) {
            startAppearAnimation(false, f, 0L, j, runnable, runnable2, animatorListenerAdapter, clipSide);
            return 0L;
        }
        if (runnable != null) {
            runnable.run();
        }
        runnable2.run();
        return 0L;
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableView
    public void setActualHeight(int i, boolean z) {
        int i2 = this.mActualHeight;
        super.setActualHeight(i, z);
        if (i2 != i) {
            applyRoundnessAndInvalidate();
        }
        setPivotY(i / 2);
        NotificationBackgroundView notificationBackgroundView = this.mBackgroundNormal;
        if (notificationBackgroundView.mExpandAnimationRunning) {
            return;
        }
        notificationBackgroundView.mActualHeight = i;
        notificationBackgroundView.invalidate();
    }

    public void setAppearAnimationFraction(float f) {
        this.mAppearAnimationFraction = f;
    }

    public void setBackgroundTintColor(int i) {
        if (i != this.mCurrentBackgroundTint) {
            this.mCurrentBackgroundTint = i;
            this.mBackgroundNormal.setTint(i);
        }
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableView
    public void setBottomOverlap(int i) {
        int i2 = this.mBottomOverlap;
        super.setBottomOverlap(i);
        if (i2 != i) {
            applyRoundnessAndInvalidate();
        }
        NotificationBackgroundView notificationBackgroundView = this.mBackgroundNormal;
        notificationBackgroundView.mBottomOverlap = i;
        notificationBackgroundView.invalidate();
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableView
    public void setClipBottomAmount(int i) {
        int i2 = this.mClipBottomAmount;
        super.setClipBottomAmount(i);
        if (i2 != i) {
            applyRoundnessAndInvalidate();
        }
        NotificationBackgroundView notificationBackgroundView = this.mBackgroundNormal;
        notificationBackgroundView.mClipBottomAmount = i;
        notificationBackgroundView.invalidate();
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableView
    public void setClipTopAmount(int i) {
        int i2 = this.mClipTopAmount;
        super.setClipTopAmount(i);
        if (i2 != i) {
            applyRoundnessAndInvalidate();
        }
        NotificationBackgroundView notificationBackgroundView = this.mBackgroundNormal;
        notificationBackgroundView.mClipTopAmount = i;
        notificationBackgroundView.invalidate();
    }

    public final void setContentAlpha$1(float f) {
        View contentView = getContentView();
        if (contentView.hasOverlappingRendering()) {
            contentView.setLayerType((f == 0.0f || f == 1.0f) ? 0 : 2, null);
        }
        contentView.setAlpha(f);
        if (f == 1.0f) {
            resetAllContentAlphas();
        }
    }

    public void setCurrentAppearInterpolator(Interpolator interpolator) {
        this.mCurrentAppearInterpolator = interpolator;
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableView
    public void setFakeShadowIntensity(float f, float f2, int i, int i2) {
        boolean z = this.mShadowHidden;
        boolean z2 = f == 0.0f;
        this.mShadowHidden = z2;
        if (z2 && z) {
            return;
        }
        FakeShadowView fakeShadowView = this.mFakeShadow;
        float translationZ = (getTranslationZ() + 0.1f) * f;
        if (translationZ == 0.0f) {
            fakeShadowView.mFakeShadow.setVisibility(4);
            return;
        }
        fakeShadowView.mFakeShadow.setVisibility(0);
        fakeShadowView.mFakeShadow.setTranslationZ(Math.max(fakeShadowView.mShadowMinHeight, translationZ));
        fakeShadowView.mFakeShadow.setTranslationX(i2);
        fakeShadowView.mFakeShadow.setTranslationY(i - r4.getHeight());
        if (f2 != fakeShadowView.mOutlineAlpha) {
            fakeShadowView.mOutlineAlpha = f2;
            fakeShadowView.mFakeShadow.invalidateOutline();
        }
    }

    public final void setOutlineRect(float f, float f2, float f3, float f4) {
        this.mHasCustomOutline = true;
        this.mOutlineRect.set((int) f, (int) f2, (int) f3, (int) f4);
        this.mOutlineRect.bottom = (int) Math.max(f2, r6.bottom);
        this.mOutlineRect.right = (int) Math.max(f, r5.right);
        applyRoundnessAndInvalidate();
    }

    public final void setOverrideTintColor(float f, int i) {
        this.mOverrideTint = i;
        this.mOverrideAmount = f;
        setBackgroundTintColor(calculateBgColor(true, true));
    }

    @Override // com.android.systemui.statusbar.notification.row.ExpandableView
    public void setTopOverlap(int i) {
        int i2 = this.mTopOverlap;
        super.setTopOverlap(i);
        if (i2 != i) {
            applyRoundnessAndInvalidate();
        }
        NotificationBackgroundView notificationBackgroundView = this.mBackgroundNormal;
        notificationBackgroundView.mTopOverlap = i;
        notificationBackgroundView.invalidate();
    }

    public final void startAppearAnimation(final boolean z, float f, long j, long j2, final Runnable runnable, final Runnable runnable2, AnimatorListenerAdapter animatorListenerAdapter, ExpandableView.ClipSide clipSide) {
        this.mAnimationTranslationY = f * this.mActualHeight;
        ValueAnimator valueAnimator = this.mAppearAnimator;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.mAppearAnimator = null;
        }
        float f2 = 0.0f;
        if (this.mAppearAnimationFraction == -1.0f) {
            if (z) {
                this.mAppearAnimationFraction = 0.0f;
                this.mAppearAnimationTranslation = this.mAnimationTranslationY;
            } else {
                this.mAppearAnimationFraction = 1.0f;
                this.mAppearAnimationTranslation = 0.0f;
            }
        }
        if (z) {
            this.mCurrentAppearInterpolator = Interpolators.FAST_OUT_SLOW_IN;
            f2 = 1.0f;
        } else {
            this.mCurrentAppearInterpolator = Interpolators.FAST_OUT_SLOW_IN_REVERSE;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.mAppearAnimationFraction, f2);
        this.mAppearAnimator = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setInterpolator(Interpolators.LINEAR);
        this.mAppearAnimator.setDuration((long) (Math.abs(this.mAppearAnimationFraction - f2) * j2));
        ValueAnimator valueAnimator2 = this.mAppearAnimator;
        ActivatableNotificationView$$ExternalSyntheticLambda1 activatableNotificationView$$ExternalSyntheticLambda1 = new ActivatableNotificationView$$ExternalSyntheticLambda1();
        activatableNotificationView$$ExternalSyntheticLambda1.f$0 = this;
        activatableNotificationView$$ExternalSyntheticLambda1.f$1 = clipSide;
        VarHandle.storeStoreFence();
        valueAnimator2.addUpdateListener(activatableNotificationView$$ExternalSyntheticLambda1);
        if (animatorListenerAdapter != null) {
            this.mAppearAnimator.addListener(animatorListenerAdapter);
        }
        setContentAlpha$1(this.mCurrentAppearInterpolator.getInterpolation((MathUtils.constrain(this.mAppearAnimationFraction, 0.55f, 1.0f) - 0.55f) / 0.45f));
        updateAppearRect(clipSide, getWidth(), this.mActualHeight);
        this.mAppearAnimator.addListener(new AnimatorListenerAdapter() { // from class: com.android.systemui.statusbar.notification.row.ActivatableNotificationView.2
            public boolean mRunWithoutInterruptions;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
                this.mRunWithoutInterruptions = false;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                Runnable runnable3 = runnable2;
                if (runnable3 != null) {
                    runnable3.run();
                }
                if (this.mRunWithoutInterruptions) {
                    ActivatableNotificationView.this.enableAppearDrawing(false);
                }
                ActivatableNotificationView.this.onAppearAnimationFinished(z, !this.mRunWithoutInterruptions);
                if (this.mRunWithoutInterruptions) {
                    InteractionJankMonitor.getInstance().end(ActivatableNotificationView.m2577$$Nest$mgetCujType(ActivatableNotificationView.this, z));
                } else {
                    InteractionJankMonitor.getInstance().cancel(ActivatableNotificationView.m2577$$Nest$mgetCujType(ActivatableNotificationView.this, z));
                }
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
                Runnable runnable3 = runnable;
                if (runnable3 != null) {
                    runnable3.run();
                }
                ActivatableNotificationView.this.onAppearAnimationStarted(z);
                this.mRunWithoutInterruptions = true;
                InteractionJankMonitor.getInstance().begin(InteractionJankMonitor.Configuration.Builder.withView(ActivatableNotificationView.m2577$$Nest$mgetCujType(ActivatableNotificationView.this, z), ActivatableNotificationView.this));
            }
        });
        ValueAnimator valueAnimator3 = this.mAppearAnimator;
        Choreographer choreographer = Choreographer.getInstance();
        ActivatableNotificationView$$ExternalSyntheticLambda2 activatableNotificationView$$ExternalSyntheticLambda2 = new ActivatableNotificationView$$ExternalSyntheticLambda2();
        activatableNotificationView$$ExternalSyntheticLambda2.f$0 = this;
        activatableNotificationView$$ExternalSyntheticLambda2.f$1 = valueAnimator3;
        activatableNotificationView$$ExternalSyntheticLambda2.f$2 = z;
        VarHandle.storeStoreFence();
        choreographer.postFrameCallbackDelayed(activatableNotificationView$$ExternalSyntheticLambda2, j);
    }

    public void updateAppearRect(ExpandableView.ClipSide clipSide, int i, int i2) {
        float interpolation = this.mCurrentAppearInterpolator.getInterpolation(this.mAppearAnimationFraction);
        this.mAppearAnimationTranslation = (1.0f - interpolation) * this.mAnimationTranslationY;
        float f = i2;
        float f2 = interpolation * f;
        if (this.mTargetPoint == null) {
            if (clipSide == ExpandableView.ClipSide.TOP) {
                setOutlineRect(0.0f, f - f2, i, f);
                return;
            } else {
                if (clipSide == ExpandableView.ClipSide.BOTTOM) {
                    setOutlineRect(0.0f, 0.0f, i, f2);
                    return;
                }
                return;
            }
        }
        getWidth();
        float f3 = 1.0f - this.mAppearAnimationFraction;
        Point point = this.mTargetPoint;
        int i3 = point.x;
        float f4 = this.mAnimationTranslationY;
        setOutlineRect(i3 * f3, AndroidFlingSpline$$ExternalSyntheticOutline0.m(f4, point.y, f3, f4), i - ((i - i3) * f3), f - ((i2 - r7) * f3));
    }

    public abstract void updateBackgroundColors();

    public void updateBackgroundTint() {
        updateBackgroundTint(false);
    }

    public final void updateColors$2() {
        Context context = getContext();
        this.mNormalColor = context.getResources().getColor(android.R.color.switch_thumb_material_light, context.getTheme());
        this.mOpaqueColor = ((FrameLayout) this).mContext.getColor(android.R.color.materialColorTertiary);
        this.mTintedRippleColor = ((FrameLayout) this).mContext.getColor(R.color.notification_ripple_tinted_color);
        this.mNormalRippleColor = ((FrameLayout) this).mContext.getColor(R.color.notification_ripple_untinted_color);
        this.mBgTint = 0;
        this.mOverrideTint = 0;
        this.mOverrideAmount = 0.0f;
    }

    public boolean usesTransparentBackground() {
        return this.mIsBlurSupported && !this.mOnKeyguard;
    }

    public final void updateBackgroundTint(boolean z) {
        ValueAnimator valueAnimator = this.mBackgroundColorAnimator;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        int i = this.mBgTint != 0 ? this.mTintedRippleColor : this.mNormalRippleColor;
        NotificationBackgroundView notificationBackgroundView = this.mBackgroundNormal;
        Drawable drawable = notificationBackgroundView.mBackground;
        if (drawable instanceof RippleDrawable) {
            ((RippleDrawable) drawable).setColor(ColorStateList.valueOf(i));
            notificationBackgroundView.mRippleColor = Integer.valueOf(i);
        } else {
            notificationBackgroundView.mRippleColor = null;
        }
        int iCalculateBgColor = calculateBgColor(true, true);
        if (!z) {
            setBackgroundTintColor(iCalculateBgColor);
            return;
        }
        int i2 = this.mCurrentBackgroundTint;
        if (iCalculateBgColor != i2) {
            this.mStartTint = i2;
            this.mTargetTint = iCalculateBgColor;
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.mBackgroundColorAnimator = valueAnimatorOfFloat;
            ActivatableNotificationView$$ExternalSyntheticLambda0 activatableNotificationView$$ExternalSyntheticLambda0 = new ActivatableNotificationView$$ExternalSyntheticLambda0();
            activatableNotificationView$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            valueAnimatorOfFloat.addUpdateListener(activatableNotificationView$$ExternalSyntheticLambda0);
            this.mBackgroundColorAnimator.setDuration(360L);
            this.mBackgroundColorAnimator.setInterpolator(Interpolators.LINEAR);
            this.mBackgroundColorAnimator.addListener(new AnimatorListenerAdapter() { // from class: com.android.systemui.statusbar.notification.row.ActivatableNotificationView.1
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    ActivatableNotificationView.this.mBackgroundColorAnimator = null;
                }
            });
            this.mBackgroundColorAnimator.start();
        }
    }

    public void resetAllContentAlphas() {
    }

    public void onAppearAnimationSkipped(boolean z) {
    }

    public void onAppearAnimationStarted(boolean z) {
    }

    public void onAppearAnimationFinished(boolean z, boolean z2) {
    }
}
