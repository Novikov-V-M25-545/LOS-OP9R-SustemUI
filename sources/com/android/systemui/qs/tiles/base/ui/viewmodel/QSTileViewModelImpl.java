package com.android.systemui.qs.tiles.base.ui.viewmodel;

import android.os.UserHandle;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.Dumpable;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.plugins.FalsingManager;
import com.android.systemui.plugins.qs.TileDetailsViewModel;
import com.android.systemui.qs.pipeline.shared.TileSpec;
import com.android.systemui.qs.tiles.base.domain.interactor.DisabledByPolicyInteractorImpl;
import com.android.systemui.qs.tiles.base.shared.logging.QSTileLogger;
import com.android.systemui.qs.tiles.base.shared.logging.QSTileLogger$$ExternalSyntheticLambda0;
import com.android.systemui.qs.tiles.base.shared.model.QSTileConfig;
import com.android.systemui.qs.tiles.base.shared.model.QSTileUserAction;
import com.android.systemui.qs.tiles.base.ui.analytics.QSTileAnalytics;
import com.android.systemui.util.time.SystemClock;
import java.io.PrintWriter;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SharedFlowImpl;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class QSTileViewModelImpl implements QSTileViewModel, Dumpable {
    public CoroutineDispatcher backgroundDispatcher;
    public QSTileConfig config;
    public DisabledByPolicyInteractorImpl disabledByPolicyInteractor;
    public FalsingManager falsingManager;
    public SharedFlowImpl forceUpdates;
    public ReadonlyStateFlow isAvailable;
    public Function0 mapper;
    public QSTileAnalytics qsTileAnalytics;
    public QSTileLogger qsTileLogger;
    public ReadonlyStateFlow state;
    public SystemClock systemClock;
    public ReadonlyStateFlow tileData;
    public Function0 tileDataInteractor;
    public TileDetailsViewModel tileDetailsViewModel;
    public CoroutineScope tileScope;
    public Function0 userActionInteractor;
    public SharedFlowImpl userInputs;
    public StateFlowImpl users;

    /* JADX INFO: renamed from: com.android.systemui.qs.tiles.base.ui.viewmodel.QSTileViewModelImpl$forceUpdate$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return QSTileViewModelImpl.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            Unit unit = Unit.INSTANCE;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return unit;
            }
            ResultKt.throwOnFailure(obj);
            SharedFlowImpl sharedFlowImpl = QSTileViewModelImpl.this.forceUpdates;
            this.label = 1;
            return sharedFlowImpl.emit(unit, this) == coroutineSingletons ? coroutineSingletons : unit;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.qs.tiles.base.ui.viewmodel.QSTileViewModelImpl$onActionPerformed$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C07411 extends SuspendLambda implements Function2 {
        final /* synthetic */ QSTileUserAction $userAction;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C07411(QSTileUserAction qSTileUserAction, Continuation continuation) {
            super(2, continuation);
            this.$userAction = qSTileUserAction;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return QSTileViewModelImpl.this.new C07411(this.$userAction, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C07411) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                SharedFlowImpl sharedFlowImpl = QSTileViewModelImpl.this.userInputs;
                QSTileUserAction qSTileUserAction = this.$userAction;
                this.label = 1;
                if (sharedFlowImpl.emit(qSTileUserAction, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    @Override // com.android.systemui.qs.tiles.base.ui.viewmodel.QSTileViewModel
    public final void destroy() {
        CoroutineScopeKt.cancel(this.tileScope, null);
    }

    @Override // com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        printWriter.println(this.config.tileSpec.getSpec() + ":");
        printWriter.print("    ");
        printWriter.println(String.valueOf(CollectionsKt.lastOrNull(this.state.$$delegate_0.getReplayCache())));
    }

    @Override // com.android.systemui.qs.tiles.base.ui.viewmodel.QSTileViewModel
    public final void forceUpdate() {
        CoroutineTracingKt.launchTraced$default(this.tileScope, null, this.backgroundDispatcher, null, new AnonymousClass1(null), 5);
    }

    @Override // com.android.systemui.qs.tiles.base.ui.viewmodel.QSTileViewModel
    public final QSTileConfig getConfig() {
        return this.config;
    }

    @Override // com.android.systemui.qs.tiles.base.ui.viewmodel.QSTileViewModel
    public final int getCurrentTileUser() {
        return ((UserHandle) this.users.getValue()).getIdentifier();
    }

    @Override // com.android.systemui.qs.tiles.base.ui.viewmodel.QSTileViewModel
    public final StateFlow getState() {
        return this.state;
    }

    @Override // com.android.systemui.qs.tiles.base.ui.viewmodel.QSTileViewModel
    public final TileDetailsViewModel getTileDetailsViewModel() {
        return this.tileDetailsViewModel;
    }

    @Override // com.android.systemui.qs.tiles.base.ui.viewmodel.QSTileViewModel
    public final StateFlow isAvailable() {
        return this.isAvailable;
    }

    @Override // com.android.systemui.qs.tiles.base.ui.viewmodel.QSTileViewModel
    public final void onActionPerformed(QSTileUserAction qSTileUserAction) {
        QSTileLogger qSTileLogger = this.qsTileLogger;
        TileSpec tileSpec = this.config.tileSpec;
        boolean z = !this.tileData.$$delegate_0.getReplayCache().isEmpty();
        boolean z2 = !this.state.$$delegate_0.getReplayCache().isEmpty();
        LogBuffer logBuffer = qSTileLogger.getLogBuffer(tileSpec);
        LogMessage logMessageObtain = logBuffer.obtain(QSTileLogger.getLogTag(tileSpec), LogLevel.DEBUG, new QSTileLogger$$ExternalSyntheticLambda0(2), null);
        LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
        logMessageImpl.str1 = QSTileLogger.toLogString(qSTileUserAction);
        logMessageImpl.int1 = qSTileLogger.mStatusBarStateController.getState();
        logMessageImpl.bool1 = z2;
        logMessageImpl.bool2 = z;
        logBuffer.commit(logMessageObtain);
        CoroutineTracingKt.launchTraced$default(this.tileScope, null, this.backgroundDispatcher, null, new C07411(qSTileUserAction, null), 5);
    }

    @Override // com.android.systemui.qs.tiles.base.ui.viewmodel.QSTileViewModel
    public final void onUserChanged(UserHandle userHandle) {
        this.users.setValue(userHandle);
    }
}
