package com.android.mechanics.spec.builder;

import com.android.mechanics.spec.SemanticKey;
import com.android.mechanics.spec.builder.SemanticValueHolder;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class SegmentSemanticValuesBuilder {
    public SemanticKey key;
    public SemanticValueHolder.Unspecified unspecified;
    public List values;

    public final void set(int i, Object obj) {
        if (i < ((ArrayList) this.values).size()) {
            this.values.set(i, new SemanticValueHolder.Specified(obj));
            return;
        }
        int size = i - ((ArrayList) this.values).size();
        for (int i2 = 0; i2 < size; i2++) {
            this.values.add(this.unspecified);
        }
        this.values.add(new SemanticValueHolder.Specified(obj));
    }
}
