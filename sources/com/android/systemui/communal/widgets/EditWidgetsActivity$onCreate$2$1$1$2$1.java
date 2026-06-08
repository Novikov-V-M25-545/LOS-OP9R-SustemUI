package com.android.systemui.communal.widgets;

import androidx.lifecycle.LifecycleKt;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final /* synthetic */ class EditWidgetsActivity$onCreate$2$1$1$2$1 extends FunctionReferenceImpl implements Function0 {
    @Override // kotlin.jvm.functions.Function0
    public final /* bridge */ /* synthetic */ Object invoke() {
        invoke$6();
        return Unit.INSTANCE;
    }

    public final void invoke$6() {
        EditWidgetsActivity editWidgetsActivity = (EditWidgetsActivity) this.receiver;
        int i = EditWidgetsActivity.$r8$clinit;
        CoroutineTracingKt.launchTraced$default(LifecycleKt.getCoroutineScope(editWidgetsActivity.lifecycleRegistry), null, null, null, new EditWidgetsActivity$onEditDone$1(editWidgetsActivity, null), 7);
    }
}
