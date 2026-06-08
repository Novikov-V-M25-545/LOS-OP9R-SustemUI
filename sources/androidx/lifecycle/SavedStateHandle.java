package androidx.lifecycle;

import android.os.Bundle;
import androidx.lifecycle.internal.SavedStateHandleImpl;
import java.util.LinkedHashMap;
import kotlin.collections.MapsKt;
import kotlin.collections.builders.MapBuilder;
import kotlinx.coroutines.flow.MutableStateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class SavedStateHandle {
    public SavedStateHandleImpl impl;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public abstract class Companion {
        public static SavedStateHandle createHandle(Bundle bundle, Bundle bundle2) {
            if (bundle == null) {
                bundle = bundle2;
            }
            if (bundle == null) {
                SavedStateHandle savedStateHandle = new SavedStateHandle();
                new LinkedHashMap();
                savedStateHandle.impl = new SavedStateHandleImpl(MapsKt.emptyMap());
                return savedStateHandle;
            }
            ClassLoader classLoader = SavedStateHandle.class.getClassLoader();
            classLoader.getClass();
            bundle.setClassLoader(classLoader);
            MapBuilder mapBuilder = new MapBuilder(bundle.size());
            for (String str : bundle.keySet()) {
                str.getClass();
                mapBuilder.put(str, bundle.get(str));
            }
            MapBuilder mapBuilderBuild = mapBuilder.build();
            SavedStateHandle savedStateHandle2 = new SavedStateHandle();
            new LinkedHashMap();
            savedStateHandle2.impl = new SavedStateHandleImpl(mapBuilderBuild);
            return savedStateHandle2;
        }
    }

    public final Object get() {
        Object value;
        SavedStateHandleImpl savedStateHandleImpl = this.impl;
        savedStateHandleImpl.getClass();
        try {
            MutableStateFlow mutableStateFlow = (MutableStateFlow) savedStateHandleImpl.mutableFlows.get("tutorial_scope");
            if (mutableStateFlow != null && (value = mutableStateFlow.getValue()) != null) {
                return value;
            }
            return savedStateHandleImpl.regular.get("tutorial_scope");
        } catch (ClassCastException unused) {
            savedStateHandleImpl.regular.remove("tutorial_scope");
            savedStateHandleImpl.flows.remove("tutorial_scope");
            savedStateHandleImpl.mutableFlows.remove("tutorial_scope");
            return null;
        }
    }
}
