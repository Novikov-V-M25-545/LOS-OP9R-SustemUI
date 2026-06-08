package com.android.wm.shell.dagger;

import android.content.Context;
import android.content.pm.LauncherApps;
import android.os.Handler;
import android.os.UserManager;
import android.util.AtomicFile;
import android.util.SparseArray;
import android.view.IWindowManager;
import android.view.WindowManager;
import com.android.internal.statusbar.IStatusBarService;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.bubbles.BubbleController;
import com.android.wm.shell.bubbles.BubbleData;
import com.android.wm.shell.bubbles.BubbleDataRepository;
import com.android.wm.shell.bubbles.BubbleLogger;
import com.android.wm.shell.bubbles.BubblePositioner;
import com.android.wm.shell.bubbles.BubbleResizabilityChecker;
import com.android.wm.shell.bubbles.BubbleTransitions;
import com.android.wm.shell.bubbles.appinfo.PackageManagerBubbleAppInfoProvider;
import com.android.wm.shell.bubbles.fold.BubblesFoldLockSettingsObserverImpl;
import com.android.wm.shell.bubbles.logging.BubbleSessionTrackerImpl;
import com.android.wm.shell.bubbles.storage.BubblePersistentRepository;
import com.android.wm.shell.bubbles.storage.BubbleVolatileRepository;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.common.DisplayImeController;
import com.android.wm.shell.common.DisplayInsetsController;
import com.android.wm.shell.common.FloatingContentCoordinator;
import com.android.wm.shell.common.HomeIntentProvider;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.common.SyncTransactionQueue;
import com.android.wm.shell.common.TaskStackListenerImpl;
import com.android.wm.shell.draganddrop.DragAndDropController;
import com.android.wm.shell.sysui.ShellCommandHandler;
import com.android.wm.shell.sysui.ShellController;
import com.android.wm.shell.sysui.ShellInit;
import com.android.wm.shell.taskview.TaskViewTransitions;
import com.android.wm.shell.transition.Transitions;
import dagger.Lazy;
import dagger.internal.Provider;
import java.io.File;
import java.lang.invoke.VarHandle;
import java.util.Optional;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.scheduling.DefaultIoScheduler;
import kotlinx.coroutines.scheduling.DefaultScheduler;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class WMShellModule_ProvideBubbleControllerFactory implements Provider {
    public static BubbleController provideBubbleController(Context context, ShellInit shellInit, ShellCommandHandler shellCommandHandler, ShellController shellController, BubbleData bubbleData, BubbleTransitions bubbleTransitions, FloatingContentCoordinator floatingContentCoordinator, IStatusBarService iStatusBarService, WindowManager windowManager, DisplayInsetsController displayInsetsController, DisplayImeController displayImeController, UserManager userManager, LauncherApps launcherApps, TaskStackListenerImpl taskStackListenerImpl, BubbleLogger bubbleLogger, ShellTaskOrganizer shellTaskOrganizer, BubblePositioner bubblePositioner, DisplayController displayController, Optional optional, DragAndDropController dragAndDropController, ShellExecutor shellExecutor, Handler handler, ShellExecutor shellExecutor2, TaskViewTransitions taskViewTransitions, Transitions transitions, SyncTransactionQueue syncTransactionQueue, IWindowManager iWindowManager, HomeIntentProvider homeIntentProvider, PackageManagerBubbleAppInfoProvider packageManagerBubbleAppInfoProvider, Lazy lazy, Optional optional2, BubblesFoldLockSettingsObserverImpl bubblesFoldLockSettingsObserverImpl, BubbleSessionTrackerImpl bubbleSessionTrackerImpl) {
        BubblePersistentRepository bubblePersistentRepository = new BubblePersistentRepository();
        bubblePersistentRepository.bubbleFile = new AtomicFile(new File(context.getFilesDir(), "overflow_bubbles.xml"), "overflow-bubbles");
        VarHandle.storeStoreFence();
        BubbleDataRepository bubbleDataRepository = new BubbleDataRepository();
        bubbleDataRepository.launcherApps = launcherApps;
        bubbleDataRepository.mainExecutor = shellExecutor;
        bubbleDataRepository.bgExecutor = shellExecutor2;
        bubbleDataRepository.persistentRepository = bubblePersistentRepository;
        BubbleVolatileRepository bubbleVolatileRepository = new BubbleVolatileRepository();
        bubbleVolatileRepository.launcherApps = launcherApps;
        bubbleVolatileRepository.entitiesByUser = new SparseArray();
        bubbleVolatileRepository.capacity = 16;
        VarHandle.storeStoreFence();
        bubbleDataRepository.volatileRepository = bubbleVolatileRepository;
        DefaultScheduler defaultScheduler = Dispatchers.Default;
        bubbleDataRepository.coroutineScope = CoroutineScopeKt.CoroutineScope(CoroutineContext.DefaultImpls.plus(DefaultIoScheduler.INSTANCE, SupervisorKt.SupervisorJob$default()));
        VarHandle.storeStoreFence();
        return new BubbleController(context, shellInit, shellCommandHandler, shellController, bubbleData, floatingContentCoordinator, bubbleDataRepository, bubbleTransitions, iStatusBarService, windowManager, displayInsetsController, displayImeController, userManager, launcherApps, bubbleLogger, taskStackListenerImpl, shellTaskOrganizer, bubblePositioner, displayController, optional, dragAndDropController, shellExecutor, handler, shellExecutor2, taskViewTransitions, transitions, syncTransactionQueue, iWindowManager, new BubbleResizabilityChecker(), homeIntentProvider, packageManagerBubbleAppInfoProvider, lazy, optional2, bubblesFoldLockSettingsObserverImpl, bubbleSessionTrackerImpl);
    }
}
