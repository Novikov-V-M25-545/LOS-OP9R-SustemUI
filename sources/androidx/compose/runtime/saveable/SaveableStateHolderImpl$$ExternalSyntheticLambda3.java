package androidx.compose.runtime.saveable;

import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class SaveableStateHolderImpl$$ExternalSyntheticLambda3 implements Function1 {
    public /* synthetic */ SaveableStateHolderImpl f$0;
    public /* synthetic */ Object f$1;
    public /* synthetic */ SaveableStateRegistryWrapper f$2;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        SaveableStateHolderImpl saveableStateHolderImpl = this.f$0;
        Object obj2 = this.f$1;
        SaveableStateRegistryWrapper saveableStateRegistryWrapper = this.f$2;
        if (saveableStateHolderImpl.registries.contains(obj2)) {
            throw new IllegalArgumentException(("Key " + obj2 + " was used multiple times ").toString());
        }
        saveableStateHolderImpl.savedStates.remove(obj2);
        saveableStateHolderImpl.registries.set(obj2, saveableStateRegistryWrapper);
        SaveableStateHolderImpl$SaveableStateProvider$lambda$7$lambda$6$lambda$5$$inlined$onDispose$1 saveableStateHolderImpl$SaveableStateProvider$lambda$7$lambda$6$lambda$5$$inlined$onDispose$1 = new SaveableStateHolderImpl$SaveableStateProvider$lambda$7$lambda$6$lambda$5$$inlined$onDispose$1();
        saveableStateHolderImpl$SaveableStateProvider$lambda$7$lambda$6$lambda$5$$inlined$onDispose$1.this$0 = saveableStateHolderImpl;
        saveableStateHolderImpl$SaveableStateProvider$lambda$7$lambda$6$lambda$5$$inlined$onDispose$1.$key$inlined = obj2;
        saveableStateHolderImpl$SaveableStateProvider$lambda$7$lambda$6$lambda$5$$inlined$onDispose$1.$registry$inlined = saveableStateRegistryWrapper;
        VarHandle.storeStoreFence();
        return saveableStateHolderImpl$SaveableStateProvider$lambda$7$lambda$6$lambda$5$$inlined$onDispose$1;
    }
}
