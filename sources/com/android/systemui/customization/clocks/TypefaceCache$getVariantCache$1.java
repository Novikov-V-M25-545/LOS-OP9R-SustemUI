package com.android.systemui.customization.clocks;

import android.graphics.Typeface;
import android.graphics.fonts.FontVariationAxis;
import com.android.systemui.animation.FontCacheImpl;
import com.android.systemui.animation.TypefaceVariantCache$Companion$createVariantTypeface$1;
import com.android.systemui.customization.clocks.TypefaceCache;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.collections.ArraysKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class TypefaceCache$getVariantCache$1 {
    public /* synthetic */ Typeface $baseTypeface;
    public FontCacheImpl fontCache;
    public /* synthetic */ TypefaceCache this$0;

    /* JADX WARN: Multi-variable type inference failed */
    public final Typeface getTypefaceForVariant(String str) {
        Typeface typeface;
        TypefaceCache typefaceCache = this.this$0;
        typefaceCache.checkQueue();
        TypefaceCache.CacheKey cacheKey = new TypefaceCache.CacheKey(str);
        TypefaceCache.WeakTypefaceRef weakTypefaceRef = (TypefaceCache.WeakTypefaceRef) typefaceCache.cache.get(cacheKey);
        if (weakTypefaceRef != null && (typeface = (Typeface) weakTypefaceRef.get()) != null) {
            return typeface;
        }
        typefaceCache.logMiss(cacheKey);
        Typeface typefaceCreateFromTypefaceWithVariation = this.$baseTypeface;
        if (str != null && str.length() != 0) {
            FontVariationAxis[] fontVariationAxisArrFromFontVariationSettings = FontVariationAxis.fromFontVariationSettings(str);
            List mutableList = fontVariationAxisArrFromFontVariationSettings != null ? ArraysKt.toMutableList(fontVariationAxisArrFromFontVariationSettings) : new ArrayList();
            TypefaceVariantCache$Companion$createVariantTypeface$1 typefaceVariantCache$Companion$createVariantTypeface$1 = new TypefaceVariantCache$Companion$createVariantTypeface$1();
            typefaceVariantCache$Companion$createVariantTypeface$1.$baseTypeface = typefaceCreateFromTypefaceWithVariation;
            VarHandle.storeStoreFence();
            mutableList.removeIf(typefaceVariantCache$Companion$createVariantTypeface$1);
            if (!mutableList.isEmpty()) {
                typefaceCreateFromTypefaceWithVariation = Typeface.createFromTypefaceWithVariation(typefaceCreateFromTypefaceWithVariation, mutableList);
            }
        }
        Map map = typefaceCache.cache;
        TypefaceCache.WeakTypefaceRef weakTypefaceRef2 = new TypefaceCache.WeakTypefaceRef(typefaceCreateFromTypefaceWithVariation, typefaceCache.queue);
        weakTypefaceRef2.key = cacheKey;
        map.put(cacheKey, weakTypefaceRef2);
        return typefaceCreateFromTypefaceWithVariation;
    }
}
