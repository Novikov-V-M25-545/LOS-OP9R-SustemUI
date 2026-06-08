package com.android.wm.shell.apptoweb;

import android.app.IActivityTaskManager;
import android.os.RemoteException;
import android.util.Slog;
import com.android.wm.shell.apptoweb.AssistContentRequester;
import com.android.wm.shell.common.HandlerExecutor;
import java.lang.invoke.VarHandle;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class AssistContentRequester$requestAssistContent$1 implements Runnable {
    public /* synthetic */ AssistContentRequester.Callback $callback;
    public /* synthetic */ int $taskId;
    public /* synthetic */ AssistContentRequester this$0;

    /* JADX INFO: renamed from: com.android.wm.shell.apptoweb.AssistContentRequester$requestAssistContent$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ AssistContentRequester.Callback $callback;

        @Override // java.lang.Runnable
        public final void run() {
            this.$callback.onAssistContentAvailable(null);
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            IActivityTaskManager iActivityTaskManager = this.this$0.activityTaskManager;
            AssistContentRequester.Callback callback = this.$callback;
            AssistContentRequester assistContentRequester = this.this$0;
            AssistContentRequester.AssistDataReceiver assistDataReceiver = new AssistContentRequester.AssistDataReceiver();
            Object obj = new Object();
            assistDataReceiver.callbackKey = obj;
            assistContentRequester.pendingCallbacks.put(obj, callback);
            assistDataReceiver.parentRef = new WeakReference(assistContentRequester);
            VarHandle.storeStoreFence();
            int i = this.$taskId;
            AssistContentRequester assistContentRequester2 = this.this$0;
            if (iActivityTaskManager.requestAssistDataForTask(assistDataReceiver, i, assistContentRequester2.packageName, assistContentRequester2.attributionTag, false)) {
                return;
            }
            AssistContentRequester assistContentRequester3 = this.this$0;
            AssistContentRequester.Callback callback2 = this.$callback;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.$callback = callback2;
            VarHandle.storeStoreFence();
            ((HandlerExecutor) assistContentRequester3.callBackExecutor).execute(anonymousClass1);
        } catch (RemoteException e) {
            Slog.e("AssistContentRequester", "Requesting assist content failed for task: " + this.$taskId, e);
        }
    }
}
