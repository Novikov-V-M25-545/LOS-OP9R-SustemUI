package com.android.systemui.qs.pipeline.shared;

import com.android.systemui.qs.pipeline.shared.TileSpec;
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class TileSpecKt {
    public static final String getMetricSpec(TileSpec tileSpec) {
        if (tileSpec instanceof TileSpec.Invalid) {
            return "";
        }
        if (tileSpec instanceof TileSpec.PlatformTileSpec) {
            return ((TileSpec.PlatformTileSpec) tileSpec).spec;
        }
        if (tileSpec instanceof TileSpec.CustomTileSpec) {
            return ((TileSpec.CustomTileSpec) tileSpec).componentName.getPackageName();
        }
        throw new NoWhenBranchMatchedException();
    }
}
