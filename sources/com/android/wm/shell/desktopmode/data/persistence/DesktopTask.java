package com.android.wm.shell.desktopmode.data.persistence;

import com.android.wm.shell.desktopmode.data.persistence.DesktopTaskState;
import com.android.wm.shell.desktopmode.data.persistence.DesktopTaskTilingState;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Parser;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DesktopTask extends GeneratedMessageLite {
    private static final DesktopTask DEFAULT_INSTANCE;
    public static final int DESKTOP_TASK_STATE_FIELD_NUMBER = 2;
    public static final int DESKTOP_TASK_TILING_STATE_FIELD_NUMBER = 3;
    private static volatile Parser PARSER = null;
    public static final int TASK_BOUNDS_FIELD_NUMBER = 4;
    public static final int TASK_ID_FIELD_NUMBER = 1;
    private int bitField0_;
    private int desktopTaskState_;
    private int desktopTaskTilingState_ = 1;
    private Rect taskBounds_;
    private int taskId_;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Builder extends GeneratedMessageLite.Builder {
    }

    /* JADX INFO: renamed from: -$$Nest$msetDesktopTaskState, reason: not valid java name */
    public static void m2623$$Nest$msetDesktopTaskState(DesktopTask desktopTask, DesktopTaskState desktopTaskState) {
        desktopTask.getClass();
        desktopTask.desktopTaskState_ = desktopTaskState.getNumber();
        desktopTask.bitField0_ |= 2;
    }

    /* JADX INFO: renamed from: -$$Nest$msetDesktopTaskTilingState, reason: not valid java name */
    public static void m2624$$Nest$msetDesktopTaskTilingState(DesktopTask desktopTask, DesktopTaskTilingState desktopTaskTilingState) {
        desktopTask.getClass();
        desktopTask.desktopTaskTilingState_ = desktopTaskTilingState.getNumber();
        desktopTask.bitField0_ |= 4;
    }

    /* JADX INFO: renamed from: -$$Nest$msetTaskBounds, reason: not valid java name */
    public static void m2625$$Nest$msetTaskBounds(DesktopTask desktopTask, Rect rect) {
        desktopTask.getClass();
        desktopTask.taskBounds_ = rect;
        desktopTask.bitField0_ |= 8;
    }

    /* JADX INFO: renamed from: -$$Nest$msetTaskId, reason: not valid java name */
    public static void m2626$$Nest$msetTaskId(DesktopTask desktopTask, int i) {
        desktopTask.bitField0_ |= 1;
        desktopTask.taskId_ = i;
    }

    static {
        DesktopTask desktopTask = new DesktopTask();
        DEFAULT_INSTANCE = desktopTask;
        GeneratedMessageLite.registerDefaultInstance(DesktopTask.class, desktopTask);
    }

    public static DesktopTask getDefaultInstance() {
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
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001င\u0000\u0002᠌\u0001\u0003᠌\u0002\u0004ဉ\u0003", new Object[]{"bitField0_", "taskId_", "desktopTaskState_", DesktopTaskState.DesktopTaskStateVerifier.INSTANCE, "desktopTaskTilingState_", DesktopTaskTilingState.DesktopTaskTilingStateVerifier.INSTANCE, "taskBounds_"});
            case 3:
                return new DesktopTask();
            case 4:
                return new Builder(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                Parser parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (DesktopTask.class) {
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

    public final DesktopTaskState getDesktopTaskState() {
        int i = this.desktopTaskState_;
        DesktopTaskState desktopTaskState = DesktopTaskState.VISIBLE;
        DesktopTaskState desktopTaskState2 = i != 0 ? i != 1 ? null : DesktopTaskState.MINIMIZED : desktopTaskState;
        return desktopTaskState2 == null ? desktopTaskState : desktopTaskState2;
    }

    public final DesktopTaskTilingState getDesktopTaskTilingState() {
        DesktopTaskTilingState desktopTaskTilingStateForNumber = DesktopTaskTilingState.forNumber(this.desktopTaskTilingState_);
        return desktopTaskTilingStateForNumber == null ? DesktopTaskTilingState.NONE : desktopTaskTilingStateForNumber;
    }

    public final Rect getTaskBounds() {
        Rect rect = this.taskBounds_;
        return rect == null ? Rect.getDefaultInstance() : rect;
    }

    public final int getTaskId() {
        return this.taskId_;
    }
}
