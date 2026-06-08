package androidx.compose.foundation.text;

import androidx.compose.foundation.text.input.internal.AndroidLegacyPlatformTextInputServiceAdapter;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.SharedFlowImpl;
import kotlinx.coroutines.flow.SharedFlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class CoreTextFieldKt$$ExternalSyntheticLambda11 implements Function0 {
    public /* synthetic */ boolean f$0;
    public /* synthetic */ AndroidLegacyPlatformTextInputServiceAdapter f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        boolean z = this.f$0;
        AndroidLegacyPlatformTextInputServiceAdapter androidLegacyPlatformTextInputServiceAdapter = this.f$1;
        Unit unit = Unit.INSTANCE;
        if (z) {
            SharedFlowImpl sharedFlowImplMutableSharedFlow$default = androidLegacyPlatformTextInputServiceAdapter.backingStylusHandwritingTrigger;
            if (sharedFlowImplMutableSharedFlow$default == null) {
                sharedFlowImplMutableSharedFlow$default = SharedFlowKt.MutableSharedFlow$default(1, 0, BufferOverflow.DROP_LATEST, 2);
                androidLegacyPlatformTextInputServiceAdapter.backingStylusHandwritingTrigger = sharedFlowImplMutableSharedFlow$default;
            }
            sharedFlowImplMutableSharedFlow$default.tryEmit(unit);
        }
        return unit;
    }
}
