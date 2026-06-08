package com.android.wm.shell.desktopmode.data.persistence;

import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.MapEntryLite;
import com.google.protobuf.MapFieldLite;
import com.google.protobuf.Parser;
import com.google.protobuf.WireFormat$FieldType;
import java.io.InputStream;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DesktopPersistentRepositories extends GeneratedMessageLite {
    private static final DesktopPersistentRepositories DEFAULT_INSTANCE;
    public static final int DESKTOP_REPO_BY_USER_FIELD_NUMBER = 1;
    private static volatile Parser PARSER;
    private MapFieldLite desktopRepoByUser_ = MapFieldLite.EMPTY_MAP_FIELD;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Builder extends GeneratedMessageLite.Builder {
        public final void putDesktopRepoByUser(int i, DesktopRepositoryState desktopRepositoryState) {
            copyOnWrite();
            DesktopPersistentRepositories.m2619$$Nest$mgetMutableDesktopRepoByUserMap((DesktopPersistentRepositories) this.instance).put(Integer.valueOf(i), desktopRepositoryState);
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public abstract class DesktopRepoByUserDefaultEntryHolder {
        public static final MapEntryLite defaultEntry = MapEntryLite.newDefaultInstance(WireFormat$FieldType.INT32, 0, WireFormat$FieldType.MESSAGE, DesktopRepositoryState.getDefaultInstance());
    }

    /* JADX INFO: renamed from: -$$Nest$mgetMutableDesktopRepoByUserMap, reason: not valid java name */
    public static MapFieldLite m2619$$Nest$mgetMutableDesktopRepoByUserMap(DesktopPersistentRepositories desktopPersistentRepositories) {
        if (!desktopPersistentRepositories.desktopRepoByUser_.isMutable()) {
            desktopPersistentRepositories.desktopRepoByUser_ = desktopPersistentRepositories.desktopRepoByUser_.mutableCopy();
        }
        return desktopPersistentRepositories.desktopRepoByUser_;
    }

    static {
        DesktopPersistentRepositories desktopPersistentRepositories = new DesktopPersistentRepositories();
        DEFAULT_INSTANCE = desktopPersistentRepositories;
        GeneratedMessageLite.registerDefaultInstance(DesktopPersistentRepositories.class, desktopPersistentRepositories);
    }

    public static DesktopPersistentRepositories getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static DesktopPersistentRepositories parseFrom(InputStream inputStream) {
        return (DesktopPersistentRepositories) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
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
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u00012", new Object[]{"desktopRepoByUser_", DesktopRepoByUserDefaultEntryHolder.defaultEntry});
            case 3:
                return new DesktopPersistentRepositories();
            case 4:
                return new Builder(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                Parser parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (DesktopPersistentRepositories.class) {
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

    public final Map getDesktopRepoByUserMap() {
        return Collections.unmodifiableMap(this.desktopRepoByUser_);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final DesktopRepositoryState getDesktopRepoByUserOrDefault(int i, DesktopRepositoryState desktopRepositoryState) {
        MapFieldLite mapFieldLite = this.desktopRepoByUser_;
        return mapFieldLite.containsKey(Integer.valueOf(i)) ? (DesktopRepositoryState) mapFieldLite.get(Integer.valueOf(i)) : desktopRepositoryState;
    }
}
