package com.android.systemui.keyguard.ui.preview;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class KeyguardPreviewRenderer$$ExternalSyntheticLambda2 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ KeyguardPreviewRenderer f$0;

    public /* synthetic */ KeyguardPreviewRenderer$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        KeyguardPreviewRenderer keyguardPreviewRenderer = this.f$0;
        int iIntValue = ((Integer) obj).intValue();
        switch (i) {
            case 0:
                keyguardPreviewRenderer.indicationController.showTransientIndication(iIntValue);
                break;
            default:
                keyguardPreviewRenderer.indicationController.showTransientIndication(iIntValue);
                break;
        }
        return Unit.INSTANCE;
    }
}
