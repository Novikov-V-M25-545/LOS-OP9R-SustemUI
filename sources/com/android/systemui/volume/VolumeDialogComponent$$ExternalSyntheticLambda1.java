package com.android.systemui.volume;

import com.android.systemui.plugins.VolumeDialog;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class VolumeDialogComponent$$ExternalSyntheticLambda1 implements Consumer {
    public /* synthetic */ VolumeDialogComponent f$0;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        VolumeDialogComponent volumeDialogComponent = this.f$0;
        VolumeDialog volumeDialog = (VolumeDialog) obj;
        VolumeDialog volumeDialog2 = volumeDialogComponent.mDialog;
        if (volumeDialog2 != null) {
            volumeDialog2.destroy();
        }
        volumeDialogComponent.mDialog = volumeDialog;
        volumeDialog.init(2020, volumeDialogComponent.mVolumeDialogCallback);
    }
}
