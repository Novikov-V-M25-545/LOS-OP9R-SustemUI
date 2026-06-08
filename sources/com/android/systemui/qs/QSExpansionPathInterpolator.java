package com.android.systemui.qs;

import com.android.systemui.qs.PathInterpolatorBuilder;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class QSExpansionPathInterpolator {
    public PathInterpolatorBuilder pathInterpolatorBuilder;

    public final PathInterpolatorBuilder.PathInterpolator getYInterpolator() {
        PathInterpolatorBuilder pathInterpolatorBuilder = this.pathInterpolatorBuilder;
        pathInterpolatorBuilder.getClass();
        return new PathInterpolatorBuilder.PathInterpolator(pathInterpolatorBuilder.mDist, pathInterpolatorBuilder.mY);
    }
}
