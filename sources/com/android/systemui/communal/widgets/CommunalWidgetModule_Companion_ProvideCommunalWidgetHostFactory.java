package com.android.systemui.communal.widgets;

import com.android.systemui.communal.shared.model.GlanceableHubMultiUserHelper;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.Logger;
import com.android.systemui.user.domain.interactor.SelectedUserInteractor;
import dagger.internal.Provider;
import java.lang.invoke.VarHandle;
import java.util.Optional;
import kotlin.collections.MapsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class CommunalWidgetModule_Companion_ProvideCommunalWidgetHostFactory implements Provider {
    public static CommunalWidgetHost provideCommunalWidgetHost(CoroutineScope coroutineScope, Optional optional, CommunalAppWidgetHost communalAppWidgetHost, SelectedUserInteractor selectedUserInteractor, LogBuffer logBuffer, GlanceableHubMultiUserHelper glanceableHubMultiUserHelper) {
        CommunalWidgetHost communalWidgetHost = new CommunalWidgetHost();
        communalWidgetHost.bgScope = coroutineScope;
        communalWidgetHost.appWidgetManager = optional;
        communalWidgetHost.appWidgetHost = communalAppWidgetHost;
        communalWidgetHost.selectedUserInteractor = selectedUserInteractor;
        glanceableHubMultiUserHelper.getClass();
        communalWidgetHost.logger = new Logger(logBuffer, "CommunalWidgetHost");
        StateFlowImpl stateFlowImplMutableStateFlow = StateFlowKt.MutableStateFlow(MapsKt.emptyMap());
        communalWidgetHost._appWidgetProviders = stateFlowImplMutableStateFlow;
        communalWidgetHost.appWidgetProviders = new ReadonlyStateFlow(stateFlowImplMutableStateFlow);
        VarHandle.storeStoreFence();
        return communalWidgetHost;
    }
}
