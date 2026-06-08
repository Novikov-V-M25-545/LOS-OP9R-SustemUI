package com.android.systemui.statusbar.notification.row;

import android.app.PendingIntent;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.RemoteException;
import android.service.notification.StatusBarNotification;
import android.util.ArrayMap;
import android.util.AttributeSet;
import android.util.IndentingPrintWriter;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.viewpager.widget.ViewPager$$ExternalSyntheticOutline0;
import com.android.internal.logging.UiEventLogger;
import com.android.internal.statusbar.IStatusBarService;
import com.android.systemui.dagger.DaggerReferenceGlobalRootComponent;
import com.android.systemui.statusbar.NotificationRemoteInputManager$$ExternalSyntheticLambda1;
import com.android.systemui.statusbar.RemoteInputController;
import com.android.systemui.statusbar.SmartReplyController;
import com.android.systemui.statusbar.TransformableView;
import com.android.systemui.statusbar.notification.NotificationFadeAware;
import com.android.systemui.statusbar.notification.NotificationUtils;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.people.PeopleNotificationIdentifierImpl;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.notification.row.NotificationMenuRow;
import com.android.systemui.statusbar.notification.row.wrapper.NotificationCompactHeadsUpTemplateViewWrapper;
import com.android.systemui.statusbar.notification.row.wrapper.NotificationCustomViewWrapper;
import com.android.systemui.statusbar.notification.row.wrapper.NotificationViewWrapper;
import com.android.systemui.statusbar.policy.InflatedSmartReplyState;
import com.android.systemui.statusbar.policy.InflatedSmartReplyViewHolder;
import com.android.systemui.statusbar.policy.RemoteInputView;
import com.android.systemui.statusbar.policy.RemoteInputViewController;
import com.android.systemui.statusbar.policy.RemoteInputViewControllerImpl;
import com.android.systemui.statusbar.policy.SmartReplyConstants;
import com.android.systemui.statusbar.policy.SmartReplyStateInflaterKt;
import com.android.systemui.statusbar.policy.SmartReplyView;
import com.android.systemui.util.DumpUtilsKt;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.PriorityQueue;
import kotlin.collections.EmptyList;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public class NotificationContentView extends FrameLayout implements NotificationFadeAware {
    public static final boolean DEBUG = Log.isLoggable("NotificationContentView", 3);
    public boolean mAnimate;
    public int mAnimationStartVisibleType;
    public boolean mBeforeN;
    public int mBottomOverlap;
    public boolean mBubblesEnabledForUser;
    public RemoteInputView mCachedExpandedRemoteInput;
    public RemoteInputViewController mCachedExpandedRemoteInputViewController;
    public int mClipBottomAmount;
    public final Rect mClipBounds;
    public boolean mClipToActualHeight;
    public int mClipTopAmount;
    public ExpandableNotificationRow mContainingNotification;
    public boolean mContentAnimating;
    public int mContentHeight;
    public int mContentHeightAtAnimationStart;
    public View mContractedChild;
    public NotificationViewWrapper mContractedWrapper;
    public InflatedSmartReplyState mCurrentSmartReplyState;
    public final AnonymousClass1 mEnableAnimationPredrawListener;
    public ExpandableNotificationRow.AnonymousClass1 mExpandClickListener;
    public boolean mExpandable;
    public View mExpandedChild;
    public InflatedSmartReplyViewHolder mExpandedInflatedSmartReplies;
    public RemoteInputView mExpandedRemoteInput;
    public RemoteInputViewController mExpandedRemoteInputController;
    public SmartReplyView mExpandedSmartReplyView;
    public NotificationRemoteInputManager$$ExternalSyntheticLambda1 mExpandedVisibleListener;
    public NotificationViewWrapper mExpandedWrapper;
    public boolean mFocusOnVisibilityChange;
    public boolean mForceSelectNextLayout;
    public boolean mHeadsUpAnimatingAway;
    public View mHeadsUpChild;
    public int mHeadsUpHeight;
    public InflatedSmartReplyViewHolder mHeadsUpInflatedSmartReplies;
    public SmartReplyView mHeadsUpSmartReplyView;
    public NotificationViewWrapper mHeadsUpWrapper;
    public boolean mIsChildInGroup;
    public boolean mIsContentExpandable;
    public boolean mIsHUNCompact;
    public boolean mIsHeadsUp;
    public boolean mLegacy;
    public int mMinContractedHeight;
    public int mMinSingleLineHeight;
    public int mNotificationMaxHeight;
    public final ArrayMap mOnContentViewInactiveListeners;
    public PeopleNotificationIdentifierImpl mPeopleIdentifier;
    public PendingIntent mPreviousExpandedRemoteInputIntent;
    public RemoteInputController mRemoteInputController;
    public DaggerReferenceGlobalRootComponent.RemoteInputViewSubcomponentFactory mRemoteInputSubcomponentFactory;
    public boolean mRemoteInputVisible;
    public StatusBarNotification mSbn;
    public NotificationViewWrapper mShownWrapper;
    protected HybridNotificationView mSingleLineView;
    public int mSingleLineWidthIndention;
    public int mSmallHeight;
    public SmartReplyConstants mSmartReplyConstants;
    public SmartReplyController mSmartReplyController;
    public IStatusBarService mStatusBarService;
    public int mTopOverlap;
    public int mTransformationStartVisibleType;
    public UiEventLogger mUiEventLogger;
    public int mUnrestrictedContentHeight;
    public boolean mUserExpanding;
    public int mVisibleType;

    /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.row.NotificationContentView$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements ViewTreeObserver.OnPreDrawListener {
        public /* synthetic */ NotificationContentView this$0;

        /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.row.NotificationContentView$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class RunnableC03681 implements Runnable {
            public /* synthetic */ AnonymousClass1 this$1;

            @Override // java.lang.Runnable
            public final void run() {
                this.this$1.this$0.mAnimate = true;
            }
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public final boolean onPreDraw() {
            NotificationContentView notificationContentView = this.this$0;
            RunnableC03681 runnableC03681 = new RunnableC03681();
            runnableC03681.this$1 = this;
            VarHandle.storeStoreFence();
            notificationContentView.post(runnableC03681);
            this.this$0.getViewTreeObserver().removeOnPreDrawListener(this);
            return true;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.row.NotificationContentView$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements Runnable {
        public /* synthetic */ NotificationContentView this$0;
        public /* synthetic */ TransformableView val$hiddenView;

        @Override // java.lang.Runnable
        public final void run() {
            TransformableView transformableView = this.val$hiddenView;
            NotificationContentView notificationContentView = this.this$0;
            if (transformableView != notificationContentView.getTransformableViewForVisibleType(notificationContentView.mVisibleType)) {
                this.val$hiddenView.setVisible(false);
            }
            NotificationContentView notificationContentView2 = this.this$0;
            notificationContentView2.mAnimationStartVisibleType = -1;
            notificationContentView2.notifySubtreeForAccessibilityContentChange();
        }
    }

    public NotificationContentView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mClipBounds = new Rect();
        this.mShownWrapper = null;
        this.mVisibleType = -1;
        this.mOnContentViewInactiveListeners = new ArrayMap();
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mEnableAnimationPredrawListener = anonymousClass1;
        this.mClipToActualHeight = true;
        this.mAnimationStartVisibleType = -1;
        this.mForceSelectNextLayout = true;
        this.mContentHeightAtAnimationStart = -1;
        new HybridGroupManager(getContext());
        this.mMinContractedHeight = getResources().getDimensionPixelSize(R.dimen.min_notification_layout_height);
        this.mMinSingleLineHeight = getResources().getDimensionPixelSize(R.dimen.conversation_single_line_face_pile_size);
    }

    public static void applyExternalSmartReplyState(View view, InflatedSmartReplyState inflatedSmartReplyState) {
        List list;
        boolean z = inflatedSmartReplyState != null && inflatedSmartReplyState.hasPhishingAction;
        View viewFindViewById = view.findViewById(android.R.id.pin_new_text);
        if (viewFindViewById != null) {
            if (DEBUG) {
                Log.d("NotificationContentView", "Setting 'phishing_alert' view visible=" + z + ".");
            }
            viewFindViewById.setVisibility(z ? 0 : 8);
        }
        if (inflatedSmartReplyState != null) {
            InflatedSmartReplyState.SuppressedActions suppressedActions = inflatedSmartReplyState.suppressedActions;
            list = suppressedActions != null ? suppressedActions.suppressedActionIndices : EmptyList.INSTANCE;
        } else {
            list = Collections.EMPTY_LIST;
        }
        ViewGroup viewGroup = (ViewGroup) view.findViewById(android.R.id.action_menu_presenter);
        if (viewGroup != null) {
            if (DEBUG && !list.isEmpty()) {
                Log.d("NotificationContentView", "Suppressing actions with indices: " + list);
            }
            int i = 0;
            for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                View childAt = viewGroup.getChildAt(i2);
                Object tag = childAt.getTag(android.R.id.notification_material_reply_text_1);
                if ((tag instanceof Integer) && list.contains(tag)) {
                    childAt.setVisibility(8);
                    i++;
                } else {
                    childAt.setVisibility(0);
                }
            }
            if (i >= viewGroup.getChildCount()) {
                viewGroup.setVisibility(8);
            }
        }
    }

    public static SmartReplyView applySmartReplyView(View view, InflatedSmartReplyState inflatedSmartReplyState, ExpandableNotificationRow expandableNotificationRow, StatusBarNotification statusBarNotification, InflatedSmartReplyViewHolder inflatedSmartReplyViewHolder) {
        SmartReplyView smartReplyView;
        View viewFindViewById = view.findViewById(android.R.id.sms_short_code_detail_layout);
        SmartReplyView smartReplyView2 = null;
        if (!(viewFindViewById instanceof LinearLayout)) {
            return null;
        }
        LinearLayout linearLayout = (LinearLayout) viewFindViewById;
        if (!SmartReplyStateInflaterKt.shouldShowSmartReplyView(statusBarNotification, inflatedSmartReplyState)) {
            linearLayout.setVisibility(8);
            return null;
        }
        int childCount = linearLayout.getChildCount();
        int i = 0;
        while (i < childCount) {
            View childAt = linearLayout.getChildAt(i);
            if (childAt.getId() == R.id.smart_reply_view && (childAt instanceof SmartReplyView)) {
                break;
            }
            i++;
        }
        if (i < childCount) {
            linearLayout.removeViewAt(i);
        }
        if (inflatedSmartReplyViewHolder != null && (smartReplyView = inflatedSmartReplyViewHolder.smartReplyView) != null) {
            linearLayout.addView(smartReplyView, i);
            smartReplyView2 = smartReplyView;
        }
        if (smartReplyView2 != null) {
            smartReplyView2.mSmartReplyContainer = linearLayout;
            smartReplyView2.removeAllViews();
            smartReplyView2.setBackgroundTintColor(smartReplyView2.mDefaultBackgroundColor, false);
            for (Button button : inflatedSmartReplyViewHolder.smartSuggestionButtons) {
                smartReplyView2.addView(button);
                smartReplyView2.setButtonColors(button);
            }
            smartReplyView2.mCandidateButtonQueueForSqueezing = new PriorityQueue(Math.max(smartReplyView2.getChildCount(), 1), SmartReplyView.DECREASING_MEASURED_WIDTH_WITHOUT_PADDING_COMPARATOR);
            smartReplyView2.setBackgroundTintColor(expandableNotificationRow.mCurrentBackgroundTint, statusBarNotification.getNotification().isColorized());
            linearLayout.setVisibility(0);
        }
        return smartReplyView2;
    }

    public static void dumpChildViewDimensions(IndentingPrintWriter indentingPrintWriter, View view, String str) {
        indentingPrintWriter.print(str.concat(" "));
        NotificationContentView$$ExternalSyntheticLambda0 notificationContentView$$ExternalSyntheticLambda0 = new NotificationContentView$$ExternalSyntheticLambda0(1);
        notificationContentView$$ExternalSyntheticLambda0.f$1 = indentingPrintWriter;
        notificationContentView$$ExternalSyntheticLambda0.f$0 = view;
        VarHandle.storeStoreFence();
        DumpUtilsKt.withIncreasedIndent(indentingPrintWriter, notificationContentView$$ExternalSyntheticLambda0);
    }

    public final void applyBubbleAction(View view) {
        if (view == null || this.mContainingNotification == null || this.mPeopleIdentifier == null) {
            return;
        }
        ImageView imageView = (ImageView) view.findViewById(android.R.id.bounds);
        View viewFindViewById = view.findViewById(android.R.id.action_mode_bar_stub);
        if (imageView == null || viewFindViewById == null) {
            return;
        }
        if (!shouldShowBubbleButton(null)) {
            imageView.setVisibility(8);
            return;
        }
        boolean zIsBubble = this.mContainingNotification.mEntryAdapter.isBubble();
        Drawable drawable = ((FrameLayout) this).mContext.getDrawable(zIsBubble ? R.drawable.bubble_ic_stop_bubble : R.drawable.bubble_ic_create_bubble);
        imageView.setContentDescription(((FrameLayout) this).mContext.getResources().getString(zIsBubble ? R.string.notification_conversation_unbubble : R.string.notification_conversation_bubble));
        imageView.setImageDrawable(drawable);
        imageView.setOnClickListener(this.mContainingNotification.mBubbleClickListener);
        imageView.setVisibility(0);
        viewFindViewById.setVisibility(0);
    }

    public final void applySystemActions(View view) {
        if (this.mSbn == null) {
            return;
        }
        if (view != null && this.mContainingNotification != null) {
            ImageView imageView = (ImageView) view.findViewById(android.R.id.software);
            View viewFindViewById = view.findViewById(android.R.id.action_mode_bar_stub);
            if (imageView != null && viewFindViewById != null) {
                boolean zIsEnabled = imageView.isEnabled();
                if (this.mContainingNotification.mShowSnooze && zIsEnabled) {
                    imageView.setImageDrawable(((FrameLayout) this).mContext.getDrawable(R.drawable.ic_snooze));
                    NotificationSnooze notificationSnooze = (NotificationSnooze) LayoutInflater.from(((FrameLayout) this).mContext).inflate(R.layout.notification_snooze, (ViewGroup) null, false);
                    NotificationMenuRow.NotificationMenuItem notificationMenuItem = new NotificationMenuRow.NotificationMenuItem(((FrameLayout) this).mContext, ((FrameLayout) this).mContext.getString(R.string.notification_menu_snooze_description), notificationSnooze, R.drawable.ic_snooze);
                    imageView.setContentDescription(((FrameLayout) this).mContext.getResources().getString(R.string.notification_menu_snooze_description));
                    ExpandableNotificationRow expandableNotificationRow = this.mContainingNotification;
                    expandableNotificationRow.getClass();
                    ExpandableNotificationRow$$ExternalSyntheticLambda5 expandableNotificationRow$$ExternalSyntheticLambda5 = new ExpandableNotificationRow$$ExternalSyntheticLambda5(0);
                    expandableNotificationRow$$ExternalSyntheticLambda5.f$0 = expandableNotificationRow;
                    expandableNotificationRow$$ExternalSyntheticLambda5.f$1 = notificationMenuItem;
                    VarHandle.storeStoreFence();
                    imageView.setOnClickListener(expandableNotificationRow$$ExternalSyntheticLambda5);
                    imageView.setVisibility(0);
                    viewFindViewById.setVisibility(0);
                } else {
                    imageView.setVisibility(8);
                }
            }
        }
        applyBubbleAction(view);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0054  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int calculateVisibleType() {
        /*
            r6 = this;
            boolean r0 = r6.mUserExpanding
            if (r0 == 0) goto L8e
            boolean r0 = r6.mIsChildInGroup
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L26
            com.android.systemui.statusbar.notification.row.ExpandableNotificationRow r0 = r6.mContainingNotification
            boolean r0 = r0.isGroupExpanded$1()
            if (r0 != 0) goto L26
            com.android.systemui.statusbar.notification.row.ExpandableNotificationRow r0 = r6.mContainingNotification
            boolean r0 = r0.isExpanded(r2)
            if (r0 == 0) goto L1b
            goto L26
        L1b:
            com.android.systemui.statusbar.notification.row.ExpandableNotificationRow r0 = r6.mContainingNotification
            com.android.systemui.statusbar.notification.row.NotificationContentView r0 = r0.getShowingLayout()
            int r0 = r0.getMinHeight(r1)
            goto L2c
        L26:
            com.android.systemui.statusbar.notification.row.ExpandableNotificationRow r0 = r6.mContainingNotification
            int r0 = r0.getMaxContentHeight()
        L2c:
            if (r0 != 0) goto L30
            int r0 = r6.mContentHeight
        L30:
            float r0 = (float) r0
            int r0 = r6.getVisualTypeForHeight(r0)
            com.android.systemui.statusbar.notification.row.HybridNotificationView r3 = r6.mSingleLineView
            if (r3 == 0) goto L3b
            r3 = r2
            goto L3c
        L3b:
            r3 = r1
        L3c:
            boolean r4 = r6.mIsChildInGroup
            if (r4 == 0) goto L54
            com.android.systemui.statusbar.notification.row.ExpandableNotificationRow r4 = r6.mContainingNotification
            boolean r5 = r4.isChildInGroup()
            if (r5 == 0) goto L4f
            com.android.systemui.statusbar.notification.row.ExpandableNotificationRow r4 = r4.mNotificationParent
            boolean r4 = r4.isGroupExpanded$1()
            goto L50
        L4f:
            r4 = r1
        L50:
            if (r4 != 0) goto L54
            r4 = r2
            goto L55
        L54:
            r4 = r1
        L55:
            if (r4 == 0) goto L60
            if (r3 != 0) goto L60
            java.lang.String r4 = "NotificationContentView"
            java.lang.String r5 = "calculateVisibleType: SingleLineView is not available!"
            android.util.Log.wtf(r4, r5)
        L60:
            boolean r4 = r6.mIsChildInGroup
            if (r4 == 0) goto L77
            com.android.systemui.statusbar.notification.row.ExpandableNotificationRow r4 = r6.mContainingNotification
            boolean r5 = r4.isChildInGroup()
            if (r5 == 0) goto L73
            com.android.systemui.statusbar.notification.row.ExpandableNotificationRow r4 = r4.mNotificationParent
            boolean r4 = r4.isGroupExpanded$1()
            goto L74
        L73:
            r4 = r1
        L74:
            if (r4 != 0) goto L77
            r1 = r2
        L77:
            if (r1 == 0) goto L7d
            if (r3 == 0) goto L7d
            r1 = 3
            goto L88
        L7d:
            com.android.systemui.statusbar.notification.row.ExpandableNotificationRow r1 = r6.mContainingNotification
            int r1 = r1.getCollapsedHeight()
            float r1 = (float) r1
            int r1 = r6.getVisualTypeForHeight(r1)
        L88:
            int r6 = r6.mTransformationStartVisibleType
            if (r6 != r1) goto L8d
            return r0
        L8d:
            return r1
        L8e:
            com.android.systemui.statusbar.notification.row.ExpandableNotificationRow r0 = r6.mContainingNotification
            int r0 = r0.getIntrinsicHeight()
            int r1 = r6.mContentHeight
            if (r0 == 0) goto L9c
            int r1 = java.lang.Math.min(r1, r0)
        L9c:
            float r0 = (float) r1
            int r6 = r6.getVisualTypeForHeight(r0)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.notification.row.NotificationContentView.calculateVisibleType():int");
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        try {
            super.dispatchDraw(canvas);
        } catch (Exception e) {
            Log.e("NotificationContentView", "Drawing view failed: " + e);
            try {
                setVisibility(8);
                IStatusBarService iStatusBarService = this.mStatusBarService;
                if (iStatusBarService != null) {
                    iStatusBarService.onNotificationError(this.mSbn.getPackageName(), this.mSbn.getTag(), this.mSbn.getId(), this.mSbn.getUid(), this.mSbn.getInitialPid(), e.getMessage(), this.mSbn.getUser().getIdentifier());
                }
            } catch (RemoteException e2) {
                Log.e("NotificationContentView", "cancelNotification failed: " + e2);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        float y = motionEvent.getY();
        RemoteInputView remoteInputView = getViewForVisibleType(this.mVisibleType) == this.mExpandedChild ? this.mExpandedRemoteInput : null;
        if (remoteInputView != null && remoteInputView.getVisibility() == 0) {
            int height = this.mUnrestrictedContentHeight - remoteInputView.getHeight();
            if (y <= this.mUnrestrictedContentHeight && y >= height) {
                motionEvent.offsetLocation(0.0f, -height);
                return remoteInputView.dispatchTouchEvent(motionEvent);
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public final void fireExpandedVisibleListenerIfVisible() {
        if (this.mExpandedVisibleListener == null || this.mExpandedChild == null || !isShown() || this.mExpandedChild.getVisibility() != 0) {
            return;
        }
        NotificationRemoteInputManager$$ExternalSyntheticLambda1 notificationRemoteInputManager$$ExternalSyntheticLambda1 = this.mExpandedVisibleListener;
        this.mExpandedVisibleListener = null;
        notificationRemoteInputManager$$ExternalSyntheticLambda1.run();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final View focusSearch(View view, int i) {
        ViewParent viewParent = ((FrameLayout) this).mParent;
        if (viewParent != null) {
            return viewParent.focusSearch(view, i);
        }
        Log.wtf("NotificationContentView", "NotificationContentView doesn't have parent");
        return null;
    }

    public final void forceUpdateVisibility(int i, View view, TransformableView transformableView) {
        if (view == null) {
            return;
        }
        if (this.mVisibleType == i || this.mTransformationStartVisibleType == i) {
            transformableView.setVisible(true);
        } else {
            view.setVisibility(4);
        }
    }

    public final View[] getAllViews() {
        return new View[]{this.mContractedChild, this.mHeadsUpChild, this.mExpandedChild, this.mSingleLineView};
    }

    public NotificationViewWrapper getContractedWrapper() {
        return this.mContractedWrapper;
    }

    public NotificationViewWrapper getExpandedWrapper() {
        return this.mExpandedWrapper;
    }

    public final int getExtraRemoteInputHeight(RemoteInputView remoteInputView) {
        if (remoteInputView == null) {
            return 0;
        }
        if (!remoteInputView.isActive()) {
            if (remoteInputView.getVisibility() != 0) {
                return 0;
            }
            RemoteInputController remoteInputController = remoteInputView.mController;
            String str = remoteInputView.mRow.mKey;
            if (remoteInputController.mSpinning.get(str) != remoteInputView.mToken) {
                return 0;
            }
        }
        return getResources().getDimensionPixelSize(android.R.dimen.notification_header_shrink_min_width);
    }

    public final int getHeadsUpHeight(boolean z) {
        int i;
        if (this.mHeadsUpChild != null) {
            i = 2;
        } else {
            if (this.mContractedChild == null) {
                return getMinHeight(false);
            }
            i = 0;
        }
        return getExtraRemoteInputHeight(this.mExpandedRemoteInput) + getViewHeight(i, z);
    }

    public NotificationViewWrapper getHeadsUpWrapper() {
        return this.mHeadsUpWrapper;
    }

    public final int getMaxHeight() {
        if (this.mExpandedChild != null) {
            return getExtraRemoteInputHeight(this.mExpandedRemoteInput) + getViewHeight(1, false);
        }
        return (this.mIsHeadsUp && this.mHeadsUpChild != null && this.mContainingNotification.canShowHeadsUp$1()) ? getViewHeight(2, false) : this.mContractedChild != null ? getViewHeight(0, false) : this.mNotificationMaxHeight;
    }

    public final int getMinContentHeightHint() {
        int i;
        int dimensionPixelSize = ((FrameLayout) this).mContext.getResources().getDimensionPixelSize(android.R.dimen.notification_2025_expand_button_pill_width);
        if (this.mIsChildInGroup && isVisibleOrTransitioning(3)) {
            return dimensionPixelSize;
        }
        if (this.mHeadsUpChild != null && this.mExpandedChild != null) {
            int i2 = this.mTransformationStartVisibleType;
            boolean z = ((i2 == 2 || this.mAnimationStartVisibleType == 2) && this.mVisibleType == 1) || ((i2 == 1 || this.mAnimationStartVisibleType == 1) && this.mVisibleType == 2);
            boolean z2 = !isVisibleOrTransitioning(0) && (this.mIsHeadsUp || this.mHeadsUpAnimatingAway) && this.mContainingNotification.canShowHeadsUp$1();
            if (z || z2) {
                return Math.min(getViewHeight(2, false), getViewHeight(1, false));
            }
        }
        if (this.mVisibleType == 1 && (i = this.mContentHeightAtAnimationStart) != -1 && this.mExpandedChild != null) {
            return Math.min(i, getViewHeight(1, false));
        }
        int viewHeight = (this.mHeadsUpChild == null || !isVisibleOrTransitioning(2)) ? this.mExpandedChild != null ? getViewHeight(1, false) : this.mContractedChild != null ? dimensionPixelSize + getViewHeight(0, false) : getMinHeight(false) : getViewHeight(2, false);
        return (this.mExpandedChild == null || !isVisibleOrTransitioning(1)) ? viewHeight : Math.min(viewHeight, getViewHeight(1, false));
    }

    public final int getMinHeight(boolean z) {
        if (!z && this.mIsChildInGroup) {
            ExpandableNotificationRow expandableNotificationRow = this.mContainingNotification;
            if (!(expandableNotificationRow.isChildInGroup() ? expandableNotificationRow.mNotificationParent.isGroupExpanded$1() : false)) {
                return this.mSingleLineView != null ? getViewHeight(3, false) : this.mMinSingleLineHeight;
            }
        }
        return this.mContractedChild != null ? getViewHeight(0, false) : this.mMinContractedHeight;
    }

    public final TransformableView getTransformableViewForVisibleType(int i) {
        return i != 1 ? i != 2 ? i != 3 ? this.mContractedWrapper : this.mSingleLineView : this.mHeadsUpWrapper : this.mExpandedWrapper;
    }

    public final View getViewForVisibleType(int i) {
        return i != 1 ? i != 2 ? i != 3 ? this.mContractedChild : this.mSingleLineView : this.mHeadsUpChild : this.mExpandedChild;
    }

    public final int getViewHeight(int i, boolean z) {
        View viewForVisibleType = getViewForVisibleType(i);
        int height = viewForVisibleType.getHeight();
        NotificationViewWrapper notificationViewWrapper = viewForVisibleType == this.mContractedChild ? this.mContractedWrapper : viewForVisibleType == this.mExpandedChild ? this.mExpandedWrapper : viewForVisibleType == this.mHeadsUpChild ? this.mHeadsUpWrapper : null;
        return notificationViewWrapper != null ? notificationViewWrapper.getHeaderTranslation(z) + height : height;
    }

    public final NotificationViewWrapper getVisibleWrapper(int i) {
        if (i == 0) {
            return this.mContractedWrapper;
        }
        if (i == 1) {
            return this.mExpandedWrapper;
        }
        if (i != 2) {
            return null;
        }
        return this.mHeadsUpWrapper;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0039  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int getVisualTypeForHeight(float r7) {
        /*
            r6 = this;
            android.view.View r0 = r6.mExpandedChild
            r1 = 0
            r2 = 1
            if (r0 != 0) goto L8
            r0 = r2
            goto L9
        L8:
            r0 = r1
        L9:
            if (r0 != 0) goto L16
            int r3 = r6.getViewHeight(r2, r1)
            float r3 = (float) r3
            int r3 = (r7 > r3 ? 1 : (r7 == r3 ? 0 : -1))
            if (r3 != 0) goto L16
            goto L87
        L16:
            com.android.systemui.statusbar.notification.row.HybridNotificationView r3 = r6.mSingleLineView
            if (r3 == 0) goto L1c
            r3 = r2
            goto L1d
        L1c:
            r3 = r1
        L1d:
            boolean r4 = r6.mUserExpanding
            if (r4 != 0) goto L40
            boolean r4 = r6.mIsChildInGroup
            if (r4 == 0) goto L39
            com.android.systemui.statusbar.notification.row.ExpandableNotificationRow r4 = r6.mContainingNotification
            boolean r5 = r4.isChildInGroup()
            if (r5 == 0) goto L34
            com.android.systemui.statusbar.notification.row.ExpandableNotificationRow r4 = r4.mNotificationParent
            boolean r4 = r4.isGroupExpanded$1()
            goto L35
        L34:
            r4 = r1
        L35:
            if (r4 != 0) goto L39
            r4 = r2
            goto L3a
        L39:
            r4 = r1
        L3a:
            if (r4 == 0) goto L40
            if (r3 == 0) goto L40
            r6 = 3
            return r6
        L40:
            boolean r3 = r6.mIsHeadsUp
            if (r3 != 0) goto L48
            boolean r3 = r6.mHeadsUpAnimatingAway
            if (r3 == 0) goto L61
        L48:
            android.view.View r3 = r6.mHeadsUpChild
            if (r3 == 0) goto L61
            com.android.systemui.statusbar.notification.row.ExpandableNotificationRow r3 = r6.mContainingNotification
            boolean r3 = r3.canShowHeadsUp$1()
            if (r3 == 0) goto L61
            r3 = 2
            int r6 = r6.getViewHeight(r3, r1)
            float r6 = (float) r6
            int r6 = (r7 > r6 ? 1 : (r7 == r6 ? 0 : -1))
            if (r6 <= 0) goto L60
            if (r0 == 0) goto L87
        L60:
            return r3
        L61:
            if (r0 != 0) goto L8a
            android.view.View r3 = r6.mContractedChild
            if (r3 == 0) goto L85
            int r3 = r6.getViewHeight(r1, r1)
            float r3 = (float) r3
            int r7 = (r7 > r3 ? 1 : (r7 == r3 ? 0 : -1))
            if (r7 > 0) goto L85
            boolean r7 = r6.mIsChildInGroup
            if (r7 == 0) goto L8a
            com.android.systemui.statusbar.notification.row.ExpandableNotificationRow r7 = r6.mContainingNotification
            boolean r7 = r7.isGroupExpanded$1()
            if (r7 != 0) goto L8a
            com.android.systemui.statusbar.notification.row.ExpandableNotificationRow r6 = r6.mContainingNotification
            boolean r6 = r6.isExpanded(r2)
            if (r6 != 0) goto L85
            goto L8a
        L85:
            if (r0 != 0) goto L88
        L87:
            return r2
        L88:
            r6 = -1
            return r6
        L8a:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.notification.row.NotificationContentView.getVisualTypeForHeight(float):int");
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    public boolean isAnimatingVisibleType() {
        return this.mAnimationStartVisibleType != -1;
    }

    public final boolean isVisibleOrTransitioning(int i) {
        return this.mVisibleType == i || this.mTransformationStartVisibleType == i || this.mAnimationStartVisibleType == i;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void notifySubtreeAccessibilityStateChanged(View view, View view2, int i) {
        if (isAnimatingVisibleType()) {
            return;
        }
        super.notifySubtreeAccessibilityStateChanged(view, view2, i);
    }

    public final void notifySubtreeForAccessibilityContentChange() {
        ViewParent viewParent = ((FrameLayout) this).mParent;
        if (viewParent != null) {
            viewParent.notifySubtreeAccessibilityStateChanged(this, this, 1);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        updateVisibility$2();
    }

    public final void onChildVisibilityChanged(View view, int i, int i2) {
        Runnable runnable;
        super.onChildVisibilityChanged(view, i, i2);
        if ((view != null && isShown() && (view.getVisibility() == 0 || getViewForVisibleType(this.mVisibleType) == view)) || (runnable = (Runnable) this.mOnContentViewInactiveListeners.remove(view)) == null) {
            return;
        }
        runnable.run();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getViewTreeObserver().removeOnPreDrawListener(this.mEnableAnimationPredrawListener);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        View view = this.mExpandedChild;
        int height = view != null ? view.getHeight() : 0;
        super.onLayout(z, i, i2, i3, i4);
        if (height != 0 && this.mExpandedChild.getHeight() != height) {
            this.mContentHeightAtAnimationStart = height;
        }
        updateClipping();
        invalidateOutline();
        selectLayout(false, this.mForceSelectNextLayout);
        this.mForceSelectNextLayout = false;
        updateExpandButtonsDuringLayout(this.mExpandable, true);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int iMax;
        boolean z;
        boolean z2;
        int mode = View.MeasureSpec.getMode(i2);
        boolean z3 = true;
        boolean z4 = mode == 1073741824;
        boolean z5 = mode == Integer.MIN_VALUE;
        int size = View.MeasureSpec.getSize(i);
        int size2 = (z4 || z5) ? View.MeasureSpec.getSize(i2) : 1073741823;
        if (this.mExpandedChild != null) {
            int i3 = this.mNotificationMaxHeight;
            SmartReplyView smartReplyView = this.mExpandedSmartReplyView;
            if (smartReplyView != null) {
                i3 += smartReplyView.mHeightUpperLimit;
            }
            int extraMeasureHeight = this.mExpandedWrapper.getExtraMeasureHeight() + i3;
            int i4 = this.mExpandedChild.getLayoutParams().height;
            if (i4 >= 0) {
                extraMeasureHeight = Math.min(extraMeasureHeight, i4);
                z2 = true;
            } else {
                z2 = false;
            }
            measureChildWithMargins(this.mExpandedChild, i, 0, View.MeasureSpec.makeMeasureSpec(extraMeasureHeight, z2 ? 1073741824 : Integer.MIN_VALUE), 0);
            iMax = Math.max(0, this.mExpandedChild.getMeasuredHeight());
        } else {
            iMax = 0;
        }
        View view = this.mContractedChild;
        if (view != null) {
            int iMin = this.mSmallHeight;
            int i5 = view.getLayoutParams().height;
            if (i5 >= 0) {
                iMin = Math.min(iMin, i5);
                z = true;
            } else {
                z = false;
            }
            measureChildWithMargins(this.mContractedChild, i, 0, ((this.mBeforeN && (this.mContractedWrapper instanceof NotificationCustomViewWrapper)) || z) ? View.MeasureSpec.makeMeasureSpec(iMin, 1073741824) : View.MeasureSpec.makeMeasureSpec(iMin, ConstraintSet.Layout.UNSET_GONE_MARGIN), 0);
            int measuredHeight = this.mContractedChild.getMeasuredHeight();
            int i6 = this.mMinContractedHeight;
            if (measuredHeight < i6) {
                measureChildWithMargins(this.mContractedChild, i, 0, View.MeasureSpec.makeMeasureSpec(i6, 1073741824), 0);
            }
            iMax = Math.max(iMax, measuredHeight);
            if (this.mExpandedChild != null && this.mContractedChild.getMeasuredHeight() > this.mExpandedChild.getMeasuredHeight()) {
                measureChildWithMargins(this.mExpandedChild, i, 0, View.MeasureSpec.makeMeasureSpec(this.mContractedChild.getMeasuredHeight(), 1073741824), 0);
            }
        }
        if (this.mHeadsUpChild != null) {
            int i7 = this.mHeadsUpHeight;
            SmartReplyView smartReplyView2 = this.mHeadsUpSmartReplyView;
            if (smartReplyView2 != null) {
                i7 += smartReplyView2.mHeightUpperLimit;
            }
            int extraMeasureHeight2 = this.mHeadsUpWrapper.getExtraMeasureHeight() + i7;
            int i8 = this.mHeadsUpChild.getLayoutParams().height;
            if (i8 >= 0) {
                extraMeasureHeight2 = Math.min(extraMeasureHeight2, i8);
            } else {
                z3 = false;
            }
            measureChildWithMargins(this.mHeadsUpChild, i, 0, View.MeasureSpec.makeMeasureSpec(extraMeasureHeight2, z3 ? 1073741824 : Integer.MIN_VALUE), 0);
            iMax = Math.max(iMax, this.mHeadsUpChild.getMeasuredHeight());
        }
        if (this.mSingleLineView != null) {
            this.mSingleLineView.measure((this.mSingleLineWidthIndention == 0 || View.MeasureSpec.getMode(i) == 0) ? i : View.MeasureSpec.makeMeasureSpec(this.mSingleLineView.getPaddingEnd() + (size - this.mSingleLineWidthIndention), 1073741824), View.MeasureSpec.makeMeasureSpec(this.mNotificationMaxHeight, ConstraintSet.Layout.UNSET_GONE_MARGIN));
            iMax = Math.max(iMax, this.mSingleLineView.getMeasuredHeight());
        }
        setMeasuredDimension(size, Math.min(iMax, size2));
    }

    /* JADX WARN: Removed duplicated region for block: B:154:0x02c5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void onNotificationUpdated$1() {
        /*
            Method dump skipped, instruction units count: 777
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.notification.row.NotificationContentView.onNotificationUpdated$1():void");
    }

    @Override // android.view.ViewGroup
    public final void onViewAdded(View view) {
        super.onViewAdded(view);
        view.setTag(R.id.row_tag_for_content_view, this.mContainingNotification);
    }

    @Override // android.view.View
    public final void onVisibilityAggregated(boolean z) {
        super.onVisibilityAggregated(z);
        updateShownWrapper(this.mVisibleType);
        if (z) {
            fireExpandedVisibleListenerIfVisible();
        }
    }

    @Override // android.view.View
    public final void onVisibilityChanged(View view, int i) {
        super.onVisibilityChanged(view, i);
        updateVisibility$2();
        if (i == 0 || this.mOnContentViewInactiveListeners.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList(this.mOnContentViewInactiveListeners.values());
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            ((Runnable) obj).run();
        }
        this.mOnContentViewInactiveListeners.clear();
    }

    public final void performWhenContentInactive(int i, Runnable runnable) {
        View viewForVisibleType;
        View viewForVisibleType2 = getViewForVisibleType(i);
        if (viewForVisibleType2 == null || (viewForVisibleType = getViewForVisibleType(i)) == null || !isShown() || !(viewForVisibleType.getVisibility() == 0 || getViewForVisibleType(this.mVisibleType) == viewForVisibleType)) {
            runnable.run();
        } else {
            this.mOnContentViewInactiveListeners.put(viewForVisibleType2, runnable);
        }
    }

    public final boolean pointInView(float f, float f2, float f3) {
        return f >= (-f3) && f2 >= ((float) Math.max(this.mClipTopAmount, this.mTopOverlap)) - f3 && f < ((float) (((FrameLayout) this).mRight - ((FrameLayout) this).mLeft)) + f3 && f2 < ((float) this.mUnrestrictedContentHeight) + f3;
    }

    public final void removeContentInactiveRunnable(int i) {
        View viewForVisibleType = getViewForVisibleType(i);
        if (viewForVisibleType == null) {
            return;
        }
        this.mOnContentViewInactiveListeners.remove(viewForVisibleType);
    }

    public final void selectLayout(boolean z, boolean z2) {
        View expandButton;
        if (this.mContractedChild == null) {
            return;
        }
        if (!this.mUserExpanding) {
            int iCalculateVisibleType = calculateVisibleType();
            boolean z3 = iCalculateVisibleType != this.mVisibleType;
            if (z3 || z2) {
                View viewForVisibleType = getViewForVisibleType(iCalculateVisibleType);
                if (viewForVisibleType != null) {
                    viewForVisibleType.setVisibility(0);
                }
                if (!z || ((iCalculateVisibleType != 1 || this.mExpandedChild == null) && ((iCalculateVisibleType != 2 || this.mHeadsUpChild == null) && ((iCalculateVisibleType != 3 || this.mSingleLineView == null) && iCalculateVisibleType != 0)))) {
                    updateViewVisibilities(iCalculateVisibleType);
                } else {
                    TransformableView transformableViewForVisibleType = getTransformableViewForVisibleType(iCalculateVisibleType);
                    TransformableView transformableViewForVisibleType2 = getTransformableViewForVisibleType(this.mVisibleType);
                    if (transformableViewForVisibleType == transformableViewForVisibleType2 || transformableViewForVisibleType2 == null) {
                        transformableViewForVisibleType.setVisible(true);
                    } else {
                        this.mAnimationStartVisibleType = this.mVisibleType;
                        transformableViewForVisibleType.transformFrom(transformableViewForVisibleType2);
                        getViewForVisibleType(iCalculateVisibleType).setVisibility(0);
                        updateShownWrapper(iCalculateVisibleType);
                        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
                        anonymousClass2.this$0 = this;
                        anonymousClass2.val$hiddenView = transformableViewForVisibleType2;
                        VarHandle.storeStoreFence();
                        transformableViewForVisibleType2.transformTo(transformableViewForVisibleType, anonymousClass2);
                        fireExpandedVisibleListenerIfVisible();
                    }
                }
                this.mVisibleType = iCalculateVisibleType;
                if (z3 && this.mFocusOnVisibilityChange) {
                    NotificationViewWrapper visibleWrapper = getVisibleWrapper(iCalculateVisibleType);
                    if (visibleWrapper != null && (expandButton = visibleWrapper.getExpandButton()) != null) {
                        expandButton.requestAccessibilityFocus();
                    }
                    this.mFocusOnVisibilityChange = false;
                }
                NotificationViewWrapper visibleWrapper2 = getVisibleWrapper(iCalculateVisibleType);
                if (visibleWrapper2 != null) {
                    visibleWrapper2.setContentHeight(this.mUnrestrictedContentHeight, getMinContentHeightHint());
                }
                updateBackgroundColor(z);
                return;
            }
            return;
        }
        int iCalculateVisibleType2 = calculateVisibleType();
        if (getTransformableViewForVisibleType(this.mVisibleType) == null) {
            this.mVisibleType = iCalculateVisibleType2;
            updateViewVisibilities(iCalculateVisibleType2);
            updateBackgroundColor(false);
            return;
        }
        int i = this.mVisibleType;
        if (iCalculateVisibleType2 != i) {
            this.mTransformationStartVisibleType = i;
            TransformableView transformableViewForVisibleType3 = getTransformableViewForVisibleType(iCalculateVisibleType2);
            TransformableView transformableViewForVisibleType4 = getTransformableViewForVisibleType(this.mTransformationStartVisibleType);
            transformableViewForVisibleType3.transformFrom(0.0f, transformableViewForVisibleType4);
            getViewForVisibleType(iCalculateVisibleType2).setVisibility(0);
            transformableViewForVisibleType4.transformTo(0.0f, transformableViewForVisibleType3);
            this.mVisibleType = iCalculateVisibleType2;
            updateBackgroundColor(true);
        }
        if (this.mForceSelectNextLayout) {
            forceUpdateVisibility(0, this.mContractedChild, this.mContractedWrapper);
            forceUpdateVisibility(1, this.mExpandedChild, this.mExpandedWrapper);
            forceUpdateVisibility(2, this.mHeadsUpChild, this.mHeadsUpWrapper);
            HybridNotificationView hybridNotificationView = this.mSingleLineView;
            forceUpdateVisibility(3, hybridNotificationView, hybridNotificationView);
            updateShownWrapper(this.mVisibleType);
            fireExpandedVisibleListenerIfVisible();
            this.mAnimationStartVisibleType = -1;
            notifySubtreeForAccessibilityContentChange();
        }
        int i2 = this.mTransformationStartVisibleType;
        if (i2 == -1 || this.mVisibleType == i2 || getViewForVisibleType(i2) == null) {
            updateViewVisibilities(iCalculateVisibleType2);
            updateBackgroundColor(false);
            return;
        }
        TransformableView transformableViewForVisibleType5 = getTransformableViewForVisibleType(this.mVisibleType);
        TransformableView transformableViewForVisibleType6 = getTransformableViewForVisibleType(this.mTransformationStartVisibleType);
        int viewHeight = getViewHeight(this.mTransformationStartVisibleType, false);
        int viewHeight2 = getViewHeight(this.mVisibleType, false);
        int iAbs = Math.abs(this.mContentHeight - viewHeight);
        int iAbs2 = Math.abs(viewHeight2 - viewHeight);
        float fMin = 1.0f;
        if (iAbs2 == 0) {
            StringBuilder sb = new StringBuilder("the total transformation distance is 0\n StartType: ");
            ViewPager$$ExternalSyntheticOutline0.m(sb, this.mTransformationStartVisibleType, " height: ", viewHeight, "\n VisibleType: ");
            ViewPager$$ExternalSyntheticOutline0.m(sb, this.mVisibleType, " height: ", viewHeight2, "\n mContentHeight: ");
            sb.append(this.mContentHeight);
            Log.wtf("NotificationContentView", sb.toString());
        } else {
            fMin = Math.min(1.0f, iAbs / iAbs2);
        }
        transformableViewForVisibleType5.transformFrom(fMin, transformableViewForVisibleType6);
        transformableViewForVisibleType6.transformTo(fMin, transformableViewForVisibleType5);
        NotificationViewWrapper visibleWrapper3 = getVisibleWrapper(this.mVisibleType);
        int customBackgroundColor = visibleWrapper3 != null ? visibleWrapper3.getCustomBackgroundColor() : 0;
        NotificationViewWrapper visibleWrapper4 = getVisibleWrapper(this.mTransformationStartVisibleType);
        int customBackgroundColor2 = visibleWrapper4 != null ? visibleWrapper4.getCustomBackgroundColor() : 0;
        if (customBackgroundColor != customBackgroundColor2) {
            if (customBackgroundColor2 == 0) {
                customBackgroundColor2 = this.mContainingNotification.calculateBgColor(false, false);
            }
            if (customBackgroundColor == 0) {
                customBackgroundColor = this.mContainingNotification.calculateBgColor(false, false);
            }
            customBackgroundColor = NotificationUtils.interpolateColors(customBackgroundColor2, fMin, customBackgroundColor);
        }
        ExpandableNotificationRow expandableNotificationRow = this.mContainingNotification;
        if (expandableNotificationRow.getShowingLayout() != this || customBackgroundColor == expandableNotificationRow.mBgTint) {
            return;
        }
        expandableNotificationRow.mBgTint = customBackgroundColor;
        expandableNotificationRow.updateBackgroundTint(false);
    }

    public void setAnimationStartVisibleType(int i) {
        this.mAnimationStartVisibleType = i;
    }

    @Override // android.view.ViewGroup
    public final void setClipChildren(boolean z) {
        super.setClipChildren(z && !this.mRemoteInputVisible);
    }

    public final void setContractedChild(View view) {
        View view2 = this.mContractedChild;
        if (view2 != null) {
            this.mOnContentViewInactiveListeners.remove(view2);
            this.mContractedChild.animate().cancel();
            removeView(this.mContractedChild);
        }
        if (view != null) {
            addView(view);
            this.mContractedChild = view;
            this.mContractedWrapper = NotificationViewWrapper.wrap(getContext(), view, this.mContainingNotification);
            updateShownWrapper(this.mVisibleType);
            return;
        }
        this.mContractedChild = null;
        this.mContractedWrapper = null;
        if (this.mTransformationStartVisibleType == 0) {
            this.mTransformationStartVisibleType = -1;
        }
    }

    public void setContractedWrapper(NotificationViewWrapper notificationViewWrapper) {
        this.mContractedWrapper = notificationViewWrapper;
    }

    public final void setExpandedChild(View view) {
        if (this.mExpandedChild != null) {
            this.mPreviousExpandedRemoteInputIntent = null;
            RemoteInputView remoteInputView = this.mExpandedRemoteInput;
            if (remoteInputView != null) {
                remoteInputView.onNotificationUpdateOrReset();
                if (this.mExpandedRemoteInput.isActive()) {
                    RemoteInputViewController remoteInputViewController = this.mExpandedRemoteInputController;
                    if (remoteInputViewController != null) {
                        this.mPreviousExpandedRemoteInputIntent = ((RemoteInputViewControllerImpl) remoteInputViewController).pendingIntent;
                    }
                    RemoteInputView remoteInputView2 = this.mExpandedRemoteInput;
                    this.mCachedExpandedRemoteInput = remoteInputView2;
                    this.mCachedExpandedRemoteInputViewController = remoteInputViewController;
                    remoteInputView2.dispatchStartTemporaryDetach();
                    ((ViewGroup) this.mExpandedRemoteInput.getParent()).removeView(this.mExpandedRemoteInput);
                }
            }
            this.mOnContentViewInactiveListeners.remove(this.mExpandedChild);
            this.mExpandedChild.animate().cancel();
            removeView(this.mExpandedChild);
            this.mExpandedRemoteInput = null;
            RemoteInputViewController remoteInputViewController2 = this.mExpandedRemoteInputController;
            if (remoteInputViewController2 != null) {
                ((RemoteInputViewControllerImpl) remoteInputViewController2).unbind();
            }
            this.mExpandedRemoteInputController = null;
        }
        if (view != null) {
            addView(view);
            this.mExpandedChild = view;
            this.mExpandedWrapper = NotificationViewWrapper.wrap(getContext(), view, this.mContainingNotification);
            if (this.mContainingNotification != null) {
                applySystemActions(this.mExpandedChild);
            }
            updateShownWrapper(this.mVisibleType);
            return;
        }
        this.mExpandedChild = null;
        this.mExpandedWrapper = null;
        if (this.mTransformationStartVisibleType == 1) {
            this.mTransformationStartVisibleType = -1;
        }
        if (this.mVisibleType == 1) {
            selectLayout(false, true);
        }
    }

    public void setExpandedWrapper(NotificationViewWrapper notificationViewWrapper) {
        this.mExpandedWrapper = notificationViewWrapper;
    }

    public final void setHeadsUpChild(View view) {
        View view2 = this.mHeadsUpChild;
        if (view2 != null) {
            this.mOnContentViewInactiveListeners.remove(view2);
            this.mHeadsUpChild.animate().cancel();
            removeView(this.mHeadsUpChild);
        }
        if (view == null) {
            this.mHeadsUpChild = null;
            this.mHeadsUpWrapper = null;
            this.mIsHUNCompact = false;
            if (this.mTransformationStartVisibleType == 2) {
                this.mTransformationStartVisibleType = -1;
            }
            if (this.mVisibleType == 2) {
                selectLayout(false, true);
                return;
            }
            return;
        }
        addView(view);
        this.mHeadsUpChild = view;
        NotificationViewWrapper notificationViewWrapperWrap = NotificationViewWrapper.wrap(getContext(), view, this.mContainingNotification);
        this.mHeadsUpWrapper = notificationViewWrapperWrap;
        boolean z = notificationViewWrapperWrap instanceof NotificationCompactHeadsUpTemplateViewWrapper;
        this.mIsHUNCompact = z;
        if (z && this.mUiEventLogger != null) {
            ExpandableNotificationRow expandableNotificationRow = this.mContainingNotification;
            StatusBarNotification sbn = expandableNotificationRow != null ? expandableNotificationRow.mEntryAdapter.getSbn() : null;
            if (sbn != null) {
                this.mUiEventLogger.logWithInstanceId(NotificationCompactHeadsUpEvent.NOTIFICATION_COMPACT_HUN_SHOWN, sbn.getUid(), sbn.getPackageName(), sbn.getInstanceId());
            }
        }
        if (this.mContainingNotification != null) {
            applySystemActions(this.mHeadsUpChild);
        }
        updateShownWrapper(this.mVisibleType);
    }

    public void setHeadsUpWrapper(NotificationViewWrapper notificationViewWrapper) {
        this.mHeadsUpWrapper = notificationViewWrapper;
    }

    public final void setIsChildInGroup(boolean z) {
        this.mIsChildInGroup = z;
        if (this.mContractedChild != null) {
            this.mContractedWrapper.setIsChildInGroup(z);
        }
        if (this.mExpandedChild != null) {
            this.mExpandedWrapper.setIsChildInGroup(this.mIsChildInGroup);
        }
        if (this.mHeadsUpChild != null) {
            this.mHeadsUpWrapper.setIsChildInGroup(this.mIsChildInGroup);
        }
    }

    public final void setNotificationFaded(boolean z) {
        NotificationViewWrapper notificationViewWrapper = this.mContractedWrapper;
        if (notificationViewWrapper != null) {
            notificationViewWrapper.setNotificationFaded(z);
        }
        NotificationViewWrapper notificationViewWrapper2 = this.mHeadsUpWrapper;
        if (notificationViewWrapper2 != null) {
            notificationViewWrapper2.setNotificationFaded(z);
        }
        NotificationViewWrapper notificationViewWrapper3 = this.mExpandedWrapper;
        if (notificationViewWrapper3 != null) {
            notificationViewWrapper3.setNotificationFaded(z);
        }
        HybridNotificationView hybridNotificationView = this.mSingleLineView;
        if (hybridNotificationView != null) {
            hybridNotificationView.setNotificationFaded(z);
        }
    }

    public final void setSingleLineView(HybridNotificationView hybridNotificationView) {
        HybridNotificationView hybridNotificationView2 = this.mSingleLineView;
        if (hybridNotificationView2 != null) {
            this.mOnContentViewInactiveListeners.remove(hybridNotificationView2);
            this.mSingleLineView.animate().cancel();
            removeView(this.mSingleLineView);
        }
        if (hybridNotificationView != null) {
            addView(hybridNotificationView);
            this.mSingleLineView = hybridNotificationView;
        } else {
            this.mSingleLineView = null;
            if (this.mTransformationStartVisibleType == 3) {
                this.mTransformationStartVisibleType = -1;
            }
        }
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        updateClipping();
    }

    public boolean shouldShowBubbleButton(NotificationEntry notificationEntry) {
        if (notificationEntry != null) {
            throw new IllegalStateException("Entry is not null but should be");
        }
        return this.mBubblesEnabledForUser && (this.mContainingNotification.mEntryAdapter.getPeopleNotificationType() >= 2) && this.mContainingNotification.mEntryAdapter.getSbn().getNotification().getBubbleMetadata() != null;
    }

    public final void updateBackgroundColor(boolean z) {
        NotificationViewWrapper visibleWrapper = getVisibleWrapper(this.mVisibleType);
        int customBackgroundColor = visibleWrapper != null ? visibleWrapper.getCustomBackgroundColor() : 0;
        ExpandableNotificationRow expandableNotificationRow = this.mContainingNotification;
        if (expandableNotificationRow.getShowingLayout() != this || customBackgroundColor == expandableNotificationRow.mBgTint) {
            return;
        }
        expandableNotificationRow.mBgTint = customBackgroundColor;
        expandableNotificationRow.updateBackgroundTint(z);
    }

    public final void updateClipping() {
        if (!this.mClipToActualHeight) {
            setClipBounds(null);
            return;
        }
        int iMax = (int) (Math.max(this.mClipTopAmount, this.mTopOverlap) - getTranslationY());
        this.mClipBounds.set(0, iMax, getWidth(), Math.max(iMax, (int) ((this.mUnrestrictedContentHeight - Math.max(this.mClipBottomAmount, this.mBottomOverlap)) - getTranslationY())));
        setClipBounds(this.mClipBounds);
    }

    public final void updateExpandButtonsDuringLayout(boolean z, boolean z2) {
        this.mExpandable = z;
        View view = this.mExpandedChild;
        boolean z3 = false;
        if (view != null && view.getHeight() != 0 && ((this.mIsHeadsUp || this.mHeadsUpAnimatingAway) && this.mHeadsUpChild != null && this.mContainingNotification.canShowHeadsUp$1() ? this.mExpandedChild.getHeight() <= this.mHeadsUpChild.getHeight() : !(this.mContractedChild != null && this.mExpandedChild.getHeight() > this.mContractedChild.getHeight()))) {
            z = false;
        }
        if (z2 && this.mIsContentExpandable != z) {
            z3 = true;
        }
        if (this.mExpandedChild != null) {
            this.mExpandedWrapper.updateExpandability(z, this.mExpandClickListener, z3);
        }
        if (this.mContractedChild != null) {
            this.mContractedWrapper.updateExpandability(z, this.mExpandClickListener, z3);
        }
        if (this.mHeadsUpChild != null) {
            this.mHeadsUpWrapper.updateExpandability(z, this.mExpandClickListener, z3);
        }
        this.mIsContentExpandable = z;
    }

    public final void updateLegacy() {
        if (this.mContractedChild != null) {
            this.mContractedWrapper.setLegacy(this.mLegacy);
        }
        if (this.mExpandedChild != null) {
            this.mExpandedWrapper.setLegacy(this.mLegacy);
        }
        if (this.mHeadsUpChild != null) {
            this.mHeadsUpWrapper.setLegacy(this.mLegacy);
        }
    }

    public final void updateShownWrapper(int i) {
        NotificationViewWrapper visibleWrapper = isShown() ? getVisibleWrapper(i) : null;
        NotificationViewWrapper notificationViewWrapper = this.mShownWrapper;
        if (notificationViewWrapper != visibleWrapper) {
            this.mShownWrapper = visibleWrapper;
            if (notificationViewWrapper != null) {
                notificationViewWrapper.onContentShown(false);
            }
            if (visibleWrapper != null) {
                visibleWrapper.onContentShown(true);
            }
        }
    }

    public final void updateViewVisibilities(int i) {
        View view = this.mContractedChild;
        NotificationViewWrapper notificationViewWrapper = this.mContractedWrapper;
        if (view != null) {
            notificationViewWrapper.setVisible(i == 0);
        }
        View view2 = this.mExpandedChild;
        NotificationViewWrapper notificationViewWrapper2 = this.mExpandedWrapper;
        if (view2 != null) {
            notificationViewWrapper2.setVisible(i == 1);
        }
        View view3 = this.mHeadsUpChild;
        NotificationViewWrapper notificationViewWrapper3 = this.mHeadsUpWrapper;
        if (view3 != null) {
            notificationViewWrapper3.setVisible(i == 2);
        }
        HybridNotificationView hybridNotificationView = this.mSingleLineView;
        if (hybridNotificationView != null) {
            hybridNotificationView.setVisible(i == 3);
        }
        updateShownWrapper(i);
        fireExpandedVisibleListenerIfVisible();
        this.mAnimationStartVisibleType = -1;
        notifySubtreeForAccessibilityContentChange();
    }

    public final void updateVisibility$2() {
        if (isShown()) {
            getViewTreeObserver().removeOnPreDrawListener(this.mEnableAnimationPredrawListener);
            getViewTreeObserver().addOnPreDrawListener(this.mEnableAnimationPredrawListener);
        } else {
            getViewTreeObserver().removeOnPreDrawListener(this.mEnableAnimationPredrawListener);
            this.mAnimate = false;
        }
    }
}
