package com.android.systemui.media.remedia.data.repository;

import com.android.systemui.media.controls.data.model.MediaSortKeyModel;
import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt___ComparisonsJvmKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MediaPipelineRepository$special$$inlined$thenByDescending$1 implements Comparator {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object $this_thenByDescending;

    public /* synthetic */ MediaPipelineRepository$special$$inlined$thenByDescending$1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                int iCompare = ((MediaPipelineRepository$special$$inlined$compareByDescending$1) this.$this_thenByDescending).compare(obj, obj2);
                if (iCompare != 0) {
                    return iCompare;
                }
                MediaSortKeyModel mediaSortKeyModel = (MediaSortKeyModel) obj2;
                Boolean bool = mediaSortKeyModel.isPlaying;
                Boolean bool2 = Boolean.TRUE;
                boolean z = false;
                Boolean boolValueOf = Boolean.valueOf(Intrinsics.areEqual(bool, bool2) && mediaSortKeyModel.playbackLocation == 1);
                MediaSortKeyModel mediaSortKeyModel2 = (MediaSortKeyModel) obj;
                if (Intrinsics.areEqual(mediaSortKeyModel2.isPlaying, bool2) && mediaSortKeyModel2.playbackLocation == 1) {
                    z = true;
                }
                return ComparisonsKt___ComparisonsJvmKt.compareValues(boolValueOf, Boolean.valueOf(z));
            case 1:
                int iCompare2 = ((MediaPipelineRepository$special$$inlined$thenByDescending$1) this.$this_thenByDescending).compare(obj, obj2);
                return iCompare2 != 0 ? iCompare2 : ComparisonsKt___ComparisonsJvmKt.compareValues(Boolean.valueOf(((MediaSortKeyModel) obj2).active), Boolean.valueOf(((MediaSortKeyModel) obj).active));
            case 2:
                int iCompare3 = ((MediaPipelineRepository$special$$inlined$thenByDescending$1) this.$this_thenByDescending).compare(obj, obj2);
                return iCompare3 != 0 ? iCompare3 : ComparisonsKt___ComparisonsJvmKt.compareValues(Boolean.valueOf(!((MediaSortKeyModel) obj2).isResume), Boolean.valueOf(!((MediaSortKeyModel) obj).isResume));
            case 3:
                int iCompare4 = ((MediaPipelineRepository$special$$inlined$thenByDescending$1) this.$this_thenByDescending).compare(obj, obj2);
                if (iCompare4 != 0) {
                    return iCompare4;
                }
                return ComparisonsKt___ComparisonsJvmKt.compareValues(Boolean.valueOf(((MediaSortKeyModel) obj2).playbackLocation != 2), Boolean.valueOf(((MediaSortKeyModel) obj).playbackLocation != 2));
            case 4:
                int iCompare5 = ((MediaPipelineRepository$special$$inlined$thenByDescending$1) this.$this_thenByDescending).compare(obj, obj2);
                return iCompare5 != 0 ? iCompare5 : ComparisonsKt___ComparisonsJvmKt.compareValues(Long.valueOf(((MediaSortKeyModel) obj2).lastActive), Long.valueOf(((MediaSortKeyModel) obj).lastActive));
            case 5:
                int iCompare6 = ((MediaPipelineRepository$special$$inlined$thenByDescending$1) this.$this_thenByDescending).compare(obj, obj2);
                return iCompare6 != 0 ? iCompare6 : ComparisonsKt___ComparisonsJvmKt.compareValues(Long.valueOf(((MediaSortKeyModel) obj2).updateTime), Long.valueOf(((MediaSortKeyModel) obj).updateTime));
            default:
                int iCompare7 = ((MediaPipelineRepository$special$$inlined$thenByDescending$1) this.$this_thenByDescending).compare(obj, obj2);
                return iCompare7 != 0 ? iCompare7 : ComparisonsKt___ComparisonsJvmKt.compareValues(((MediaSortKeyModel) obj2).notificationKey, ((MediaSortKeyModel) obj).notificationKey);
        }
    }
}
