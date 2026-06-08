package androidx.savedstate;

import androidx.lifecycle.Lifecycle;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class SavedStateRegistryController$Companion$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ SavedStateRegistryOwner f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        SavedStateRegistryOwner savedStateRegistryOwner = this.f$0;
        Lifecycle lifecycle = savedStateRegistryOwner.getLifecycle();
        Recreator recreator = new Recreator();
        recreator.owner = savedStateRegistryOwner;
        VarHandle.storeStoreFence();
        lifecycle.addObserver(recreator);
        return Unit.INSTANCE;
    }
}
