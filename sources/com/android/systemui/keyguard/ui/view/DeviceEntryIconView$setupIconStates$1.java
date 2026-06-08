package com.android.systemui.keyguard.ui.view;

import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.LottieListener;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DeviceEntryIconView$setupIconStates$1 implements LottieListener {
    public /* synthetic */ DeviceEntryIconView this$0;

    @Override // com.airbnb.lottie.LottieListener
    public final void onResult(Object obj) {
        this.this$0.aodFpDrawable.setComposition((LottieComposition) obj);
    }
}
