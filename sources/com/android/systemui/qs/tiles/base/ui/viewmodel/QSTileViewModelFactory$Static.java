package com.android.systemui.qs.tiles.base.ui.viewmodel;

import com.android.systemui.coroutines.TracingKt;
import com.android.systemui.plugins.FalsingManager;
import com.android.systemui.qs.pipeline.shared.TileSpec;
import com.android.systemui.qs.tiles.base.domain.interactor.DisabledByPolicyInteractorImpl;
import com.android.systemui.qs.tiles.base.domain.interactor.QSTileDataInteractor;
import com.android.systemui.qs.tiles.base.domain.interactor.QSTileUserActionInteractor;
import com.android.systemui.qs.tiles.base.shared.logging.QSTileLogger;
import com.android.systemui.qs.tiles.base.shared.model.QSTileConfig;
import com.android.systemui.qs.tiles.base.shared.model.QSTileConfigProviderImpl;
import com.android.systemui.qs.tiles.base.shared.model.QSTileCoroutineScopeFactory;
import com.android.systemui.qs.tiles.base.ui.analytics.QSTileAnalytics;
import com.android.systemui.qs.tiles.base.ui.model.QSTileDataToStateMapper;
import com.android.systemui.qs.tiles.dialog.InternetDetailsViewModel;
import com.android.systemui.user.data.repository.UserRepositoryImpl;
import com.android.systemui.util.time.SystemClock;
import java.lang.invoke.VarHandle;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.SupervisorJobImpl;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SharedFlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.coroutines.internal.ContextScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class QSTileViewModelFactory$Static {
    public final CoroutineDispatcher backgroundDispatcher;
    public final QSTileCoroutineScopeFactory coroutineScopeFactory;
    public final DisabledByPolicyInteractorImpl disabledByPolicyInteractor;
    public final FalsingManager falsingManager;
    public final QSTileAnalytics qsTileAnalytics;
    public final QSTileConfigProviderImpl qsTileConfigProvider;
    public final QSTileLogger qsTileLogger;
    public final SystemClock systemClock;
    public final CoroutineDispatcher uiBackgroundDispatcher;
    public final UserRepositoryImpl userRepository;

    public QSTileViewModelFactory$Static(DisabledByPolicyInteractorImpl disabledByPolicyInteractorImpl, UserRepositoryImpl userRepositoryImpl, FalsingManager falsingManager, QSTileAnalytics qSTileAnalytics, QSTileLogger qSTileLogger, QSTileConfigProviderImpl qSTileConfigProviderImpl, SystemClock systemClock, CoroutineDispatcher coroutineDispatcher, CoroutineDispatcher coroutineDispatcher2, QSTileCoroutineScopeFactory qSTileCoroutineScopeFactory) {
        this.disabledByPolicyInteractor = disabledByPolicyInteractorImpl;
        this.userRepository = userRepositoryImpl;
        this.falsingManager = falsingManager;
        this.qsTileAnalytics = qSTileAnalytics;
        this.qsTileLogger = qSTileLogger;
        this.qsTileConfigProvider = qSTileConfigProviderImpl;
        this.systemClock = systemClock;
        this.backgroundDispatcher = coroutineDispatcher;
        this.uiBackgroundDispatcher = coroutineDispatcher2;
        this.coroutineScopeFactory = qSTileCoroutineScopeFactory;
    }

    public final QSTileViewModelImpl create(TileSpec tileSpec, QSTileUserActionInteractor qSTileUserActionInteractor, QSTileDataInteractor qSTileDataInteractor, QSTileDataToStateMapper qSTileDataToStateMapper, InternetDetailsViewModel internetDetailsViewModel) {
        QSTileConfig config = this.qsTileConfigProvider.getConfig(tileSpec.getSpec());
        QSTileViewModelFactory$Static$$ExternalSyntheticLambda0 qSTileViewModelFactory$Static$$ExternalSyntheticLambda0 = new QSTileViewModelFactory$Static$$ExternalSyntheticLambda0(0);
        qSTileViewModelFactory$Static$$ExternalSyntheticLambda0.f$0 = qSTileUserActionInteractor;
        VarHandle.storeStoreFence();
        QSTileViewModelFactory$Static$$ExternalSyntheticLambda0 qSTileViewModelFactory$Static$$ExternalSyntheticLambda02 = new QSTileViewModelFactory$Static$$ExternalSyntheticLambda0(1);
        qSTileViewModelFactory$Static$$ExternalSyntheticLambda02.f$0 = qSTileDataInteractor;
        VarHandle.storeStoreFence();
        QSTileViewModelFactory$Static$$ExternalSyntheticLambda0 qSTileViewModelFactory$Static$$ExternalSyntheticLambda03 = new QSTileViewModelFactory$Static$$ExternalSyntheticLambda0(2);
        qSTileViewModelFactory$Static$$ExternalSyntheticLambda03.f$0 = qSTileDataToStateMapper;
        VarHandle.storeStoreFence();
        CoroutineDispatcher coroutineDispatcher = this.coroutineScopeFactory.bgDispatcher;
        SupervisorJobImpl supervisorJobImplSupervisorJob$default = SupervisorKt.SupervisorJob$default();
        coroutineDispatcher.getClass();
        ContextScope contextScopeCoroutineScope = CoroutineScopeKt.CoroutineScope(CoroutineContext.DefaultImpls.plus(coroutineDispatcher, supervisorJobImplSupervisorJob$default).plus(TracingKt.newTracingContext("QSTileScope")));
        QSTileViewModelImpl qSTileViewModelImpl = new QSTileViewModelImpl();
        qSTileViewModelImpl.config = config;
        qSTileViewModelImpl.userActionInteractor = qSTileViewModelFactory$Static$$ExternalSyntheticLambda0;
        qSTileViewModelImpl.tileDataInteractor = qSTileViewModelFactory$Static$$ExternalSyntheticLambda02;
        qSTileViewModelImpl.mapper = qSTileViewModelFactory$Static$$ExternalSyntheticLambda03;
        qSTileViewModelImpl.disabledByPolicyInteractor = this.disabledByPolicyInteractor;
        qSTileViewModelImpl.falsingManager = this.falsingManager;
        qSTileViewModelImpl.qsTileAnalytics = this.qsTileAnalytics;
        qSTileViewModelImpl.qsTileLogger = this.qsTileLogger;
        qSTileViewModelImpl.systemClock = this.systemClock;
        CoroutineDispatcher coroutineDispatcher2 = this.backgroundDispatcher;
        qSTileViewModelImpl.backgroundDispatcher = coroutineDispatcher2;
        qSTileViewModelImpl.tileScope = contextScopeCoroutineScope;
        qSTileViewModelImpl.tileDetailsViewModel = internetDetailsViewModel;
        StateFlowImpl stateFlowImplMutableStateFlow = StateFlowKt.MutableStateFlow(this.userRepository.getSelectedUserInfo().getUserHandle());
        qSTileViewModelImpl.users = stateFlowImplMutableStateFlow;
        qSTileViewModelImpl.userInputs = SharedFlowKt.MutableSharedFlow$default(0, 0, null, 7);
        qSTileViewModelImpl.forceUpdates = SharedFlowKt.MutableSharedFlow$default(0, 0, null, 7);
        ReadonlyStateFlow readonlyStateFlowStateIn = FlowKt.stateIn(FlowKt.flowOn(FlowKt.distinctUntilChanged(FlowKt.transformLatest(stateFlowImplMutableStateFlow, new QSTileViewModelImpl$createTileDataFlow$1(qSTileViewModelImpl, null))), coroutineDispatcher2), contextScopeCoroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), null);
        qSTileViewModelImpl.tileData = readonlyStateFlowStateIn;
        QSTileViewModelImpl$special$$inlined$map$1 qSTileViewModelImpl$special$$inlined$map$1 = new QSTileViewModelImpl$special$$inlined$map$1(0);
        qSTileViewModelImpl$special$$inlined$map$1.$this_unsafeTransform$inlined = readonlyStateFlowStateIn;
        qSTileViewModelImpl$special$$inlined$map$1.this$0 = qSTileViewModelImpl;
        VarHandle.storeStoreFence();
        qSTileViewModelImpl.state = FlowKt.stateIn(FlowKt.flowOn(qSTileViewModelImpl$special$$inlined$map$1, this.uiBackgroundDispatcher), contextScopeCoroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), null);
        qSTileViewModelImpl.isAvailable = FlowKt.stateIn(FlowKt.flowOn(FlowKt.transformLatest(stateFlowImplMutableStateFlow, new QSTileViewModelImpl$special$$inlined$flatMapLatest$1(qSTileViewModelImpl, null)), coroutineDispatcher2), contextScopeCoroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), Boolean.TRUE);
        VarHandle.storeStoreFence();
        return qSTileViewModelImpl;
    }
}
