package androidx.core.content.res;

import android.graphics.Typeface;
import androidx.core.content.res.ResourcesCompat;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ResourcesCompat$FontCallback$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ ResourcesCompat.FontCallback f$0;
    public /* synthetic */ Typeface f$1;

    @Override // java.lang.Runnable
    public final void run() {
        this.f$0.onFontRetrieved(this.f$1);
    }
}
