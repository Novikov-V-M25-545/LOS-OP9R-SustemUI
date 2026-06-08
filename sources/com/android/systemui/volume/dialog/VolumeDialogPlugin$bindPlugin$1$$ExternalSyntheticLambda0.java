package com.android.systemui.volume.dialog;

import com.android.systemui.volume.dialog.shared.model.VolumeDialogCsdWarningModel;
import com.android.systemui.volume.dialog.shared.model.VolumeDialogSafetyWarningModel;
import com.android.systemui.volume.dialog.ui.viewmodel.VolumeDialogPluginViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class VolumeDialogPlugin$bindPlugin$1$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ VolumeDialogPluginViewModel f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        VolumeDialogPluginViewModel volumeDialogPluginViewModel = this.f$0;
        switch (i) {
            case 0:
                volumeDialogPluginViewModel.dialogSafetyWarningInteractor.stateInteractor.setSafetyWarning(VolumeDialogSafetyWarningModel.Invisible.INSTANCE);
                break;
            default:
                volumeDialogPluginViewModel.dialogCsdWarningInteractor.stateInteractor.setCsdWarning(VolumeDialogCsdWarningModel.Invisible.INSTANCE);
                break;
        }
        return Unit.INSTANCE;
    }
}
