package com.airbnb.lottie;

import android.content.Context;
import java.lang.ref.WeakReference;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class LottieCompositionFactory$$ExternalSyntheticLambda8 implements Callable {
    public /* synthetic */ WeakReference f$0;
    public /* synthetic */ Context f$1;
    public /* synthetic */ int f$2;
    public /* synthetic */ String f$3;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        WeakReference weakReference = this.f$0;
        Context context = this.f$1;
        int i = this.f$2;
        String str = this.f$3;
        Context context2 = (Context) weakReference.get();
        if (context2 != null) {
            context = context2;
        }
        return LottieCompositionFactory.fromRawResSync(context, str, i);
    }
}
