package com.android.wm.shell.apptoweb;

import android.app.IActivityTaskManager;
import android.app.IAssistDataReceiver;
import android.app.assist.AssistContent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.util.Slog;
import com.android.wm.shell.common.HandlerExecutor;
import com.android.wm.shell.common.ShellExecutor;
import java.lang.invoke.VarHandle;
import java.lang.ref.WeakReference;
import java.util.Map;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class AssistContentRequester {
    public IActivityTaskManager activityTaskManager;
    public String attributionTag;
    public ShellExecutor callBackExecutor;
    public String packageName;
    public Map pendingCallbacks;
    public ShellExecutor systemInteractionExecutor;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface Callback {
        void onAssistContentAvailable(AssistContent assistContent);
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AssistDataReceiver extends IAssistDataReceiver.Stub {
        public Object callbackKey;
        public WeakReference parentRef;

        public final void onHandleAssistData(Bundle bundle) {
            AssistContent assistContent = bundle != null ? (AssistContent) bundle.getParcelable("content", AssistContent.class) : null;
            if (assistContent == null) {
                Slog.d("AssistContentRequester", "Received AssistData, but no AssistContent found");
                return;
            }
            AssistContentRequester assistContentRequester = (AssistContentRequester) this.parentRef.get();
            if (assistContentRequester == null) {
                Slog.d("AssistContentRequester", "Callback received after Requester was collected");
                return;
            }
            Callback callback = (Callback) assistContentRequester.pendingCallbacks.get(this.callbackKey);
            if (callback == null) {
                Slog.d("AssistContentRequester", "Callback received after calling UI was disposed of");
                return;
            }
            AssistContentRequester$AssistDataReceiver$onHandleAssistData$1 assistContentRequester$AssistDataReceiver$onHandleAssistData$1 = new AssistContentRequester$AssistDataReceiver$onHandleAssistData$1();
            assistContentRequester$AssistDataReceiver$onHandleAssistData$1.$callback = callback;
            assistContentRequester$AssistDataReceiver$onHandleAssistData$1.$content = assistContent;
            VarHandle.storeStoreFence();
            ((HandlerExecutor) assistContentRequester.callBackExecutor).execute(assistContentRequester$AssistDataReceiver$onHandleAssistData$1);
        }

        public final void onHandleAssistScreenshot(Bitmap bitmap) {
        }
    }
}
