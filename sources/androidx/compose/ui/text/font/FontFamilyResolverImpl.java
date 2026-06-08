package androidx.compose.ui.text.font;

import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class FontFamilyResolverImpl {
    public FontFamilyResolverImpl$$ExternalSyntheticLambda0 createDefaultTypeface;
    public FontListFontFamilyTypefaceAdapter fontListFontFamilyTypefaceAdapter;
    public PlatformFontFamilyTypefaceAdapter platformFamilyTypefaceAdapter;
    public AndroidFontLoader platformFontLoader;
    public PlatformResolveInterceptor platformResolveInterceptor;
    public TypefaceRequestCache typefaceRequestCache;

    public final TypefaceResult resolve(TypefaceRequest typefaceRequest) {
        TypefaceRequestCache typefaceRequestCache = this.typefaceRequestCache;
        FontFamilyResolverImpl$$ExternalSyntheticLambda1 fontFamilyResolverImpl$$ExternalSyntheticLambda1 = new FontFamilyResolverImpl$$ExternalSyntheticLambda1();
        fontFamilyResolverImpl$$ExternalSyntheticLambda1.f$0 = this;
        fontFamilyResolverImpl$$ExternalSyntheticLambda1.f$1 = typefaceRequest;
        VarHandle.storeStoreFence();
        synchronized (typefaceRequestCache.lock) {
            TypefaceResult typefaceResult = (TypefaceResult) typefaceRequestCache.resultCache.get(typefaceRequest);
            if (typefaceResult != null) {
                if (typefaceResult.getCacheable()) {
                    return typefaceResult;
                }
            }
            try {
                TypefaceRequestCache$$ExternalSyntheticLambda0 typefaceRequestCache$$ExternalSyntheticLambda0 = new TypefaceRequestCache$$ExternalSyntheticLambda0();
                typefaceRequestCache$$ExternalSyntheticLambda0.f$0 = typefaceRequestCache;
                typefaceRequestCache$$ExternalSyntheticLambda0.f$1 = typefaceRequest;
                VarHandle.storeStoreFence();
                TypefaceResult typefaceResult2 = (TypefaceResult) fontFamilyResolverImpl$$ExternalSyntheticLambda1.invoke(typefaceRequestCache$$ExternalSyntheticLambda0);
                synchronized (typefaceRequestCache.lock) {
                    if (typefaceRequestCache.resultCache.get(typefaceRequest) == null && typefaceResult2.getCacheable()) {
                        typefaceRequestCache.resultCache.put(typefaceRequest, typefaceResult2);
                    }
                }
                return typefaceResult2;
            } catch (Exception e) {
                throw new IllegalStateException("Could not load font", e);
            }
        }
    }

    /* JADX INFO: renamed from: resolve-DPcqOEQ, reason: not valid java name */
    public final TypefaceResult m689resolveDPcqOEQ(FontFamily fontFamily, FontWeight fontWeight, int i, int i2) {
        PlatformResolveInterceptor platformResolveInterceptor = this.platformResolveInterceptor;
        platformResolveInterceptor.getClass();
        return resolve(new TypefaceRequest(fontFamily, platformResolveInterceptor.interceptFontWeight(fontWeight), i, i2, null));
    }
}
