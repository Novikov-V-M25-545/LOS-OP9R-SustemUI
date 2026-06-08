package com.android.systemui.deviceentry.domain.interactor;

import com.android.systemui.deviceentry.shared.model.HelpFaceAuthenticationStatus;
import java.util.Set;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class BiometricMessageInteractor$filterConditionForFaceHelpMessages$4$1$1 implements Function1 {
    public /* synthetic */ Set $msgIdsToShow;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return Boolean.valueOf(this.$msgIdsToShow.contains(Integer.valueOf(((HelpFaceAuthenticationStatus) obj).msgId)));
    }
}
