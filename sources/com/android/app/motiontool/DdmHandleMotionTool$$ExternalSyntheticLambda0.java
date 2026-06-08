package com.android.app.motiontool;

import android.media.permission.SafeCloseable;
import android.util.Log;
import android.view.View;
import com.android.app.motiontool.BeginTraceResponse;
import com.android.app.motiontool.EndTraceResponse;
import com.android.app.motiontool.MotionToolsResponse;
import com.android.app.motiontool.PollTraceResponse;
import com.android.app.viewcapture.data.MotionWindowData;
import com.google.protobuf.GeneratedMessageLite;
import java.lang.invoke.VarHandle;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class DdmHandleMotionTool$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ MotionToolsResponse.Builder f$0;
    public /* synthetic */ DdmHandleMotionTool f$1;
    public /* synthetic */ GeneratedMessageLite f$2;

    public /* synthetic */ DdmHandleMotionTool$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        MotionWindowData motionWindowDataPollTrace;
        int i;
        switch (this.$r8$classId) {
            case 0:
                MotionToolsResponse.Builder builder = this.f$0;
                DdmHandleMotionTool ddmHandleMotionTool = this.f$1;
                EndTraceRequest endTraceRequest = (EndTraceRequest) this.f$2;
                EndTraceResponse.Builder builderNewBuilder = EndTraceResponse.newBuilder();
                MotionToolManager motionToolManager = ddmHandleMotionTool.motionToolManager;
                int traceId = endTraceRequest.getTraceId();
                synchronized (motionToolManager) {
                    Log.d("MotionToolManager", "End Trace for id: " + traceId);
                    Object obj = motionToolManager.traces.get(Integer.valueOf(traceId));
                    if (obj == null) {
                        throw new UnknownTraceIdException(traceId);
                    }
                    motionWindowDataPollTrace = motionToolManager.pollTrace(traceId);
                    ((MotionToolManager$beginTrace$1) ((TraceMetadata) obj).stopTrace).invoke();
                    motionToolManager.traces.remove(Integer.valueOf(traceId));
                }
                builderNewBuilder.copyOnWrite();
                EndTraceResponse.access$100((EndTraceResponse) builderNewBuilder.instance, motionWindowDataPollTrace);
                builder.copyOnWrite();
                MotionToolsResponse.access$1100((MotionToolsResponse) builder.instance, (EndTraceResponse) builderNewBuilder.build());
                break;
            case 1:
                MotionToolsResponse.Builder builder2 = this.f$0;
                DdmHandleMotionTool ddmHandleMotionTool2 = this.f$1;
                BeginTraceRequest beginTraceRequest = (BeginTraceRequest) this.f$2;
                BeginTraceResponse.Builder builderNewBuilder2 = BeginTraceResponse.newBuilder();
                MotionToolManager motionToolManager2 = ddmHandleMotionTool2.motionToolManager;
                String rootWindow = beginTraceRequest.getWindow().getRootWindow();
                synchronized (motionToolManager2) {
                    i = motionToolManager2.traceIdCounter + 1;
                    motionToolManager2.traceIdCounter = i;
                    Log.d("MotionToolManager", "Begin Trace for id: " + i);
                    View rootView = motionToolManager2.windowManagerGlobal.getRootView(rootWindow);
                    if (rootView == null) {
                        throw new WindowNotFoundException(rootWindow);
                    }
                    SafeCloseable safeCloseableStartCapture = motionToolManager2.viewCapture.startCapture(rootView, rootWindow);
                    Map map = motionToolManager2.traces;
                    Integer numValueOf = Integer.valueOf(i);
                    MotionToolManager$beginTrace$1 motionToolManager$beginTrace$1 = new MotionToolManager$beginTrace$1(0, safeCloseableStartCapture, SafeCloseable.class, "close", "close()V", 0);
                    TraceMetadata traceMetadata = new TraceMetadata();
                    traceMetadata.windowId = rootWindow;
                    traceMetadata.lastPolledTime = 0L;
                    traceMetadata.stopTrace = motionToolManager$beginTrace$1;
                    VarHandle.storeStoreFence();
                    map.put(numValueOf, traceMetadata);
                }
                builderNewBuilder2.copyOnWrite();
                BeginTraceResponse.access$100((BeginTraceResponse) builderNewBuilder2.instance, i);
                builder2.copyOnWrite();
                MotionToolsResponse.access$800((MotionToolsResponse) builder2.instance, (BeginTraceResponse) builderNewBuilder2.build());
                break;
            default:
                MotionToolsResponse.Builder builder3 = this.f$0;
                DdmHandleMotionTool ddmHandleMotionTool3 = this.f$1;
                PollTraceRequest pollTraceRequest = (PollTraceRequest) this.f$2;
                PollTraceResponse.Builder builderNewBuilder3 = PollTraceResponse.newBuilder();
                MotionWindowData motionWindowDataPollTrace2 = ddmHandleMotionTool3.motionToolManager.pollTrace(pollTraceRequest.getTraceId());
                builderNewBuilder3.copyOnWrite();
                PollTraceResponse.access$100((PollTraceResponse) builderNewBuilder3.instance, motionWindowDataPollTrace2);
                builder3.copyOnWrite();
                MotionToolsResponse.access$1400((MotionToolsResponse) builder3.instance, (PollTraceResponse) builderNewBuilder3.build());
                break;
        }
        return Unit.INSTANCE;
    }
}
