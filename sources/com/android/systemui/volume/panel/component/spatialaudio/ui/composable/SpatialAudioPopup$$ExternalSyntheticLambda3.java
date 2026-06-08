package com.android.systemui.volume.panel.component.spatialaudio.ui.composable;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.android.systemui.volume.panel.component.selector.ui.composable.Item;
import com.android.systemui.volume.panel.component.selector.ui.composable.VolumePanelRadioButtonBarScopeImpl;
import com.android.systemui.volume.panel.component.spatial.ui.viewmodel.SpatialAudioButtonViewModel;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class SpatialAudioPopup$$ExternalSyntheticLambda3 implements Function1 {
    public /* synthetic */ MutableState f$0;
    public /* synthetic */ SpatialAudioPopup f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        MutableState mutableState = this.f$0;
        SpatialAudioPopup spatialAudioPopup = this.f$1;
        VolumePanelRadioButtonBarScopeImpl volumePanelRadioButtonBarScopeImpl = (VolumePanelRadioButtonBarScopeImpl) obj;
        for (SpatialAudioButtonViewModel spatialAudioButtonViewModel : (List) mutableState.getValue()) {
            String string = spatialAudioButtonViewModel.button.label.toString();
            boolean z = spatialAudioButtonViewModel.button.isActive;
            SpatialAudioPopup$$ExternalSyntheticLambda5 spatialAudioPopup$$ExternalSyntheticLambda5 = new SpatialAudioPopup$$ExternalSyntheticLambda5();
            spatialAudioPopup$$ExternalSyntheticLambda5.f$0 = spatialAudioPopup;
            spatialAudioPopup$$ExternalSyntheticLambda5.f$1 = spatialAudioButtonViewModel;
            VarHandle.storeStoreFence();
            SpatialAudioPopup$$ExternalSyntheticLambda6 spatialAudioPopup$$ExternalSyntheticLambda6 = new SpatialAudioPopup$$ExternalSyntheticLambda6(0);
            spatialAudioPopup$$ExternalSyntheticLambda6.f$0 = spatialAudioButtonViewModel;
            VarHandle.storeStoreFence();
            ComposableLambda composableLambdaComposableLambdaInstance = ComposableLambdaKt.composableLambdaInstance(666734551, true, spatialAudioPopup$$ExternalSyntheticLambda6);
            SpatialAudioPopup$$ExternalSyntheticLambda6 spatialAudioPopup$$ExternalSyntheticLambda62 = new SpatialAudioPopup$$ExternalSyntheticLambda6(1);
            spatialAudioPopup$$ExternalSyntheticLambda62.f$0 = string;
            VarHandle.storeStoreFence();
            ComposableLambda composableLambdaComposableLambdaInstance2 = ComposableLambdaKt.composableLambdaInstance(2005226806, true, spatialAudioPopup$$ExternalSyntheticLambda62);
            if (z && volumePanelRadioButtonBarScopeImpl.selectedIndex != -1) {
                throw new IllegalArgumentException("Only one item should be selected at a time");
            }
            if (z) {
                volumePanelRadioButtonBarScopeImpl.selectedIndex = ((ArrayList) volumePanelRadioButtonBarScopeImpl.mutableItems).size();
            }
            List list = volumePanelRadioButtonBarScopeImpl.mutableItems;
            Item item = new Item();
            item.onItemSelected = spatialAudioPopup$$ExternalSyntheticLambda5;
            item.icon = composableLambdaComposableLambdaInstance;
            item.label = composableLambdaComposableLambdaInstance2;
            item.contentDescription = string;
            VarHandle.storeStoreFence();
            list.add(item);
        }
        return Unit.INSTANCE;
    }
}
