package com.android.systemui.statusbar.notification.stack;

import android.app.Notification;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.os.Trace;
import android.util.ArrayMap;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.NotificationHeaderView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.compose.ui.platform.ComposeView;
import androidx.constraintlayout.widget.ConstraintSet;
import com.android.compose.animation.scene.MutableSceneTransitionLayoutState;
import com.android.compose.animation.scene.SceneKey;
import com.android.internal.widget.NotificationExpandButton;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.notifications.ui.composable.row.BundleHeader$Scenes;
import com.android.systemui.statusbar.CrossFadeHelper;
import com.android.systemui.statusbar.NotificationGroupingUtil;
import com.android.systemui.statusbar.TransformableView;
import com.android.systemui.statusbar.notification.NotificationFadeAware;
import com.android.systemui.statusbar.notification.NotificationUtils;
import com.android.systemui.statusbar.notification.Roundable;
import com.android.systemui.statusbar.notification.RoundableState;
import com.android.systemui.statusbar.notification.SourceType$Companion$from$1;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.notification.row.HybridGroupManager;
import com.android.systemui.statusbar.notification.row.NotificationContentView;
import com.android.systemui.statusbar.notification.row.data.repository.BundleRepository;
import com.android.systemui.statusbar.notification.row.domain.interactor.BundleInteractor;
import com.android.systemui.statusbar.notification.row.ui.viewmodel.BundleHeaderViewModel;
import com.android.systemui.statusbar.notification.row.wrapper.BundleHeaderViewWrapper;
import com.android.systemui.statusbar.notification.row.wrapper.NotificationHeaderViewWrapper;
import com.android.systemui.util.PluralMessageFormaterKt;
import com.android.systemui.util.time.impl.SystemClockImpl;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.IntIterator;
import kotlin.ranges.IntProgressionIterator;
import kotlin.ranges.IntRange;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public class NotificationChildrenContainer extends ViewGroup implements NotificationFadeAware, Roundable {
    public static final AnonymousClass1 ALPHA_FADE_IN;
    public static final SourceType$Companion$from$1 FROM_PARENT;
    static final int NUMBER_OF_CHILDREN_BUNDLE_COLLAPSED = 0;
    static final int NUMBER_OF_CHILDREN_BUNDLE_EXPANDED = 50;
    static final int NUMBER_OF_CHILDREN_BUNDLE_SYSTEM_EXPANDED = 30;
    static final int NUMBER_OF_CHILDREN_WHEN_COLLAPSED = 2;
    static final int NUMBER_OF_CHILDREN_WHEN_COLLAPSED_BUNDLED = 5;
    static final int NUMBER_OF_CHILDREN_WHEN_SYSTEM_EXPANDED = 5;
    public int mActualHeight;
    public int mAdditionalExpandedHeaderMargin;
    public final List mAttachedChildren;
    public ComposeView mBundleHeaderView;
    public BundleHeaderViewModel mBundleHeaderViewModel;
    public BundleHeaderViewWrapper mBundleHeaderWrapper;
    public Path mChildClipPath;
    public int mChildPadding;
    public boolean mChildrenExpanded;
    public int mClipBottomAmount;
    public float mCollapsedBottomPadding;
    public int mCollapsedHeaderMargin;
    public ExpandableNotificationRow mContainingNotification;
    public boolean mContainingNotificationIsFaded;
    public ViewGroup mCurrentHeader;
    public int mCurrentHeaderTranslation;
    public float mDividerAlpha;
    public int mDividerHeight;
    public final List mDividers;
    public boolean mEnableShadowOnChildNotifications;
    public ViewState mExpandButtonViewState;
    public final ArrayMap mExpandedClipRect;
    public NotificationHeaderView mGroupHeader;
    public NotificationHeaderViewWrapper mGroupHeaderWrapper;
    public ViewState mGroupOverFlowState;
    public NotificationGroupingUtil mGroupingUtil;
    public ExpandableNotificationRow.AnonymousClass1 mHeaderClickListener;
    public int mHeaderHeight;
    public final Path mHeaderPath;
    public ViewState mHeaderViewState;
    public float mHeaderVisibleAmount;
    public boolean mHideDividersDuringExpand;
    public final HybridGroupManager mHybridGroupManager;
    public boolean mIsMinimized;
    public NotificationChildrenContainerLogger mLogger;
    public int mMinSingleLineHeight;
    public NotificationHeaderView mMinimizedGroupHeader;
    public NotificationHeaderViewWrapper mMinimizedGroupHeaderWrapper;
    public boolean mNeverAppliedGroupState;
    public TextView mOverflowNumber;
    public int mRealHeight;
    public final RoundableState mRoundableState;
    public boolean mShowDividersWhenExpanded;
    public boolean mShowGroupCountInExpander;
    public ViewState mTopLineViewState;
    public int mTranslationForHeader;
    public int mUntruncatedChildCount;
    public boolean mUserLocked;

    /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.stack.NotificationChildrenContainer$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 extends AnimationProperties {
        public AnimationFilter mAnimationFilter;

        @Override // com.android.systemui.statusbar.notification.stack.AnimationProperties
        public final AnimationFilter getAnimationFilter() {
            return this.mAnimationFilter;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.stack.NotificationChildrenContainer$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements Runnable {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ NotificationChildrenContainer this$0;
        public /* synthetic */ View val$divider;

        public /* synthetic */ AnonymousClass2(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            switch (this.$r8$classId) {
                case 0:
                    this.this$0.getOverlay().remove(this.val$divider);
                    break;
                default:
                    this.this$0.removeTransientView(this.val$divider);
                    break;
            }
        }
    }

    static {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        AnimationFilter animationFilter = new AnimationFilter();
        animationFilter.animateAlpha = true;
        anonymousClass1.mAnimationFilter = animationFilter;
        VarHandle.storeStoreFence();
        anonymousClass1.duration = 200L;
        ALPHA_FADE_IN = anonymousClass1;
        FROM_PARENT = SourceType$Companion$from$1.from("FromParent(NCC)");
    }

    public NotificationChildrenContainer(Context context) {
        this(context, null);
    }

    public final void addTransientView(View view, int i) {
        NotificationChildrenContainerLogger notificationChildrenContainerLogger = this.mLogger;
        if (notificationChildrenContainerLogger != null && (view instanceof ExpandableNotificationRow)) {
            String str = ((ExpandableNotificationRow) view).mLoggingKey;
            String str2 = this.mContainingNotification.mLoggingKey;
            LogBuffer logBuffer = notificationChildrenContainerLogger.notificationRenderBuffer;
            LogMessage logMessageObtain = logBuffer.obtain("NotifChildrenContainer", LogLevel.INFO, new NotificationChildrenContainerLogger$$ExternalSyntheticLambda0(1), null);
            LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
            logMessageImpl.str1 = str;
            logMessageImpl.str2 = str2;
            logMessageImpl.int1 = i;
            logBuffer.commit(logMessageObtain);
        }
        super.addTransientView(view, i);
    }

    @Override // com.android.systemui.statusbar.notification.Roundable
    public final void applyRoundnessAndInvalidate() {
        if (getRoundableHeaderWrapper() != null) {
            getRoundableHeaderWrapper().requestTopRoundness(this.mRoundableState.topRoundness, FROM_PARENT, false);
        }
        NotificationHeaderViewWrapper notificationHeaderViewWrapper = this.mMinimizedGroupHeaderWrapper;
        if (notificationHeaderViewWrapper != null) {
            notificationHeaderViewWrapper.requestTopRoundness(this.mRoundableState.topRoundness, FROM_PARENT, false);
        }
        boolean z = true;
        for (int size = ((ArrayList) this.mAttachedChildren).size() - 1; size >= 0; size--) {
            ExpandableNotificationRow expandableNotificationRow = (ExpandableNotificationRow) ((ArrayList) this.mAttachedChildren).get(size);
            if (expandableNotificationRow.getVisibility() != 8) {
                expandableNotificationRow.requestRoundness(0.0f, z ? this.mRoundableState.bottomRoundness : 0.0f, FROM_PARENT, false);
                z = false;
            }
        }
        super.applyRoundnessAndInvalidate();
    }

    public boolean childNeedsExpandedClipPath(ExpandableNotificationRow expandableNotificationRow) {
        return isBundle() && this.mChildrenExpanded && expandableNotificationRow.mIsSummaryWithChildren;
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        boolean z;
        float translationX;
        RectF rectF;
        Path path = this.mChildClipPath;
        boolean z2 = true;
        if (path != null) {
            if (view instanceof ExpandableNotificationRow) {
                ExpandableNotificationRow expandableNotificationRow = (ExpandableNotificationRow) view;
                translationX = expandableNotificationRow.getTranslation();
                rectF = (RectF) this.mExpandedClipRect.get(expandableNotificationRow.mKey);
            } else {
                translationX = view.getTranslationX();
                rectF = null;
            }
            canvas.save();
            if (translationX != 0.0f) {
                path.offset(translationX, 0.0f);
                canvas.clipPath(path);
                path.offset(-translationX, 0.0f);
            } else {
                if (rectF != null) {
                    Path path2 = new Path(path);
                    path2.addRect(rectF, Path.Direction.CW);
                    path = path2;
                }
                canvas.clipPath(path);
            }
            z = true;
        } else {
            z = false;
        }
        if (((view instanceof NotificationHeaderView) || (isBundle() && (view instanceof ComposeView))) && getRoundableHeaderWrapper().hasRoundedCorner()) {
            Roundable roundableHeaderWrapper = getRoundableHeaderWrapper();
            float[] fArr = roundableHeaderWrapper.getRoundableState().radiiBuffer;
            float topCornerRadius = roundableHeaderWrapper.getTopCornerRadius();
            float bottomCornerRadius = roundableHeaderWrapper.getBottomCornerRadius();
            if (fArr.length != 8) {
                throw new IllegalStateException(("Unexpected radiiBuffer size " + fArr.length).toString());
            }
            if (fArr[0] != topCornerRadius || fArr[4] != bottomCornerRadius) {
                Iterator it = new IntRange(0, 3, 1).iterator();
                while (((IntProgressionIterator) it).hasNext()) {
                    fArr[((IntIterator) it).nextInt()] = topCornerRadius;
                }
                Iterator it2 = new IntRange(4, 7, 1).iterator();
                while (((IntProgressionIterator) it2).hasNext()) {
                    fArr[((IntIterator) it2).nextInt()] = bottomCornerRadius;
                }
            }
            this.mHeaderPath.reset();
            this.mHeaderPath.addRoundRect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom(), fArr, Path.Direction.CW);
            if (z) {
                z2 = z;
            } else {
                canvas.save();
            }
            canvas.clipPath(this.mHeaderPath);
            z = z2;
        }
        if (!z) {
            return super.drawChild(canvas, view, j);
        }
        boolean zDrawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return zDrawChild;
    }

    @Override // com.android.systemui.statusbar.notification.Roundable
    public final int getClipHeight() {
        return Math.max(this.mActualHeight - this.mClipBottomAmount, 0);
    }

    public final int getCollapsedHeaderMargin() {
        return isBundle() ? getHeaderHeight$1() : this.mCollapsedHeaderMargin;
    }

    public ViewGroup getCurrentHeaderView() {
        return this.mCurrentHeader;
    }

    public RectF getExpandedClipRect(ExpandableNotificationRow expandableNotificationRow) {
        float width = getWidth() / 2.0f;
        RectF rectF = new RectF();
        rectF.left = -width;
        rectF.top = 0.0f;
        rectF.bottom = this.mContainingNotification.mActualHeight;
        rectF.right = expandableNotificationRow.getWidth() + width;
        return rectF;
    }

    public final float getGroupExpandFraction() {
        int collapsedHeaderMargin;
        if (showingAsLowPriority()) {
            collapsedHeaderMargin = getMaxContentHeight();
        } else {
            collapsedHeaderMargin = getCollapsedHeaderMargin() + this.mCurrentHeaderTranslation + this.mAdditionalExpandedHeaderMargin + this.mDividerHeight;
            int size = ((ArrayList) this.mAttachedChildren).size();
            int maxAllowedVisibleChildren = getMaxAllowedVisibleChildren(true);
            int i = 0;
            for (int i2 = 0; i2 < size && i < maxAllowedVisibleChildren; i2++) {
                collapsedHeaderMargin = (int) (collapsedHeaderMargin + (((ExpandableNotificationRow) ((ArrayList) this.mAttachedChildren).get(i2)).isExpanded(true) ? r7.getMaxExpandHeight() : r7.getShowingLayout().getMinHeight(true)));
                i++;
            }
        }
        int minHeight = getMinHeight(getMaxAllowedVisibleChildren(true), this.mCurrentHeaderTranslation, false);
        return Math.max(0.0f, Math.min(1.0f, (this.mActualHeight - minHeight) / (collapsedHeaderMargin - minHeight)));
    }

    public final int getHeaderHeight$1() {
        return isBundle() ? this.mBundleHeaderView.getMeasuredHeight() : this.mHeaderHeight;
    }

    public final int getIntrinsicHeight() {
        int iInterpolate;
        float maxAllowedVisibleChildren = getMaxAllowedVisibleChildren();
        if (showingAsLowPriority()) {
            return getHeaderHeight$1();
        }
        int collapsedHeaderMargin = getCollapsedHeaderMargin() + this.mCurrentHeaderTranslation;
        int size = ((ArrayList) this.mAttachedChildren).size();
        float groupExpandFraction = this.mUserLocked ? getGroupExpandFraction() : 0.0f;
        boolean z = this.mChildrenExpanded;
        boolean z2 = true;
        int i = 0;
        for (int i2 = 0; i2 < size && i < maxAllowedVisibleChildren; i2++) {
            if (z2) {
                iInterpolate = this.mUserLocked ? (int) (NotificationUtils.interpolate(0.0f, this.mAdditionalExpandedHeaderMargin + this.mDividerHeight, groupExpandFraction) + collapsedHeaderMargin) : collapsedHeaderMargin + (z ? this.mAdditionalExpandedHeaderMargin + this.mDividerHeight : 0);
                z2 = false;
            } else if (this.mUserLocked) {
                iInterpolate = (int) (NotificationUtils.interpolate(this.mChildPadding, this.mDividerHeight, groupExpandFraction) + collapsedHeaderMargin);
            } else {
                iInterpolate = collapsedHeaderMargin + (z ? this.mDividerHeight : this.mChildPadding);
            }
            collapsedHeaderMargin = iInterpolate + ((ExpandableNotificationRow) ((ArrayList) this.mAttachedChildren).get(i2)).getIntrinsicHeight();
            i++;
        }
        if (this.mUserLocked) {
            return (int) (NotificationUtils.interpolate(this.mCollapsedBottomPadding, 0.0f, groupExpandFraction) + collapsedHeaderMargin);
        }
        return !z ? (int) (collapsedHeaderMargin + this.mCollapsedBottomPadding) : collapsedHeaderMargin;
    }

    public int getMaxAllowedVisibleChildren() {
        return getMaxAllowedVisibleChildren(false);
    }

    public final int getMaxContentHeight() {
        if (showingAsLowPriority()) {
            return getMinHeight(5, this.mCurrentHeaderTranslation, true);
        }
        int collapsedHeaderMargin = getCollapsedHeaderMargin() + this.mCurrentHeaderTranslation + this.mAdditionalExpandedHeaderMargin;
        int size = ((ArrayList) this.mAttachedChildren).size();
        int i = 0;
        for (int i2 = 0; i2 < size && i < 8; i2++) {
            collapsedHeaderMargin = (int) (collapsedHeaderMargin + (((ExpandableNotificationRow) ((ArrayList) this.mAttachedChildren).get(i2)).isExpanded(true) ? r5.getMaxExpandHeight() : r5.getShowingLayout().getMinHeight(true)));
            i++;
        }
        return i > 0 ? (i * this.mDividerHeight) + collapsedHeaderMargin : collapsedHeaderMargin;
    }

    public final int getMinHeight(int i, int i2, boolean z) {
        int maxExpandHeight;
        if (!z && showingAsLowPriority()) {
            return getHeaderHeight$1();
        }
        int collapsedHeaderMargin = getCollapsedHeaderMargin() + i2;
        int size = ((ArrayList) this.mAttachedChildren).size();
        int i3 = 0;
        boolean z2 = true;
        for (int i4 = 0; i4 < size && i3 < i; i4++) {
            if (z2) {
                z2 = false;
            } else {
                collapsedHeaderMargin += this.mChildPadding;
            }
            ExpandableNotificationRow expandableNotificationRow = (ExpandableNotificationRow) ((ArrayList) this.mAttachedChildren).get(i4);
            if (expandableNotificationRow.mIsSummaryWithChildren) {
                maxExpandHeight = expandableNotificationRow.isExpanded(true) ? expandableNotificationRow.getMaxExpandHeight() : expandableNotificationRow.getShowingLayout().getMinHeight(true);
            } else if (expandableNotificationRow.getSingleLineView() != null) {
                collapsedHeaderMargin = expandableNotificationRow.getSingleLineView().getHeight() + collapsedHeaderMargin;
                i3++;
            } else {
                maxExpandHeight = this.mMinSingleLineHeight;
            }
            collapsedHeaderMargin += maxExpandHeight;
            i3++;
        }
        return (int) (collapsedHeaderMargin + this.mCollapsedBottomPadding);
    }

    public final int getNumberOfChildrenWhenCollapsed() {
        if (isBundle()) {
            return 0;
        }
        return this.mContainingNotification.mEntryAdapter.isBundled() ? 5 : 2;
    }

    public final Roundable getRoundableHeaderWrapper() {
        return isBundle() ? this.mBundleHeaderWrapper : this.mGroupHeaderWrapper;
    }

    @Override // com.android.systemui.statusbar.notification.Roundable
    public final RoundableState getRoundableState() {
        return this.mRoundableState;
    }

    public final NotificationHeaderViewWrapper getWrapperForView$1(View view) {
        return view == this.mGroupHeader ? this.mGroupHeaderWrapper : this.mMinimizedGroupHeaderWrapper;
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    public final View inflateDivider() {
        View viewInflate = LayoutInflater.from(((ViewGroup) this).mContext).inflate(R.layout.notification_children_divider, (ViewGroup) this, false);
        viewInflate.setAlpha(0.0f);
        return viewInflate;
    }

    public final void initDimens$2() {
        Resources resources = getResources();
        this.mChildPadding = resources.getDimensionPixelOffset(R.dimen.notification_children_padding);
        this.mDividerHeight = resources.getDimensionPixelOffset(R.dimen.notification_children_container_divider_height);
        this.mDividerAlpha = resources.getFloat(R.dimen.notification_divider_alpha);
        this.mHeaderHeight = resources.getDimensionPixelSize(R.dimen.notification_2025_header_height);
        this.mCollapsedHeaderMargin = Notification.Builder.getContentMarginTop(getContext(), R.dimen.notification_2025_children_container_margin_top);
        this.mAdditionalExpandedHeaderMargin = getHeaderHeight$1() - getCollapsedHeaderMargin();
        this.mCollapsedBottomPadding = resources.getDimensionPixelOffset(R.dimen.notification_children_collapsed_bottom_padding);
        this.mEnableShadowOnChildNotifications = resources.getBoolean(R.bool.config_enableShadowOnChildNotifications);
        this.mShowGroupCountInExpander = resources.getBoolean(R.bool.config_showNotificationGroupCountInExpander);
        this.mShowDividersWhenExpanded = resources.getBoolean(R.bool.config_showDividersWhenGroupNotificationExpanded);
        this.mHideDividersDuringExpand = resources.getBoolean(R.bool.config_hideDividersDuringExpand);
        this.mTranslationForHeader = resources.getDimensionPixelOffset(android.R.dimen.notification_header_shrink_min_width) - getCollapsedHeaderMargin();
        HybridGroupManager hybridGroupManager = this.mHybridGroupManager;
        Resources resources2 = hybridGroupManager.mContext.getResources();
        hybridGroupManager.mOverflowNumberSize = resources2.getDimensionPixelSize(R.dimen.group_overflow_number_size);
        hybridGroupManager.mOverflowNumberPadding = resources2.getDimensionPixelSize(R.dimen.group_overflow_number_padding);
        this.mMinSingleLineHeight = getResources().getDimensionPixelSize(R.dimen.conversation_single_line_face_pile_size);
        if (this.mBundleHeaderView != null) {
            Resources resources3 = getResources();
            this.mCollapsedHeaderMargin = getHeaderHeight$1();
            this.mAdditionalExpandedHeaderMargin = 0;
            this.mCollapsedBottomPadding = 0.0f;
            this.mDividerHeight = resources3.getDimensionPixelOffset(R.dimen.bundle_children_container_divider_height);
        }
    }

    public final ViewState initStateForGroupHeader(ViewState viewState) {
        if (viewState == null) {
            viewState = new ViewState(true);
        }
        viewState.initFrom(this.mGroupHeader);
        viewState.hidden = false;
        return viewState;
    }

    public final boolean isBundle() {
        return this.mBundleHeaderView != null;
    }

    public boolean isUserLocked() {
        return this.mUserLocked;
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        updateGroupOverflow();
        BundleHeaderViewWrapper bundleHeaderViewWrapper = this.mBundleHeaderWrapper;
        if (bundleHeaderViewWrapper != null) {
            RoundableState roundableState = bundleHeaderViewWrapper.roundableState;
            float dimension = bundleHeaderViewWrapper.context.getResources().getDimension(R.dimen.notification_bundle_header_height) / 2.0f;
            if (roundableState.maxRadius != dimension) {
                roundableState.maxRadius = dimension;
                roundableState.roundable.applyRoundnessAndInvalidate();
            }
            bundleHeaderViewWrapper.applyRoundnessAndInvalidate();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int iMin = Math.min(((ArrayList) this.mAttachedChildren).size(), isBundle() ? NUMBER_OF_CHILDREN_BUNDLE_EXPANDED : 8);
        for (int i5 = 0; i5 < iMin; i5++) {
            View view = (View) ((ArrayList) this.mAttachedChildren).get(i5);
            view.layout(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
            ((View) ((ArrayList) this.mDividers).get(i5)).layout(0, 0, getWidth(), this.mDividerHeight);
        }
        if (this.mOverflowNumber != null) {
            int width = getLayoutDirection() == 1 ? 0 : getWidth() - this.mOverflowNumber.getMeasuredWidth();
            int measuredWidth = this.mOverflowNumber.getMeasuredWidth() + width;
            TextView textView = this.mOverflowNumber;
            textView.layout(width, 0, measuredWidth, textView.getMeasuredHeight());
        }
        NotificationHeaderView notificationHeaderView = this.mGroupHeader;
        if (notificationHeaderView != null) {
            notificationHeaderView.layout(0, 0, notificationHeaderView.getMeasuredWidth(), this.mGroupHeader.getMeasuredHeight());
        }
        NotificationHeaderView notificationHeaderView2 = this.mMinimizedGroupHeader;
        if (notificationHeaderView2 != null) {
            notificationHeaderView2.layout(0, 0, notificationHeaderView2.getMeasuredWidth(), this.mMinimizedGroupHeader.getMeasuredHeight());
        }
        ComposeView composeView = this.mBundleHeaderView;
        if (composeView != null) {
            composeView.layout(0, 0, composeView.getMeasuredWidth(), this.mBundleHeaderView.getMeasuredHeight());
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        TextView textView;
        Trace.beginSection("NotificationChildrenContainer#onMeasure");
        int mode = View.MeasureSpec.getMode(i2);
        boolean z = mode == 1073741824;
        boolean z2 = mode == Integer.MIN_VALUE;
        int size = View.MeasureSpec.getSize(i2);
        int iMakeMeasureSpec = (z || z2) ? View.MeasureSpec.makeMeasureSpec(size, ConstraintSet.Layout.UNSET_GONE_MARGIN) : i2;
        int size2 = View.MeasureSpec.getSize(i);
        TextView textView2 = this.mOverflowNumber;
        if (textView2 != null) {
            textView2.measure(View.MeasureSpec.makeMeasureSpec(size2, ConstraintSet.Layout.UNSET_GONE_MARGIN), iMakeMeasureSpec);
        }
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(this.mDividerHeight, 1073741824);
        int collapsedHeaderMargin = getCollapsedHeaderMargin() + this.mAdditionalExpandedHeaderMargin;
        int iMin = Math.min(((ArrayList) this.mAttachedChildren).size(), isBundle() ? NUMBER_OF_CHILDREN_BUNDLE_EXPANDED : 8);
        int maxAllowedVisibleChildren = getMaxAllowedVisibleChildren(true);
        int i3 = iMin > maxAllowedVisibleChildren ? maxAllowedVisibleChildren - 1 : -1;
        int i4 = 0;
        while (i4 < iMin) {
            ExpandableNotificationRow expandableNotificationRow = (ExpandableNotificationRow) ((ArrayList) this.mAttachedChildren).get(i4);
            int measuredWidth = (i4 != i3 || (textView = this.mOverflowNumber) == null) ? 0 : textView.getMeasuredWidth();
            NotificationContentView notificationContentView = expandableNotificationRow.mPrivateLayout;
            if (measuredWidth != notificationContentView.mSingleLineWidthIndention) {
                notificationContentView.mSingleLineWidthIndention = measuredWidth;
                notificationContentView.mContainingNotification.forceLayout();
                notificationContentView.forceLayout();
            }
            expandableNotificationRow.measure(i, iMakeMeasureSpec);
            ((View) ((ArrayList) this.mDividers).get(i4)).measure(i, iMakeMeasureSpec2);
            if (expandableNotificationRow.getVisibility() != 8) {
                collapsedHeaderMargin = expandableNotificationRow.getMeasuredHeight() + this.mDividerHeight + collapsedHeaderMargin;
            }
            i4++;
        }
        this.mRealHeight = collapsedHeaderMargin;
        if (mode != 0) {
            collapsedHeaderMargin = Math.min(collapsedHeaderMargin, size);
        }
        int iMakeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(getHeaderHeight$1(), 1073741824);
        NotificationHeaderView notificationHeaderView = this.mGroupHeader;
        if (notificationHeaderView != null) {
            notificationHeaderView.measure(i, iMakeMeasureSpec3);
        }
        NotificationHeaderView notificationHeaderView2 = this.mMinimizedGroupHeader;
        if (notificationHeaderView2 != null) {
            notificationHeaderView2.measure(i, iMakeMeasureSpec3);
        }
        ComposeView composeView = this.mBundleHeaderView;
        if (composeView != null) {
            composeView.measure(i, View.MeasureSpec.makeMeasureSpec(getHeaderHeight$1(), 0));
        }
        setMeasuredDimension(size2, collapsedHeaderMargin);
        Trace.endSection();
    }

    public final void onNotificationUpdated() {
        if (this.mShowGroupCountInExpander) {
            return;
        }
        int color = ((ViewGroup) this).mContext.getColor(android.R.color.materialColorSecondary);
        HybridGroupManager hybridGroupManager = this.mHybridGroupManager;
        TextView textView = this.mOverflowNumber;
        hybridGroupManager.mOverflowNumberColor = color;
        if (textView != null) {
            textView.setTextColor(color);
        }
    }

    public final boolean pointInView(float f, float f2, float f3) {
        float f4 = -f3;
        return f >= f4 && f2 >= f4 && f < ((float) (((ViewGroup) this).mRight - ((ViewGroup) this).mLeft)) + f3 && f2 < ((float) this.mRealHeight) + f3;
    }

    public void recreateLowPriorityHeader(Notification.Builder builder) {
        throw new IllegalStateException("Legacy code path not supported when com.android.systemui.notification_async_group_header_inflation is enabled.");
    }

    public final void removeNotification(ExpandableNotificationRow expandableNotificationRow) {
        int iIndexOf = this.mAttachedChildren.indexOf(expandableNotificationRow);
        this.mAttachedChildren.remove(expandableNotificationRow);
        removeView(expandableNotificationRow);
        View view = (View) this.mDividers.remove(iIndexOf);
        removeView(view);
        getOverlay().add(view);
        AnonymousClass2 anonymousClass2 = new AnonymousClass2(0);
        anonymousClass2.this$0 = this;
        anonymousClass2.val$divider = view;
        VarHandle.storeStoreFence();
        CrossFadeHelper.fadeOut(view, 210L, anonymousClass2);
        expandableNotificationRow.mIsSystemChildExpanded = false;
        expandableNotificationRow.setNotificationFaded(false);
        expandableNotificationRow.setUserLocked(false);
        if (!expandableNotificationRow.mRemoved) {
            NotificationGroupingUtil notificationGroupingUtil = this.mGroupingUtil;
            notificationGroupingUtil.getClass();
            if (expandableNotificationRow.getNotificationViewWrapper() != null) {
                for (int i = 0; i < notificationGroupingUtil.mProcessors.size(); i++) {
                    ((NotificationGroupingUtil.Processor) notificationGroupingUtil.mProcessors.get(i)).apply(expandableNotificationRow, true);
                }
                notificationGroupingUtil.sanitizeTopLineViews(expandableNotificationRow);
            }
        }
        expandableNotificationRow.requestRoundness(0.0f, 0.0f, FROM_PARENT, false);
        applyRoundnessAndInvalidate();
    }

    public final void removeTransientView(View view) {
        NotificationChildrenContainerLogger notificationChildrenContainerLogger = this.mLogger;
        if (notificationChildrenContainerLogger != null && (view instanceof ExpandableNotificationRow)) {
            String str = ((ExpandableNotificationRow) view).mLoggingKey;
            String str2 = this.mContainingNotification.mLoggingKey;
            LogBuffer logBuffer = notificationChildrenContainerLogger.notificationRenderBuffer;
            LogMessage logMessageObtain = logBuffer.obtain("NotifChildrenContainer", LogLevel.INFO, new NotificationChildrenContainerLogger$$ExternalSyntheticLambda0(0), null);
            LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
            logMessageImpl.str1 = str;
            logMessageImpl.str2 = str2;
            logBuffer.commit(logMessageObtain);
        }
        super.removeTransientView(view);
    }

    public final void resetHeaderVisibilityIfNeeded(View view, View view2) {
        if (view == null) {
            return;
        }
        if (view != this.mCurrentHeader && view != view2) {
            getWrapperForView$1(view).setVisible(false);
            view.setVisibility(4);
        }
        if (view != view2 || view.getVisibility() == 0) {
            return;
        }
        getWrapperForView$1(view).setVisible(true);
        view.setVisibility(0);
    }

    public final void setChildrenExpanded(boolean z) {
        this.mChildrenExpanded = z;
        updateExpansionStates();
        NotificationHeaderViewWrapper notificationHeaderViewWrapper = this.mGroupHeaderWrapper;
        if (notificationHeaderViewWrapper != null) {
            notificationHeaderViewWrapper.mExpandButton.setExpanded(z);
        }
        BundleHeaderViewModel bundleHeaderViewModel = this.mBundleHeaderViewModel;
        if (bundleHeaderViewModel != null) {
            BundleInteractor bundleInteractor = bundleHeaderViewModel.interactor;
            BundleRepository bundleRepository = bundleInteractor.repository;
            MutableSceneTransitionLayoutState mutableSceneTransitionLayoutState = (MutableSceneTransitionLayoutState) bundleRepository.state$delegate.getValue();
            if (mutableSceneTransitionLayoutState != null) {
                SceneKey sceneKey = z ? BundleHeader$Scenes.Expanded : BundleHeader$Scenes.Collapsed;
                CoroutineScope coroutineScope = bundleInteractor.composeScope;
                coroutineScope.getClass();
                MutableSceneTransitionLayoutState.setTargetScene$default(mutableSceneTransitionLayoutState, sceneKey, coroutineScope);
            }
            if (!z) {
                ((SystemClockImpl) bundleInteractor.systemClock).getClass();
                bundleRepository.lastCollapseTime$delegate.setValue(Long.valueOf(SystemClock.uptimeMillis()));
            }
        }
        int size = ((ArrayList) this.mAttachedChildren).size();
        for (int i = 0; i < size; i++) {
            ExpandableNotificationRow expandableNotificationRow = (ExpandableNotificationRow) ((ArrayList) this.mAttachedChildren).get(i);
            if (!expandableNotificationRow.mIsSummaryWithChildren) {
                expandableNotificationRow.mChildrenExpanded = z;
                NotificationChildrenContainer notificationChildrenContainer = expandableNotificationRow.mChildrenContainer;
                if (notificationChildrenContainer != null) {
                    notificationChildrenContainer.setChildrenExpanded(z);
                }
                expandableNotificationRow.updateBackgroundForGroupState();
                expandableNotificationRow.updateClickAndFocus();
            }
        }
        NotificationHeaderView notificationHeaderView = this.mGroupHeader;
        if (notificationHeaderView != null) {
            notificationHeaderView.setAcceptAllTouches(this.mChildrenExpanded || this.mUserLocked);
        }
    }

    public final void setNotificationFaded(boolean z) {
        this.mContainingNotificationIsFaded = z;
        NotificationHeaderViewWrapper notificationHeaderViewWrapper = this.mGroupHeaderWrapper;
        if (notificationHeaderViewWrapper != null) {
            notificationHeaderViewWrapper.setNotificationFaded(z);
        }
        NotificationHeaderViewWrapper notificationHeaderViewWrapper2 = this.mMinimizedGroupHeaderWrapper;
        if (notificationHeaderViewWrapper2 != null) {
            notificationHeaderViewWrapper2.setNotificationFaded(z);
        }
        Iterator it = this.mAttachedChildren.iterator();
        while (it.hasNext()) {
            ((ExpandableNotificationRow) it.next()).setNotificationFaded(z);
        }
    }

    public final void setUserLocked(boolean z) {
        this.mUserLocked = z;
        if (!z) {
            updateHeaderVisibility(false);
        }
        int size = ((ArrayList) this.mAttachedChildren).size();
        int i = 0;
        while (true) {
            boolean z2 = true;
            if (i >= size) {
                break;
            }
            ExpandableNotificationRow expandableNotificationRow = (ExpandableNotificationRow) ((ArrayList) this.mAttachedChildren).get(i);
            if (!z || showingAsLowPriority()) {
                z2 = false;
            }
            expandableNotificationRow.setUserLocked(z2);
            i++;
        }
        NotificationHeaderView notificationHeaderView = this.mGroupHeader;
        if (notificationHeaderView != null) {
            notificationHeaderView.setAcceptAllTouches(this.mChildrenExpanded || this.mUserLocked);
        }
    }

    public final boolean showingAsLowPriority() {
        return this.mIsMinimized && !this.mContainingNotification.isExpanded(false);
    }

    public final void updateChildrenClipping() {
        int i;
        boolean z;
        if (this.mContainingNotification.mChildIsExpanding) {
            return;
        }
        int size = ((ArrayList) this.mAttachedChildren).size();
        int i2 = this.mContainingNotification.mActualHeight - this.mClipBottomAmount;
        for (int i3 = 0; i3 < size; i3++) {
            ExpandableNotificationRow expandableNotificationRow = (ExpandableNotificationRow) ((ArrayList) this.mAttachedChildren).get(i3);
            if (expandableNotificationRow.getVisibility() != 8) {
                float translationY = expandableNotificationRow.getTranslationY();
                float f = expandableNotificationRow.mActualHeight + translationY;
                float f2 = i2;
                if (translationY > f2) {
                    i = 0;
                    z = false;
                } else {
                    i = f > f2 ? (int) (f - f2) : 0;
                    z = true;
                }
                if (z != (expandableNotificationRow.getVisibility() == 0)) {
                    expandableNotificationRow.setVisibility(z ? 0 : 4);
                }
                expandableNotificationRow.setClipBottomAmount(i);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void updateExpansionStates() {
        /*
            r5 = this;
            boolean r0 = r5.mChildrenExpanded
            if (r0 != 0) goto L2b
            boolean r0 = r5.mUserLocked
            if (r0 == 0) goto L9
            goto L2b
        L9:
            java.util.List r0 = r5.mAttachedChildren
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            int r0 = r0.size()
            r1 = 0
            r2 = r1
        L13:
            if (r2 >= r0) goto L2b
            java.util.List r3 = r5.mAttachedChildren
            java.util.ArrayList r3 = (java.util.ArrayList) r3
            java.lang.Object r3 = r3.get(r2)
            com.android.systemui.statusbar.notification.row.ExpandableNotificationRow r3 = (com.android.systemui.statusbar.notification.row.ExpandableNotificationRow) r3
            if (r2 != 0) goto L25
            r4 = 1
            if (r0 != r4) goto L25
            goto L26
        L25:
            r4 = r1
        L26:
            r3.mIsSystemChildExpanded = r4
            int r2 = r2 + 1
            goto L13
        L2b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.notification.stack.NotificationChildrenContainer.updateExpansionStates():void");
    }

    public final void updateGroupOverflow() {
        if (this.mShowGroupCountInExpander) {
            NotificationHeaderViewWrapper notificationHeaderViewWrapper = this.mGroupHeaderWrapper;
            View expandButton = notificationHeaderViewWrapper == null ? null : notificationHeaderViewWrapper.getExpandButton();
            if (expandButton instanceof NotificationExpandButton) {
                ((NotificationExpandButton) expandButton).setNumber(this.mUntruncatedChildCount);
            }
            NotificationHeaderViewWrapper notificationHeaderViewWrapper2 = this.mMinimizedGroupHeaderWrapper;
            View expandButton2 = notificationHeaderViewWrapper2 != null ? notificationHeaderViewWrapper2.getExpandButton() : null;
            if (expandButton2 instanceof NotificationExpandButton) {
                ((NotificationExpandButton) expandButton2).setNumber(this.mUntruncatedChildCount);
                return;
            }
            return;
        }
        int i = 1;
        int maxAllowedVisibleChildren = getMaxAllowedVisibleChildren(true);
        int i2 = this.mUntruncatedChildCount;
        if (i2 <= maxAllowedVisibleChildren) {
            View view = this.mOverflowNumber;
            if (view != null) {
                removeView(view);
                if (isShown() && isAttachedToWindow()) {
                    View view2 = this.mOverflowNumber;
                    addTransientView(view2, getTransientViewCount());
                    AnonymousClass2 anonymousClass2 = new AnonymousClass2(i);
                    anonymousClass2.this$0 = this;
                    anonymousClass2.val$divider = view2;
                    VarHandle.storeStoreFence();
                    CrossFadeHelper.fadeOut(view2, 210L, anonymousClass2);
                }
                this.mOverflowNumber = null;
                this.mGroupOverFlowState = null;
                return;
            }
            return;
        }
        int i3 = i2 - maxAllowedVisibleChildren;
        HybridGroupManager hybridGroupManager = this.mHybridGroupManager;
        TextView textView = this.mOverflowNumber;
        if (textView == null) {
            textView = (TextView) ((LayoutInflater) hybridGroupManager.mContext.getSystemService(LayoutInflater.class)).inflate(R.layout.hybrid_overflow_number, (ViewGroup) this, false);
            addView(textView);
            textView.setTextColor(hybridGroupManager.mOverflowNumberColor);
        }
        String string = hybridGroupManager.mContext.getResources().getString(R.string.notification_group_overflow_indicator, Integer.valueOf(i3));
        if (!string.equals(textView.getText())) {
            textView.setText(string);
        }
        textView.setContentDescription(PluralMessageFormaterKt.icuMessageFormat(hybridGroupManager.mContext.getResources(), R.string.notification_group_overflow_description, i3));
        textView.setTextSize(0, hybridGroupManager.mOverflowNumberSize);
        textView.setPaddingRelative(textView.getPaddingStart(), textView.getPaddingTop(), hybridGroupManager.mOverflowNumberPadding, textView.getPaddingBottom());
        textView.setTextColor(hybridGroupManager.mOverflowNumberColor);
        this.mOverflowNumber = textView;
        if (this.mGroupOverFlowState == null) {
            this.mGroupOverFlowState = new ViewState(true);
            this.mNeverAppliedGroupState = true;
        }
    }

    public final void updateHeaderForExpansion(boolean z) {
        NotificationHeaderView notificationHeaderView = this.mGroupHeader;
        if (notificationHeaderView != null) {
            if (z) {
                ColorDrawable colorDrawable = new ColorDrawable();
                colorDrawable.setColor(this.mContainingNotification.calculateBgColor(true, true));
                this.mGroupHeader.setHeaderBackgroundDrawable(colorDrawable);
            } else {
                notificationHeaderView.setHeaderBackgroundDrawable((Drawable) null);
            }
        }
        BundleHeaderViewModel bundleHeaderViewModel = this.mBundleHeaderViewModel;
        if (bundleHeaderViewModel != null) {
            if (!z) {
                bundleHeaderViewModel.backgroundDrawable$delegate.setValue(null);
                return;
            }
            ColorDrawable colorDrawable2 = new ColorDrawable();
            colorDrawable2.setColor(this.mContainingNotification.calculateBgColor(true, true));
            this.mBundleHeaderViewModel.backgroundDrawable$delegate.setValue(colorDrawable2);
        }
    }

    public final void updateHeaderVisibility(boolean z) {
        if (isBundle()) {
            return;
        }
        NotificationHeaderView notificationHeaderView = this.mCurrentHeader;
        NotificationHeaderView notificationHeaderView2 = showingAsLowPriority() ? this.mMinimizedGroupHeader : this.mGroupHeader;
        if (notificationHeaderView == notificationHeaderView2 || notificationHeaderView2 == null) {
            return;
        }
        if (z) {
            if (notificationHeaderView != null) {
                notificationHeaderView.setVisibility(0);
                notificationHeaderView2.setVisibility(0);
                TransformableView wrapperForView$1 = getWrapperForView$1(notificationHeaderView2);
                TransformableView wrapperForView$12 = getWrapperForView$1(notificationHeaderView);
                wrapperForView$1.transformFrom(wrapperForView$12);
                NotificationChildrenContainer$$ExternalSyntheticLambda1 notificationChildrenContainer$$ExternalSyntheticLambda1 = new NotificationChildrenContainer$$ExternalSyntheticLambda1();
                notificationChildrenContainer$$ExternalSyntheticLambda1.f$0 = this;
                VarHandle.storeStoreFence();
                wrapperForView$12.transformTo(wrapperForView$1, notificationChildrenContainer$$ExternalSyntheticLambda1);
                float f = notificationHeaderView2 == this.mGroupHeader ? 1.0f : 0.0f;
                float f2 = 1.0f - f;
                int size = ((ArrayList) this.mAttachedChildren).size();
                for (int i = 0; i < size && i < 5; i++) {
                    ExpandableNotificationRow expandableNotificationRow = (ExpandableNotificationRow) ((ArrayList) this.mAttachedChildren).get(i);
                    expandableNotificationRow.setAlpha(f2);
                    ViewState viewState = new ViewState(true);
                    viewState.initFrom(expandableNotificationRow);
                    viewState.setAlpha(f);
                    AnonymousClass1 anonymousClass1 = ALPHA_FADE_IN;
                    anonymousClass1.delay = i * NUMBER_OF_CHILDREN_BUNDLE_EXPANDED;
                    viewState.animateTo(expandableNotificationRow, anonymousClass1);
                }
            } else {
                z = false;
            }
        }
        if (!z) {
            getWrapperForView$1(notificationHeaderView2).setVisible(true);
            notificationHeaderView2.setVisibility(0);
            if (notificationHeaderView != null) {
                NotificationHeaderViewWrapper wrapperForView$13 = getWrapperForView$1(notificationHeaderView);
                if (wrapperForView$13 != null) {
                    wrapperForView$13.setVisible(false);
                }
                notificationHeaderView.setVisibility(4);
            }
        }
        resetHeaderVisibilityIfNeeded(this.mGroupHeader, notificationHeaderView2);
        resetHeaderVisibilityIfNeeded(this.mMinimizedGroupHeader, notificationHeaderView2);
        this.mCurrentHeader = notificationHeaderView2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:90:0x01e3  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01f3  */
    /* JADX WARN: Type inference failed for: r13v0 */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v3 */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r13v6 */
    /* JADX WARN: Type inference failed for: r13v7 */
    /* JADX WARN: Type inference failed for: r13v8 */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v23 */
    /* JADX WARN: Type inference failed for: r8v3, types: [int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void updateState(com.android.systemui.statusbar.notification.stack.ExpandableViewState r20) {
        /*
            Method dump skipped, instruction units count: 540
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.notification.stack.NotificationChildrenContainer.updateState(com.android.systemui.statusbar.notification.stack.ExpandableViewState):void");
    }

    public NotificationChildrenContainer(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public int getMaxAllowedVisibleChildren(boolean z) {
        if (isBundle()) {
            if (!this.mContainingNotification.isGroupExpanded$1() && !this.mContainingNotification.mUserLocked) {
                return getNumberOfChildrenWhenCollapsed();
            }
            if (isBundle()) {
                return NUMBER_OF_CHILDREN_BUNDLE_EXPANDED;
            }
            return 8;
        }
        if (!z && ((this.mChildrenExpanded || this.mContainingNotification.mUserLocked) && !showingAsLowPriority())) {
            if (isBundle()) {
                return NUMBER_OF_CHILDREN_BUNDLE_EXPANDED;
            }
            return 8;
        }
        if (!this.mIsMinimized) {
            ExpandableNotificationRow expandableNotificationRow = this.mContainingNotification;
            if ((expandableNotificationRow.mOnKeyguard || !expandableNotificationRow.isExpanded(false)) && (!this.mContainingNotification.isHeadsUpState() || !this.mContainingNotification.canShowHeadsUp$1())) {
                return getNumberOfChildrenWhenCollapsed();
            }
        }
        if (isBundle()) {
            return NUMBER_OF_CHILDREN_BUNDLE_SYSTEM_EXPANDED;
        }
        return 5;
    }

    public NotificationChildrenContainer(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0);
    }

    public NotificationChildrenContainer(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.mDividers = new ArrayList();
        this.mAttachedChildren = new ArrayList();
        this.mChildClipPath = null;
        this.mHeaderPath = new Path();
        this.mCurrentHeaderTranslation = 0;
        this.mHeaderVisibleAmount = 1.0f;
        this.mContainingNotificationIsFaded = false;
        this.mExpandedClipRect = new ArrayMap();
        this.mHybridGroupManager = new HybridGroupManager(getContext());
        this.mRoundableState = new RoundableState(this, this, 0.0f);
        initDimens$2();
        setClipChildren(false);
    }
}
