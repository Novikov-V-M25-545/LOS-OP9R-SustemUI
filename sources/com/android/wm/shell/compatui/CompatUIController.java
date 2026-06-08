package com.android.wm.shell.compatui;

import android.app.ActivityOptions;
import android.app.AppCompatTaskInfo;
import android.app.TaskInfo;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.graphics.Rect;
import android.hardware.display.DisplayManager;
import android.net.Uri;
import android.os.UserHandle;
import android.util.ArraySet;
import android.util.Pair;
import android.util.SparseArray;
import android.view.Display;
import android.view.InsetsSourceControl;
import android.view.InsetsState;
import android.window.DesktopModeFlags;
import com.android.internal.util.function.TriConsumer;
import com.android.systemui.assist.ui.InvocationLightsView$$ExternalSyntheticOutline0;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.ShellTaskOrganizer$$ExternalSyntheticLambda0;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.common.DisplayImeController;
import com.android.wm.shell.common.DisplayInsetsController;
import com.android.wm.shell.common.DisplayLayout;
import com.android.wm.shell.common.DockStateReader;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.common.SyncTransactionQueue;
import com.android.wm.shell.compatui.api.CompatUIHandler;
import com.android.wm.shell.compatui.api.CompatUIInfo;
import com.android.wm.shell.compatui.impl.CompatUIEvents;
import com.android.wm.shell.shared.desktopmode.DesktopState;
import com.android.wm.shell.sysui.KeyguardChangeListener;
import com.android.wm.shell.sysui.ShellController;
import com.android.wm.shell.transition.Transitions;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Optional;
import java.util.Set;
import java.util.function.Consumer;
import java.util.function.Predicate;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class CompatUIController implements DisplayController.OnDisplaysChangedListener, DisplayImeController.ImePositionProcessor, KeyguardChangeListener, CompatUIHandler {
    public SparseArray mActiveCompatLayouts;
    public LetterboxEduWindowManager mActiveLetterboxEduLayout;
    public ReachabilityEduWindowManager mActiveReachabilityEduLayout;
    public ShellTaskOrganizer$$ExternalSyntheticLambda0 mCallback;
    public CompatUIConfiguration mCompatUIConfiguration;
    public CompatUIHintsState mCompatUIHintsState;
    public CompatUIShellCommandHandler mCompatUIShellCommandHandler;
    public CompatUIStatusManager mCompatUIStatusManager;
    public Context mContext;
    public DesktopState mDesktopState;
    public Optional mDesktopUserRepositories;
    public CompatUIController$$ExternalSyntheticLambda5 mDisappearTimeSupplier;
    public SparseArray mDisplayContextCache;
    public DisplayController mDisplayController;
    public DisplayInsetsController mDisplayInsetsController;
    public Set mDisplaysWithIme;
    public DockStateReader mDockStateReader;
    public boolean mHasShownUserAspectRatioSettingsButton;
    public DisplayImeController mImeController;
    public boolean mIsFirstReachabilityEducationRunning;
    public boolean mIsInDesktopMode;
    public boolean mKeyguardShowing;
    public ShellExecutor mMainExecutor;
    public SparseArray mOnInsetsChangedListeners;
    public Set mSetOfTaskIdsShowingRestartDialog;
    public ShellController mShellController;
    public SyncTransactionQueue mSyncQueue;
    public SparseArray mTaskIdToCompatUIInfoMap;
    public SparseArray mTaskIdToRestartDialogWindowManagerMap;
    public int mTopActivityTaskId;
    public Lazy mTransitionsLazy;
    public UserAspectRatioSettingsWindowManager mUserAspectRatioSettingsLayout;

    /* JADX INFO: renamed from: com.android.wm.shell.compatui.CompatUIController$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements TriConsumer {
        public /* synthetic */ CompatUIController this$0;

        public final void accept(Object obj, Object obj2, Object obj3) {
            CompatUIController.launchUserAspectRatioSettingsNoAnimation(this.this$0.mContext, (TaskInfo) obj, null);
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class CompatUIHintsState {
        public boolean mHasShownSizeCompatHint;
        public boolean mHasShownUserAspectRatioSettingsButtonHint;
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class PerDisplayOnInsetsChangedListener implements DisplayInsetsController.OnInsetsChangedListener {
        public int mDisplayId;
        public InsetsState mInsetsState;
        public /* synthetic */ CompatUIController this$0;

        @Override // com.android.wm.shell.common.DisplayInsetsController.OnInsetsChangedListener
        public final void insetsChanged(InsetsState insetsState) {
            if (this.mInsetsState.equals(insetsState)) {
                return;
            }
            this.mInsetsState.set(insetsState);
            CompatUIController compatUIController = this.this$0;
            int i = this.mDisplayId;
            DisplayLayout displayLayout = compatUIController.mDisplayController.getDisplayLayout(i);
            CompatUIController$$ExternalSyntheticLambda13 compatUIController$$ExternalSyntheticLambda13 = new CompatUIController$$ExternalSyntheticLambda13(1);
            compatUIController$$ExternalSyntheticLambda13.f$0 = displayLayout;
            VarHandle.storeStoreFence();
            CompatUIController$$ExternalSyntheticLambda12 compatUIController$$ExternalSyntheticLambda12 = new CompatUIController$$ExternalSyntheticLambda12();
            compatUIController$$ExternalSyntheticLambda12.f$0 = i;
            VarHandle.storeStoreFence();
            compatUIController.forAllLayouts(compatUIController$$ExternalSyntheticLambda12, compatUIController$$ExternalSyntheticLambda13);
        }

        @Override // com.android.wm.shell.common.DisplayInsetsController.OnInsetsChangedListener
        public final void insetsControlChanged(InsetsState insetsState, InsetsSourceControl[] insetsSourceControlArr) {
            insetsChanged(insetsState);
        }
    }

    public static int launchUserAspectRatioSettingsNoAnimation(Context context, TaskInfo taskInfo, ActivityOptions activityOptions) {
        Intent intent = new Intent("android.settings.MANAGE_USER_ASPECT_RATIO_SETTINGS");
        intent.addFlags(268435456);
        intent.addFlags(32768);
        ComponentName componentName = taskInfo.topActivity;
        if (componentName != null) {
            intent.setData(Uri.parse("package:" + componentName.getPackageName()));
        }
        UserHandle userHandleOf = UserHandle.of(taskInfo.userId);
        if (activityOptions == null) {
            activityOptions = ActivityOptions.makeBasic();
        }
        return context.startActivitiesAsUser(new Intent[]{intent}, activityOptions.toBundle(), userHandleOf);
    }

    public CompatUIWindowManager createCompatUiWindowManager(Context context, TaskInfo taskInfo, ShellTaskOrganizer.TaskListener taskListener) {
        SyncTransactionQueue syncTransactionQueue = this.mSyncQueue;
        ShellTaskOrganizer$$ExternalSyntheticLambda0 shellTaskOrganizer$$ExternalSyntheticLambda0 = this.mCallback;
        DisplayLayout displayLayout = this.mDisplayController.getDisplayLayout(taskInfo.displayId);
        CompatUIHintsState compatUIHintsState = this.mCompatUIHintsState;
        CompatUIConfiguration compatUIConfiguration = this.mCompatUIConfiguration;
        CompatUIController$$ExternalSyntheticLambda1 compatUIController$$ExternalSyntheticLambda1 = new CompatUIController$$ExternalSyntheticLambda1(5);
        compatUIController$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        DesktopState desktopState = this.mDesktopState;
        CompatUIWindowManager compatUIWindowManager = new CompatUIWindowManager(context, taskInfo, syncTransactionQueue, taskListener, displayLayout);
        compatUIWindowManager.mLayoutBounds = new Rect();
        compatUIWindowManager.mCallback = shellTaskOrganizer$$ExternalSyntheticLambda0;
        compatUIWindowManager.mHasSizeCompat = taskInfo.appCompatTaskInfo.isTopActivityInSizeCompat();
        if (desktopState.canEnterDesktopMode() && DesktopModeFlags.ENABLE_WINDOWING_DYNAMIC_INITIAL_BOUNDS.isTrue()) {
            compatUIWindowManager.mHasSizeCompat &= !taskInfo.isFreeform();
        }
        compatUIWindowManager.mCompatUIHintsState = compatUIHintsState;
        compatUIWindowManager.mCompatUIConfiguration = compatUIConfiguration;
        compatUIWindowManager.mOnRestartButtonClicked = compatUIController$$ExternalSyntheticLambda1;
        compatUIWindowManager.mHideScmTolerance = compatUIConfiguration.mHideSizeCompatRestartButtonTolerance;
        compatUIWindowManager.mDesktopState = desktopState;
        VarHandle.storeStoreFence();
        return compatUIWindowManager;
    }

    public LetterboxEduWindowManager createLetterboxEduWindowManager(Context context, TaskInfo taskInfo, ShellTaskOrganizer.TaskListener taskListener) {
        SyncTransactionQueue syncTransactionQueue = this.mSyncQueue;
        DisplayLayout displayLayout = this.mDisplayController.getDisplayLayout(taskInfo.displayId);
        Transitions transitions = (Transitions) this.mTransitionsLazy.get();
        CompatUIController$$ExternalSyntheticLambda1 compatUIController$$ExternalSyntheticLambda1 = new CompatUIController$$ExternalSyntheticLambda1(3);
        compatUIController$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        return new LetterboxEduWindowManager(context, taskInfo, syncTransactionQueue, taskListener, displayLayout, transitions, compatUIController$$ExternalSyntheticLambda1, new DialogAnimationController(context, "LetterboxEduWindowManager"), this.mDockStateReader, this.mCompatUIConfiguration, this.mCompatUIStatusManager);
    }

    public final void createOrUpdateReachabilityEduLayout(TaskInfo taskInfo, ShellTaskOrganizer.TaskListener taskListener) {
        Context orCreateDisplayContext;
        ReachabilityEduWindowManager reachabilityEduWindowManager = this.mActiveReachabilityEduLayout;
        if (reachabilityEduWindowManager != null) {
            if (!reachabilityEduWindowManager.needsToBeRecreated(taskInfo, taskListener) && !this.mIsInDesktopMode) {
                ReachabilityEduWindowManager reachabilityEduWindowManager2 = this.mActiveReachabilityEduLayout;
                if (reachabilityEduWindowManager2.updateCompatInfo(taskInfo, taskListener, showOnDisplay(reachabilityEduWindowManager2.mDisplayId))) {
                    return;
                }
                this.mActiveReachabilityEduLayout.release();
                this.mActiveReachabilityEduLayout = null;
                return;
            }
            this.mActiveReachabilityEduLayout.release();
            this.mActiveReachabilityEduLayout = null;
        }
        if (this.mIsInDesktopMode || (orCreateDisplayContext = getOrCreateDisplayContext(taskInfo.displayId)) == null) {
            return;
        }
        ReachabilityEduWindowManager reachabilityEduWindowManagerCreateReachabilityEduWindowManager = createReachabilityEduWindowManager(orCreateDisplayContext, taskInfo, taskListener);
        if (reachabilityEduWindowManagerCreateReachabilityEduWindowManager.createLayout(showOnDisplay(taskInfo.displayId))) {
            ReachabilityEduWindowManager reachabilityEduWindowManager3 = this.mActiveReachabilityEduLayout;
            if (reachabilityEduWindowManager3 != null) {
                reachabilityEduWindowManager3.release();
            }
            this.mActiveReachabilityEduLayout = reachabilityEduWindowManagerCreateReachabilityEduWindowManager;
        }
    }

    public final void createOrUpdateUserAspectRatioSettingsLayout(TaskInfo taskInfo, ShellTaskOrganizer.TaskListener taskListener) {
        Context orCreateDisplayContext;
        boolean zOverridesShowAppHandle = this.mDesktopState.overridesShowAppHandle();
        UserAspectRatioSettingsWindowManager userAspectRatioSettingsWindowManager = this.mUserAspectRatioSettingsLayout;
        if (userAspectRatioSettingsWindowManager != null) {
            if (!userAspectRatioSettingsWindowManager.needsToBeRecreated(taskInfo, taskListener) && !this.mIsInDesktopMode && !zOverridesShowAppHandle) {
                UserAspectRatioSettingsWindowManager userAspectRatioSettingsWindowManager2 = this.mUserAspectRatioSettingsLayout;
                if (userAspectRatioSettingsWindowManager2.updateCompatInfo(taskInfo, taskListener, showOnDisplay(userAspectRatioSettingsWindowManager2.mDisplayId))) {
                    return;
                }
                this.mUserAspectRatioSettingsLayout.release();
                this.mUserAspectRatioSettingsLayout = null;
                return;
            }
            this.mUserAspectRatioSettingsLayout.release();
            this.mUserAspectRatioSettingsLayout = null;
        }
        if (this.mIsInDesktopMode || zOverridesShowAppHandle || (orCreateDisplayContext = getOrCreateDisplayContext(taskInfo.displayId)) == null) {
            return;
        }
        UserAspectRatioSettingsWindowManager userAspectRatioSettingsWindowManagerCreateUserAspectRatioSettingsWindowManager = createUserAspectRatioSettingsWindowManager(orCreateDisplayContext, taskInfo, taskListener);
        if (userAspectRatioSettingsWindowManagerCreateUserAspectRatioSettingsWindowManager.createLayout(showOnDisplay(taskInfo.displayId))) {
            this.mUserAspectRatioSettingsLayout = userAspectRatioSettingsWindowManagerCreateUserAspectRatioSettingsWindowManager;
        }
    }

    public ReachabilityEduWindowManager createReachabilityEduWindowManager(Context context, TaskInfo taskInfo, ShellTaskOrganizer.TaskListener taskListener) {
        SyncTransactionQueue syncTransactionQueue = this.mSyncQueue;
        DisplayLayout displayLayout = this.mDisplayController.getDisplayLayout(taskInfo.displayId);
        CompatUIConfiguration compatUIConfiguration = this.mCompatUIConfiguration;
        ShellExecutor shellExecutor = this.mMainExecutor;
        CompatUIController$$ExternalSyntheticLambda8 compatUIController$$ExternalSyntheticLambda8 = new CompatUIController$$ExternalSyntheticLambda8();
        compatUIController$$ExternalSyntheticLambda8.f$0 = this;
        VarHandle.storeStoreFence();
        CompatUIController$$ExternalSyntheticLambda5 compatUIController$$ExternalSyntheticLambda5 = this.mDisappearTimeSupplier;
        ReachabilityEduWindowManager reachabilityEduWindowManager = new ReachabilityEduWindowManager(context, taskInfo, syncTransactionQueue, taskListener, displayLayout);
        reachabilityEduWindowManager.mNextHideTime = -1L;
        AppCompatTaskInfo appCompatTaskInfo = taskInfo.appCompatTaskInfo;
        reachabilityEduWindowManager.mIsLetterboxDoubleTapEnabled = appCompatTaskInfo.isLetterboxDoubleTapEnabled();
        reachabilityEduWindowManager.mLetterboxVerticalPosition = appCompatTaskInfo.topActivityLetterboxVerticalPosition;
        reachabilityEduWindowManager.mLetterboxHorizontalPosition = appCompatTaskInfo.topActivityLetterboxHorizontalPosition;
        reachabilityEduWindowManager.mTopActivityLetterboxWidth = appCompatTaskInfo.topActivityLetterboxWidth;
        reachabilityEduWindowManager.mTopActivityLetterboxHeight = appCompatTaskInfo.topActivityLetterboxHeight;
        reachabilityEduWindowManager.mCompatUIConfiguration = compatUIConfiguration;
        reachabilityEduWindowManager.mMainExecutor = shellExecutor;
        reachabilityEduWindowManager.mOnDismissCallback = compatUIController$$ExternalSyntheticLambda8;
        reachabilityEduWindowManager.mDisappearTimeSupplier = compatUIController$$ExternalSyntheticLambda5;
        VarHandle.storeStoreFence();
        return reachabilityEduWindowManager;
    }

    public RestartDialogWindowManager createRestartDialogWindowManager(Context context, TaskInfo taskInfo, ShellTaskOrganizer.TaskListener taskListener) {
        SyncTransactionQueue syncTransactionQueue = this.mSyncQueue;
        DisplayLayout displayLayout = this.mDisplayController.getDisplayLayout(taskInfo.displayId);
        Transitions transitions = (Transitions) this.mTransitionsLazy.get();
        CompatUIController$$ExternalSyntheticLambda1 compatUIController$$ExternalSyntheticLambda1 = new CompatUIController$$ExternalSyntheticLambda1(1);
        compatUIController$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        CompatUIController$$ExternalSyntheticLambda1 compatUIController$$ExternalSyntheticLambda12 = new CompatUIController$$ExternalSyntheticLambda1(2);
        compatUIController$$ExternalSyntheticLambda12.f$0 = this;
        VarHandle.storeStoreFence();
        return new RestartDialogWindowManager(context, taskInfo, syncTransactionQueue, taskListener, displayLayout, transitions, compatUIController$$ExternalSyntheticLambda1, compatUIController$$ExternalSyntheticLambda12, new DialogAnimationController(context, "RestartDialogWindowManager"), this.mCompatUIConfiguration);
    }

    public UserAspectRatioSettingsWindowManager createUserAspectRatioSettingsWindowManager(Context context, TaskInfo taskInfo, ShellTaskOrganizer.TaskListener taskListener) {
        SyncTransactionQueue syncTransactionQueue = this.mSyncQueue;
        DisplayLayout displayLayout = this.mDisplayController.getDisplayLayout(taskInfo.displayId);
        CompatUIHintsState compatUIHintsState = this.mCompatUIHintsState;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        ShellExecutor shellExecutor = this.mMainExecutor;
        CompatUIController$$ExternalSyntheticLambda5 compatUIController$$ExternalSyntheticLambda5 = this.mDisappearTimeSupplier;
        CompatUIController$$ExternalSyntheticLambda0 compatUIController$$ExternalSyntheticLambda0 = new CompatUIController$$ExternalSyntheticLambda0();
        compatUIController$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        CompatUIController$$ExternalSyntheticLambda1 compatUIController$$ExternalSyntheticLambda1 = new CompatUIController$$ExternalSyntheticLambda1(0);
        compatUIController$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        UserAspectRatioSettingsWindowManager userAspectRatioSettingsWindowManager = new UserAspectRatioSettingsWindowManager(context, taskInfo, syncTransactionQueue, taskListener, displayLayout);
        userAspectRatioSettingsWindowManager.mNextButtonHideTimeMs = -1L;
        userAspectRatioSettingsWindowManager.mLayoutBounds = new Rect();
        userAspectRatioSettingsWindowManager.mShellExecutor = shellExecutor;
        userAspectRatioSettingsWindowManager.mUserAspectRatioButtonShownChecker = compatUIController$$ExternalSyntheticLambda0;
        userAspectRatioSettingsWindowManager.mUserAspectRatioButtonStateConsumer = compatUIController$$ExternalSyntheticLambda1;
        userAspectRatioSettingsWindowManager.mHasUserAspectRatioSettingsButton = userAspectRatioSettingsWindowManager.shouldShowUserAspectRatioSettingsButton(taskInfo.appCompatTaskInfo, taskInfo.baseIntent);
        userAspectRatioSettingsWindowManager.mCompatUIHintsState = compatUIHintsState;
        userAspectRatioSettingsWindowManager.mOnButtonClicked = anonymousClass2;
        userAspectRatioSettingsWindowManager.mDisappearTimeSupplier = compatUIController$$ExternalSyntheticLambda5;
        VarHandle.storeStoreFence();
        return userAspectRatioSettingsWindowManager;
    }

    public final void forAllLayouts(Predicate predicate, Consumer consumer) {
        for (int i = 0; i < this.mActiveCompatLayouts.size(); i++) {
            CompatUIWindowManager compatUIWindowManager = (CompatUIWindowManager) this.mActiveCompatLayouts.get(this.mActiveCompatLayouts.keyAt(i));
            if (compatUIWindowManager != null && predicate.test(compatUIWindowManager)) {
                consumer.accept(compatUIWindowManager);
            }
        }
        LetterboxEduWindowManager letterboxEduWindowManager = this.mActiveLetterboxEduLayout;
        if (letterboxEduWindowManager != null && predicate.test(letterboxEduWindowManager)) {
            consumer.accept(this.mActiveLetterboxEduLayout);
        }
        for (int i2 = 0; i2 < this.mTaskIdToRestartDialogWindowManagerMap.size(); i2++) {
            RestartDialogWindowManager restartDialogWindowManager = (RestartDialogWindowManager) this.mTaskIdToRestartDialogWindowManagerMap.get(this.mTaskIdToRestartDialogWindowManagerMap.keyAt(i2));
            if (restartDialogWindowManager != null && predicate.test(restartDialogWindowManager)) {
                consumer.accept(restartDialogWindowManager);
            }
        }
        ReachabilityEduWindowManager reachabilityEduWindowManager = this.mActiveReachabilityEduLayout;
        if (reachabilityEduWindowManager != null && predicate.test(reachabilityEduWindowManager)) {
            consumer.accept(this.mActiveReachabilityEduLayout);
        }
        UserAspectRatioSettingsWindowManager userAspectRatioSettingsWindowManager = this.mUserAspectRatioSettingsLayout;
        if (userAspectRatioSettingsWindowManager == null || !predicate.test(userAspectRatioSettingsWindowManager)) {
            return;
        }
        consumer.accept(this.mUserAspectRatioSettingsLayout);
    }

    public final Context getOrCreateDisplayContext(int i) {
        if (i == 0) {
            return this.mContext;
        }
        WeakReference weakReference = (WeakReference) this.mDisplayContextCache.get(i);
        Context context = weakReference != null ? (Context) weakReference.get() : null;
        if (context == null) {
            Display display = ((DisplayManager) this.mContext.getSystemService(DisplayManager.class)).getDisplay(i);
            if (display != null) {
                Context contextCreateDisplayContext = this.mContext.createDisplayContext(display);
                this.mDisplayContextCache.put(i, new WeakReference(contextCreateDisplayContext));
                return contextCreateDisplayContext;
            }
            InvocationLightsView$$ExternalSyntheticOutline0.m(i, "Cannot get context for display ", "CompatUIController");
        }
        return context;
    }

    /* JADX WARN: Removed duplicated region for block: B:116:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0261  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0167  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void onCompatInfoChanged(com.android.wm.shell.compatui.api.CompatUIInfo r11) {
        /*
            Method dump skipped, instruction units count: 675
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.compatui.CompatUIController.onCompatInfoChanged(com.android.wm.shell.compatui.api.CompatUIInfo):void");
    }

    @Override // com.android.wm.shell.common.DisplayController.OnDisplaysChangedListener
    public final void onDisplayAdded(int i) {
        PerDisplayOnInsetsChangedListener perDisplayOnInsetsChangedListener = new PerDisplayOnInsetsChangedListener();
        perDisplayOnInsetsChangedListener.this$0 = this;
        perDisplayOnInsetsChangedListener.mInsetsState = new InsetsState();
        perDisplayOnInsetsChangedListener.mDisplayId = i;
        VarHandle.storeStoreFence();
        this.mDisplayInsetsController.addInsetsChangedListener(i, perDisplayOnInsetsChangedListener);
        this.mOnInsetsChangedListeners.put(i, perDisplayOnInsetsChangedListener);
    }

    @Override // com.android.wm.shell.common.DisplayController.OnDisplaysChangedListener
    public final void onDisplayConfigurationChanged(int i, Configuration configuration) {
        DisplayLayout displayLayout = this.mDisplayController.getDisplayLayout(i);
        CompatUIController$$ExternalSyntheticLambda13 compatUIController$$ExternalSyntheticLambda13 = new CompatUIController$$ExternalSyntheticLambda13(1);
        compatUIController$$ExternalSyntheticLambda13.f$0 = displayLayout;
        VarHandle.storeStoreFence();
        CompatUIController$$ExternalSyntheticLambda12 compatUIController$$ExternalSyntheticLambda12 = new CompatUIController$$ExternalSyntheticLambda12();
        compatUIController$$ExternalSyntheticLambda12.f$0 = i;
        VarHandle.storeStoreFence();
        forAllLayouts(compatUIController$$ExternalSyntheticLambda12, compatUIController$$ExternalSyntheticLambda13);
    }

    @Override // com.android.wm.shell.common.DisplayController.OnDisplaysChangedListener
    public final void onDisplayRemoved(int i) {
        this.mDisplayContextCache.remove(i);
        PerDisplayOnInsetsChangedListener perDisplayOnInsetsChangedListener = (PerDisplayOnInsetsChangedListener) this.mOnInsetsChangedListeners.get(i);
        if (perDisplayOnInsetsChangedListener != null) {
            perDisplayOnInsetsChangedListener.this$0.mDisplayInsetsController.removeInsetsChangedListener(perDisplayOnInsetsChangedListener.mDisplayId, perDisplayOnInsetsChangedListener);
            this.mOnInsetsChangedListeners.remove(i);
        }
        ArrayList arrayList = new ArrayList();
        CompatUIController$$ExternalSyntheticLambda13 compatUIController$$ExternalSyntheticLambda13 = new CompatUIController$$ExternalSyntheticLambda13(0);
        compatUIController$$ExternalSyntheticLambda13.f$0 = arrayList;
        VarHandle.storeStoreFence();
        CompatUIController$$ExternalSyntheticLambda12 compatUIController$$ExternalSyntheticLambda12 = new CompatUIController$$ExternalSyntheticLambda12();
        compatUIController$$ExternalSyntheticLambda12.f$0 = i;
        VarHandle.storeStoreFence();
        forAllLayouts(compatUIController$$ExternalSyntheticLambda12, compatUIController$$ExternalSyntheticLambda13);
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            removeLayouts(((Integer) arrayList.get(size)).intValue());
        }
    }

    @Override // com.android.wm.shell.common.DisplayImeController.ImePositionProcessor
    public final void onImeVisibilityChanged(int i, boolean z) {
        if (z) {
            ((ArraySet) this.mDisplaysWithIme).add(Integer.valueOf(i));
        } else {
            ((ArraySet) this.mDisplaysWithIme).remove(Integer.valueOf(i));
        }
        CompatUIController$$ExternalSyntheticLambda11 compatUIController$$ExternalSyntheticLambda11 = new CompatUIController$$ExternalSyntheticLambda11();
        compatUIController$$ExternalSyntheticLambda11.f$0 = this;
        compatUIController$$ExternalSyntheticLambda11.f$1 = i;
        VarHandle.storeStoreFence();
        CompatUIController$$ExternalSyntheticLambda12 compatUIController$$ExternalSyntheticLambda12 = new CompatUIController$$ExternalSyntheticLambda12();
        compatUIController$$ExternalSyntheticLambda12.f$0 = i;
        VarHandle.storeStoreFence();
        forAllLayouts(compatUIController$$ExternalSyntheticLambda12, compatUIController$$ExternalSyntheticLambda11);
    }

    @Override // com.android.wm.shell.sysui.KeyguardChangeListener
    public final void onKeyguardVisibilityChanged(boolean z, boolean z2, boolean z3) {
        this.mKeyguardShowing = z;
        CompatUIController$$ExternalSyntheticLambda1 compatUIController$$ExternalSyntheticLambda1 = new CompatUIController$$ExternalSyntheticLambda1(4);
        compatUIController$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        forAllLayouts(new CompatUIController$$ExternalSyntheticLambda10(), compatUIController$$ExternalSyntheticLambda1);
    }

    public final void onRestartButtonClicked(Pair pair) {
        CompatUIConfiguration compatUIConfiguration = this.mCompatUIConfiguration;
        if (compatUIConfiguration.mIsRestartDialogOverrideEnabled || (compatUIConfiguration.mIsRestartDialogEnabled && compatUIConfiguration.mIsLetterboxRestartDialogAllowed)) {
            TaskInfo taskInfo = (TaskInfo) pair.first;
            SharedPreferences sharedPreferences = compatUIConfiguration.mCompatUISharedPreferences;
            int i = taskInfo.userId;
            if (!sharedPreferences.getBoolean(taskInfo.topActivity.getPackageName() + "@" + i, false)) {
                this.mSetOfTaskIdsShowingRestartDialog.add(Integer.valueOf(((TaskInfo) pair.first).taskId));
                onCompatInfoChanged(new CompatUIInfo((TaskInfo) pair.first, (ShellTaskOrganizer.TaskListener) pair.second));
                return;
            }
        }
        this.mCallback.accept(new CompatUIEvents.SizeCompatRestartButtonClicked(((TaskInfo) pair.first).taskId));
    }

    public void removeLayouts(int i) {
        CompatUIWindowManager compatUIWindowManager = (CompatUIWindowManager) this.mActiveCompatLayouts.get(i);
        if (compatUIWindowManager != null) {
            compatUIWindowManager.release();
            this.mActiveCompatLayouts.remove(i);
        }
        removeLetterboxEdu(i);
        RestartDialogWindowManager restartDialogWindowManager = (RestartDialogWindowManager) this.mTaskIdToRestartDialogWindowManagerMap.get(i);
        if (restartDialogWindowManager != null) {
            restartDialogWindowManager.release();
            this.mTaskIdToRestartDialogWindowManagerMap.remove(i);
            this.mSetOfTaskIdsShowingRestartDialog.remove(Integer.valueOf(i));
        }
        ReachabilityEduWindowManager reachabilityEduWindowManager = this.mActiveReachabilityEduLayout;
        if (reachabilityEduWindowManager != null && reachabilityEduWindowManager.mTaskId == i) {
            reachabilityEduWindowManager.release();
            this.mActiveReachabilityEduLayout = null;
        }
        UserAspectRatioSettingsWindowManager userAspectRatioSettingsWindowManager = this.mUserAspectRatioSettingsLayout;
        if (userAspectRatioSettingsWindowManager == null || userAspectRatioSettingsWindowManager.mTaskId != i) {
            return;
        }
        userAspectRatioSettingsWindowManager.release();
        this.mUserAspectRatioSettingsLayout = null;
    }

    public void removeLetterboxEdu(int i) {
        LetterboxEduWindowManager letterboxEduWindowManager = this.mActiveLetterboxEduLayout;
        if (letterboxEduWindowManager != null) {
            if (letterboxEduWindowManager.mTaskId == i || this.mIsInDesktopMode) {
                letterboxEduWindowManager.release();
                this.mActiveLetterboxEduLayout = null;
            }
        }
    }

    public final boolean showOnDisplay(int i) {
        if (this.mKeyguardShowing) {
            return false;
        }
        return !((ArraySet) this.mDisplaysWithIme).contains(Integer.valueOf(i));
    }
}
