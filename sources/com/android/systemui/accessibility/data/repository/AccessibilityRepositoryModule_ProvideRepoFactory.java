package com.android.systemui.accessibility.data.repository;

import android.os.Handler;
import android.view.accessibility.AccessibilityManager;
import com.android.app.tracing.FlowTracing;
import dagger.internal.Provider;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class AccessibilityRepositoryModule_ProvideRepoFactory implements Provider {
    public static AccessibilityRepositoryImpl provideRepo(AccessibilityManager accessibilityManager, Executor executor, Handler handler, CoroutineScope coroutineScope) {
        AccessibilityRepositoryImpl accessibilityRepositoryImpl = new AccessibilityRepositoryImpl();
        accessibilityRepositoryImpl.manager = accessibilityManager;
        accessibilityRepositoryImpl.bgExecutor = executor;
        accessibilityRepositoryImpl.bgHandler = handler;
        FlowTracing flowTracing = FlowTracing.INSTANCE;
        accessibilityRepositoryImpl.isTouchExplorationEnabled = FlowKt.distinctUntilChanged(FlowTracing.tracedConflatedCallbackFlow("AccessibilityRepository", new AccessibilityRepositoryImpl$isTouchExplorationEnabled$1(accessibilityRepositoryImpl, null)));
        accessibilityRepositoryImpl.isEnabled = FlowKt.distinctUntilChanged(FlowTracing.tracedConflatedCallbackFlow("AccessibilityRepository", new AccessibilityRepositoryImpl$isEnabled$1(accessibilityRepositoryImpl, null)));
        accessibilityRepositoryImpl.isEnabledFiltered = FlowKt.stateIn(FlowTracing.tracedConflatedCallbackFlow("AccessibilityRepository", new AccessibilityRepositoryImpl$isEnabledFiltered$1(accessibilityRepositoryImpl, null)), coroutineScope, SharingStarted.Companion.Eagerly, Boolean.FALSE);
        VarHandle.storeStoreFence();
        return accessibilityRepositoryImpl;
    }
}
