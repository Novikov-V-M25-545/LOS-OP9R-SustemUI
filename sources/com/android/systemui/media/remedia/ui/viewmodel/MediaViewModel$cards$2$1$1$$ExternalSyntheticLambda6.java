package com.android.systemui.media.remedia.ui.viewmodel;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class MediaViewModel$cards$2$1$1$$ExternalSyntheticLambda6 implements Function1 {
    public /* synthetic */ MediaViewModel f$0;
    public /* synthetic */ int f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        MediaViewModel mediaViewModel = this.f$0;
        int i = this.f$1;
        float fFloatValue = ((Float) obj).floatValue();
        if (mediaViewModel.selectedCardIndex$delegate.getIntValue() != i) {
            throw new IllegalStateException("Can't seek on a card that's not the selected card!");
        }
        mediaViewModel.isScrubbing$delegate.setValue(Boolean.TRUE);
        mediaViewModel.seekProgress$delegate.setFloatValue(fFloatValue);
        return Unit.INSTANCE;
    }
}
