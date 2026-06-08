package androidx.activity;

import androidx.navigationevent.NavigationEventDispatcher;
import androidx.navigationevent.NavigationEventProcessor;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.collections.EmptyList;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class OnBackPressedCallback {
    public boolean isEnabled;
    public final List eventCallbacks = new ArrayList();
    public final CopyOnWriteArrayList closeables = new CopyOnWriteArrayList();

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class EventCallback {
        public EmptyList backInfo;
        public NavigationEventDispatcher dispatcher;
        public EmptyList forwardInfo;
        public boolean isBackEnabled;
        public boolean isForwardEnabled;
        public OnBackPressedCallback onBackPressedCallback;

        public final void remove() {
            NavigationEventDispatcher navigationEventDispatcher = this.dispatcher;
            if (navigationEventDispatcher != null) {
                NavigationEventProcessor navigationEventProcessor = navigationEventDispatcher.sharedProcessor;
                if (equals(navigationEventProcessor.inProgressCallback)) {
                    this.onBackPressedCallback.handleOnBackCancelled();
                    navigationEventProcessor.inProgressCallback = null;
                }
                navigationEventProcessor.overlayCallbacks.remove(this);
                navigationEventProcessor.defaultCallbacks.remove(this);
                this.dispatcher = null;
                navigationEventProcessor.updateEnabledCallbacks();
                navigationEventDispatcher.callbacks.remove(this);
            }
        }
    }

    public OnBackPressedCallback(boolean z) {
        this.isEnabled = z;
    }

    public abstract void handleOnBackPressed();

    public final void remove() throws Exception {
        Iterator it = this.closeables.iterator();
        while (it.hasNext()) {
            ((AutoCloseable) it.next()).close();
        }
        this.closeables.clear();
        Iterator it2 = this.eventCallbacks.iterator();
        while (it2.hasNext()) {
            ((EventCallback) it2.next()).remove();
        }
        this.eventCallbacks.clear();
    }

    public final void setEnabled(boolean z) {
        this.isEnabled = z;
        for (EventCallback eventCallback : this.eventCallbacks) {
            if (eventCallback.isBackEnabled != z) {
                eventCallback.isBackEnabled = z;
                NavigationEventDispatcher navigationEventDispatcher = eventCallback.dispatcher;
                if (navigationEventDispatcher != null) {
                    navigationEventDispatcher.sharedProcessor.updateEnabledCallbacks();
                }
            }
        }
    }

    public void handleOnBackCancelled() {
    }

    public void handleOnBackProgressed(BackEventCompat backEventCompat) {
    }

    public void handleOnBackStarted(BackEventCompat backEventCompat) {
    }
}
