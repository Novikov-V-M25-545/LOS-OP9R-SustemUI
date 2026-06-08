package com.android.systemui.screenshot;

import android.app.ActivityTaskManager;
import android.app.IActivityTaskManager;
import android.app.IAssistDataReceiver;
import android.app.assist.AssistContent;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.util.Log;
import java.lang.invoke.VarHandle;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class AssistContentRequester {
    public final String mAttributionTag;
    public final Executor mCallbackExecutor;
    public final String mPackageName;
    public final Executor mSystemInteractionExecutor;
    public final Map mPendingCallbacks = Collections.synchronizedMap(new WeakHashMap());
    public final IActivityTaskManager mActivityTaskManager = ActivityTaskManager.getService();

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface Callback {
        void onAssistContentAvailable(AssistContent assistContent);
    }

    public AssistContentRequester(Context context, Executor executor, Executor executor2) {
        this.mPackageName = context.getApplicationContext().getPackageName();
        this.mCallbackExecutor = executor;
        this.mSystemInteractionExecutor = executor2;
        this.mAttributionTag = context.getAttributionTag();
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AssistDataReceiver extends IAssistDataReceiver.Stub {
        public Object mCallbackKey;
        public WeakReference mParentRef;

        public final void onHandleAssistData(Bundle bundle) {
            AssistContent assistContent = bundle == null ? null : (AssistContent) bundle.getParcelable("content", AssistContent.class);
            AssistContentRequester assistContentRequester = (AssistContentRequester) this.mParentRef.get();
            if (assistContentRequester == null) {
                Log.d("AssistContentRequester", "Callback received after Requester was collected");
                return;
            }
            Callback callback = (Callback) assistContentRequester.mPendingCallbacks.get(this.mCallbackKey);
            if (callback == null) {
                Log.d("AssistContentRequester", "Callback received after calling UI was disposed of");
                return;
            }
            AssistContentRequester$AssistDataReceiver$$ExternalSyntheticLambda0 assistContentRequester$AssistDataReceiver$$ExternalSyntheticLambda0 = new AssistContentRequester$AssistDataReceiver$$ExternalSyntheticLambda0();
            assistContentRequester$AssistDataReceiver$$ExternalSyntheticLambda0.f$0 = callback;
            assistContentRequester$AssistDataReceiver$$ExternalSyntheticLambda0.f$1 = assistContent;
            VarHandle.storeStoreFence();
            assistContentRequester.mCallbackExecutor.execute(assistContentRequester$AssistDataReceiver$$ExternalSyntheticLambda0);
        }

        public final void onHandleAssistScreenshot(Bitmap bitmap) {
        }
    }
}
