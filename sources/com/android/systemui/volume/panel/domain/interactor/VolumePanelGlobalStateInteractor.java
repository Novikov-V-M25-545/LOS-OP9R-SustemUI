package com.android.systemui.volume.panel.domain.interactor;

import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.volume.panel.data.repository.VolumePanelGlobalStateRepository;
import com.android.systemui.volume.panel.shared.VolumePanelLogger;
import com.android.systemui.volume.panel.shared.VolumePanelLogger$$ExternalSyntheticLambda0;
import com.android.systemui.volume.panel.shared.model.VolumePanelGlobalState;
import kotlinx.coroutines.flow.StateFlowImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class VolumePanelGlobalStateInteractor {
    public final VolumePanelGlobalStateRepository repository;

    public VolumePanelGlobalStateInteractor(VolumePanelGlobalStateRepository volumePanelGlobalStateRepository) {
        this.repository = volumePanelGlobalStateRepository;
    }

    public final void setVisible(boolean z) {
        Object value;
        VolumePanelGlobalStateRepository volumePanelGlobalStateRepository = this.repository;
        StateFlowImpl stateFlowImpl = volumePanelGlobalStateRepository.mutableGlobalState;
        do {
            value = stateFlowImpl.getValue();
            ((VolumePanelGlobalState) value).getClass();
        } while (!stateFlowImpl.compareAndSet(value, new VolumePanelGlobalState(z)));
        VolumePanelLogger volumePanelLogger = volumePanelGlobalStateRepository.logger;
        VolumePanelGlobalState volumePanelGlobalState = (VolumePanelGlobalState) stateFlowImpl.getValue();
        LogBuffer logBuffer = volumePanelLogger.logBuffer;
        LogMessage logMessageObtain = logBuffer.obtain("SysUI_VolumePanel", LogLevel.DEBUG, new VolumePanelLogger$$ExternalSyntheticLambda0(6), null);
        ((LogMessageImpl) logMessageObtain).bool1 = volumePanelGlobalState.isVisible;
        logBuffer.commit(logMessageObtain);
    }
}
