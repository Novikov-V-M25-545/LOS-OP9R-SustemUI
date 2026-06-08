package com.android.systemui.statusbar.pipeline.mobile.data.repository.prod;

import android.content.IntentFilter;
import com.android.systemui.Dumpable;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.kairos.BuildScope;
import com.android.systemui.kairos.BuildScopeKt;
import com.android.systemui.kairos.internal.BuildScopeImpl;
import com.android.systemui.kairos.util.PartialNameTag;
import com.android.systemui.kairos.util.TaggingKt;
import com.android.systemui.statusbar.pipeline.shared.data.repository.ConnectivityRepositoryImpl;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class MobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda3 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Dumpable f$0;

    public /* synthetic */ MobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda3(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        Dumpable dumpable = this.f$0;
        switch (i) {
            case 0:
                Flow flowBroadcastFlow$default = BroadcastDispatcher.broadcastFlow$default((BroadcastDispatcher) dumpable, new IntentFilter("android.telephony.action.CARRIER_CONFIG_CHANGED"), null, 14);
                PartialNameTag partialNameTagNameTag = TaggingKt.nameTag("MobileConnectionsRepositoryKairosImpl.carrierConfigChangedEvent");
                BuildScopeImpl buildScopeImpl = (BuildScopeImpl) ((BuildScope) obj);
                buildScopeImpl.getClass();
                return BuildScopeKt.toEvents(buildScopeImpl, TaggingKt.toNameData(partialNameTagNameTag, "Flow.toEvents"), flowBroadcastFlow$default);
            case 1:
                Flow flowBroadcastFlow$default2 = BroadcastDispatcher.broadcastFlow$default((BroadcastDispatcher) dumpable, new IntentFilter("android.intent.action.SERVICE_STATE"), null, new MobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda10(7), 14);
                PartialNameTag partialNameTagNameTag2 = TaggingKt.nameTag("MobileConnectionsRepositoryKairosImpl.serviceStateChangedEvent");
                BuildScopeImpl buildScopeImpl2 = (BuildScopeImpl) ((BuildScope) obj);
                buildScopeImpl2.getClass();
                return BuildScopeKt.toEvents(buildScopeImpl2, TaggingKt.toNameData(partialNameTagNameTag2, "Flow.toEvents"), flowBroadcastFlow$default2);
            default:
                return ((BuildScopeImpl) ((BuildScope) obj)).toState(((ConnectivityRepositoryImpl) dumpable).defaultConnections, TaggingKt.nameTag("MobileConnectionsRepositoryKairos.defaultConnections"));
        }
    }
}
