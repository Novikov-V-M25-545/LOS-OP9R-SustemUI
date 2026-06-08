package com.android.systemui.volume.panel.component.anc.ui.composable;

import com.android.systemui.volume.panel.component.anc.ui.viewmodel.AncViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlinx.coroutines.flow.StateFlowImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final /* synthetic */ class AncButtonComponent$Content$2$1$1$1 extends FunctionReferenceImpl implements Function1 {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int iIntValue = ((Number) obj).intValue();
        StateFlowImpl stateFlowImpl = ((AncViewModel) this.receiver).interactor.buttonSliceWidth;
        Integer numValueOf = Integer.valueOf(iIntValue);
        stateFlowImpl.getClass();
        stateFlowImpl.updateState(null, numValueOf);
        return Unit.INSTANCE;
    }
}
