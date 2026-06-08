package com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel;

import com.android.systemui.kairos.BuildScope;
import com.android.systemui.kairos.CombineKt;
import com.android.systemui.kairos.Incremental;
import com.android.systemui.kairos.IncrementalKt;
import com.android.systemui.kairos.StateKt;
import com.android.systemui.kairos.StateKt$$ExternalSyntheticLambda4;
import com.android.systemui.kairos.util.TaggingKt;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class MobileIconsViewModelKairos$$ExternalSyntheticLambda2 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ MobileIconsViewModelKairos f$0;

    public /* synthetic */ MobileIconsViewModelKairos$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        MobileIconsViewModelKairos mobileIconsViewModelKairos = this.f$0;
        BuildScope buildScope = (BuildScope) obj;
        switch (i) {
            case 0:
                Incremental incremental = mobileIconsViewModelKairos.interactor.icons;
                MobileIconsViewModelKairos$$ExternalSyntheticLambda4 mobileIconsViewModelKairos$$ExternalSyntheticLambda4 = new MobileIconsViewModelKairos$$ExternalSyntheticLambda4();
                mobileIconsViewModelKairos$$ExternalSyntheticLambda4.f$0 = mobileIconsViewModelKairos;
                VarHandle.storeStoreFence();
                return BuildScope.applyLatestSpecForKey$default(buildScope, IncrementalKt.mapValues(incremental, mobileIconsViewModelKairos$$ExternalSyntheticLambda4), TaggingKt.nameTag("MobileIconsViewModelKairos.icons"));
            default:
                return StateKt.flatMap(CombineKt.combine(StateKt.map(mobileIconsViewModelKairos.subscriptionIds, new MobileIconsViewModelKairos$$ExternalSyntheticLambda0(2)), mobileIconsViewModelKairos.icons, new MobileIconsViewModelKairos$$ExternalSyntheticLambda6()), TaggingKt.toNameData(TaggingKt.nameTag("State.flatten"), "State.flatten"), new StateKt$$ExternalSyntheticLambda4());
        }
    }
}
