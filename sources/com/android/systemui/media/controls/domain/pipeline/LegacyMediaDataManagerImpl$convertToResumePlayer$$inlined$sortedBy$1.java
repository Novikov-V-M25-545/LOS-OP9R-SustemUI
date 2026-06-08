package com.android.systemui.media.controls.domain.pipeline;

import com.android.systemui.media.controls.shared.model.MediaData;
import java.util.Comparator;
import kotlin.Pair;
import kotlin.comparisons.ComparisonsKt___ComparisonsJvmKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class LegacyMediaDataManagerImpl$convertToResumePlayer$$inlined$sortedBy$1 implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        Pair pair = (Pair) obj;
        Long lValueOf = Long.valueOf(((MediaData) pair.component2()).lastActive);
        Pair pair2 = (Pair) obj2;
        return ComparisonsKt___ComparisonsJvmKt.compareValues(lValueOf, Long.valueOf(((MediaData) pair2.component2()).lastActive));
    }
}
