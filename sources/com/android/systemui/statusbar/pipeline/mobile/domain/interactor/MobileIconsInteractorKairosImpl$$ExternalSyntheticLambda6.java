package com.android.systemui.statusbar.pipeline.mobile.domain.interactor;

import com.android.systemui.kairos.BuildScope;
import com.android.systemui.kairos.StateKt;
import com.android.systemui.kairos.internal.BuildScopeImpl;
import com.android.systemui.kairos.util.TaggingKt;
import com.android.systemui.statusbar.pipeline.shared.data.repository.ConnectivityRepositoryImpl;
import com.android.systemui.statusbar.policy.data.repository.UserSetupRepositoryImpl;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class MobileIconsInteractorKairosImpl$$ExternalSyntheticLambda6 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ MobileIconsInteractorKairosImpl$$ExternalSyntheticLambda6(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        Object obj2 = this.f$0;
        switch (i) {
            case 0:
                return ((BuildScopeImpl) ((BuildScope) obj)).toState(((UserSetupRepositoryImpl) obj2).isUserSetUp, TaggingKt.nameTag("MobileIconsInteractorKairosImpl.isUserSetUp"));
            default:
                return StateKt.map(((BuildScopeImpl) ((BuildScope) obj)).toState(((ConnectivityRepositoryImpl) obj2).forceHiddenSlots, TaggingKt.nameTag("MobileIconsInteractorKairosImpl.isForceHidden")), new MobileIconsInteractorKairosImpl$$ExternalSyntheticLambda1(4));
        }
    }
}
