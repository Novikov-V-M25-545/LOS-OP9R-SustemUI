package com.android.systemui.volume.dialog.utils;

import com.android.systemui.volume.dialog.shared.model.VolumeDialogVisibilityModel;
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class VolumeTracerImpl {
    public static String getMethodName(VolumeDialogVisibilityModel volumeDialogVisibilityModel) {
        if (volumeDialogVisibilityModel instanceof VolumeDialogVisibilityModel.Visible) {
            return "VolumeDialog#show";
        }
        if (volumeDialogVisibilityModel instanceof VolumeDialogVisibilityModel.Dismissed) {
            return "VolumeDialog#dismiss";
        }
        if (volumeDialogVisibilityModel instanceof VolumeDialogVisibilityModel.Invisible) {
            throw new IllegalStateException("Invisible is unsupported");
        }
        throw new NoWhenBranchMatchedException();
    }
}
