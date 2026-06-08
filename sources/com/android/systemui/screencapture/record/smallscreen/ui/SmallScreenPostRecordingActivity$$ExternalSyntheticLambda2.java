package com.android.systemui.screencapture.record.smallscreen.ui;

import android.net.Uri;
import com.android.systemui.screencapture.record.smallscreen.ui.viewmodel.PostRecordingViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class SmallScreenPostRecordingActivity$$ExternalSyntheticLambda2 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ SmallScreenPostRecordingActivity f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        SmallScreenPostRecordingActivity smallScreenPostRecordingActivity = this.f$0;
        switch (i) {
            case 0:
                PostRecordingViewModel.Factory factory = smallScreenPostRecordingActivity.viewModelFactory;
                Uri data = smallScreenPostRecordingActivity.getIntent().getData();
                if (data != null) {
                    return factory.create(data);
                }
                throw new IllegalStateException("Data URI is missing");
            default:
                int i2 = SmallScreenPostRecordingActivity.$r8$clinit;
                smallScreenPostRecordingActivity.finish();
                return Unit.INSTANCE;
        }
    }
}
