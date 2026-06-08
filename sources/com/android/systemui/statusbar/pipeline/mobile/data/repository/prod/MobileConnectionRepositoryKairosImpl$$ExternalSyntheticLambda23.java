package com.android.systemui.statusbar.pipeline.mobile.data.repository.prod;

import android.net.ConnectivityManager;
import com.android.systemui.kairos.BuildScope;
import com.android.systemui.kairos.BuildScopeKt;
import com.android.systemui.kairos.internal.BuildScopeImpl;
import com.android.systemui.kairos.util.TaggingKt;
import com.android.systemui.statusbar.pipeline.mobile.data.MobileInputLogger;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class MobileConnectionRepositoryKairosImpl$$ExternalSyntheticLambda23 implements Function1 {
    public /* synthetic */ ConnectivityManager f$0;
    public /* synthetic */ MobileConnectionRepositoryKairosImpl f$1;
    public /* synthetic */ MobileInputLogger f$2;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        BuildScope buildScope = (BuildScope) obj;
        return ((BuildScopeImpl) buildScope).stateScope.holdState(BuildScopeKt.conflatedEvents(buildScope, new MobileConnectionRepositoryKairosImpl$hasPrioritizedNetworkCapabilities$1$1(this.f$0, this.f$1, this.f$2, null)), Boolean.FALSE, TaggingKt.nameTag("MobileConnectionRepositoryKairosImpl.hasPrioritizedNetworkCapabilities"));
    }
}
