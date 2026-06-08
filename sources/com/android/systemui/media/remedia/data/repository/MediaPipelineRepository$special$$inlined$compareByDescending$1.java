package com.android.systemui.media.remedia.data.repository;

import com.android.systemui.media.controls.data.model.MediaSortKeyModel;
import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt___ComparisonsJvmKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MediaPipelineRepository$special$$inlined$compareByDescending$1 implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        MediaSortKeyModel mediaSortKeyModel = (MediaSortKeyModel) obj2;
        Boolean bool = mediaSortKeyModel.isPlaying;
        Boolean bool2 = Boolean.TRUE;
        boolean z = false;
        Boolean boolValueOf = Boolean.valueOf(Intrinsics.areEqual(bool, bool2) && mediaSortKeyModel.playbackLocation == 0);
        MediaSortKeyModel mediaSortKeyModel2 = (MediaSortKeyModel) obj;
        if (Intrinsics.areEqual(mediaSortKeyModel2.isPlaying, bool2) && mediaSortKeyModel2.playbackLocation == 0) {
            z = true;
        }
        return ComparisonsKt___ComparisonsJvmKt.compareValues(boolValueOf, Boolean.valueOf(z));
    }
}
