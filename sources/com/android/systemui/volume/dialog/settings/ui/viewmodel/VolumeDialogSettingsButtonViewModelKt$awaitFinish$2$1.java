package com.android.systemui.volume.dialog.settings.ui.viewmodel;

import com.airbnb.lottie.LottieDrawable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class VolumeDialogSettingsButtonViewModelKt$awaitFinish$2$1 implements Function1 {
    public /* synthetic */ VolumeDialogSettingsButtonViewModelKt$awaitFinish$2$listener$1 $listener;
    public /* synthetic */ LottieDrawable $this_awaitFinish;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LottieDrawable lottieDrawable = this.$this_awaitFinish;
        lottieDrawable.animator.removeListener(this.$listener);
        return Unit.INSTANCE;
    }
}
