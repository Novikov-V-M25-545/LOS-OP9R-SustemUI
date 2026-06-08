package androidx.activity;

import androidx.activity.OnBackPressedCallback;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.navigationevent.NavigationEventDispatcher;
import androidx.navigationevent.NavigationEventProcessor;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class OnBackPressedDispatcher$addCallback$lifecycleObserver$1 implements LifecycleEventObserver, AutoCloseable {
    public /* synthetic */ Lifecycle $lifecycle;
    public OnBackPressedCallback.EventCallback eventCallback;
    public /* synthetic */ OnBackPressedDispatcher this$0;

    @Override // java.lang.AutoCloseable
    public final void close() {
        this.$lifecycle.removeObserver(this);
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event != Lifecycle.Event.ON_START) {
            if (event == Lifecycle.Event.ON_STOP) {
                this.eventCallback.remove();
                return;
            } else {
                if (event == Lifecycle.Event.ON_DESTROY) {
                    this.eventCallback.remove();
                    this.$lifecycle.removeObserver(this);
                    return;
                }
                return;
            }
        }
        NavigationEventDispatcher navigationEventDispatcher = (NavigationEventDispatcher) this.this$0.eventDispatcher$delegate.getValue();
        OnBackPressedCallback.EventCallback eventCallback = this.eventCallback;
        navigationEventDispatcher.getClass();
        NavigationEventProcessor navigationEventProcessor = navigationEventDispatcher.sharedProcessor;
        navigationEventProcessor.getClass();
        if (eventCallback.dispatcher != null) {
            throw new IllegalArgumentException(("Callback '" + eventCallback + "' is already registered with a dispatcher").toString());
        }
        navigationEventProcessor.defaultCallbacks.addFirst(eventCallback);
        eventCallback.dispatcher = navigationEventDispatcher;
        navigationEventProcessor.updateEnabledCallbacks();
        navigationEventDispatcher.callbacks.add(eventCallback);
    }
}
