package com.android.systemui.statusbar.pipeline.mobile.data.repository.prod;

import android.content.IntentFilter;
import com.android.settingslib.mobile.MobileMappings;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.kairos.BuildScope;
import com.android.systemui.kairos.State;
import com.android.systemui.kairos.internal.BuildScopeImpl;
import com.android.systemui.kairos.util.TaggingKt;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.log.table.DiffableExtensionsKairosKt;
import com.android.systemui.statusbar.pipeline.mobile.data.MobileInputLogger$$ExternalSyntheticLambda0;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class MobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda2 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ MobileConnectionsRepositoryKairosImpl f$1;

    public /* synthetic */ MobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                BroadcastDispatcher broadcastDispatcher = (BroadcastDispatcher) this.f$0;
                MobileConnectionsRepositoryKairosImpl mobileConnectionsRepositoryKairosImpl = this.f$1;
                BuildScopeImpl buildScopeImpl = (BuildScopeImpl) ((BuildScope) obj);
                State state = buildScopeImpl.toState(FlowKt.onStart(BroadcastDispatcher.broadcastFlow$default(broadcastDispatcher, new IntentFilter("android.intent.action.ACTION_DEFAULT_DATA_SUBSCRIPTION_CHANGED"), null, new MobileConnectionsRepositoryKairosImpl$$ExternalSyntheticLambda10(9), 14), new MobileConnectionsRepositoryKairosImpl$defaultDataSubId$1$2(mobileConnectionsRepositoryKairosImpl, null)), null, TaggingKt.nameTag("MobileConnectionsRepositoryKairosImpl.defaultDataSubId"));
                DiffableExtensionsKairosKt.logIntDiffsForTable(buildScopeImpl, TaggingKt.nameTag("MobileConnectionsRepositoryKairosImpl.defaultDataSubId::logDiffs"), state, mobileConnectionsRepositoryKairosImpl.tableLogger, "Repo", "defaultSubId");
                return state;
            default:
                MobileConnectionsRepositoryKairosImpl mobileConnectionsRepositoryKairosImpl2 = this.f$1;
                MobileMappings.Config config = (MobileMappings.Config) this.f$0;
                LogBuffer logBuffer = mobileConnectionsRepositoryKairosImpl2.logger.buffer;
                LogMessage logMessageObtain = logBuffer.obtain("MobileInputLog", LogLevel.INFO, new MobileInputLogger$$ExternalSyntheticLambda0(9), null);
                ((LogMessageImpl) logMessageObtain).str1 = config.toString();
                logBuffer.commit(logMessageObtain);
                return Unit.INSTANCE;
        }
    }
}
