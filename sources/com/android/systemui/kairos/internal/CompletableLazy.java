package com.android.systemui.kairos.internal;

import androidx.compose.foundation.gestures.ContentInViewNode$Request$$ExternalSyntheticOutline0;
import kotlin.Lazy;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class CompletableLazy implements Lazy {
    public Object _value = NoValue.INSTANCE;
    public final String name = null;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class NoValue {
        public static final NoValue INSTANCE = new NoValue();
    }

    public CompletableLazy(int i) {
    }

    @Override // kotlin.Lazy
    public final Object getValue() {
        Object obj = this._value;
        if (obj != NoValue.INSTANCE) {
            return obj;
        }
        throw new IllegalStateException(ContentInViewNode$Request$$ExternalSyntheticOutline0.m("CompletableLazy(", this.name, ") accessed before initialized").toString());
    }

    @Override // kotlin.Lazy
    public final boolean isInitialized() {
        return this._value != NoValue.INSTANCE;
    }

    public final void setValue(Object obj) {
        if (this._value != NoValue.INSTANCE) {
            throw new IllegalStateException("CompletableLazy value already set");
        }
        this._value = obj;
    }
}
