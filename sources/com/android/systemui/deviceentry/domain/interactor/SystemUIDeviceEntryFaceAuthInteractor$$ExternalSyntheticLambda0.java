package com.android.systemui.deviceentry.domain.interactor;

import com.android.systemui.bouncer.domain.interactor.PrimaryBouncerInteractor;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class SystemUIDeviceEntryFaceAuthInteractor$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ SystemUIDeviceEntryFaceAuthInteractor f$0;

    public /* synthetic */ SystemUIDeviceEntryFaceAuthInteractor$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        SystemUIDeviceEntryFaceAuthInteractor systemUIDeviceEntryFaceAuthInteractor = this.f$0;
        switch (i) {
            case 0:
                return ((PrimaryBouncerInteractor) systemUIDeviceEntryFaceAuthInteractor.primaryBouncerInteractor.get()).isShowing;
            default:
                return ((PrimaryBouncerInteractor) systemUIDeviceEntryFaceAuthInteractor.primaryBouncerInteractor.get()).isShowingSoon;
        }
    }
}
