package com.android.mechanics.spec;

import java.util.List;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class SegmentSemanticValues {
    public final SemanticKey key;
    public final List values;

    public SegmentSemanticValues(SemanticKey semanticKey, List list) {
        this.key = semanticKey;
        this.values = list;
    }

    public final String toString() {
        return "Semantics(" + this.key + "): [" + this.values + "]";
    }
}
