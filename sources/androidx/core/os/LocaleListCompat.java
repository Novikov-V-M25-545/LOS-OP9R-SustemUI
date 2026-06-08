package androidx.core.os;

import android.os.LocaleList;
import java.lang.invoke.VarHandle;
import java.util.Locale;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class LocaleListCompat {
    public static final LocaleListCompat sEmptyLocaleList;
    public LocaleListPlatformWrapper mImpl;

    static {
        LocaleList localeList = new LocaleList(new Locale[0]);
        LocaleListPlatformWrapper localeListPlatformWrapper = new LocaleListPlatformWrapper();
        localeListPlatformWrapper.mLocaleList = localeList;
        VarHandle.storeStoreFence();
        LocaleListCompat localeListCompat = new LocaleListCompat();
        localeListCompat.mImpl = localeListPlatformWrapper;
        VarHandle.storeStoreFence();
        sEmptyLocaleList = localeListCompat;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof LocaleListCompat) && this.mImpl.equals(((LocaleListCompat) obj).mImpl);
    }

    public final int hashCode() {
        return this.mImpl.hashCode();
    }

    public final String toString() {
        return this.mImpl.toString();
    }
}
