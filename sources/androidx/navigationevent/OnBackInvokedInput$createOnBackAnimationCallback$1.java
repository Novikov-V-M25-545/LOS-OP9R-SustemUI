package androidx.navigationevent;

import android.window.BackEvent;
import android.window.OnBackAnimationCallback;
import androidx.activity.BackEventCompat;
import androidx.activity.OnBackPressedCallback;
import androidx.navigationevent.NavigationEventState;
import kotlinx.coroutines.flow.StateFlowImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class OnBackInvokedInput$createOnBackAnimationCallback$1 implements OnBackAnimationCallback {
    public /* synthetic */ OnBackInvokedInput this$0;

    @Override // android.window.OnBackAnimationCallback
    public final void onBackCancelled() {
        NavigationEventDispatcher navigationEventDispatcher = this.this$0.dispatcher;
        if (navigationEventDispatcher == null) {
            throw new IllegalStateException("This input is not added to any dispatcher.");
        }
        navigationEventDispatcher.sharedProcessor.m814dispatchOnCancellednJ5Eh2s();
    }

    @Override // android.window.OnBackInvokedCallback
    public final void onBackInvoked() {
        this.this$0.dispatchOnBackCompleted();
    }

    @Override // android.window.OnBackAnimationCallback
    public final void onBackProgressed(BackEvent backEvent) {
        Object value;
        NavigationEventState navigationEventState;
        OnBackInvokedInput onBackInvokedInput = this.this$0;
        NavigationEvent NavigationEvent = NavigationEvent_androidKt.NavigationEvent(backEvent);
        NavigationEventDispatcher navigationEventDispatcher = onBackInvokedInput.dispatcher;
        if (navigationEventDispatcher == null) {
            throw new IllegalStateException("This input is not added to any dispatcher.");
        }
        NavigationEventProcessor navigationEventProcessor = navigationEventDispatcher.sharedProcessor;
        OnBackPressedCallback.EventCallback eventCallbackM815resolveEnabledCallbackupBCBHw = navigationEventProcessor.inProgressCallback;
        if (eventCallbackM815resolveEnabledCallbackupBCBHw == null) {
            eventCallbackM815resolveEnabledCallbackupBCBHw = navigationEventProcessor.m815resolveEnabledCallbackupBCBHw(0);
        }
        if (eventCallbackM815resolveEnabledCallbackupBCBHw != null) {
            eventCallbackM815resolveEnabledCallbackupBCBHw.onBackPressedCallback.handleOnBackProgressed(new BackEventCompat(NavigationEvent));
            StateFlowImpl stateFlowImpl = navigationEventProcessor._state;
            do {
                value = stateFlowImpl.getValue();
                navigationEventState = (NavigationEventState) value;
            } while (!stateFlowImpl.compareAndSet(value, new NavigationEventState.InProgress(navigationEventState.getCurrentInfo(), navigationEventState.getBackInfo(), navigationEventState.getForwardInfo(), NavigationEvent)));
        }
    }

    @Override // android.window.OnBackAnimationCallback
    public final void onBackStarted(BackEvent backEvent) {
        Object value;
        NavigationEventState navigationEventState;
        OnBackInvokedInput onBackInvokedInput = this.this$0;
        NavigationEvent NavigationEvent = NavigationEvent_androidKt.NavigationEvent(backEvent);
        NavigationEventDispatcher navigationEventDispatcher = onBackInvokedInput.dispatcher;
        if (navigationEventDispatcher == null) {
            throw new IllegalStateException("This input is not added to any dispatcher.");
        }
        NavigationEventProcessor navigationEventProcessor = navigationEventDispatcher.sharedProcessor;
        if (navigationEventProcessor.inProgressCallback != null) {
            navigationEventProcessor.m814dispatchOnCancellednJ5Eh2s();
        }
        OnBackPressedCallback.EventCallback eventCallbackM815resolveEnabledCallbackupBCBHw = navigationEventProcessor.m815resolveEnabledCallbackupBCBHw(0);
        if (eventCallbackM815resolveEnabledCallbackupBCBHw != null) {
            navigationEventProcessor.inProgressCallback = eventCallbackM815resolveEnabledCallbackupBCBHw;
            eventCallbackM815resolveEnabledCallbackupBCBHw.onBackPressedCallback.handleOnBackStarted(new BackEventCompat(NavigationEvent));
            StateFlowImpl stateFlowImpl = navigationEventProcessor._state;
            do {
                value = stateFlowImpl.getValue();
                navigationEventState = (NavigationEventState) value;
            } while (!stateFlowImpl.compareAndSet(value, new NavigationEventState.InProgress(navigationEventState.getCurrentInfo(), navigationEventState.getBackInfo(), navigationEventState.getForwardInfo(), NavigationEvent)));
        }
    }
}
