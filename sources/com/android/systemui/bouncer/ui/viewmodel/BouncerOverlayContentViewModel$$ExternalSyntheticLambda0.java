package com.android.systemui.bouncer.ui.viewmodel;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class BouncerOverlayContentViewModel$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ BouncerOverlayContentViewModel f$0;

    public /* synthetic */ BouncerOverlayContentViewModel$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        BouncerOverlayContentViewModel bouncerOverlayContentViewModel = this.f$0;
        switch (i) {
            case 0:
                break;
            case 1:
                bouncerOverlayContentViewModel.wipeDialogMessage.setValue(null);
                break;
            default:
                bouncerOverlayContentViewModel.lockoutDialogMessage.setValue(null);
                break;
        }
        return Unit.INSTANCE;
    }
}
