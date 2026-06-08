package com.android.systemui.wmshell;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Rect;
import android.os.Build;
import android.os.Parcelable;
import android.os.UserHandle;
import android.util.Log;
import com.android.app.displaylib.PerDisplayRepository;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.keyguard.KeyguardUpdateMonitorCallback;
import com.android.systemui.CoreStartable;
import com.android.systemui.communal.ui.viewmodel.CommunalTransitionViewModel;
import com.android.systemui.keyguard.KeyguardUnlockAnimationController;
import com.android.systemui.keyguard.KeyguardViewMediator;
import com.android.systemui.keyguard.ScreenLifecycle;
import com.android.systemui.keyguard.WakefulnessLifecycle;
import com.android.systemui.model.SysUiState;
import com.android.systemui.model.SysUiStateImpl;
import com.android.systemui.notetask.NoteTaskInitializer;
import com.android.systemui.settings.DisplayTracker;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.settings.UserTrackerImpl;
import com.android.systemui.statusbar.CommandQueue;
import com.android.systemui.statusbar.commandline.Command;
import com.android.systemui.statusbar.commandline.CommandRegistry;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.android.systemui.util.kotlin.JavaAdapter;
import com.android.wm.shell.common.HandlerExecutor;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.desktopmode.DesktopTasksController;
import com.android.wm.shell.desktopmode.DesktopTasksController$DesktopModeImpl$moveFocusedTaskToDesktop$1;
import com.android.wm.shell.desktopmode.DesktopTasksController$DesktopModeImpl$moveFocusedTaskToStageSplit$1;
import com.android.wm.shell.desktopmode.data.DesktopRepository;
import com.android.wm.shell.onehanded.OneHanded;
import com.android.wm.shell.onehanded.OneHandedController;
import com.android.wm.shell.onehanded.OneHandedController$$ExternalSyntheticLambda7;
import com.android.wm.shell.onehanded.OneHandedController$OneHandedImpl$$ExternalSyntheticLambda0;
import com.android.wm.shell.onehanded.OneHandedController$OneHandedImpl$$ExternalSyntheticLambda1;
import com.android.wm.shell.onehanded.OneHandedController$OneHandedImpl$$ExternalSyntheticLambda3;
import com.android.wm.shell.onehanded.OneHandedTransitionCallback;
import com.android.wm.shell.pip.Pip;
import com.android.wm.shell.pip.PipTransitionController;
import com.android.wm.shell.recents.RecentTasks;
import com.android.wm.shell.recents.RecentTasksController;
import com.android.wm.shell.recents.RecentTasksController$RecentTasksImpl$$ExternalSyntheticLambda0;
import com.android.wm.shell.shared.desktopmode.DesktopModeTransitionSource;
import com.android.wm.shell.splitscreen.SplitScreen;
import com.android.wm.shell.splitscreen.SplitScreenController;
import com.android.wm.shell.splitscreen.SplitScreenController$$ExternalSyntheticLambda7;
import com.android.wm.shell.splitscreen.SplitScreenController$SplitScreenImpl$$ExternalSyntheticLambda3;
import com.android.wm.shell.splitscreen.SplitScreenController$SplitScreenImpl$$ExternalSyntheticLambda5;
import com.android.wm.shell.sysui.ShellInterface;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class WMShell implements CoreStartable, CommandQueue.Callbacks {
    public final CommandQueue mCommandQueue;
    public final CommandRegistry mCommandRegistry;
    public final CommunalTransitionViewModel mCommunalTransitionViewModel;
    public final ConfigurationController mConfigurationController;
    public final AnonymousClass1 mConfigurationListener;
    public final Context mContext;
    public final Optional mDesktopModeOptional;
    public final DisplayTracker mDisplayTracker;
    public final JavaAdapter mJavaAdapter;
    public final AnonymousClass2 mKeyguardStateCallback;
    public final KeyguardStateController mKeyguardStateController;
    public final KeyguardUpdateMonitor mKeyguardUpdateMonitor;
    public final KeyguardUpdateMonitorCallback mKeyguardUpdateMonitorCallback;
    public final NoteTaskInitializer mNoteTaskInitializer;
    public final Optional mOneHandedOptional;
    public final PerDisplayRepository mPerDisplaySysUiStateRepository;
    public final Optional mPipOptional;
    public final Optional mRecentTasksOptional;
    public final ScreenLifecycle mScreenLifecycle;
    public final ShellInterface mShell;
    public final AnonymousClass5 mShellCommand;
    public final Optional mSplitScreenOptional;
    public final Executor mSysUiMainExecutor;
    public final SysUiState mSysUiState;
    public final UserTracker.Callback mUserChangedCallback;
    public final UserTracker mUserTracker;
    public final WakefulnessLifecycle mWakefulnessLifecycle;
    public AnonymousClass13 mWakefulnessObserver;

    /* JADX INFO: renamed from: com.android.systemui.wmshell.WMShell$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements ConfigurationController.ConfigurationListener {
        public /* synthetic */ WMShell this$0;

        @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
        public final void onConfigChanged(Configuration configuration) {
            this.this$0.mShell.onConfigurationChanged(configuration);
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.wmshell.WMShell$10, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass10 {
        public /* synthetic */ WMShell this$0;
    }

    /* JADX INFO: renamed from: com.android.systemui.wmshell.WMShell$11, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass11 implements OneHandedTransitionCallback {
        public /* synthetic */ WMShell this$0;

        @Override // com.android.wm.shell.onehanded.OneHandedTransitionCallback
        public final void onStartFinished(Rect rect) {
            Executor executor = this.this$0.mSysUiMainExecutor;
            WMShell$11$$ExternalSyntheticLambda0 wMShell$11$$ExternalSyntheticLambda0 = new WMShell$11$$ExternalSyntheticLambda0(1);
            wMShell$11$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            executor.execute(wMShell$11$$ExternalSyntheticLambda0);
        }

        @Override // com.android.wm.shell.onehanded.OneHandedTransitionCallback
        public final void onStartTransition() {
            Executor executor = this.this$0.mSysUiMainExecutor;
            WMShell$11$$ExternalSyntheticLambda0 wMShell$11$$ExternalSyntheticLambda0 = new WMShell$11$$ExternalSyntheticLambda0(2);
            wMShell$11$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            executor.execute(wMShell$11$$ExternalSyntheticLambda0);
        }

        @Override // com.android.wm.shell.onehanded.OneHandedTransitionCallback
        public final void onStopFinished(Rect rect) {
            Executor executor = this.this$0.mSysUiMainExecutor;
            WMShell$11$$ExternalSyntheticLambda0 wMShell$11$$ExternalSyntheticLambda0 = new WMShell$11$$ExternalSyntheticLambda0(0);
            wMShell$11$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            executor.execute(wMShell$11$$ExternalSyntheticLambda0);
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.wmshell.WMShell$13, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass13 implements WakefulnessLifecycle.Observer {
        public /* synthetic */ OneHanded val$oneHanded;

        @Override // com.android.systemui.keyguard.WakefulnessLifecycle.Observer
        public final void onFinishedWakingUp() {
            OneHandedController.OneHandedImpl oneHandedImpl = (OneHandedController.OneHandedImpl) this.val$oneHanded;
            ShellExecutor shellExecutor = oneHandedImpl.this$0.mMainExecutor;
            OneHandedController$OneHandedImpl$$ExternalSyntheticLambda3 oneHandedController$OneHandedImpl$$ExternalSyntheticLambda3 = new OneHandedController$OneHandedImpl$$ExternalSyntheticLambda3();
            oneHandedController$OneHandedImpl$$ExternalSyntheticLambda3.f$0 = oneHandedImpl;
            oneHandedController$OneHandedImpl$$ExternalSyntheticLambda3.f$1 = false;
            VarHandle.storeStoreFence();
            ((HandlerExecutor) shellExecutor).execute(oneHandedController$OneHandedImpl$$ExternalSyntheticLambda3);
        }

        @Override // com.android.systemui.keyguard.WakefulnessLifecycle.Observer
        public final void onStartedGoingToSleep() {
            OneHandedController.OneHandedImpl oneHandedImpl = (OneHandedController.OneHandedImpl) this.val$oneHanded;
            OneHandedController oneHandedController = oneHandedImpl.this$0;
            ShellExecutor shellExecutor = oneHandedController.mMainExecutor;
            OneHandedController$$ExternalSyntheticLambda7 oneHandedController$$ExternalSyntheticLambda7 = new OneHandedController$$ExternalSyntheticLambda7(8);
            oneHandedController$$ExternalSyntheticLambda7.f$0 = oneHandedImpl;
            VarHandle.storeStoreFence();
            ((HandlerExecutor) shellExecutor).execute(oneHandedController$$ExternalSyntheticLambda7);
            ShellExecutor shellExecutor2 = oneHandedController.mMainExecutor;
            OneHandedController$OneHandedImpl$$ExternalSyntheticLambda3 oneHandedController$OneHandedImpl$$ExternalSyntheticLambda3 = new OneHandedController$OneHandedImpl$$ExternalSyntheticLambda3();
            oneHandedController$OneHandedImpl$$ExternalSyntheticLambda3.f$0 = oneHandedImpl;
            oneHandedController$OneHandedImpl$$ExternalSyntheticLambda3.f$1 = true;
            VarHandle.storeStoreFence();
            ((HandlerExecutor) shellExecutor2).execute(oneHandedController$OneHandedImpl$$ExternalSyntheticLambda3);
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.wmshell.WMShell$14, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass14 implements ScreenLifecycle.Observer {
        public /* synthetic */ OneHanded val$oneHanded;

        @Override // com.android.systemui.keyguard.ScreenLifecycle.Observer
        public final void onScreenTurningOff() {
            OneHandedController.OneHandedImpl oneHandedImpl = (OneHandedController.OneHandedImpl) this.val$oneHanded;
            ShellExecutor shellExecutor = oneHandedImpl.this$0.mMainExecutor;
            OneHandedController$OneHandedImpl$$ExternalSyntheticLambda0 oneHandedController$OneHandedImpl$$ExternalSyntheticLambda0 = new OneHandedController$OneHandedImpl$$ExternalSyntheticLambda0();
            oneHandedController$OneHandedImpl$$ExternalSyntheticLambda0.f$0 = oneHandedImpl;
            oneHandedController$OneHandedImpl$$ExternalSyntheticLambda0.f$1 = 7;
            VarHandle.storeStoreFence();
            ((HandlerExecutor) shellExecutor).execute(oneHandedController$OneHandedImpl$$ExternalSyntheticLambda0);
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.wmshell.WMShell$15, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass15 implements CommandQueue.Callbacks {
        public /* synthetic */ WMShell this$0;
        public /* synthetic */ OneHanded val$oneHanded;

        @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
        public final void onCameraLaunchGestureDetected(int i) {
            OneHandedController.OneHandedImpl oneHandedImpl = (OneHandedController.OneHandedImpl) this.val$oneHanded;
            ShellExecutor shellExecutor = oneHandedImpl.this$0.mMainExecutor;
            OneHandedController$$ExternalSyntheticLambda7 oneHandedController$$ExternalSyntheticLambda7 = new OneHandedController$$ExternalSyntheticLambda7(8);
            oneHandedController$$ExternalSyntheticLambda7.f$0 = oneHandedImpl;
            VarHandle.storeStoreFence();
            ((HandlerExecutor) shellExecutor).execute(oneHandedController$$ExternalSyntheticLambda7);
        }

        @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
        public final void setImeWindowStatus(int i, int i2, int i3, boolean z) {
            this.this$0.mDisplayTracker.getClass();
            if (i != 0 || (i2 & 2) == 0) {
                return;
            }
            OneHandedController.OneHandedImpl oneHandedImpl = (OneHandedController.OneHandedImpl) this.val$oneHanded;
            ShellExecutor shellExecutor = oneHandedImpl.this$0.mMainExecutor;
            OneHandedController$OneHandedImpl$$ExternalSyntheticLambda0 oneHandedController$OneHandedImpl$$ExternalSyntheticLambda0 = new OneHandedController$OneHandedImpl$$ExternalSyntheticLambda0();
            oneHandedController$OneHandedImpl$$ExternalSyntheticLambda0.f$0 = oneHandedImpl;
            oneHandedController$OneHandedImpl$$ExternalSyntheticLambda0.f$1 = 3;
            VarHandle.storeStoreFence();
            ((HandlerExecutor) shellExecutor).execute(oneHandedController$OneHandedImpl$$ExternalSyntheticLambda0);
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.wmshell.WMShell$18, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass18 implements CommandQueue.Callbacks {
        public /* synthetic */ DesktopTasksController.DesktopModeImpl val$desktopMode;

        @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
        public final void moveFocusedTaskToDesktop(int i) {
            DesktopTasksController.DesktopModeImpl desktopModeImpl = this.val$desktopMode;
            Parcelable.Creator creator = DesktopModeTransitionSource.CREATOR;
            DesktopTasksController desktopTasksController = desktopModeImpl.this$0;
            DesktopTasksController.logV$4("moveFocusedTaskToDesktop", new Object[0]);
            ShellExecutor shellExecutor = desktopTasksController.mainExecutor;
            DesktopTasksController$DesktopModeImpl$moveFocusedTaskToDesktop$1 desktopTasksController$DesktopModeImpl$moveFocusedTaskToDesktop$1 = new DesktopTasksController$DesktopModeImpl$moveFocusedTaskToDesktop$1(0);
            desktopTasksController$DesktopModeImpl$moveFocusedTaskToDesktop$1.this$0 = desktopTasksController;
            desktopTasksController$DesktopModeImpl$moveFocusedTaskToDesktop$1.$displayId = i;
            VarHandle.storeStoreFence();
            ((HandlerExecutor) shellExecutor).execute(desktopTasksController$DesktopModeImpl$moveFocusedTaskToDesktop$1);
        }

        @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
        public final void moveFocusedTaskToFullscreen(int i) {
            DesktopTasksController.DesktopModeImpl desktopModeImpl = this.val$desktopMode;
            Parcelable.Creator creator = DesktopModeTransitionSource.CREATOR;
            DesktopTasksController desktopTasksController = desktopModeImpl.this$0;
            DesktopTasksController.logV$4("moveFocusedTaskToFullscreen", new Object[0]);
            ShellExecutor shellExecutor = desktopTasksController.mainExecutor;
            DesktopTasksController$DesktopModeImpl$moveFocusedTaskToDesktop$1 desktopTasksController$DesktopModeImpl$moveFocusedTaskToDesktop$1 = new DesktopTasksController$DesktopModeImpl$moveFocusedTaskToDesktop$1(1);
            desktopTasksController$DesktopModeImpl$moveFocusedTaskToDesktop$1.this$0 = desktopTasksController;
            desktopTasksController$DesktopModeImpl$moveFocusedTaskToDesktop$1.$displayId = i;
            VarHandle.storeStoreFence();
            ((HandlerExecutor) shellExecutor).execute(desktopTasksController$DesktopModeImpl$moveFocusedTaskToDesktop$1);
        }

        @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
        public final void moveFocusedTaskToStageSplit(int i, boolean z) {
            DesktopTasksController desktopTasksController = this.val$desktopMode.this$0;
            DesktopTasksController.logV$4("moveFocusedTaskToStageSplit", new Object[0]);
            ShellExecutor shellExecutor = desktopTasksController.mainExecutor;
            DesktopTasksController$DesktopModeImpl$moveFocusedTaskToStageSplit$1 desktopTasksController$DesktopModeImpl$moveFocusedTaskToStageSplit$1 = new DesktopTasksController$DesktopModeImpl$moveFocusedTaskToStageSplit$1();
            desktopTasksController$DesktopModeImpl$moveFocusedTaskToStageSplit$1.this$0 = desktopTasksController;
            desktopTasksController$DesktopModeImpl$moveFocusedTaskToStageSplit$1.$displayId = i;
            desktopTasksController$DesktopModeImpl$moveFocusedTaskToStageSplit$1.$leftOrTop = z;
            VarHandle.storeStoreFence();
            ((HandlerExecutor) shellExecutor).execute(desktopTasksController$DesktopModeImpl$moveFocusedTaskToStageSplit$1);
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.wmshell.WMShell$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements KeyguardStateController.Callback {
        public /* synthetic */ WMShell this$0;

        @Override // com.android.systemui.statusbar.policy.KeyguardStateController.Callback
        public final void onKeyguardShowingChanged() {
            WMShell wMShell = this.this$0;
            ShellInterface shellInterface = wMShell.mShell;
            KeyguardStateControllerImpl keyguardStateControllerImpl = (KeyguardStateControllerImpl) wMShell.mKeyguardStateController;
            shellInterface.onKeyguardVisibilityChanged(keyguardStateControllerImpl.mShowing, keyguardStateControllerImpl.mOccluded, ((KeyguardViewMediator) ((KeyguardUnlockAnimationController) keyguardStateControllerImpl.mUnlockAnimationControllerLazy.get()).keyguardViewMediator.get()).mSurfaceBehindRemoteAnimationRunning);
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.wmshell.WMShell$3, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass3 extends KeyguardUpdateMonitorCallback {
        public /* synthetic */ WMShell this$0;

        @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
        public final void onKeyguardDismissAnimationFinished() {
            this.this$0.mShell.onKeyguardDismissAnimationFinished();
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.wmshell.WMShell$4, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass4 implements UserTracker.Callback {
        public /* synthetic */ WMShell this$0;

        @Override // com.android.systemui.settings.UserTracker.Callback
        public final void onProfilesChanged(List list) {
            this.this$0.mShell.onUserProfilesChanged(list);
        }

        @Override // com.android.systemui.settings.UserTracker.Callback
        public final void onUserChanged(int i, Context context) {
            this.this$0.mShell.onUserChanged(i, context);
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.wmshell.WMShell$5, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass5 implements Command {
        public /* synthetic */ WMShell this$0;

        @Override // com.android.systemui.statusbar.commandline.Command
        public final void execute(PrintWriter printWriter, List list) {
            ArrayList arrayList = new ArrayList(list);
            arrayList.add(0, "WMShell");
            Log.d("WMShell", "Command with args: " + String.join(", ", arrayList));
            if (this.this$0.mShell.handleCommand(printWriter, (String[]) arrayList.toArray(new String[0]))) {
                return;
            }
            printWriter.println("Invalid wm shell command: " + String.join(", ", list));
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.wmshell.WMShell$6, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass6 implements CommandQueue.Callbacks {
        public /* synthetic */ Pip val$pip;

        @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
        public final void showPictureInPictureMenu() {
            this.val$pip.showPictureInPictureMenu();
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.wmshell.WMShell$8, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass8 implements WakefulnessLifecycle.Observer {
        public /* synthetic */ SplitScreen val$splitScreen;

        @Override // com.android.systemui.keyguard.WakefulnessLifecycle.Observer
        public final void onStartedGoingToSleep() {
            SplitScreenController splitScreenController = ((SplitScreenController.SplitScreenImpl) this.val$splitScreen).this$0;
            ShellExecutor shellExecutor = splitScreenController.mMainExecutor;
            SplitScreenController$$ExternalSyntheticLambda7 splitScreenController$$ExternalSyntheticLambda7 = new SplitScreenController$$ExternalSyntheticLambda7(2);
            splitScreenController$$ExternalSyntheticLambda7.f$0 = splitScreenController;
            VarHandle.storeStoreFence();
            ((HandlerExecutor) shellExecutor).execute(splitScreenController$$ExternalSyntheticLambda7);
        }

        @Override // com.android.systemui.keyguard.WakefulnessLifecycle.Observer
        public final void onStartedWakingUp() {
            SplitScreenController splitScreenController = ((SplitScreenController.SplitScreenImpl) this.val$splitScreen).this$0;
            ShellExecutor shellExecutor = splitScreenController.mMainExecutor;
            SplitScreenController$$ExternalSyntheticLambda7 splitScreenController$$ExternalSyntheticLambda7 = new SplitScreenController$$ExternalSyntheticLambda7(1);
            splitScreenController$$ExternalSyntheticLambda7.f$0 = splitScreenController;
            VarHandle.storeStoreFence();
            ((HandlerExecutor) shellExecutor).execute(splitScreenController$$ExternalSyntheticLambda7);
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.wmshell.WMShell$9, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass9 implements CommandQueue.Callbacks {
        public /* synthetic */ SplitScreen val$splitScreen;

        @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
        public final void moveFocusedTaskToFullscreen(int i) {
            SplitScreenController splitScreenController = ((SplitScreenController.SplitScreenImpl) this.val$splitScreen).this$0;
            ShellExecutor shellExecutor = splitScreenController.mMainExecutor;
            SplitScreenController$$ExternalSyntheticLambda7 splitScreenController$$ExternalSyntheticLambda7 = new SplitScreenController$$ExternalSyntheticLambda7(3);
            splitScreenController$$ExternalSyntheticLambda7.f$0 = splitScreenController;
            VarHandle.storeStoreFence();
            ((HandlerExecutor) shellExecutor).execute(splitScreenController$$ExternalSyntheticLambda7);
        }

        @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
        public final void setSplitscreenFocus(boolean z) {
            SplitScreenController.SplitScreenImpl splitScreenImpl = (SplitScreenController.SplitScreenImpl) this.val$splitScreen;
            ShellExecutor shellExecutor = splitScreenImpl.this$0.mMainExecutor;
            SplitScreenController$SplitScreenImpl$$ExternalSyntheticLambda5 splitScreenController$SplitScreenImpl$$ExternalSyntheticLambda5 = new SplitScreenController$SplitScreenImpl$$ExternalSyntheticLambda5();
            splitScreenController$SplitScreenImpl$$ExternalSyntheticLambda5.f$0 = splitScreenImpl;
            splitScreenController$SplitScreenImpl$$ExternalSyntheticLambda5.f$1 = z;
            VarHandle.storeStoreFence();
            ((HandlerExecutor) shellExecutor).execute(splitScreenController$SplitScreenImpl$$ExternalSyntheticLambda5);
        }
    }

    public WMShell(Context context, ShellInterface shellInterface, Optional optional, Optional optional2, Optional optional3, Optional optional4, Optional optional5, CommandQueue commandQueue, CommandRegistry commandRegistry, ConfigurationController configurationController, KeyguardStateController keyguardStateController, KeyguardUpdateMonitor keyguardUpdateMonitor, ScreenLifecycle screenLifecycle, SysUiState sysUiState, WakefulnessLifecycle wakefulnessLifecycle, UserTracker userTracker, DisplayTracker displayTracker, NoteTaskInitializer noteTaskInitializer, CommunalTransitionViewModel communalTransitionViewModel, JavaAdapter javaAdapter, Executor executor, PerDisplayRepository perDisplayRepository) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mConfigurationListener = anonymousClass1;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        this.mKeyguardStateCallback = anonymousClass2;
        AnonymousClass3 anonymousClass3 = new AnonymousClass3();
        anonymousClass3.this$0 = this;
        VarHandle.storeStoreFence();
        this.mKeyguardUpdateMonitorCallback = anonymousClass3;
        AnonymousClass4 anonymousClass4 = new AnonymousClass4();
        anonymousClass4.this$0 = this;
        VarHandle.storeStoreFence();
        this.mUserChangedCallback = anonymousClass4;
        AnonymousClass5 anonymousClass5 = new AnonymousClass5();
        anonymousClass5.this$0 = this;
        VarHandle.storeStoreFence();
        this.mShellCommand = anonymousClass5;
        this.mContext = context;
        this.mShell = shellInterface;
        this.mCommandQueue = commandQueue;
        this.mCommandRegistry = commandRegistry;
        this.mConfigurationController = configurationController;
        this.mKeyguardStateController = keyguardStateController;
        this.mKeyguardUpdateMonitor = keyguardUpdateMonitor;
        this.mScreenLifecycle = screenLifecycle;
        this.mSysUiState = sysUiState;
        this.mPipOptional = optional;
        this.mSplitScreenOptional = optional2;
        this.mOneHandedOptional = optional3;
        this.mDesktopModeOptional = optional4;
        this.mRecentTasksOptional = optional5;
        this.mWakefulnessLifecycle = wakefulnessLifecycle;
        this.mUserTracker = userTracker;
        this.mDisplayTracker = displayTracker;
        this.mNoteTaskInitializer = noteTaskInitializer;
        this.mCommunalTransitionViewModel = communalTransitionViewModel;
        this.mJavaAdapter = javaAdapter;
        this.mSysUiMainExecutor = executor;
        this.mPerDisplaySysUiStateRepository = perDisplayRepository;
    }

    @Override // com.android.systemui.CoreStartable, com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        Log.d("WMShell", "Dumping with args: " + String.join(", ", strArr));
        if (strArr[0].equals("dependency")) {
            strArr = (String[]) Arrays.copyOfRange(strArr, 1, strArr.length);
        }
        ShellInterface shellInterface = this.mShell;
        if (shellInterface.handleCommand(printWriter, strArr)) {
            return;
        }
        shellInterface.dump(printWriter);
    }

    public void initOneHanded(OneHanded oneHanded) {
        AnonymousClass11 anonymousClass11 = new AnonymousClass11();
        anonymousClass11.this$0 = this;
        VarHandle.storeStoreFence();
        OneHandedController.OneHandedImpl oneHandedImpl = (OneHandedController.OneHandedImpl) oneHanded;
        ShellExecutor shellExecutor = oneHandedImpl.this$0.mMainExecutor;
        OneHandedController$OneHandedImpl$$ExternalSyntheticLambda1 oneHandedController$OneHandedImpl$$ExternalSyntheticLambda1 = new OneHandedController$OneHandedImpl$$ExternalSyntheticLambda1(0);
        oneHandedController$OneHandedImpl$$ExternalSyntheticLambda1.f$0 = oneHandedImpl;
        oneHandedController$OneHandedImpl$$ExternalSyntheticLambda1.f$1 = anonymousClass11;
        VarHandle.storeStoreFence();
        ((HandlerExecutor) shellExecutor).execute(oneHandedController$OneHandedImpl$$ExternalSyntheticLambda1);
        AnonymousClass10 anonymousClass10 = new AnonymousClass10();
        anonymousClass10.this$0 = this;
        VarHandle.storeStoreFence();
        ShellExecutor shellExecutor2 = oneHandedImpl.this$0.mMainExecutor;
        OneHandedController$OneHandedImpl$$ExternalSyntheticLambda1 oneHandedController$OneHandedImpl$$ExternalSyntheticLambda12 = new OneHandedController$OneHandedImpl$$ExternalSyntheticLambda1(1);
        oneHandedController$OneHandedImpl$$ExternalSyntheticLambda12.f$0 = oneHandedImpl;
        oneHandedController$OneHandedImpl$$ExternalSyntheticLambda12.f$1 = anonymousClass10;
        VarHandle.storeStoreFence();
        ((HandlerExecutor) shellExecutor2).execute(oneHandedController$OneHandedImpl$$ExternalSyntheticLambda12);
        AnonymousClass13 anonymousClass13 = new AnonymousClass13();
        anonymousClass13.val$oneHanded = oneHanded;
        VarHandle.storeStoreFence();
        this.mWakefulnessObserver = anonymousClass13;
        this.mWakefulnessLifecycle.mObservers.add(anonymousClass13);
        AnonymousClass14 anonymousClass14 = new AnonymousClass14();
        anonymousClass14.val$oneHanded = oneHanded;
        VarHandle.storeStoreFence();
        this.mScreenLifecycle.mObservers.add(anonymousClass14);
        AnonymousClass15 anonymousClass15 = new AnonymousClass15();
        anonymousClass15.this$0 = this;
        anonymousClass15.val$oneHanded = oneHanded;
        VarHandle.storeStoreFence();
        this.mCommandQueue.addCallback((CommandQueue.Callbacks) anonymousClass15);
    }

    public void initPip(Pip pip) {
        AnonymousClass6 anonymousClass6 = new AnonymousClass6();
        anonymousClass6.val$pip = pip;
        VarHandle.storeStoreFence();
        this.mCommandQueue.addCallback((CommandQueue.Callbacks) anonymousClass6);
        AnonymousClass7 anonymousClass7 = new AnonymousClass7();
        anonymousClass7.this$0 = this;
        VarHandle.storeStoreFence();
        pip.registerPipTransitionCallback(anonymousClass7, this.mSysUiMainExecutor);
        WMShell$$ExternalSyntheticLambda0 wMShell$$ExternalSyntheticLambda0 = new WMShell$$ExternalSyntheticLambda0(0);
        wMShell$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        pip.addOnIsInPipStateChangedListener(wMShell$$ExternalSyntheticLambda0);
        WMShell$$ExternalSyntheticLambda1 wMShell$$ExternalSyntheticLambda1 = new WMShell$$ExternalSyntheticLambda1();
        wMShell$$ExternalSyntheticLambda1.f$0 = this;
        wMShell$$ExternalSyntheticLambda1.f$1 = pip;
        VarHandle.storeStoreFence();
        SysUiStateImpl sysUiStateImpl = (SysUiStateImpl) this.mSysUiState;
        sysUiStateImpl.stateDispatcher.listeners.add(wMShell$$ExternalSyntheticLambda1);
        wMShell$$ExternalSyntheticLambda1.onSystemUiStateChanged(sysUiStateImpl.getDisplayId(), sysUiStateImpl.getFlags());
    }

    public void initRecentTasks(RecentTasks recentTasks) {
        Executor executor = this.mSysUiMainExecutor;
        CommandQueue commandQueue = this.mCommandQueue;
        Objects.requireNonNull(commandQueue);
        WMShell$$ExternalSyntheticLambda2 wMShell$$ExternalSyntheticLambda2 = new WMShell$$ExternalSyntheticLambda2(0);
        wMShell$$ExternalSyntheticLambda2.f$0 = commandQueue;
        VarHandle.storeStoreFence();
        RecentTasksController.RecentTasksImpl recentTasksImpl = (RecentTasksController.RecentTasksImpl) recentTasks;
        ShellExecutor shellExecutor = recentTasksImpl.this$0.mMainExecutor;
        RecentTasksController$RecentTasksImpl$$ExternalSyntheticLambda0 recentTasksController$RecentTasksImpl$$ExternalSyntheticLambda0 = new RecentTasksController$RecentTasksImpl$$ExternalSyntheticLambda0();
        recentTasksController$RecentTasksImpl$$ExternalSyntheticLambda0.f$0 = recentTasksImpl;
        recentTasksController$RecentTasksImpl$$ExternalSyntheticLambda0.f$1 = executor;
        recentTasksController$RecentTasksImpl$$ExternalSyntheticLambda0.f$2 = wMShell$$ExternalSyntheticLambda2;
        VarHandle.storeStoreFence();
        ((HandlerExecutor) shellExecutor).execute(recentTasksController$RecentTasksImpl$$ExternalSyntheticLambda0);
        Flow flow = this.mCommunalTransitionViewModel.recentsBackgroundColor;
        WMShell$$ExternalSyntheticLambda2 wMShell$$ExternalSyntheticLambda22 = new WMShell$$ExternalSyntheticLambda2(1);
        wMShell$$ExternalSyntheticLambda22.f$0 = recentTasks;
        VarHandle.storeStoreFence();
        this.mJavaAdapter.alwaysCollectFlow(flow, wMShell$$ExternalSyntheticLambda22);
    }

    public void initSplitScreen(SplitScreen splitScreen) {
        AnonymousClass8 anonymousClass8 = new AnonymousClass8();
        anonymousClass8.val$splitScreen = splitScreen;
        VarHandle.storeStoreFence();
        this.mWakefulnessLifecycle.mObservers.add(anonymousClass8);
        AnonymousClass9 anonymousClass9 = new AnonymousClass9();
        anonymousClass9.val$splitScreen = splitScreen;
        VarHandle.storeStoreFence();
        this.mCommandQueue.addCallback((CommandQueue.Callbacks) anonymousClass9);
        AnonymousClass10 anonymousClass10 = new AnonymousClass10();
        anonymousClass10.this$0 = this;
        VarHandle.storeStoreFence();
        Executor executor = this.mSysUiMainExecutor;
        SplitScreenController.SplitScreenImpl splitScreenImpl = (SplitScreenController.SplitScreenImpl) splitScreen;
        ShellExecutor shellExecutor = splitScreenImpl.this$0.mMainExecutor;
        SplitScreenController$SplitScreenImpl$$ExternalSyntheticLambda3 splitScreenController$SplitScreenImpl$$ExternalSyntheticLambda3 = new SplitScreenController$SplitScreenImpl$$ExternalSyntheticLambda3(0);
        splitScreenController$SplitScreenImpl$$ExternalSyntheticLambda3.f$0 = splitScreenImpl;
        splitScreenController$SplitScreenImpl$$ExternalSyntheticLambda3.f$1 = anonymousClass10;
        splitScreenController$SplitScreenImpl$$ExternalSyntheticLambda3.f$2 = executor;
        VarHandle.storeStoreFence();
        ((HandlerExecutor) shellExecutor).execute(splitScreenController$SplitScreenImpl$$ExternalSyntheticLambda3);
    }

    @Override // com.android.systemui.CoreStartable
    public final boolean isDumpCritical() {
        return false;
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        this.mShell.onConfigurationChanged(this.mContext.getResources().getConfiguration());
        this.mConfigurationController.addCallback(this.mConfigurationListener);
        ((KeyguardStateControllerImpl) this.mKeyguardStateController).addCallback(this.mKeyguardStateCallback);
        this.mKeyguardUpdateMonitor.registerCallback(this.mKeyguardUpdateMonitorCallback);
        UserTrackerImpl userTrackerImpl = (UserTrackerImpl) this.mUserTracker;
        userTrackerImpl.addCallback(this.mUserChangedCallback, this.mContext.getMainExecutor());
        this.mUserChangedCallback.onUserChanged(userTrackerImpl.getUserId(), this.mContext.createContextAsUser(userTrackerImpl.getUserHandle(), 0));
        this.mUserChangedCallback.onProfilesChanged(userTrackerImpl.getUserProfiles());
        this.mCommandQueue.addCallback((CommandQueue.Callbacks) this);
        WMShell$$ExternalSyntheticLambda5 wMShell$$ExternalSyntheticLambda5 = new WMShell$$ExternalSyntheticLambda5();
        wMShell$$ExternalSyntheticLambda5.f$0 = this;
        VarHandle.storeStoreFence();
        this.mCommandRegistry.registerCommand("wmshell-passthrough", wMShell$$ExternalSyntheticLambda5);
        Optional optional = this.mPipOptional;
        WMShell$$ExternalSyntheticLambda0 wMShell$$ExternalSyntheticLambda0 = new WMShell$$ExternalSyntheticLambda0(2);
        wMShell$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        optional.ifPresent(wMShell$$ExternalSyntheticLambda0);
        Optional optional2 = this.mSplitScreenOptional;
        WMShell$$ExternalSyntheticLambda0 wMShell$$ExternalSyntheticLambda02 = new WMShell$$ExternalSyntheticLambda0(3);
        wMShell$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        optional2.ifPresent(wMShell$$ExternalSyntheticLambda02);
        Optional optional3 = this.mOneHandedOptional;
        WMShell$$ExternalSyntheticLambda0 wMShell$$ExternalSyntheticLambda03 = new WMShell$$ExternalSyntheticLambda0(4);
        wMShell$$ExternalSyntheticLambda03.f$0 = this;
        VarHandle.storeStoreFence();
        optional3.ifPresent(wMShell$$ExternalSyntheticLambda03);
        Optional optional4 = this.mDesktopModeOptional;
        WMShell$$ExternalSyntheticLambda0 wMShell$$ExternalSyntheticLambda04 = new WMShell$$ExternalSyntheticLambda0(5);
        wMShell$$ExternalSyntheticLambda04.f$0 = this;
        VarHandle.storeStoreFence();
        optional4.ifPresent(wMShell$$ExternalSyntheticLambda04);
        Optional optional5 = this.mRecentTasksOptional;
        WMShell$$ExternalSyntheticLambda0 wMShell$$ExternalSyntheticLambda05 = new WMShell$$ExternalSyntheticLambda0(1);
        wMShell$$ExternalSyntheticLambda05.f$0 = this;
        VarHandle.storeStoreFence();
        optional5.ifPresent(wMShell$$ExternalSyntheticLambda05);
        NoteTaskInitializer noteTaskInitializer = this.mNoteTaskInitializer;
        UserTracker userTracker = noteTaskInitializer.userTracker;
        boolean z = noteTaskInitializer.isEnabled;
        boolean z2 = Build.IS_DEBUGGABLE;
        String simpleName = Reflection.getOrCreateKotlinClass(NoteTaskInitializer.class).getSimpleName();
        if (simpleName == null) {
            simpleName = "";
        }
        if (z2) {
            Log.println(3, simpleName, "initialize: isEnabled=" + z + ", hasBubbles=" + noteTaskInitializer.optionalBubbles.isEmpty());
        }
        if (!z || noteTaskInitializer.optionalBubbles.isEmpty()) {
            return;
        }
        noteTaskInitializer.inputManager.registerKeyGestureEventHandler(Collections.singletonList(33), noteTaskInitializer.callbacks);
        noteTaskInitializer.roleManager.addOnRoleHoldersChangedListenerAsUser(noteTaskInitializer.backgroundExecutor, noteTaskInitializer.callbacks, UserHandle.ALL);
        KeyguardUpdateMonitor keyguardUpdateMonitor = noteTaskInitializer.keyguardUpdateMonitor;
        UserTrackerImpl userTrackerImpl2 = (UserTrackerImpl) userTracker;
        if (keyguardUpdateMonitor.mUserManager.isUserUnlocked(userTrackerImpl2.getUserId())) {
            noteTaskInitializer.controller.updateNoteTaskForCurrentUserAndManagedProfiles();
        }
        keyguardUpdateMonitor.registerCallback(noteTaskInitializer.callbacks);
        userTrackerImpl2.addCallback(noteTaskInitializer.callbacks, noteTaskInitializer.backgroundExecutor);
    }

    /* JADX INFO: renamed from: com.android.systemui.wmshell.WMShell$17, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass17 implements DesktopRepository.DeskChangeListener {
        public /* synthetic */ WMShell this$0;

        @Override // com.android.wm.shell.desktopmode.data.DesktopRepository.DeskChangeListener
        public final void onActiveDeskChanged(int i, int i2, int i3) {
            SysUiState sysUiState = (SysUiState) this.this$0.mPerDisplaySysUiStateRepository.get(i);
            if (sysUiState != null) {
                boolean z = i2 != -1 && i3 == -1;
                boolean z2 = i2 == -1 && i3 != -1;
                if (z) {
                    sysUiState.setFlag(67108864L, true).commitUpdate();
                } else if (z2) {
                    sysUiState.setFlag(67108864L, false).commitUpdate();
                }
            }
        }

        @Override // com.android.wm.shell.desktopmode.data.DesktopRepository.DeskChangeListener
        public final void onCanCreateDesksChanged(boolean z) {
        }

        @Override // com.android.wm.shell.desktopmode.data.DesktopRepository.DeskChangeListener
        public final void onDeskAdded(int i, int i2) {
        }

        @Override // com.android.wm.shell.desktopmode.data.DesktopRepository.DeskChangeListener
        public final void onDeskRemoved(int i, int i2) {
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.wmshell.WMShell$7, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass7 implements PipTransitionController.PipTransitionCallback {
        public /* synthetic */ WMShell this$0;

        @Override // com.android.wm.shell.pip.PipTransitionController.PipTransitionCallback
        public final void onPipTransitionFinished(int i) {
            Log.d("WMShell", "Reset disable_gesture_pip_animating on transition finish");
            this.this$0.mSysUiState.setFlag(17179869184L, false).commitUpdate();
        }

        @Override // com.android.wm.shell.pip.PipTransitionController.PipTransitionCallback
        public final void onPipTransitionStarted(int i, Rect rect) {
            Log.d("WMShell", "Set disable_gesture_pip_animating on transition start");
            this.this$0.mSysUiState.setFlag(17179869184L, true).commitUpdate();
        }

        @Override // com.android.wm.shell.pip.PipTransitionController.PipTransitionCallback
        public final void onPipTransitionCanceled(int i) {
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.wmshell.WMShell$16, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass16 implements DesktopRepository.VisibleTasksListener {
        @Override // com.android.wm.shell.desktopmode.data.DesktopRepository.VisibleTasksListener
        public final void onTasksVisibilityChanged(int i, int i2) {
        }
    }
}
