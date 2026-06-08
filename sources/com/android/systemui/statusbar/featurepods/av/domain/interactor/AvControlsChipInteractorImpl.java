package com.android.systemui.statusbar.featurepods.av.domain.interactor;

import com.android.systemui.shade.data.repository.PrivacyChipRepositoryImpl;
import com.android.systemui.statusbar.data.repository.StatusBarModePerDisplayRepository;
import com.android.systemui.statusbar.data.repository.StatusBarModePerDisplayRepositoryImpl;
import com.android.systemui.statusbar.data.repository.StatusBarModeRepositoryStore;
import com.android.systemui.statusbar.featurepods.av.shared.model.AvControlsChipModel;
import com.android.systemui.statusbar.featurepods.av.shared.model.SensorActivityModel;
import java.lang.invoke.VarHandle;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class AvControlsChipInteractorImpl implements AvControlsChipInteractor {
    public final StateFlowImpl _isEnabled;
    public final ReadonlyStateFlow isEnabled;
    public final ReadonlyStateFlow isShowingAvChip;
    public final ReadonlyStateFlow model;

    /* JADX INFO: renamed from: com.android.systemui.statusbar.featurepods.av.domain.interactor.AvControlsChipInteractorImpl$isShowingAvChip$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function3 {
        /* synthetic */ Object L$0;
        /* synthetic */ boolean Z$0;
        int label;

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            boolean zBooleanValue = ((Boolean) obj2).booleanValue();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(3, (Continuation) obj3);
            anonymousClass1.L$0 = (AvControlsChipModel) obj;
            anonymousClass1.Z$0 = zBooleanValue;
            return anonymousClass1.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            AvControlsChipModel avControlsChipModel = (AvControlsChipModel) this.L$0;
            boolean z = this.Z$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            SensorActivityModel sensorActivityModel = avControlsChipModel.sensorActivityModel;
            boolean z2 = false;
            if (!(sensorActivityModel instanceof SensorActivityModel.Inactive)) {
                if (!(sensorActivityModel instanceof SensorActivityModel.Active)) {
                    throw new NoWhenBranchMatchedException();
                }
                if (!z) {
                    z2 = true;
                }
            }
            return Boolean.valueOf(z2);
        }
    }

    public AvControlsChipInteractorImpl(CoroutineScope coroutineScope, PrivacyChipRepositoryImpl privacyChipRepositoryImpl, StatusBarModeRepositoryStore statusBarModeRepositoryStore) {
        StateFlowImpl stateFlowImplMutableStateFlow = StateFlowKt.MutableStateFlow(Boolean.TRUE);
        this._isEnabled = stateFlowImplMutableStateFlow;
        this.isEnabled = new ReadonlyStateFlow(stateFlowImplMutableStateFlow);
        ReadonlyStateFlow readonlyStateFlow = privacyChipRepositoryImpl.privacyItems;
        AvControlsChipInteractorImpl$special$$inlined$map$1 avControlsChipInteractorImpl$special$$inlined$map$1 = new AvControlsChipInteractorImpl$special$$inlined$map$1();
        avControlsChipInteractorImpl$special$$inlined$map$1.$this_unsafeTransform$inlined = readonlyStateFlow;
        avControlsChipInteractorImpl$special$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        ReadonlyStateFlow readonlyStateFlowStateIn = FlowKt.stateIn(avControlsChipInteractorImpl$special$$inlined$map$1, coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), new AvControlsChipModel(SensorActivityModel.Inactive.INSTANCE));
        this.model = readonlyStateFlowStateIn;
        this.isShowingAvChip = FlowKt.stateIn(FlowKt.flowCombine(readonlyStateFlowStateIn, ((StatusBarModePerDisplayRepositoryImpl) ((StatusBarModePerDisplayRepository) statusBarModeRepositoryStore.getDefaultDisplay())).isInFullscreenMode, new AnonymousClass1(3, null)), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), Boolean.FALSE);
    }

    @Override // com.android.systemui.statusbar.featurepods.av.domain.interactor.AvControlsChipInteractor
    public final StateFlow getModel() {
        return this.model;
    }

    @Override // com.android.systemui.statusbar.featurepods.av.domain.interactor.AvControlsChipInteractor
    public final StateFlow isEnabled() {
        return this.isEnabled;
    }

    @Override // com.android.systemui.statusbar.featurepods.av.domain.interactor.AvControlsChipInteractor
    public final StateFlow isShowingAvChip() {
        return this.isShowingAvChip;
    }
}
