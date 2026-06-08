package com.android.systemui.screencapture.record.smallscreen.ui.compose;

import com.android.systemui.screencapture.common.domain.model.ScreenCaptureRecentTask;
import com.android.systemui.screencapture.record.smallscreen.ui.viewmodel.RecordDetailsAppSelectorViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class RecordDetailsAppSelectorKt$$ExternalSyntheticLambda3 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ ScreenCaptureRecentTask f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                RecordDetailsAppSelectorViewModel recordDetailsAppSelectorViewModel = (RecordDetailsAppSelectorViewModel) this.f$0;
                return recordDetailsAppSelectorViewModel.recentTaskViewModelFactory.create(this.f$1);
            default:
                ScreenCaptureRecentTask screenCaptureRecentTask = this.f$1;
                Function1 function1 = (Function1) this.f$0;
                if (screenCaptureRecentTask != null) {
                    function1.invoke(screenCaptureRecentTask);
                }
                return Unit.INSTANCE;
        }
    }
}
