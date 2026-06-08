package com.android.systemui.display.data.repository;

import android.view.IWindowManager;
import com.android.app.displaylib.DisplayRepository;
import com.android.app.displaylib.DisplaysWithDecorationsRepository;
import com.android.systemui.statusbar.CommandQueue;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.CallbackFlowBuilder;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DisplaysWithDecorationsRepositoryImpl implements DisplaysWithDecorationsRepository {
    public final CommandQueue commandQueue;
    public final CallbackFlowBuilder decorationEvents = FlowKt.callbackFlow(new DisplaysWithDecorationsRepositoryImpl$decorationEvents$1(this, null));
    public final ReadonlyStateFlow displayIdsWithSystemDecorations;
    public final IWindowManager windowManager;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public abstract class Event {
        public final int displayId;

        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class Add extends Event {
        }

        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class Remove extends Event {
        }

        public Event(int i) {
            this.displayId = i;
        }
    }

    public DisplaysWithDecorationsRepositoryImpl(CommandQueue commandQueue, IWindowManager iWindowManager, CoroutineScope coroutineScope, DisplayRepository displayRepository) {
        this.commandQueue = commandQueue;
        this.windowManager = iWindowManager;
        Iterable iterable = (Iterable) displayRepository.getDisplayIds().getValue();
        ArrayList arrayList = new ArrayList();
        for (Object obj : iterable) {
            if (this.windowManager.shouldShowSystemDecors(((Number) obj).intValue())) {
                arrayList.add(obj);
            }
        }
        Set set = CollectionsKt.toSet(arrayList);
        CallbackFlowBuilder callbackFlowBuilder = this.decorationEvents;
        Flow displayRemovalEvent = displayRepository.getDisplayRemovalEvent();
        DisplaysWithDecorationsRepositoryImpl$special$$inlined$map$1 displaysWithDecorationsRepositoryImpl$special$$inlined$map$1 = new DisplaysWithDecorationsRepositoryImpl$special$$inlined$map$1();
        displaysWithDecorationsRepositoryImpl$special$$inlined$map$1.$this_unsafeTransform$inlined = displayRemovalEvent;
        VarHandle.storeStoreFence();
        this.displayIdsWithSystemDecorations = FlowKt.stateIn(FlowKt.distinctUntilChanged(FlowKt.runningFold(FlowKt.merge(callbackFlowBuilder, displaysWithDecorationsRepositoryImpl$special$$inlined$map$1), set, new DisplaysWithDecorationsRepositoryImpl$displayIdsWithSystemDecorations$2(3, null))), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), set);
    }

    @Override // com.android.app.displaylib.DisplaysWithDecorationsRepository
    public final StateFlow getDisplayIdsWithSystemDecorations() {
        return this.displayIdsWithSystemDecorations;
    }
}
