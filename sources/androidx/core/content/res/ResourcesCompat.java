package androidx.core.content.res;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.Handler;
import android.os.Looper;
import android.util.TypedValue;
import java.lang.invoke.VarHandle;
import java.util.Objects;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class ResourcesCompat {
    public static final ThreadLocal sTempTypedValue = new ThreadLocal();
    public static final WeakHashMap sColorStateCaches = new WeakHashMap(0);
    public static final Object sColorStateCacheLock = new Object();

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class ColorStateListCacheEntry {
        public Configuration mConfiguration;
        public int mThemeHash;
        public ColorStateList mValue;
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class ColorStateListCacheKey {
        public Resources mResources;
        public Resources.Theme mTheme;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && ColorStateListCacheKey.class == obj.getClass()) {
                ColorStateListCacheKey colorStateListCacheKey = (ColorStateListCacheKey) obj;
                if (this.mResources.equals(colorStateListCacheKey.mResources) && Objects.equals(this.mTheme, colorStateListCacheKey.mTheme)) {
                    return true;
                }
            }
            return false;
        }

        public final int hashCode() {
            return Objects.hash(this.mResources, this.mTheme);
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public abstract class FontCallback {
        public final void callbackFailAsync(int i) {
            Handler handler = new Handler(Looper.getMainLooper());
            ResourcesCompat$FontCallback$$ExternalSyntheticLambda1 resourcesCompat$FontCallback$$ExternalSyntheticLambda1 = new ResourcesCompat$FontCallback$$ExternalSyntheticLambda1();
            resourcesCompat$FontCallback$$ExternalSyntheticLambda1.f$0 = this;
            resourcesCompat$FontCallback$$ExternalSyntheticLambda1.f$1 = i;
            VarHandle.storeStoreFence();
            handler.post(resourcesCompat$FontCallback$$ExternalSyntheticLambda1);
        }

        public final void callbackSuccessAsync(Typeface typeface) {
            Handler handler = new Handler(Looper.getMainLooper());
            ResourcesCompat$FontCallback$$ExternalSyntheticLambda0 resourcesCompat$FontCallback$$ExternalSyntheticLambda0 = new ResourcesCompat$FontCallback$$ExternalSyntheticLambda0();
            resourcesCompat$FontCallback$$ExternalSyntheticLambda0.f$0 = this;
            resourcesCompat$FontCallback$$ExternalSyntheticLambda0.f$1 = typeface;
            VarHandle.storeStoreFence();
            handler.post(resourcesCompat$FontCallback$$ExternalSyntheticLambda0);
        }

        public abstract void onFontRetrievalFailed(int i);

        public abstract void onFontRetrieved(Typeface typeface);
    }

    public static Typeface getFont(int i, Context context) {
        if (context.isRestricted()) {
            return null;
        }
        return loadFont(context, i, new TypedValue(), 0, null, false, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x009d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static android.graphics.Typeface loadFont(android.content.Context r12, int r13, android.util.TypedValue r14, int r15, androidx.core.content.res.ResourcesCompat.FontCallback r16, boolean r17, boolean r18) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 241
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.content.res.ResourcesCompat.loadFont(android.content.Context, int, android.util.TypedValue, int, androidx.core.content.res.ResourcesCompat$FontCallback, boolean, boolean):android.graphics.Typeface");
    }
}
