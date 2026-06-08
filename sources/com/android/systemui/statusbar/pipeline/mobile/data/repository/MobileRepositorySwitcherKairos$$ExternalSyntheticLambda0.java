package com.android.systemui.statusbar.pipeline.mobile.data.repository;

import com.android.systemui.demomode.DemoModeController;
import com.android.systemui.kairos.BuildScope;
import com.android.systemui.kairos.BuildScopeKt;
import com.android.systemui.kairos.State;
import com.android.systemui.kairos.internal.BuildScopeImpl;
import com.android.systemui.kairos.util.PartialNameTag;
import com.android.systemui.kairos.util.TaggingKt;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class MobileRepositorySwitcherKairos$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ MobileRepositorySwitcherKairos$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        Object obj2 = this.f$0;
        switch (i) {
            case 0:
                DemoModeController demoModeController = (DemoModeController) obj2;
                return ((BuildScopeImpl) ((BuildScope) obj)).toState(FlowConflatedKt.conflatedCallbackFlow(new MobileRepositorySwitcherKairos$isDemoMode$1$1(demoModeController, null)), Boolean.valueOf(demoModeController.isInDemoMode), TaggingKt.nameTag("MobileRepositorySwitcherKairos.isDemoMode"));
            default:
                MobileRepositorySwitcherKairos mobileRepositorySwitcherKairos = (MobileRepositorySwitcherKairos) obj2;
                State state = mobileRepositorySwitcherKairos.isDemoMode;
                PartialNameTag partialNameTagNameTag = TaggingKt.nameTag("MobileRepositorySwitcherKairos.activeRepo");
                MobileRepositorySwitcherKairos$$ExternalSyntheticLambda17 mobileRepositorySwitcherKairos$$ExternalSyntheticLambda17 = new MobileRepositorySwitcherKairos$$ExternalSyntheticLambda17();
                mobileRepositorySwitcherKairos$$ExternalSyntheticLambda17.f$0 = mobileRepositorySwitcherKairos;
                VarHandle.storeStoreFence();
                BuildScopeImpl buildScopeImpl = (BuildScopeImpl) ((BuildScope) obj);
                buildScopeImpl.getClass();
                return BuildScopeKt.mapLatestBuild(buildScopeImpl, TaggingKt.toNameData(partialNameTagNameTag, "State.mapLatestBuild"), state, mobileRepositorySwitcherKairos$$ExternalSyntheticLambda17);
        }
    }
}
