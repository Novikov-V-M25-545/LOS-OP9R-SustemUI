package com.android.systemui.statusbar.notification.row;

import android.animation.TimeInterpolator;
import android.app.INotificationManager;
import android.app.Notification;
import android.app.NotificationChannel;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ShortcutInfo;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.RemoteException;
import android.os.UserHandle;
import android.os.UserManager;
import android.service.notification.NotificationListenerService;
import android.service.notification.StatusBarNotification;
import android.transition.ChangeBounds;
import android.transition.Fade;
import android.transition.Transition;
import android.transition.TransitionManager;
import android.transition.TransitionSet;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.animation.Interpolator;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.android.app.animation.Interpolators;
import com.android.settingslib.Utils;
import com.android.settingslib.notification.ConversationIconFactory;
import com.android.systemui.people.widget.PeopleSpaceWidgetManager;
import com.android.systemui.shade.ShadeController;
import com.android.systemui.statusbar.notification.NotificationChannelHelper;
import com.android.systemui.statusbar.notification.collection.EntryAdapter;
import com.android.systemui.statusbar.notification.row.NotificationGuts;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.util.Optional;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public class NotificationConversationInfo extends LinearLayout implements NotificationGuts.GutsContent {
    public static final /* synthetic */ int $r8$clinit = 0;
    public int mActualHeight;
    public int mAppBubble;
    public String mAppName;
    public int mAppUid;
    public Handler mBgHandler;
    public Notification.BubbleMetadata mBubbleMetadata;
    public Optional mBubblesManagerOptional;
    public TextView mDefaultDescriptionView;
    public String mDelegatePkg;
    public EntryAdapter mEntryAdapter;
    public NotificationGutsManager$$ExternalSyntheticLambda2 mFeedbackClickListener;
    public NotificationGuts mGutsContainer;
    public INotificationManager mINotificationManager;
    public ConversationIconFactory mIconFactory;
    public boolean mIsDeviceProvisioned;
    public Handler mMainHandler;
    public NotificationChannel mNotificationChannel;
    public final NotificationConversationInfo$$ExternalSyntheticLambda0 mOnDefaultClick;
    public final NotificationConversationInfo$$ExternalSyntheticLambda0 mOnDone;
    public final NotificationConversationInfo$$ExternalSyntheticLambda0 mOnFavoriteClick;
    public final NotificationConversationInfo$$ExternalSyntheticLambda0 mOnMuteClick;
    public NotificationGutsManager$$ExternalSyntheticLambda1 mOnSettingsClickListener;
    public String mPackageName;
    public PeopleSpaceWidgetManager mPeopleSpaceWidgetManager;
    public PackageManager mPm;
    public boolean mPressedApply;
    public TextView mPriorityDescriptionView;
    public NotificationListenerService.Ranking mRanking;
    public StatusBarNotification mSbn;
    public int mSelectedAction;
    public ShadeController mShadeController;
    public ShortcutInfo mShortcutInfo;
    public TextView mSilentDescriptionView;
    boolean mSkipPost;
    public UserManager mUm;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class UpdateChannelRunnable implements Runnable {
        public int mAction;
        public String mAppPkg;
        public int mAppUid;
        public NotificationChannel mChannelToUpdate;
        public INotificationManager mINotificationManager;
        public /* synthetic */ NotificationConversationInfo this$0;

        @Override // java.lang.Runnable
        public final void run() {
            try {
                if (!this.mChannelToUpdate.isConversation()) {
                    Context context = this.this$0.getContext();
                    INotificationManager iNotificationManager = this.mINotificationManager;
                    NotificationConversationInfo notificationConversationInfo = this.this$0;
                    this.mChannelToUpdate = NotificationChannelHelper.createConversationChannelIfNeeded(context, iNotificationManager, notificationConversationInfo.mRanking, notificationConversationInfo.mSbn, this.mChannelToUpdate);
                }
                int i = this.mAction;
                if (i == 0) {
                    NotificationChannel notificationChannel = this.mChannelToUpdate;
                    notificationChannel.setImportance(Math.max(notificationChannel.getOriginalImportance(), 3));
                    if (this.mChannelToUpdate.isImportantConversation()) {
                        this.mChannelToUpdate.setImportantConversation(false);
                        this.mChannelToUpdate.setAllowBubbles(false);
                    }
                } else if (i == 2) {
                    int i2 = 1;
                    this.mChannelToUpdate.setImportantConversation(true);
                    if (this.mChannelToUpdate.isImportantConversation()) {
                        this.mChannelToUpdate.setAllowBubbles(true);
                        if (this.this$0.mAppBubble == 0) {
                            this.mINotificationManager.setBubblesAllowed(this.mAppPkg, this.mAppUid, 2);
                        }
                        if (this.this$0.mBubblesManagerOptional.isPresent()) {
                            NotificationConversationInfo notificationConversationInfo2 = this.this$0;
                            NotificationConversationInfo$$ExternalSyntheticLambda4 notificationConversationInfo$$ExternalSyntheticLambda4 = new NotificationConversationInfo$$ExternalSyntheticLambda4(i2);
                            notificationConversationInfo$$ExternalSyntheticLambda4.f$0 = this;
                            VarHandle.storeStoreFence();
                            notificationConversationInfo2.post(notificationConversationInfo$$ExternalSyntheticLambda4);
                        }
                    }
                    NotificationChannel notificationChannel2 = this.mChannelToUpdate;
                    notificationChannel2.setImportance(Math.max(notificationChannel2.getOriginalImportance(), 3));
                } else if (i == 4) {
                    if (this.mChannelToUpdate.getImportance() == -1000 || this.mChannelToUpdate.getImportance() >= 3) {
                        this.mChannelToUpdate.setImportance(2);
                    }
                    if (this.mChannelToUpdate.isImportantConversation()) {
                        this.mChannelToUpdate.setImportantConversation(false);
                        this.mChannelToUpdate.setAllowBubbles(false);
                    }
                }
                this.mINotificationManager.updateNotificationChannelForPackage(this.mAppPkg, this.mAppUid, this.mChannelToUpdate);
            } catch (RemoteException e) {
                Log.e("ConversationGuts", "Unable to update notification channel", e);
            }
        }
    }

    public NotificationConversationInfo(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mSelectedAction = -1;
        this.mSkipPost = false;
        NotificationConversationInfo$$ExternalSyntheticLambda0 notificationConversationInfo$$ExternalSyntheticLambda0 = new NotificationConversationInfo$$ExternalSyntheticLambda0(0);
        notificationConversationInfo$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.mOnFavoriteClick = notificationConversationInfo$$ExternalSyntheticLambda0;
        NotificationConversationInfo$$ExternalSyntheticLambda0 notificationConversationInfo$$ExternalSyntheticLambda02 = new NotificationConversationInfo$$ExternalSyntheticLambda0(1);
        notificationConversationInfo$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        this.mOnDefaultClick = notificationConversationInfo$$ExternalSyntheticLambda02;
        NotificationConversationInfo$$ExternalSyntheticLambda0 notificationConversationInfo$$ExternalSyntheticLambda03 = new NotificationConversationInfo$$ExternalSyntheticLambda0(2);
        notificationConversationInfo$$ExternalSyntheticLambda03.f$0 = this;
        VarHandle.storeStoreFence();
        this.mOnMuteClick = notificationConversationInfo$$ExternalSyntheticLambda03;
        NotificationConversationInfo$$ExternalSyntheticLambda0 notificationConversationInfo$$ExternalSyntheticLambda04 = new NotificationConversationInfo$$ExternalSyntheticLambda0(3);
        notificationConversationInfo$$ExternalSyntheticLambda04.f$0 = this;
        VarHandle.storeStoreFence();
        this.mOnDone = notificationConversationInfo$$ExternalSyntheticLambda04;
    }

    public final void bindIcon(boolean z) {
        Drawable defaultActivityIcon;
        ConversationIconFactory conversationIconFactory = this.mIconFactory;
        Drawable shortcutIconDrawable = conversationIconFactory.mLauncherApps.getShortcutIconDrawable(this.mShortcutInfo, conversationIconFactory.fullResIconDpi);
        if (shortcutIconDrawable == null) {
            shortcutIconDrawable = ((LinearLayout) this).mContext.getDrawable(R.drawable.ic_person).mutate();
            shortcutIconDrawable.setTint(((LinearLayout) this).mContext.getColor(android.R.color.materialColorSecondary));
        }
        ((ImageView) findViewById(R.id.conversation_icon)).setImageDrawable(shortcutIconDrawable);
        ImageView imageView = (ImageView) findViewById(R.id.conversation_icon_badge_icon);
        ConversationIconFactory conversationIconFactory2 = this.mIconFactory;
        String str = this.mPackageName;
        int userId = UserHandle.getUserId(this.mSbn.getUid());
        conversationIconFactory2.getClass();
        try {
            defaultActivityIcon = Utils.getBadgedIcon(conversationIconFactory2.context, conversationIconFactory2.mPackageManager.getApplicationInfoAsUser(str, 128, userId));
        } catch (PackageManager.NameNotFoundException unused) {
            defaultActivityIcon = conversationIconFactory2.mPackageManager.getDefaultActivityIcon();
        }
        imageView.setImageDrawable(defaultActivityIcon);
        findViewById(R.id.conversation_icon_badge_ring).setVisibility(z ? 0 : 8);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x009f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void bindNotification(android.content.pm.PackageManager r2, android.os.UserManager r3, com.android.systemui.people.widget.PeopleSpaceWidgetManager r4, android.app.INotificationManager r5, com.android.systemui.statusbar.notification.collection.inflation.OnUserInteractionCallbackImpl r6, java.lang.String r7, com.android.systemui.statusbar.notification.collection.EntryAdapter r8, android.service.notification.NotificationListenerService.Ranking r9, android.service.notification.StatusBarNotification r10, com.android.systemui.statusbar.notification.row.NotificationGutsManager$$ExternalSyntheticLambda1 r11, com.android.systemui.statusbar.notification.row.NotificationGutsManager$$ExternalSyntheticLambda2 r12, com.android.settingslib.notification.ConversationIconFactory r13, boolean r14, android.os.Handler r15, android.os.Handler r16, java.util.Optional r17, com.android.systemui.shade.ShadeController r18, boolean r19, com.android.systemui.statusbar.notification.row.ExpandableNotificationRow$$ExternalSyntheticLambda4 r20) {
        /*
            Method dump skipped, instruction units count: 620
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.notification.row.NotificationConversationInfo.bindNotification(android.content.pm.PackageManager, android.os.UserManager, com.android.systemui.people.widget.PeopleSpaceWidgetManager, android.app.INotificationManager, com.android.systemui.statusbar.notification.collection.inflation.OnUserInteractionCallbackImpl, java.lang.String, com.android.systemui.statusbar.notification.collection.EntryAdapter, android.service.notification.NotificationListenerService$Ranking, android.service.notification.StatusBarNotification, com.android.systemui.statusbar.notification.row.NotificationGutsManager$$ExternalSyntheticLambda1, com.android.systemui.statusbar.notification.row.NotificationGutsManager$$ExternalSyntheticLambda2, com.android.settingslib.notification.ConversationIconFactory, boolean, android.os.Handler, android.os.Handler, java.util.Optional, com.android.systemui.shade.ShadeController, boolean, com.android.systemui.statusbar.notification.row.ExpandableNotificationRow$$ExternalSyntheticLambda4):void");
    }

    @Override // com.android.systemui.statusbar.notification.row.NotificationGuts.GutsContent
    public final int getActualHeight() {
        return this.mActualHeight;
    }

    public final int getPriority() {
        if (this.mNotificationChannel.getImportance() > 2 || this.mNotificationChannel.getImportance() <= -1000) {
            return this.mNotificationChannel.isImportantConversation() ? 2 : 0;
        }
        return 4;
    }

    @Override // com.android.systemui.statusbar.notification.row.NotificationGuts.GutsContent
    public final boolean handleCloseControls(boolean z, boolean z2) {
        int i;
        int i2 = 0;
        if (z && (i = this.mSelectedAction) > -1) {
            Handler handler = this.mBgHandler;
            INotificationManager iNotificationManager = this.mINotificationManager;
            String str = this.mPackageName;
            int i3 = this.mAppUid;
            NotificationChannel notificationChannel = this.mNotificationChannel;
            UpdateChannelRunnable updateChannelRunnable = new UpdateChannelRunnable();
            updateChannelRunnable.this$0 = this;
            updateChannelRunnable.mINotificationManager = iNotificationManager;
            updateChannelRunnable.mAppPkg = str;
            updateChannelRunnable.mAppUid = i3;
            updateChannelRunnable.mChannelToUpdate = notificationChannel;
            updateChannelRunnable.mAction = i;
            VarHandle.storeStoreFence();
            handler.post(updateChannelRunnable);
            this.mEntryAdapter.markForUserTriggeredMovement(true);
            Handler handler2 = this.mMainHandler;
            NotificationConversationInfo$$ExternalSyntheticLambda4 notificationConversationInfo$$ExternalSyntheticLambda4 = new NotificationConversationInfo$$ExternalSyntheticLambda4(i2);
            notificationConversationInfo$$ExternalSyntheticLambda4.f$0 = this;
            VarHandle.storeStoreFence();
            handler2.postDelayed(notificationConversationInfo$$ExternalSyntheticLambda4, 360L);
        }
        this.mSelectedAction = -1;
        this.mPressedApply = false;
        return false;
    }

    public boolean isAnimating() {
        return false;
    }

    @Override // com.android.systemui.statusbar.notification.row.NotificationGuts.GutsContent
    public final boolean needsFalsingProtection() {
        return true;
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        this.mDefaultDescriptionView = (TextView) findViewById(R.id.default_summary);
        this.mSilentDescriptionView = (TextView) findViewById(R.id.silence_summary);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        if (this.mGutsContainer == null || accessibilityEvent.getEventType() != 32) {
            return;
        }
        if (this.mGutsContainer.mExposed) {
            accessibilityEvent.getText().add(((LinearLayout) this).mContext.getString(R.string.notification_channel_controls_opened_accessibility, this.mAppName));
        } else {
            accessibilityEvent.getText().add(((LinearLayout) this).mContext.getString(R.string.notification_channel_controls_closed_accessibility, this.mAppName));
        }
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.mActualHeight = getHeight();
    }

    @Override // android.view.View
    public final boolean post(Runnable runnable) {
        if (!this.mSkipPost) {
            return super.post(runnable);
        }
        runnable.run();
        return true;
    }

    @Override // com.android.systemui.statusbar.notification.row.NotificationGuts.GutsContent
    public final void setGutsParent(NotificationGuts notificationGuts) {
        this.mGutsContainer = notificationGuts;
    }

    public void setSelectedAction(int i) {
        if (this.mSelectedAction == i) {
            return;
        }
        this.mSelectedAction = i;
    }

    @Override // com.android.systemui.statusbar.notification.row.NotificationGuts.GutsContent
    public final boolean shouldBeSavedOnClose() {
        return this.mPressedApply;
    }

    public final void updateToggleActions(int i, boolean z) {
        if (z) {
            TransitionSet transitionSet = new TransitionSet();
            transitionSet.setOrdering(0);
            TransitionSet transitionSetAddTransition = transitionSet.addTransition(new Fade(2)).addTransition(new ChangeBounds());
            Transition duration = new Fade(1).setStartDelay(150L).setDuration(200L);
            Interpolator interpolator = Interpolators.FAST_OUT_SLOW_IN;
            transitionSetAddTransition.addTransition(duration.setInterpolator(interpolator));
            transitionSet.setDuration(350L);
            transitionSet.setInterpolator((TimeInterpolator) interpolator);
            TransitionManager.beginDelayedTransition(this, transitionSet);
        }
        View viewFindViewById = findViewById(R.id.priority);
        View viewFindViewById2 = findViewById(R.id.default_behavior);
        View viewFindViewById3 = findViewById(R.id.silence);
        if (i == 0) {
            this.mDefaultDescriptionView.setVisibility(0);
            this.mSilentDescriptionView.setVisibility(8);
            this.mPriorityDescriptionView.setVisibility(8);
            NotificationConversationInfo$$ExternalSyntheticLambda5 notificationConversationInfo$$ExternalSyntheticLambda5 = new NotificationConversationInfo$$ExternalSyntheticLambda5(2);
            notificationConversationInfo$$ExternalSyntheticLambda5.f$0 = viewFindViewById;
            notificationConversationInfo$$ExternalSyntheticLambda5.f$1 = viewFindViewById2;
            notificationConversationInfo$$ExternalSyntheticLambda5.f$2 = viewFindViewById3;
            VarHandle.storeStoreFence();
            post(notificationConversationInfo$$ExternalSyntheticLambda5);
        } else if (i == 2) {
            this.mPriorityDescriptionView.setVisibility(0);
            this.mDefaultDescriptionView.setVisibility(8);
            this.mSilentDescriptionView.setVisibility(8);
            NotificationConversationInfo$$ExternalSyntheticLambda5 notificationConversationInfo$$ExternalSyntheticLambda52 = new NotificationConversationInfo$$ExternalSyntheticLambda5(0);
            notificationConversationInfo$$ExternalSyntheticLambda52.f$0 = viewFindViewById;
            notificationConversationInfo$$ExternalSyntheticLambda52.f$1 = viewFindViewById2;
            notificationConversationInfo$$ExternalSyntheticLambda52.f$2 = viewFindViewById3;
            VarHandle.storeStoreFence();
            post(notificationConversationInfo$$ExternalSyntheticLambda52);
        } else {
            if (i != 4) {
                throw new IllegalArgumentException("Unrecognized behavior: " + this.mSelectedAction);
            }
            this.mSilentDescriptionView.setVisibility(0);
            this.mDefaultDescriptionView.setVisibility(8);
            this.mPriorityDescriptionView.setVisibility(8);
            NotificationConversationInfo$$ExternalSyntheticLambda5 notificationConversationInfo$$ExternalSyntheticLambda53 = new NotificationConversationInfo$$ExternalSyntheticLambda5(1);
            notificationConversationInfo$$ExternalSyntheticLambda53.f$0 = viewFindViewById;
            notificationConversationInfo$$ExternalSyntheticLambda53.f$1 = viewFindViewById2;
            notificationConversationInfo$$ExternalSyntheticLambda53.f$2 = viewFindViewById3;
            VarHandle.storeStoreFence();
            post(notificationConversationInfo$$ExternalSyntheticLambda53);
        }
        ((TextView) findViewById(R.id.done)).setText(getPriority() != i ? R.string.inline_ok_button : R.string.inline_done_button);
        bindIcon(i == 2);
    }

    @Override // com.android.systemui.statusbar.notification.row.NotificationGuts.GutsContent
    public final boolean willBeRemoved() {
        return false;
    }

    public final boolean willBypassDnd() {
        try {
            int i = this.mINotificationManager.getConsolidatedNotificationPolicy().priorityConversationSenders;
            return i == 2 || i == 1;
        } catch (RemoteException e) {
            Log.e("ConversationGuts", "Could not check conversation senders", e);
            return false;
        }
    }

    @Override // com.android.systemui.statusbar.notification.row.NotificationGuts.GutsContent
    public final View getContentView() {
        return this;
    }

    @Override // com.android.systemui.statusbar.notification.row.NotificationGuts.GutsContent
    public final void onFinishedClosing() {
    }
}
