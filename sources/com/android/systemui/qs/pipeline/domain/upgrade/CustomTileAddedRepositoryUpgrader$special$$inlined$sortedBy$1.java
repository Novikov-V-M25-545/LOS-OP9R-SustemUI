package com.android.systemui.qs.pipeline.domain.upgrade;

import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt___ComparisonsJvmKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class CustomTileAddedRepositoryUpgrader$special$$inlined$sortedBy$1 implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        ((RemoveAlreadyRemovedTiles) obj).getClass();
        ((RemoveAlreadyRemovedTiles) obj2).getClass();
        return ComparisonsKt___ComparisonsJvmKt.compareValues(2, 2);
    }
}
