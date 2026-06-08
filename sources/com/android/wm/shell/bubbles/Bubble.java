package com.android.wm.shell.bubbles;

import android.app.Notification;
import android.app.PendingIntent;
import android.app.Person;
import android.content.Context;
import android.content.Intent;
import android.content.LocusId;
import android.content.pm.PackageManager;
import android.content.pm.ShortcutInfo;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import android.os.Parcelable;
import android.os.UserHandle;
import android.service.notification.NotificationListenerService;
import android.text.TextUtils;
import android.util.Log;
import androidx.compose.runtime.OpaqueKey$$ExternalSyntheticOutline0;
import com.android.internal.logging.InstanceId;
import com.android.internal.protolog.ProtoLogImpl_1322769534;
import com.android.keyguard.KeyguardUpdateMonitor$$ExternalSyntheticOutline0;
import com.android.launcher3.icons.BitmapInfo;
import com.android.launcher3.icons.BubbleIconFactory;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.bubbles.BubbleController;
import com.android.wm.shell.bubbles.BubbleTransitions;
import com.android.wm.shell.bubbles.BubbleViewInfoTask;
import com.android.wm.shell.bubbles.Bubbles;
import com.android.wm.shell.bubbles.appinfo.BubbleAppInfoProvider;
import com.android.wm.shell.bubbles.bar.BubbleBarExpandedView;
import com.android.wm.shell.bubbles.util.BubbleUtils;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.shared.bubbles.logging.BubbleLog;
import com.android.wm.shell.taskview.TaskView;
import com.android.wm.shell.taskview.TaskViewController;
import com.android.wm.shell.taskview.TaskViewTaskController;
import dagger.Lazy;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.lang.ref.WeakReference;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public class Bubble implements BubbleViewProvider {
    public String mAppName;
    public BitmapInfo mBadgeBitmap;
    public Executor mBgExecutor;
    public BubbleBarExpandedView mBubbleBarExpandedView;
    public Bitmap mBubbleBitmap;
    public Bubbles.BubbleMetadataFlagListener mBubbleMetadataFlagListener;
    public BubbleTaskView mBubbleTaskView;
    public String mChannelId;
    public PendingIntent mDeleteIntent;
    public int mDesiredHeight;
    public int mDesiredHeightResId;
    public int mDotColor;
    public BubbleExpandedView mExpandedView;
    public int mFlags;
    public FlyoutMessage mFlyoutMessage;
    public String mGroupKey;
    public Icon mIcon;
    public BadgedImageView mIconView;
    public boolean mInflateSynchronously;
    public BubbleViewInfoTask mInflationTask;
    public InstanceId mInstanceId;
    public Intent mIntent;
    public boolean mIsBubble;
    public boolean mIsDismissable;
    public boolean mIsImportantConversation;
    public boolean mIsTextChanged;
    public String mKey;
    public long mLastAccessed;
    public long mLastUpdated;
    public LocusId mLocusId;
    public Executor mMainExecutor;
    public String mMetadataShortcutId;
    public int mNotificationId;
    public String mPackageName;
    public PendingIntent mPendingIntent;
    public boolean mPendingIntentActive;
    public final Bubble$$ExternalSyntheticLambda0 mPendingIntentCancelListener;
    public boolean mPendingIntentCanceled;
    public BubbleTransitions.BubbleTransition mPreparingTransition;
    public BitmapInfo mRawBadgeBitmap;
    public ShortcutInfo mShortcutInfo;
    public boolean mShouldSuppressNotificationDot;
    public boolean mShouldSuppressNotificationList;
    public boolean mShouldSuppressPeek;
    public boolean mSuppressFlyout;
    public int mTaskId;
    public String mTitle;
    public UserHandle mUser;
    public boolean mShowBubbleUpdateDot = true;
    public int mAppUid = -1;
    public BubbleType mType = BubbleType.TYPE_CHAT;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class BubbleType {
        public static final /* synthetic */ BubbleType[] $VALUES;
        public static final BubbleType TYPE_APP;
        public static final BubbleType TYPE_CHAT;
        public static final BubbleType TYPE_NOTE;
        public static final BubbleType TYPE_SHORTCUT;

        static {
            BubbleType bubbleType = new BubbleType("TYPE_CHAT", 0);
            TYPE_CHAT = bubbleType;
            BubbleType bubbleType2 = new BubbleType("TYPE_NOTE", 1);
            TYPE_NOTE = bubbleType2;
            BubbleType bubbleType3 = new BubbleType("TYPE_SHORTCUT", 2);
            TYPE_SHORTCUT = bubbleType3;
            BubbleType bubbleType4 = new BubbleType("TYPE_APP", 3);
            TYPE_APP = bubbleType4;
            $VALUES = new BubbleType[]{bubbleType, bubbleType2, bubbleType3, bubbleType4};
        }

        public static BubbleType valueOf(String str) {
            return (BubbleType) Enum.valueOf(BubbleType.class, str);
        }

        public static BubbleType[] values() {
            return (BubbleType[]) $VALUES.clone();
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class FlyoutMessage {
        public boolean isGroupChat;
        public CharSequence message;
        public Drawable senderAvatar;
        public Icon senderIcon;
        public CharSequence senderName;
    }

    public Bubble(BubbleEntry bubbleEntry, Bubbles.BubbleMetadataFlagListener bubbleMetadataFlagListener, Bubbles.PendingIntentCanceledListener pendingIntentCanceledListener, Executor executor, Executor executor2) {
        this.mKey = bubbleEntry.mSbn.getKey();
        this.mGroupKey = bubbleEntry.mSbn.getGroupKey();
        this.mLocusId = bubbleEntry.mSbn.getNotification().getLocusId();
        this.mBubbleMetadataFlagListener = bubbleMetadataFlagListener;
        Bubble$$ExternalSyntheticLambda0 bubble$$ExternalSyntheticLambda0 = new Bubble$$ExternalSyntheticLambda0();
        bubble$$ExternalSyntheticLambda0.f$0 = this;
        bubble$$ExternalSyntheticLambda0.f$1 = executor;
        bubble$$ExternalSyntheticLambda0.f$2 = pendingIntentCanceledListener;
        VarHandle.storeStoreFence();
        this.mPendingIntentCancelListener = bubble$$ExternalSyntheticLambda0;
        this.mMainExecutor = executor;
        this.mBgExecutor = executor2;
        this.mTaskId = -1;
        setEntry(bubbleEntry);
    }

    public static String getNoteBubbleKeyForApp(String str, UserHandle userHandle) {
        Objects.requireNonNull(str);
        Objects.requireNonNull(userHandle);
        return "key_note_bubble:" + userHandle.getIdentifier() + ":" + str;
    }

    public final void cleanupExpandedView(boolean z) {
        BubbleExpandedView bubbleExpandedView = this.mExpandedView;
        if (bubbleExpandedView != null) {
            TaskView taskView = bubbleExpandedView.mTaskView;
            if (taskView != null) {
                taskView.setVisibility(8);
            }
            this.mExpandedView = null;
        }
        BubbleBarExpandedView bubbleBarExpandedView = this.mBubbleBarExpandedView;
        if (bubbleBarExpandedView != null) {
            bubbleBarExpandedView.mMenuViewController.hideMenu(false);
            this.mBubbleBarExpandedView = null;
        }
        if (z) {
            BubbleTaskView bubbleTaskView = this.mBubbleTaskView;
            if (bubbleTaskView != null) {
                TaskView taskView2 = bubbleTaskView.taskView;
                if (BubbleUtils.isBubbleToSplit(taskView2.mTaskViewTaskController.mTaskInfo, bubbleTaskView.splitScreenController)) {
                    taskView2.mTaskViewController.unregisterTaskView(taskView2.mTaskViewTaskController);
                } else {
                    taskView2.mTaskViewController.removeTaskView(taskView2.mTaskViewTaskController, null);
                }
                this.mBubbleTaskView = null;
            }
            this.mTaskId = -1;
        }
        PendingIntent pendingIntent = this.mPendingIntent;
        if (pendingIntent != null) {
            pendingIntent.unregisterCancelListener(this.mPendingIntentCancelListener);
        }
        this.mPendingIntentActive = false;
    }

    public final void cleanupViews(boolean z) {
        BubbleLog.d$default(4, "Bubble.cleanupViews() key=%s cleanupTaskView=%b", new Object[]{this.mKey, Boolean.valueOf(z)});
        cleanupExpandedView(z);
        this.mIconView = null;
    }

    public final void dump(PrintWriter printWriter) {
        printWriter.print("key: ");
        printWriter.println(this.mKey);
        printWriter.print("  showInShade:   ");
        printWriter.println(showInShade());
        printWriter.print("  showDot:       ");
        printWriter.println(showDot());
        printWriter.print("  showFlyout:    ");
        printWriter.println(showFlyout());
        printWriter.print("  lastActivity:  ");
        printWriter.println(getLastActivity());
        printWriter.print("  desiredHeight: ");
        int i = this.mDesiredHeightResId;
        printWriter.println(i != 0 ? String.valueOf(i) : String.valueOf(this.mDesiredHeight));
        printWriter.print("  suppressNotif: ");
        printWriter.println(isEnabled(2));
        printWriter.print("  autoExpand:    ");
        printWriter.println(isEnabled(1));
        printWriter.print("  isDismissable: ");
        printWriter.println(this.mIsDismissable);
        StringBuilder sbM = KeyguardUpdateMonitor$$ExternalSyntheticOutline0.m(KeyguardUpdateMonitor$$ExternalSyntheticOutline0.m(new StringBuilder("  bubbleMetadataFlagListener null?: "), this.mBubbleMetadataFlagListener == null, printWriter, "  preparingTransition null?: "), this.mPreparingTransition == null, printWriter, "  isConvertingToBar: ");
        sbM.append(isConvertingToBar());
        printWriter.println(sbM.toString());
        BubbleExpandedView bubbleExpandedView = this.mExpandedView;
        if (bubbleExpandedView != null) {
            printWriter.print("  ");
            printWriter.println("BubbleExpandedView:");
            printWriter.print("  ");
            printWriter.print("  taskId: ");
            printWriter.println(bubbleExpandedView.mTaskId);
            printWriter.print("  ");
            printWriter.print("  stackView: ");
            printWriter.println(bubbleExpandedView.mStackView);
            printWriter.print("  ");
            printWriter.print("  contentVisibility: ");
            printWriter.println(bubbleExpandedView.mIsContentVisible);
            printWriter.print("  ");
            printWriter.print("  isAnimating: ");
            printWriter.println(bubbleExpandedView.mIsAnimating);
            if (bubbleExpandedView.mTaskView != null) {
                printWriter.print("  ");
                printWriter.print("  tv-alpha: ");
                printWriter.println(bubbleExpandedView.mTaskView.getAlpha());
                printWriter.print("  ");
                printWriter.print("  tv-viewVis: ");
                printWriter.println(bubbleExpandedView.mTaskView.getVisibility());
            }
            printWriter.print("  ");
            printWriter.print("  v-alpha: ");
            printWriter.println(bubbleExpandedView.getAlpha());
            printWriter.print("  ");
            printWriter.print("  v-viewVis: ");
            printWriter.println(bubbleExpandedView.getVisibility());
            printWriter.print("  ");
            printWriter.print("  isClipping: ");
            printWriter.println(bubbleExpandedView.mIsClipping);
            printWriter.print("  ");
            printWriter.print("  clipRect: ");
            printWriter.println(new Rect(0, bubbleExpandedView.mTopClip, 0, bubbleExpandedView.mBottomClip));
        }
        BubbleBarExpandedView bubbleBarExpandedView = this.mBubbleBarExpandedView;
        if (bubbleBarExpandedView != null) {
            printWriter.print("  ");
            printWriter.println("BubbleBarExpandedView:");
            printWriter.print("  ");
            printWriter.print("  taskId: ");
            BubbleTaskViewListener bubbleTaskViewListener = bubbleBarExpandedView.mBubbleTaskViewListener;
            printWriter.println(bubbleTaskViewListener != null ? bubbleTaskViewListener.mTaskId : -1);
            printWriter.print("  ");
            printWriter.print("  contentVisibility: ");
            printWriter.println(bubbleBarExpandedView.mIsContentVisible);
            printWriter.print("  ");
            printWriter.print("  isAnimating: ");
            printWriter.println(false);
            printWriter.print("  ");
            printWriter.print("  isDragging: ");
            printWriter.println(false);
            printWriter.print("  ");
            printWriter.print("  isClipping: ");
            printWriter.println(bubbleBarExpandedView.mIsClipping);
            printWriter.print("  ");
            printWriter.print("  bottomClip: ");
            printWriter.println(bubbleBarExpandedView.mBottomClip);
            printWriter.print("  ");
            printWriter.print("  imeTop: ");
            printWriter.println(0);
            if (bubbleBarExpandedView.mTaskView != null) {
                printWriter.print("  ");
                printWriter.print("  tv-alpha: ");
                printWriter.println(bubbleBarExpandedView.mTaskView.getAlpha());
                printWriter.print("  ");
                printWriter.print("  tv-viewVis: ");
                printWriter.println(bubbleBarExpandedView.mTaskView.getVisibility());
                printWriter.print("  ");
                printWriter.print("  is task view moving windows: ");
                printWriter.println(bubbleBarExpandedView.mTaskView.isMovingWindows());
            }
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Bubble) {
            return Objects.equals(this.mKey, ((Bubble) obj).mKey);
        }
        return false;
    }

    @Override // com.android.wm.shell.bubbles.BubbleViewProvider
    public final BitmapInfo getAppBadge() {
        return this.mBadgeBitmap;
    }

    @Override // com.android.wm.shell.bubbles.BubbleViewProvider
    public final Bitmap getBubbleIcon() {
        return this.mBubbleBitmap;
    }

    @Override // com.android.wm.shell.bubbles.BubbleViewProvider
    public final int getDotColor() {
        return this.mDotColor;
    }

    @Override // com.android.wm.shell.bubbles.BubbleViewProvider
    public final BubbleExpandedView getExpandedView() {
        return this.mExpandedView;
    }

    @Override // com.android.wm.shell.bubbles.BubbleViewProvider
    public final BadgedImageView getIconView$1() {
        return this.mIconView;
    }

    @Override // com.android.wm.shell.bubbles.BubbleViewProvider
    public final String getKey() {
        return this.mKey;
    }

    public final long getLastActivity() {
        return Math.max(this.mLastUpdated, this.mLastAccessed);
    }

    public final BubbleTaskView getOrCreateBubbleTaskView(BubbleTaskViewFactory bubbleTaskViewFactory) {
        if (this.mBubbleTaskView == null) {
            BubbleController.AnonymousClass1 anonymousClass1 = (BubbleController.AnonymousClass1) bubbleTaskViewFactory;
            anonymousClass1.getClass();
            Context context = anonymousClass1.val$context;
            ShellTaskOrganizer shellTaskOrganizer = anonymousClass1.val$organizer;
            TaskViewController taskViewController = anonymousClass1.this$0.mTaskViewController;
            TaskView taskView = new TaskView(anonymousClass1.val$context, taskViewController, new TaskViewTaskController(context, shellTaskOrganizer, taskViewController));
            ShellExecutor shellExecutor = anonymousClass1.val$mainExecutor;
            Lazy lazy = anonymousClass1.val$splitScreenController;
            BubbleTaskView bubbleTaskView = new BubbleTaskView();
            bubbleTaskView.taskView = taskView;
            bubbleTaskView.splitScreenController = lazy;
            bubbleTaskView.taskId = -1;
            BubbleTaskView$listener$1 bubbleTaskView$listener$1 = new BubbleTaskView$listener$1();
            bubbleTaskView$listener$1.this$0 = bubbleTaskView;
            VarHandle.storeStoreFence();
            bubbleTaskView.listener = bubbleTaskView$listener$1;
            taskView.setListener(shellExecutor, bubbleTaskView$listener$1);
            VarHandle.storeStoreFence();
            this.mBubbleTaskView = bubbleTaskView;
        }
        return this.mBubbleTaskView;
    }

    public final Intent getSettingsIntent(Context context) {
        Intent intent = new Intent("android.settings.APP_NOTIFICATION_BUBBLE_SETTINGS");
        intent.putExtra("android.provider.extra.APP_PACKAGE", this.mPackageName);
        int i = this.mAppUid;
        if (i == -1) {
            PackageManager packageManagerForUser = BubbleController.getPackageManagerForUser(this.mUser.getIdentifier(), context);
            if (packageManagerForUser == null) {
                i = -1;
            } else {
                try {
                    i = packageManagerForUser.getApplicationInfo(this.mShortcutInfo.getPackage(), 0).uid;
                } catch (PackageManager.NameNotFoundException e) {
                    Log.e("Bubble", "cannot find uid", e);
                    i = -1;
                }
            }
        }
        if (i != -1) {
            intent.putExtra("app_uid", i);
        }
        intent.addFlags(67108864);
        intent.addFlags(268435456);
        return intent;
    }

    @Override // com.android.wm.shell.bubbles.BubbleViewProvider
    public final int getTaskId() {
        BubbleBarExpandedView bubbleBarExpandedView = this.mBubbleBarExpandedView;
        if (bubbleBarExpandedView == null) {
            BubbleExpandedView bubbleExpandedView = this.mExpandedView;
            return bubbleExpandedView != null ? bubbleExpandedView.mTaskId : this.mTaskId;
        }
        BubbleTaskViewListener bubbleTaskViewListener = bubbleBarExpandedView.mBubbleTaskViewListener;
        if (bubbleTaskViewListener != null) {
            return bubbleTaskViewListener.mTaskId;
        }
        return -1;
    }

    public final boolean hasMetadataShortcutId() {
        String str = this.mMetadataShortcutId;
        return (str == null || str.isEmpty()) ? false : true;
    }

    public final int hashCode() {
        return Objects.hash(this.mKey);
    }

    public final void inflate(BubbleViewInfoTask.Callback callback, Context context, BubbleExpandedViewManager bubbleExpandedViewManager, BubbleTaskViewFactory bubbleTaskViewFactory, BubblePositioner bubblePositioner, BubbleStackView bubbleStackView, BubbleIconFactory bubbleIconFactory, BubbleAppInfoProvider bubbleAppInfoProvider, boolean z) {
        BubbleLog.v$default(4, "Bubble.inflate() key=%s", new Object[]{this.mKey});
        BubbleViewInfoTask bubbleViewInfoTask = this.mInflationTask;
        if (bubbleViewInfoTask != null && !bubbleViewInfoTask.mFinished.get()) {
            this.mInflationTask.mCancelled.set(true);
        }
        Executor executor = this.mMainExecutor;
        Executor executor2 = this.mBgExecutor;
        BubbleViewInfoTask bubbleViewInfoTask2 = new BubbleViewInfoTask();
        AtomicBoolean atomicBoolean = new AtomicBoolean();
        bubbleViewInfoTask2.mStarted = atomicBoolean;
        AtomicBoolean atomicBoolean2 = new AtomicBoolean();
        bubbleViewInfoTask2.mCancelled = atomicBoolean2;
        AtomicBoolean atomicBoolean3 = new AtomicBoolean();
        bubbleViewInfoTask2.mFinished = atomicBoolean3;
        bubbleViewInfoTask2.mBubble = this;
        bubbleViewInfoTask2.mContext = new WeakReference(context);
        bubbleViewInfoTask2.mExpandedViewManager = new WeakReference(bubbleExpandedViewManager);
        bubbleViewInfoTask2.mTaskViewFactory = new WeakReference(bubbleTaskViewFactory);
        bubbleViewInfoTask2.mPositioner = new WeakReference(bubblePositioner);
        bubbleViewInfoTask2.mStackView = new WeakReference(bubbleStackView);
        bubbleViewInfoTask2.mLayerView = new WeakReference(null);
        bubbleViewInfoTask2.mIconFactory = bubbleIconFactory;
        bubbleViewInfoTask2.mAppInfoProvider = bubbleAppInfoProvider;
        bubbleViewInfoTask2.mSkipInflation = z;
        bubbleViewInfoTask2.mCallback = callback;
        bubbleViewInfoTask2.mMainExecutor = executor;
        VarHandle.storeStoreFence();
        this.mInflationTask = bubbleViewInfoTask2;
        if (this.mInflateSynchronously) {
            if (atomicBoolean.getAndSet(true)) {
                throw new IllegalStateException("Task already started");
            }
            if (atomicBoolean2.get()) {
                atomicBoolean3.set(true);
                return;
            } else {
                bubbleViewInfoTask2.updateViewInfo(bubbleViewInfoTask2.loadViewInfo());
                atomicBoolean3.set(true);
                return;
            }
        }
        if (atomicBoolean.getAndSet(true)) {
            throw new IllegalStateException("Task already started");
        }
        if (atomicBoolean2.get()) {
            atomicBoolean3.set(true);
            return;
        }
        BubbleViewInfoTask$$ExternalSyntheticLambda0 bubbleViewInfoTask$$ExternalSyntheticLambda0 = new BubbleViewInfoTask$$ExternalSyntheticLambda0();
        bubbleViewInfoTask$$ExternalSyntheticLambda0.f$0 = bubbleViewInfoTask2;
        VarHandle.storeStoreFence();
        executor2.execute(bubbleViewInfoTask$$ExternalSyntheticLambda0);
    }

    public final boolean isApp() {
        return this.mType == BubbleType.TYPE_APP;
    }

    public final boolean isChat() {
        return this.mType == BubbleType.TYPE_CHAT;
    }

    public final boolean isConvertingToBar() {
        BubbleTransitions.BubbleTransition bubbleTransition = this.mPreparingTransition;
        if (bubbleTransition == null) {
            return false;
        }
        bubbleTransition.getClass();
        return bubbleTransition instanceof BubbleTransitions.FloatingToBarConversion;
    }

    public final boolean isEnabled(int i) {
        return (this.mFlags & i) != 0;
    }

    public final boolean isInflated() {
        return ((this.mIconView == null || this.mExpandedView == null) && this.mBubbleBarExpandedView == null) ? false : true;
    }

    public final boolean isShortcut() {
        return this.mType == BubbleType.TYPE_SHORTCUT;
    }

    public final void setEntry(BubbleEntry bubbleEntry) {
        Objects.requireNonNull(bubbleEntry);
        boolean zShowDot = showDot();
        this.mLastUpdated = bubbleEntry.mSbn.getPostTime();
        this.mIsBubble = bubbleEntry.mSbn.getNotification().isBubbleNotification();
        this.mPackageName = bubbleEntry.mSbn.getPackageName();
        this.mUser = bubbleEntry.mSbn.getUser();
        CharSequence charSequence = bubbleEntry.mSbn.getNotification().extras.getCharSequence("android.title");
        this.mTitle = charSequence == null ? null : charSequence.toString();
        this.mChannelId = bubbleEntry.mSbn.getNotification().getChannelId();
        this.mNotificationId = bubbleEntry.mSbn.getId();
        this.mAppUid = bubbleEntry.mSbn.getUid();
        this.mInstanceId = bubbleEntry.mSbn.getInstanceId();
        Notification notification = bubbleEntry.mSbn.getNotification();
        Class notificationStyle = notification.getNotificationStyle();
        FlyoutMessage flyoutMessage = new FlyoutMessage();
        flyoutMessage.isGroupChat = notification.extras.getBoolean("android.isGroupConversation");
        try {
            if (Notification.BigTextStyle.class.equals(notificationStyle)) {
                CharSequence charSequence2 = notification.extras.getCharSequence("android.bigText");
                if (TextUtils.isEmpty(charSequence2)) {
                    charSequence2 = notification.extras.getCharSequence("android.text");
                }
                flyoutMessage.message = charSequence2;
            } else if (Notification.MessagingStyle.class.equals(notificationStyle)) {
                Notification.MessagingStyle.Message messageFindLatestIncomingMessage = Notification.MessagingStyle.findLatestIncomingMessage(Notification.MessagingStyle.Message.getMessagesFromBundleArray((Parcelable[]) notification.extras.get("android.messages")));
                if (messageFindLatestIncomingMessage != null) {
                    flyoutMessage.message = messageFindLatestIncomingMessage.getText();
                    Person senderPerson = messageFindLatestIncomingMessage.getSenderPerson();
                    flyoutMessage.senderName = senderPerson != null ? senderPerson.getName() : null;
                    flyoutMessage.senderAvatar = null;
                    flyoutMessage.senderIcon = senderPerson != null ? senderPerson.getIcon() : null;
                }
            } else if (Notification.InboxStyle.class.equals(notificationStyle)) {
                CharSequence[] charSequenceArray = notification.extras.getCharSequenceArray("android.textLines");
                if (charSequenceArray != null && charSequenceArray.length > 0) {
                    flyoutMessage.message = charSequenceArray[charSequenceArray.length - 1];
                }
            } else if (!Notification.MediaStyle.class.equals(notificationStyle)) {
                flyoutMessage.message = notification.extras.getCharSequence("android.text");
            }
        } catch (ArrayIndexOutOfBoundsException | ClassCastException | NullPointerException e) {
            e.printStackTrace();
        }
        this.mFlyoutMessage = flyoutMessage;
        NotificationListenerService.Ranking ranking = bubbleEntry.mRanking;
        if (ranking != null) {
            this.mShortcutInfo = ranking.getConversationShortcutInfo();
            this.mIsTextChanged = bubbleEntry.mRanking.isTextChanged();
            if (bubbleEntry.mRanking.getChannel() != null) {
                this.mIsImportantConversation = bubbleEntry.mRanking.getChannel().isImportantConversation();
            }
        }
        if (bubbleEntry.getBubbleMetadata() != null) {
            this.mMetadataShortcutId = bubbleEntry.getBubbleMetadata().getShortcutId();
            this.mFlags = bubbleEntry.getBubbleMetadata().getFlags();
            this.mDesiredHeight = bubbleEntry.getBubbleMetadata().getDesiredHeight();
            this.mDesiredHeightResId = bubbleEntry.getBubbleMetadata().getDesiredHeightResId();
            this.mIcon = bubbleEntry.getBubbleMetadata().getIcon();
            boolean z = this.mPendingIntentActive;
            Bubble$$ExternalSyntheticLambda0 bubble$$ExternalSyntheticLambda0 = this.mPendingIntentCancelListener;
            if (!z || this.mPendingIntent == null) {
                PendingIntent pendingIntent = this.mPendingIntent;
                if (pendingIntent != null) {
                    pendingIntent.unregisterCancelListener(bubble$$ExternalSyntheticLambda0);
                }
                PendingIntent intent = bubbleEntry.getBubbleMetadata().getIntent();
                this.mPendingIntent = intent;
                if (intent != null) {
                    intent.registerCancelListener(bubble$$ExternalSyntheticLambda0);
                }
            } else if (bubbleEntry.getBubbleMetadata().getIntent() == null) {
                this.mPendingIntent.unregisterCancelListener(bubble$$ExternalSyntheticLambda0);
                this.mPendingIntentActive = false;
                this.mPendingIntent = null;
            }
            this.mDeleteIntent = bubbleEntry.getBubbleMetadata().getDeleteIntent();
        }
        this.mIsDismissable = bubbleEntry.mIsDismissable;
        this.mShouldSuppressNotificationDot = bubbleEntry.mShouldSuppressNotificationDot;
        this.mShouldSuppressNotificationList = bubbleEntry.mShouldSuppressNotificationList;
        this.mShouldSuppressPeek = bubbleEntry.mShouldSuppressPeek;
        if (zShowDot != showDot()) {
            setShowDot(showDot());
        }
    }

    public void setInflateSynchronously(boolean z) {
        this.mInflateSynchronously = z;
    }

    public final void setPreparingTransition(BubbleTransitions.BubbleTransition bubbleTransition) {
        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_BUBBLES_NOISY_enabled[1]) {
            ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, 6583103223929191484L, 0, String.valueOf(bubbleTransition));
        }
        this.mPreparingTransition = bubbleTransition;
    }

    public void setShouldAutoExpand(boolean z) {
        Bubbles.BubbleMetadataFlagListener bubbleMetadataFlagListener;
        boolean zIsEnabled = isEnabled(1);
        if (z) {
            this.mFlags = 1 | this.mFlags;
        } else {
            this.mFlags &= -2;
        }
        if (zIsEnabled == z || (bubbleMetadataFlagListener = this.mBubbleMetadataFlagListener) == null) {
            return;
        }
        bubbleMetadataFlagListener.onBubbleMetadataFlagChanged(this);
    }

    public final void setShowDot(boolean z) {
        this.mShowBubbleUpdateDot = z;
        BadgedImageView badgedImageView = this.mIconView;
        if (badgedImageView != null) {
            badgedImageView.updateDotVisibility(true);
        }
    }

    public final void setSuppressBubble(boolean z) {
        Bubbles.BubbleMetadataFlagListener bubbleMetadataFlagListener;
        int i = this.mFlags;
        if ((i & 4) == 0) {
            Log.e("Bubble", "calling setSuppressBubble on " + this.mKey + " when bubble not suppressable");
            return;
        }
        boolean z2 = (i & 8) != 0;
        if (z) {
            this.mFlags = i | 8;
        } else {
            this.mFlags = i & (-9);
        }
        if (z2 == z || (bubbleMetadataFlagListener = this.mBubbleMetadataFlagListener) == null) {
            return;
        }
        bubbleMetadataFlagListener.onBubbleMetadataFlagChanged(this);
    }

    public void setSuppressNotification(boolean z) {
        Bubbles.BubbleMetadataFlagListener bubbleMetadataFlagListener;
        boolean zShowInShade = showInShade();
        if (z) {
            this.mFlags |= 2;
        } else {
            this.mFlags &= -3;
        }
        if (showInShade() == zShowInShade || (bubbleMetadataFlagListener = this.mBubbleMetadataFlagListener) == null) {
            return;
        }
        bubbleMetadataFlagListener.onBubbleMetadataFlagChanged(this);
    }

    @Override // com.android.wm.shell.bubbles.BubbleViewProvider
    public final void setTaskViewVisibility() {
        BubbleExpandedView bubbleExpandedView = this.mExpandedView;
        if (bubbleExpandedView != null) {
            bubbleExpandedView.setContentVisibility(false);
        }
    }

    public void setTextChangedForTest(boolean z) {
        this.mIsTextChanged = z;
    }

    @Override // com.android.wm.shell.bubbles.BubbleViewProvider
    public final boolean showDot() {
        return (!this.mShowBubbleUpdateDot || this.mShouldSuppressNotificationDot || isEnabled(2)) ? false : true;
    }

    public boolean showFlyout() {
        return (this.mSuppressFlyout || this.mShouldSuppressPeek || isEnabled(2) || this.mShouldSuppressNotificationList) ? false : true;
    }

    public final boolean showInShade() {
        return (isEnabled(2) && this.mIsDismissable) ? false : true;
    }

    public final String toString() {
        return OpaqueKey$$ExternalSyntheticOutline0.m(new StringBuilder("Bubble{"), this.mKey, '}');
    }
}
