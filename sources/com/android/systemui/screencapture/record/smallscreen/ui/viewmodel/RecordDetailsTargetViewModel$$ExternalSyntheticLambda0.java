package com.android.systemui.screencapture.record.smallscreen.ui.viewmodel;

import com.android.systemui.screencapture.record.smallscreen.ui.viewmodel.RecordDetailsTargetItemViewModel;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class RecordDetailsTargetViewModel$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ RecordDetailsTargetViewModel f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        RecordDetailsTargetViewModel recordDetailsTargetViewModel = this.f$0;
        List list = (List) recordDetailsTargetViewModel.items$delegate.getValue();
        return Boolean.valueOf((list != null ? (RecordDetailsTargetItemViewModel) CollectionsKt.getOrNull(((Number) recordDetailsTargetViewModel.selectedIndex$delegate.getValue()).intValue(), list) : null) instanceof RecordDetailsTargetItemViewModel.SingleApp);
    }
}
