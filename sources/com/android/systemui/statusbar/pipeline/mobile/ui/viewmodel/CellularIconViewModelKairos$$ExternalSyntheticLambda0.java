package com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel;

import com.android.systemui.kairos.BuildScope;
import com.android.systemui.kairos.CombineKt;
import com.android.systemui.kairos.State;
import com.android.systemui.kairos.StateInit;
import com.android.systemui.kairos.internal.BuildScopeImpl;
import com.android.systemui.kairos.util.PartialNameTag;
import com.android.systemui.kairos.util.TaggingKt;
import com.android.systemui.log.table.DiffableExtensionsKairosKt;
import com.android.systemui.statusbar.pipeline.airplane.domain.interactor.AirplaneModeInteractor;
import com.android.systemui.statusbar.pipeline.mobile.domain.interactor.MobileIconInteractorKairosImpl;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.flow.ReadonlyStateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class CellularIconViewModelKairos$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ CellularIconViewModelKairos f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        switch (i) {
            case 0:
                AirplaneModeInteractor airplaneModeInteractor = (AirplaneModeInteractor) this.f$0;
                CellularIconViewModelKairos cellularIconViewModelKairos = this.f$1;
                ReadonlyStateFlow readonlyStateFlow = airplaneModeInteractor.isAirplaneMode;
                CellularIconViewModelKairos$$ExternalSyntheticLambda10 cellularIconViewModelKairos$$ExternalSyntheticLambda10 = new CellularIconViewModelKairos$$ExternalSyntheticLambda10(1);
                cellularIconViewModelKairos$$ExternalSyntheticLambda10.f$0 = cellularIconViewModelKairos;
                VarHandle.storeStoreFence();
                boolean z = TaggingKt.TaggingEnabled;
                BuildScopeImpl buildScopeImpl = (BuildScopeImpl) ((BuildScope) obj);
                State state = buildScopeImpl.toState(readonlyStateFlow, PartialNameTag.m2300boximpl(cellularIconViewModelKairos$$ExternalSyntheticLambda10));
                MobileIconInteractorKairosImpl mobileIconInteractorKairosImpl = cellularIconViewModelKairos.iconInteractor;
                StateInit stateInitCombine = CombineKt.combine(state, mobileIconInteractorKairosImpl.isAllowedDuringAirplaneMode(), mobileIconInteractorKairosImpl.isForceHidden(), new CellularIconViewModelKairos$$ExternalSyntheticLambda12());
                CellularIconViewModelKairos$$ExternalSyntheticLambda10 cellularIconViewModelKairos$$ExternalSyntheticLambda102 = new CellularIconViewModelKairos$$ExternalSyntheticLambda10(2);
                cellularIconViewModelKairos$$ExternalSyntheticLambda102.f$0 = cellularIconViewModelKairos;
                VarHandle.storeStoreFence();
                DiffableExtensionsKairosKt.logBooleanDiffsForTable(buildScopeImpl, PartialNameTag.m2300boximpl(cellularIconViewModelKairos$$ExternalSyntheticLambda102), stateInitCombine, mobileIconInteractorKairosImpl.getTableLogBuffer(), "", "visible");
                break;
            case 1:
                CellularIconViewModelKairos cellularIconViewModelKairos2 = this.f$1;
                DiffableExtensionsKairosKt.logBooleanDiffsForTable((BuildScope) obj, TaggingKt.nameTag("CellularIconViewModelKairos(subId=" + cellularIconViewModelKairos2.subscriptionId + ").showNetworkTypeIcon"), (StateInit) this.f$0, cellularIconViewModelKairos2.iconInteractor.getTableLogBuffer(), "", "showNetworkTypeIcon");
                break;
            default:
                State state2 = (State) this.f$0;
                CellularIconViewModelKairos cellularIconViewModelKairos3 = this.f$1;
                CellularIconViewModelKairos$$ExternalSyntheticLambda10 cellularIconViewModelKairos$$ExternalSyntheticLambda103 = new CellularIconViewModelKairos$$ExternalSyntheticLambda10(0);
                cellularIconViewModelKairos$$ExternalSyntheticLambda103.f$0 = cellularIconViewModelKairos3;
                VarHandle.storeStoreFence();
                boolean z2 = TaggingKt.TaggingEnabled;
                DiffableExtensionsKairosKt.logBooleanDiffsForTable((BuildScope) obj, PartialNameTag.m2300boximpl(cellularIconViewModelKairos$$ExternalSyntheticLambda103), state2, cellularIconViewModelKairos3.iconInteractor.getTableLogBuffer(), "", "roaming");
                break;
        }
        return unit;
    }
}
