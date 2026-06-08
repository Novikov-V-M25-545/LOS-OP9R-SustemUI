package com.android.systemui.screencapture.record.smallscreen.ui;

import com.android.systemui.screencapture.record.smallscreen.ui.viewmodel.PostRecordingViewModel;
import com.android.wm.shell.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class SmallScreenPostRecordingActivity$$ExternalSyntheticLambda4 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ PostRecordingViewModel f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        PostRecordingViewModel postRecordingViewModel = this.f$0;
        switch (i) {
            case 0:
                int i2 = SmallScreenPostRecordingActivity.$r8$clinit;
                postRecordingViewModel.startVideoActivity("android.intent.action.EDIT", postRecordingViewModel.context.getString(R.string.screen_record_edit));
                break;
            case 1:
                int i3 = SmallScreenPostRecordingActivity.$r8$clinit;
                postRecordingViewModel.startVideoActivity("android.intent.action.SEND", postRecordingViewModel.context.getString(R.string.screenrecord_share_label));
                break;
            default:
                int i4 = SmallScreenPostRecordingActivity.$r8$clinit;
                postRecordingViewModel.startVideoActivity("android.intent.action.SEND", postRecordingViewModel.context.getString(R.string.screenrecord_share_label));
                break;
        }
        return unit;
    }
}
