package com.android.systemui.volume.dialog.domain.interactor;

import com.android.systemui.volume.dialog.domain.interactor.VolumeDialogCallbacksInteractor;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class VolumeDialogCallbacksInteractor$event$1$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ VolumeDialogCallbacksInteractor f$0;
    public /* synthetic */ VolumeDialogCallbacksInteractor.VolumeDialogEventModelProducer f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        VolumeDialogCallbacksInteractor volumeDialogCallbacksInteractor = this.f$0;
        volumeDialogCallbacksInteractor.volumeDialogController.removeCallback(this.f$1);
        return Unit.INSTANCE;
    }
}
