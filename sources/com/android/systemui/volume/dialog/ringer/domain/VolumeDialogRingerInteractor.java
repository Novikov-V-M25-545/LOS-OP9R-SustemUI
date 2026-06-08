package com.android.systemui.volume.dialog.ringer.domain;

import com.android.settingslib.volume.data.repository.AudioSystemRepositoryImpl;
import com.android.systemui.plugins.VolumeDialogController;
import com.android.systemui.volume.dialog.ringer.data.repository.VolumeDialogRingerFeedbackRepositoryImpl;
import kotlinx.coroutines.flow.FlowKt__TransformKt$withIndex$$inlined$unsafeFlow$1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class VolumeDialogRingerInteractor {
    public AudioSystemRepositoryImpl audioSystemRepository;
    public VolumeDialogController controller;
    public VolumeDialogRingerFeedbackRepositoryImpl ringerFeedbackRepository;
    public FlowKt__TransformKt$withIndex$$inlined$unsafeFlow$1 ringerModel;
}
