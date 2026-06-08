package com.android.systemui.volume.panel.component.spatialaudio.ui.composable;

import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.android.internal.logging.UiEventLogger;
import com.android.systemui.animation.Expandable;
import com.android.systemui.volume.panel.component.popup.ui.composable.VolumePanelPopup;
import com.android.systemui.volume.panel.component.spatial.ui.viewmodel.SpatialAudioButtonViewModel;
import com.android.systemui.volume.panel.ui.VolumePanelUiEvent;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final /* synthetic */ class SpatialAudioComponent$Content$buttonComponent$1$1 extends FunctionReferenceImpl implements Function2 {
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Expandable expandable = (Expandable) obj;
        int iIntValue = ((Number) obj2).intValue();
        SpatialAudioPopup spatialAudioPopup = (SpatialAudioPopup) this.receiver;
        UiEventLogger uiEventLogger = spatialAudioPopup.uiEventLogger;
        VolumePanelUiEvent volumePanelUiEvent = VolumePanelUiEvent.VOLUME_PANEL_SPATIAL_AUDIO_POP_UP_SHOWN;
        Iterator it = ((List) spatialAudioPopup.viewModel.spatialAudioButtons.$$delegate_0.getValue()).iterator();
        int i = 0;
        int i2 = 0;
        while (true) {
            if (!it.hasNext()) {
                i2 = -1;
                break;
            }
            if (((SpatialAudioButtonViewModel) it.next()).button.isActive) {
                break;
            }
            i2++;
        }
        uiEventLogger.logWithPosition(volumePanelUiEvent, 0, (String) null, i2);
        VolumePanelPopup volumePanelPopup = spatialAudioPopup.volumePanelPopup;
        SpatialAudioPopup$$ExternalSyntheticLambda8 spatialAudioPopup$$ExternalSyntheticLambda8 = new SpatialAudioPopup$$ExternalSyntheticLambda8(i);
        spatialAudioPopup$$ExternalSyntheticLambda8.f$0 = spatialAudioPopup;
        VarHandle.storeStoreFence();
        ComposableLambda composableLambdaComposableLambdaInstance = ComposableLambdaKt.composableLambdaInstance(1544071836, true, spatialAudioPopup$$ExternalSyntheticLambda8);
        SpatialAudioPopup$$ExternalSyntheticLambda8 spatialAudioPopup$$ExternalSyntheticLambda82 = new SpatialAudioPopup$$ExternalSyntheticLambda8(1);
        spatialAudioPopup$$ExternalSyntheticLambda82.f$0 = spatialAudioPopup;
        VarHandle.storeStoreFence();
        volumePanelPopup.show(expandable, iIntValue | 80, composableLambdaComposableLambdaInstance, ComposableLambdaKt.composableLambdaInstance(582446621, true, spatialAudioPopup$$ExternalSyntheticLambda82));
        return Unit.INSTANCE;
    }
}
