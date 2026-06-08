package com.android.systemui.util.composable.kairos;

import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.SnapshotStateKt;
import com.android.systemui.kairos.StateInit;
import com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.StackedMobileIconViewModelKairos;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class HydratedComposeStateOfKt {
    public static final ParcelableSnapshotMutableState hydratedComposeStateOf(StackedMobileIconViewModelKairos stackedMobileIconViewModelKairos, String str, StateInit stateInit, Object obj) {
        ParcelableSnapshotMutableState parcelableSnapshotMutableStateMutableStateOf$default = SnapshotStateKt.mutableStateOf$default(obj);
        HydratedComposeStateOfKt$$ExternalSyntheticLambda0 hydratedComposeStateOfKt$$ExternalSyntheticLambda0 = new HydratedComposeStateOfKt$$ExternalSyntheticLambda0();
        hydratedComposeStateOfKt$$ExternalSyntheticLambda0.f$0 = stateInit;
        hydratedComposeStateOfKt$$ExternalSyntheticLambda0.f$1 = str;
        hydratedComposeStateOfKt$$ExternalSyntheticLambda0.f$2 = parcelableSnapshotMutableStateMutableStateOf$default;
        VarHandle.storeStoreFence();
        stackedMobileIconViewModelKairos.$$delegate_0.onActivated(hydratedComposeStateOfKt$$ExternalSyntheticLambda0);
        return parcelableSnapshotMutableStateMutableStateOf$default;
    }
}
