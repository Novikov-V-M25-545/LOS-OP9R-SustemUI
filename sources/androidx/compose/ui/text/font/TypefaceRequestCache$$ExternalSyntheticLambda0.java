package androidx.compose.ui.text.font;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class TypefaceRequestCache$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ TypefaceRequestCache f$0;
    public /* synthetic */ TypefaceRequest f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        TypefaceRequestCache typefaceRequestCache = this.f$0;
        TypefaceRequest typefaceRequest = this.f$1;
        TypefaceResult typefaceResult = (TypefaceResult) obj;
        synchronized (typefaceRequestCache.lock) {
            try {
                if (typefaceResult.getCacheable()) {
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return Unit.INSTANCE;
    }
}
