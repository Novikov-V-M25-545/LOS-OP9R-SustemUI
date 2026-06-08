package com.android.systemui.dreams.homecontrols.service;

import com.android.systemui.dagger.DaggerReferenceGlobalRootComponent;
import com.android.systemui.dreams.DreamLogger;
import com.android.systemui.dreams.homecontrols.shared.model.HomeControlsDataSource;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.util.kotlin.FlowDumperImpl;
import com.android.systemui.util.service.ObservableServiceConnection;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SafeFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class RemoteHomeControlsDataSourceDelegator extends FlowDumperImpl implements HomeControlsDataSource {
    public final ObservableServiceConnection.Callback callback;
    public final SafeFlow componentInfo;
    public final Lazy connectionManager$delegate;
    public final DreamLogger logger;
    public final MutableStateFlow proxyState;

    public RemoteHomeControlsDataSourceDelegator(CoroutineScope coroutineScope, DaggerReferenceGlobalRootComponent.HomeControlsRemoteServiceComponentFactory homeControlsRemoteServiceComponentFactory, LogBuffer logBuffer, DumpManager dumpManager) {
        super(dumpManager);
        this.logger = new DreamLogger(logBuffer, "HomeControlsRemoteDataSourceDelegator");
        RemoteHomeControlsDataSourceDelegator$$ExternalSyntheticLambda0 remoteHomeControlsDataSourceDelegator$$ExternalSyntheticLambda0 = new RemoteHomeControlsDataSourceDelegator$$ExternalSyntheticLambda0();
        remoteHomeControlsDataSourceDelegator$$ExternalSyntheticLambda0.f$0 = homeControlsRemoteServiceComponentFactory;
        remoteHomeControlsDataSourceDelegator$$ExternalSyntheticLambda0.f$1 = this;
        VarHandle.storeStoreFence();
        this.connectionManager$delegate = LazyKt__LazyJVMKt.lazy(remoteHomeControlsDataSourceDelegator$$ExternalSyntheticLambda0);
        StateFlowImpl stateFlowImplMutableStateFlow = StateFlowKt.MutableStateFlow(null);
        StateFlow subscriptionCount = stateFlowImplMutableStateFlow.getSubscriptionCount();
        RemoteHomeControlsDataSourceDelegator$proxyState$lambda$2$$inlined$map$1 remoteHomeControlsDataSourceDelegator$proxyState$lambda$2$$inlined$map$1 = new RemoteHomeControlsDataSourceDelegator$proxyState$lambda$2$$inlined$map$1();
        remoteHomeControlsDataSourceDelegator$proxyState$lambda$2$$inlined$map$1.$this_unsafeTransform$inlined = subscriptionCount;
        VarHandle.storeStoreFence();
        FlowKt.launchIn(FlowKt.onEach(FlowKt.distinctUntilChanged(FlowKt.dropWhile(remoteHomeControlsDataSourceDelegator$proxyState$lambda$2$$inlined$map$1, new RemoteHomeControlsDataSourceDelegator$proxyState$1$2(2, null))), new RemoteHomeControlsDataSourceDelegator$proxyState$1$3(this, null)), coroutineScope);
        dumpValue("proxyState", stateFlowImplMutableStateFlow);
        this.proxyState = stateFlowImplMutableStateFlow;
        RemoteHomeControlsDataSourceDelegator$callback$1 remoteHomeControlsDataSourceDelegator$callback$1 = new RemoteHomeControlsDataSourceDelegator$callback$1();
        remoteHomeControlsDataSourceDelegator$callback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.callback = remoteHomeControlsDataSourceDelegator$callback$1;
        this.componentInfo = (SafeFlow) dumpWhileCollecting(FlowKt.transformLatest(FlowKt.filterNotNull(stateFlowImplMutableStateFlow), new RemoteHomeControlsDataSourceDelegator$special$$inlined$flatMapLatest$1(3, null)), "componentInfo");
    }

    @Override // com.android.systemui.dreams.homecontrols.shared.model.HomeControlsDataSource
    public final Flow getComponentInfo() {
        return this.componentInfo;
    }
}
