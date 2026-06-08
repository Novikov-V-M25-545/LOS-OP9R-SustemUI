package com.android.wm.shell.desktopmode.data.persistence;

import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Parser;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class Rect extends GeneratedMessageLite {
    public static final int BOTTOM_FIELD_NUMBER = 4;
    private static final Rect DEFAULT_INSTANCE;
    public static final int LEFT_FIELD_NUMBER = 1;
    private static volatile Parser PARSER = null;
    public static final int RIGHT_FIELD_NUMBER = 3;
    public static final int TOP_FIELD_NUMBER = 2;
    private int bitField0_;
    private int bottom_;
    private int left_;
    private int right_;
    private int top_;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Builder extends GeneratedMessageLite.Builder {
    }

    /* JADX INFO: renamed from: -$$Nest$msetBottom, reason: not valid java name */
    public static void m2629$$Nest$msetBottom(Rect rect, int i) {
        rect.bitField0_ |= 8;
        rect.bottom_ = i;
    }

    /* JADX INFO: renamed from: -$$Nest$msetLeft, reason: not valid java name */
    public static void m2630$$Nest$msetLeft(Rect rect, int i) {
        rect.bitField0_ |= 1;
        rect.left_ = i;
    }

    /* JADX INFO: renamed from: -$$Nest$msetRight, reason: not valid java name */
    public static void m2631$$Nest$msetRight(Rect rect, int i) {
        rect.bitField0_ |= 4;
        rect.right_ = i;
    }

    /* JADX INFO: renamed from: -$$Nest$msetTop, reason: not valid java name */
    public static void m2632$$Nest$msetTop(Rect rect, int i) {
        rect.bitField0_ |= 2;
        rect.top_ = i;
    }

    static {
        Rect rect = new Rect();
        DEFAULT_INSTANCE = rect;
        GeneratedMessageLite.registerDefaultInstance(Rect.class, rect);
    }

    public static Rect getDefaultInstance() {
        return DEFAULT_INSTANCE;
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
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001င\u0000\u0002င\u0001\u0003င\u0002\u0004င\u0003", new Object[]{"bitField0_", "left_", "top_", "right_", "bottom_"});
            case 3:
                return new Rect();
            case 4:
                return new Builder(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                Parser parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (Rect.class) {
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

    public final int getBottom() {
        return this.bottom_;
    }

    public final int getLeft() {
        return this.left_;
    }

    public final int getRight() {
        return this.right_;
    }

    public final int getTop() {
        return this.top_;
    }
}
