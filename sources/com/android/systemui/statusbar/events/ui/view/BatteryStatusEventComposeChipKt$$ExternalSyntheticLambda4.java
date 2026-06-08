package com.android.systemui.statusbar.events.ui.view;

import com.android.systemui.statusbar.pipeline.battery.ui.viewmodel.BatteryViewModel;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class BatteryStatusEventComposeChipKt$$ExternalSyntheticLambda4 implements Function0 {
    public /* synthetic */ boolean f$0;
    public /* synthetic */ int f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return this.f$0 ? EmptyList.INSTANCE : BatteryViewModel.Companion.glyphRepresentation(this.f$1);
    }
}
