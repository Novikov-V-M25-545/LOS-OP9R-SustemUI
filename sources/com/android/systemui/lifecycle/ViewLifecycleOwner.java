package com.android.systemui.lifecycle;

import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ViewLifecycleOwner implements LifecycleOwner {
    public final LifecycleRegistry registry;
    public final View view;
    public final ViewLifecycleOwner$windowFocusListener$1 windowFocusListener;
    public final ViewLifecycleOwner$windowVisibleListener$1 windowVisibleListener;

    public ViewLifecycleOwner(View view) {
        this.view = view;
        ViewLifecycleOwner$windowVisibleListener$1 viewLifecycleOwner$windowVisibleListener$1 = new ViewLifecycleOwner$windowVisibleListener$1();
        viewLifecycleOwner$windowVisibleListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.windowVisibleListener = viewLifecycleOwner$windowVisibleListener$1;
        ViewLifecycleOwner$windowFocusListener$1 viewLifecycleOwner$windowFocusListener$1 = new ViewLifecycleOwner$windowFocusListener$1();
        viewLifecycleOwner$windowFocusListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.windowFocusListener = viewLifecycleOwner$windowFocusListener$1;
        this.registry = new LifecycleRegistry(this, true);
    }

    @Override // androidx.lifecycle.LifecycleOwner
    public final Lifecycle getLifecycle() {
        return this.registry;
    }

    public final void onCreate() {
        this.registry.setCurrentState(Lifecycle.State.CREATED);
        this.view.getViewTreeObserver().addOnWindowVisibilityChangeListener(this.windowVisibleListener);
        this.view.getViewTreeObserver().addOnWindowFocusChangeListener(this.windowFocusListener);
        updateState$2();
    }

    public final void onDestroy() {
        this.view.getViewTreeObserver().removeOnWindowVisibilityChangeListener(this.windowVisibleListener);
        this.view.getViewTreeObserver().removeOnWindowFocusChangeListener(this.windowFocusListener);
        this.registry.setCurrentState(Lifecycle.State.DESTROYED);
    }

    public final void updateState$2() {
        this.registry.setCurrentState(this.view.getWindowVisibility() != 0 ? Lifecycle.State.CREATED : !this.view.hasWindowFocus() ? Lifecycle.State.STARTED : Lifecycle.State.RESUMED);
    }
}
