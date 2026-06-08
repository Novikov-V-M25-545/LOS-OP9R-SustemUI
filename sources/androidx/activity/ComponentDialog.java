package androidx.activity;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import androidx.navigationevent.DirectNavigationEventInput;
import androidx.savedstate.SavedStateRegistry;
import androidx.savedstate.SavedStateRegistryController;
import androidx.savedstate.SavedStateRegistryController$Companion$$ExternalSyntheticLambda0;
import androidx.savedstate.SavedStateRegistryOwner;
import androidx.savedstate.internal.SavedStateRegistryImpl;
import androidx.savedstate.internal.SynchronizedObject;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public class ComponentDialog extends Dialog implements LifecycleOwner, OnBackPressedDispatcherOwner, SavedStateRegistryOwner {
    public LifecycleRegistry _lifecycleRegistry;
    public final Lazy onBackPressedDispatcher$delegate;
    public final Lazy onBackPressedInput$delegate;
    public final SavedStateRegistryController savedStateRegistryController;

    public ComponentDialog(int i, Context context) {
        super(context, i);
        SavedStateRegistryController$Companion$$ExternalSyntheticLambda0 savedStateRegistryController$Companion$$ExternalSyntheticLambda0 = new SavedStateRegistryController$Companion$$ExternalSyntheticLambda0();
        savedStateRegistryController$Companion$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        SavedStateRegistryImpl savedStateRegistryImpl = new SavedStateRegistryImpl();
        savedStateRegistryImpl.owner = this;
        savedStateRegistryImpl.onAttach = savedStateRegistryController$Companion$$ExternalSyntheticLambda0;
        savedStateRegistryImpl.lock = new SynchronizedObject();
        savedStateRegistryImpl.keyToProviders = new LinkedHashMap();
        savedStateRegistryImpl.isAllowingSavingState = true;
        VarHandle.storeStoreFence();
        SavedStateRegistryController savedStateRegistryController = new SavedStateRegistryController();
        savedStateRegistryController.impl = savedStateRegistryImpl;
        SavedStateRegistry savedStateRegistry = new SavedStateRegistry();
        savedStateRegistry.impl = savedStateRegistryImpl;
        VarHandle.storeStoreFence();
        savedStateRegistryController.savedStateRegistry = savedStateRegistry;
        VarHandle.storeStoreFence();
        this.savedStateRegistryController = savedStateRegistryController;
        ComponentDialog$$ExternalSyntheticLambda0 componentDialog$$ExternalSyntheticLambda0 = new ComponentDialog$$ExternalSyntheticLambda0(0);
        componentDialog$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.onBackPressedInput$delegate = LazyKt__LazyJVMKt.lazy(componentDialog$$ExternalSyntheticLambda0);
        ComponentDialog$$ExternalSyntheticLambda0 componentDialog$$ExternalSyntheticLambda02 = new ComponentDialog$$ExternalSyntheticLambda0(1);
        componentDialog$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        this.onBackPressedDispatcher$delegate = LazyKt__LazyJVMKt.lazy(componentDialog$$ExternalSyntheticLambda02);
    }

    @Override // android.app.Dialog
    public void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        initializeViewTreeOwners();
        super.addContentView(view, layoutParams);
    }

    @Override // androidx.lifecycle.LifecycleOwner
    public final Lifecycle getLifecycle() {
        return getLifecycleRegistry();
    }

    public final LifecycleRegistry getLifecycleRegistry() {
        LifecycleRegistry lifecycleRegistry = this._lifecycleRegistry;
        if (lifecycleRegistry != null) {
            return lifecycleRegistry;
        }
        LifecycleRegistry lifecycleRegistry2 = new LifecycleRegistry(this, true);
        this._lifecycleRegistry = lifecycleRegistry2;
        return lifecycleRegistry2;
    }

    @Override // androidx.activity.OnBackPressedDispatcherOwner
    public final OnBackPressedDispatcher getOnBackPressedDispatcher() {
        return (OnBackPressedDispatcher) this.onBackPressedDispatcher$delegate.getValue();
    }

    @Override // androidx.savedstate.SavedStateRegistryOwner
    public final SavedStateRegistry getSavedStateRegistry() {
        return this.savedStateRegistryController.savedStateRegistry;
    }

    public final void initializeViewTreeOwners() {
        Window window = getWindow();
        window.getClass();
        window.getDecorView().setTag(R.id.view_tree_lifecycle_owner, this);
        Window window2 = getWindow();
        window2.getClass();
        window2.getDecorView().setTag(R.id.view_tree_on_back_pressed_dispatcher_owner, this);
        Window window3 = getWindow();
        window3.getClass();
        window3.getDecorView().setTag(R.id.view_tree_saved_state_registry_owner, this);
        Window window4 = getWindow();
        window4.getClass();
        window4.getDecorView().setTag(R.id.view_tree_navigation_event_dispatcher_owner, this);
    }

    @Override // android.app.Dialog
    public final void onBackPressed() {
        ((DirectNavigationEventInput) this.onBackPressedInput$delegate.getValue()).dispatchOnBackCompleted();
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getOnBackPressedDispatcher().setOnBackInvokedDispatcher(getOnBackInvokedDispatcher());
        this.savedStateRegistryController.performRestore(bundle);
        getLifecycleRegistry().handleLifecycleEvent(Lifecycle.Event.ON_CREATE);
    }

    @Override // android.app.Dialog
    public final Bundle onSaveInstanceState() {
        Bundle bundleOnSaveInstanceState = super.onSaveInstanceState();
        this.savedStateRegistryController.performSave(bundleOnSaveInstanceState);
        return bundleOnSaveInstanceState;
    }

    @Override // android.app.Dialog
    public void onStart() {
        super.onStart();
        getLifecycleRegistry().handleLifecycleEvent(Lifecycle.Event.ON_RESUME);
    }

    @Override // android.app.Dialog
    public void onStop() {
        getLifecycleRegistry().handleLifecycleEvent(Lifecycle.Event.ON_DESTROY);
        this._lifecycleRegistry = null;
        super.onStop();
    }

    @Override // android.app.Dialog
    public void setContentView(int i) {
        initializeViewTreeOwners();
        super.setContentView(i);
    }

    @Override // android.app.Dialog
    public void setContentView(View view) {
        initializeViewTreeOwners();
        super.setContentView(view);
    }

    @Override // android.app.Dialog
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        initializeViewTreeOwners();
        super.setContentView(view, layoutParams);
    }
}
