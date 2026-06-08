package com.android.systemui.statusbar.notification.row;

import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.FloatProperty;
import android.util.IndentingPrintWriter;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.dynamicanimation.animation.DynamicAnimation;
import androidx.dynamicanimation.animation.SpringAnimation;
import com.android.systemui.Dumpable;
import com.android.systemui.statusbar.NotificationShelf;
import com.android.systemui.statusbar.StatusBarIconView;
import com.android.systemui.statusbar.notification.PhysicsProperty;
import com.android.systemui.statusbar.notification.Roundable;
import com.android.systemui.statusbar.notification.RoundableState;
import com.android.systemui.statusbar.notification.stack.ExpandableViewState;
import com.android.systemui.statusbar.notification.stack.MagneticRowListener;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout;
import com.android.systemui.statusbar.notification.stack.OnboardingAffordanceView;
import com.android.systemui.statusbar.notification.stack.ViewState;
import com.android.systemui.util.DumpUtilsKt;
import com.android.wm.shell.R;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ExpandableView extends FrameLayout implements Dumpable, Roundable {
    public static final PhysicsProperty HEIGHT_PROPERTY = new PhysicsProperty(R.id.height_animator_tag, new AnonymousClass1("ActualHeight"));
    public static final Rect mClipRect = new Rect();
    public int mActualHeight;
    public int mBottomOverlap;
    public boolean mChangingPosition;
    public int mClipBottomAmount;
    public boolean mClipToActualHeight;
    public int mClipTopAmount;
    public int mContentShift;
    public float mExtraWidthForClipping;
    public boolean mInRemovalAnimation;
    public boolean mInShelf;
    public SpringAnimation mMagneticAnimator;
    public MagneticRowListener mMagneticRowListener;
    public final ArrayList mMatchParentViews;
    public int mMinimumHeightForClipping;
    public NotificationStackScrollLayout.AnonymousClass6 mOnHeightChangedListener;
    public RoundableState mRoundableState;
    public int mTopOverlap;
    public boolean mTransformingInShelf;
    public ViewGroup mTransientContainer;
    public final ExpandableViewState mViewState;
    public boolean mWillBeGone;

    /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.row.ExpandableView$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 extends FloatProperty {
        @Override // android.util.Property
        public final Float get(Object obj) {
            return Float.valueOf(((ExpandableView) ((View) obj)).mActualHeight);
        }

        @Override // android.util.FloatProperty
        public final void setValue(Object obj, float f) {
            ((ExpandableView) ((View) obj)).setActualHeight((int) f, true);
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.row.ExpandableView$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements MagneticRowListener {
        public /* synthetic */ ExpandableView this$0;

        public final void cancelMagneticAnimations() {
            this.this$0.mMagneticAnimator.cancel();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class ClipSide {
        public static final /* synthetic */ ClipSide[] $VALUES;
        public static final ClipSide BOTTOM;
        public static final ClipSide TOP;

        static {
            ClipSide clipSide = new ClipSide("TOP", 0);
            TOP = clipSide;
            ClipSide clipSide2 = new ClipSide("BOTTOM", 1);
            BOTTOM = clipSide2;
            $VALUES = new ClipSide[]{clipSide, clipSide2};
        }

        public static ClipSide valueOf(String str) {
            return (ClipSide) Enum.valueOf(ClipSide.class, str);
        }

        public static ClipSide[] values() {
            return (ClipSide[]) $VALUES.clone();
        }
    }

    public ExpandableView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mRoundableState = null;
        this.mTopOverlap = 0;
        this.mBottomOverlap = 0;
        this.mMinimumHeightForClipping = 0;
        this.mExtraWidthForClipping = 0.0f;
        this.mMatchParentViews = new ArrayList();
        this.mClipToActualHeight = true;
        this.mChangingPosition = false;
        this.mMagneticAnimator = new SpringAnimation(this, DynamicAnimation.TRANSLATION_X);
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        this.mMagneticRowListener = anonymousClass2;
        this.mViewState = createExpandableViewState();
        this.mContentShift = getResources().getDimensionPixelSize(R.dimen.shelf_transform_content_shift);
    }

    public boolean areChildrenExpanded() {
        return false;
    }

    public boolean canExpandableViewBeDismissed() {
        return false;
    }

    public ExpandableViewState createExpandableViewState() {
        return new ExpandableViewState(true);
    }

    public void dump(PrintWriter printWriter, String[] strArr) {
        IndentingPrintWriter indentingPrintWriterAsIndenting = DumpUtilsKt.asIndenting(printWriter);
        indentingPrintWriterAsIndenting.println(getClass().getSimpleName());
        ExpandableView$$ExternalSyntheticLambda0 expandableView$$ExternalSyntheticLambda0 = new ExpandableView$$ExternalSyntheticLambda0();
        expandableView$$ExternalSyntheticLambda0.f$0 = this;
        expandableView$$ExternalSyntheticLambda0.f$1 = indentingPrintWriterAsIndenting;
        expandableView$$ExternalSyntheticLambda0.f$2 = strArr;
        VarHandle.storeStoreFence();
        DumpUtilsKt.withIncreasedIndent(indentingPrintWriterAsIndenting, expandableView$$ExternalSyntheticLambda0);
    }

    public void getBoundsOnScreen(Rect rect, boolean z) {
        super.getBoundsOnScreen(rect, z);
        if (getTranslationY() + getTop() < 0.0f) {
            rect.top = (int) (getTranslationY() + getTop() + rect.top);
        }
        rect.bottom = rect.top + this.mActualHeight;
        rect.top = Math.max(0, Math.max(this.mClipTopAmount, this.mTopOverlap)) + rect.top;
    }

    public int getClipHeight() {
        int iMax = Math.max(this.mClipTopAmount, this.mTopOverlap);
        return Math.max(Math.max((this.mActualHeight - iMax) - Math.max(this.mClipBottomAmount, this.mBottomOverlap), 0), this.mMinimumHeightForClipping);
    }

    public int getCollapsedHeight() {
        return getHeight();
    }

    @Override // android.view.View
    public final void getDrawingRect(Rect rect) {
        super.getDrawingRect(rect);
        rect.left = (int) (getTranslationX() + rect.left);
        rect.right = (int) (getTranslationX() + rect.right);
        rect.bottom = (int) (getTranslationY() + rect.top + this.mActualHeight);
        rect.top = (int) (getTranslationY() + Math.max(this.mClipTopAmount, this.mTopOverlap) + rect.top);
    }

    public float getHeaderVisibleAmount() {
        return 1.0f;
    }

    public int getHeadsUpHeightWithoutHeader() {
        return getHeight();
    }

    public int getHeightWithoutLockscreenConstraints() {
        return getHeight();
    }

    public int getIntrinsicHeight() {
        return getHeight();
    }

    public int getMaxContentHeight() {
        return getHeight();
    }

    public int getMinHeight(boolean z) {
        return getHeight();
    }

    public float getOutlineAlpha() {
        return 0.0f;
    }

    public int getOutlineTranslation() {
        return 0;
    }

    public int getPinnedHeadsUpHeight() {
        return getIntrinsicHeight();
    }

    public final int getRelativeTopPadding(View view) {
        int top = 0;
        while (view.getParent() instanceof ViewGroup) {
            top += view.getTop();
            view = (View) view.getParent();
            if (view == this) {
                break;
            }
        }
        return top;
    }

    public RoundableState getRoundableState() {
        if (this.mRoundableState == null) {
            this.mRoundableState = new RoundableState(this, this, 0.0f);
        }
        return this.mRoundableState;
    }

    public StatusBarIconView getShelfIcon() {
        return null;
    }

    public View getShelfTransformationTarget() {
        return null;
    }

    public float getTranslation() {
        return getTranslationX();
    }

    public boolean hasExpandingChild() {
        return false;
    }

    @Override // android.view.View
    public boolean hasOverlappingRendering() {
        return super.hasOverlappingRendering() && this.mActualHeight <= getHeight();
    }

    public boolean isAboveShelf() {
        return false;
    }

    public boolean isBackgroundOpaque() {
        return this instanceof OnboardingAffordanceView;
    }

    public boolean isChildInGroup() {
        return false;
    }

    public boolean isContentExpandable() {
        return false;
    }

    public boolean isExpandAnimationRunning() {
        return false;
    }

    public boolean isGroupExpanded$1() {
        return false;
    }

    public boolean isGroupExpansionChanging() {
        return false;
    }

    public boolean isHeadsUpAnimatingAway() {
        return false;
    }

    public boolean isHeadsUpState() {
        return false;
    }

    public boolean isPinned() {
        return false;
    }

    public boolean isSummaryWithChildren() {
        return false;
    }

    public boolean isTransparent() {
        return false;
    }

    public boolean mustStayOnScreen() {
        return false;
    }

    public boolean needsClippingToShelf() {
        return !(this instanceof NotificationShelf);
    }

    public void notifyHeightChanged(boolean z) {
        NotificationStackScrollLayout.AnonymousClass6 anonymousClass6 = this.mOnHeightChangedListener;
        if (anonymousClass6 != null) {
            anonymousClass6.this$0.onChildHeightChanged(this, z);
        }
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.mContentShift = getResources().getDimensionPixelSize(R.dimen.shelf_transform_content_shift);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        updateClipping$1();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i2);
        int paddingEnd = getPaddingEnd() + getPaddingStart();
        int mode = View.MeasureSpec.getMode(i2);
        int iMin = Integer.MAX_VALUE;
        if (mode != 0 && size != 0) {
            iMin = Math.min(size, Integer.MAX_VALUE);
        }
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iMin, ConstraintSet.Layout.UNSET_GONE_MARGIN);
        int childCount = getChildCount();
        int i3 = 0;
        int iMax = 0;
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = getChildAt(i4);
            if (childAt.getVisibility() != 8) {
                ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                int i5 = layoutParams.height;
                if (i5 != -1) {
                    childAt.measure(FrameLayout.getChildMeasureSpec(i, paddingEnd, layoutParams.width), i5 >= 0 ? View.MeasureSpec.makeMeasureSpec(Math.min(i5, iMin), 1073741824) : iMakeMeasureSpec);
                    iMax = Math.max(iMax, childAt.getMeasuredHeight());
                } else {
                    this.mMatchParentViews.add(childAt);
                }
            }
        }
        if (mode != 1073741824) {
            size = Math.min(iMin, iMax);
        }
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(size, 1073741824);
        ArrayList arrayList = this.mMatchParentViews;
        int size2 = arrayList.size();
        while (i3 < size2) {
            Object obj = arrayList.get(i3);
            i3++;
            View view = (View) obj;
            view.measure(FrameLayout.getChildMeasureSpec(i, paddingEnd, view.getLayoutParams().width), iMakeMeasureSpec2);
        }
        this.mMatchParentViews.clear();
        setMeasuredDimension(View.MeasureSpec.getSize(i), size);
    }

    public void performAddAnimation(long j, long j2) {
        performAddAnimation(j, j2, false, false, null);
    }

    public abstract void performAddAnimation(long j, long j2, boolean z, boolean z2, Runnable runnable);

    public abstract long performRemoveAnimation(long j, float f, boolean z, boolean z2, Runnable runnable, Runnable runnable2, AnimatorListenerAdapter animatorListenerAdapter, ClipSide clipSide);

    public boolean pointInView(float f, float f2, float f3) {
        return f >= (-f3) && f2 >= ((float) Math.max(Math.max(0, this.mClipTopAmount), this.mTopOverlap)) - f3 && f < ((float) (((FrameLayout) this).mRight - ((FrameLayout) this).mLeft)) + f3 && f2 < ((float) this.mActualHeight) + f3;
    }

    public void removeFromTransientContainer() {
        ViewGroup viewGroup = this.mTransientContainer;
        if (viewGroup == null) {
            return;
        }
        ViewParent parent = getParent();
        if (parent == viewGroup) {
            viewGroup.removeTransientView(this);
            this.mTransientContainer = null;
            return;
        }
        Log.w("ExpandableView", "Expandable view " + this + " has transient container " + viewGroup + " but different parent " + parent);
        this.mTransientContainer = null;
    }

    public final void removeFromTransientContainerForAdditionTo(ViewGroup viewGroup) {
        ViewParent parent = getParent();
        ViewGroup viewGroup2 = this.mTransientContainer;
        if (parent == null || parent == viewGroup) {
            removeFromTransientContainer();
            return;
        }
        if (viewGroup2 == null) {
            throw new IllegalStateException("Can't add view " + this + " to container " + viewGroup + "; current parent " + parent + " is not a transient container");
        }
        if (viewGroup2 != parent) {
            throw new IllegalStateException("Expandable view " + this + " has transient container " + viewGroup2 + " but different parent " + parent);
        }
        Log.w("ExpandableView", "Removing view " + this + " from transient container " + viewGroup2 + " in preparation for moving to parent " + viewGroup);
        viewGroup2.removeTransientView(this);
        this.mTransientContainer = null;
    }

    public final void resetViewState$1() {
        this.mViewState.height = getIntrinsicHeight();
        this.mViewState.gone = getVisibility() == 8;
        this.mViewState.setAlpha(1.0f);
        ExpandableViewState expandableViewState = this.mViewState;
        expandableViewState.notGoneIndex = -1;
        expandableViewState.setXTranslation(getTranslationX());
        ExpandableViewState expandableViewState2 = this.mViewState;
        expandableViewState2.hidden = false;
        float scaleX = getScaleX();
        if (ViewState.isValidFloat("scaleX", scaleX)) {
            expandableViewState2.mScaleX = scaleX;
        }
        ExpandableViewState expandableViewState3 = this.mViewState;
        float scaleY = getScaleY();
        expandableViewState3.getClass();
        if (ViewState.isValidFloat("scaleY", scaleY)) {
            expandableViewState3.mScaleY = scaleY;
        }
        ExpandableViewState expandableViewState4 = this.mViewState;
        expandableViewState4.inShelf = false;
        expandableViewState4.headsUpIsVisible = false;
        if (this instanceof ExpandableNotificationRow) {
            ExpandableNotificationRow expandableNotificationRow = (ExpandableNotificationRow) this;
            List attachedChildren = expandableNotificationRow.getAttachedChildren();
            if (!expandableNotificationRow.mIsSummaryWithChildren || attachedChildren == null) {
                return;
            }
            Iterator it = attachedChildren.iterator();
            while (it.hasNext()) {
                ((ExpandableNotificationRow) it.next()).resetViewState$1();
            }
        }
    }

    public void setActualHeight(int i, boolean z) {
        if (this.mActualHeight != i) {
            this.mActualHeight = i;
            updateClipping$1();
            if (z) {
                notifyHeightChanged(false);
            }
        }
    }

    public void setBottomOverlap(int i) {
        if (i != this.mBottomOverlap) {
            this.mBottomOverlap = i;
            updateClipping$1();
        }
    }

    public void setClipBottomAmount(int i) {
        this.mClipBottomAmount = i;
        updateClipping$1();
    }

    public void setClipTopAmount(int i) {
        this.mClipTopAmount = i;
        updateClipping$1();
    }

    public final void setFinalActualHeight(int i) {
        HEIGHT_PROPERTY.setFinalValue(this, i);
    }

    @Override // android.view.View
    public final void setLayerType(int i, Paint paint) {
        if (i == 0 || hasOverlappingRendering()) {
            super.setLayerType(i, paint);
        }
    }

    public void setTopOverlap(int i) {
        if (i != this.mTopOverlap) {
            this.mTopOverlap = i;
            updateClipping$1();
        }
    }

    public void setTranslation(float f) {
        setTranslationX(f);
    }

    public boolean shouldClipToActualHeight() {
        return true;
    }

    public boolean showingPulsing() {
        return false;
    }

    public void updateClipping$1() {
        if (!this.mClipToActualHeight || !shouldClipToActualHeight()) {
            setClipBounds(null);
            return;
        }
        int iMax = Math.max(this.mClipTopAmount, this.mTopOverlap);
        int iMax2 = Math.max(Math.max(this.mActualHeight - Math.max(this.mClipBottomAmount, this.mBottomOverlap), iMax), this.mMinimumHeightForClipping);
        Rect rect = mClipRect;
        rect.set(ConstraintSet.Layout.UNSET_GONE_MARGIN, iMax, Integer.MAX_VALUE, iMax2);
        setClipBounds(rect);
    }

    public void cancelTranslationAnimations() {
    }

    public void markHeadsUpSeen() {
    }

    public void setActualHeightAnimating(boolean z) {
    }

    public void setHideSensitiveForIntrinsicHeight(boolean z) {
    }

    public void setFakeShadowIntensity(float f, float f2, int i, int i2) {
    }

    public void setHideSensitive(boolean z, boolean z2, long j, long j2) {
    }
}
