package com.android.systemui.statusbar.notification.row;

import com.android.systemui.statusbar.notification.row.data.repository.BundleRepository;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class BundleHeaderGutsContent$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ NotificationMenuRow$$ExternalSyntheticLambda2 f$0;
    public /* synthetic */ BundleRepository f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        this.f$0.invoke(Integer.valueOf(this.f$1.bundleType), Boolean.FALSE);
        return Unit.INSTANCE;
    }
}
