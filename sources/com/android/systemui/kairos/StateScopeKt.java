package com.android.systemui.kairos;

import com.android.systemui.kairos.util.NameData;
import kotlin.InitializedLazyImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class StateScopeKt {
    public static final State holdState(StateScope stateScope, NameData nameData, Events events, Object obj) {
        return stateScope.holdStateDeferred(events, new DeferredValue(new InitializedLazyImpl(obj)), nameData);
    }
}
