package com.android.systemui.statusbar.pipeline.mobile.ui.model;

import com.android.systemui.log.table.TableRowLogger;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class DualSimKt$$ExternalSyntheticLambda1 implements Function1 {
    public /* synthetic */ DualSim f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        DualSim dualSim = this.f$0;
        TableRowLogger tableRowLogger = (TableRowLogger) obj;
        tableRowLogger.logChange("isNull", false);
        dualSim.logFull(tableRowLogger);
        return Unit.INSTANCE;
    }
}
