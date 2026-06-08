package androidx.compose.runtime.saveable;

import androidx.collection.MutableScatterMap;
import androidx.compose.runtime.StaticProvidableCompositionLocal;
import java.lang.invoke.VarHandle;
import java.util.Map;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class SaveableStateRegistryKt {
    public static final StaticProvidableCompositionLocal LocalSaveableStateRegistry = new StaticProvidableCompositionLocal(new SaveableStateRegistryKt$$ExternalSyntheticLambda0());

    public static final SaveableStateRegistryImpl SaveableStateRegistry(Map map, Function1 function1) {
        MutableScatterMap mutableScatterMap;
        SaveableStateRegistryImpl saveableStateRegistryImpl = new SaveableStateRegistryImpl();
        saveableStateRegistryImpl.canBeSaved = function1;
        if (map == null || map.isEmpty()) {
            mutableScatterMap = null;
        } else {
            mutableScatterMap = new MutableScatterMap(map.size());
            for (Map.Entry entry : map.entrySet()) {
                mutableScatterMap.set(entry.getKey(), entry.getValue());
            }
        }
        saveableStateRegistryImpl.restored = mutableScatterMap;
        VarHandle.storeStoreFence();
        return saveableStateRegistryImpl;
    }
}
