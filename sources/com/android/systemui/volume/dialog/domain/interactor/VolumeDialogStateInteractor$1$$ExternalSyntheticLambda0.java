package com.android.systemui.volume.dialog.domain.interactor;

import android.util.SparseArray;
import com.android.systemui.plugins.VolumeDialogController;
import com.android.systemui.volume.dialog.domain.model.VolumeDialogEventModel;
import com.android.systemui.volume.dialog.shared.model.VolumeDialogStateModel;
import com.android.systemui.volume.dialog.shared.model.VolumeDialogStreamModel;
import java.util.LinkedHashMap;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class VolumeDialogStateInteractor$1$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ VolumeDialogStateInteractor f$0;
    public /* synthetic */ VolumeDialogEventModel f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        VolumeDialogStateInteractor volumeDialogStateInteractor = this.f$0;
        VolumeDialogStateModel volumeDialogStateModel = (VolumeDialogStateModel) obj;
        VolumeDialogController.State state = ((VolumeDialogEventModel.StateChanged) this.f$1).state;
        volumeDialogStateInteractor.getClass();
        SparseArray sparseArray = state.states;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int i = 0;
        while (true) {
            if (!(i < sparseArray.size())) {
                return VolumeDialogStateModel.copy$default(volumeDialogStateModel, false, null, null, false, linkedHashMap, state.ringerModeInternal, state.ringerModeExternal, state.zenMode, state.effectsSuppressor, state.effectsSuppressorName, state.activeStream, state.disallowAlarms, state.disallowMedia, state.disallowSystem, state.disallowRinger, 15);
            }
            int i2 = i + 1;
            int iKeyAt = sparseArray.keyAt(i);
            Object obj2 = sparseArray.get(iKeyAt);
            obj2.getClass();
            VolumeDialogController.StreamState streamState = (VolumeDialogController.StreamState) obj2;
            linkedHashMap.put(Integer.valueOf(iKeyAt), new VolumeDialogStreamModel(iKeyAt, streamState.dynamic, iKeyAt == state.activeStream, streamState.level, streamState.levelMin, streamState.levelMax, streamState.muted, streamState.muteSupported, streamState.name, streamState.remoteLabel, streamState.routedToBluetooth));
            sparseArray = sparseArray;
            i = i2;
        }
    }
}
