package com.android.systemui.media.remedia.data.repository;

import com.android.systemui.media.controls.shared.model.MediaData;
import com.android.systemui.media.remedia.data.model.MediaDataModel;
import java.util.function.Predicate;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MediaRepositoryImpl$removeFromSortedMediaLocked$1 implements Predicate {
    public /* synthetic */ MediaData $data;

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        return Intrinsics.areEqual(this.$data.instanceId, ((MediaDataModel) obj).instanceId);
    }
}
