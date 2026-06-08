package com.android.app.displaylib;

import android.view.IWindowManager;
import dagger.internal.InstanceFactory;
import dagger.internal.Provider;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.CallbackFlowBuilder;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DisplaysWithDecorationsRepositoryImpl_Factory implements Provider {
    public InstanceFactory bgApplicationScopeProvider;
    public Provider displayRepositoryProvider;
    public InstanceFactory windowManagerProvider;

    @Override // javax.inject.Provider
    public final Object get() {
        IWindowManager iWindowManager = (IWindowManager) this.windowManagerProvider.instance;
        CoroutineScope coroutineScope = (CoroutineScope) this.bgApplicationScopeProvider.instance;
        DisplayRepository displayRepository = (DisplayRepository) this.displayRepositoryProvider.get();
        DisplaysWithDecorationsRepositoryImpl displaysWithDecorationsRepositoryImpl = new DisplaysWithDecorationsRepositoryImpl();
        displaysWithDecorationsRepositoryImpl.windowManager = iWindowManager;
        displaysWithDecorationsRepositoryImpl.decorationEvents = FlowKt.callbackFlow(new DisplaysWithDecorationsRepositoryImpl$decorationEvents$1(displaysWithDecorationsRepositoryImpl, null));
        Iterable iterable = (Iterable) displayRepository.getDisplayIds().getValue();
        ArrayList arrayList = new ArrayList();
        for (Object obj : iterable) {
            if (displaysWithDecorationsRepositoryImpl.windowManager.shouldShowSystemDecors(((Number) obj).intValue())) {
                arrayList.add(obj);
            }
        }
        Set set = CollectionsKt.toSet(arrayList);
        CallbackFlowBuilder callbackFlowBuilder = displaysWithDecorationsRepositoryImpl.decorationEvents;
        Flow displayRemovalEvent = displayRepository.getDisplayRemovalEvent();
        DisplaysWithDecorationsRepositoryImpl$special$$inlined$map$1 displaysWithDecorationsRepositoryImpl$special$$inlined$map$1 = new DisplaysWithDecorationsRepositoryImpl$special$$inlined$map$1();
        displaysWithDecorationsRepositoryImpl$special$$inlined$map$1.$this_unsafeTransform$inlined = displayRemovalEvent;
        VarHandle.storeStoreFence();
        displaysWithDecorationsRepositoryImpl.displayIdsWithSystemDecorations = FlowKt.stateIn(FlowKt.distinctUntilChanged(FlowKt.runningFold(FlowKt.merge(callbackFlowBuilder, displaysWithDecorationsRepositoryImpl$special$$inlined$map$1), set, new DisplaysWithDecorationsRepositoryImpl$displayIdsWithSystemDecorations$2(3, null))), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), set);
        VarHandle.storeStoreFence();
        return displaysWithDecorationsRepositoryImpl;
    }
}
