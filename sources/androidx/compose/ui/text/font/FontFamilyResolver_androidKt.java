package androidx.compose.ui.text.font;

import android.content.Context;
import androidx.compose.ui.text.platform.DispatcherKt;
import java.lang.invoke.VarHandle;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.SupervisorJobImpl;
import kotlinx.coroutines.android.HandlerContext;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class FontFamilyResolver_androidKt {
    public static final FontFamilyResolverImpl createFontFamilyResolver(Context context) {
        AndroidFontLoader androidFontLoader = new AndroidFontLoader();
        androidFontLoader.context = context.getApplicationContext();
        VarHandle.storeStoreFence();
        int iFontWeightAdjustment = FontWeightAdjustmentHelperApi31.INSTANCE.fontWeightAdjustment(context);
        AndroidFontResolveInterceptor androidFontResolveInterceptor = new AndroidFontResolveInterceptor();
        androidFontResolveInterceptor.fontWeightAdjustment = iFontWeightAdjustment;
        VarHandle.storeStoreFence();
        TypefaceRequestCache typefaceRequestCache = FontFamilyResolverKt.GlobalTypefaceRequestCache;
        AsyncTypefaceCache asyncTypefaceCache = FontFamilyResolverKt.GlobalAsyncTypefaceCache;
        EmptyCoroutineContext emptyCoroutineContext = EmptyCoroutineContext.INSTANCE;
        FontListFontFamilyTypefaceAdapter fontListFontFamilyTypefaceAdapter = new FontListFontFamilyTypefaceAdapter();
        fontListFontFamilyTypefaceAdapter.asyncTypefaceCache = asyncTypefaceCache;
        FontListFontFamilyTypefaceAdapter$special$$inlined$CoroutineExceptionHandler$1 fontListFontFamilyTypefaceAdapter$special$$inlined$CoroutineExceptionHandler$1 = FontListFontFamilyTypefaceAdapter.DropExceptionHandler;
        HandlerContext handlerContext = DispatcherKt.FontCacheManagementDispatcher;
        fontListFontFamilyTypefaceAdapter$special$$inlined$CoroutineExceptionHandler$1.getClass();
        CoroutineContext coroutineContextPlus = CoroutineContext.DefaultImpls.plus(fontListFontFamilyTypefaceAdapter$special$$inlined$CoroutineExceptionHandler$1, handlerContext).plus(emptyCoroutineContext);
        emptyCoroutineContext.getClass();
        fontListFontFamilyTypefaceAdapter.asyncLoadScope = CoroutineScopeKt.CoroutineScope(coroutineContextPlus.plus(new SupervisorJobImpl(null)));
        VarHandle.storeStoreFence();
        PlatformFontFamilyTypefaceAdapter platformFontFamilyTypefaceAdapter = new PlatformFontFamilyTypefaceAdapter();
        platformFontFamilyTypefaceAdapter.platformTypefaceResolver = new PlatformTypefacesApi28();
        VarHandle.storeStoreFence();
        FontFamilyResolverImpl fontFamilyResolverImpl = new FontFamilyResolverImpl();
        fontFamilyResolverImpl.platformFontLoader = androidFontLoader;
        fontFamilyResolverImpl.platformResolveInterceptor = androidFontResolveInterceptor;
        fontFamilyResolverImpl.typefaceRequestCache = typefaceRequestCache;
        fontFamilyResolverImpl.fontListFontFamilyTypefaceAdapter = fontListFontFamilyTypefaceAdapter;
        fontFamilyResolverImpl.platformFamilyTypefaceAdapter = platformFontFamilyTypefaceAdapter;
        FontFamilyResolverImpl$$ExternalSyntheticLambda0 fontFamilyResolverImpl$$ExternalSyntheticLambda0 = new FontFamilyResolverImpl$$ExternalSyntheticLambda0();
        fontFamilyResolverImpl$$ExternalSyntheticLambda0.f$0 = fontFamilyResolverImpl;
        VarHandle.storeStoreFence();
        fontFamilyResolverImpl.createDefaultTypeface = fontFamilyResolverImpl$$ExternalSyntheticLambda0;
        VarHandle.storeStoreFence();
        return fontFamilyResolverImpl;
    }
}
