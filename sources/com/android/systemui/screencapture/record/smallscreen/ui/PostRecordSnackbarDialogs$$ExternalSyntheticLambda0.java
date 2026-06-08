package com.android.systemui.screencapture.record.smallscreen.ui;

import android.content.Intent;
import android.net.Uri;
import com.android.systemui.plugins.ActivityStarter;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class PostRecordSnackbarDialogs$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ PostRecordSnackbarDialogs f$0;
    public /* synthetic */ Uri f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        PostRecordSnackbarDialogs postRecordSnackbarDialogs = this.f$0;
        Uri uri = this.f$1;
        ActivityStarter activityStarter = postRecordSnackbarDialogs.activityStarter;
        int i = SmallScreenPostRecordingActivity.$r8$clinit;
        activityStarter.startActivity(new Intent(postRecordSnackbarDialogs.context, (Class<?>) SmallScreenPostRecordingActivity.class).setFlags(268435457).setDataAndType(uri, "video/mp4").putExtra("should_show_video_saved", false), true);
        return Unit.INSTANCE;
    }
}
