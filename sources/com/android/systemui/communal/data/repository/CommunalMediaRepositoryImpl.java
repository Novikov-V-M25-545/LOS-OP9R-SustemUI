package com.android.systemui.communal.data.repository;

import com.android.systemui.communal.data.model.CommunalMediaModel;
import com.android.systemui.log.table.DiffableExtensionsKt;
import com.android.systemui.log.table.TableLogBuffer;
import com.android.systemui.media.controls.domain.pipeline.MediaDataManager;
import com.android.systemui.media.controls.shared.model.MediaData;
import kotlinx.coroutines.flow.SafeFlow;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class CommunalMediaRepositoryImpl implements MediaDataManager.Listener {
    public final StateFlowImpl _mediaModel;
    public final MediaDataManager mediaDataManager;
    public final SafeFlow mediaModel;

    public CommunalMediaRepositoryImpl(MediaDataManager mediaDataManager, TableLogBuffer tableLogBuffer) {
        this.mediaDataManager = mediaDataManager;
        CommunalMediaModel communalMediaModel = CommunalMediaModel.INACTIVE;
        StateFlowImpl stateFlowImplMutableStateFlow = StateFlowKt.MutableStateFlow(communalMediaModel);
        this._mediaModel = stateFlowImplMutableStateFlow;
        this.mediaModel = DiffableExtensionsKt.logDiffsForTable(stateFlowImplMutableStateFlow, tableLogBuffer, "", communalMediaModel);
    }

    @Override // com.android.systemui.media.controls.domain.pipeline.MediaDataManager.Listener
    public final void onMediaDataLoaded(String str, String str2, MediaData mediaData) {
        updateMediaModel(mediaData);
    }

    @Override // com.android.systemui.media.controls.domain.pipeline.MediaDataManager.Listener
    public final void onMediaDataRemoved(String str, boolean z) {
        updateMediaModel(null);
    }

    public final void updateMediaModel(MediaData mediaData) {
        boolean zHasAnyMedia = this.mediaDataManager.hasAnyMedia();
        StateFlowImpl stateFlowImpl = this._mediaModel;
        if (!zHasAnyMedia) {
            stateFlowImpl.getClass();
            stateFlowImpl.updateState(null, CommunalMediaModel.INACTIVE);
        } else {
            CommunalMediaModel communalMediaModel = new CommunalMediaModel(mediaData != null ? mediaData.createdTimestampMillis : 0L, true);
            stateFlowImpl.getClass();
            stateFlowImpl.updateState(null, communalMediaModel);
        }
    }
}
