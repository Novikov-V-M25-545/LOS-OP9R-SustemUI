package com.android.systemui.volume.panel.component.anc.ui.composable;

import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.ParcelableSnapshotMutableIntState;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.android.systemui.volume.panel.component.popup.ui.composable.VolumePanelPopup;
import com.android.systemui.volume.panel.ui.VolumePanelUiEvent;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class AncButtonComponent$$ExternalSyntheticLambda2 implements Function0 {
    public /* synthetic */ AncButtonComponent f$0;
    public /* synthetic */ MutableIntState f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        AncButtonComponent ancButtonComponent = this.f$0;
        MutableIntState mutableIntState = this.f$1;
        AncPopup ancPopup = ancButtonComponent.ancPopup;
        int intValue = ((ParcelableSnapshotMutableIntState) mutableIntState).getIntValue();
        ancPopup.uiEventLogger.log(VolumePanelUiEvent.VOLUME_PANEL_ANC_POPUP_SHOWN);
        VolumePanelPopup volumePanelPopup = ancPopup.volumePanelPopup;
        AncPopup$$ExternalSyntheticLambda0 ancPopup$$ExternalSyntheticLambda0 = new AncPopup$$ExternalSyntheticLambda0(0);
        ancPopup$$ExternalSyntheticLambda0.f$0 = ancPopup;
        VarHandle.storeStoreFence();
        ComposableLambda composableLambdaComposableLambdaInstance = ComposableLambdaKt.composableLambdaInstance(-1384461170, true, ancPopup$$ExternalSyntheticLambda0);
        AncPopup$$ExternalSyntheticLambda0 ancPopup$$ExternalSyntheticLambda02 = new AncPopup$$ExternalSyntheticLambda0(1);
        ancPopup$$ExternalSyntheticLambda02.f$0 = ancPopup;
        VarHandle.storeStoreFence();
        volumePanelPopup.show(null, intValue | 80, composableLambdaComposableLambdaInstance, ComposableLambdaKt.composableLambdaInstance(-304919123, true, ancPopup$$ExternalSyntheticLambda02));
        return Unit.INSTANCE;
    }
}
