package androidx.activity;

import androidx.navigationevent.DirectNavigationEventInput;
import androidx.navigationevent.NavigationEventDispatcher;
import androidx.navigationevent.NavigationEventInfo$NotProvided;
import androidx.navigationevent.NavigationEventProcessor;
import androidx.navigationevent.NavigationEventState;
import java.lang.invoke.VarHandle;
import java.util.LinkedHashSet;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class OnBackPressedDispatcher$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ OnBackPressedDispatcher f$0;

    public /* synthetic */ OnBackPressedDispatcher$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        OnBackPressedDispatcher onBackPressedDispatcher = this.f$0;
        switch (i) {
            case 0:
                OnBackPressedDispatcher$$ExternalSyntheticLambda0 onBackPressedDispatcher$$ExternalSyntheticLambda0 = new OnBackPressedDispatcher$$ExternalSyntheticLambda0(2);
                onBackPressedDispatcher$$ExternalSyntheticLambda0.f$0 = onBackPressedDispatcher;
                VarHandle.storeStoreFence();
                NavigationEventDispatcher navigationEventDispatcher = new NavigationEventDispatcher();
                navigationEventDispatcher.fallbackOnBackPressed = onBackPressedDispatcher$$ExternalSyntheticLambda0;
                NavigationEventProcessor navigationEventProcessor = new NavigationEventProcessor();
                NavigationEventInfo$NotProvided navigationEventInfo$NotProvided = NavigationEventInfo$NotProvided.INSTANCE;
                EmptyList emptyList = EmptyList.INSTANCE;
                StateFlowImpl stateFlowImplMutableStateFlow = StateFlowKt.MutableStateFlow(new NavigationEventState.Idle(navigationEventInfo$NotProvided, emptyList, emptyList));
                navigationEventProcessor._state = stateFlowImplMutableStateFlow;
                new ReadonlyStateFlow(stateFlowImplMutableStateFlow);
                navigationEventProcessor.overlayCallbacks = new ArrayDeque();
                navigationEventProcessor.defaultCallbacks = new ArrayDeque();
                navigationEventProcessor.inputs = new LinkedHashSet();
                VarHandle.storeStoreFence();
                navigationEventDispatcher.sharedProcessor = navigationEventProcessor;
                new LinkedHashSet();
                navigationEventDispatcher.callbacks = new LinkedHashSet();
                navigationEventDispatcher.inputs = new LinkedHashSet();
                VarHandle.storeStoreFence();
                return navigationEventDispatcher;
            case 1:
                DirectNavigationEventInput directNavigationEventInput = new DirectNavigationEventInput();
                ((NavigationEventDispatcher) onBackPressedDispatcher.eventDispatcher$delegate.getValue()).addInput(directNavigationEventInput);
                return directNavigationEventInput;
            default:
                Runnable runnable = onBackPressedDispatcher.fallbackOnBackPressed;
                if (runnable != null) {
                    runnable.run();
                }
                return Unit.INSTANCE;
        }
    }
}
