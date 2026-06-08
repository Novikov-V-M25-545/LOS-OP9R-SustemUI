package androidx.activity;

import androidx.lifecycle.LifecycleRegistry;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ComponentActivity$$ExternalSyntheticLambda10 implements Runnable {
    public /* synthetic */ ComponentActivity f$0;
    public /* synthetic */ OnBackPressedDispatcher f$1;

    @Override // java.lang.Runnable
    public final void run() {
        ComponentActivity componentActivity = this.f$0;
        OnBackPressedDispatcher onBackPressedDispatcher = this.f$1;
        LifecycleRegistry lifecycleRegistry = componentActivity.lifecycleRegistry;
        ComponentActivity$$ExternalSyntheticLambda12 componentActivity$$ExternalSyntheticLambda12 = new ComponentActivity$$ExternalSyntheticLambda12();
        componentActivity$$ExternalSyntheticLambda12.f$0 = onBackPressedDispatcher;
        componentActivity$$ExternalSyntheticLambda12.f$1 = componentActivity;
        VarHandle.storeStoreFence();
        lifecycleRegistry.addObserver(componentActivity$$ExternalSyntheticLambda12);
    }
}
