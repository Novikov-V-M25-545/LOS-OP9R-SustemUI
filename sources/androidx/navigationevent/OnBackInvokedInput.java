package androidx.navigationevent;

import android.window.OnBackInvokedDispatcher;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class OnBackInvokedInput extends NavigationEventInput {
    public boolean backInvokedCallbackRegistered;
    public OnBackInvokedInput$createOnBackAnimationCallback$1 onBackInvokedCallback;
    public OnBackInvokedDispatcher onBackInvokedDispatcher;

    @Override // androidx.navigationevent.NavigationEventInput
    public final void onAdded(NavigationEventDispatcher navigationEventDispatcher) {
        updateBackInvokedCallbackState(navigationEventDispatcher.sharedProcessor.hasEnabledCallbacks);
    }

    @Override // androidx.navigationevent.NavigationEventInput
    public final void onHasEnabledCallbacksChanged(boolean z) {
        updateBackInvokedCallbackState(z);
    }

    public final void updateBackInvokedCallbackState(boolean z) {
        OnBackInvokedInput$createOnBackAnimationCallback$1 onBackInvokedInput$createOnBackAnimationCallback$1 = this.onBackInvokedCallback;
        if (z && !this.backInvokedCallbackRegistered) {
            this.onBackInvokedDispatcher.registerOnBackInvokedCallback(0, onBackInvokedInput$createOnBackAnimationCallback$1);
            this.backInvokedCallbackRegistered = true;
        } else {
            if (z || !this.backInvokedCallbackRegistered) {
                return;
            }
            this.onBackInvokedDispatcher.unregisterOnBackInvokedCallback(onBackInvokedInput$createOnBackAnimationCallback$1);
            this.backInvokedCallbackRegistered = false;
        }
    }
}
