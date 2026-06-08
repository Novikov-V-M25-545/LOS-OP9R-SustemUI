package com.android.wm.shell.dagger;

import android.content.Context;
import android.util.SparseArray;
import com.android.internal.jank.InteractionJankMonitor;
import com.android.wm.shell.RootTaskDisplayAreaOrganizer;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.common.SyncTransactionQueue;
import com.android.wm.shell.desktopmode.DesktopModeEventLogger;
import com.android.wm.shell.desktopmode.DesktopUserRepositories;
import com.android.wm.shell.desktopmode.ReturnToDragStartAnimator;
import com.android.wm.shell.desktopmode.ToggleResizeDesktopTaskTransitionHandler;
import com.android.wm.shell.shared.desktopmode.DesktopState;
import com.android.wm.shell.sysui.ShellController;
import com.android.wm.shell.sysui.ShellInit;
import com.android.wm.shell.transition.FocusTransitionObserver;
import com.android.wm.shell.transition.Transitions;
import com.android.wm.shell.windowdecor.common.WindowDecorTaskResourceLoader;
import com.android.wm.shell.windowdecor.tiling.DesktopTilingDecorViewModel;
import dagger.internal.Provider;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.android.HandlerContext;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class WMShellModule_ProvideDesktopTilingViewModelFactory implements Provider {
    public static DesktopTilingDecorViewModel provideDesktopTilingViewModel(Context context, HandlerContext handlerContext, CoroutineScope coroutineScope, CoroutineScope coroutineScope2, DisplayController displayController, RootTaskDisplayAreaOrganizer rootTaskDisplayAreaOrganizer, SyncTransactionQueue syncTransactionQueue, Transitions transitions, ShellTaskOrganizer shellTaskOrganizer, ToggleResizeDesktopTaskTransitionHandler toggleResizeDesktopTaskTransitionHandler, ReturnToDragStartAnimator returnToDragStartAnimator, DesktopUserRepositories desktopUserRepositories, DesktopModeEventLogger desktopModeEventLogger, WindowDecorTaskResourceLoader windowDecorTaskResourceLoader, FocusTransitionObserver focusTransitionObserver, ShellExecutor shellExecutor, DesktopState desktopState, ShellInit shellInit, ShellController shellController, InteractionJankMonitor interactionJankMonitor) {
        DesktopTilingDecorViewModel desktopTilingDecorViewModel = new DesktopTilingDecorViewModel();
        desktopTilingDecorViewModel.context = context;
        desktopTilingDecorViewModel.mainDispatcher = handlerContext;
        desktopTilingDecorViewModel.mainScope = coroutineScope;
        desktopTilingDecorViewModel.bgScope = coroutineScope2;
        desktopTilingDecorViewModel.displayController = displayController;
        desktopTilingDecorViewModel.rootTdaOrganizer = rootTaskDisplayAreaOrganizer;
        desktopTilingDecorViewModel.transitions = transitions;
        desktopTilingDecorViewModel.shellTaskOrganizer = shellTaskOrganizer;
        desktopTilingDecorViewModel.toggleResizeDesktopTaskTransitionHandler = toggleResizeDesktopTaskTransitionHandler;
        desktopTilingDecorViewModel.returnToDragStartAnimator = returnToDragStartAnimator;
        desktopTilingDecorViewModel.desktopUserRepositories = desktopUserRepositories;
        desktopTilingDecorViewModel.desktopModeEventLogger = desktopModeEventLogger;
        desktopTilingDecorViewModel.taskResourceLoader = windowDecorTaskResourceLoader;
        desktopTilingDecorViewModel.focusTransitionObserver = focusTransitionObserver;
        desktopTilingDecorViewModel.mainExecutor = shellExecutor;
        desktopTilingDecorViewModel.desktopState = desktopState;
        desktopTilingDecorViewModel.shellController = shellController;
        desktopTilingDecorViewModel.interactionJankMonitor = interactionJankMonitor;
        desktopTilingDecorViewModel.tilingHandlerByUserAndDeskId = new SparseArray();
        desktopTilingDecorViewModel.currentUserId = -1;
        DesktopTilingDecorViewModel.AnonymousClass1 anonymousClass1 = new DesktopTilingDecorViewModel.AnonymousClass1();
        anonymousClass1.this$0 = desktopTilingDecorViewModel;
        VarHandle.storeStoreFence();
        shellInit.addInitCallback(anonymousClass1, desktopTilingDecorViewModel);
        VarHandle.storeStoreFence();
        return desktopTilingDecorViewModel;
    }
}
