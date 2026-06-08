package com.android.mechanics.spec;

import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class SemanticValueKt {
    public static final SemanticValue with(SemanticKey semanticKey, Object obj) {
        SemanticValue semanticValue = new SemanticValue();
        semanticValue.key = semanticKey;
        semanticValue.value = obj;
        VarHandle.storeStoreFence();
        return semanticValue;
    }
}
