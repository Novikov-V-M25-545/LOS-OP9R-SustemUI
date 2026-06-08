package androidx.core.provider;

import android.content.Context;
import android.graphics.Typeface;
import androidx.collection.LruCache;
import androidx.collection.SimpleArrayMap;
import androidx.core.util.Consumer;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class FontRequestWorker {
    public static final ExecutorService DEFAULT_EXECUTOR_SERVICE;
    public static final Object LOCK;
    public static final SimpleArrayMap PENDING_REPLIES;
    public static final LruCache sTypefaceCache = new LruCache(16);

    /* JADX INFO: renamed from: androidx.core.provider.FontRequestWorker$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements Callable {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ Context val$context;
        public /* synthetic */ String val$id;
        public /* synthetic */ Object val$request;
        public /* synthetic */ int val$style;

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        @Override // java.util.concurrent.Callable
        public final Object call() {
            switch (this.$r8$classId) {
                case 0:
                    return FontRequestWorker.getFontSync(this.val$id, this.val$context, List.of((FontRequest) this.val$request), this.val$style);
                default:
                    try {
                        return FontRequestWorker.getFontSync(this.val$id, this.val$context, (List) this.val$request, this.val$style);
                    } catch (Throwable unused) {
                        return new TypefaceResult(-3);
                    }
            }
        }
    }

    /* JADX INFO: renamed from: androidx.core.provider.FontRequestWorker$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements Consumer {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ Object val$callback;

        public /* synthetic */ AnonymousClass2(int i) {
            this.$r8$classId = i;
        }

        @Override // androidx.core.util.Consumer
        public final void accept(Object obj) {
            switch (this.$r8$classId) {
                case 0:
                    TypefaceResult typefaceResult = (TypefaceResult) obj;
                    if (typefaceResult == null) {
                        typefaceResult = new TypefaceResult(-3);
                    }
                    ((CallbackWrapper) this.val$callback).onTypefaceResult(typefaceResult);
                    return;
                default:
                    TypefaceResult typefaceResult2 = (TypefaceResult) obj;
                    synchronized (FontRequestWorker.LOCK) {
                        try {
                            SimpleArrayMap simpleArrayMap = FontRequestWorker.PENDING_REPLIES;
                            ArrayList arrayList = (ArrayList) simpleArrayMap.get((String) this.val$callback);
                            if (arrayList == null) {
                                return;
                            }
                            simpleArrayMap.remove((String) this.val$callback);
                            for (int i = 0; i < arrayList.size(); i++) {
                                ((Consumer) arrayList.get(i)).accept(typefaceResult2);
                            }
                            return;
                        } finally {
                        }
                    }
            }
        }
    }

    static {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 10000, TimeUnit.MILLISECONDS, new LinkedBlockingDeque(), new RequestExecutor$DefaultThreadFactory());
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        DEFAULT_EXECUTOR_SERVICE = threadPoolExecutor;
        LOCK = new Object();
        PENDING_REPLIES = new SimpleArrayMap(null);
    }

    public static String createCacheId(int i, List list) {
        StringBuilder sb = new StringBuilder();
        for (int i2 = 0; i2 < list.size(); i2++) {
            sb.append(((FontRequest) list.get(i2)).mIdentifier);
            sb.append("-");
            sb.append(i);
            if (i2 < list.size() - 1) {
                sb.append(";");
            }
        }
        return sb.toString();
    }

    /* JADX WARN: Code restructure failed: missing block: B:52:0x00a4, code lost:
    
        r8 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00a8, code lost:
    
        throw r8;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static androidx.core.provider.FontRequestWorker.TypefaceResult getFontSync(java.lang.String r8, android.content.Context r9, java.util.List r10, int r11) {
        /*
            androidx.collection.LruCache r0 = androidx.core.provider.FontRequestWorker.sTypefaceCache
            java.lang.String r1 = "getFontSync"
            androidx.tracing.Trace.beginSection(r1)
            java.lang.Object r1 = r0.get(r8)     // Catch: java.lang.Throwable -> La4
            android.graphics.Typeface r1 = (android.graphics.Typeface) r1     // Catch: java.lang.Throwable -> La4
            if (r1 == 0) goto L18
            androidx.core.provider.FontRequestWorker$TypefaceResult r8 = new androidx.core.provider.FontRequestWorker$TypefaceResult     // Catch: java.lang.Throwable -> La4
            r8.<init>(r1)     // Catch: java.lang.Throwable -> La4
            android.os.Trace.endSection()
            return r8
        L18:
            androidx.core.provider.FontsContractCompat$FontFamilyResult r10 = androidx.core.provider.FontProvider.getFontFamilyResult(r9, r10)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L9a java.lang.Throwable -> La4
            int r1 = r10.mStatusCode     // Catch: java.lang.Throwable -> La4
            r2 = 1
            r3 = -3
            r4 = 0
            if (r1 == 0) goto L29
            if (r1 == r2) goto L27
        L25:
            r1 = r3
            goto L4c
        L27:
            r1 = -2
            goto L4c
        L29:
            java.util.List r1 = r10.mFonts     // Catch: java.lang.Throwable -> La4
            java.lang.Object r1 = r1.get(r4)     // Catch: java.lang.Throwable -> La4
            androidx.core.provider.FontsContractCompat$FontInfo[] r1 = (androidx.core.provider.FontsContractCompat$FontInfo[]) r1     // Catch: java.lang.Throwable -> La4
            if (r1 == 0) goto L4b
            int r5 = r1.length     // Catch: java.lang.Throwable -> La4
            if (r5 != 0) goto L37
            goto L4b
        L37:
            int r5 = r1.length     // Catch: java.lang.Throwable -> La4
            r6 = r4
        L39:
            if (r6 >= r5) goto L49
            r7 = r1[r6]     // Catch: java.lang.Throwable -> La4
            int r7 = r7.mResultCode     // Catch: java.lang.Throwable -> La4
            if (r7 == 0) goto L46
            if (r7 >= 0) goto L44
            goto L25
        L44:
            r1 = r7
            goto L4c
        L46:
            int r6 = r6 + 1
            goto L39
        L49:
            r1 = r4
            goto L4c
        L4b:
            r1 = r2
        L4c:
            if (r1 == 0) goto L57
            androidx.core.provider.FontRequestWorker$TypefaceResult r8 = new androidx.core.provider.FontRequestWorker$TypefaceResult     // Catch: java.lang.Throwable -> La4
            r8.<init>(r1)     // Catch: java.lang.Throwable -> La4
            android.os.Trace.endSection()
            return r8
        L57:
            java.util.List r1 = r10.mFonts     // Catch: java.lang.Throwable -> La4
            int r1 = r1.size()     // Catch: java.lang.Throwable -> La4
            if (r1 <= r2) goto L77
            java.util.List r10 = r10.mFonts     // Catch: java.lang.Throwable -> La4
            androidx.core.graphics.TypefaceCompatApi31Impl r1 = androidx.core.graphics.TypefaceCompat.sTypefaceCompatImpl     // Catch: java.lang.Throwable -> La4
            java.lang.String r1 = "TypefaceCompat.createFromFontInfoWithFallback"
            androidx.tracing.Trace.beginSection(r1)     // Catch: java.lang.Throwable -> La4
            androidx.core.graphics.TypefaceCompatApi31Impl r1 = androidx.core.graphics.TypefaceCompat.sTypefaceCompatImpl     // Catch: java.lang.Throwable -> L72
            android.graphics.Typeface r9 = r1.createFromFontInfoWithFallback(r9, r10, r11)     // Catch: java.lang.Throwable -> L72
            android.os.Trace.endSection()     // Catch: java.lang.Throwable -> La4
            goto L83
        L72:
            r8 = move-exception
            android.os.Trace.endSection()     // Catch: java.lang.Throwable -> La4
            throw r8     // Catch: java.lang.Throwable -> La4
        L77:
            java.util.List r10 = r10.mFonts     // Catch: java.lang.Throwable -> La4
            java.lang.Object r10 = r10.get(r4)     // Catch: java.lang.Throwable -> La4
            androidx.core.provider.FontsContractCompat$FontInfo[] r10 = (androidx.core.provider.FontsContractCompat$FontInfo[]) r10     // Catch: java.lang.Throwable -> La4
            android.graphics.Typeface r9 = androidx.core.graphics.TypefaceCompat.createFromFontInfo(r9, r10, r11)     // Catch: java.lang.Throwable -> La4
        L83:
            if (r9 == 0) goto L91
            r0.put(r8, r9)     // Catch: java.lang.Throwable -> La4
            androidx.core.provider.FontRequestWorker$TypefaceResult r8 = new androidx.core.provider.FontRequestWorker$TypefaceResult     // Catch: java.lang.Throwable -> La4
            r8.<init>(r9)     // Catch: java.lang.Throwable -> La4
            android.os.Trace.endSection()
            return r8
        L91:
            androidx.core.provider.FontRequestWorker$TypefaceResult r8 = new androidx.core.provider.FontRequestWorker$TypefaceResult     // Catch: java.lang.Throwable -> La4
            r8.<init>(r3)     // Catch: java.lang.Throwable -> La4
            android.os.Trace.endSection()
            return r8
        L9a:
            androidx.core.provider.FontRequestWorker$TypefaceResult r8 = new androidx.core.provider.FontRequestWorker$TypefaceResult     // Catch: java.lang.Throwable -> La4
            r9 = -1
            r8.<init>(r9)     // Catch: java.lang.Throwable -> La4
            android.os.Trace.endSection()
            return r8
        La4:
            r8 = move-exception
            android.os.Trace.endSection()
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.provider.FontRequestWorker.getFontSync(java.lang.String, android.content.Context, java.util.List, int):androidx.core.provider.FontRequestWorker$TypefaceResult");
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class TypefaceResult {
        public final int mResult;
        public final Typeface mTypeface;

        public TypefaceResult(int i) {
            this.mTypeface = null;
            this.mResult = i;
        }

        public TypefaceResult(Typeface typeface) {
            this.mTypeface = typeface;
            this.mResult = 0;
        }
    }
}
