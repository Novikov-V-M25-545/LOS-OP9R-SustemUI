package androidx.lifecycle.internal;

import java.lang.invoke.VarHandle;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlinx.coroutines.flow.MutableStateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class SavedStateHandleImpl {
    public final Map regular;
    public final SavedStateHandleImpl$$ExternalSyntheticLambda0 savedStateProvider;
    public final Map providers = new LinkedHashMap();
    public final Map flows = new LinkedHashMap();
    public final Map mutableFlows = new LinkedHashMap();

    public SavedStateHandleImpl(Map map) {
        this.regular = new LinkedHashMap(map);
        SavedStateHandleImpl$$ExternalSyntheticLambda0 savedStateHandleImpl$$ExternalSyntheticLambda0 = new SavedStateHandleImpl$$ExternalSyntheticLambda0();
        savedStateHandleImpl$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.savedStateProvider = savedStateHandleImpl$$ExternalSyntheticLambda0;
    }

    public final void set(Object obj, String str) {
        this.regular.put(str, obj);
        MutableStateFlow mutableStateFlow = (MutableStateFlow) this.flows.get(str);
        if (mutableStateFlow != null) {
            mutableStateFlow.setValue(obj);
        }
        MutableStateFlow mutableStateFlow2 = (MutableStateFlow) this.mutableFlows.get(str);
        if (mutableStateFlow2 != null) {
            mutableStateFlow2.setValue(obj);
        }
    }
}
