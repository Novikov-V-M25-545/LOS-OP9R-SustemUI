package com.android.settingslib.widget;

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import com.airbnb.lottie.value.SimpleLottieValueCallback;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class LottieColorUtils$$ExternalSyntheticLambda0 implements SimpleLottieValueCallback {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ int f$0;

    @Override // com.airbnb.lottie.value.SimpleLottieValueCallback
    public final Object getValue() {
        int i = this.$r8$classId;
        int i2 = this.f$0;
        switch (i) {
        }
        return new PorterDuffColorFilter(i2, PorterDuff.Mode.SRC_ATOP);
    }
}
