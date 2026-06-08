package com.android.systemui.screencapture.data.repository;

import com.android.systemui.screencapture.common.shared.model.ScreenCaptureType;
import com.android.systemui.screencapture.common.shared.model.ScreenCaptureUiState;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ScreenCaptureUiRepository {
    public final Map _uiStates = new LinkedHashMap();

    public final MutableStateFlow obtainState(ScreenCaptureType screenCaptureType) {
        Map map = this._uiStates;
        Object objMutableStateFlow = map.get(screenCaptureType);
        if (objMutableStateFlow == null) {
            objMutableStateFlow = StateFlowKt.MutableStateFlow(ScreenCaptureUiState.Invisible.INSTANCE);
            map.put(screenCaptureType, objMutableStateFlow);
        }
        return (MutableStateFlow) objMutableStateFlow;
    }
}
