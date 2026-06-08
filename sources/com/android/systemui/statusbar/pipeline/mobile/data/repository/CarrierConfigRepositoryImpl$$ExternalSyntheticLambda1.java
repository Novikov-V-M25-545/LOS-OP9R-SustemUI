package com.android.systemui.statusbar.pipeline.mobile.data.repository;

import android.os.PersistableBundle;
import com.android.systemui.statusbar.pipeline.mobile.data.model.SystemUiCarrierConfig;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class CarrierConfigRepositoryImpl$$ExternalSyntheticLambda1 implements Function0 {
    public /* synthetic */ CarrierConfigRepositoryImpl f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return new SystemUiCarrierConfig((PersistableBundle) this.f$0.defaultConfig$delegate.getValue());
    }
}
