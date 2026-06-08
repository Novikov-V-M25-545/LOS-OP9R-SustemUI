package androidx.compose.ui.contentcapture;

import android.util.LongSparseArray;
import androidx.compose.ui.contentcapture.AndroidContentCaptureManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class AndroidContentCaptureManager$ViewTranslationHelperMethods$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ AndroidContentCaptureManager f$0;
    public /* synthetic */ LongSparseArray f$1;

    @Override // java.lang.Runnable
    public final void run() {
        AndroidContentCaptureManager.ViewTranslationHelperMethods.doTranslation(this.f$0, this.f$1);
    }
}
