package com.android.app.motiontool;

import com.android.app.motiontool.ErrorResponse;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Parser;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class MotionToolsResponse extends GeneratedMessageLite {
    public static final int BEGIN_TRACE_FIELD_NUMBER = 3;
    private static final MotionToolsResponse DEFAULT_INSTANCE;
    public static final int END_TRACE_FIELD_NUMBER = 4;
    public static final int ERROR_FIELD_NUMBER = 1;
    public static final int HANDSHAKE_FIELD_NUMBER = 2;
    private static volatile Parser PARSER = null;
    public static final int POLL_TRACE_FIELD_NUMBER = 5;
    private int typeCase_ = 0;
    private Object type_;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Builder extends GeneratedMessageLite.Builder {
        public final void setError(ErrorResponse.Builder builder) {
            copyOnWrite();
            MotionToolsResponse.access$200((MotionToolsResponse) this.instance, (ErrorResponse) builder.build());
        }
    }

    static {
        MotionToolsResponse motionToolsResponse = new MotionToolsResponse();
        DEFAULT_INSTANCE = motionToolsResponse;
        GeneratedMessageLite.registerDefaultInstance(MotionToolsResponse.class, motionToolsResponse);
    }

    public static void access$1100(MotionToolsResponse motionToolsResponse, EndTraceResponse endTraceResponse) {
        motionToolsResponse.getClass();
        motionToolsResponse.type_ = endTraceResponse;
        motionToolsResponse.typeCase_ = 4;
    }

    public static void access$1400(MotionToolsResponse motionToolsResponse, PollTraceResponse pollTraceResponse) {
        motionToolsResponse.getClass();
        motionToolsResponse.type_ = pollTraceResponse;
        motionToolsResponse.typeCase_ = 5;
    }

    public static void access$200(MotionToolsResponse motionToolsResponse, ErrorResponse errorResponse) {
        motionToolsResponse.getClass();
        motionToolsResponse.type_ = errorResponse;
        motionToolsResponse.typeCase_ = 1;
    }

    public static void access$500(MotionToolsResponse motionToolsResponse, HandshakeResponse handshakeResponse) {
        motionToolsResponse.getClass();
        motionToolsResponse.type_ = handshakeResponse;
        motionToolsResponse.typeCase_ = 2;
    }

    public static void access$800(MotionToolsResponse motionToolsResponse, BeginTraceResponse beginTraceResponse) {
        motionToolsResponse.getClass();
        motionToolsResponse.type_ = beginTraceResponse;
        motionToolsResponse.typeCase_ = 3;
    }

    public static Builder newBuilder() {
        return (Builder) DEFAULT_INSTANCE.createBuilder();
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke) {
        Parser defaultInstanceBasedParser;
        switch (methodToInvoke.ordinal()) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0005\u0001\u0000\u0001\u0005\u0005\u0000\u0000\u0000\u0001<\u0000\u0002<\u0000\u0003<\u0000\u0004<\u0000\u0005<\u0000", new Object[]{"type_", "typeCase_", ErrorResponse.class, HandshakeResponse.class, BeginTraceResponse.class, EndTraceResponse.class, PollTraceResponse.class});
            case 3:
                return new MotionToolsResponse();
            case 4:
                return new Builder(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                Parser parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (MotionToolsResponse.class) {
                    try {
                        defaultInstanceBasedParser = PARSER;
                        if (defaultInstanceBasedParser == null) {
                            defaultInstanceBasedParser = new GeneratedMessageLite.DefaultInstanceBasedParser();
                            PARSER = defaultInstanceBasedParser;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                    break;
                }
                return defaultInstanceBasedParser;
            default:
                throw new UnsupportedOperationException();
        }
    }
}
