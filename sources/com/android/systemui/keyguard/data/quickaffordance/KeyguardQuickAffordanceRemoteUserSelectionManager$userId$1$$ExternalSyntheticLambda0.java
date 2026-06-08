package com.android.systemui.keyguard.data.quickaffordance;

import com.android.systemui.settings.UserTrackerImpl;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class KeyguardQuickAffordanceRemoteUserSelectionManager$userId$1$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ KeyguardQuickAffordanceRemoteUserSelectionManager f$0;
    public /* synthetic */ KeyguardQuickAffordanceRemoteUserSelectionManager$userId$1$callback$1 f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        KeyguardQuickAffordanceRemoteUserSelectionManager keyguardQuickAffordanceRemoteUserSelectionManager = this.f$0;
        ((UserTrackerImpl) keyguardQuickAffordanceRemoteUserSelectionManager.userTracker).removeCallback(this.f$1);
        return Unit.INSTANCE;
    }
}
