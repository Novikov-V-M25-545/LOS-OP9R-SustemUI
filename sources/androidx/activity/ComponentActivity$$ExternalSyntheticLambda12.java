package androidx.activity;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ComponentActivity$$ExternalSyntheticLambda12 implements LifecycleEventObserver {
    public /* synthetic */ OnBackPressedDispatcher f$0;
    public /* synthetic */ ComponentActivity f$1;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        OnBackPressedDispatcher onBackPressedDispatcher = this.f$0;
        ComponentActivity componentActivity = this.f$1;
        if (event == Lifecycle.Event.ON_CREATE) {
            onBackPressedDispatcher.setOnBackInvokedDispatcher(componentActivity.getOnBackInvokedDispatcher());
        }
    }
}
