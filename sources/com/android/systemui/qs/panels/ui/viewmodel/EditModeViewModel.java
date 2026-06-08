package com.android.systemui.qs.panels.ui.viewmodel;

import android.content.Context;
import androidx.recyclerview.widget.DiffUtil;
import com.android.internal.logging.UiEventLogger;
import com.android.systemui.common.ui.domain.interactor.ConfigurationInteractor;
import com.android.systemui.qs.QSEditEvent;
import com.android.systemui.qs.panels.domain.interactor.EditTilesListInteractor;
import com.android.systemui.qs.panels.domain.interactor.GridLayoutTypeInteractor;
import com.android.systemui.qs.panels.domain.interactor.TilesAvailabilityInteractor;
import com.android.systemui.qs.panels.ui.compose.PaginatedGridLayout;
import com.android.systemui.qs.pipeline.domain.interactor.CurrentTilesInteractor;
import com.android.systemui.qs.pipeline.domain.interactor.CurrentTilesInteractorImpl;
import com.android.systemui.qs.pipeline.domain.interactor.MinimumTilesInteractor;
import java.lang.invoke.VarHandle;
import java.util.List;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class EditModeViewModel {
    public final StateFlowImpl _isEditing;
    public final CoroutineScope applicationScope;
    public final CoroutineDispatcher bgDispatcher;
    public final ConfigurationInteractor configurationInteractor;
    public final Context context;
    public final CurrentTilesInteractor currentTilesInteractor;
    public final PaginatedGridLayout defaultGridLayout;
    public final EditTilesListInteractor editTilesListInteractor;
    public final ReadonlyStateFlow gridLayout;
    public final ReadonlyStateFlow isEditing;
    public final MinimumTilesInteractor minTilesInteractor;
    public final ChannelFlowTransformLatest tiles;
    public final TilesAvailabilityInteractor tilesAvailabilityInteractor;
    public final UiEventLogger uiEventLogger;

    /* JADX INFO: renamed from: com.android.systemui.qs.panels.ui.viewmodel.EditModeViewModel$setTiles$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ List $currentTiles;
        final /* synthetic */ List $tileSpecs;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(List list, List list2, Continuation continuation) {
            super(2, continuation);
            this.$currentTiles = list;
            this.$tileSpecs = list2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return EditModeViewModel.this.new AnonymousClass1(this.$currentTiles, this.$tileSpecs, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            AnonymousClass1 anonymousClass1 = (AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2);
            Unit unit = Unit.INSTANCE;
            anonymousClass1.invokeSuspend(unit);
            return unit;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            EditModeViewModel editModeViewModel = EditModeViewModel.this;
            List list = this.$currentTiles;
            List list2 = this.$tileSpecs;
            editModeViewModel.getClass();
            DiffCallback diffCallback = new DiffCallback();
            diffCallback.currentList = list;
            diffCallback.newList = list2;
            VarHandle.storeStoreFence();
            DiffUtil.DiffResult diffResultCalculateDiff = DiffUtil.calculateDiff(diffCallback);
            EditModeViewModel$calculateDiffsAndEmitUiEvents$1 editModeViewModel$calculateDiffsAndEmitUiEvents$1 = new EditModeViewModel$calculateDiffsAndEmitUiEvents$1();
            editModeViewModel$calculateDiffsAndEmitUiEvents$1.$newTiles = list2;
            editModeViewModel$calculateDiffsAndEmitUiEvents$1.this$0 = editModeViewModel;
            editModeViewModel$calculateDiffsAndEmitUiEvents$1.$currentTiles = list;
            VarHandle.storeStoreFence();
            diffResultCalculateDiff.dispatchUpdatesTo(editModeViewModel$calculateDiffsAndEmitUiEvents$1);
            return Unit.INSTANCE;
        }
    }

    public EditModeViewModel(EditTilesListInteractor editTilesListInteractor, CurrentTilesInteractor currentTilesInteractor, TilesAvailabilityInteractor tilesAvailabilityInteractor, MinimumTilesInteractor minimumTilesInteractor, UiEventLogger uiEventLogger, ConfigurationInteractor configurationInteractor, Context context, PaginatedGridLayout paginatedGridLayout, CoroutineScope coroutineScope, CoroutineDispatcher coroutineDispatcher, GridLayoutTypeInteractor gridLayoutTypeInteractor, Map map) {
        this.editTilesListInteractor = editTilesListInteractor;
        this.currentTilesInteractor = currentTilesInteractor;
        this.tilesAvailabilityInteractor = tilesAvailabilityInteractor;
        this.minTilesInteractor = minimumTilesInteractor;
        this.uiEventLogger = uiEventLogger;
        this.configurationInteractor = configurationInteractor;
        this.context = context;
        this.defaultGridLayout = paginatedGridLayout;
        this.applicationScope = coroutineScope;
        this.bgDispatcher = coroutineDispatcher;
        StateFlowImpl stateFlowImplMutableStateFlow = StateFlowKt.MutableStateFlow(Boolean.FALSE);
        this._isEditing = stateFlowImplMutableStateFlow;
        ReadonlyStateFlow readonlyStateFlow = new ReadonlyStateFlow(stateFlowImplMutableStateFlow);
        this.isEditing = readonlyStateFlow;
        ChannelFlowTransformLatest channelFlowTransformLatest = gridLayoutTypeInteractor.layout;
        EditModeViewModel$special$$inlined$map$1 editModeViewModel$special$$inlined$map$1 = new EditModeViewModel$special$$inlined$map$1();
        editModeViewModel$special$$inlined$map$1.$this_unsafeTransform$inlined = channelFlowTransformLatest;
        editModeViewModel$special$$inlined$map$1.$gridLayoutMap$inlined = map;
        editModeViewModel$special$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.gridLayout = FlowKt.stateIn(editModeViewModel$special$$inlined$map$1, coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), paginatedGridLayout);
        this.tiles = FlowKt.transformLatest(readonlyStateFlow, new EditModeViewModel$special$$inlined$flatMapLatest$1(this, null));
    }

    public final void setTiles(List list) {
        CurrentTilesInteractor currentTilesInteractor = this.currentTilesInteractor;
        List currentTilesSpecs = currentTilesInteractor.getCurrentTilesSpecs();
        ((CurrentTilesInteractorImpl) currentTilesInteractor).setTiles(list);
        BuildersKt.launch$default(this.applicationScope, this.bgDispatcher, null, new AnonymousClass1(currentTilesSpecs, list, null), 2);
    }

    public final void stopEditing() {
        if (((Boolean) this.isEditing.$$delegate_0.getValue()).booleanValue()) {
            this.uiEventLogger.log(QSEditEvent.QS_EDIT_CLOSED);
        }
        Boolean bool = Boolean.FALSE;
        StateFlowImpl stateFlowImpl = this._isEditing;
        stateFlowImpl.getClass();
        stateFlowImpl.updateState(null, bool);
    }
}
