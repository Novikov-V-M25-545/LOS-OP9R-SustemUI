package com.android.settingslib.widget;

import android.util.Log;
import com.airbnb.lottie.LottieListener;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class IllustrationPreference$$ExternalSyntheticLambda0 implements LottieListener {
    public /* synthetic */ int f$0;

    @Override // com.airbnb.lottie.LottieListener
    public final void onResult(Object obj) {
        Log.w("IllustrationPreference", "Invalid illustration resource id: " + this.f$0, (Throwable) obj);
    }
}
