package androidx.core.provider;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.Signature;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.net.Uri;
import androidx.collection.LruCache;
import androidx.core.content.res.FontResourcesParserCompat;
import androidx.core.graphics.TypefaceCompat;
import androidx.tracing.Trace;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class FontProvider {
    public static final LruCache sProviderCache = new LruCache(2);
    public static final FontProvider$$ExternalSyntheticLambda0 sByteArrayComparator = new FontProvider$$ExternalSyntheticLambda0();

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class ProviderCacheKey {
        public String mAuthority;
        public List mCertificates;
        public String mPackageName;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ProviderCacheKey)) {
                return false;
            }
            ProviderCacheKey providerCacheKey = (ProviderCacheKey) obj;
            return Objects.equals(this.mAuthority, providerCacheKey.mAuthority) && Objects.equals(this.mPackageName, providerCacheKey.mPackageName) && Objects.equals(this.mCertificates, providerCacheKey.mCertificates);
        }

        public final int hashCode() {
            return Objects.hash(this.mAuthority, this.mPackageName, this.mCertificates);
        }
    }

    public static FontsContractCompat$FontFamilyResult getFontFamilyResult(Context context, List list) {
        Trace.beginSection("FontProvider.getFontFamilyResult");
        try {
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < list.size(); i++) {
                FontRequest fontRequest = (FontRequest) list.get(i);
                String str = fontRequest.mSystemFont;
                Typeface systemFontFamily = TypefaceCompat.getSystemFontFamily(str);
                if (systemFontFamily == null || TypefaceCompat.guessPrimaryFont(systemFontFamily) == null) {
                    ProviderInfo provider = getProvider(context.getPackageManager(), fontRequest, context.getResources());
                    if (provider == null) {
                        FontsContractCompat$FontFamilyResult fontsContractCompat$FontFamilyResult = new FontsContractCompat$FontFamilyResult();
                        fontsContractCompat$FontFamilyResult.mStatusCode = 1;
                        fontsContractCompat$FontFamilyResult.mFonts = Collections.singletonList(null);
                        VarHandle.storeStoreFence();
                        return fontsContractCompat$FontFamilyResult;
                    }
                    arrayList.add(query(context, fontRequest, provider.authority));
                } else {
                    String str2 = fontRequest.mVariationSettings;
                    FontsContractCompat$FontInfo fontsContractCompat$FontInfo = new FontsContractCompat$FontInfo();
                    fontsContractCompat$FontInfo.mUri = new Uri.Builder().scheme("systemfont").authority(str).build();
                    fontsContractCompat$FontInfo.mTtcIndex = 0;
                    fontsContractCompat$FontInfo.mWeight = 400;
                    fontsContractCompat$FontInfo.mItalic = false;
                    fontsContractCompat$FontInfo.mVariationSettings = str2;
                    fontsContractCompat$FontInfo.mResultCode = 0;
                    arrayList.add(new FontsContractCompat$FontInfo[]{fontsContractCompat$FontInfo});
                }
            }
            FontsContractCompat$FontFamilyResult fontsContractCompat$FontFamilyResult2 = new FontsContractCompat$FontFamilyResult();
            fontsContractCompat$FontFamilyResult2.mStatusCode = 0;
            fontsContractCompat$FontFamilyResult2.mFonts = arrayList;
            VarHandle.storeStoreFence();
            return fontsContractCompat$FontFamilyResult2;
        } finally {
            android.os.Trace.endSection();
        }
    }

    public static ProviderInfo getProvider(PackageManager packageManager, FontRequest fontRequest, Resources resources) {
        FontProvider$$ExternalSyntheticLambda0 fontProvider$$ExternalSyntheticLambda0 = sByteArrayComparator;
        LruCache lruCache = sProviderCache;
        Trace.beginSection("FontProvider.getProvider");
        try {
            List certs = fontRequest.mCertificates;
            String str = fontRequest.mProviderAuthority;
            String str2 = fontRequest.mProviderPackage;
            if (certs == null) {
                certs = FontResourcesParserCompat.readCerts(0, resources);
            }
            ProviderCacheKey providerCacheKey = new ProviderCacheKey();
            providerCacheKey.mAuthority = str;
            providerCacheKey.mPackageName = str2;
            providerCacheKey.mCertificates = certs;
            ProviderInfo providerInfo = (ProviderInfo) lruCache.get(providerCacheKey);
            if (providerInfo != null) {
                return providerInfo;
            }
            ProviderInfo providerInfoResolveContentProvider = packageManager.resolveContentProvider(str, 0);
            if (providerInfoResolveContentProvider == null) {
                throw new PackageManager.NameNotFoundException("No package found for authority: " + str);
            }
            if (!providerInfoResolveContentProvider.packageName.equals(str2)) {
                throw new PackageManager.NameNotFoundException("Found content provider " + str + ", but package was not " + str2);
            }
            Signature[] signatureArr = packageManager.getPackageInfo(providerInfoResolveContentProvider.packageName, 64).signatures;
            ArrayList arrayList = new ArrayList();
            for (Signature signature : signatureArr) {
                arrayList.add(signature.toByteArray());
            }
            Collections.sort(arrayList, fontProvider$$ExternalSyntheticLambda0);
            for (int i = 0; i < certs.size(); i++) {
                ArrayList arrayList2 = new ArrayList((Collection) certs.get(i));
                Collections.sort(arrayList2, fontProvider$$ExternalSyntheticLambda0);
                if (arrayList.size() == arrayList2.size()) {
                    for (int i2 = 0; i2 < arrayList.size(); i2++) {
                        if (!Arrays.equals((byte[]) arrayList.get(i2), (byte[]) arrayList2.get(i2))) {
                            break;
                        }
                    }
                    lruCache.put(providerCacheKey, providerInfoResolveContentProvider);
                    return providerInfoResolveContentProvider;
                }
            }
            android.os.Trace.endSection();
            return null;
        } finally {
            android.os.Trace.endSection();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x011b A[Catch: all -> 0x0149, TRY_ENTER, TryCatch #5 {all -> 0x0149, blocks: (B:3:0x0009, B:66:0x0140, B:68:0x0145, B:69:0x0148, B:51:0x011b, B:53:0x0120, B:54:0x0123), top: B:82:0x0009 }] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0120 A[Catch: all -> 0x0149, TryCatch #5 {all -> 0x0149, blocks: (B:3:0x0009, B:66:0x0140, B:68:0x0145, B:69:0x0148, B:51:0x011b, B:53:0x0120, B:54:0x0123), top: B:82:0x0009 }] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0140 A[Catch: all -> 0x0149, TRY_ENTER, TryCatch #5 {all -> 0x0149, blocks: (B:3:0x0009, B:66:0x0140, B:68:0x0145, B:69:0x0148, B:51:0x011b, B:53:0x0120, B:54:0x0123), top: B:82:0x0009 }] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0145 A[Catch: all -> 0x0149, TryCatch #5 {all -> 0x0149, blocks: (B:3:0x0009, B:66:0x0140, B:68:0x0145, B:69:0x0148, B:51:0x011b, B:53:0x0120, B:54:0x0123), top: B:82:0x0009 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static androidx.core.provider.FontsContractCompat$FontInfo[] query(android.content.Context r16, androidx.core.provider.FontRequest r17, java.lang.String r18) throws android.os.RemoteException {
        /*
            Method dump skipped, instruction units count: 334
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.provider.FontProvider.query(android.content.Context, androidx.core.provider.FontRequest, java.lang.String):androidx.core.provider.FontsContractCompat$FontInfo[]");
    }
}
