package com.android.app.motiontool;

import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.Parser;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class HandshakeResponse extends GeneratedMessageLite {
    private static final HandshakeResponse DEFAULT_INSTANCE;
    private static volatile Parser PARSER = null;
    public static final int SERVER_VERSION_FIELD_NUMBER = 2;
    public static final int STATUS_FIELD_NUMBER = 1;
    private int bitField0_;
    private int serverVersion_;
    private int status_ = 1;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Builder extends GeneratedMessageLite.Builder {
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public enum Status implements Internal.EnumLite {
        OK(1),
        WINDOW_NOT_FOUND(2);

        private final int value;

        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class StatusVerifier implements Internal.EnumVerifier {
            public static final StatusVerifier INSTANCE = new StatusVerifier();

            @Override // com.google.protobuf.Internal.EnumVerifier
            public final boolean isInRange(int i) {
                return (i != 1 ? i != 2 ? null : Status.WINDOW_NOT_FOUND : Status.OK) != null;
            }
        }

        Status(int i) {
            this.value = i;
        }

        @Override // com.google.protobuf.Internal.EnumLite
        public final int getNumber() {
            return this.value;
        }
    }

    static {
        HandshakeResponse handshakeResponse = new HandshakeResponse();
        DEFAULT_INSTANCE = handshakeResponse;
        GeneratedMessageLite.registerDefaultInstance(HandshakeResponse.class, handshakeResponse);
    }

    public static void access$100(HandshakeResponse handshakeResponse, Status status) {
        handshakeResponse.getClass();
        handshakeResponse.status_ = status.getNumber();
        handshakeResponse.bitField0_ |= 1;
    }

    public static void access$300(HandshakeResponse handshakeResponse) {
        handshakeResponse.bitField0_ |= 2;
        handshakeResponse.serverVersion_ = 1;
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
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001", new Object[]{"bitField0_", "status_", Status.StatusVerifier.INSTANCE, "serverVersion_"});
            case 3:
                return new HandshakeResponse();
            case 4:
                return new Builder(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                Parser parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (HandshakeResponse.class) {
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
