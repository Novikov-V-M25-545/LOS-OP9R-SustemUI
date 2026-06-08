package com.airbnb.lottie;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Typeface;
import android.os.Handler;
import android.os.Looper;
import android.util.Base64;
import com.airbnb.lottie.model.Font;
import com.airbnb.lottie.model.LottieCompositionCache;
import com.airbnb.lottie.parser.LottieCompositionMoshiParser;
import com.airbnb.lottie.parser.moshi.JsonReader;
import com.airbnb.lottie.parser.moshi.JsonUtf8Reader;
import com.airbnb.lottie.utils.Logger;
import com.airbnb.lottie.utils.Utils;
import java.io.EOFException;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.invoke.VarHandle;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.zip.GZIPInputStream;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import lineageos.hardware.LineageHardwareManager;
import okio.Okio;
import okio.PeekSource;
import okio.RealBufferedSource;
import okio.RealBufferedSource$inputStream$1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class LottieCompositionFactory {
    public static final Map taskCache = new HashMap();
    public static final Set taskIdleListeners = new HashSet();
    public static final byte[] ZIP_MAGIC = {80, 75, 3, 4};
    public static final byte[] GZIP_MAGIC = {31, -117, 8};

    public static LottieTask cache(String str, Callable callable, Runnable runnable) {
        LottieTask lottieTask = null;
        LottieComposition lottieComposition = str == null ? null : LottieCompositionCache.INSTANCE.get(str);
        if (lottieComposition != null) {
            LottieTask lottieTask2 = new LottieTask();
            lottieTask2.successListeners = new LinkedHashSet(1);
            lottieTask2.failureListeners = new LinkedHashSet(1);
            lottieTask2.handler = new Handler(Looper.getMainLooper());
            lottieTask2.result = null;
            lottieTask2.setResult(new LottieResult(lottieComposition));
            VarHandle.storeStoreFence();
            lottieTask = lottieTask2;
        }
        if (str != null) {
            Map map = taskCache;
            if (map.containsKey(str)) {
                lottieTask = (LottieTask) map.get(str);
            }
        }
        if (lottieTask != null) {
            if (runnable != null) {
                runnable.run();
            }
            return lottieTask;
        }
        LottieTask lottieTask3 = new LottieTask(callable, false);
        if (str != null) {
            AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            LottieCompositionFactory$$ExternalSyntheticLambda6 lottieCompositionFactory$$ExternalSyntheticLambda6 = new LottieCompositionFactory$$ExternalSyntheticLambda6(0);
            lottieCompositionFactory$$ExternalSyntheticLambda6.f$0 = str;
            lottieCompositionFactory$$ExternalSyntheticLambda6.f$1 = atomicBoolean;
            VarHandle.storeStoreFence();
            lottieTask3.addListener(lottieCompositionFactory$$ExternalSyntheticLambda6);
            LottieCompositionFactory$$ExternalSyntheticLambda6 lottieCompositionFactory$$ExternalSyntheticLambda62 = new LottieCompositionFactory$$ExternalSyntheticLambda6(1);
            lottieCompositionFactory$$ExternalSyntheticLambda62.f$0 = str;
            lottieCompositionFactory$$ExternalSyntheticLambda62.f$1 = atomicBoolean;
            VarHandle.storeStoreFence();
            lottieTask3.addFailureListener(lottieCompositionFactory$$ExternalSyntheticLambda62);
            if (!atomicBoolean.get()) {
                Map map2 = taskCache;
                map2.put(str, lottieTask3);
                if (map2.size() == 1) {
                    notifyTaskCacheIdleListeners();
                }
            }
        }
        return lottieTask3;
    }

    public static LottieResult fromAssetSync(Context context, String str, String str2) {
        LottieComposition lottieComposition = str2 == null ? null : LottieCompositionCache.INSTANCE.get(str2);
        if (lottieComposition != null) {
            return new LottieResult(lottieComposition);
        }
        try {
            RealBufferedSource realBufferedSourceBuffer = Okio.buffer(Okio.source(context.getAssets().open(str)));
            return matchesMagicBytes(realBufferedSourceBuffer, ZIP_MAGIC).booleanValue() ? fromZipStreamSync(context, new ZipInputStream(new RealBufferedSource$inputStream$1(realBufferedSourceBuffer)), str2) : matchesMagicBytes(realBufferedSourceBuffer, GZIP_MAGIC).booleanValue() ? fromJsonInputStreamSync(new GZIPInputStream(new RealBufferedSource$inputStream$1(realBufferedSourceBuffer)), str2) : fromJsonReaderSyncInternal(JsonReader.of(realBufferedSourceBuffer), str2, true);
        } catch (IOException e) {
            return new LottieResult(e);
        }
    }

    public static LottieResult fromJsonInputStreamSync(InputStream inputStream, String str) {
        return fromJsonReaderSyncInternal(JsonReader.of(Okio.buffer(Okio.source(inputStream))), str, true);
    }

    public static LottieResult fromJsonReaderSyncInternal(JsonUtf8Reader jsonUtf8Reader, String str, boolean z) {
        LottieComposition lottieComposition;
        try {
            if (str == null) {
                lottieComposition = null;
            } else {
                try {
                    lottieComposition = LottieCompositionCache.INSTANCE.get(str);
                } catch (Exception e) {
                    LottieResult lottieResult = new LottieResult(e);
                    if (z) {
                        Utils.closeQuietly(jsonUtf8Reader);
                    }
                    return lottieResult;
                }
            }
            if (lottieComposition != null) {
                LottieResult lottieResult2 = new LottieResult(lottieComposition);
                if (z) {
                    Utils.closeQuietly(jsonUtf8Reader);
                }
                return lottieResult2;
            }
            LottieComposition lottieComposition2 = LottieCompositionMoshiParser.parse(jsonUtf8Reader);
            if (str != null) {
                LottieCompositionCache.INSTANCE.cache.put(str, lottieComposition2);
            }
            LottieResult lottieResult3 = new LottieResult(lottieComposition2);
            if (z) {
                Utils.closeQuietly(jsonUtf8Reader);
            }
            return lottieResult3;
        } catch (Throwable th) {
            if (z) {
                Utils.closeQuietly(jsonUtf8Reader);
            }
            throw th;
        }
    }

    public static LottieTask fromRawRes(int i, Context context) {
        return fromRawRes(context, rawResCacheKey(i, context), i);
    }

    public static LottieResult fromRawResSync(Context context, String str, int i) {
        LottieComposition lottieComposition = str == null ? null : LottieCompositionCache.INSTANCE.get(str);
        if (lottieComposition != null) {
            return new LottieResult(lottieComposition);
        }
        try {
            RealBufferedSource realBufferedSourceBuffer = Okio.buffer(Okio.source(context.getResources().openRawResource(i)));
            if (matchesMagicBytes(realBufferedSourceBuffer, ZIP_MAGIC).booleanValue()) {
                return fromZipStreamSync(context, new ZipInputStream(new RealBufferedSource$inputStream$1(realBufferedSourceBuffer)), str);
            }
            if (!matchesMagicBytes(realBufferedSourceBuffer, GZIP_MAGIC).booleanValue()) {
                return fromJsonReaderSyncInternal(JsonReader.of(realBufferedSourceBuffer), str, true);
            }
            try {
                return fromJsonInputStreamSync(new GZIPInputStream(new RealBufferedSource$inputStream$1(realBufferedSourceBuffer)), str);
            } catch (IOException e) {
                return new LottieResult(e);
            }
        } catch (Resources.NotFoundException e2) {
            return new LottieResult(e2);
        }
    }

    public static LottieTask fromUrl(Context context, String str, String str2) {
        LottieCompositionFactory$$ExternalSyntheticLambda0 lottieCompositionFactory$$ExternalSyntheticLambda0 = new LottieCompositionFactory$$ExternalSyntheticLambda0(0);
        lottieCompositionFactory$$ExternalSyntheticLambda0.f$0 = context;
        lottieCompositionFactory$$ExternalSyntheticLambda0.f$1 = str;
        lottieCompositionFactory$$ExternalSyntheticLambda0.f$2 = str2;
        VarHandle.storeStoreFence();
        return cache(str2, lottieCompositionFactory$$ExternalSyntheticLambda0, null);
    }

    public static LottieResult fromZipStreamSync(Context context, ZipInputStream zipInputStream, String str) {
        try {
            return fromZipStreamSyncInternal(context, zipInputStream, str);
        } finally {
            Utils.closeQuietly(zipInputStream);
        }
    }

    public static LottieResult fromZipStreamSyncInternal(Context context, ZipInputStream zipInputStream, String str) {
        LottieComposition lottieComposition;
        LottieImageAsset lottieImageAsset;
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        if (str == null) {
            lottieComposition = null;
        } else {
            try {
                lottieComposition = LottieCompositionCache.INSTANCE.get(str);
            } catch (IOException e) {
                return new LottieResult(e);
            }
        }
        if (lottieComposition != null) {
            return new LottieResult(lottieComposition);
        }
        ZipEntry nextEntry = zipInputStream.getNextEntry();
        LottieComposition lottieComposition2 = null;
        while (nextEntry != null) {
            String name = nextEntry.getName();
            if (name.contains("__MACOSX")) {
                zipInputStream.closeEntry();
            } else if (nextEntry.getName().equalsIgnoreCase("manifest.json")) {
                zipInputStream.closeEntry();
            } else if (nextEntry.getName().contains(".json")) {
                lottieComposition2 = fromJsonReaderSyncInternal(JsonReader.of(Okio.buffer(Okio.source(zipInputStream))), null, false).value;
            } else if (name.contains(".png") || name.contains(".webp") || name.contains(".jpg") || name.contains(".jpeg")) {
                String[] strArrSplit = name.split("/");
                map.put(strArrSplit[strArrSplit.length - 1], BitmapFactory.decodeStream(zipInputStream));
            } else if (name.contains(".ttf") || name.contains(".otf")) {
                String[] strArrSplit2 = name.split("/");
                String str2 = strArrSplit2[strArrSplit2.length - 1];
                String str3 = str2.split("\\.")[0];
                if (context == null) {
                    return new LottieResult(new IllegalStateException("Unable to extract font " + str3 + " please pass a non-null Context parameter"));
                }
                File file = new File(context.getCacheDir(), str2);
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                    try {
                        FileOutputStream fileOutputStream2 = new FileOutputStream(file);
                        try {
                            byte[] bArr = new byte[LineageHardwareManager.FEATURE_AUTO_CONTRAST];
                            while (true) {
                                int i = zipInputStream.read(bArr);
                                if (i == -1) {
                                    break;
                                }
                                fileOutputStream2.write(bArr, 0, i);
                            }
                            fileOutputStream2.flush();
                            fileOutputStream2.close();
                            fileOutputStream.close();
                        } catch (Throwable th) {
                            try {
                                fileOutputStream2.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                            throw th;
                        }
                    } finally {
                    }
                } catch (Throwable th3) {
                    Logger.warning("Unable to save font " + str3 + " to the temporary file: " + str2 + ". ", th3);
                }
                Typeface typefaceCreateFromFile = Typeface.createFromFile(file);
                if (!file.delete()) {
                    Logger.warning("Failed to delete temp font file " + file.getAbsolutePath() + ".");
                }
                map2.put(str3, typefaceCreateFromFile);
            } else {
                zipInputStream.closeEntry();
            }
            nextEntry = zipInputStream.getNextEntry();
        }
        if (lottieComposition2 == null) {
            return new LottieResult(new IllegalArgumentException("Unable to parse composition"));
        }
        for (Map.Entry entry : map.entrySet()) {
            String str4 = (String) entry.getKey();
            Iterator it = lottieComposition2.getImages().values().iterator();
            while (true) {
                if (!it.hasNext()) {
                    lottieImageAsset = null;
                    break;
                }
                lottieImageAsset = (LottieImageAsset) it.next();
                if (lottieImageAsset.fileName.equals(str4)) {
                    break;
                }
            }
            if (lottieImageAsset != null) {
                lottieImageAsset.bitmap = Utils.resizeBitmapIfNeeded((Bitmap) entry.getValue(), lottieImageAsset.width, lottieImageAsset.height);
            }
        }
        for (Map.Entry entry2 : map2.entrySet()) {
            boolean z = false;
            for (Font font : lottieComposition2.fonts.values()) {
                if (font.family.equals(entry2.getKey())) {
                    font.typeface = (Typeface) entry2.getValue();
                    z = true;
                }
            }
            if (!z) {
                Logger.warning("Parsed font for " + ((String) entry2.getKey()) + " however it was not found in the animation.");
            }
        }
        if (map.isEmpty()) {
            Iterator it2 = lottieComposition2.getImages().entrySet().iterator();
            while (it2.hasNext()) {
                LottieImageAsset lottieImageAsset2 = (LottieImageAsset) ((Map.Entry) it2.next()).getValue();
                if (lottieImageAsset2 == null) {
                    return null;
                }
                String str5 = lottieImageAsset2.fileName;
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inScaled = true;
                options.inDensity = 160;
                if (str5.startsWith("data:") && str5.indexOf("base64,") > 0) {
                    try {
                        byte[] bArrDecode = Base64.decode(str5.substring(str5.indexOf(44) + 1), 0);
                        lottieImageAsset2.bitmap = Utils.resizeBitmapIfNeeded(BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length, options), lottieImageAsset2.width, lottieImageAsset2.height);
                    } catch (IllegalArgumentException e2) {
                        Logger.warning("data URL did not have correct base64 format.", e2);
                        return null;
                    }
                }
            }
        }
        if (str != null) {
            LottieCompositionCache.INSTANCE.cache.put(str, lottieComposition2);
        }
        return new LottieResult(lottieComposition2);
    }

    public static Boolean matchesMagicBytes(RealBufferedSource realBufferedSource, byte[] bArr) {
        try {
            RealBufferedSource realBufferedSourceBuffer = Okio.buffer(new PeekSource(realBufferedSource));
            for (byte b : bArr) {
                if (!realBufferedSourceBuffer.request(1L)) {
                    throw new EOFException();
                }
                if (realBufferedSourceBuffer.bufferField.readByte() != b) {
                    return Boolean.FALSE;
                }
            }
            realBufferedSourceBuffer.close();
            return Boolean.TRUE;
        } catch (Exception unused) {
            Logger.INSTANCE.getClass();
            return Boolean.FALSE;
        } catch (NoSuchMethodError unused2) {
            return Boolean.FALSE;
        }
    }

    public static void notifyTaskCacheIdleListeners() {
        ArrayList arrayList = new ArrayList(taskIdleListeners);
        if (arrayList.size() <= 0) {
            return;
        }
        arrayList.get(0).getClass();
        throw new ClassCastException();
    }

    public static String rawResCacheKey(int i, Context context) {
        StringBuilder sb = new StringBuilder("rawRes");
        sb.append((context.getResources().getConfiguration().uiMode & 48) == 32 ? "_night_" : "_day_");
        sb.append(i);
        return sb.toString();
    }

    public static LottieTask fromRawRes(Context context, String str, int i) {
        WeakReference weakReference = new WeakReference(context);
        Context applicationContext = context.getApplicationContext();
        LottieCompositionFactory$$ExternalSyntheticLambda8 lottieCompositionFactory$$ExternalSyntheticLambda8 = new LottieCompositionFactory$$ExternalSyntheticLambda8();
        lottieCompositionFactory$$ExternalSyntheticLambda8.f$0 = weakReference;
        lottieCompositionFactory$$ExternalSyntheticLambda8.f$1 = applicationContext;
        lottieCompositionFactory$$ExternalSyntheticLambda8.f$2 = i;
        lottieCompositionFactory$$ExternalSyntheticLambda8.f$3 = str;
        VarHandle.storeStoreFence();
        return cache(str, lottieCompositionFactory$$ExternalSyntheticLambda8, null);
    }
}
