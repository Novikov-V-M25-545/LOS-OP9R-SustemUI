package com.android.systemui.deviceentry.domain.interactor;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class BiometricMessageInteractor$filterConditionForFaceHelpMessages$4$2 implements Function1 {
    public static final BiometricMessageInteractor$filterConditionForFaceHelpMessages$4$2 INSTANCE = new BiometricMessageInteractor$filterConditionForFaceHelpMessages$4$2(0);
    public static final BiometricMessageInteractor$filterConditionForFaceHelpMessages$4$2 INSTANCE$1 = new BiometricMessageInteractor$filterConditionForFaceHelpMessages$4$2(1);
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ BiometricMessageInteractor$filterConditionForFaceHelpMessages$4$2(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                return Boolean.TRUE;
            default:
                return Boolean.FALSE;
        }
    }
}
