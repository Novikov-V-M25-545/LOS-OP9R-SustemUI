package com.android.systemui.people.widget;

import android.app.Activity;
import android.content.Intent;
import android.content.pm.LauncherApps;
import android.os.Bundle;
import android.os.ServiceManager;
import android.os.UserHandle;
import android.os.UserManager;
import android.text.TextUtils;
import android.util.Log;
import com.android.internal.app.UnlaunchableAppActivity;
import com.android.internal.logging.UiEventLogger;
import com.android.internal.logging.UiEventLoggerImpl;
import com.android.internal.statusbar.IStatusBarService;
import com.android.internal.statusbar.NotificationVisibility;
import com.android.systemui.people.PeopleSpaceUtils;
import com.android.systemui.statusbar.CommandQueue;
import com.android.systemui.statusbar.notification.collection.NotifPipeline;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.notifcollection.CommonNotifCollection;
import com.android.systemui.statusbar.notification.collection.provider.NotificationVisibilityProviderImpl;
import com.android.systemui.statusbar.notification.collection.render.NotificationVisibilityProvider;
import com.android.systemui.wmshell.BubblesManager;
import com.android.wm.shell.bubbles.Bubble;
import com.android.wm.shell.bubbles.BubbleController;
import com.android.wm.shell.bubbles.BubbleController$$ExternalSyntheticLambda18;
import com.android.wm.shell.common.HandlerExecutor;
import com.android.wm.shell.common.ShellExecutor;
import java.lang.invoke.VarHandle;
import java.util.Optional;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public class LaunchConversationActivity extends Activity {
    public static final /* synthetic */ int $r8$clinit = 0;
    public final Executor mBgExecutor;
    public Bubble mBubble;
    public final Optional mBubblesManagerOptional;
    public final CommandQueue mCommandQueue;
    public final CommonNotifCollection mCommonNotifCollection;
    public NotificationEntry mEntryToBubble;
    public IStatusBarService mIStatusBarService;
    public boolean mIsForTesting;
    public final UiEventLogger mUiEventLogger = new UiEventLoggerImpl();
    public final UserManager mUserManager;
    public final NotificationVisibilityProvider mVisibilityProvider;

    /* JADX INFO: renamed from: com.android.systemui.people.widget.LaunchConversationActivity$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements CommandQueue.Callbacks {
        public /* synthetic */ LaunchConversationActivity this$0;

        @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
        public final void appTransitionFinished(int i) {
            LaunchConversationActivity launchConversationActivity = this.this$0;
            if (launchConversationActivity.mBubblesManagerOptional.isPresent()) {
                if (launchConversationActivity.mBubble != null) {
                    BubblesManager bubblesManager = (BubblesManager) launchConversationActivity.mBubblesManagerOptional.get();
                    Bubble bubble = launchConversationActivity.mBubble;
                    BubbleController.BubblesImpl bubblesImpl = (BubbleController.BubblesImpl) bubblesManager.mBubbles;
                    ShellExecutor shellExecutor = bubblesImpl.this$0.mMainExecutor;
                    BubbleController$$ExternalSyntheticLambda18 bubbleController$$ExternalSyntheticLambda18 = new BubbleController$$ExternalSyntheticLambda18(5);
                    bubbleController$$ExternalSyntheticLambda18.f$0 = bubblesImpl;
                    bubbleController$$ExternalSyntheticLambda18.f$1 = bubble;
                    VarHandle.storeStoreFence();
                    ((HandlerExecutor) shellExecutor).execute(bubbleController$$ExternalSyntheticLambda18);
                } else if (launchConversationActivity.mEntryToBubble != null) {
                    ((BubblesManager) launchConversationActivity.mBubblesManagerOptional.get()).expandStackAndSelectBubble(launchConversationActivity.mEntryToBubble);
                }
            }
            launchConversationActivity.mCommandQueue.removeCallback((CommandQueue.Callbacks) this);
        }
    }

    public LaunchConversationActivity(NotificationVisibilityProvider notificationVisibilityProvider, CommonNotifCollection commonNotifCollection, Optional optional, UserManager userManager, CommandQueue commandQueue, Executor executor) {
        this.mVisibilityProvider = notificationVisibilityProvider;
        this.mCommonNotifCollection = commonNotifCollection;
        this.mBubblesManagerOptional = optional;
        this.mUserManager = userManager;
        this.mCommandQueue = commandQueue;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        commandQueue.addCallback((CommandQueue.Callbacks) anonymousClass1);
        this.mBgExecutor = executor;
    }

    public final void clearNotificationIfPresent(UserHandle userHandle, String str, String str2) {
        CommonNotifCollection commonNotifCollection;
        NotificationEntry entry;
        if (TextUtils.isEmpty(str) || this.mIStatusBarService == null || (commonNotifCollection = this.mCommonNotifCollection) == null || (entry = ((NotifPipeline) commonNotifCollection).mNotifCollection.getEntry(str)) == null || entry.mRanking == null) {
            return;
        }
        NotificationVisibility notificationVisibilityObtain = ((NotificationVisibilityProviderImpl) this.mVisibilityProvider).obtain(entry);
        int i = notificationVisibilityObtain.rank;
        Executor executor = this.mBgExecutor;
        LaunchConversationActivity$$ExternalSyntheticLambda0 launchConversationActivity$$ExternalSyntheticLambda0 = new LaunchConversationActivity$$ExternalSyntheticLambda0();
        launchConversationActivity$$ExternalSyntheticLambda0.f$0 = this;
        launchConversationActivity$$ExternalSyntheticLambda0.f$1 = str2;
        launchConversationActivity$$ExternalSyntheticLambda0.f$2 = userHandle;
        launchConversationActivity$$ExternalSyntheticLambda0.f$3 = str;
        launchConversationActivity$$ExternalSyntheticLambda0.f$4 = notificationVisibilityObtain;
        VarHandle.storeStoreFence();
        executor.execute(launchConversationActivity$$ExternalSyntheticLambda0);
    }

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        Bubble bubble;
        if (!this.mIsForTesting) {
            super.onCreate(bundle);
        }
        Intent intent = getIntent();
        String stringExtra = intent.getStringExtra("extra_tile_id");
        String stringExtra2 = intent.getStringExtra("extra_package_name");
        UserHandle userHandle = (UserHandle) intent.getParcelableExtra("extra_user_handle");
        String stringExtra3 = intent.getStringExtra("extra_notification_key");
        if (!TextUtils.isEmpty(stringExtra)) {
            this.mUiEventLogger.log(PeopleSpaceUtils.PeopleSpaceWidgetEvent.PEOPLE_SPACE_WIDGET_CLICKED);
            try {
                if (this.mUserManager.isQuietModeEnabled(userHandle)) {
                    getApplicationContext().startActivity(UnlaunchableAppActivity.createInQuietModeDialogIntent(userHandle.getIdentifier()));
                    finish();
                    return;
                }
                if (this.mBubblesManagerOptional.isPresent()) {
                    BubbleController.BubblesImpl.CachedState cachedState = ((BubbleController.BubblesImpl) ((BubblesManager) this.mBubblesManagerOptional.get()).mBubbles).mCachedState;
                    synchronized (cachedState) {
                        bubble = (Bubble) cachedState.mShortcutIdToBubble.get(stringExtra);
                    }
                    this.mBubble = bubble;
                    NotificationEntry entry = ((NotifPipeline) this.mCommonNotifCollection).mNotifCollection.getEntry(stringExtra3);
                    if (this.mBubble != null || (entry != null && entry.mRanking.canBubble())) {
                        this.mEntryToBubble = entry;
                        finish();
                        return;
                    }
                }
                if (this.mIStatusBarService == null) {
                    this.mIStatusBarService = IStatusBarService.Stub.asInterface(ServiceManager.getService("statusbar"));
                }
                clearNotificationIfPresent(userHandle, stringExtra3, stringExtra2);
                ((LauncherApps) getApplicationContext().getSystemService(LauncherApps.class)).startShortcut(stringExtra2, stringExtra, null, null, userHandle);
            } catch (Exception e) {
                Log.e("PeopleSpaceLaunchConv", "Exception launching shortcut:" + e);
            }
        }
        finish();
    }

    public void setIsForTesting(boolean z, IStatusBarService iStatusBarService) {
        this.mIsForTesting = z;
        this.mIStatusBarService = iStatusBarService;
    }
}
