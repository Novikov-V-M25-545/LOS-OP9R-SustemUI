package androidx.activity;

import android.window.OnBackInvokedDispatcher;
import androidx.activity.OnBackPressedCallback;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import androidx.navigationevent.NavigationEventDispatcher;
import androidx.navigationevent.OnBackInvokedInput;
import androidx.navigationevent.OnBackInvokedInput$createOnBackAnimationCallback$1;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.EmptyList;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class OnBackPressedDispatcher {
    public final Lazy directInput$delegate;
    public final Lazy eventDispatcher$delegate;
    public final Runnable fallbackOnBackPressed;

    public OnBackPressedDispatcher(Runnable runnable) {
        this.fallbackOnBackPressed = runnable;
        OnBackPressedDispatcher$$ExternalSyntheticLambda0 onBackPressedDispatcher$$ExternalSyntheticLambda0 = new OnBackPressedDispatcher$$ExternalSyntheticLambda0(0);
        onBackPressedDispatcher$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.eventDispatcher$delegate = LazyKt__LazyJVMKt.lazy(onBackPressedDispatcher$$ExternalSyntheticLambda0);
        OnBackPressedDispatcher$$ExternalSyntheticLambda0 onBackPressedDispatcher$$ExternalSyntheticLambda02 = new OnBackPressedDispatcher$$ExternalSyntheticLambda0(1);
        onBackPressedDispatcher$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        this.directInput$delegate = LazyKt__LazyJVMKt.lazy(onBackPressedDispatcher$$ExternalSyntheticLambda02);
    }

    public final void addCallback(LifecycleOwner lifecycleOwner, OnBackPressedCallback onBackPressedCallback) {
        Lifecycle lifecycle = lifecycleOwner.getLifecycle();
        if (((LifecycleRegistry) lifecycle).state == Lifecycle.State.DESTROYED) {
            return;
        }
        OnBackPressedDispatcher$addCallback$lifecycleObserver$1 onBackPressedDispatcher$addCallback$lifecycleObserver$1 = new OnBackPressedDispatcher$addCallback$lifecycleObserver$1();
        onBackPressedDispatcher$addCallback$lifecycleObserver$1.this$0 = this;
        onBackPressedDispatcher$addCallback$lifecycleObserver$1.$lifecycle = lifecycle;
        boolean z = onBackPressedCallback.isEnabled;
        OnBackPressedCallback.EventCallback eventCallback = new OnBackPressedCallback.EventCallback();
        EmptyList emptyList = EmptyList.INSTANCE;
        eventCallback.backInfo = emptyList;
        eventCallback.forwardInfo = emptyList;
        eventCallback.isBackEnabled = z;
        eventCallback.isForwardEnabled = true;
        eventCallback.onBackPressedCallback = onBackPressedCallback;
        VarHandle.storeStoreFence();
        onBackPressedCallback.eventCallbacks.add(eventCallback);
        onBackPressedDispatcher$addCallback$lifecycleObserver$1.eventCallback = eventCallback;
        VarHandle.storeStoreFence();
        lifecycle.addObserver(onBackPressedDispatcher$addCallback$lifecycleObserver$1);
        onBackPressedCallback.closeables.add(onBackPressedDispatcher$addCallback$lifecycleObserver$1);
    }

    public final void setOnBackInvokedDispatcher(OnBackInvokedDispatcher onBackInvokedDispatcher) {
        OnBackInvokedInput onBackInvokedInput = new OnBackInvokedInput();
        onBackInvokedInput.onBackInvokedDispatcher = onBackInvokedDispatcher;
        OnBackInvokedInput$createOnBackAnimationCallback$1 onBackInvokedInput$createOnBackAnimationCallback$1 = new OnBackInvokedInput$createOnBackAnimationCallback$1();
        onBackInvokedInput$createOnBackAnimationCallback$1.this$0 = onBackInvokedInput;
        VarHandle.storeStoreFence();
        onBackInvokedInput.onBackInvokedCallback = onBackInvokedInput$createOnBackAnimationCallback$1;
        VarHandle.storeStoreFence();
        ((NavigationEventDispatcher) this.eventDispatcher$delegate.getValue()).addInput(onBackInvokedInput);
    }
}
