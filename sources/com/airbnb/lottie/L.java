package com.airbnb.lottie;

import android.content.Context;
import android.os.Trace;
import androidx.activity.result.ActivityResultRegistry$register$3$$ExternalSyntheticOutline0;
import androidx.compose.foundation.content.MediaType$$ExternalSyntheticOutline0;
import com.airbnb.lottie.configurations.reducemotion.SystemReducedMotionOption;
import com.airbnb.lottie.network.NetworkCache;
import com.airbnb.lottie.network.NetworkFetcher;
import com.airbnb.lottie.utils.LottieTrace;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class L {
    public static ThreadLocal lottieTrace = null;
    public static volatile NetworkCache networkCache = null;
    public static boolean networkCacheEnabled = true;
    public static volatile NetworkFetcher networkFetcher = null;
    public static SystemReducedMotionOption reducedMotionOption = null;
    public static boolean traceEnabled = false;

    public static void beginSection(String str) {
        if (traceEnabled) {
            LottieTrace trace = getTrace();
            int i = trace.traceDepth;
            if (i == 5) {
                trace.depthPastMaxDepth++;
                return;
            }
            trace.sections[i] = str;
            trace.startTimeNs[i] = System.nanoTime();
            Trace.beginSection(str);
            trace.traceDepth++;
        }
    }

    public static float endSection(String str) {
        if (!traceEnabled) {
            return 0.0f;
        }
        LottieTrace trace = getTrace();
        String[] strArr = trace.sections;
        int i = trace.depthPastMaxDepth;
        if (i > 0) {
            trace.depthPastMaxDepth = i - 1;
            return 0.0f;
        }
        int i2 = trace.traceDepth - 1;
        trace.traceDepth = i2;
        if (i2 == -1) {
            throw new IllegalStateException("Can't end trace section. There are none.");
        }
        if (!str.equals(strArr[i2])) {
            throw new IllegalStateException(MediaType$$ExternalSyntheticOutline0.m(ActivityResultRegistry$register$3$$ExternalSyntheticOutline0.m("Unbalanced trace call ", str, ". Expected "), strArr[trace.traceDepth], "."));
        }
        Trace.endSection();
        return (System.nanoTime() - trace.startTimeNs[trace.traceDepth]) / 1000000.0f;
    }

    public static LottieTrace getTrace() {
        LottieTrace lottieTrace2 = (LottieTrace) lottieTrace.get();
        if (lottieTrace2 != null) {
            return lottieTrace2;
        }
        LottieTrace lottieTrace3 = new LottieTrace();
        lottieTrace3.sections = new String[5];
        lottieTrace3.startTimeNs = new long[5];
        lottieTrace3.traceDepth = 0;
        lottieTrace3.depthPastMaxDepth = 0;
        VarHandle.storeStoreFence();
        lottieTrace.set(lottieTrace3);
        return lottieTrace3;
    }

    public static NetworkCache networkCache(Context context) {
        NetworkCache networkCache2;
        if (!networkCacheEnabled) {
            return null;
        }
        Context applicationContext = context.getApplicationContext();
        NetworkCache networkCache3 = networkCache;
        if (networkCache3 != null) {
            return networkCache3;
        }
        synchronized (NetworkCache.class) {
            try {
                networkCache2 = networkCache;
                if (networkCache2 == null) {
                    L$$ExternalSyntheticLambda0 l$$ExternalSyntheticLambda0 = new L$$ExternalSyntheticLambda0();
                    l$$ExternalSyntheticLambda0.f$0 = applicationContext;
                    VarHandle.storeStoreFence();
                    networkCache2 = new NetworkCache();
                    networkCache2.cacheProvider = l$$ExternalSyntheticLambda0;
                    VarHandle.storeStoreFence();
                    networkCache = networkCache2;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return networkCache2;
    }
}
