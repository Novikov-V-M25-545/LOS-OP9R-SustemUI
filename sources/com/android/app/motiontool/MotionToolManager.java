package com.android.app.motiontool;

import android.content.Context;
import android.view.View;
import android.view.WindowManagerGlobal;
import com.android.app.viewcapture.SimpleViewCapture;
import com.android.app.viewcapture.ViewCapture$$ExternalSyntheticLambda2;
import com.android.app.viewcapture.ViewCapture$$ExternalSyntheticLambda3;
import com.android.app.viewcapture.data.FrameData;
import com.android.app.viewcapture.data.MotionWindowData;
import com.google.protobuf.Internal;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import java.util.function.Function;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class MotionToolManager {
    public static final Companion Companion = new Companion();
    public static MotionToolManager INSTANCE;
    public int traceIdCounter;
    public Map traces;
    public SimpleViewCapture viewCapture;
    public WindowManagerGlobal windowManagerGlobal;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Companion {
    }

    public final MotionWindowData getDataFromViewCapture(TraceMetadata traceMetadata) throws WindowNotFoundException {
        MotionWindowData motionWindowData;
        String str = traceMetadata.windowId;
        View rootView = this.windowManagerGlobal.getRootView(str);
        if (rootView == null) {
            throw new WindowNotFoundException(str);
        }
        SimpleViewCapture simpleViewCapture = this.viewCapture;
        simpleViewCapture.getClass();
        ArrayList arrayList = new ArrayList();
        Context applicationContext = rootView.getContext().getApplicationContext();
        ViewCapture$$ExternalSyntheticLambda2 viewCapture$$ExternalSyntheticLambda2 = new ViewCapture$$ExternalSyntheticLambda2();
        viewCapture$$ExternalSyntheticLambda2.f$0 = rootView;
        VarHandle.storeStoreFence();
        CompletableFuture windowData = simpleViewCapture.getWindowData(applicationContext, arrayList, viewCapture$$ExternalSyntheticLambda2);
        ViewCapture$$ExternalSyntheticLambda3 viewCapture$$ExternalSyntheticLambda3 = new ViewCapture$$ExternalSyntheticLambda3(0);
        viewCapture$$ExternalSyntheticLambda3.f$0 = arrayList;
        VarHandle.storeStoreFence();
        Optional optional = (Optional) windowData.thenApply((Function) viewCapture$$ExternalSyntheticLambda3).get();
        if (optional == null || (motionWindowData = (MotionWindowData) optional.orElse(null)) == null) {
            return (MotionWindowData) MotionWindowData.newBuilder().build();
        }
        Internal.ProtobufList frameDataList = motionWindowData.getFrameDataList();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : frameDataList) {
            if (((FrameData) obj).getTimestamp() > traceMetadata.lastPolledTime) {
                arrayList2.add(obj);
            }
        }
        MotionWindowData.Builder builder = (MotionWindowData.Builder) motionWindowData.toBuilder();
        builder.copyOnWrite();
        MotionWindowData.access$500((MotionWindowData) builder.instance);
        builder.copyOnWrite();
        MotionWindowData.access$400((MotionWindowData) builder.instance, arrayList2);
        return (MotionWindowData) builder.build();
    }

    public final synchronized MotionWindowData pollTrace(int i) {
        MotionWindowData dataFromViewCapture;
        Object obj = this.traces.get(Integer.valueOf(i));
        if (obj == null) {
            throw new UnknownTraceIdException(i);
        }
        TraceMetadata traceMetadata = (TraceMetadata) obj;
        dataFromViewCapture = getDataFromViewCapture(traceMetadata);
        traceMetadata.updateLastPolledTime(dataFromViewCapture);
        return dataFromViewCapture;
    }

    public final synchronized void reset() {
        try {
            Iterator it = this.traces.values().iterator();
            while (it.hasNext()) {
                ((TraceMetadata) it.next()).stopTrace.invoke();
            }
            this.traces.clear();
            this.traceIdCounter = 0;
        } catch (Throwable th) {
            throw th;
        }
    }
}
