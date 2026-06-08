package com.android.wm.shell.draganddrop;

import android.app.ActivityManager;
import android.app.PendingIntent;
import android.os.Trace;
import android.view.DragEvent;
import android.view.IWindowManager;
import android.window.IUnhandledDragCallback;
import android.window.WindowContainerTransaction;
import com.android.internal.protolog.ProtoLog;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import java.lang.invoke.VarHandle;
import java.util.function.Consumer;
import kotlin.random.Random;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class GlobalDragListener {
    public DragAndDropController callback;
    public GlobalDragListener$globalDragListener$1 globalDragListener;
    public ShellExecutor mainExecutor;
    public IWindowManager wmService;

    /* JADX INFO: renamed from: com.android.wm.shell.draganddrop.GlobalDragListener$onUnhandledDrop$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements Consumer {
        public /* synthetic */ int $traceCookie;
        public /* synthetic */ IUnhandledDragCallback $wmCallback;

        @Override // java.util.function.Consumer
        public final void accept(Object obj) {
            Boolean bool = (Boolean) obj;
            ProtoLog.v(ShellProtoLogGroup.WM_SHELL_DRAG_AND_DROP, "Notifying onUnhandledDrop complete: %b", new Object[]{bool});
            this.$wmCallback.notifyUnhandledDropComplete(bool.booleanValue());
            Trace.asyncTraceEnd(32L, "GlobalDragListener.onUnhandledDrop", this.$traceCookie);
        }
    }

    public final void onCrossWindowDrop(ActivityManager.RunningTaskInfo runningTaskInfo) {
        ProtoLog.v(ShellProtoLogGroup.WM_SHELL_DRAG_AND_DROP, "onCrossWindowDrop: %s", new Object[]{runningTaskInfo});
        DragAndDropController dragAndDropController = this.callback;
        if (dragAndDropController != null) {
            WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
            windowContainerTransaction.reorder(runningTaskInfo.token, true);
            dragAndDropController.mTransitions.startTransition(3, windowContainerTransaction, null);
        }
    }

    public final void onUnhandledDrop(DragEvent dragEvent, IUnhandledDragCallback iUnhandledDragCallback) {
        Random.Default.getClass();
        int iNextInt = Random.defaultRandom.nextInt();
        Trace.asyncTraceBegin(32L, "GlobalDragListener.onUnhandledDrop", iNextInt);
        ProtoLog.v(ShellProtoLogGroup.WM_SHELL_DRAG_AND_DROP, "onUnhandledDrop: %s", new Object[]{dragEvent});
        DragAndDropController dragAndDropController = this.callback;
        if (dragAndDropController == null) {
            iUnhandledDragCallback.notifyUnhandledDropComplete(false);
            Trace.asyncTraceEnd(32L, "GlobalDragListener.onUnhandledDrop", iNextInt);
            return;
        }
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$wmCallback = iUnhandledDragCallback;
        anonymousClass1.$traceCookie = iNextInt;
        VarHandle.storeStoreFence();
        PendingIntent launchIntent = DragUtils.getLaunchIntent(dragEvent.getClipData(), dragEvent.getDragFlags());
        if (launchIntent == null) {
            anonymousClass1.accept(Boolean.FALSE);
            return;
        }
        int identifier = launchIntent.getCreatorUserHandle().getIdentifier();
        DragAndDropController$$ExternalSyntheticLambda0 dragAndDropController$$ExternalSyntheticLambda0 = new DragAndDropController$$ExternalSyntheticLambda0();
        dragAndDropController$$ExternalSyntheticLambda0.f$0 = launchIntent;
        dragAndDropController$$ExternalSyntheticLambda0.f$1 = identifier;
        dragAndDropController$$ExternalSyntheticLambda0.f$2 = dragEvent;
        dragAndDropController$$ExternalSyntheticLambda0.f$3 = anonymousClass1;
        VarHandle.storeStoreFence();
        if (dragAndDropController.notifyListeners(dragAndDropController$$ExternalSyntheticLambda0)) {
            return;
        }
        anonymousClass1.accept(Boolean.FALSE);
    }
}
