package com.android.systemui.statusbar.policy.ui.dialog;

import com.android.systemui.qs.QSEvents;
import com.android.systemui.qs.tiles.dialog.QSEnableDndDialogMetricsLogger;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ModesDialogDelegate$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ ModesDialogDelegate$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                QSEnableDndDialogMetricsLogger qSEnableDndDialogMetricsLogger = new QSEnableDndDialogMetricsLogger(((ModesDialogDelegate) obj).context);
                qSEnableDndDialogMetricsLogger.mUiEventLogger = QSEvents.qsUiEventsLogger;
                VarHandle.storeStoreFence();
                return qSEnableDndDialogMetricsLogger;
            default:
                ((SystemUIDialog) obj).dismiss();
                return Unit.INSTANCE;
        }
    }
}
