package com.android.systemui.dreams;

import com.android.systemui.complication.Complication;
import com.android.systemui.dreams.DreamOverlayStateController;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DreamOverlayStateController$addComplication$1 implements Runnable {
    public /* synthetic */ Object $complication;
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ DreamOverlayStateController this$0;

    /* JADX INFO: renamed from: com.android.systemui.dreams.DreamOverlayStateController$addComplication$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements Consumer {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        @Override // java.util.function.Consumer
        public final void accept(Object obj) {
            ((DreamOverlayStateController.Callback) obj).onComplicationsChanged();
        }
    }

    public /* synthetic */ DreamOverlayStateController$addComplication$1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                if (this.this$0._complications.add((Complication) this.$complication)) {
                    DreamLogger dreamLogger = this.this$0.logger;
                    String string = ((Complication) this.$complication).toString();
                    dreamLogger.getClass();
                    DreamLogger$$ExternalSyntheticLambda0 dreamLogger$$ExternalSyntheticLambda0 = new DreamLogger$$ExternalSyntheticLambda0(7);
                    LogMessage logMessageObtain = dreamLogger.getBuffer().obtain(dreamLogger.getTag(), LogLevel.DEBUG, dreamLogger$$ExternalSyntheticLambda0, null);
                    logMessageObtain.setStr1(string);
                    dreamLogger.getBuffer().commit(logMessageObtain);
                    DreamOverlayStateController.access$notifyCallbacksLocked(this.this$0, AnonymousClass1.INSTANCE);
                }
                break;
            default:
                DreamOverlayStateController.access$notifyCallbacksLocked(this.this$0, (Consumer) this.$complication);
                break;
        }
    }
}
