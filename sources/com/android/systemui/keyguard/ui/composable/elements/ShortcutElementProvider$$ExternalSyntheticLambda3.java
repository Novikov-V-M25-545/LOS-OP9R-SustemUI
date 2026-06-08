package com.android.systemui.keyguard.ui.composable.elements;

import com.android.systemui.keyguard.ui.binder.KeyguardQuickAffordanceViewBinder;
import com.android.systemui.statusbar.KeyguardIndicationController;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ShortcutElementProvider$$ExternalSyntheticLambda3 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ ShortcutElementProvider$$ExternalSyntheticLambda3(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        Object obj2 = this.f$0;
        switch (i) {
            case 0:
                KeyguardQuickAffordanceViewBinder.AnonymousClass1 anonymousClass1 = (KeyguardQuickAffordanceViewBinder.AnonymousClass1) obj2;
                if (anonymousClass1 != null) {
                    anonymousClass1.destroy();
                }
                break;
            default:
                ((KeyguardIndicationController) obj2).showTransientIndication(((Integer) obj).intValue());
                break;
        }
        return Unit.INSTANCE;
    }
}
