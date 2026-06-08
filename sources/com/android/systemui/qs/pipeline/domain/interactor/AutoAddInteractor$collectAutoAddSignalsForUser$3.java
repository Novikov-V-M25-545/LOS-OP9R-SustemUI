package com.android.systemui.qs.pipeline.domain.interactor;

import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.qs.pipeline.domain.model.AutoAddSignal;
import com.android.systemui.qs.pipeline.shared.TileSpec;
import com.android.systemui.qs.pipeline.shared.logging.QSPipelineLogger;
import com.android.systemui.qs.pipeline.shared.logging.QSPipelineLogger$$ExternalSyntheticLambda0;
import java.util.Collections;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class AutoAddInteractor$collectAutoAddSignalsForUser$3 implements FlowCollector {
    public /* synthetic */ StateFlow $previouslyAdded;
    public /* synthetic */ int $userId;
    public /* synthetic */ AutoAddInteractor this$0;

    @Override // kotlinx.coroutines.flow.FlowCollector
    public final Object emit(Object obj, Continuation continuation) {
        AutoAddSignal autoAddSignal = (AutoAddSignal) obj;
        int i = this.$userId;
        AutoAddInteractor autoAddInteractor = this.this$0;
        if (autoAddSignal instanceof AutoAddSignal.Add) {
            Set set = (Set) this.$previouslyAdded.getValue();
            AutoAddSignal.Add add = (AutoAddSignal.Add) autoAddSignal;
            int i2 = add.position;
            TileSpec tileSpec = add.spec;
            if (!set.contains(tileSpec)) {
                CurrentTilesInteractor currentTilesInteractor = autoAddInteractor.currentTilesInteractor;
                if (currentTilesInteractor == null) {
                    currentTilesInteractor = null;
                }
                ((CurrentTilesInteractorImpl) currentTilesInteractor).addTile(tileSpec, i2);
                LogBuffer logBuffer = autoAddInteractor.qsPipelineLogger.tileAutoAddLogBuffer;
                LogMessage logMessageObtain = logBuffer.obtain("QSAutoAddableLog", LogLevel.DEBUG, new QSPipelineLogger$$ExternalSyntheticLambda0(2), null);
                LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
                logMessageImpl.int1 = i;
                logMessageImpl.int2 = i2;
                logMessageImpl.str1 = tileSpec.toString();
                logBuffer.commit(logMessageObtain);
                Object objMarkTileAdded = autoAddInteractor.repository.markTileAdded(i, tileSpec, continuation);
                if (objMarkTileAdded == CoroutineSingletons.COROUTINE_SUSPENDED) {
                    return objMarkTileAdded;
                }
            }
        } else if (autoAddSignal instanceof AutoAddSignal.Remove) {
            CurrentTilesInteractor currentTilesInteractor2 = autoAddInteractor.currentTilesInteractor;
            if (currentTilesInteractor2 == null) {
                currentTilesInteractor2 = null;
            }
            TileSpec tileSpec2 = ((AutoAddSignal.Remove) autoAddSignal).spec;
            ((CurrentTilesInteractorImpl) currentTilesInteractor2).removeTiles(Collections.singleton(tileSpec2));
            LogBuffer logBuffer2 = autoAddInteractor.qsPipelineLogger.tileAutoAddLogBuffer;
            LogMessage logMessageObtain2 = logBuffer2.obtain("QSAutoAddableLog", LogLevel.DEBUG, new QSPipelineLogger$$ExternalSyntheticLambda0(6), null);
            LogMessageImpl logMessageImpl2 = (LogMessageImpl) logMessageObtain2;
            logMessageImpl2.int1 = i;
            logMessageImpl2.str1 = tileSpec2.toString();
            logBuffer2.commit(logMessageObtain2);
            Object objUnmarkTileAdded = autoAddInteractor.repository.unmarkTileAdded(i, tileSpec2, continuation);
            if (objUnmarkTileAdded == CoroutineSingletons.COROUTINE_SUSPENDED) {
                return objUnmarkTileAdded;
            }
        } else {
            if (!(autoAddSignal instanceof AutoAddSignal.RemoveTracking)) {
                throw new NoWhenBranchMatchedException();
            }
            QSPipelineLogger qSPipelineLogger = autoAddInteractor.qsPipelineLogger;
            TileSpec tileSpec3 = ((AutoAddSignal.RemoveTracking) autoAddSignal).spec;
            LogBuffer logBuffer3 = qSPipelineLogger.tileAutoAddLogBuffer;
            LogMessage logMessageObtain3 = logBuffer3.obtain("QSAutoAddableLog", LogLevel.DEBUG, new QSPipelineLogger$$ExternalSyntheticLambda0(5), null);
            LogMessageImpl logMessageImpl3 = (LogMessageImpl) logMessageObtain3;
            logMessageImpl3.int1 = i;
            logMessageImpl3.str1 = tileSpec3.toString();
            logBuffer3.commit(logMessageObtain3);
            Object objUnmarkTileAdded2 = autoAddInteractor.repository.unmarkTileAdded(i, tileSpec3, continuation);
            if (objUnmarkTileAdded2 == CoroutineSingletons.COROUTINE_SUSPENDED) {
                return objUnmarkTileAdded2;
            }
        }
        return Unit.INSTANCE;
    }
}
