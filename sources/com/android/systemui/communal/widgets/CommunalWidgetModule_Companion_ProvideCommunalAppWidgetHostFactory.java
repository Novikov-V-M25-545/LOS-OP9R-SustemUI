package com.android.systemui.communal.widgets;

import android.content.Context;
import com.android.systemui.communal.shared.model.GlanceableHubMultiUserHelper;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.Logger;
import dagger.internal.Provider;
import java.lang.invoke.VarHandle;
import java.util.LinkedHashSet;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.ReadonlySharedFlow;
import kotlinx.coroutines.flow.SharedFlowImpl;
import kotlinx.coroutines.flow.SharedFlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class CommunalWidgetModule_Companion_ProvideCommunalAppWidgetHostFactory implements Provider {
    public static CommunalAppWidgetHost provideCommunalAppWidgetHost(Context context, CoroutineScope coroutineScope, LogBuffer logBuffer, GlanceableHubMultiUserHelper glanceableHubMultiUserHelper) {
        CommunalAppWidgetHost communalAppWidgetHost = new CommunalAppWidgetHost(context, 116);
        communalAppWidgetHost.backgroundScope = coroutineScope;
        glanceableHubMultiUserHelper.getClass();
        communalAppWidgetHost.logger = new Logger(logBuffer, "CommunalAppWidgetHost");
        SharedFlowImpl sharedFlowImplMutableSharedFlow$default = SharedFlowKt.MutableSharedFlow$default(0, 0, null, 7);
        communalAppWidgetHost._appWidgetIdToRemove = sharedFlowImplMutableSharedFlow$default;
        communalAppWidgetHost.appWidgetIdToRemove = new ReadonlySharedFlow(sharedFlowImplMutableSharedFlow$default);
        communalAppWidgetHost.observers = new LinkedHashSet();
        VarHandle.storeStoreFence();
        return communalAppWidgetHost;
    }
}
