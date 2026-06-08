package com.android.systemui.screencapture.sharescreen.largescreen.ui.compose;

import com.android.systemui.screencapture.sharescreen.largescreen.ui.viewmodel.AudioSwitchViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ShareContentSelectorKt$$ExternalSyntheticLambda3 implements Function1 {
    public /* synthetic */ AudioSwitchViewModel f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        AudioSwitchViewModel audioSwitchViewModel = this.f$0;
        ((Boolean) obj).getClass();
        audioSwitchViewModel.audioSwitchChecked$delegate.setValue(Boolean.valueOf(!((Boolean) audioSwitchViewModel.audioSwitchChecked$delegate.getValue()).booleanValue()));
        return Unit.INSTANCE;
    }
}
