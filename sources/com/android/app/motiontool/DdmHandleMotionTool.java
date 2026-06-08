package com.android.app.motiontool;

import android.ddm.DdmHandle;
import com.android.app.motiontool.ErrorResponse;
import com.android.app.motiontool.HandshakeResponse;
import com.android.app.motiontool.MotionToolsResponse;
import com.google.protobuf.InvalidProtocolBufferException;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;
import org.apache.harmony.dalvik.ddmc.Chunk;
import org.apache.harmony.dalvik.ddmc.ChunkHandler;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DdmHandleMotionTool extends DdmHandle {
    public static DdmHandleMotionTool INSTANCE;
    public MotionToolManager motionToolManager;
    public static final Companion Companion = new Companion();
    public static final int CHUNK_MOTO = ChunkHandler.type("MOTO");

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Companion {
    }

    public static void tryCatchingMotionToolManagerExceptions(MotionToolsResponse.Builder builder, Function0 function0) {
        try {
            function0.invoke();
        } catch (UnknownTraceIdException e) {
            int traceId = e.getTraceId();
            ErrorResponse.Builder builderNewBuilder = ErrorResponse.newBuilder();
            builderNewBuilder.copyOnWrite();
            ErrorResponse.access$100((ErrorResponse) builderNewBuilder.instance, ErrorResponse.Code.UNKNOWN_TRACE_ID);
            builderNewBuilder.copyOnWrite();
            ErrorResponse.access$300((ErrorResponse) builderNewBuilder.instance, "No running Trace found with traceId " + traceId);
            builder.setError(builderNewBuilder);
        } catch (WindowNotFoundException e2) {
            String windowId = e2.getWindowId();
            ErrorResponse.Builder builderNewBuilder2 = ErrorResponse.newBuilder();
            builderNewBuilder2.copyOnWrite();
            ErrorResponse.access$100((ErrorResponse) builderNewBuilder2.instance, ErrorResponse.Code.WINDOW_NOT_FOUND);
            builderNewBuilder2.copyOnWrite();
            ErrorResponse.access$300((ErrorResponse) builderNewBuilder2.instance, "No window found with windowId " + windowId);
            builder.setError(builderNewBuilder2);
        }
    }

    public final Chunk handleChunk(Chunk chunk) {
        MotionToolsResponse motionToolsResponse;
        int i = 0;
        try {
            MotionToolsRequest from = MotionToolsRequest.parseFrom(DdmHandle.wrapChunk(chunk).array());
            int number = from.getTypeCase().getNumber();
            if (number != 1) {
                int i2 = 2;
                if (number == 2) {
                    BeginTraceRequest beginTrace = from.getBeginTrace();
                    MotionToolsResponse.Builder builderNewBuilder = MotionToolsResponse.newBuilder();
                    builderNewBuilder.getClass();
                    DdmHandleMotionTool$$ExternalSyntheticLambda0 ddmHandleMotionTool$$ExternalSyntheticLambda0 = new DdmHandleMotionTool$$ExternalSyntheticLambda0(i);
                    ddmHandleMotionTool$$ExternalSyntheticLambda0.f$0 = builderNewBuilder;
                    ddmHandleMotionTool$$ExternalSyntheticLambda0.f$1 = this;
                    ddmHandleMotionTool$$ExternalSyntheticLambda0.f$2 = beginTrace;
                    VarHandle.storeStoreFence();
                    tryCatchingMotionToolManagerExceptions(builderNewBuilder, ddmHandleMotionTool$$ExternalSyntheticLambda0);
                    motionToolsResponse = (MotionToolsResponse) builderNewBuilder.build();
                } else if (number == 3) {
                    EndTraceRequest endTrace = from.getEndTrace();
                    MotionToolsResponse.Builder builderNewBuilder2 = MotionToolsResponse.newBuilder();
                    builderNewBuilder2.getClass();
                    DdmHandleMotionTool$$ExternalSyntheticLambda0 ddmHandleMotionTool$$ExternalSyntheticLambda02 = new DdmHandleMotionTool$$ExternalSyntheticLambda0(i);
                    ddmHandleMotionTool$$ExternalSyntheticLambda02.f$0 = builderNewBuilder2;
                    ddmHandleMotionTool$$ExternalSyntheticLambda02.f$1 = this;
                    ddmHandleMotionTool$$ExternalSyntheticLambda02.f$2 = endTrace;
                    VarHandle.storeStoreFence();
                    tryCatchingMotionToolManagerExceptions(builderNewBuilder2, ddmHandleMotionTool$$ExternalSyntheticLambda02);
                    motionToolsResponse = (MotionToolsResponse) builderNewBuilder2.build();
                } else if (number != 4) {
                    MotionToolsResponse.Builder builderNewBuilder3 = MotionToolsResponse.newBuilder();
                    ErrorResponse.Builder builderNewBuilder4 = ErrorResponse.newBuilder();
                    ErrorResponse.Code code = ErrorResponse.Code.INVALID_REQUEST;
                    builderNewBuilder4.copyOnWrite();
                    ErrorResponse.access$100((ErrorResponse) builderNewBuilder4.instance, code);
                    builderNewBuilder4.copyOnWrite();
                    ErrorResponse.access$300((ErrorResponse) builderNewBuilder4.instance, "Unknown request type");
                    builderNewBuilder3.setError(builderNewBuilder4);
                    motionToolsResponse = (MotionToolsResponse) builderNewBuilder3.build();
                } else {
                    PollTraceRequest pollTrace = from.getPollTrace();
                    MotionToolsResponse.Builder builderNewBuilder5 = MotionToolsResponse.newBuilder();
                    builderNewBuilder5.getClass();
                    DdmHandleMotionTool$$ExternalSyntheticLambda0 ddmHandleMotionTool$$ExternalSyntheticLambda03 = new DdmHandleMotionTool$$ExternalSyntheticLambda0(i2);
                    ddmHandleMotionTool$$ExternalSyntheticLambda03.f$0 = builderNewBuilder5;
                    ddmHandleMotionTool$$ExternalSyntheticLambda03.f$1 = this;
                    ddmHandleMotionTool$$ExternalSyntheticLambda03.f$2 = pollTrace;
                    VarHandle.storeStoreFence();
                    tryCatchingMotionToolManagerExceptions(builderNewBuilder5, ddmHandleMotionTool$$ExternalSyntheticLambda03);
                    motionToolsResponse = (MotionToolsResponse) builderNewBuilder5.build();
                }
            } else {
                HandshakeRequest handshake = from.getHandshake();
                MotionToolManager motionToolManager = this.motionToolManager;
                WindowIdentifier window = handshake.getWindow();
                synchronized (motionToolManager) {
                    i = motionToolManager.windowManagerGlobal.getRootView(window.getRootWindow()) == null ? 0 : 1;
                }
                HandshakeResponse.Status status = i != 0 ? HandshakeResponse.Status.OK : HandshakeResponse.Status.WINDOW_NOT_FOUND;
                MotionToolsResponse.Builder builderNewBuilder6 = MotionToolsResponse.newBuilder();
                HandshakeResponse.Builder builderNewBuilder7 = HandshakeResponse.newBuilder();
                builderNewBuilder7.copyOnWrite();
                HandshakeResponse.access$300((HandshakeResponse) builderNewBuilder7.instance);
                builderNewBuilder7.copyOnWrite();
                HandshakeResponse.access$100((HandshakeResponse) builderNewBuilder7.instance, status);
                builderNewBuilder6.copyOnWrite();
                MotionToolsResponse.access$500((MotionToolsResponse) builderNewBuilder6.instance, (HandshakeResponse) builderNewBuilder7.build());
                motionToolsResponse = (MotionToolsResponse) builderNewBuilder6.build();
            }
            byte[] byteArray = motionToolsResponse.toByteArray();
            return new Chunk(CHUNK_MOTO, byteArray, 0, byteArray.length);
        } catch (InvalidProtocolBufferException unused) {
            MotionToolsResponse.Builder builderNewBuilder8 = MotionToolsResponse.newBuilder();
            ErrorResponse.Builder builderNewBuilder9 = ErrorResponse.newBuilder();
            ErrorResponse.Code code2 = ErrorResponse.Code.INVALID_REQUEST;
            builderNewBuilder9.copyOnWrite();
            ErrorResponse.access$100((ErrorResponse) builderNewBuilder9.instance, code2);
            builderNewBuilder9.copyOnWrite();
            ErrorResponse.access$300((ErrorResponse) builderNewBuilder9.instance, "Invalid request format (Protobuf parse exception)");
            builderNewBuilder8.setError(builderNewBuilder9);
            byte[] byteArray2 = ((MotionToolsResponse) builderNewBuilder8.build()).toByteArray();
            return new Chunk(CHUNK_MOTO, byteArray2, 0, byteArray2.length);
        }
    }

    public final void onConnected() {
    }

    public final void onDisconnected() {
    }
}
