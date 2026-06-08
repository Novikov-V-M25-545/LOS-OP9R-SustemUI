package com.android.systemui.screencapture.data.repository;

import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.sync.MutexImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ComponentContext {
    public MutexImpl mutex;
    public StateFlowImpl state;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ComponentContext)) {
            return false;
        }
        ComponentContext componentContext = (ComponentContext) obj;
        return this.mutex.equals(componentContext.mutex) && this.state.equals(componentContext.state);
    }

    public final int hashCode() {
        return this.state.hashCode() + (this.mutex.hashCode() * 31);
    }

    public final String toString() {
        return "ComponentContext(mutex=" + this.mutex + ", state=" + this.state + ")";
    }
}
