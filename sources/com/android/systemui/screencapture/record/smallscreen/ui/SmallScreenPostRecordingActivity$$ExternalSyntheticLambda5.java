package com.android.systemui.screencapture.record.smallscreen.ui;

import com.android.systemui.screencapture.record.smallscreen.ui.viewmodel.PostRecordingViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class SmallScreenPostRecordingActivity$$ExternalSyntheticLambda5 implements Function0 {
    public /* synthetic */ CoroutineScope f$0;
    public /* synthetic */ SmallScreenPostRecordingActivity f$1;
    public /* synthetic */ PostRecordingViewModel f$2;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        CoroutineScope coroutineScope = this.f$0;
        SmallScreenPostRecordingActivity smallScreenPostRecordingActivity = this.f$1;
        PostRecordingViewModel postRecordingViewModel = this.f$2;
        int i = SmallScreenPostRecordingActivity.$r8$clinit;
        BuildersKt.launch$default(coroutineScope, null, null, new SmallScreenPostRecordingActivity$Content$2$1$2$3$1$1(smallScreenPostRecordingActivity, postRecordingViewModel, null), 3);
        return Unit.INSTANCE;
    }
}
