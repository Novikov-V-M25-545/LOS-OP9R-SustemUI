package androidx.compose.runtime.saveable;

import androidx.collection.MutableScatterMap;
import androidx.compose.runtime.DisposableEffectResult;
import java.util.Map;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class SaveableStateHolderImpl$SaveableStateProvider$lambda$7$lambda$6$lambda$5$$inlined$onDispose$1 implements DisposableEffectResult {
    public /* synthetic */ Object $key$inlined;
    public /* synthetic */ SaveableStateRegistryWrapper $registry$inlined;
    public /* synthetic */ SaveableStateHolderImpl this$0;

    @Override // androidx.compose.runtime.DisposableEffectResult
    public final void dispose() {
        SaveableStateHolderImpl saveableStateHolderImpl = this.this$0;
        MutableScatterMap mutableScatterMap = saveableStateHolderImpl.registries;
        Object obj = this.$key$inlined;
        Object objRemove = mutableScatterMap.remove(obj);
        SaveableStateRegistryWrapper saveableStateRegistryWrapper = this.$registry$inlined;
        if (objRemove == saveableStateRegistryWrapper) {
            Map map = saveableStateHolderImpl.savedStates;
            Map mapPerformSave = saveableStateRegistryWrapper.performSave();
            if (mapPerformSave.isEmpty()) {
                map.remove(obj);
            } else {
                map.put(obj, mapPerformSave);
            }
        }
    }
}
