package com.android.wm.shell.bubbles;

import android.app.ActivityManager;
import android.app.ActivityOptions;
import android.app.NotificationChannel;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.LauncherApps;
import android.content.pm.PackageManager;
import android.content.pm.ShortcutInfo;
import android.content.res.Configuration;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.os.Binder;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.ServiceManager;
import android.os.UserHandle;
import android.os.UserManager;
import android.service.notification.NotificationListenerService;
import android.util.Log;
import android.util.Pair;
import android.util.SparseArray;
import android.view.IWindowManager;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.inputmethod.ImeTracker;
import android.widget.FrameLayout;
import android.window.WindowContainerToken;
import androidx.constraintlayout.motion.widget.MotionLayout$$ExternalSyntheticOutline0;
import com.android.app.viewcapture.data.ViewNode;
import com.android.internal.protolog.ProtoLogImpl_1322769534;
import com.android.internal.statusbar.IStatusBarService;
import com.android.launcher3.icons.BubbleIconFactory;
import com.android.systemui.wmshell.BubblesManager;
import com.android.systemui.wmshell.BubblesManager$5$$ExternalSyntheticLambda0;
import com.android.systemui.wmshell.BubblesManager$5$$ExternalSyntheticLambda1;
import com.android.wm.shell.R;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.bubbles.BubbleLogger;
import com.android.wm.shell.bubbles.BubbleOverflowContainerView;
import com.android.wm.shell.bubbles.BubbleTransitions;
import com.android.wm.shell.bubbles.Bubbles;
import com.android.wm.shell.bubbles.animation.PhysicsAnimationLayout;
import com.android.wm.shell.bubbles.appinfo.PackageManagerBubbleAppInfoProvider;
import com.android.wm.shell.bubbles.bar.BubbleBarExpandedView;
import com.android.wm.shell.bubbles.bar.BubbleBarLayerView;
import com.android.wm.shell.bubbles.fold.BubblesFoldLockSettingsObserverImpl;
import com.android.wm.shell.bubbles.logging.BubbleProtoLog;
import com.android.wm.shell.bubbles.logging.BubbleSessionTrackerImpl;
import com.android.wm.shell.bubbles.util.BubbleUtils;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.common.DisplayImeController;
import com.android.wm.shell.common.DisplayInsetsController;
import com.android.wm.shell.common.ExternalInterfaceBinder;
import com.android.wm.shell.common.FloatingContentCoordinator;
import com.android.wm.shell.common.HandlerExecutor;
import com.android.wm.shell.common.HomeIntentProvider;
import com.android.wm.shell.common.ImeListener;
import com.android.wm.shell.common.RemoteCallable;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.common.SingleInstanceRemoteListener;
import com.android.wm.shell.common.SyncTransactionQueue;
import com.android.wm.shell.common.TaskStackListenerImpl;
import com.android.wm.shell.draganddrop.DragAndDropController;
import com.android.wm.shell.onehanded.OneHandedTransitionCallback;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.shared.bubbles.BubbleBarLocation;
import com.android.wm.shell.shared.bubbles.DeviceConfig;
import com.android.wm.shell.shared.bubbles.logging.BubbleLog;
import com.android.wm.shell.shared.bubbles.logging.EntryPoint;
import com.android.wm.shell.sysui.ConfigurationChangeListener;
import com.android.wm.shell.sysui.ShellCommandHandler;
import com.android.wm.shell.sysui.ShellController;
import com.android.wm.shell.sysui.ShellInit;
import com.android.wm.shell.taskview.TaskView;
import com.android.wm.shell.taskview.TaskViewController;
import com.android.wm.shell.taskview.TaskViewTaskController;
import com.android.wm.shell.taskview.TaskViewTransitions;
import com.android.wm.shell.transition.Transitions;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.Executor;
import kotlinx.coroutines.BuildersKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class BubbleController implements ConfigurationChangeListener, RemoteCallable {
    public boolean mAddedToWindowManager;
    public final PackageManagerBubbleAppInfoProvider mAppInfoProvider;
    public final ShellExecutor mBackgroundExecutor;
    public final IStatusBarService mBarService;
    public IBinder mBarToFloatingTransition;
    public final AnonymousClass6 mBroadcastReceiver;
    public final AnonymousClass8 mBubbleBarViewCallback;
    public final BubbleData mBubbleData;
    public final AnonymousClass8 mBubbleDataListener;
    public BubbleIconFactory mBubbleIconFactory;
    public final BubblePositioner mBubblePositioner;
    public final AnonymousClass8 mBubbleStackViewCallback;
    public final AnonymousClass1 mBubbleTaskViewFactory;
    public final BubbleTransitions mBubbleTransitions;
    public AnonymousClass8 mBubbleViewCallback;
    public final Context mContext;
    public SparseArray mCurrentProfiles;
    public int mCurrentUserId;
    public final BubbleDataRepository mDataRepository;
    public int mDensityDpi;
    public final DisplayController mDisplayController;
    public final DisplayImeController mDisplayImeController;
    public final DisplayInsetsController mDisplayInsetsController;
    public final DragAndDropController mDragAndDropController;
    public BubbleController$$ExternalSyntheticLambda3 mExpandListener;
    public final BubbleExpandedViewManager$Companion$fromBubbleController$1 mExpandedViewManager;
    public final FloatingContentCoordinator mFloatingContentCoordinator;
    public float mFontScale;
    public final BubblesImpl mImpl;
    public boolean mInflateSynchronously;
    public boolean mIsStatusBarShade;
    public final LauncherApps mLauncherApps;
    public boolean mLauncherHasBubbleBar;
    public int mLayoutDirection;
    public Locale mLocale;
    public final BubbleLogger mLogger;
    public final ShellExecutor mMainExecutor;
    public final Handler mMainHandler;
    public BubbleEntry mNotifEntryToExpandOnShadeUnlock;
    public Runnable mOnImeHidden;
    public final Optional mOneHandedOptional;
    public boolean mOverflowDataLoadNeeded;
    public BubbleOverflowContainerView.AnonymousClass1 mOverflowListener;
    public final BubbleResizabilityChecker mResizabilityChecker;
    public final SparseArray mSavedUserBubbleData;
    public final Rect mScreenBounds;
    public final BubbleSessionTrackerImpl mSessionTracker;
    public final ShellCommandHandler mShellCommandHandler;
    public final ShellController mShellController;
    public final AnonymousClass6 mShortcutBroadcastReceiver;
    public boolean mSkipAddingBackBubbleOnMoveToFullScreen;
    public final Lazy mSplitScreenController;
    public BubbleStackView mStackView;
    public BubblesManager.AnonymousClass5 mSysuiProxy;
    public final ShellTaskOrganizer mTaskOrganizer;
    public final TaskStackListenerImpl mTaskStackListener;
    public final TaskViewController mTaskViewController;
    public NotificationListenerService.Ranking mTmpRanking;
    public final Transitions mTransitions;
    public final UserManager mUserManager;
    public WindowInsets mWindowInsets;
    public final WindowManager mWindowManager;
    public WindowManager.LayoutParams mWmLayoutParams;
    public final IWindowManager mWmService;

    /* JADX INFO: renamed from: com.android.wm.shell.bubbles.BubbleController$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements BubbleTaskViewFactory {
        public /* synthetic */ BubbleController this$0;
        public /* synthetic */ Context val$context;
        public /* synthetic */ ShellExecutor val$mainExecutor;
        public /* synthetic */ ShellTaskOrganizer val$organizer;
        public /* synthetic */ Lazy val$splitScreenController;
        public /* synthetic */ SyncTransactionQueue val$syncQueue;
    }

    /* JADX INFO: renamed from: com.android.wm.shell.bubbles.BubbleController$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements OneHandedTransitionCallback {
        public /* synthetic */ BubbleController this$0;

        @Override // com.android.wm.shell.onehanded.OneHandedTransitionCallback
        public final void onStartFinished(Rect rect) {
            ShellExecutor shellExecutor = this.this$0.mMainExecutor;
            BubbleController$2$$ExternalSyntheticLambda0 bubbleController$2$$ExternalSyntheticLambda0 = new BubbleController$2$$ExternalSyntheticLambda0(1);
            bubbleController$2$$ExternalSyntheticLambda0.f$0 = this;
            bubbleController$2$$ExternalSyntheticLambda0.f$1 = rect;
            VarHandle.storeStoreFence();
            ((HandlerExecutor) shellExecutor).execute(bubbleController$2$$ExternalSyntheticLambda0);
        }

        @Override // com.android.wm.shell.onehanded.OneHandedTransitionCallback
        public final void onStopFinished(Rect rect) {
            ShellExecutor shellExecutor = this.this$0.mMainExecutor;
            BubbleController$2$$ExternalSyntheticLambda0 bubbleController$2$$ExternalSyntheticLambda0 = new BubbleController$2$$ExternalSyntheticLambda0(0);
            bubbleController$2$$ExternalSyntheticLambda0.f$0 = this;
            bubbleController$2$$ExternalSyntheticLambda0.f$1 = rect;
            VarHandle.storeStoreFence();
            ((HandlerExecutor) shellExecutor).execute(bubbleController$2$$ExternalSyntheticLambda0);
        }
    }

    /* JADX INFO: renamed from: com.android.wm.shell.bubbles.BubbleController$4, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass4 implements DragAndDropController.DragAndDropListener {
        public /* synthetic */ BubbleController this$0;

        @Override // com.android.wm.shell.draganddrop.DragAndDropController.DragAndDropListener
        public final void onDragStarted() {
            this.this$0.collapseStack();
        }
    }

    /* JADX INFO: renamed from: com.android.wm.shell.bubbles.BubbleController$6, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass6 extends BroadcastReceiver {
        public final /* synthetic */ int $r8$classId;
        public final /* synthetic */ BubbleController this$0;

        public /* synthetic */ AnonymousClass6(BubbleController bubbleController, int i) {
            this.$r8$classId = i;
            this.this$0 = bubbleController;
        }

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            int i = 1;
            switch (this.$r8$classId) {
                case 0:
                    if (this.this$0.mBubbleData.mExpanded) {
                        String action = intent.getAction();
                        String stringExtra = intent.getStringExtra("reason");
                        int i2 = 0;
                        if (!"recentapps".equals(stringExtra) && !"homekey".equals(stringExtra) && !"gestureNav".equals(stringExtra)) {
                            i = 0;
                        }
                        if (("android.intent.action.CLOSE_SYSTEM_DIALOGS".equals(action) && i != 0) || "android.intent.action.SCREEN_OFF".equals(action)) {
                            BubbleViewProvider bubbleViewProvider = this.this$0.mBubbleData.mSelectedBubble;
                            if (!(bubbleViewProvider instanceof Bubble ? ((Bubble) bubbleViewProvider).isConvertingToBar() : false)) {
                                ShellExecutor shellExecutor = this.this$0.mMainExecutor;
                                BubbleController$6$$ExternalSyntheticLambda0 bubbleController$6$$ExternalSyntheticLambda0 = new BubbleController$6$$ExternalSyntheticLambda0(i2);
                                bubbleController$6$$ExternalSyntheticLambda0.f$0 = this;
                                VarHandle.storeStoreFence();
                                ((HandlerExecutor) shellExecutor).executeDelayed(bubbleController$6$$ExternalSyntheticLambda0, 0L);
                            }
                            break;
                        }
                    }
                    break;
                default:
                    BubbleLog.v$default(4, "BubbleController.mShortcutBroadcastReceiver received broadcast to show bubbles with intent action=%s", new Object[]{intent.getAction()});
                    if ("com.android.wm.shell.bubbles.action.SHOW_BUBBLES".equals(intent.getAction())) {
                        ShellExecutor shellExecutor2 = this.this$0.mMainExecutor;
                        BubbleController$6$$ExternalSyntheticLambda0 bubbleController$6$$ExternalSyntheticLambda02 = new BubbleController$6$$ExternalSyntheticLambda0(i);
                        bubbleController$6$$ExternalSyntheticLambda02.f$0 = this;
                        VarHandle.storeStoreFence();
                        ((HandlerExecutor) shellExecutor2).execute(bubbleController$6$$ExternalSyntheticLambda02);
                    }
                    break;
            }
        }
    }

    /* JADX INFO: renamed from: com.android.wm.shell.bubbles.BubbleController$8, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass8 implements Bubbles.BubbleStateListener {
        public /* synthetic */ Object this$0;

        public void expansionChanged(boolean z) {
            BubbleStackView bubbleStackView = ((BubbleController) this.this$0).mStackView;
            if (bubbleStackView != null) {
                bubbleStackView.setExpanded(z, true);
            }
        }

        public void suppressionChanged(Bubble bubble, boolean z) {
            BubbleStackView bubbleStackView = ((BubbleController) this.this$0).mStackView;
            if (bubbleStackView != null) {
                if (z) {
                    bubbleStackView.mBubbleContainer.removeViewAt(bubbleStackView.getBubbleIndex(bubble));
                    bubbleStackView.updateExpandedView();
                    return;
                }
                BadgedImageView badgedImageView = bubble.mIconView;
                if (badgedImageView == null) {
                    return;
                }
                if (badgedImageView.getParent() != null) {
                    Log.e("Bubbles", "Bubble is already added to parent. Can't unsuppress: " + bubble);
                    return;
                }
                int iIndexOf = Collections.unmodifiableList(bubbleStackView.mBubbleData.mBubbles).indexOf(bubble);
                PhysicsAnimationLayout physicsAnimationLayout = bubbleStackView.mBubbleContainer;
                BadgedImageView badgedImageView2 = bubble.mIconView;
                int i = bubbleStackView.mPositioner.mBubbleSize;
                physicsAnimationLayout.addViewInternal(badgedImageView2, iIndexOf, new FrameLayout.LayoutParams(i, i), false);
                bubbleStackView.updateBubbleShadows(bubbleStackView.mIsExpanded);
                bubbleStackView.requestUpdate();
            }
        }

        public void updateVisibility(boolean z) {
            BubbleStackView bubbleStackView = ((BubbleController) this.this$0).mStackView;
            if (bubbleStackView != null) {
                bubbleStackView.setVisibility(z ? 0 : 4);
            }
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    class BubbleTaskViewController implements TaskViewController {
        public TaskViewTransitions mBaseTransitions;
        public /* synthetic */ BubbleController this$0;

        @Override // com.android.wm.shell.taskview.TaskViewController
        public final void registerTaskView(TaskViewTaskController taskViewTaskController) {
            this.mBaseTransitions.registerTaskView(taskViewTaskController);
        }

        @Override // com.android.wm.shell.taskview.TaskViewController
        public final void removeTaskView(TaskViewTaskController taskViewTaskController, WindowContainerToken windowContainerToken) {
            this.mBaseTransitions.removeTaskView(taskViewTaskController, windowContainerToken);
        }

        @Override // com.android.wm.shell.taskview.TaskViewController
        public final void setTaskBounds(TaskViewTaskController taskViewTaskController, Rect rect) {
            this.mBaseTransitions.setTaskBounds(taskViewTaskController, rect);
        }

        @Override // com.android.wm.shell.taskview.TaskViewController
        public final void setTaskViewVisible(TaskViewTaskController taskViewTaskController, boolean z) {
            this.mBaseTransitions.setTaskViewVisible(taskViewTaskController, z);
        }

        @Override // com.android.wm.shell.taskview.TaskViewController
        public final void startActivity(TaskViewTaskController taskViewTaskController, PendingIntent pendingIntent, Intent intent, ActivityOptions activityOptions, Rect rect) {
            this.mBaseTransitions.startActivity(taskViewTaskController, pendingIntent, intent, activityOptions, rect);
        }

        @Override // com.android.wm.shell.taskview.TaskViewController
        public final void startShortcutActivity(TaskViewTaskController taskViewTaskController, ShortcutInfo shortcutInfo, ActivityOptions activityOptions, Rect rect) {
            this.mBaseTransitions.startShortcutActivity(taskViewTaskController, shortcutInfo, activityOptions, rect);
        }

        @Override // com.android.wm.shell.taskview.TaskViewController
        public final void unregisterTaskView(TaskViewTaskController taskViewTaskController) {
            this.mBaseTransitions.unregisterTaskView(taskViewTaskController);
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class BubblesImeListener extends ImeListener implements DisplayImeController.ImePositionProcessor {
        public BubblesImeListener(DisplayController displayController, int i) {
            super(displayController, i);
        }

        @Override // com.android.wm.shell.common.DisplayImeController.ImePositionProcessor
        public final void onImePositionChanged(int i, int i2) {
            BubbleController.this.mContext.getDisplayId();
        }

        @Override // com.android.wm.shell.common.DisplayImeController.ImePositionProcessor
        public final int onImeStartPositioning(int i, int i2, int i3, boolean z, boolean z2) {
            BubbleController bubbleController = BubbleController.this;
            BubblePositioner bubblePositioner = bubbleController.mBubblePositioner;
            if (bubbleController.mContext.getDisplayId() == i) {
                if (z) {
                    bubblePositioner.setImeVisible(i2 - i3, true);
                } else {
                    bubblePositioner.setImeVisible(0, false);
                }
                BubbleStackView bubbleStackView = bubbleController.mStackView;
                if (bubbleStackView != null) {
                    bubbleStackView.setImeVisible(z);
                }
            }
            return 0;
        }

        @Override // com.android.wm.shell.common.ImeListener
        public final void onImeVisibilityChanged(boolean z, int i) {
            Runnable runnable;
            BubbleController bubbleController = BubbleController.this;
            if (this.displayId != bubbleController.mContext.getDisplayId()) {
                return;
            }
            BubbleLog.d$default(4, "BubbleController.BubblesImeListener.onImeVisibilityChanged visible=%brunnable=%s stackView=%s", new Object[]{Boolean.valueOf(z), bubbleController.mOnImeHidden, bubbleController.mStackView});
            BubblePositioner bubblePositioner = bubbleController.mBubblePositioner;
            bubblePositioner.setImeVisible(i + bubblePositioner.mInsets.bottom, z);
            BubbleStackView bubbleStackView = bubbleController.mStackView;
            if (bubbleStackView != null) {
                bubbleStackView.setImeVisible(z);
                if (z || (runnable = bubbleController.mOnImeHidden) == null) {
                    return;
                }
                runnable.run();
                bubbleController.mOnImeHidden = null;
            }
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class BubblesImpl implements Bubbles {
        public CachedState mCachedState;
        public /* synthetic */ BubbleController this$0;

        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public class CachedState {
            public boolean mIsStackExpanded;
            public HashMap mNoteBubbleTaskIds;
            public String mSelectedBubbleKey;
            public HashMap mShortcutIdToBubble;
            public HashSet mSuppressedBubbleKeys;
            public HashMap mSuppressedGroupToNotifKeys;
            public ArrayList mTmpBubbles;
            public /* synthetic */ BubblesImpl this$1;

            public final synchronized void updateBubbleSuppressedState(Bubble bubble) {
                try {
                    if (bubble.showInShade()) {
                        this.mSuppressedBubbleKeys.remove(bubble.mKey);
                    } else {
                        this.mSuppressedBubbleKeys.add(bubble.mKey);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:11:0x0013  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final boolean isBubbleExpanded(java.lang.String r2) {
            /*
                r1 = this;
                com.android.wm.shell.bubbles.BubbleController$BubblesImpl$CachedState r1 = r1.mCachedState
                monitor-enter(r1)
                boolean r0 = r1.mIsStackExpanded     // Catch: java.lang.Throwable -> L11
                if (r0 == 0) goto L13
                java.lang.String r0 = r1.mSelectedBubbleKey     // Catch: java.lang.Throwable -> L11
                boolean r2 = r2.equals(r0)     // Catch: java.lang.Throwable -> L11
                if (r2 == 0) goto L13
                r2 = 1
                goto L14
            L11:
                r2 = move-exception
                goto L16
            L13:
                r2 = 0
            L14:
                monitor-exit(r1)
                return r2
            L16:
                monitor-exit(r1)     // Catch: java.lang.Throwable -> L11
                throw r2
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.bubbles.BubbleController.BubblesImpl.isBubbleExpanded(java.lang.String):boolean");
        }

        /* JADX WARN: Removed duplicated region for block: B:14:0x0024  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final boolean isBubbleNotificationSuppressedFromShade(java.lang.String r2, java.lang.String r3) {
            /*
                r1 = this;
                com.android.wm.shell.bubbles.BubbleController$BubblesImpl$CachedState r1 = r1.mCachedState
                monitor-enter(r1)
                java.util.HashSet r0 = r1.mSuppressedBubbleKeys     // Catch: java.lang.Throwable -> L20
                boolean r0 = r0.contains(r2)     // Catch: java.lang.Throwable -> L20
                if (r0 != 0) goto L24
                java.util.HashMap r0 = r1.mSuppressedGroupToNotifKeys     // Catch: java.lang.Throwable -> L20
                boolean r0 = r0.containsKey(r3)     // Catch: java.lang.Throwable -> L20
                if (r0 == 0) goto L22
                java.util.HashMap r0 = r1.mSuppressedGroupToNotifKeys     // Catch: java.lang.Throwable -> L20
                java.lang.Object r3 = r0.get(r3)     // Catch: java.lang.Throwable -> L20
                boolean r2 = r2.equals(r3)     // Catch: java.lang.Throwable -> L20
                if (r2 == 0) goto L22
                goto L24
            L20:
                r2 = move-exception
                goto L27
            L22:
                r2 = 0
                goto L25
            L24:
                r2 = 1
            L25:
                monitor-exit(r1)
                return r2
            L27:
                monitor-exit(r1)     // Catch: java.lang.Throwable -> L20
                throw r2
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.bubbles.BubbleController.BubblesImpl.isBubbleNotificationSuppressedFromShade(java.lang.String, java.lang.String):boolean");
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class UserBubbleData {
        public final Map mKeyToShownInShadeMap = new HashMap();
    }

    public BubbleController(Context context, ShellInit shellInit, ShellCommandHandler shellCommandHandler, ShellController shellController, BubbleData bubbleData, FloatingContentCoordinator floatingContentCoordinator, BubbleDataRepository bubbleDataRepository, BubbleTransitions bubbleTransitions, IStatusBarService iStatusBarService, WindowManager windowManager, DisplayInsetsController displayInsetsController, DisplayImeController displayImeController, UserManager userManager, LauncherApps launcherApps, BubbleLogger bubbleLogger, TaskStackListenerImpl taskStackListenerImpl, ShellTaskOrganizer shellTaskOrganizer, BubblePositioner bubblePositioner, DisplayController displayController, Optional optional, DragAndDropController dragAndDropController, ShellExecutor shellExecutor, Handler handler, ShellExecutor shellExecutor2, TaskViewTransitions taskViewTransitions, Transitions transitions, SyncTransactionQueue syncTransactionQueue, IWindowManager iWindowManager, BubbleResizabilityChecker bubbleResizabilityChecker, HomeIntentProvider homeIntentProvider, PackageManagerBubbleAppInfoProvider packageManagerBubbleAppInfoProvider, Lazy lazy, Optional optional2, BubblesFoldLockSettingsObserverImpl bubblesFoldLockSettingsObserverImpl, BubbleSessionTrackerImpl bubbleSessionTrackerImpl) {
        BubblesImpl bubblesImpl = new BubblesImpl();
        bubblesImpl.this$0 = this;
        BubblesImpl.CachedState cachedState = new BubblesImpl.CachedState();
        cachedState.this$1 = bubblesImpl;
        cachedState.mSuppressedBubbleKeys = new HashSet();
        cachedState.mSuppressedGroupToNotifKeys = new HashMap();
        cachedState.mShortcutIdToBubble = new HashMap();
        cachedState.mNoteBubbleTaskIds = new HashMap();
        cachedState.mTmpBubbles = new ArrayList();
        VarHandle.storeStoreFence();
        bubblesImpl.mCachedState = cachedState;
        VarHandle.storeStoreFence();
        this.mImpl = bubblesImpl;
        this.mOverflowListener = null;
        this.mOverflowDataLoadNeeded = true;
        int i = 0;
        this.mAddedToWindowManager = false;
        this.mDensityDpi = 0;
        this.mScreenBounds = new Rect();
        this.mFontScale = 0.0f;
        this.mLocale = null;
        this.mLayoutDirection = -1;
        this.mIsStatusBarShade = true;
        this.mBarToFloatingTransition = null;
        this.mSkipAddingBackBubbleOnMoveToFullScreen = false;
        this.mBroadcastReceiver = new AnonymousClass6(this, i);
        this.mShortcutBroadcastReceiver = new AnonymousClass6(this, 1);
        AnonymousClass8 anonymousClass8 = new AnonymousClass8();
        anonymousClass8.this$0 = this;
        VarHandle.storeStoreFence();
        this.mBubbleStackViewCallback = anonymousClass8;
        AnonymousClass8 anonymousClass82 = new AnonymousClass8();
        anonymousClass82.this$0 = this;
        VarHandle.storeStoreFence();
        this.mBubbleBarViewCallback = anonymousClass82;
        AnonymousClass8 anonymousClass83 = new AnonymousClass8();
        anonymousClass83.this$0 = this;
        VarHandle.storeStoreFence();
        this.mBubbleDataListener = anonymousClass83;
        BubbleLog.loggers.add(new BubbleProtoLog());
        this.mContext = context;
        this.mShellCommandHandler = shellCommandHandler;
        this.mShellController = shellController;
        this.mLauncherApps = launcherApps;
        this.mBarService = iStatusBarService == null ? IStatusBarService.Stub.asInterface(ServiceManager.getService("statusbar")) : iStatusBarService;
        this.mWindowManager = windowManager;
        this.mDisplayInsetsController = displayInsetsController;
        this.mDisplayImeController = displayImeController;
        this.mUserManager = userManager;
        this.mFloatingContentCoordinator = floatingContentCoordinator;
        this.mDataRepository = bubbleDataRepository;
        this.mLogger = bubbleLogger;
        this.mMainExecutor = shellExecutor;
        this.mMainHandler = handler;
        this.mBackgroundExecutor = shellExecutor2;
        this.mTaskStackListener = taskStackListenerImpl;
        this.mTaskOrganizer = shellTaskOrganizer;
        this.mCurrentUserId = ActivityManager.getCurrentUser();
        this.mBubblePositioner = bubblePositioner;
        this.mBubbleData = bubbleData;
        this.mSavedUserBubbleData = new SparseArray();
        this.mBubbleIconFactory = new BubbleIconFactory(context, context.getResources().getDimensionPixelSize(R.dimen.bubble_size), context.getResources().getDimensionPixelSize(R.dimen.bubble_badge_size), context.getResources().getColor(R.color.important_conversation), context.getResources().getDimensionPixelSize(android.R.dimen.indeterminate_progress_alpha_19));
        this.mDisplayController = displayController;
        BubbleTaskViewController bubbleTaskViewController = new BubbleTaskViewController();
        bubbleTaskViewController.this$0 = this;
        bubbleTaskViewController.mBaseTransitions = taskViewTransitions;
        VarHandle.storeStoreFence();
        this.mTaskViewController = bubbleTaskViewController;
        this.mTransitions = transitions;
        this.mOneHandedOptional = optional;
        this.mDragAndDropController = dragAndDropController;
        this.mWmService = iWindowManager;
        this.mBubbleTransitions = bubbleTransitions;
        bubbleTransitions.setBubbleController(this);
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        anonymousClass1.val$context = context;
        anonymousClass1.val$organizer = shellTaskOrganizer;
        anonymousClass1.val$syncQueue = syncTransactionQueue;
        anonymousClass1.val$mainExecutor = shellExecutor;
        anonymousClass1.val$splitScreenController = lazy;
        VarHandle.storeStoreFence();
        this.mBubbleTaskViewFactory = anonymousClass1;
        BubbleExpandedViewManager$Companion$fromBubbleController$1 bubbleExpandedViewManager$Companion$fromBubbleController$1 = new BubbleExpandedViewManager$Companion$fromBubbleController$1();
        bubbleExpandedViewManager$Companion$fromBubbleController$1.$controller = this;
        VarHandle.storeStoreFence();
        this.mExpandedViewManager = bubbleExpandedViewManager$Companion$fromBubbleController$1;
        this.mResizabilityChecker = bubbleResizabilityChecker;
        this.mAppInfoProvider = packageManagerBubbleAppInfoProvider;
        this.mSplitScreenController = lazy;
        this.mSessionTracker = bubbleSessionTrackerImpl;
        BubbleController$$ExternalSyntheticLambda0 bubbleController$$ExternalSyntheticLambda0 = new BubbleController$$ExternalSyntheticLambda0(i);
        bubbleController$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        shellInit.addInitCallback(bubbleController$$ExternalSyntheticLambda0, this);
        optional2.isPresent();
    }

    public static PackageManager getPackageManagerForUser(int i, Context context) {
        if (i >= 0) {
            try {
                context = context.createPackageContextAsUser(context.getPackageName(), 4, new UserHandle(i));
            } catch (PackageManager.NameNotFoundException unused) {
            }
        }
        return context.getPackageManager();
    }

    public Bubbles asBubbles() {
        return this.mImpl;
    }

    public final boolean canLaunchInTaskView(Context context, BubbleEntry bubbleEntry) {
        PendingIntent intent = bubbleEntry.getBubbleMetadata() != null ? bubbleEntry.getBubbleMetadata().getIntent() : null;
        if (bubbleEntry.getBubbleMetadata() != null && bubbleEntry.getBubbleMetadata().getShortcutId() != null) {
            return true;
        }
        if (intent == null) {
            Log.w("Bubbles", "Unable to create bubble -- no intent: " + bubbleEntry.mSbn.getKey());
            return false;
        }
        PackageManager packageManagerForUser = getPackageManagerForUser(bubbleEntry.mSbn.getUser().getIdentifier(), context);
        Intent intent2 = intent.getIntent();
        String key = bubbleEntry.mSbn.getKey();
        this.mResizabilityChecker.getClass();
        return BubbleResizabilityChecker.isResizableActivity(intent2, packageManagerForUser, key);
    }

    public final void collapseStack() {
        this.mBubbleData.setExpanded(false);
    }

    public final void ensureBubbleViewsAndWindowCreated() {
        BubbleController bubbleController;
        BubblePositioner bubblePositioner = this.mBubblePositioner;
        bubblePositioner.getClass();
        int i = 2;
        if (this.mStackView == null) {
            BubbleStackViewManager$Companion$fromBubbleController$1 bubbleStackViewManager$Companion$fromBubbleController$1 = new BubbleStackViewManager$Companion$fromBubbleController$1();
            bubbleStackViewManager$Companion$fromBubbleController$1.$controller = this;
            VarHandle.storeStoreFence();
            bubbleController = this;
            BubbleStackView bubbleStackView = new BubbleStackView(this.mContext, bubbleStackViewManager$Companion$fromBubbleController$1, this.mBubblePositioner, this.mBubbleData, this.mFloatingContentCoordinator, bubbleController, this.mMainExecutor, this.mSessionTracker);
            bubbleController.mStackView = bubbleStackView;
            bubbleStackView.onOrientationChanged();
            BubbleController$$ExternalSyntheticLambda3 bubbleController$$ExternalSyntheticLambda3 = bubbleController.mExpandListener;
            if (bubbleController$$ExternalSyntheticLambda3 != null) {
                bubbleController.mStackView.mExpandListener = bubbleController$$ExternalSyntheticLambda3;
            }
            BubbleStackView bubbleStackView2 = bubbleController.mStackView;
            BubblesManager.AnonymousClass5 anonymousClass5 = bubbleController.mSysuiProxy;
            Objects.requireNonNull(anonymousClass5);
            BubbleController$$ExternalSyntheticLambda11 bubbleController$$ExternalSyntheticLambda11 = new BubbleController$$ExternalSyntheticLambda11(i);
            bubbleController$$ExternalSyntheticLambda11.f$0 = anonymousClass5;
            VarHandle.storeStoreFence();
            bubbleStackView2.mUnbubbleConversationCallback = bubbleController$$ExternalSyntheticLambda11;
        } else {
            bubbleController = this;
        }
        if (bubbleController.mAddedToWindowManager || bubbleController.mStackView == null) {
            return;
        }
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(-1, -1, 2038, 16777256, -3);
        bubbleController.mWmLayoutParams = layoutParams;
        layoutParams.setTrustedOverlay();
        bubbleController.mWmLayoutParams.setFitInsetsTypes(0);
        WindowManager.LayoutParams layoutParams2 = bubbleController.mWmLayoutParams;
        layoutParams2.softInputMode = 16;
        layoutParams2.token = new Binder();
        bubbleController.mWmLayoutParams.setTitle("Bubbles!");
        bubbleController.mWmLayoutParams.packageName = bubbleController.mContext.getPackageName();
        WindowManager.LayoutParams layoutParams3 = bubbleController.mWmLayoutParams;
        layoutParams3.layoutInDisplayCutoutMode = 3;
        layoutParams3.privateFlags = 16 | layoutParams3.privateFlags;
        try {
            bubbleController.mAddedToWindowManager = true;
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.CLOSE_SYSTEM_DIALOGS");
            intentFilter.addAction("android.intent.action.SCREEN_OFF");
            bubbleController.mContext.registerReceiver(bubbleController.mBroadcastReceiver, intentFilter, 2);
            BubbleOverflow bubbleOverflow = bubbleController.mBubbleData.mOverflow;
            BubbleExpandedViewManager$Companion$fromBubbleController$1 bubbleExpandedViewManager$Companion$fromBubbleController$1 = bubbleController.mExpandedViewManager;
            BubbleStackView bubbleStackView3 = bubbleController.mStackView;
            BubbleExpandedView bubbleExpandedView = (BubbleExpandedView) bubbleOverflow.inflater.inflate(R.layout.bubble_expanded_view, (ViewGroup) null, false);
            bubbleExpandedView.applyThemeAttrs();
            bubbleOverflow.expandedView = bubbleExpandedView;
            bubbleOverflow.updateResources();
            bubbleExpandedView.initialize(bubbleExpandedViewManager$Companion$fromBubbleController$1, bubbleStackView3, bubblePositioner, true, null);
            if (bubbleController.mStackView.mIsExpanded) {
                BubbleLog.w$default(6, "BubbleController.addToWindowManagerMaybe() - BubbleStackView is already expanded!", null);
            }
            bubbleController.mWindowManager.addView(bubbleController.mStackView, bubbleController.mWmLayoutParams);
            BubbleStackView bubbleStackView4 = bubbleController.mStackView;
            BubbleController$$ExternalSyntheticLambda19 bubbleController$$ExternalSyntheticLambda19 = new BubbleController$$ExternalSyntheticLambda19();
            bubbleController$$ExternalSyntheticLambda19.f$0 = bubbleController;
            VarHandle.storeStoreFence();
            bubbleStackView4.setOnApplyWindowInsetsListener(bubbleController$$ExternalSyntheticLambda19);
        } catch (IllegalStateException e) {
            e.printStackTrace();
        }
    }

    public final void expandStackAndSelectBubble(BubbleEntry bubbleEntry) {
        BubbleLog.d$default(4, "BubbleController.expandStackAndSelectBubble() opening bubble from notification key=%s mIsStatusBarShade=%b", new Object[]{bubbleEntry.mSbn.getKey(), Boolean.valueOf(this.mIsStatusBarShade)});
        if (!this.mIsStatusBarShade) {
            this.mNotifEntryToExpandOnShadeUnlock = bubbleEntry;
            return;
        }
        this.mNotifEntryToExpandOnShadeUnlock = null;
        String key = bubbleEntry.mSbn.getKey();
        BubbleData bubbleData = this.mBubbleData;
        Bubble bubbleInStackWithKey = bubbleData.getBubbleInStackWithKey(key);
        if (bubbleInStackWithKey != null) {
            bubbleData.setSelectedBubbleAndExpandStack(bubbleInStackWithKey);
            return;
        }
        Bubble overflowBubbleWithKey = bubbleData.getOverflowBubbleWithKey(key);
        if (overflowBubbleWithKey != null) {
            promoteBubbleFromOverflow(overflowBubbleWithKey);
        } else if (bubbleEntry.mRanking.canBubble()) {
            bubbleEntry.setFlagBubble(true);
            try {
                this.mBarService.onNotificationBubbleChanged(bubbleEntry.mSbn.getKey(), true, 3);
            } catch (RemoteException unused) {
            }
        }
    }

    public void expandStackAndSelectBubbleFromLauncher(String str, int i) {
        BubblePositioner bubblePositioner = this.mBubblePositioner;
        bubblePositioner.mBubbleBarTopOnScreen = bubblePositioner.mScreenRect.bottom - i;
        boolean zEquals = "Overflow".equals(str);
        BubbleData bubbleData = this.mBubbleData;
        if (zEquals) {
            bubbleData.expandAndSelectBubbleFromLauncher(bubbleData.mOverflow);
            throw null;
        }
        Bubble anyBubbleWithKey = bubbleData.getAnyBubbleWithKey(str);
        if (anyBubbleWithKey == null) {
            MotionLayout$$ExternalSyntheticOutline0.m("launcher attempting to expand a non-existent bubble: ", str, "Bubbles");
            return;
        }
        String str2 = anyBubbleWithKey.mKey;
        if (bubbleData.hasBubbleInStackWithKey(str2)) {
            bubbleData.expandAndSelectBubbleFromLauncher(anyBubbleWithKey);
            throw null;
        }
        if (bubbleData.hasOverflowBubbleWithKey(str2)) {
            return;
        }
        MotionLayout$$ExternalSyntheticOutline0.m("didn't add bubble from launcher: ", str, "Bubbles");
    }

    public BroadcastReceiver getBroadcastReceiver() {
        return this.mBroadcastReceiver;
    }

    public final ArrayList getBubblesInGroup(String str) {
        ArrayList arrayList = new ArrayList();
        if (str != null) {
            for (Bubble bubble : Collections.unmodifiableList(this.mBubbleData.mBubbles)) {
                String str2 = bubble.mGroupKey;
                if (str2 != null && str.equals(str2)) {
                    arrayList.add(bubble);
                }
            }
        }
        return arrayList;
    }

    @Override // com.android.wm.shell.common.RemoteCallable
    public final Context getContext() {
        return this.mContext;
    }

    public int getCurrentViewDisplayId() {
        BubbleStackView bubbleStackView = this.mStackView;
        if (bubbleStackView == null || bubbleStackView.getDisplay() == null) {
            return -1;
        }
        return this.mStackView.getDisplay().getDisplayId();
    }

    public BubblesImpl.CachedState getImplCachedState() {
        return this.mImpl.mCachedState;
    }

    public BubbleBarLayerView getLayerView() {
        return null;
    }

    public BubblePositioner getPositioner() {
        return this.mBubblePositioner;
    }

    @Override // com.android.wm.shell.common.RemoteCallable
    public final ShellExecutor getRemoteCallExecutor() {
        return this.mMainExecutor;
    }

    public BubbleStackView getStackView() {
        return this.mStackView;
    }

    public final boolean hasBubbles() {
        if (this.mStackView == null) {
            return false;
        }
        BubbleData bubbleData = this.mBubbleData;
        return !bubbleData.mBubbles.isEmpty() || bubbleData.isShowingOverflow();
    }

    public final void hideCurrentInputMethod(Runnable runnable) {
        boolean z = this.mIsStatusBarShade;
        BubbleLog.d$default(4, "BubbleController.hideCurrentInputMethod() runnable=%s, deviceLocked=%b", new Object[]{runnable, Boolean.valueOf(!z)});
        this.mOnImeHidden = runnable;
        this.mBubblePositioner.setImeVisible(0, false);
        int displayId = this.mWindowManager.getDefaultDisplay().getDisplayId();
        if (z) {
            try {
                this.mBarService.hideCurrentInputMethodForBubbles(displayId);
                return;
            } catch (RemoteException e) {
                Log.e("Bubbles", "Failed to hide IME", e);
                return;
            }
        }
        DisplayImeController.PerDisplay perDisplay = (DisplayImeController.PerDisplay) this.mDisplayImeController.mImePerDisplay.get(displayId);
        if (perDisplay.getImeSourceControl() != null) {
            perDisplay.setImeInputTargetRequestedVisibility(false, ImeTracker.forLogging().onStart(2, 8, 60, false));
        }
    }

    public void inflateAndAdd(Bubble bubble, boolean z, boolean z2) {
        inflateAndAdd(bubble, z, z2, null);
    }

    public boolean isBubbleNotificationSuppressedFromShade(String str, String str2) {
        BubbleData bubbleData = this.mBubbleData;
        return (str.equals((String) bubbleData.mSuppressedGroupKeys.get(str2)) && bubbleData.isSummarySuppressed(str2)) || (bubbleData.hasAnyBubbleWithKey(str) && !bubbleData.getAnyBubbleWithKey(str).showInShade());
    }

    public final boolean isSummaryOfBubbles(BubbleEntry bubbleEntry) {
        String groupKey = bubbleEntry.mSbn.getGroupKey();
        ArrayList bubblesInGroup = getBubblesInGroup(groupKey);
        BubbleData bubbleData = this.mBubbleData;
        return ((bubbleData.isSummarySuppressed(groupKey) && ((String) bubbleData.mSuppressedGroupKeys.get(groupKey)).equals(bubbleEntry.mSbn.getKey())) || bubbleEntry.mSbn.getNotification().isGroupSummary()) && !bubblesInGroup.isEmpty();
    }

    public final void loadOverflowBubblesFromDisk() {
        if (this.mOverflowDataLoadNeeded) {
            this.mOverflowDataLoadNeeded = false;
            List list = this.mUserManager.getAliveUsers().stream().map(new BubbleController$$ExternalSyntheticLambda21(0)).toList();
            int i = this.mCurrentUserId;
            BubbleController$$ExternalSyntheticLambda22 bubbleController$$ExternalSyntheticLambda22 = new BubbleController$$ExternalSyntheticLambda22();
            bubbleController$$ExternalSyntheticLambda22.f$0 = this;
            VarHandle.storeStoreFence();
            BubbleDataRepository bubbleDataRepository = this.mDataRepository;
            BuildersKt.launch$default(bubbleDataRepository.coroutineScope, null, null, new BubbleDataRepository$loadBubbles$1(bubbleDataRepository, list, i, bubbleController$$ExternalSyntheticLambda22, null), 3);
        }
    }

    public void onBubbleMetadataFlagChanged(Bubble bubble) {
        BubbleLog.d$default(4, "BubbleController.onBubbleMetadataFlagChanged() key=%s flags=%d", new Object[]{bubble.mKey, Integer.valueOf(bubble.mFlags)});
        try {
            this.mBarService.onBubbleMetadataFlagChanged(bubble.mKey, bubble.mFlags);
        } catch (RemoteException unused) {
        }
        this.mImpl.mCachedState.updateBubbleSuppressedState(bubble);
    }

    @Override // com.android.wm.shell.sysui.ConfigurationChangeListener
    public final void onConfigurationChanged(Configuration configuration) {
        BubbleOverflow bubbleOverflow;
        BubbleExpandedView bubbleExpandedView;
        BubbleOverflow bubbleOverflow2;
        BubbleExpandedView bubbleExpandedView2;
        DeviceConfig deviceConfigCreate = DeviceConfig.Companion.create(this.mContext, this.mWindowManager);
        BubblePositioner bubblePositioner = this.mBubblePositioner;
        if (bubblePositioner != null) {
            bubblePositioner.update(deviceConfigCreate);
        }
        if (this.mStackView != null) {
            if (configuration.densityDpi != this.mDensityDpi || !configuration.windowConfiguration.getBounds().equals(this.mScreenBounds)) {
                this.mDensityDpi = configuration.densityDpi;
                this.mScreenBounds.set(configuration.windowConfiguration.getBounds());
                BubbleData bubbleData = this.mBubbleData;
                bubbleData.mMaxBubbles = bubbleData.mPositioner.mMaxBubbles;
                if (bubbleData.mExpanded) {
                    bubbleData.mNeedsTrimming = true;
                } else {
                    bubbleData.trim();
                    bubbleData.dispatchPendingChanges();
                }
                Context context = this.mContext;
                this.mBubbleIconFactory = new BubbleIconFactory(context, context.getResources().getDimensionPixelSize(R.dimen.bubble_size), this.mContext.getResources().getDimensionPixelSize(R.dimen.bubble_badge_size), this.mContext.getResources().getColor(R.color.important_conversation), this.mContext.getResources().getDimensionPixelSize(android.R.dimen.indeterminate_progress_alpha_19));
                this.mStackView.onDisplaySizeChanged();
            }
            float f = configuration.fontScale;
            if (f != this.mFontScale) {
                this.mFontScale = f;
                BubbleStackView bubbleStackView = this.mStackView;
                bubbleStackView.setUpManageMenu();
                bubbleStackView.mFlyout.updateFontSize();
                Iterator it = Collections.unmodifiableList(bubbleStackView.mBubbleData.mBubbles).iterator();
                while (it.hasNext()) {
                    BubbleExpandedView bubbleExpandedView3 = ((Bubble) it.next()).mExpandedView;
                    if (bubbleExpandedView3 != null) {
                        bubbleExpandedView3.updateFontSize();
                    }
                }
                if (bubbleStackView.mShowingOverflow && (bubbleOverflow2 = bubbleStackView.mBubbleOverflow) != null && (bubbleExpandedView2 = bubbleOverflow2.expandedView) != null) {
                    bubbleExpandedView2.updateFontSize();
                }
            }
            if (configuration.getLayoutDirection() != this.mLayoutDirection) {
                int layoutDirection = configuration.getLayoutDirection();
                this.mLayoutDirection = layoutDirection;
                BubbleStackView bubbleStackView2 = this.mStackView;
                bubbleStackView2.mManageMenu.setLayoutDirection(layoutDirection);
                bubbleStackView2.mFlyout.setLayoutDirection(layoutDirection);
                StackEducationView stackEducationView = bubbleStackView2.mStackEduView;
                if (stackEducationView != null) {
                    stackEducationView.setLayoutDirection(layoutDirection);
                }
                ManageEducationView manageEducationView = bubbleStackView2.mManageEduView;
                if (manageEducationView != null) {
                    manageEducationView.setLayoutDirection(layoutDirection);
                }
                List listUnmodifiableList = Collections.unmodifiableList(bubbleStackView2.mBubbleData.mBubbles);
                if (!listUnmodifiableList.isEmpty()) {
                    BubbleStackView$$ExternalSyntheticLambda2 bubbleStackView$$ExternalSyntheticLambda2 = new BubbleStackView$$ExternalSyntheticLambda2();
                    bubbleStackView$$ExternalSyntheticLambda2.f$0 = layoutDirection;
                    VarHandle.storeStoreFence();
                    listUnmodifiableList.forEach(bubbleStackView$$ExternalSyntheticLambda2);
                }
            }
            Locale locale = configuration.locale;
            if (locale == null || locale.equals(this.mLocale)) {
                return;
            }
            this.mLocale = locale;
            BubbleStackView bubbleStackView3 = this.mStackView;
            if (!bubbleStackView3.mShowingOverflow || (bubbleOverflow = bubbleStackView3.mBubbleOverflow) == null || (bubbleExpandedView = bubbleOverflow.expandedView) == null) {
                return;
            }
            bubbleExpandedView.updateLocale();
        }
    }

    public void onEntryUpdated(BubbleEntry bubbleEntry, boolean z, boolean z2) {
        if (z2) {
            boolean z3 = z && canLaunchInTaskView(this.mContext, bubbleEntry);
            BubbleData bubbleData = this.mBubbleData;
            if (!z3 && bubbleData.hasAnyBubbleWithKey(bubbleEntry.mSbn.getKey())) {
                removeBubble(7, bubbleEntry.mSbn.getKey());
            } else if (z3 && bubbleEntry.isBubble()) {
                if (!bubbleData.hasAnyBubbleWithKey(bubbleEntry.mSbn.getKey())) {
                    this.mLogger.logEntryPoint(EntryPoint.NOTIFICATION_BUBBLE_BUTTON, bubbleEntry.mSbn.getPackageName());
                }
                updateBubble(bubbleEntry);
            }
        }
    }

    public void onNotificationChannelModified(String str, UserHandle userHandle, NotificationChannel notificationChannel, int i) {
        BubbleData bubbleData = this.mBubbleData;
        ArrayList arrayList = new ArrayList(bubbleData.getOverflowBubbles());
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            Bubble bubble = (Bubble) arrayList.get(i2);
            ShortcutInfo shortcutInfo = bubble.mShortcutInfo;
            if (Objects.equals(shortcutInfo != null ? shortcutInfo.getId() : bubble.mMetadataShortcutId, notificationChannel.getConversationId()) && bubble.mPackageName.equals(str) && bubble.mUser.getIdentifier() == userHandle.getIdentifier() && (!notificationChannel.canBubble() || notificationChannel.isDeleted())) {
                bubbleData.dismissBubbleWithKey(7, bubble.mKey);
            }
        }
    }

    public void onRankingUpdated(NotificationListenerService.RankingMap rankingMap, HashMap map) {
        int identifier;
        SparseArray sparseArray;
        if (this.mTmpRanking == null) {
            this.mTmpRanking = new NotificationListenerService.Ranking();
        }
        for (String str : rankingMap.getOrderedKeys()) {
            Pair pair = (Pair) map.get(str);
            BubbleEntry bubbleEntry = (BubbleEntry) pair.first;
            boolean zBooleanValue = ((Boolean) pair.second).booleanValue();
            if (bubbleEntry != null && (identifier = bubbleEntry.mSbn.getUser().getIdentifier()) != -1 && ((sparseArray = this.mCurrentProfiles) == null || sparseArray.get(identifier) == null)) {
                return;
            }
            if (bubbleEntry != null && (bubbleEntry.mShouldSuppressNotificationList || bubbleEntry.mRanking.isSuspended())) {
                zBooleanValue = false;
            }
            rankingMap.getRanking(str, this.mTmpRanking);
            BubbleData bubbleData = this.mBubbleData;
            boolean zHasAnyBubbleWithKey = bubbleData.hasAnyBubbleWithKey(str);
            bubbleData.hasBubbleInStackWithKey(str);
            if (zHasAnyBubbleWithKey && !this.mTmpRanking.canBubble()) {
                bubbleData.dismissBubbleWithKey(4, str);
            } else if (zHasAnyBubbleWithKey && !zBooleanValue) {
                bubbleData.dismissBubbleWithKey(14, str);
            } else if (bubbleEntry != null && this.mTmpRanking.isBubble() && !zHasAnyBubbleWithKey) {
                bubbleEntry.setFlagBubble(true);
                onEntryUpdated(bubbleEntry, zBooleanValue, true);
            }
        }
    }

    public void onStatusBarStateChanged(boolean z) {
        boolean z2 = this.mIsStatusBarShade != z;
        Boolean boolValueOf = Boolean.valueOf(z);
        Boolean boolValueOf2 = Boolean.valueOf(z2);
        BubbleEntry bubbleEntry = this.mNotifEntryToExpandOnShadeUnlock;
        BubbleLog.d$default(4, "BubbleController.onStatusBarStateChanged() isShade=%b didChange=%b mNotifEntryToExpandOnShadeUnlock=%s", new Object[]{boolValueOf, boolValueOf2, bubbleEntry != null ? bubbleEntry.mSbn.getKey() : "null"});
        this.mIsStatusBarShade = z;
        if (!z && z2) {
            if (!this.mBubbleData.mExpanded) {
                Runnable runnable = this.mOnImeHidden;
                if (runnable != null) {
                    hideCurrentInputMethod(runnable);
                }
            } else if (this.mBubblePositioner.mImeVisible) {
                BubbleController$$ExternalSyntheticLambda0 bubbleController$$ExternalSyntheticLambda0 = new BubbleController$$ExternalSyntheticLambda0(2);
                bubbleController$$ExternalSyntheticLambda0.f$0 = this;
                VarHandle.storeStoreFence();
                hideCurrentInputMethod(bubbleController$$ExternalSyntheticLambda0);
            } else {
                collapseStack();
            }
        }
        BubbleEntry bubbleEntry2 = this.mNotifEntryToExpandOnShadeUnlock;
        if (bubbleEntry2 != null) {
            expandStackAndSelectBubble(bubbleEntry2);
        }
        updateBubbleViews();
    }

    @Override // com.android.wm.shell.sysui.ConfigurationChangeListener
    public final void onThemeChanged() {
        BubbleStackView bubbleStackView = this.mStackView;
        if (bubbleStackView != null) {
            bubbleStackView.setUpFlyout();
            bubbleStackView.setUpManageMenu();
            bubbleStackView.setUpDismissView();
            bubbleStackView.updateOverflow();
            bubbleStackView.updateUserEdu();
            List listUnmodifiableList = Collections.unmodifiableList(bubbleStackView.mBubbleData.mBubbles);
            if (!listUnmodifiableList.isEmpty()) {
                listUnmodifiableList.forEach(new BubbleStackView$$ExternalSyntheticLambda36());
            }
            bubbleStackView.mScrim.setBackgroundDrawable(new ColorDrawable(bubbleStackView.getResources().getColor(android.R.color.system_neutral1_1000)));
            bubbleStackView.mManageMenuScrim.setBackgroundDrawable(new ColorDrawable(bubbleStackView.getResources().getColor(android.R.color.system_neutral1_1000)));
            if (bubbleStackView.mShowingManage) {
                BubbleStackView$$ExternalSyntheticLambda0 bubbleStackView$$ExternalSyntheticLambda0 = new BubbleStackView$$ExternalSyntheticLambda0(5);
                bubbleStackView$$ExternalSyntheticLambda0.f$0 = bubbleStackView;
                VarHandle.storeStoreFence();
                bubbleStackView.post(bubbleStackView$$ExternalSyntheticLambda0);
            }
        }
        Context context = this.mContext;
        this.mBubbleIconFactory = new BubbleIconFactory(context, context.getResources().getDimensionPixelSize(R.dimen.bubble_size), this.mContext.getResources().getDimensionPixelSize(R.dimen.bubble_badge_size), this.mContext.getResources().getColor(R.color.important_conversation), this.mContext.getResources().getDimensionPixelSize(android.R.dimen.indeterminate_progress_alpha_19));
        BubbleData bubbleData = this.mBubbleData;
        Iterator it = Collections.unmodifiableList(bubbleData.mBubbles).iterator();
        while (it.hasNext()) {
            ((Bubble) it.next()).inflate(null, this.mContext, this.mExpandedViewManager, this.mBubbleTaskViewFactory, this.mBubblePositioner, this.mStackView, this.mBubbleIconFactory, this.mAppInfoProvider, false);
        }
        Iterator it2 = bubbleData.getOverflowBubbles().iterator();
        while (it2.hasNext()) {
            ((Bubble) it2.next()).inflate(null, this.mContext, this.mExpandedViewManager, this.mBubbleTaskViewFactory, this.mBubblePositioner, this.mStackView, this.mBubbleIconFactory, this.mAppInfoProvider, true);
        }
    }

    public void onUserChanged(int i) {
        int i2;
        BubbleLog.d$default(4, "BubbleController.onUserChanged() currentUser=%d newUser=%d", new Object[]{Integer.valueOf(this.mCurrentUserId), Integer.valueOf(i)});
        int i3 = this.mCurrentUserId;
        this.mSavedUserBubbleData.remove(i3);
        UserBubbleData userBubbleData = new UserBubbleData();
        BubbleData bubbleData = this.mBubbleData;
        for (Bubble bubble : Collections.unmodifiableList(bubbleData.mBubbles)) {
            userBubbleData.mKeyToShownInShadeMap.put(bubble.mKey, Boolean.valueOf(bubble.showInShade()));
        }
        this.mSavedUserBubbleData.put(i3, userBubbleData);
        this.mCurrentUserId = i;
        bubbleData.dismissAll(8);
        while (true) {
            i2 = 0;
            if (bubbleData.mOverflowBubbles.isEmpty()) {
                break;
            } else {
                bubbleData.doRemove(8, ((Bubble) ((ArrayList) bubbleData.mOverflowBubbles).get(0)).mKey);
            }
        }
        bubbleData.dispatchPendingChanges();
        this.mOverflowDataLoadNeeded = true;
        UserBubbleData userBubbleData2 = (UserBubbleData) this.mSavedUserBubbleData.get(i);
        if (userBubbleData2 != null) {
            BubblesManager.AnonymousClass5 anonymousClass5 = this.mSysuiProxy;
            Set setKeySet = userBubbleData2.mKeyToShownInShadeMap.keySet();
            BubbleController$$ExternalSyntheticLambda6 bubbleController$$ExternalSyntheticLambda6 = new BubbleController$$ExternalSyntheticLambda6(i2);
            bubbleController$$ExternalSyntheticLambda6.f$0 = this;
            bubbleController$$ExternalSyntheticLambda6.f$1 = userBubbleData2;
            VarHandle.storeStoreFence();
            Executor executor = anonymousClass5.val$sysuiMainExecutor;
            BubblesManager$5$$ExternalSyntheticLambda0 bubblesManager$5$$ExternalSyntheticLambda0 = new BubblesManager$5$$ExternalSyntheticLambda0(i2);
            bubblesManager$5$$ExternalSyntheticLambda0.f$0 = anonymousClass5;
            bubblesManager$5$$ExternalSyntheticLambda0.f$1 = setKeySet;
            bubblesManager$5$$ExternalSyntheticLambda0.f$2 = bubbleController$$ExternalSyntheticLambda6;
            VarHandle.storeStoreFence();
            executor.execute(bubblesManager$5$$ExternalSyntheticLambda0);
            this.mSavedUserBubbleData.remove(i);
        }
        bubbleData.mCurrentUserId = i;
    }

    public final void promoteBubbleFromOverflow(Bubble bubble) {
        this.mLogger.log(bubble, BubbleLogger.Event.BUBBLE_OVERFLOW_REMOVE_BACK_TO_STACK);
        BubbleLog.d$default(4, "BubbleController.promoteBubbleFromOverflow() key=%s", new Object[]{bubble.mKey});
        bubble.setInflateSynchronously(this.mInflateSynchronously);
        bubble.setShouldAutoExpand(true);
        bubble.mLastAccessed = System.currentTimeMillis();
        bubble.setSuppressNotification(true);
        bubble.setShowDot(false);
        setIsBubble(bubble, true);
    }

    public void removeAllBubbles(int i) {
        this.mBubbleData.dismissAll(i);
        if (i == 1) {
            this.mLogger.mUiEventLogger.log(BubbleLogger.Event.BUBBLE_BAR_DISMISSED_DRAG_BAR);
        }
    }

    public final void removeBubble(int i, String str) {
        BubbleData bubbleData = this.mBubbleData;
        if (bubbleData.hasAnyBubbleWithKey(str)) {
            bubbleData.dismissBubbleWithKey(i, str);
        }
    }

    public final void removeFromWindowManagerMaybe() {
        TaskView taskView;
        BubbleData bubbleData = this.mBubbleData;
        if (this.mAddedToWindowManager) {
            this.mAddedToWindowManager = false;
            BubbleController$$ExternalSyntheticLambda0 bubbleController$$ExternalSyntheticLambda0 = new BubbleController$$ExternalSyntheticLambda0(1);
            bubbleController$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            ((HandlerExecutor) this.mBackgroundExecutor).execute(bubbleController$$ExternalSyntheticLambda0);
            try {
                if (this.mOnImeHidden != null) {
                    Log.w("Bubbles", "removing bubbles from window manager with non-null onImeHidden");
                }
                this.mOnImeHidden = null;
                BubbleStackView bubbleStackView = this.mStackView;
                if (bubbleStackView != null) {
                    if (bubbleStackView.mIsExpanded) {
                        BubbleLog.w$default(6, "BubbleController.removeFromWindowManagerMaybe() - BubbleStackView is expanded while being removed!", null);
                    }
                    this.mWindowManager.removeView(this.mStackView);
                    BubbleOverflow bubbleOverflow = bubbleData.mOverflow;
                    BubbleExpandedView bubbleExpandedView = bubbleOverflow.expandedView;
                    if (bubbleExpandedView != null && (taskView = bubbleExpandedView.mTaskView) != null) {
                        taskView.setVisibility(8);
                    }
                    bubbleOverflow.expandedView = null;
                    BubbleBarExpandedView bubbleBarExpandedView = bubbleOverflow.bubbleBarExpandedView;
                    if (bubbleBarExpandedView != null) {
                        bubbleBarExpandedView.mMenuViewController.hideMenu(false);
                    }
                    bubbleOverflow.bubbleBarExpandedView = null;
                }
            } catch (IllegalArgumentException e) {
                e.printStackTrace();
            }
        }
    }

    public void setExpandListener(Bubbles.BubbleExpandListener bubbleExpandListener) {
        BubbleController$$ExternalSyntheticLambda3 bubbleController$$ExternalSyntheticLambda3 = new BubbleController$$ExternalSyntheticLambda3();
        bubbleController$$ExternalSyntheticLambda3.f$0 = bubbleExpandListener;
        VarHandle.storeStoreFence();
        this.mExpandListener = bubbleController$$ExternalSyntheticLambda3;
        BubbleStackView bubbleStackView = this.mStackView;
        if (bubbleStackView != null) {
            bubbleStackView.mExpandListener = bubbleController$$ExternalSyntheticLambda3;
        }
    }

    public void setInflateSynchronously(boolean z) {
        this.mInflateSynchronously = z;
    }

    public final void setIsBubble(Bubble bubble, boolean z) {
        Objects.requireNonNull(bubble);
        bubble.mIsBubble = z;
        String str = bubble.mKey;
        boolean zHasOverflowBubbleWithKey = this.mBubbleData.hasOverflowBubbleWithKey(str);
        if (bubble.isApp() && z && zHasOverflowBubbleWithKey) {
            return;
        }
        BubblesManager.AnonymousClass5 anonymousClass5 = this.mSysuiProxy;
        BubbleController$$ExternalSyntheticLambda14 bubbleController$$ExternalSyntheticLambda14 = new BubbleController$$ExternalSyntheticLambda14();
        bubbleController$$ExternalSyntheticLambda14.f$0 = this;
        bubbleController$$ExternalSyntheticLambda14.f$1 = z;
        bubbleController$$ExternalSyntheticLambda14.f$2 = bubble;
        VarHandle.storeStoreFence();
        Executor executor = anonymousClass5.val$sysuiMainExecutor;
        BubblesManager$5$$ExternalSyntheticLambda0 bubblesManager$5$$ExternalSyntheticLambda0 = new BubblesManager$5$$ExternalSyntheticLambda0(1);
        bubblesManager$5$$ExternalSyntheticLambda0.f$0 = anonymousClass5;
        bubblesManager$5$$ExternalSyntheticLambda0.f$1 = str;
        bubblesManager$5$$ExternalSyntheticLambda0.f$2 = bubbleController$$ExternalSyntheticLambda14;
        VarHandle.storeStoreFence();
        executor.execute(bubblesManager$5$$ExternalSyntheticLambda0);
    }

    public void setLauncherHasBubbleBar(boolean z) {
        if (z == this.mLauncherHasBubbleBar) {
            return;
        }
        BubbleLog.d$default(4, "BubbleController.setLauncherHasBubbleBar() %b", new Object[]{Boolean.valueOf(z)});
        this.mLauncherHasBubbleBar = z;
        if (z) {
            setUpBubbleViewsForMode();
        } else {
            unregisterBubbleStateListener();
            setUpBubbleViewsForMode();
        }
    }

    public final void setUpBubbleViewsForMode() {
        PhysicsAnimationLayout physicsAnimationLayout;
        BubbleData bubbleData = this.mBubbleData;
        boolean z = bubbleData.mExpanded;
        this.mBubbleViewCallback = this.mBubbleStackViewCallback;
        BubbleStackView bubbleStackView = this.mStackView;
        if (bubbleStackView != null) {
            BadgedImageView iconView = bubbleStackView.mBubbleOverflow.getIconView$1();
            if (iconView != null && (physicsAnimationLayout = (PhysicsAnimationLayout) iconView.getParent()) != null) {
                physicsAnimationLayout.removeViewNoAnimation(iconView);
            }
            this.mStackView.removeAllViews();
        }
        Collections.unmodifiableList(bubbleData.mBubbles).forEach(new BubbleController$$ExternalSyntheticLambda2(0));
        removeFromWindowManagerMaybe();
        this.mStackView = null;
        if (bubbleData.mBubbles.isEmpty()) {
            return;
        }
        ensureBubbleViewsAndWindowCreated();
        BubbleController$$ExternalSyntheticLambda3 bubbleController$$ExternalSyntheticLambda3 = new BubbleController$$ExternalSyntheticLambda3();
        bubbleController$$ExternalSyntheticLambda3.f$0 = this;
        VarHandle.storeStoreFence();
        if (this.mBarToFloatingTransition != null) {
            Bubble bubble = (Bubble) bubbleData.mSelectedBubble;
            BubbleTransitions bubbleTransitions = this.mBubbleTransitions;
            bubbleTransitions.mTaskViewTransitions.removePendingTransitions(bubble.mBubbleTaskView.taskView.mTaskViewTaskController);
            bubbleTransitions.mTaskViewTransitions.onExternalDone(this.mBarToFloatingTransition);
            this.mBarToFloatingTransition = null;
        } else if (this.mStackView != null && bubbleData.mExpanded) {
            bubbleData.mExpanded = false;
        }
        for (int size = Collections.unmodifiableList(bubbleData.mBubbles).size() - 1; size >= 0; size--) {
            Bubble bubble2 = (Bubble) Collections.unmodifiableList(bubbleData.mBubbles).get(size);
            if (bubble2.mKey.equals(bubbleData.getSelectedBubbleKey()) && this.mSkipAddingBackBubbleOnMoveToFullScreen) {
                this.mSkipAddingBackBubbleOnMoveToFullScreen = false;
            } else {
                bubble2.inflate(bubbleController$$ExternalSyntheticLambda3, this.mContext, this.mExpandedViewManager, this.mBubbleTaskViewFactory, this.mBubblePositioner, this.mStackView, this.mBubbleIconFactory, this.mAppInfoProvider, false);
            }
        }
        if (bubbleData.isShowingOverflow()) {
            BubbleOverflow bubbleOverflow = bubbleData.mOverflow;
            BubbleStackView bubbleStackView2 = this.mStackView;
            BubbleExpandedView bubbleExpandedView = (BubbleExpandedView) bubbleOverflow.inflater.inflate(R.layout.bubble_expanded_view, (ViewGroup) null, false);
            bubbleExpandedView.applyThemeAttrs();
            bubbleOverflow.expandedView = bubbleExpandedView;
            bubbleOverflow.updateResources();
            bubbleExpandedView.initialize(this.mExpandedViewManager, bubbleStackView2, this.mBubblePositioner, true, null);
        }
    }

    public final boolean shouldBeAppBubble(ActivityManager.RunningTaskInfo runningTaskInfo) {
        if (BubbleUtils.isBubbleToSplit(runningTaskInfo, this.mSplitScreenController)) {
            return false;
        }
        return runningTaskInfo.isAppBubble;
    }

    public final void showExpandedViewForBubbleBar() {
        BubbleTransitions.BubbleTransition bubbleTransition;
        BubbleViewProvider bubbleViewProvider = this.mBubbleData.mSelectedBubble;
        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_BUBBLES_NOISY_enabled[1]) {
            ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, -319737272930978406L, 0, String.valueOf(bubbleViewProvider));
        }
        if (bubbleViewProvider == null || !(bubbleViewProvider instanceof Bubble) || (bubbleTransition = ((Bubble) bubbleViewProvider).mPreparingTransition) == null) {
            return;
        }
        bubbleTransition.continueExpand();
    }

    public void updateBubble(BubbleEntry bubbleEntry) {
        SparseArray sparseArray;
        int userId = bubbleEntry.mSbn.getUserId();
        if (userId == -1 || !((sparseArray = this.mCurrentProfiles) == null || sparseArray.get(userId) == null)) {
            updateBubble(bubbleEntry, false, true);
            return;
        }
        ((UserBubbleData) this.mSavedUserBubbleData.get(userId, new UserBubbleData())).mKeyToShownInShadeMap.put(bubbleEntry.mSbn.getKey(), Boolean.TRUE);
        Log.w("Bubbles", "updateBubble, ignore update for non-active user=" + userId + " currentUser=" + this.mCurrentUserId);
    }

    public final void updateBubbleViews() {
        final BadgedImageView iconView;
        final BadgedImageView badgedImageView;
        if (this.mStackView == null) {
            return;
        }
        BubbleLog.v$default(4, "BubbleController.updateBubbleViews() mIsStatusBarShade=%s hasBubbles=%b", new Object[]{Boolean.valueOf(this.mIsStatusBarShade), Boolean.valueOf(hasBubbles())});
        final int i = 1;
        final int i2 = 0;
        if (!this.mIsStatusBarShade) {
            this.mBubbleViewCallback.updateVisibility(false);
        } else if (hasBubbles()) {
            this.mBubbleViewCallback.updateVisibility(true);
        }
        BubbleStackView bubbleStackView = this.mStackView;
        if (bubbleStackView != null) {
            if (!Collections.unmodifiableList(bubbleStackView.mBubbleData.mBubbles).isEmpty()) {
                for (int i3 = 0; i3 < Collections.unmodifiableList(bubbleStackView.mBubbleData.mBubbles).size(); i3++) {
                    Bubble bubble = (Bubble) Collections.unmodifiableList(bubbleStackView.mBubbleData.mBubbles).get(i3);
                    String str = bubble.mAppName;
                    String string = bubble.mTitle;
                    if (string == null) {
                        string = bubbleStackView.getResources().getString(R.string.notification_bubble_title);
                    }
                    BadgedImageView badgedImageView2 = bubble.mIconView;
                    if (badgedImageView2 != null) {
                        if (bubbleStackView.mIsExpanded || i3 > 0) {
                            badgedImageView2.setContentDescription(bubbleStackView.getResources().getString(R.string.bubble_content_description_single, string, str));
                        } else {
                            bubble.mIconView.setContentDescription(bubbleStackView.getResources().getString(R.string.bubble_content_description_stack, string, str, Integer.valueOf(bubbleStackView.getBubbleCount())));
                        }
                    }
                }
            }
            BubbleStackView bubbleStackView2 = this.mStackView;
            int i4 = 0;
            while (true) {
                if (i4 >= Collections.unmodifiableList(bubbleStackView2.mBubbleData.mBubbles).size()) {
                    break;
                }
                Bubble bubble2 = i4 > 0 ? (Bubble) Collections.unmodifiableList(bubbleStackView2.mBubbleData.mBubbles).get(i4 - 1) : null;
                BadgedImageView badgedImageView3 = ((Bubble) Collections.unmodifiableList(bubbleStackView2.mBubbleData.mBubbles).get(i4)).mIconView;
                if (badgedImageView3 != null) {
                    if (bubbleStackView2.mIsExpanded) {
                        badgedImageView3.setImportantForAccessibility(1);
                        iconView = bubble2 != null ? bubble2.mIconView : null;
                        if (iconView != null) {
                            badgedImageView3.setAccessibilityDelegate(new View.AccessibilityDelegate() { // from class: com.android.wm.shell.bubbles.BubbleStackView.16
                                public final /* synthetic */ int $r8$classId;
                                public final /* synthetic */ Object val$prevBubbleIconView;

                                public /* synthetic */ AnonymousClass16(final BadgedImageView iconView2, final int i22) {
                                    i = i22;
                                    badgedImageView = iconView2;
                                }

                                @Override // android.view.View.AccessibilityDelegate
                                public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
                                    switch (i) {
                                        case 0:
                                            super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
                                            accessibilityNodeInfo.setTraversalAfter((BadgedImageView) badgedImageView);
                                            break;
                                        default:
                                            super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
                                            accessibilityNodeInfo.setTraversalAfter((View) badgedImageView);
                                            break;
                                    }
                                }
                            });
                        }
                    } else {
                        badgedImageView3.setImportantForAccessibility(i4 == 0 ? 1 : 2);
                    }
                }
                i4++;
            }
            if (bubbleStackView2.mIsExpanded) {
                BubbleOverflow bubbleOverflow = bubbleStackView2.mBubbleOverflow;
                iconView2 = bubbleOverflow != null ? bubbleOverflow.getIconView$1() : null;
                if (!bubbleStackView2.mShowingOverflow || iconView2 == null || Collections.unmodifiableList(bubbleStackView2.mBubbleData.mBubbles).isEmpty() || (badgedImageView = ((Bubble) Collections.unmodifiableList(bubbleStackView2.mBubbleData.mBubbles).get(Collections.unmodifiableList(bubbleStackView2.mBubbleData.mBubbles).size() - 1)).mIconView) == null) {
                    return;
                }
                iconView2.setAccessibilityDelegate(new View.AccessibilityDelegate() { // from class: com.android.wm.shell.bubbles.BubbleStackView.16
                    public final /* synthetic */ int $r8$classId;
                    public final /* synthetic */ Object val$prevBubbleIconView;

                    public /* synthetic */ AnonymousClass16(final BadgedImageView badgedImageView4, final int i5) {
                        i = i5;
                        badgedImageView = badgedImageView4;
                    }

                    @Override // android.view.View.AccessibilityDelegate
                    public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
                        switch (i) {
                            case 0:
                                super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
                                accessibilityNodeInfo.setTraversalAfter((BadgedImageView) badgedImageView);
                                break;
                            default:
                                super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
                                accessibilityNodeInfo.setTraversalAfter((View) badgedImageView);
                                break;
                        }
                    }
                });
            }
        }
    }

    public final void updateNotNotifyingEntry(Bubble bubble, BubbleEntry bubbleEntry, boolean z) {
        boolean zShowInShade = bubble.showInShade();
        BubbleData bubbleData = this.mBubbleData;
        boolean z2 = bubbleData.mExpanded && bubble.equals(bubbleData.mSelectedBubble);
        bubble.setEntry(bubbleEntry);
        bubble.setSuppressNotification((!z2 && z && bubble.showInShade()) ? false : true);
        bubble.setShowDot(!z2);
        if (zShowInShade != bubble.showInShade()) {
            this.mImpl.mCachedState.updateBubbleSuppressedState(bubble);
        }
    }

    public final void updateWindowFlagsForBackpress(boolean z) {
        if (this.mAddedToWindowManager) {
            BubbleLog.d$default(4, "BubbleController.updateWindowFlagsForBackpress() interceptBack=%b", new Object[]{Boolean.valueOf(z)});
            WindowManager.LayoutParams layoutParams = this.mWmLayoutParams;
            layoutParams.flags = (z ? 0 : 40) | 16777216;
            BubbleStackView bubbleStackView = this.mStackView;
            if (bubbleStackView != null) {
                this.mWindowManager.updateViewLayout(bubbleStackView, layoutParams);
            }
        }
    }

    public void inflateAndAdd(Bubble bubble, boolean z, boolean z2, BubbleBarLocation bubbleBarLocation) {
        ensureBubbleViewsAndWindowCreated();
        bubble.setInflateSynchronously(this.mInflateSynchronously);
        BubbleController$$ExternalSyntheticLambda4 bubbleController$$ExternalSyntheticLambda4 = new BubbleController$$ExternalSyntheticLambda4();
        bubbleController$$ExternalSyntheticLambda4.f$0 = this;
        bubbleController$$ExternalSyntheticLambda4.f$1 = z;
        bubbleController$$ExternalSyntheticLambda4.f$2 = z2;
        bubbleController$$ExternalSyntheticLambda4.f$3 = bubbleBarLocation;
        VarHandle.storeStoreFence();
        bubble.inflate(bubbleController$$ExternalSyntheticLambda4, this.mContext, this.mExpandedViewManager, this.mBubbleTaskViewFactory, this.mBubblePositioner, this.mStackView, this.mBubbleIconFactory, this.mAppInfoProvider, false);
    }

    public void updateBubble(BubbleEntry bubbleEntry, boolean z, boolean z2) {
        BubblesManager.AnonymousClass5 anonymousClass5 = this.mSysuiProxy;
        String key = bubbleEntry.mSbn.getKey();
        Executor executor = anonymousClass5.val$sysuiMainExecutor;
        BubblesManager$5$$ExternalSyntheticLambda1 bubblesManager$5$$ExternalSyntheticLambda1 = new BubblesManager$5$$ExternalSyntheticLambda1(0);
        bubblesManager$5$$ExternalSyntheticLambda1.f$0 = anonymousClass5;
        bubblesManager$5$$ExternalSyntheticLambda1.f$1 = key;
        VarHandle.storeStoreFence();
        executor.execute(bubblesManager$5$$ExternalSyntheticLambda1);
        boolean z3 = (bubbleEntry.mRanking.isTextChanged() || bubbleEntry.getBubbleMetadata() == null || bubbleEntry.getBubbleMetadata().getAutoExpandBubble()) ? false : true;
        BubbleData bubbleData = this.mBubbleData;
        if (z3 && bubbleData.hasOverflowBubbleWithKey(bubbleEntry.mSbn.getKey())) {
            Bubble overflowBubbleWithKey = bubbleData.getOverflowBubbleWithKey(bubbleEntry.mSbn.getKey());
            if (bubbleEntry.isBubble()) {
                bubbleEntry.setFlagBubble(false);
            }
            updateNotNotifyingEntry(overflowBubbleWithKey, bubbleEntry, z2);
            return;
        }
        if (bubbleData.hasAnyBubbleWithKey(bubbleEntry.mSbn.getKey()) && z3) {
            Bubble anyBubbleWithKey = bubbleData.getAnyBubbleWithKey(bubbleEntry.mSbn.getKey());
            if (anyBubbleWithKey != null) {
                updateNotNotifyingEntry(anyBubbleWithKey, bubbleEntry, z2);
                return;
            }
            return;
        }
        if (bubbleData.mSuppressedBubbles.get(bubbleEntry.mSbn.getNotification().getLocusId()) != null) {
            Bubble suppressedBubbleWithKey = bubbleData.getSuppressedBubbleWithKey(bubbleEntry.mSbn.getKey());
            if (suppressedBubbleWithKey != null) {
                updateNotNotifyingEntry(suppressedBubbleWithKey, bubbleEntry, z2);
                return;
            }
            return;
        }
        Bubble orCreateBubble = bubbleData.getOrCreateBubble(bubbleEntry, null);
        if (bubbleEntry.mShouldSuppressNotificationList) {
            if (orCreateBubble.isEnabled(1)) {
                orCreateBubble.setShouldAutoExpand(false);
            }
            this.mImpl.mCachedState.updateBubbleSuppressedState(orCreateBubble);
            return;
        }
        inflateAndAdd(orCreateBubble, z, z2);
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class IBubblesImpl extends Binder implements ExternalInterfaceBinder, IInterface {
        public final AnonymousClass8 mBubbleListener;
        public BubbleController mController;
        public final SingleInstanceRemoteListener mListener;

        public IBubblesImpl(BubbleController bubbleController) {
            attachInterface(this, "com.android.wm.shell.bubbles.IBubbles");
            AnonymousClass8 anonymousClass8 = new AnonymousClass8();
            anonymousClass8.this$0 = this;
            VarHandle.storeStoreFence();
            this.mBubbleListener = anonymousClass8;
            this.mController = bubbleController;
            BubbleController$IBubblesImpl$$ExternalSyntheticLambda3 bubbleController$IBubblesImpl$$ExternalSyntheticLambda3 = new BubbleController$IBubblesImpl$$ExternalSyntheticLambda3(2);
            bubbleController$IBubblesImpl$$ExternalSyntheticLambda3.f$0 = this;
            VarHandle.storeStoreFence();
            this.mListener = new SingleInstanceRemoteListener(bubbleController, bubbleController$IBubblesImpl$$ExternalSyntheticLambda3, new BubbleController$$ExternalSyntheticLambda2(6));
        }

        @Override // com.android.wm.shell.common.ExternalInterfaceBinder
        public final void invalidate() {
            this.mController = null;
            this.mListener.unregister();
        }

        @Override // android.os.Binder
        public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            IInterface iInterfaceQueryLocalInterface;
            int i3 = 1;
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface("com.android.wm.shell.bubbles.IBubbles");
            }
            if (i == 1598968902) {
                parcel2.writeString("com.android.wm.shell.bubbles.IBubbles");
                return true;
            }
            int i4 = 5;
            int i5 = 3;
            int i6 = 2;
            IBubblesListener$Stub$Proxy iBubblesListener$Stub$Proxy = null;
            int i7 = 4;
            int i8 = 0;
            switch (i) {
                case 2:
                    IBinder strongBinder = parcel.readStrongBinder();
                    if (strongBinder != null) {
                        IInterface iInterfaceQueryLocalInterface2 = strongBinder.queryLocalInterface("com.android.wm.shell.bubbles.IBubblesListener");
                        if (iInterfaceQueryLocalInterface2 == null || !(iInterfaceQueryLocalInterface2 instanceof IBubblesListener$Stub$Proxy)) {
                            iBubblesListener$Stub$Proxy = new IBubblesListener$Stub$Proxy();
                            iBubblesListener$Stub$Proxy.mRemote = strongBinder;
                        } else {
                            iBubblesListener$Stub$Proxy = (IBubblesListener$Stub$Proxy) iInterfaceQueryLocalInterface2;
                        }
                    }
                    parcel.enforceNoDataAvail();
                    ShellExecutor shellExecutor = BubbleController.this.mMainExecutor;
                    BubbleController$$ExternalSyntheticLambda18 bubbleController$$ExternalSyntheticLambda18 = new BubbleController$$ExternalSyntheticLambda18(6);
                    bubbleController$$ExternalSyntheticLambda18.f$0 = this;
                    bubbleController$$ExternalSyntheticLambda18.f$1 = iBubblesListener$Stub$Proxy;
                    VarHandle.storeStoreFence();
                    ((HandlerExecutor) shellExecutor).execute(bubbleController$$ExternalSyntheticLambda18);
                    return true;
                case 3:
                    IBinder strongBinder2 = parcel.readStrongBinder();
                    if (strongBinder2 != null && (iInterfaceQueryLocalInterface = strongBinder2.queryLocalInterface("com.android.wm.shell.bubbles.IBubblesListener")) != null && (iInterfaceQueryLocalInterface instanceof IBubblesListener$Stub$Proxy)) {
                    }
                    parcel.enforceNoDataAvail();
                    ShellExecutor shellExecutor2 = BubbleController.this.mMainExecutor;
                    SingleInstanceRemoteListener singleInstanceRemoteListener = this.mListener;
                    Objects.requireNonNull(singleInstanceRemoteListener);
                    BubbleController$6$$ExternalSyntheticLambda0 bubbleController$6$$ExternalSyntheticLambda0 = new BubbleController$6$$ExternalSyntheticLambda0(i5);
                    bubbleController$6$$ExternalSyntheticLambda0.f$0 = singleInstanceRemoteListener;
                    VarHandle.storeStoreFence();
                    ((HandlerExecutor) shellExecutor2).execute(bubbleController$6$$ExternalSyntheticLambda0);
                    return true;
                case 4:
                    String string = parcel.readString();
                    int i9 = parcel.readInt();
                    parcel.enforceNoDataAvail();
                    if (ProtoLogImpl_1322769534.Cache.WM_SHELL_BUBBLES_NOISY_enabled[1]) {
                        ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, -2629797624281747377L, 4, String.valueOf(string), Long.valueOf(i9));
                    }
                    BubbleController bubbleController = this.mController;
                    BubbleController$IBubblesImpl$$ExternalSyntheticLambda14 bubbleController$IBubblesImpl$$ExternalSyntheticLambda14 = new BubbleController$IBubblesImpl$$ExternalSyntheticLambda14(i6);
                    bubbleController$IBubblesImpl$$ExternalSyntheticLambda14.f$0 = string;
                    bubbleController$IBubblesImpl$$ExternalSyntheticLambda14.f$1 = i9;
                    VarHandle.storeStoreFence();
                    ExternalInterfaceBinder.executeRemoteCallWithTaskPermission(bubbleController, "showBubble", bubbleController$IBubblesImpl$$ExternalSyntheticLambda14, false);
                    return true;
                case 5:
                    String string2 = parcel.readString();
                    long j = parcel.readLong();
                    parcel.enforceNoDataAvail();
                    if (ProtoLogImpl_1322769534.Cache.WM_SHELL_BUBBLES_NOISY_enabled[1]) {
                        ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, 771652529359172354L, 4, String.valueOf(string2), Long.valueOf(j));
                    }
                    BubbleController bubbleController2 = this.mController;
                    BubbleController$IBubblesImpl$$ExternalSyntheticLambda2 bubbleController$IBubblesImpl$$ExternalSyntheticLambda2 = new BubbleController$IBubblesImpl$$ExternalSyntheticLambda2();
                    bubbleController$IBubblesImpl$$ExternalSyntheticLambda2.f$0 = string2;
                    bubbleController$IBubblesImpl$$ExternalSyntheticLambda2.f$1 = j;
                    VarHandle.storeStoreFence();
                    ExternalInterfaceBinder.executeRemoteCallWithTaskPermission(bubbleController2, "dragBubbleToDismiss", bubbleController$IBubblesImpl$$ExternalSyntheticLambda2, false);
                    return true;
                case 6:
                    if (ProtoLogImpl_1322769534.Cache.WM_SHELL_BUBBLES_NOISY_enabled[1]) {
                        ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, -4850189100074519600L, 0, null);
                    }
                    ExternalInterfaceBinder.executeRemoteCallWithTaskPermission(this.mController, "removeAllBubbles", new BubbleController$$ExternalSyntheticLambda2(i7), false);
                    return true;
                case 7:
                    if (ProtoLogImpl_1322769534.Cache.WM_SHELL_BUBBLES_NOISY_enabled[1]) {
                        ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, -8978178680722868191L, 0, null);
                    }
                    BubbleController bubbleController3 = this.mController;
                    BubbleController$IBubblesImpl$$ExternalSyntheticLambda3 bubbleController$IBubblesImpl$$ExternalSyntheticLambda3 = new BubbleController$IBubblesImpl$$ExternalSyntheticLambda3(i8);
                    bubbleController$IBubblesImpl$$ExternalSyntheticLambda3.f$0 = this;
                    VarHandle.storeStoreFence();
                    ExternalInterfaceBinder.executeRemoteCallWithTaskPermission(bubbleController3, "collapseBubbles", bubbleController$IBubblesImpl$$ExternalSyntheticLambda3, false);
                    return true;
                case 8:
                    String string3 = parcel.readString();
                    parcel.enforceNoDataAvail();
                    if (ProtoLogImpl_1322769534.Cache.WM_SHELL_BUBBLES_NOISY_enabled[1]) {
                        ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, 3816031369307370335L, 0, String.valueOf(string3));
                    }
                    BubbleController bubbleController4 = this.mController;
                    BubbleController$$ExternalSyntheticLambda2 bubbleController$$ExternalSyntheticLambda2 = new BubbleController$$ExternalSyntheticLambda2(i3);
                    VarHandle.storeStoreFence();
                    ExternalInterfaceBinder.executeRemoteCallWithTaskPermission(bubbleController4, "startBubbleDrag", bubbleController$$ExternalSyntheticLambda2, false);
                    return true;
                case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                    int i10 = parcel.readInt();
                    int i11 = parcel.readInt();
                    parcel.enforceNoDataAvail();
                    if (ProtoLogImpl_1322769534.Cache.WM_SHELL_BUBBLES_NOISY_enabled[1]) {
                        ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, 4783850438610861142L, 5, Long.valueOf(i10), Long.valueOf(i11));
                    }
                    BubbleController bubbleController5 = this.mController;
                    BubbleController$IBubblesImpl$$ExternalSyntheticLambda8 bubbleController$IBubblesImpl$$ExternalSyntheticLambda8 = new BubbleController$IBubblesImpl$$ExternalSyntheticLambda8();
                    bubbleController$IBubblesImpl$$ExternalSyntheticLambda8.f$0 = i10;
                    bubbleController$IBubblesImpl$$ExternalSyntheticLambda8.f$1 = i11;
                    VarHandle.storeStoreFence();
                    ExternalInterfaceBinder.executeRemoteCallWithTaskPermission(bubbleController5, "showUserEducation", bubbleController$IBubblesImpl$$ExternalSyntheticLambda8, false);
                    return true;
                case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
                    BubbleBarLocation bubbleBarLocation = (BubbleBarLocation) parcel.readTypedObject(BubbleBarLocation.CREATOR);
                    int i12 = parcel.readInt();
                    parcel.enforceNoDataAvail();
                    if (ProtoLogImpl_1322769534.Cache.WM_SHELL_BUBBLES_NOISY_enabled[1]) {
                        ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, -8767473628729232264L, 4, String.valueOf(bubbleBarLocation), Long.valueOf(i12));
                    }
                    BubbleController bubbleController6 = this.mController;
                    BubbleController$$ExternalSyntheticLambda2 bubbleController$$ExternalSyntheticLambda22 = new BubbleController$$ExternalSyntheticLambda2(i4);
                    VarHandle.storeStoreFence();
                    ExternalInterfaceBinder.executeRemoteCallWithTaskPermission(bubbleController6, "setBubbleBarLocation", bubbleController$$ExternalSyntheticLambda22, false);
                    return true;
                case ViewNode.TRANSLATIONX_FIELD_NUMBER /* 11 */:
                    int i13 = parcel.readInt();
                    parcel.enforceNoDataAvail();
                    if (ProtoLogImpl_1322769534.Cache.WM_SHELL_BUBBLES_NOISY_enabled[1]) {
                        ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, 8056864280082070453L, 1, Long.valueOf(i13));
                    }
                    BubbleController bubbleController7 = this.mController;
                    BubbleController$IBubblesImpl$$ExternalSyntheticLambda14 bubbleController$IBubblesImpl$$ExternalSyntheticLambda142 = new BubbleController$IBubblesImpl$$ExternalSyntheticLambda14(i8);
                    bubbleController$IBubblesImpl$$ExternalSyntheticLambda142.f$0 = this;
                    bubbleController$IBubblesImpl$$ExternalSyntheticLambda142.f$1 = i13;
                    VarHandle.storeStoreFence();
                    ExternalInterfaceBinder.executeRemoteCallWithTaskPermission(bubbleController7, "updateBubbleBarTopToScreenBottom", bubbleController$IBubblesImpl$$ExternalSyntheticLambda142, false);
                    return true;
                case ViewNode.TRANSLATIONY_FIELD_NUMBER /* 12 */:
                    BubbleBarLocation bubbleBarLocation2 = (BubbleBarLocation) parcel.readTypedObject(BubbleBarLocation.CREATOR);
                    int i14 = parcel.readInt();
                    parcel.enforceNoDataAvail();
                    if (ProtoLogImpl_1322769534.Cache.WM_SHELL_BUBBLES_NOISY_enabled[1]) {
                        ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, 8245578629307183167L, 4, String.valueOf(bubbleBarLocation2), Long.valueOf(i14));
                    }
                    BubbleController bubbleController8 = this.mController;
                    BubbleController$IBubblesImpl$$ExternalSyntheticLambda14 bubbleController$IBubblesImpl$$ExternalSyntheticLambda143 = new BubbleController$IBubblesImpl$$ExternalSyntheticLambda14(i3);
                    bubbleController$IBubblesImpl$$ExternalSyntheticLambda143.f$0 = bubbleBarLocation2;
                    bubbleController$IBubblesImpl$$ExternalSyntheticLambda143.f$1 = i14;
                    VarHandle.storeStoreFence();
                    ExternalInterfaceBinder.executeRemoteCallWithTaskPermission(bubbleController8, "stopBubbleDrag", bubbleController$IBubblesImpl$$ExternalSyntheticLambda143, false);
                    return true;
                case ViewNode.SCALEX_FIELD_NUMBER /* 13 */:
                    ShortcutInfo shortcutInfo = (ShortcutInfo) parcel.readTypedObject(ShortcutInfo.CREATOR);
                    BubbleBarLocation bubbleBarLocation3 = (BubbleBarLocation) parcel.readTypedObject(BubbleBarLocation.CREATOR);
                    parcel.enforceNoDataAvail();
                    if (ProtoLogImpl_1322769534.Cache.WM_SHELL_BUBBLES_NOISY_enabled[1]) {
                        ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, -2622133361915184159L, 0, String.valueOf(shortcutInfo), String.valueOf(bubbleBarLocation3));
                    }
                    BubbleController bubbleController9 = this.mController;
                    BubbleController$$ExternalSyntheticLambda2 bubbleController$$ExternalSyntheticLambda23 = new BubbleController$$ExternalSyntheticLambda2(i6);
                    VarHandle.storeStoreFence();
                    ExternalInterfaceBinder.executeRemoteCallWithTaskPermission(bubbleController9, "showShortcutBubble", bubbleController$$ExternalSyntheticLambda23, false);
                    return true;
                case ViewNode.SCALEY_FIELD_NUMBER /* 14 */:
                    Intent intent = (Intent) parcel.readTypedObject(Intent.CREATOR);
                    UserHandle userHandle = (UserHandle) parcel.readTypedObject(UserHandle.CREATOR);
                    BubbleBarLocation bubbleBarLocation4 = (BubbleBarLocation) parcel.readTypedObject(BubbleBarLocation.CREATOR);
                    parcel.enforceNoDataAvail();
                    if (ProtoLogImpl_1322769534.Cache.WM_SHELL_BUBBLES_NOISY_enabled[1]) {
                        ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, 6938100922428702141L, 0, String.valueOf(intent), String.valueOf(userHandle), String.valueOf(bubbleBarLocation4));
                    }
                    BubbleController bubbleController10 = this.mController;
                    BubbleController$$ExternalSyntheticLambda2 bubbleController$$ExternalSyntheticLambda24 = new BubbleController$$ExternalSyntheticLambda2(i5);
                    VarHandle.storeStoreFence();
                    ExternalInterfaceBinder.executeRemoteCallWithTaskPermission(bubbleController10, "showAppBubble", bubbleController$$ExternalSyntheticLambda24, false);
                    return true;
                case ViewNode.ALPHA_FIELD_NUMBER /* 15 */:
                    if (ProtoLogImpl_1322769534.Cache.WM_SHELL_BUBBLES_NOISY_enabled[1]) {
                        ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, -1214561733376723049L, 0, null);
                    }
                    BubbleController bubbleController11 = this.mController;
                    BubbleController$IBubblesImpl$$ExternalSyntheticLambda3 bubbleController$IBubblesImpl$$ExternalSyntheticLambda32 = new BubbleController$IBubblesImpl$$ExternalSyntheticLambda3(i3);
                    bubbleController$IBubblesImpl$$ExternalSyntheticLambda32.f$0 = this;
                    VarHandle.storeStoreFence();
                    ExternalInterfaceBinder.executeRemoteCallWithTaskPermission(bubbleController11, "showExpandedView", bubbleController$IBubblesImpl$$ExternalSyntheticLambda32, false);
                    return true;
                case 16:
                    String string4 = parcel.readString();
                    Point point = (Point) parcel.readTypedObject(Point.CREATOR);
                    parcel.enforceNoDataAvail();
                    if (ProtoLogImpl_1322769534.Cache.WM_SHELL_BUBBLES_NOISY_enabled[1]) {
                        ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, 7053147775849740944L, 0, String.valueOf(string4), String.valueOf(point));
                    }
                    BubbleController bubbleController12 = this.mController;
                    BubbleController$$ExternalSyntheticLambda6 bubbleController$$ExternalSyntheticLambda6 = new BubbleController$$ExternalSyntheticLambda6(i6);
                    bubbleController$$ExternalSyntheticLambda6.f$0 = string4;
                    bubbleController$$ExternalSyntheticLambda6.f$1 = point;
                    VarHandle.storeStoreFence();
                    ExternalInterfaceBinder.executeRemoteCallWithTaskPermission(bubbleController12, "moveDraggedBubbleToFullscreen", bubbleController$$ExternalSyntheticLambda6, false);
                    return true;
                case ViewNode.CLIPCHILDREN_FIELD_NUMBER /* 17 */:
                    boolean z = parcel.readBoolean();
                    parcel.enforceNoDataAvail();
                    BubbleController bubbleController13 = this.mController;
                    BubbleController$IBubblesImpl$$ExternalSyntheticLambda12 bubbleController$IBubblesImpl$$ExternalSyntheticLambda12 = new BubbleController$IBubblesImpl$$ExternalSyntheticLambda12();
                    bubbleController$IBubblesImpl$$ExternalSyntheticLambda12.f$0 = z;
                    VarHandle.storeStoreFence();
                    ExternalInterfaceBinder.executeRemoteCallWithTaskPermission(bubbleController13, "setHasBubbleBar", bubbleController$IBubblesImpl$$ExternalSyntheticLambda12, false);
                    return true;
                default:
                    return super.onTransact(i, parcel, parcel2, i2);
            }
        }

        @Override // com.android.wm.shell.common.ExternalInterfaceBinder, android.os.IInterface
        public final IBinder asBinder() {
            return this;
        }
    }

    public void unregisterBubbleStateListener() {
    }

    public void registerBubbleStateListener(Bubbles.BubbleStateListener bubbleStateListener) {
    }
}
