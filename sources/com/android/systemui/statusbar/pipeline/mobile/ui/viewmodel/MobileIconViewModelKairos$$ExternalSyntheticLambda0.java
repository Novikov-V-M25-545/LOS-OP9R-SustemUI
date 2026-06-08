package com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel;

import com.android.systemui.kairos.BuildScope;
import com.android.systemui.kairos.BuildScopeKt;
import com.android.systemui.kairos.State;
import com.android.systemui.kairos.internal.BuildScopeImpl;
import com.android.systemui.kairos.util.PartialNameTag;
import com.android.systemui.kairos.util.TaggingKt;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class MobileIconViewModelKairos$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ MobileIconViewModelKairos f$0;

    public /* synthetic */ MobileIconViewModelKairos$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        MobileIconViewModelKairos mobileIconViewModelKairos = this.f$0;
        BuildScope buildScope = (BuildScope) obj;
        switch (i) {
            case 0:
                return ((BuildScopeImpl) buildScope).toState(mobileIconViewModelKairos.airplaneModeInteractor.isAirplaneMode, TaggingKt.nameTag("MobileIconViewModelKairos.isAirplaneMode"));
            default:
                State stateIsNonTerrestrial = mobileIconViewModelKairos.iconInteractor.isNonTerrestrial();
                PartialNameTag partialNameTagNameTag = TaggingKt.nameTag("MobileIconViewModelKairos.vmProvider");
                MobileIconViewModelKairos$$ExternalSyntheticLambda12 mobileIconViewModelKairos$$ExternalSyntheticLambda12 = new MobileIconViewModelKairos$$ExternalSyntheticLambda12();
                mobileIconViewModelKairos$$ExternalSyntheticLambda12.f$0 = mobileIconViewModelKairos;
                VarHandle.storeStoreFence();
                BuildScopeImpl buildScopeImpl = (BuildScopeImpl) buildScope;
                buildScopeImpl.getClass();
                return BuildScopeKt.mapLatestBuild(buildScopeImpl, TaggingKt.toNameData(partialNameTagNameTag, "State.mapLatestBuild"), stateIsNonTerrestrial, mobileIconViewModelKairos$$ExternalSyntheticLambda12);
        }
    }
}
