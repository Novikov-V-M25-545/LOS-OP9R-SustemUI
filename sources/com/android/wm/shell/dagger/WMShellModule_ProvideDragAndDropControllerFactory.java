package com.android.wm.shell.dagger;

import android.content.Context;
import android.util.SparseArray;
import com.android.internal.logging.InstanceIdSequence;
import com.android.internal.logging.UiEventLogger;
import com.android.launcher3.icons.IconProvider;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.draganddrop.DragAndDropController;
import com.android.wm.shell.draganddrop.DragAndDropController$$ExternalSyntheticLambda5;
import com.android.wm.shell.draganddrop.DragAndDropEventLogger;
import com.android.wm.shell.draganddrop.GlobalDragListener;
import com.android.wm.shell.shared.desktopmode.DesktopState;
import com.android.wm.shell.sysui.ShellCommandHandler;
import com.android.wm.shell.sysui.ShellController;
import com.android.wm.shell.sysui.ShellInit;
import com.android.wm.shell.transition.Transitions;
import dagger.Lazy;
import dagger.internal.Provider;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class WMShellModule_ProvideDragAndDropControllerFactory implements Provider {
    public static DragAndDropController provideDragAndDropController(Context context, ShellInit shellInit, ShellController shellController, ShellCommandHandler shellCommandHandler, ShellTaskOrganizer shellTaskOrganizer, DisplayController displayController, UiEventLogger uiEventLogger, IconProvider iconProvider, GlobalDragListener globalDragListener, Transitions transitions, Lazy lazy, ShellExecutor shellExecutor, DesktopState desktopState) {
        DragAndDropController dragAndDropController = new DragAndDropController();
        dragAndDropController.mListeners = new ArrayList();
        dragAndDropController.mDisplayDropTargets = new SparseArray();
        dragAndDropController.mContext = context;
        dragAndDropController.mShellController = shellController;
        dragAndDropController.mShellCommandHandler = shellCommandHandler;
        dragAndDropController.mShellTaskOrganizer = shellTaskOrganizer;
        dragAndDropController.mDisplayController = displayController;
        DragAndDropEventLogger dragAndDropEventLogger = new DragAndDropEventLogger();
        dragAndDropEventLogger.mUiEventLogger = uiEventLogger;
        dragAndDropEventLogger.mIdSequence = new InstanceIdSequence(Integer.MAX_VALUE);
        VarHandle.storeStoreFence();
        dragAndDropController.mLogger = dragAndDropEventLogger;
        dragAndDropController.mIconProvider = iconProvider;
        dragAndDropController.mGlobalDragListener = globalDragListener;
        dragAndDropController.mTransitions = transitions;
        dragAndDropController.mDragToBubbleController = lazy;
        dragAndDropController.mMainExecutor = shellExecutor;
        dragAndDropController.mDesktopState = desktopState;
        DragAndDropController$$ExternalSyntheticLambda5 dragAndDropController$$ExternalSyntheticLambda5 = new DragAndDropController$$ExternalSyntheticLambda5(0);
        dragAndDropController$$ExternalSyntheticLambda5.f$0 = dragAndDropController;
        VarHandle.storeStoreFence();
        shellInit.addInitCallback(dragAndDropController$$ExternalSyntheticLambda5, dragAndDropController);
        VarHandle.storeStoreFence();
        return dragAndDropController;
    }
}
