package com.android.systemui.statusbar.ui;

import android.content.Context;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.android.systemui.statusbar.policy.ConfigurationControllerExtKt;
import java.lang.invoke.VarHandle;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class SystemBarUtilsState {
    public final Flow statusBarHeight;

    public SystemBarUtilsState(Context context, CoroutineContext coroutineContext, CoroutineContext coroutineContext2, ConfigurationController configurationController, SystemBarUtilsProxyImpl systemBarUtilsProxyImpl) {
        Flow flowBuffer$default = FlowKt.buffer$default(FlowKt.flowOn(FlowKt.onStart(ConfigurationControllerExtKt.getOnConfigChanged(configurationController), new SystemBarUtilsState$statusBarHeight$1(2, null)), coroutineContext2), -1, 2);
        SystemBarUtilsState$special$$inlined$map$1 systemBarUtilsState$special$$inlined$map$1 = new SystemBarUtilsState$special$$inlined$map$1(0);
        systemBarUtilsState$special$$inlined$map$1.$this_unsafeTransform$inlined = flowBuffer$default;
        systemBarUtilsState$special$$inlined$map$1.$proxy$inlined = systemBarUtilsProxyImpl;
        systemBarUtilsState$special$$inlined$map$1.$context$inlined = context;
        VarHandle.storeStoreFence();
        this.statusBarHeight = FlowKt.buffer$default(FlowKt.flowOn(FlowKt.distinctUntilChanged(systemBarUtilsState$special$$inlined$map$1), coroutineContext), -1, 2);
        Flow flowBuffer$default2 = FlowKt.buffer$default(FlowKt.flowOn(FlowKt.onStart(ConfigurationControllerExtKt.getOnConfigChanged(configurationController), new SystemBarUtilsState$statusBarHeaderHeightKeyguard$1(2, null)), coroutineContext2), -1, 2);
        SystemBarUtilsState$special$$inlined$map$1 systemBarUtilsState$special$$inlined$map$12 = new SystemBarUtilsState$special$$inlined$map$1(1);
        systemBarUtilsState$special$$inlined$map$12.$this_unsafeTransform$inlined = flowBuffer$default2;
        systemBarUtilsState$special$$inlined$map$12.$proxy$inlined = systemBarUtilsProxyImpl;
        systemBarUtilsState$special$$inlined$map$12.$context$inlined = context;
        VarHandle.storeStoreFence();
        FlowKt.buffer$default(FlowKt.flowOn(FlowKt.distinctUntilChanged(systemBarUtilsState$special$$inlined$map$12), coroutineContext), -1, 2);
    }
}
