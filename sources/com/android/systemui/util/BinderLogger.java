package com.android.systemui.util;

import android.os.Binder;
import android.os.Build;
import android.os.IBinder;
import android.os.Looper;
import android.os.StrictMode;
import android.os.Trace;
import android.util.Log;
import androidx.compose.foundation.layout.FixedIntInsets$$ExternalSyntheticOutline0;
import androidx.concurrent.futures.AbstractResolvableFuture$$ExternalSyntheticOutline0;
import androidx.media3.common.TrackGroup$$ExternalSyntheticOutline0;
import com.android.app.tracing.coroutines.TraceContextElement$$ExternalSyntheticOutline0;
import com.android.settingslib.utils.ThreadUtils;
import com.android.systemui.CoreStartable;
import com.android.systemui.DejankUtils;
import com.android.systemui.flags.FeatureFlags;
import com.android.systemui.flags.FeatureFlagsClassicDebug;
import com.android.systemui.flags.Flags;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class BinderLogger implements CoreStartable, Binder.ProxyTransactListener {
    public final FeatureFlags featureFlags;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class BinderTransactionAnalysis {
        public final boolean isSystemUi;
        public final String logMessage;
        public final String traceMessage;

        public BinderTransactionAnalysis(boolean z, StackTraceElement stackTraceElement, StackTraceElement stackTraceElement2) throws ClassNotFoundException {
            String strM;
            String strConcat;
            String strSubstring;
            this.isSystemUi = z;
            String str = "<unknown>";
            if (!z) {
                if (stackTraceElement != null) {
                    Class<?> cls = Class.forName(stackTraceElement.getClassName());
                    String canonicalName = cls.getCanonicalName();
                    strSubstring = canonicalName != null ? canonicalName.substring(cls.getPackageName().length() + 1) : null;
                    strM = AbstractResolvableFuture$$ExternalSyntheticOutline0.m(strSubstring == null ? stackTraceElement.getClassName() : strSubstring, "#", stackTraceElement.getMethodName());
                } else {
                    strM = "<unknown>";
                }
                strConcat = strM.concat("()");
            } else if (stackTraceElement == null) {
                strConcat = "<unknown>";
            } else if (stackTraceElement.getFileName() == null || stackTraceElement.getFileName().startsWith("go/retraceme ") || stackTraceElement.getFileName().startsWith("R8_")) {
                strConcat = "at " + stackTraceElement;
            } else {
                Class<?> cls2 = Class.forName(stackTraceElement.getClassName());
                String canonicalName2 = cls2.getCanonicalName();
                strSubstring = canonicalName2 != null ? canonicalName2.substring(cls2.getPackageName().length() + 1) : null;
                strConcat = FixedIntInsets$$ExternalSyntheticOutline0.m(TrackGroup$$ExternalSyntheticOutline0.m("at ", AbstractResolvableFuture$$ExternalSyntheticOutline0.m(strSubstring == null ? stackTraceElement.getClassName() : strSubstring, "#", stackTraceElement.getMethodName()), "(", stackTraceElement.getFileName(), ":"), stackTraceElement.getLineNumber(), ")");
            }
            if (stackTraceElement2 != null) {
                String className = stackTraceElement2.getClassName();
                className.getClass();
                int iIndexOf$default = StringsKt.indexOf$default(className, "$Stub$Proxy", 0, false, 6);
                className = iIndexOf$default > 0 ? className.substring(0, iIndexOf$default) : className;
                str = className + "#" + stackTraceElement2.getMethodName() + "()";
            }
            String strM2 = AbstractResolvableFuture$$ExternalSyntheticOutline0.m(strConcat, " -> ", str);
            this.logMessage = TraceContextElement$$ExternalSyntheticOutline0.m("Blocking binder transaction detected", !z ? ", but the call did not originate from System UI" : "", ": ", strM2);
            this.traceMessage = AbstractResolvableFuture$$ExternalSyntheticOutline0.m(z ? "sysui" : "core", ": ", strM2);
        }
    }

    public BinderLogger(FeatureFlags featureFlags) {
        this.featureFlags = featureFlags;
    }

    public final void onTransactEnded(Object obj) {
        if (obj instanceof Integer) {
            Trace.asyncTraceForTrackEnd(4096L, "Blocking Binder Transactions", ((Number) obj).intValue());
        }
    }

    public final Object onTransactStarted(IBinder iBinder, int i) {
        return null;
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        if (Build.IS_USER) {
            return;
        }
        if (((FeatureFlagsClassicDebug) this.featureFlags).isEnabledInternal(Flags.WARN_ON_BLOCKING_BINDER_TRANSACTIONS)) {
            if (DejankUtils.STRICT_MODE_ENABLED) {
                Log.e("SystemUIBinder", "Feature disabled; persist.sysui.strictmode (DejankUtils) and WARN_ON_BLOCKING_BINDER_TRANSACTIONS (BinderLogger) are incompatible");
            } else {
                Binder.setProxyTransactListener(this);
                StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder().detectCustomSlowCalls().penaltyLog().build());
            }
        }
    }

    public final Object onTransactStarted(IBinder iBinder, int i, int i2) {
        BinderTransactionAnalysis binderTransactionAnalysis;
        StackTraceElement stackTraceElement = null;
        if ((i2 & 1) != 0) {
            return null;
        }
        if (ThreadUtils.sMainThread == null) {
            ThreadUtils.sMainThread = Looper.getMainLooper().getThread();
        }
        if (Thread.currentThread() != ThreadUtils.sMainThread) {
            return null;
        }
        StackTraceElement[] stackTrace = new Throwable().getStackTrace();
        if (stackTrace.length < 2) {
            binderTransactionAnalysis = new BinderTransactionAnalysis(false, null, null);
        } else {
            if (stackTrace.length == 0) {
                throw new NoSuchElementException("Array is empty.");
            }
            StackTraceElement stackTraceElement2 = stackTrace[0];
            int length = stackTrace.length;
            int i3 = 1;
            StackTraceElement stackTraceElement3 = stackTraceElement2;
            StackTraceElement stackTraceElement4 = null;
            while (i3 < length) {
                StackTraceElement stackTraceElement5 = stackTrace[i3];
                String className = stackTraceElement3.getClassName();
                if (className != null && className.endsWith("$Stub$Proxy")) {
                    stackTraceElement4 = stackTraceElement3;
                    stackTraceElement = stackTraceElement5;
                }
                String className2 = stackTraceElement5.getClassName();
                if (!Intrinsics.areEqual(className2, BinderLogger.class.getName())) {
                    className2.getClass();
                    if (className2.startsWith("com.android.systemui") || className2.startsWith("com.android.keyguard")) {
                        if (stackTraceElement4 != null) {
                            stackTraceElement3 = stackTraceElement4;
                        }
                        binderTransactionAnalysis = new BinderTransactionAnalysis(true, stackTraceElement5, stackTraceElement3);
                    }
                }
                i3++;
                stackTraceElement3 = stackTraceElement5;
            }
            binderTransactionAnalysis = new BinderTransactionAnalysis(false, stackTraceElement, stackTraceElement4);
        }
        Random.Default.getClass();
        int iNextInt = Random.defaultRandom.nextInt();
        Trace.asyncTraceForTrackBegin(4096L, "Blocking Binder Transactions", binderTransactionAnalysis.traceMessage, iNextInt);
        if (binderTransactionAnalysis.isSystemUi) {
            StrictMode.noteSlowCall(binderTransactionAnalysis.logMessage);
        }
        return Integer.valueOf(iNextInt);
    }
}
