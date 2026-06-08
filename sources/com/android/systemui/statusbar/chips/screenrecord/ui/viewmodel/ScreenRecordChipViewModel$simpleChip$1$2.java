package com.android.systemui.statusbar.chips.screenrecord.ui.viewmodel;

import android.content.Context;
import com.android.systemui.statusbar.chips.screenrecord.domain.model.ScreenRecordChipModel;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ScreenRecordChipViewModel$simpleChip$1$2 implements Function1 {
    public /* synthetic */ ScreenRecordChipModel $state;
    public /* synthetic */ ScreenRecordChipViewModel this$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ScreenRecordChipViewModel.access$createDelegate(this.this$0, (Context) obj, ((ScreenRecordChipModel.Recording) this.$state).recordedTask);
    }
}
