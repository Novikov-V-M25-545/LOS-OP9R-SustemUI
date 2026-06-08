package com.android.systemui.qs.shared.ui;

import com.android.systemui.qs.pipeline.shared.TileSpec;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class TileIdentity {
    public TileSpec spec;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof TileIdentity) && Intrinsics.areEqual(this.spec, ((TileIdentity) obj).spec);
    }

    public final int hashCode() {
        return this.spec.hashCode();
    }

    public final String toString() {
        return "TileIdentity(spec=" + this.spec + ")";
    }
}
