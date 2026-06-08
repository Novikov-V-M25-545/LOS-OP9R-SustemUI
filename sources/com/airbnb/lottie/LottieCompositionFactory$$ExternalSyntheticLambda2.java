package com.airbnb.lottie;

import com.airbnb.lottie.utils.Utils;
import java.io.InputStream;
import java.util.zip.ZipInputStream;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class LottieCompositionFactory$$ExternalSyntheticLambda2 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                Utils.closeQuietly((InputStream) obj);
                break;
            default:
                Utils.closeQuietly((ZipInputStream) obj);
                break;
        }
    }
}
