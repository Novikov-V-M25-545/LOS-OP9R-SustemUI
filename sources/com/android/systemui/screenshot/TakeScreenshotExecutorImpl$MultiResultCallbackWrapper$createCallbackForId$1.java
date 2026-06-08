package com.android.systemui.screenshot;

import android.os.Trace;
import android.util.Log;
import com.android.systemui.screenshot.TakeScreenshotExecutorImpl;
import com.android.systemui.screenshot.TakeScreenshotService;
import java.util.List;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class TakeScreenshotExecutorImpl$MultiResultCallbackWrapper$createCallbackForId$1 implements TakeScreenshotService.RequestCallback {
    public /* synthetic */ int $id;
    public /* synthetic */ TakeScreenshotExecutorImpl.MultiResultCallbackWrapper this$0;

    public final void endTrace(String str) {
        List list = TakeScreenshotExecutorImpl.ALLOWED_DISPLAY_TYPES;
        int i = this.$id;
        Log.d("Screenshot", "Finished waiting for id=" + i + ". " + str);
        Trace.asyncTraceForTrackEnd(4096L, "Screenshot", i);
        Trace.instantForTrack(4096L, "Screenshot", str);
    }

    @Override // com.android.systemui.screenshot.TakeScreenshotService.RequestCallback
    public final void onFinish() {
        int i = this.$id;
        endTrace("onFinish id=" + i);
        TakeScreenshotExecutorImpl.MultiResultCallbackWrapper multiResultCallbackWrapper = this.this$0;
        multiResultCallbackWrapper.idsPending.remove(Integer.valueOf(i));
        TakeScreenshotExecutorImpl.MultiResultCallbackWrapper.access$reportToOriginalIfNeeded(multiResultCallbackWrapper);
    }

    @Override // com.android.systemui.screenshot.TakeScreenshotService.RequestCallback
    public final void reportError() {
        int i = this.$id;
        endTrace("reportError id=" + i);
        TakeScreenshotExecutorImpl.MultiResultCallbackWrapper multiResultCallbackWrapper = this.this$0;
        multiResultCallbackWrapper.idsWithErrors.add(Integer.valueOf(i));
        multiResultCallbackWrapper.idsPending.remove(Integer.valueOf(i));
        TakeScreenshotExecutorImpl.MultiResultCallbackWrapper.access$reportToOriginalIfNeeded(multiResultCallbackWrapper);
    }
}
