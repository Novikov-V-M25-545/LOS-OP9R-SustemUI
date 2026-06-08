package androidx.navigationevent;

import androidx.activity.OnBackPressedCallback;
import androidx.activity.OnBackPressedDispatcher$$ExternalSyntheticLambda0;
import androidx.navigationevent.NavigationEventState;
import kotlinx.coroutines.flow.StateFlowImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class NavigationEventInput {
    public NavigationEventDispatcher dispatcher;

    public final void dispatchOnBackCompleted() {
        Object value;
        NavigationEventState navigationEventState;
        NavigationEventDispatcher navigationEventDispatcher = this.dispatcher;
        if (navigationEventDispatcher == null) {
            throw new IllegalStateException("This input is not added to any dispatcher.");
        }
        NavigationEventProcessor navigationEventProcessor = navigationEventDispatcher.sharedProcessor;
        OnBackPressedDispatcher$$ExternalSyntheticLambda0 onBackPressedDispatcher$$ExternalSyntheticLambda0 = navigationEventDispatcher.fallbackOnBackPressed;
        OnBackPressedCallback.EventCallback eventCallbackM815resolveEnabledCallbackupBCBHw = navigationEventProcessor.inProgressCallback;
        if (eventCallbackM815resolveEnabledCallbackupBCBHw == null) {
            eventCallbackM815resolveEnabledCallbackupBCBHw = navigationEventProcessor.m815resolveEnabledCallbackupBCBHw(0);
        }
        navigationEventProcessor.inProgressCallback = null;
        if (eventCallbackM815resolveEnabledCallbackupBCBHw == null) {
            onBackPressedDispatcher$$ExternalSyntheticLambda0.invoke();
            return;
        }
        eventCallbackM815resolveEnabledCallbackupBCBHw.onBackPressedCallback.handleOnBackPressed();
        StateFlowImpl stateFlowImpl = navigationEventProcessor._state;
        do {
            value = stateFlowImpl.getValue();
            navigationEventState = (NavigationEventState) value;
        } while (!stateFlowImpl.compareAndSet(value, new NavigationEventState.Idle(navigationEventState.getCurrentInfo(), navigationEventState.getBackInfo(), navigationEventState.getForwardInfo())));
    }

    public void onAdded(NavigationEventDispatcher navigationEventDispatcher) {
    }

    public void onHasEnabledCallbacksChanged(boolean z) {
    }
}
