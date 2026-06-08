package com.android.systemui.dreams;

import com.android.systemui.dreams.DreamOverlayStateController;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DreamOverlayStateController$shouldShowComplications$1 implements Runnable {
    public /* synthetic */ boolean $shouldShowComplications;
    public /* synthetic */ DreamOverlayStateController this$0;

    /* JADX INFO: renamed from: com.android.systemui.dreams.DreamOverlayStateController$shouldShowComplications$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements Consumer {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        @Override // java.util.function.Consumer
        public final void accept(Object obj) {
            ((DreamOverlayStateController.Callback) obj).onAvailableComplicationTypesChanged();
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        DreamLogger dreamLogger = this.this$0.logger;
        boolean z = this.$shouldShowComplications;
        dreamLogger.getClass();
        DreamLogger$$ExternalSyntheticLambda0 dreamLogger$$ExternalSyntheticLambda0 = new DreamLogger$$ExternalSyntheticLambda0(1);
        LogMessage logMessageObtain = dreamLogger.getBuffer().obtain(dreamLogger.getTag(), LogLevel.DEBUG, dreamLogger$$ExternalSyntheticLambda0, null);
        logMessageObtain.setBool1(z);
        dreamLogger.getBuffer().commit(logMessageObtain);
        DreamOverlayStateController dreamOverlayStateController = this.this$0;
        dreamOverlayStateController._shouldShowComplications = this.$shouldShowComplications;
        DreamOverlayStateController.access$notifyCallbacksLocked(dreamOverlayStateController, AnonymousClass1.INSTANCE);
    }
}
