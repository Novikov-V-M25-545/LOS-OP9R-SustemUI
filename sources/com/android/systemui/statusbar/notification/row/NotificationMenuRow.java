package com.android.systemui.statusbar.notification.row;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Point;
import android.os.Handler;
import android.os.Looper;
import android.service.notification.StatusBarNotification;
import android.util.ArrayMap;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.compose.runtime.SnapshotStateKt;
import com.android.app.animation.Interpolators;
import com.android.systemui.lifecycle.RepeatWhenAttachedKt;
import com.android.systemui.notifications.ui.composable.row.BundleHeaderGutsKt;
import com.android.systemui.plugins.statusbar.NotificationMenuRowPlugin;
import com.android.systemui.statusbar.AlphaOptimizedImageView;
import com.android.systemui.statusbar.notification.NotificationActivityStarter;
import com.android.systemui.statusbar.notification.collection.BundleEntryAdapter;
import com.android.systemui.statusbar.notification.people.PeopleNotificationIdentifierImpl;
import com.android.systemui.statusbar.notification.row.NotificationGuts;
import com.android.systemui.statusbar.notification.row.data.repository.BundleRepository;
import com.android.systemui.statusbar.notification.row.ui.viewmodel.BundleHeaderGutsViewModel;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayout;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class NotificationMenuRow implements NotificationMenuRowPlugin, View.OnClickListener {
    public boolean mAnimating;
    public CheckForDrag mCheckForDrag;
    public final Context mContext;
    public boolean mDismissing;
    public ValueAnimator mFadeAnimator;
    public NotificationMenuItem mFeedbackItem;
    public boolean mIconsPlaced;
    public NotificationMenuItem mInfoItem;
    public boolean mIsUserTouching;
    public FrameLayout mMenuContainer;
    public boolean mMenuFadedIn;
    public NotificationMenuRowPlugin.OnMenuEventListener mMenuListener;
    public boolean mMenuSnapped;
    public boolean mMenuSnappedOnLeft;
    public final NotificationActivityStarter mNotificationActivityStarter;
    public boolean mOnLeft;
    public ExpandableNotificationRow mParent;
    public final boolean mShouldShowMenu;
    public boolean mSnapping;
    public boolean mSnappingToDismiss;
    public NotificationMenuRowPlugin.MenuItem mSnoozeItem;
    public float mTranslation;
    public final Map mMenuItemsByView = new ArrayMap();
    public final int[] mIconLocation = new int[2];
    public final int[] mParentLocation = new int[2];
    public int mHorizSpaceForIcon = -1;
    public int mVertSpaceForIcons = -1;
    public final int mIconPadding = -1;
    public float mAlpha = 0.0f;
    public final Handler mHandler = new Handler(Looper.getMainLooper());
    public final ArrayList mLeftMenuItems = new ArrayList();
    public final ArrayList mRightMenuItems = new ArrayList();

    /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.row.NotificationMenuRow$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements ValueAnimator.AnimatorUpdateListener {
        public /* synthetic */ NotificationMenuRow this$0;
        public /* synthetic */ boolean val$fromLeft;
        public /* synthetic */ float val$notiThreshold;
        public /* synthetic */ float val$transX;

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            float fAbs = Math.abs(this.val$transX);
            boolean z = this.val$fromLeft;
            if ((!z || this.val$transX > this.val$notiThreshold) && (z || fAbs > this.val$notiThreshold)) {
                return;
            }
            NotificationMenuRow notificationMenuRow = this.this$0;
            if (notificationMenuRow.mMenuFadedIn) {
                return;
            }
            notificationMenuRow.setMenuAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class CheckForDrag implements Runnable {
        public /* synthetic */ NotificationMenuRow this$0;

        @Override // java.lang.Runnable
        public final void run() {
            float fAbs = Math.abs(this.this$0.mTranslation);
            float spaceForMenu = this.this$0.getSpaceForMenu();
            float width = this.this$0.mParent.getWidth() * 0.4f;
            if ((!this.this$0.isMenuVisible() || this.this$0.isMenuLocationChange()) && fAbs >= ((double) spaceForMenu) * 0.4d && fAbs < width) {
                this.this$0.fadeInMenu(width);
            }
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public class NotificationMenuItem implements NotificationMenuRowPlugin.MenuItem {
        public final String mContentDescription;
        public final NotificationGuts.GutsContent mGutsContent;
        public final View mMenuView;
        public final Resources mResources;

        public NotificationMenuItem(Context context, String str, NotificationGuts.GutsContent gutsContent, int i) {
            Resources resources = context.getResources();
            this.mResources = resources;
            int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.notification_menu_icon_padding);
            int color = resources.getColor(R.color.notification_gear_color);
            if (i >= 0) {
                AlphaOptimizedImageView alphaOptimizedImageView = new AlphaOptimizedImageView(context);
                alphaOptimizedImageView.setPadding(dimensionPixelSize, dimensionPixelSize, dimensionPixelSize, dimensionPixelSize);
                alphaOptimizedImageView.setImageDrawable(context.getResources().getDrawable(i));
                alphaOptimizedImageView.setColorFilter(color);
                alphaOptimizedImageView.setAlpha(1.0f);
                this.mMenuView = alphaOptimizedImageView;
            }
            this.mContentDescription = str;
            this.mGutsContent = gutsContent;
        }

        @Override // com.android.systemui.plugins.statusbar.NotificationMenuRowPlugin.MenuItem
        public final String getContentDescription() {
            return this.mContentDescription;
        }

        @Override // com.android.systemui.plugins.statusbar.NotificationMenuRowPlugin.MenuItem
        public final Object getGutsContent() {
            return this.mGutsContent;
        }

        @Override // com.android.systemui.plugins.statusbar.NotificationMenuRowPlugin.MenuItem
        public final View getMenuView() {
            return this.mMenuView;
        }

        @Override // com.android.systemui.plugins.statusbar.NotificationMenuRowPlugin.MenuItem
        public void setAppName(String str) {
            String str2 = String.format(this.mResources.getString(R.string.notification_menu_accessibility), str, this.mContentDescription);
            View view = this.mMenuView;
            if (view != null) {
                view.setContentDescription(str2);
            }
        }
    }

    public NotificationMenuRow(Context context, PeopleNotificationIdentifierImpl peopleNotificationIdentifierImpl, NotificationActivityStarter notificationActivityStarter) {
        this.mContext = context;
        this.mShouldShowMenu = context.getResources().getBoolean(R.bool.config_showNotificationGear);
        this.mNotificationActivityStarter = notificationActivityStarter;
    }

    public static NotificationMenuRowPlugin.MenuItem createSnoozeItem(Context context) {
        Resources resources = context.getResources();
        return new NotificationMenuItem(context, resources.getString(R.string.notification_menu_snooze_description), (NotificationSnooze) LayoutInflater.from(context).inflate(R.layout.notification_snooze, (ViewGroup) null, false), R.drawable.ic_snooze);
    }

    public void beginDrag() {
        this.mSnapping = false;
        ValueAnimator valueAnimator = this.mFadeAnimator;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.mHandler.removeCallbacks(this.mCheckForDrag);
        this.mCheckForDrag = null;
        this.mIsUserTouching = true;
    }

    @Override // com.android.systemui.plugins.statusbar.NotificationMenuRowPlugin
    public final boolean canBeDismissed() {
        return getParent().canViewBeDismissed();
    }

    public void cancelDrag() {
        ValueAnimator valueAnimator = this.mFadeAnimator;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.mHandler.removeCallbacks(this.mCheckForDrag);
    }

    @Override // com.android.systemui.plugins.statusbar.NotificationMenuRowPlugin
    public final void createMenu(ViewGroup viewGroup) {
        this.mParent = (ExpandableNotificationRow) viewGroup;
        createMenuViews(true);
    }

    public final void createMenuViews(boolean z) {
        Resources resources = this.mContext.getResources();
        this.mHorizSpaceForIcon = resources.getDimensionPixelSize(R.dimen.notification_menu_icon_size);
        this.mVertSpaceForIcons = resources.getDimensionPixelSize(R.dimen.notification_min_height);
        this.mLeftMenuItems.clear();
        this.mRightMenuItems.clear();
        boolean z2 = this.mParent.mShowSnooze;
        if (z2) {
            this.mSnoozeItem = createSnoozeItem(this.mContext);
        }
        Context context = this.mContext;
        this.mFeedbackItem = new NotificationMenuItem(context, null, (FeedbackInfo) LayoutInflater.from(context).inflate(R.layout.feedback_info, (ViewGroup) null, false), -1);
        int peopleNotificationType = this.mParent.mEntryAdapter.getPeopleNotificationType();
        StatusBarNotification sbn = this.mParent.mEntryAdapter.getSbn();
        this.mParent.mEntryAdapter.getRanking();
        boolean zIsBundled = this.mParent.mEntryAdapter.isBundled();
        if (peopleNotificationType == 1) {
            Context context2 = this.mContext;
            this.mInfoItem = new NotificationMenuItem(context2, context2.getResources().getString(R.string.notification_menu_gear_description), (PartialConversationInfo) LayoutInflater.from(context2).inflate(R.layout.notification_2025_partial_conversation_info, (ViewGroup) null, false), -1);
        } else if (peopleNotificationType >= 2) {
            Context context3 = this.mContext;
            this.mInfoItem = new NotificationMenuItem(context3, context3.getResources().getString(R.string.notification_menu_gear_description), (NotificationConversationInfo) LayoutInflater.from(context3).inflate(R.layout.notification_2025_conversation_info, (ViewGroup) null, false), -1);
        } else if (sbn != null && sbn.getNotification().isPromotedOngoing()) {
            Context context4 = this.mContext;
            this.mInfoItem = new NotificationMenuItem(context4, context4.getResources().getString(R.string.notification_menu_gear_description), (PromotedNotificationInfo) LayoutInflater.from(context4).inflate(R.layout.promoted_notification_info, (ViewGroup) null, false), -1);
        } else if (zIsBundled) {
            Context context5 = this.mContext;
            this.mInfoItem = new NotificationMenuItem(context5, context5.getResources().getString(R.string.notification_menu_gear_description), (BundledNotificationInfo) LayoutInflater.from(context5).inflate(R.layout.bundled_notification_info, (ViewGroup) null, false), -1);
        } else if (this.mParent.mIsBundle) {
            Context context6 = this.mContext;
            BundleHeaderGutsContent bundleHeaderGutsContent = new BundleHeaderGutsContent();
            bundleHeaderGutsContent.composeView = BundleHeaderGutsKt.createBundleHeaderGutsComposeView(context6);
            initializeBundleHeaderGutsContent(bundleHeaderGutsContent);
            this.mInfoItem = new NotificationMenuItem(this.mContext, this.mContext.getResources().getString(R.string.notification_menu_gear_description), bundleHeaderGutsContent, -1);
        } else {
            Context context7 = this.mContext;
            this.mInfoItem = new NotificationMenuItem(context7, context7.getResources().getString(R.string.notification_menu_gear_description), (NotificationInfo) LayoutInflater.from(context7).inflate(R.layout.notification_2025_info, (ViewGroup) null, false), -1);
        }
        if (z2) {
            this.mRightMenuItems.add(this.mSnoozeItem);
        }
        this.mRightMenuItems.add(this.mInfoItem);
        this.mRightMenuItems.add(this.mFeedbackItem);
        this.mParent.mEntryAdapter.isPromotedOngoing();
        this.mLeftMenuItems.addAll(this.mRightMenuItems);
        FrameLayout frameLayout = this.mMenuContainer;
        if (frameLayout != null) {
            frameLayout.removeAllViews();
            ((ArrayMap) this.mMenuItemsByView).clear();
        } else {
            this.mMenuContainer = new FrameLayout(this.mContext);
        }
        if (z) {
            resetState(false);
            return;
        }
        this.mIconsPlaced = false;
        setMenuLocation();
        if (this.mIsUserTouching) {
            return;
        }
        onSnapOpen();
    }

    public final void fadeInMenu(float f) {
        if (this.mDismissing || this.mAnimating) {
            return;
        }
        if (isMenuLocationChange()) {
            setMenuAlpha(0.0f);
        }
        float f2 = this.mTranslation;
        boolean z = f2 > 0.0f;
        setMenuLocation();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.mAlpha, 1.0f);
        this.mFadeAnimator = valueAnimatorOfFloat;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        anonymousClass1.val$transX = f2;
        anonymousClass1.val$fromLeft = z;
        anonymousClass1.val$notiThreshold = f;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat.addUpdateListener(anonymousClass1);
        this.mFadeAnimator.addListener(new AnimatorListenerAdapter() { // from class: com.android.systemui.statusbar.notification.row.NotificationMenuRow.2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
                NotificationMenuRow.this.setMenuAlpha(0.0f);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                NotificationMenuRow notificationMenuRow = NotificationMenuRow.this;
                notificationMenuRow.mAnimating = false;
                notificationMenuRow.mMenuFadedIn = notificationMenuRow.mAlpha == 1.0f;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
                NotificationMenuRow.this.mAnimating = true;
            }
        });
        this.mFadeAnimator.setInterpolator(Interpolators.ALPHA_IN);
        this.mFadeAnimator.setDuration(200L);
        this.mFadeAnimator.start();
    }

    public float getDismissThreshold() {
        return getParent().getWidth() * 0.6f;
    }

    @Override // com.android.systemui.plugins.statusbar.NotificationMenuRowPlugin
    public final NotificationMenuRowPlugin.MenuItem getFeedbackMenuItem(Context context) {
        return this.mFeedbackItem;
    }

    @Override // com.android.systemui.plugins.statusbar.NotificationMenuRowPlugin
    public final NotificationMenuRowPlugin.MenuItem getLongpressMenuItem(Context context) {
        return this.mInfoItem;
    }

    public float getMaximumSwipeDistance() {
        return this.mHorizSpaceForIcon * 0.2f;
    }

    @Override // com.android.systemui.plugins.statusbar.NotificationMenuRowPlugin
    public final ArrayList getMenuItems(Context context) {
        return this.mOnLeft ? this.mLeftMenuItems : this.mRightMenuItems;
    }

    @Override // com.android.systemui.plugins.statusbar.NotificationMenuRowPlugin
    public final int getMenuSnapTarget() {
        boolean zIsMenuOnLeft = isMenuOnLeft();
        int spaceForMenu = getSpaceForMenu();
        return zIsMenuOnLeft ? spaceForMenu : -spaceForMenu;
    }

    @Override // com.android.systemui.plugins.statusbar.NotificationMenuRowPlugin
    public final View getMenuView() {
        return this.mMenuContainer;
    }

    public float getMinimumSwipeDistance() {
        return this.mHorizSpaceForIcon * (getParent().canViewBeDismissed() ? 0.25f : 0.15f);
    }

    public ExpandableNotificationRow getParent() {
        return this.mParent;
    }

    @Override // com.android.systemui.plugins.statusbar.NotificationMenuRowPlugin
    public final Point getRevealAnimationOrigin() {
        View view = this.mInfoItem.mMenuView;
        int width = (view.getWidth() / 2) + view.getPaddingLeft() + view.getLeft();
        int height = (view.getHeight() / 2) + view.getPaddingTop() + view.getTop();
        return isMenuOnLeft() ? new Point(width, height) : new Point(this.mParent.getRight() - width, height);
    }

    public float getSnapBackThreshold() {
        return getSpaceForMenu() - getMaximumSwipeDistance();
    }

    @Override // com.android.systemui.plugins.statusbar.NotificationMenuRowPlugin
    public final NotificationMenuRowPlugin.MenuItem getSnoozeMenuItem(Context context) {
        return this.mSnoozeItem;
    }

    public int getSpaceForMenu() {
        return this.mMenuContainer.getChildCount() * this.mHorizSpaceForIcon;
    }

    public float getTranslation() {
        return this.mTranslation;
    }

    public void initializeBundleHeaderGutsContent(BundleHeaderGutsContent bundleHeaderGutsContent) {
        NotificationMenuRow$$ExternalSyntheticLambda0 notificationMenuRow$$ExternalSyntheticLambda0 = new NotificationMenuRow$$ExternalSyntheticLambda0();
        notificationMenuRow$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        NotificationMenuRow$$ExternalSyntheticLambda1 notificationMenuRow$$ExternalSyntheticLambda1 = new NotificationMenuRow$$ExternalSyntheticLambda1();
        notificationMenuRow$$ExternalSyntheticLambda1.f$0 = this;
        notificationMenuRow$$ExternalSyntheticLambda1.f$1 = bundleHeaderGutsContent;
        VarHandle.storeStoreFence();
        NotificationMenuRow$$ExternalSyntheticLambda2 notificationMenuRow$$ExternalSyntheticLambda2 = new NotificationMenuRow$$ExternalSyntheticLambda2();
        notificationMenuRow$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        ExpandableNotificationRow expandableNotificationRow = this.mParent;
        bundleHeaderGutsContent.getClass();
        BundleRepository bundleRepository = ((BundleEntryAdapter) expandableNotificationRow.mEntryAdapter).entry.bundleRepository;
        int i = bundleRepository.titleText;
        int i2 = bundleRepository.bundleIcon;
        int i3 = bundleRepository.summaryText;
        BundleHeaderGutsContent$$ExternalSyntheticLambda0 bundleHeaderGutsContent$$ExternalSyntheticLambda0 = new BundleHeaderGutsContent$$ExternalSyntheticLambda0();
        bundleHeaderGutsContent$$ExternalSyntheticLambda0.f$0 = notificationMenuRow$$ExternalSyntheticLambda2;
        bundleHeaderGutsContent$$ExternalSyntheticLambda0.f$1 = bundleRepository;
        VarHandle.storeStoreFence();
        BundleHeaderGutsContent$$ExternalSyntheticLambda1 bundleHeaderGutsContent$$ExternalSyntheticLambda1 = new BundleHeaderGutsContent$$ExternalSyntheticLambda1(0);
        bundleHeaderGutsContent$$ExternalSyntheticLambda1.f$0 = bundleHeaderGutsContent;
        VarHandle.storeStoreFence();
        BundleHeaderGutsViewModel bundleHeaderGutsViewModel = new BundleHeaderGutsViewModel();
        bundleHeaderGutsViewModel.titleText = i;
        bundleHeaderGutsViewModel.summaryText = i3;
        bundleHeaderGutsViewModel.bundleIcon = i2;
        bundleHeaderGutsViewModel.onSettingsClicked = notificationMenuRow$$ExternalSyntheticLambda0;
        bundleHeaderGutsViewModel.disableBundle = bundleHeaderGutsContent$$ExternalSyntheticLambda0;
        bundleHeaderGutsViewModel.onDismissClicked = notificationMenuRow$$ExternalSyntheticLambda1;
        bundleHeaderGutsViewModel.closeGuts = bundleHeaderGutsContent$$ExternalSyntheticLambda1;
        bundleHeaderGutsViewModel.switchState$delegate = SnapshotStateKt.mutableStateOf$default(Boolean.TRUE);
        VarHandle.storeStoreFence();
        RepeatWhenAttachedKt.repeatWhenAttached$default(bundleHeaderGutsContent.composeView, null, new BundleHeaderGutsContent$bindNotification$3(bundleHeaderGutsViewModel, bundleHeaderGutsContent, null), 3);
    }

    public boolean isDismissing() {
        return this.mDismissing;
    }

    public final boolean isMenuLocationChange() {
        float f = this.mTranslation;
        int i = this.mIconPadding;
        return (isMenuOnLeft() && ((f > ((float) (-i)) ? 1 : (f == ((float) (-i)) ? 0 : -1)) < 0)) || (!isMenuOnLeft() && ((f > ((float) i) ? 1 : (f == ((float) i) ? 0 : -1)) > 0));
    }

    public boolean isMenuOnLeft() {
        return this.mOnLeft;
    }

    public boolean isMenuSnapped() {
        return this.mMenuSnapped;
    }

    public boolean isMenuSnappedOnLeft() {
        return this.mMenuSnappedOnLeft;
    }

    @Override // com.android.systemui.plugins.statusbar.NotificationMenuRowPlugin
    public final boolean isMenuVisible() {
        return this.mAlpha > 0.0f;
    }

    @Override // com.android.systemui.plugins.statusbar.NotificationMenuRowPlugin
    public final boolean isSnappedAndOnSameSide() {
        return isMenuSnapped() && isMenuVisible() && isMenuSnappedOnLeft() == isMenuOnLeft();
    }

    public boolean isSnapping() {
        return this.mSnapping;
    }

    public boolean isSnappingToDismiss() {
        return this.mSnappingToDismiss;
    }

    @Override // com.android.systemui.plugins.statusbar.NotificationMenuRowPlugin
    public final boolean isSwipedEnoughToShowMenu() {
        float minimumSwipeDistance = getMinimumSwipeDistance();
        float translation = getTranslation();
        if (isMenuVisible()) {
            return isMenuOnLeft() ? translation > minimumSwipeDistance : translation < (-minimumSwipeDistance);
        }
        return false;
    }

    @Override // com.android.systemui.plugins.statusbar.NotificationMenuRowPlugin
    public final boolean isTowardsMenu(float f) {
        if (!isMenuVisible()) {
            return false;
        }
        if (!isMenuOnLeft() || f > 0.0f) {
            return !isMenuOnLeft() && f >= 0.0f;
        }
        return true;
    }

    public boolean isUserTouching() {
        return this.mIsUserTouching;
    }

    @Override // com.android.systemui.plugins.statusbar.NotificationMenuRowPlugin
    public final boolean isWithinSnapMenuThreshold() {
        if (getSpaceForMenu() == 0) {
            return false;
        }
        float translation = getTranslation();
        float snapBackThreshold = getSnapBackThreshold();
        float dismissThreshold = getDismissThreshold();
        return isMenuOnLeft() ? translation > snapBackThreshold && translation < dismissThreshold : translation < (-snapBackThreshold) && translation > (-dismissThreshold);
    }

    @Override // com.android.systemui.plugins.statusbar.NotificationMenuRowPlugin
    public final NotificationMenuRowPlugin.MenuItem menuItemToExposeOnSnap() {
        return null;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (this.mMenuListener == null) {
            return;
        }
        view.getLocationOnScreen(this.mIconLocation);
        this.mParent.getLocationOnScreen(this.mParentLocation);
        int i = this.mHorizSpaceForIcon / 2;
        int height = view.getHeight() / 2;
        int[] iArr = this.mIconLocation;
        int i2 = iArr[0];
        int[] iArr2 = this.mParentLocation;
        int i3 = (i2 - iArr2[0]) + i;
        int i4 = (iArr[1] - iArr2[1]) + height;
        if (((ArrayMap) this.mMenuItemsByView).containsKey(view)) {
            this.mMenuListener.onMenuClicked(this.mParent, i3, i4, (NotificationMenuRowPlugin.MenuItem) ((ArrayMap) this.mMenuItemsByView).get(view));
        }
    }

    @Override // com.android.systemui.plugins.statusbar.NotificationMenuRowPlugin
    public final void onConfigurationChanged() {
        this.mParent.mLayoutListener = this;
    }

    @Override // com.android.systemui.plugins.statusbar.NotificationMenuRowPlugin
    public final void onDismiss() {
        cancelDrag();
        this.mMenuSnapped = false;
        this.mDismissing = true;
    }

    @Override // com.android.systemui.plugins.statusbar.NotificationMenuRowPlugin
    public final void onNotificationUpdated() {
        if (this.mMenuContainer == null) {
            return;
        }
        createMenuViews(!isMenuVisible());
    }

    @Override // com.android.systemui.plugins.statusbar.NotificationMenuRowPlugin
    public final void onParentHeightUpdate() {
        FrameLayout frameLayout;
        if (this.mParent != null) {
            if ((this.mLeftMenuItems.isEmpty() && this.mRightMenuItems.isEmpty()) || (frameLayout = this.mMenuContainer) == null) {
                return;
            }
            frameLayout.setTranslationY(this.mParent.mActualHeight < this.mVertSpaceForIcons ? (r1 / 2) - (this.mHorizSpaceForIcon / 2) : (r2 - this.mHorizSpaceForIcon) / 2);
        }
    }

    @Override // com.android.systemui.plugins.statusbar.NotificationMenuRowPlugin
    public final void onParentTranslationUpdate(float f) {
        this.mTranslation = f;
        if (this.mAnimating || !this.mMenuFadedIn) {
            return;
        }
        float width = this.mParent.getWidth() * 0.3f;
        float fAbs = Math.abs(f);
        setMenuAlpha(fAbs != 0.0f ? fAbs <= width ? 1.0f : 1.0f - ((fAbs - width) / (this.mParent.getWidth() - width)) : 0.0f);
    }

    @Override // com.android.systemui.plugins.statusbar.NotificationMenuRowPlugin
    public final void onSnapClosed() {
        cancelDrag();
        this.mMenuSnapped = false;
        this.mSnapping = true;
    }

    @Override // com.android.systemui.plugins.statusbar.NotificationMenuRowPlugin
    public final void onSnapOpen() {
        ExpandableNotificationRow expandableNotificationRow;
        this.mMenuSnapped = true;
        this.mMenuSnappedOnLeft = isMenuOnLeft();
        if (this.mAlpha == 0.0f && (expandableNotificationRow = this.mParent) != null) {
            fadeInMenu(expandableNotificationRow.getWidth());
        }
        NotificationMenuRowPlugin.OnMenuEventListener onMenuEventListener = this.mMenuListener;
        if (onMenuEventListener != null) {
            onMenuEventListener.onMenuShown(getParent());
        }
    }

    @Override // com.android.systemui.plugins.statusbar.NotificationMenuRowPlugin
    public final void onTouchEnd() {
        this.mIsUserTouching = false;
    }

    @Override // com.android.systemui.plugins.statusbar.NotificationMenuRowPlugin
    public final void onTouchMove(float f) {
        CheckForDrag checkForDrag;
        this.mSnapping = false;
        if (!isTowardsMenu(f) && isMenuLocationChange()) {
            this.mMenuSnapped = false;
            if (this.mHandler.hasCallbacks(this.mCheckForDrag)) {
                setMenuAlpha(0.0f);
                setMenuLocation();
            } else {
                this.mCheckForDrag = null;
            }
        }
        if (this.mShouldShowMenu && !NotificationStackScrollLayout.isPinnedHeadsUp(getParent()) && !this.mParent.areGutsExposed() && !this.mParent.showingPulsing() && ((checkForDrag = this.mCheckForDrag) == null || !this.mHandler.hasCallbacks(checkForDrag))) {
            CheckForDrag checkForDrag2 = new CheckForDrag();
            checkForDrag2.this$0 = this;
            VarHandle.storeStoreFence();
            this.mCheckForDrag = checkForDrag2;
            this.mHandler.postDelayed(checkForDrag2, 60L);
        }
        if (canBeDismissed()) {
            float dismissThreshold = getDismissThreshold();
            this.mSnappingToDismiss = f < (-dismissThreshold) || f > dismissThreshold;
        }
    }

    @Override // com.android.systemui.plugins.statusbar.NotificationMenuRowPlugin
    public final void onTouchStart() {
        beginDrag();
        this.mSnappingToDismiss = false;
    }

    @Override // com.android.systemui.plugins.statusbar.NotificationMenuRowPlugin
    public final void resetMenu() {
        resetState(true);
    }

    public final void resetState(boolean z) {
        setMenuAlpha(0.0f);
        this.mIconsPlaced = false;
        this.mMenuFadedIn = false;
        this.mAnimating = false;
        this.mSnapping = false;
        this.mDismissing = false;
        this.mMenuSnapped = false;
        setMenuLocation();
        NotificationMenuRowPlugin.OnMenuEventListener onMenuEventListener = this.mMenuListener;
        if (onMenuEventListener == null || !z) {
            return;
        }
        onMenuEventListener.onMenuReset(this.mParent);
    }

    @Override // com.android.systemui.plugins.statusbar.NotificationMenuRowPlugin
    public final void setAppName(String str) {
        if (str == null) {
            return;
        }
        ArrayList arrayList = this.mLeftMenuItems;
        this.mContext.getResources();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((NotificationMenuRowPlugin.MenuItem) arrayList.get(i)).setAppName(str);
        }
        ArrayList arrayList2 = this.mRightMenuItems;
        this.mContext.getResources();
        int size2 = arrayList2.size();
        for (int i2 = 0; i2 < size2; i2++) {
            ((NotificationMenuRowPlugin.MenuItem) arrayList2.get(i2)).setAppName(str);
        }
    }

    public void setMenuAlpha(float f) {
        this.mAlpha = f;
        FrameLayout frameLayout = this.mMenuContainer;
        if (frameLayout == null) {
            return;
        }
        if (f == 0.0f) {
            this.mMenuFadedIn = false;
            frameLayout.setVisibility(4);
        } else {
            frameLayout.setVisibility(0);
        }
        int childCount = this.mMenuContainer.getChildCount();
        for (int i = 0; i < childCount; i++) {
            this.mMenuContainer.getChildAt(i).setAlpha(this.mAlpha);
        }
    }

    @Override // com.android.systemui.plugins.statusbar.NotificationMenuRowPlugin
    public final void setMenuClickListener(NotificationMenuRowPlugin.OnMenuEventListener onMenuEventListener) {
        this.mMenuListener = onMenuEventListener;
    }

    public final void setMenuLocation() {
        FrameLayout frameLayout;
        int i = 0;
        boolean z = this.mTranslation > 0.0f;
        if ((this.mIconsPlaced && z == isMenuOnLeft()) || isSnapping() || (frameLayout = this.mMenuContainer) == null || !frameLayout.isAttachedToWindow()) {
            return;
        }
        boolean z2 = this.mOnLeft;
        this.mOnLeft = z;
        if (z2 != z) {
            FrameLayout frameLayout2 = this.mMenuContainer;
            if (frameLayout2 != null) {
                frameLayout2.removeAllViews();
                ((ArrayMap) this.mMenuItemsByView).clear();
            } else {
                this.mMenuContainer = new FrameLayout(this.mContext);
            }
        }
        int childCount = this.mMenuContainer.getChildCount();
        while (i < childCount) {
            View childAt = this.mMenuContainer.getChildAt(i);
            float f = this.mHorizSpaceForIcon * i;
            i++;
            float width = this.mParent.getWidth() - (this.mHorizSpaceForIcon * i);
            if (!z) {
                f = width;
            }
            childAt.setX(f);
        }
        this.mIconsPlaced = true;
    }

    @Override // com.android.systemui.plugins.statusbar.NotificationMenuRowPlugin
    public final boolean shouldShowGutsOnSnapOpen() {
        return false;
    }

    @Override // com.android.systemui.plugins.statusbar.NotificationMenuRowPlugin
    public final boolean shouldShowMenu() {
        return this.mShouldShowMenu;
    }

    @Override // com.android.systemui.plugins.statusbar.NotificationMenuRowPlugin
    public final boolean shouldSnapBack() {
        float translation = getTranslation();
        float snapBackThreshold = getSnapBackThreshold();
        return isMenuOnLeft() ? translation < snapBackThreshold : translation > (-snapBackThreshold);
    }

    @Override // com.android.systemui.plugins.statusbar.NotificationMenuRowPlugin
    public final void setMenuItems(ArrayList arrayList) {
    }
}
