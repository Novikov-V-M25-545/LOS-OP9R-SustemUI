package com.android.systemui.qs.pipeline.shared.logging;

import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.qs.pipeline.shared.TileSpec;
import java.util.List;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class QSPipelineLogger {
    public LogBuffer restoreLogBuffer;
    public LogBuffer tileAutoAddLogBuffer;
    public LogBuffer tileListLogBuffer;
    public LogBuffer upgraderLogBuffer;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class RestorePreprocessorStep {
        public static final /* synthetic */ RestorePreprocessorStep[] $VALUES;
        public static final RestorePreprocessorStep POSTPROCESSING;
        public static final RestorePreprocessorStep PREPROCESSING;

        static {
            RestorePreprocessorStep restorePreprocessorStep = new RestorePreprocessorStep("PREPROCESSING", 0);
            PREPROCESSING = restorePreprocessorStep;
            RestorePreprocessorStep restorePreprocessorStep2 = new RestorePreprocessorStep("POSTPROCESSING", 1);
            POSTPROCESSING = restorePreprocessorStep2;
            RestorePreprocessorStep[] restorePreprocessorStepArr = {restorePreprocessorStep, restorePreprocessorStep2};
            $VALUES = restorePreprocessorStepArr;
            EnumEntriesKt.enumEntries(restorePreprocessorStepArr);
        }

        public static RestorePreprocessorStep valueOf(String str) {
            return (RestorePreprocessorStep) Enum.valueOf(RestorePreprocessorStep.class, str);
        }

        public static RestorePreprocessorStep[] values() {
            return (RestorePreprocessorStep[]) $VALUES.clone();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class TileDestroyedReason {
        public static final /* synthetic */ TileDestroyedReason[] $VALUES;
        public static final TileDestroyedReason CUSTOM_TILE_USER_CHANGED;
        public static final TileDestroyedReason EXISTING_TILE_NOT_AVAILABLE;
        public static final TileDestroyedReason NEW_TILE_NOT_AVAILABLE;
        public static final TileDestroyedReason TILE_NOT_ALLOWED_FOR_HSU;
        public static final TileDestroyedReason TILE_NOT_PRESENT_IN_NEW_USER;
        public static final TileDestroyedReason TILE_REMOVED;
        private final String readable;

        static {
            TileDestroyedReason tileDestroyedReason = new TileDestroyedReason(0, "TILE_REMOVED", "Tile removed from  current set");
            TILE_REMOVED = tileDestroyedReason;
            TileDestroyedReason tileDestroyedReason2 = new TileDestroyedReason(1, "CUSTOM_TILE_USER_CHANGED", "User changed for custom tile");
            CUSTOM_TILE_USER_CHANGED = tileDestroyedReason2;
            TileDestroyedReason tileDestroyedReason3 = new TileDestroyedReason(2, "NEW_TILE_NOT_AVAILABLE", "New tile not available");
            NEW_TILE_NOT_AVAILABLE = tileDestroyedReason3;
            TileDestroyedReason tileDestroyedReason4 = new TileDestroyedReason(3, "EXISTING_TILE_NOT_AVAILABLE", "Existing tile not available");
            EXISTING_TILE_NOT_AVAILABLE = tileDestroyedReason4;
            TileDestroyedReason tileDestroyedReason5 = new TileDestroyedReason(4, "TILE_NOT_PRESENT_IN_NEW_USER", "Tile not present in new user");
            TILE_NOT_PRESENT_IN_NEW_USER = tileDestroyedReason5;
            TileDestroyedReason tileDestroyedReason6 = new TileDestroyedReason(5, "TILE_NOT_ALLOWED_FOR_HSU", "Tile not allowed for headless system user");
            TILE_NOT_ALLOWED_FOR_HSU = tileDestroyedReason6;
            TileDestroyedReason[] tileDestroyedReasonArr = {tileDestroyedReason, tileDestroyedReason2, tileDestroyedReason3, tileDestroyedReason4, tileDestroyedReason5, tileDestroyedReason6};
            $VALUES = tileDestroyedReasonArr;
            EnumEntriesKt.enumEntries(tileDestroyedReasonArr);
        }

        public TileDestroyedReason(int i, String str, String str2) {
            this.readable = str2;
        }

        public static TileDestroyedReason valueOf(String str) {
            return (TileDestroyedReason) Enum.valueOf(TileDestroyedReason.class, str);
        }

        public static TileDestroyedReason[] values() {
            return (TileDestroyedReason[]) $VALUES.clone();
        }

        public final String getReadable() {
            return this.readable;
        }
    }

    public final void logParsedTiles(int i, List list, boolean z) {
        LogBuffer logBuffer = this.tileListLogBuffer;
        LogMessage logMessageObtain = logBuffer.obtain("QSTileListLog", LogLevel.DEBUG, new QSPipelineLogger$$ExternalSyntheticLambda0(17), null);
        LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
        logMessageImpl.str1 = list.toString();
        logMessageImpl.bool1 = z;
        logMessageImpl.int1 = i;
        logBuffer.commit(logMessageObtain);
    }

    public final void logRestoreProcessorApplied(String str, RestorePreprocessorStep restorePreprocessorStep) {
        LogBuffer logBuffer = this.restoreLogBuffer;
        LogMessage logMessageObtain = logBuffer.obtain("QSRestoreLog", LogLevel.DEBUG, new QSPipelineLogger$$ExternalSyntheticLambda0(3), null);
        LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
        logMessageImpl.str1 = str;
        logMessageImpl.str2 = restorePreprocessorStep.name();
        logBuffer.commit(logMessageObtain);
    }

    public final void logTileDestroyed(TileSpec tileSpec, TileDestroyedReason tileDestroyedReason) {
        LogBuffer logBuffer = this.tileListLogBuffer;
        LogMessage logMessageObtain = logBuffer.obtain("QSTileListLog", LogLevel.DEBUG, new QSPipelineLogger$$ExternalSyntheticLambda0(18), null);
        LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
        logMessageImpl.str1 = tileSpec.toString();
        logMessageImpl.str2 = tileDestroyedReason.getReadable();
        logBuffer.commit(logMessageObtain);
    }
}
