package com.android.systemui.qs.pipeline.data.repository;

import android.content.res.Resources;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DefaultTilesQSHostRepository {
    public final HsuTilesRepository hsuTilesRepository;
    public final Resources resources;

    public DefaultTilesQSHostRepository(Resources resources, HsuTilesRepository hsuTilesRepository) {
        this.resources = resources;
        this.hsuTilesRepository = hsuTilesRepository;
    }
}
