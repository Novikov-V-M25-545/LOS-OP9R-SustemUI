package com.android.wm.shell.dagger;

import android.content.Context;
import android.graphics.Region;
import android.hardware.input.InputManager;
import android.os.Handler;
import android.util.SparseArray;
import android.view.Choreographer;
import android.view.IWindowManager;
import com.android.wm.shell.RootTaskDisplayAreaOrganizer;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.common.SyncTransactionQueue;
import com.android.wm.shell.shared.desktopmode.DesktopConfig;
import com.android.wm.shell.shared.desktopmode.DesktopState;
import com.android.wm.shell.sysui.ShellInit;
import com.android.wm.shell.transition.FocusTransitionObserver;
import com.android.wm.shell.transition.Transitions;
import com.android.wm.shell.windowdecor.CaptionWindowDecorViewModel;
import com.android.wm.shell.windowdecor.CaptionWindowDecorViewModel$$ExternalSyntheticLambda0;
import com.android.wm.shell.windowdecor.CaptionWindowDecorViewModel.AnonymousClass1;
import com.android.wm.shell.windowdecor.WindowDecorViewModel;
import com.android.wm.shell.windowdecor.WindowDecorationWrapper;
import com.android.wm.shell.windowdecor.common.viewhost.WindowDecorViewHostSupplier;
import dagger.internal.Provider;
import java.lang.invoke.VarHandle;
import java.util.Optional;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class WMShellModule_ProvideWindowDecorViewModelFactory implements Provider {
    public static WindowDecorViewModel provideWindowDecorViewModel(Context context, ShellExecutor shellExecutor, Handler handler, Choreographer choreographer, ShellExecutor shellExecutor2, ShellInit shellInit, IWindowManager iWindowManager, ShellTaskOrganizer shellTaskOrganizer, DisplayController displayController, SyncTransactionQueue syncTransactionQueue, Transitions transitions, RootTaskDisplayAreaOrganizer rootTaskDisplayAreaOrganizer, FocusTransitionObserver focusTransitionObserver, WindowDecorViewHostSupplier windowDecorViewHostSupplier, Optional optional, DesktopState desktopState, DesktopConfig desktopConfig) {
        WindowDecorViewModel windowDecorViewModel;
        if (optional.isPresent()) {
            windowDecorViewModel = (WindowDecorViewModel) optional.get();
        } else {
            CaptionWindowDecorViewModel captionWindowDecorViewModel = new CaptionWindowDecorViewModel();
            captionWindowDecorViewModel.mExclusionRegion = Region.obtain();
            captionWindowDecorViewModel.mWindowDecorByTaskId = new SparseArray();
            captionWindowDecorViewModel.mGestureExclusionListener = captionWindowDecorViewModel.new AnonymousClass1();
            captionWindowDecorViewModel.mWindowDecorationWrapperFactory = new WindowDecorationWrapper.Factory();
            captionWindowDecorViewModel.mContext = context;
            captionWindowDecorViewModel.mMainExecutor = shellExecutor;
            captionWindowDecorViewModel.mMainHandler = handler;
            captionWindowDecorViewModel.mBgExecutor = shellExecutor2;
            captionWindowDecorViewModel.mWindowManager = iWindowManager;
            captionWindowDecorViewModel.mMainChoreographer = choreographer;
            captionWindowDecorViewModel.mTaskOrganizer = shellTaskOrganizer;
            captionWindowDecorViewModel.mDisplayController = displayController;
            captionWindowDecorViewModel.mRootTaskDisplayAreaOrganizer = rootTaskDisplayAreaOrganizer;
            captionWindowDecorViewModel.mSyncQueue = syncTransactionQueue;
            captionWindowDecorViewModel.mTransitions = transitions;
            captionWindowDecorViewModel.mFocusTransitionObserver = focusTransitionObserver;
            captionWindowDecorViewModel.mWindowDecorViewHostSupplier = windowDecorViewHostSupplier;
            captionWindowDecorViewModel.mInputManager = (InputManager) context.getSystemService(InputManager.class);
            captionWindowDecorViewModel.mDesktopState = desktopState;
            captionWindowDecorViewModel.mDesktopConfig = desktopConfig;
            CaptionWindowDecorViewModel$$ExternalSyntheticLambda0 captionWindowDecorViewModel$$ExternalSyntheticLambda0 = new CaptionWindowDecorViewModel$$ExternalSyntheticLambda0();
            captionWindowDecorViewModel$$ExternalSyntheticLambda0.f$0 = captionWindowDecorViewModel;
            VarHandle.storeStoreFence();
            shellInit.addInitCallback(captionWindowDecorViewModel$$ExternalSyntheticLambda0, captionWindowDecorViewModel);
            VarHandle.storeStoreFence();
            windowDecorViewModel = captionWindowDecorViewModel;
        }
        windowDecorViewModel.getClass();
        return windowDecorViewModel;
    }
}
