package com.android.wm.shell.desktopmode.data.persistence;

import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.MapEntryLite;
import com.google.protobuf.MapFieldLite;
import com.google.protobuf.Parser;
import com.google.protobuf.WireFormat$FieldType;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class PreservedDisplay extends GeneratedMessageLite {
    public static final int ACTIVE_DESK_ID_FIELD_NUMBER = 2;
    private static final PreservedDisplay DEFAULT_INSTANCE;
    private static volatile Parser PARSER = null;
    public static final int PRESERVED_DESKTOP_FIELD_NUMBER = 1;
    private int activeDeskId_;
    private int bitField0_;
    private MapFieldLite preservedDesktop_ = MapFieldLite.EMPTY_MAP_FIELD;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Builder extends GeneratedMessageLite.Builder {
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public abstract class PreservedDesktopDefaultEntryHolder {
        public static final MapEntryLite defaultEntry = MapEntryLite.newDefaultInstance(WireFormat$FieldType.INT32, 0, WireFormat$FieldType.MESSAGE, Desktop.getDefaultInstance());
    }

    /* JADX INFO: renamed from: -$$Nest$mgetMutablePreservedDesktopMap, reason: not valid java name */
    public static MapFieldLite m2627$$Nest$mgetMutablePreservedDesktopMap(PreservedDisplay preservedDisplay) {
        if (!preservedDisplay.preservedDesktop_.isMutable()) {
            preservedDisplay.preservedDesktop_ = preservedDisplay.preservedDesktop_.mutableCopy();
        }
        return preservedDisplay.preservedDesktop_;
    }

    /* JADX INFO: renamed from: -$$Nest$msetActiveDeskId, reason: not valid java name */
    public static void m2628$$Nest$msetActiveDeskId(PreservedDisplay preservedDisplay, int i) {
        preservedDisplay.bitField0_ |= 1;
        preservedDisplay.activeDeskId_ = i;
    }

    static {
        PreservedDisplay preservedDisplay = new PreservedDisplay();
        DEFAULT_INSTANCE = preservedDisplay;
        GeneratedMessageLite.registerDefaultInstance(PreservedDisplay.class, preservedDisplay);
    }

    public static PreservedDisplay getDefaultInstance() {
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
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0001\u0000\u0000\u00012\u0002င\u0000", new Object[]{"bitField0_", "preservedDesktop_", PreservedDesktopDefaultEntryHolder.defaultEntry, "activeDeskId_"});
            case 3:
                return new PreservedDisplay();
            case 4:
                return new Builder(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                Parser parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (PreservedDisplay.class) {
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

    public final Map getPreservedDesktop() {
        return Collections.unmodifiableMap(this.preservedDesktop_);
    }
}
