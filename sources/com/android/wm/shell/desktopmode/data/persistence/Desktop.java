package com.android.wm.shell.desktopmode.data.persistence;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.AbstractProtobufList;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.IntArrayList;
import com.google.protobuf.Internal;
import com.google.protobuf.MapEntryLite;
import com.google.protobuf.MapFieldLite;
import com.google.protobuf.Parser;
import com.google.protobuf.WireFormat$FieldType;
import java.util.Arrays;
import java.util.Collections;
import java.util.Map;
import java.util.RandomAccess;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class Desktop extends GeneratedMessageLite {
    private static final Desktop DEFAULT_INSTANCE;
    public static final int DESKTOP_ID_FIELD_NUMBER = 2;
    public static final int DISPLAY_ID_FIELD_NUMBER = 1;
    private static volatile Parser PARSER = null;
    public static final int TASKS_BY_TASK_ID_FIELD_NUMBER = 3;
    public static final int UNIQUE_DISPLAY_ID_FIELD_NUMBER = 5;
    public static final int Z_ORDERED_TASKS_FIELD_NUMBER = 4;
    private int bitField0_;
    private int desktopId_;
    private int displayId_;
    private MapFieldLite tasksByTaskId_ = MapFieldLite.EMPTY_MAP_FIELD;
    private Internal.IntList zOrderedTasks_ = IntArrayList.EMPTY_LIST;
    private String uniqueDisplayId_ = "";

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Builder extends GeneratedMessageLite.Builder {
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public abstract class TasksByTaskIdDefaultEntryHolder {
        public static final MapEntryLite defaultEntry = MapEntryLite.newDefaultInstance(WireFormat$FieldType.INT32, 0, WireFormat$FieldType.MESSAGE, DesktopTask.getDefaultInstance());
    }

    /* JADX INFO: renamed from: -$$Nest$maddAllZOrderedTasks, reason: not valid java name */
    public static void m2613$$Nest$maddAllZOrderedTasks(Desktop desktop, Iterable iterable) {
        RandomAccess randomAccess = desktop.zOrderedTasks_;
        if (!((AbstractProtobufList) randomAccess).isMutable) {
            IntArrayList intArrayList = (IntArrayList) randomAccess;
            int i = intArrayList.size;
            int i2 = i == 0 ? 10 : i * 2;
            if (i2 < i) {
                throw new IllegalArgumentException();
            }
            desktop.zOrderedTasks_ = new IntArrayList(intArrayList.size, true, Arrays.copyOf(intArrayList.array, i2));
        }
        AbstractMessageLite.addAll(iterable, desktop.zOrderedTasks_);
    }

    /* JADX INFO: renamed from: -$$Nest$mclearZOrderedTasks, reason: not valid java name */
    public static void m2614$$Nest$mclearZOrderedTasks(Desktop desktop) {
        desktop.getClass();
        desktop.zOrderedTasks_ = IntArrayList.EMPTY_LIST;
    }

    /* JADX INFO: renamed from: -$$Nest$mgetMutableTasksByTaskIdMap, reason: not valid java name */
    public static MapFieldLite m2615$$Nest$mgetMutableTasksByTaskIdMap(Desktop desktop) {
        if (!desktop.tasksByTaskId_.isMutable()) {
            desktop.tasksByTaskId_ = desktop.tasksByTaskId_.mutableCopy();
        }
        return desktop.tasksByTaskId_;
    }

    /* JADX INFO: renamed from: -$$Nest$msetDesktopId, reason: not valid java name */
    public static void m2616$$Nest$msetDesktopId(int i, Desktop desktop) {
        desktop.bitField0_ |= 2;
        desktop.desktopId_ = i;
    }

    /* JADX INFO: renamed from: -$$Nest$msetDisplayId, reason: not valid java name */
    public static void m2617$$Nest$msetDisplayId(int i, Desktop desktop) {
        desktop.bitField0_ |= 1;
        desktop.displayId_ = i;
    }

    /* JADX INFO: renamed from: -$$Nest$msetUniqueDisplayId, reason: not valid java name */
    public static void m2618$$Nest$msetUniqueDisplayId(Desktop desktop, String str) {
        desktop.getClass();
        str.getClass();
        desktop.bitField0_ |= 4;
        desktop.uniqueDisplayId_ = str;
    }

    static {
        Desktop desktop = new Desktop();
        DEFAULT_INSTANCE = desktop;
        GeneratedMessageLite.registerDefaultInstance(Desktop.class, desktop);
    }

    public static Desktop getDefaultInstance() {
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
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0001\u0001\u0000\u0001င\u0000\u0002င\u0001\u00032\u0004\u0016\u0005ဈ\u0002", new Object[]{"bitField0_", "displayId_", "desktopId_", "tasksByTaskId_", TasksByTaskIdDefaultEntryHolder.defaultEntry, "zOrderedTasks_", "uniqueDisplayId_"});
            case 3:
                return new Desktop();
            case 4:
                return new Builder(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                Parser parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (Desktop.class) {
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

    public final int getDesktopId() {
        return this.desktopId_;
    }

    public final int getDisplayId() {
        return this.displayId_;
    }

    public final Map getTasksByTaskIdMap() {
        return Collections.unmodifiableMap(this.tasksByTaskId_);
    }

    public final String getUniqueDisplayId() {
        return this.uniqueDisplayId_;
    }

    public final int getZOrderedTasksCount() {
        return ((IntArrayList) this.zOrderedTasks_).size();
    }

    public final Internal.IntList getZOrderedTasksList() {
        return this.zOrderedTasks_;
    }
}
