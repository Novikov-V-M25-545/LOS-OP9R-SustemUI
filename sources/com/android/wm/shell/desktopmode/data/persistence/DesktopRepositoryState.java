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
public final class DesktopRepositoryState extends GeneratedMessageLite {
    public static final int ACTIVE_DESK_BY_UNIQUE_DISPLAY_ID_FIELD_NUMBER = 2;
    private static final DesktopRepositoryState DEFAULT_INSTANCE;
    public static final int DESKTOP_FIELD_NUMBER = 1;
    private static volatile Parser PARSER = null;
    public static final int PRESERVED_DISPLAY_BY_UNIQUE_ID_FIELD_NUMBER = 3;
    private MapFieldLite activeDeskByUniqueDisplayId_;
    private MapFieldLite desktop_;
    private MapFieldLite preservedDisplayByUniqueId_;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public abstract class ActiveDeskByUniqueDisplayIdDefaultEntryHolder {
        public static final MapEntryLite defaultEntry = MapEntryLite.newDefaultInstance(WireFormat$FieldType.STRING, "", WireFormat$FieldType.INT32, 0);
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Builder extends GeneratedMessageLite.Builder {
        public final void removeDesktop(int i) {
            copyOnWrite();
            DesktopRepositoryState.m2621$$Nest$mgetMutableDesktopMap((DesktopRepositoryState) this.instance).remove(Integer.valueOf(i));
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public abstract class DesktopDefaultEntryHolder {
        public static final MapEntryLite defaultEntry = MapEntryLite.newDefaultInstance(WireFormat$FieldType.INT32, 0, WireFormat$FieldType.MESSAGE, Desktop.getDefaultInstance());
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public abstract class PreservedDisplayByUniqueIdDefaultEntryHolder {
        public static final MapEntryLite defaultEntry = MapEntryLite.newDefaultInstance(WireFormat$FieldType.STRING, "", WireFormat$FieldType.MESSAGE, PreservedDisplay.getDefaultInstance());
    }

    /* JADX INFO: renamed from: -$$Nest$mgetMutableActiveDeskByUniqueDisplayIdMap, reason: not valid java name */
    public static MapFieldLite m2620$$Nest$mgetMutableActiveDeskByUniqueDisplayIdMap(DesktopRepositoryState desktopRepositoryState) {
        if (!desktopRepositoryState.activeDeskByUniqueDisplayId_.isMutable()) {
            desktopRepositoryState.activeDeskByUniqueDisplayId_ = desktopRepositoryState.activeDeskByUniqueDisplayId_.mutableCopy();
        }
        return desktopRepositoryState.activeDeskByUniqueDisplayId_;
    }

    /* JADX INFO: renamed from: -$$Nest$mgetMutableDesktopMap, reason: not valid java name */
    public static MapFieldLite m2621$$Nest$mgetMutableDesktopMap(DesktopRepositoryState desktopRepositoryState) {
        if (!desktopRepositoryState.desktop_.isMutable()) {
            desktopRepositoryState.desktop_ = desktopRepositoryState.desktop_.mutableCopy();
        }
        return desktopRepositoryState.desktop_;
    }

    /* JADX INFO: renamed from: -$$Nest$mgetMutablePreservedDisplayByUniqueIdMap, reason: not valid java name */
    public static MapFieldLite m2622$$Nest$mgetMutablePreservedDisplayByUniqueIdMap(DesktopRepositoryState desktopRepositoryState) {
        if (!desktopRepositoryState.preservedDisplayByUniqueId_.isMutable()) {
            desktopRepositoryState.preservedDisplayByUniqueId_ = desktopRepositoryState.preservedDisplayByUniqueId_.mutableCopy();
        }
        return desktopRepositoryState.preservedDisplayByUniqueId_;
    }

    static {
        DesktopRepositoryState desktopRepositoryState = new DesktopRepositoryState();
        DEFAULT_INSTANCE = desktopRepositoryState;
        GeneratedMessageLite.registerDefaultInstance(DesktopRepositoryState.class, desktopRepositoryState);
    }

    public DesktopRepositoryState() {
        MapFieldLite mapFieldLite = MapFieldLite.EMPTY_MAP_FIELD;
        this.desktop_ = mapFieldLite;
        this.activeDeskByUniqueDisplayId_ = mapFieldLite;
        this.preservedDisplayByUniqueId_ = mapFieldLite;
    }

    public static DesktopRepositoryState getDefaultInstance() {
        return DEFAULT_INSTANCE;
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
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0003\u0000\u0000\u0001\u0003\u0003\u0003\u0000\u0000\u00012\u00022\u00032", new Object[]{"desktop_", DesktopDefaultEntryHolder.defaultEntry, "activeDeskByUniqueDisplayId_", ActiveDeskByUniqueDisplayIdDefaultEntryHolder.defaultEntry, "preservedDisplayByUniqueId_", PreservedDisplayByUniqueIdDefaultEntryHolder.defaultEntry});
            case 3:
                return new DesktopRepositoryState();
            case 4:
                return new Builder(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                Parser parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (DesktopRepositoryState.class) {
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

    public final Map getActiveDeskByUniqueDisplayId() {
        return Collections.unmodifiableMap(this.activeDeskByUniqueDisplayId_);
    }

    public final Map getDesktopMap() {
        return Collections.unmodifiableMap(this.desktop_);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Desktop getDesktopOrDefault(int i, Desktop desktop) {
        MapFieldLite mapFieldLite = this.desktop_;
        return mapFieldLite.containsKey(Integer.valueOf(i)) ? (Desktop) mapFieldLite.get(Integer.valueOf(i)) : desktop;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Desktop getDesktopOrThrow(int i) {
        MapFieldLite mapFieldLite = this.desktop_;
        if (mapFieldLite.containsKey(Integer.valueOf(i))) {
            return (Desktop) mapFieldLite.get(Integer.valueOf(i));
        }
        throw new IllegalArgumentException();
    }

    public final Map getPreservedDisplayByUniqueIdMap() {
        return Collections.unmodifiableMap(this.preservedDisplayByUniqueId_);
    }
}
