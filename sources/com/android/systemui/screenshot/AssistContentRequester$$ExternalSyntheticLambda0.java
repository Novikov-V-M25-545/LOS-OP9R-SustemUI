package com.android.systemui.screenshot;

import android.app.IActivityTaskManager;
import android.os.RemoteException;
import android.util.Log;
import com.android.systemui.screenshot.AssistContentRequester;
import java.lang.invoke.VarHandle;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class AssistContentRequester$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ AssistContentRequester f$0;
    public /* synthetic */ AssistContentRequester.Callback f$1;
    public /* synthetic */ int f$2;

    @Override // java.lang.Runnable
    public final void run() {
        AssistContentRequester assistContentRequester = this.f$0;
        AssistContentRequester.Callback callback = this.f$1;
        int i = this.f$2;
        assistContentRequester.getClass();
        try {
            IActivityTaskManager iActivityTaskManager = assistContentRequester.mActivityTaskManager;
            AssistContentRequester.AssistDataReceiver assistDataReceiver = new AssistContentRequester.AssistDataReceiver();
            Object obj = new Object();
            assistDataReceiver.mCallbackKey = obj;
            assistContentRequester.mPendingCallbacks.put(obj, callback);
            assistDataReceiver.mParentRef = new WeakReference(assistContentRequester);
            VarHandle.storeStoreFence();
            if (iActivityTaskManager.requestAssistDataForTask(assistDataReceiver, i, assistContentRequester.mPackageName, assistContentRequester.mAttributionTag, false)) {
                return;
            }
            callback.onAssistContentAvailable(null);
        } catch (RemoteException e) {
            Log.e("AssistContentRequester", "Requesting assist content failed for task: " + i, e);
        }
    }
}
