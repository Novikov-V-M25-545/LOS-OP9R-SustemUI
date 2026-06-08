package com.android.systemui.compose;

import android.view.View;
import androidx.lifecycle.ViewTreeLifecycleOwner;
import androidx.savedstate.SavedStateRegistry;
import androidx.savedstate.SavedStateRegistryController;
import androidx.savedstate.SavedStateRegistryController$Companion$$ExternalSyntheticLambda0;
import androidx.savedstate.internal.SavedStateRegistryImpl;
import androidx.savedstate.internal.SynchronizedObject;
import com.android.systemui.lifecycle.ViewLifecycleOwner;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ComposeInitializer {
    public static final ComposeInitializer INSTANCE = new ComposeInitializer();

    public static void onAttachedToWindow$default(ComposeInitializer composeInitializer, View view) {
        if (ViewTreeLifecycleOwner.get(view) != null) {
            throw new IllegalStateException(("root " + view + " already has a LifecycleOwner").toString());
        }
        Object parent = view.getParent();
        if ((parent instanceof View) && ((View) parent).getId() != 16908290) {
            throw new IllegalStateException("ComposeInitializer.onAttachedToWindow(View) must be called on the content child.Outside of activities and dialogs, this is usually the top-most View of a window.");
        }
        ViewLifecycleOwner viewLifecycleOwner = new ViewLifecycleOwner(view);
        ComposeInitializer$onAttachedToWindow$savedStateRegistryOwner$1 composeInitializer$onAttachedToWindow$savedStateRegistryOwner$1 = new ComposeInitializer$onAttachedToWindow$savedStateRegistryOwner$1();
        composeInitializer$onAttachedToWindow$savedStateRegistryOwner$1.$lifecycleOwner = viewLifecycleOwner;
        SavedStateRegistryController$Companion$$ExternalSyntheticLambda0 savedStateRegistryController$Companion$$ExternalSyntheticLambda0 = new SavedStateRegistryController$Companion$$ExternalSyntheticLambda0();
        savedStateRegistryController$Companion$$ExternalSyntheticLambda0.f$0 = composeInitializer$onAttachedToWindow$savedStateRegistryOwner$1;
        VarHandle.storeStoreFence();
        SavedStateRegistryImpl savedStateRegistryImpl = new SavedStateRegistryImpl();
        savedStateRegistryImpl.owner = composeInitializer$onAttachedToWindow$savedStateRegistryOwner$1;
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
        savedStateRegistryController.performRestore(null);
        composeInitializer$onAttachedToWindow$savedStateRegistryOwner$1.savedStateRegistry = savedStateRegistry;
        VarHandle.storeStoreFence();
        viewLifecycleOwner.onCreate();
        view.setTag(R.id.view_tree_lifecycle_owner, viewLifecycleOwner);
        view.setTag(R.id.view_tree_saved_state_registry_owner, composeInitializer$onAttachedToWindow$savedStateRegistryOwner$1);
    }
}
