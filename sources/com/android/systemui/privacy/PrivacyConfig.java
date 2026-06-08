package com.android.systemui.privacy;

import android.provider.DeviceConfig;
import android.util.IndentingPrintWriter;
import com.android.systemui.Dumpable;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.util.DeviceConfigProxy;
import com.android.systemui.util.DumpUtilsKt;
import com.android.systemui.util.concurrency.DelayableExecutor;
import com.android.systemui.util.concurrency.ExecutorImpl;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class PrivacyConfig implements Dumpable {
    public final List callbacks = new ArrayList();
    public final PrivacyConfig$devicePropertiesChangedListener$1 devicePropertiesChangedListener;
    public boolean mediaProjectionAvailable;
    public boolean micCameraAvailable;
    public final DelayableExecutor uiExecutor;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Companion {
        public /* synthetic */ Companion(int i) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.privacy.PrivacyConfig$addCallback$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ WeakReference $callback;
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ PrivacyConfig this$0;

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            switch (this.$r8$classId) {
                case 0:
                    this.this$0.callbacks.add(this.$callback);
                    break;
                default:
                    List list = this.this$0.callbacks;
                    WeakReference weakReference = this.$callback;
                    PrivacyConfig$removeCallback$1$1 privacyConfig$removeCallback$1$1 = new PrivacyConfig$removeCallback$1$1();
                    privacyConfig$removeCallback$1$1.$callback = weakReference;
                    VarHandle.storeStoreFence();
                    ((ArrayList) list).removeIf(privacyConfig$removeCallback$1$1);
                    break;
            }
        }
    }

    static {
        new Companion(0);
    }

    public PrivacyConfig(DelayableExecutor delayableExecutor, DeviceConfigProxy deviceConfigProxy, DumpManager dumpManager) {
        this.uiExecutor = delayableExecutor;
        deviceConfigProxy.getClass();
        this.micCameraAvailable = DeviceConfig.getBoolean("privacy", "camera_mic_icons_enabled", true);
        this.mediaProjectionAvailable = DeviceConfig.getBoolean("privacy", "media_projection_indicators_enabled", true);
        PrivacyConfig$devicePropertiesChangedListener$1 privacyConfig$devicePropertiesChangedListener$1 = new PrivacyConfig$devicePropertiesChangedListener$1();
        privacyConfig$devicePropertiesChangedListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.devicePropertiesChangedListener = privacyConfig$devicePropertiesChangedListener$1;
        dumpManager.registerNormalDumpable("PrivacyConfig", this);
        DeviceConfig.addOnPropertiesChangedListener("privacy", delayableExecutor, privacyConfig$devicePropertiesChangedListener$1);
    }

    public final void addCallback(Callback callback) {
        WeakReference weakReference = new WeakReference(callback);
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(0);
        anonymousClass1.this$0 = this;
        anonymousClass1.$callback = weakReference;
        VarHandle.storeStoreFence();
        ((ExecutorImpl) this.uiExecutor).execute(anonymousClass1);
    }

    @Override // com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        IndentingPrintWriter indentingPrintWriterAsIndenting = DumpUtilsKt.asIndenting(printWriter);
        indentingPrintWriterAsIndenting.println("PrivacyConfig state:");
        indentingPrintWriterAsIndenting.increaseIndent();
        try {
            indentingPrintWriterAsIndenting.println("micCameraAvailable: " + this.micCameraAvailable);
            indentingPrintWriterAsIndenting.println("locationAvailable: false");
            indentingPrintWriterAsIndenting.println("mediaProjectionAvailable: " + this.mediaProjectionAvailable);
            indentingPrintWriterAsIndenting.println("Callbacks:");
            indentingPrintWriterAsIndenting.increaseIndent();
            try {
                Iterator it = this.callbacks.iterator();
                while (it.hasNext()) {
                    Callback callback = (Callback) ((WeakReference) it.next()).get();
                    if (callback != null) {
                        indentingPrintWriterAsIndenting.println(callback);
                    }
                }
                indentingPrintWriterAsIndenting.decreaseIndent();
                indentingPrintWriterAsIndenting.flush();
            } finally {
                indentingPrintWriterAsIndenting.decreaseIndent();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface Callback {
        default void onFlagMediaProjectionChanged() {
        }

        default void onFlagMicCameraChanged(boolean z) {
        }
    }
}
