package com.android.systemui.media.remedia.data.repository;

import com.android.systemui.media.remedia.data.model.MediaDataModel;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class MediaRepositoryImpl$checkPlaybackPosition$1$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ Long f$0;
    public /* synthetic */ MediaDataModel f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Long l = this.f$0;
        MediaDataModel mediaDataModel = (MediaDataModel) obj;
        return (l == null || l.longValue() > this.f$1.durationMs) ? mediaDataModel : MediaDataModel.copy$default(mediaDataModel, 0L, l.longValue(), false, 16744447);
    }
}
