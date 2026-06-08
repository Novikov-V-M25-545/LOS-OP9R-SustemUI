package com.android.wm.shell.desktopmode;

import java.util.Collections;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class DesktopDisplayEventHandler$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ DesktopDisplayEventHandler$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        Object obj2 = this.f$0;
        switch (i) {
            case 0:
                DesktopDisplayEventHandler desktopDisplayEventHandler = (DesktopDisplayEventHandler) obj2;
                Integer num = (Integer) obj;
                int iIntValue = num.intValue();
                boolean zIsKeyguardLocked = desktopDisplayEventHandler.keyguardManager.isKeyguardLocked();
                DesktopDisplayEventHandler.logV$2("displayAreaChanged in displayId=%d, keyguardLocked=%b", num, Boolean.valueOf(zIsKeyguardLocked));
                if (!desktopDisplayEventHandler.handlePotentialReconnect(iIntValue) && !zIsKeyguardLocked) {
                    desktopDisplayEventHandler.createDefaultDesksIfNeeded(Collections.singletonList(num), null);
                }
                return Unit.INSTANCE;
            default:
                Integer num2 = (Integer) obj;
                num2.intValue();
                return Boolean.valueOf(((List) obj2).contains(num2));
        }
    }
}
