package com.android.systemui.statusbar.notification.headsup;

import com.android.systemui.statusbar.notification.headsup.HeadsUpManagerImpl;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class AvalancheController$$ExternalSyntheticLambda1 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ AvalancheController f$0;

    public /* synthetic */ AvalancheController$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                this.f$0.getClass();
                break;
        }
        return AvalancheController.getKey((HeadsUpManagerImpl.HeadsUpEntry) obj);
    }
}
