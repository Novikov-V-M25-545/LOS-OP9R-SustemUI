package com.android.wm.shell.dagger;

import android.app.ActivityManager;
import android.view.DragEvent;
import android.view.IWindowManager;
import android.window.IGlobalDragListener;
import android.window.IUnhandledDragCallback;
import com.android.wm.shell.common.HandlerExecutor;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.draganddrop.GlobalDragListener;
import dagger.internal.Provider;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class WMShellModule_ProvideGlobalDragListenerFactory implements Provider {
    /* JADX WARN: Type inference failed for: r1v1, types: [com.android.wm.shell.draganddrop.GlobalDragListener$globalDragListener$1] */
    public static GlobalDragListener provideGlobalDragListener(IWindowManager iWindowManager, ShellExecutor shellExecutor) {
        final GlobalDragListener globalDragListener = new GlobalDragListener();
        globalDragListener.wmService = iWindowManager;
        globalDragListener.mainExecutor = shellExecutor;
        globalDragListener.globalDragListener = new IGlobalDragListener.Stub() { // from class: com.android.wm.shell.draganddrop.GlobalDragListener$globalDragListener$1
            public final void onCrossWindowDrop(ActivityManager.RunningTaskInfo runningTaskInfo) {
                GlobalDragListener globalDragListener2 = globalDragListener;
                ShellExecutor shellExecutor2 = globalDragListener2.mainExecutor;
                GlobalDragListener$globalDragListener$1$onCrossWindowDrop$1 globalDragListener$globalDragListener$1$onCrossWindowDrop$1 = new GlobalDragListener$globalDragListener$1$onCrossWindowDrop$1();
                globalDragListener$globalDragListener$1$onCrossWindowDrop$1.this$0 = globalDragListener2;
                globalDragListener$globalDragListener$1$onCrossWindowDrop$1.$taskInfo = runningTaskInfo;
                VarHandle.storeStoreFence();
                ((HandlerExecutor) shellExecutor2).execute(globalDragListener$globalDragListener$1$onCrossWindowDrop$1);
            }

            public final void onUnhandledDrop(DragEvent dragEvent, IUnhandledDragCallback iUnhandledDragCallback) {
                GlobalDragListener globalDragListener2 = globalDragListener;
                ShellExecutor shellExecutor2 = globalDragListener2.mainExecutor;
                GlobalDragListener$globalDragListener$1$onUnhandledDrop$1 globalDragListener$globalDragListener$1$onUnhandledDrop$1 = new GlobalDragListener$globalDragListener$1$onUnhandledDrop$1();
                globalDragListener$globalDragListener$1$onUnhandledDrop$1.this$0 = globalDragListener2;
                globalDragListener$globalDragListener$1$onUnhandledDrop$1.$event = dragEvent;
                globalDragListener$globalDragListener$1$onUnhandledDrop$1.$callback = iUnhandledDragCallback;
                VarHandle.storeStoreFence();
                ((HandlerExecutor) shellExecutor2).execute(globalDragListener$globalDragListener$1$onUnhandledDrop$1);
            }
        };
        VarHandle.storeStoreFence();
        return globalDragListener;
    }
}
