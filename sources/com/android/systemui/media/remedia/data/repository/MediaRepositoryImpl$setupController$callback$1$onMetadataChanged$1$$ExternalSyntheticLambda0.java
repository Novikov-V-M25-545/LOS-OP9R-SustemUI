package com.android.systemui.media.remedia.data.repository;

import android.media.session.MediaController;
import android.media.session.PlaybackState;
import com.android.systemui.media.remedia.data.model.MediaDataModel;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class MediaRepositoryImpl$setupController$callback$1$onMetadataChanged$1$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ MediaController f$0;
    public /* synthetic */ long f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        MediaController mediaController = this.f$0;
        long j = this.f$1;
        MediaDataModel mediaDataModel = (MediaDataModel) obj;
        PlaybackState playbackState = mediaController.getPlaybackState();
        return MediaDataModel.copy$default(mediaDataModel, j, 0L, (playbackState == null || playbackState.getState() != 0) && j > 0, 16695295);
    }
}
