package com.android.wm.shell.desktopmode.data;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class DesktopRepository$$ExternalSyntheticLambda7 implements Function2 {
    public /* synthetic */ Integer f$0;
    public /* synthetic */ DesktopRepository f$1;
    public /* synthetic */ int f$2;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Integer num = this.f$0;
        DesktopRepository desktopRepository = this.f$1;
        int i = this.f$2;
        ((Integer) obj).intValue();
        Desk desk = (Desk) obj2;
        int i2 = desk.deskId;
        if (num == null || i2 != num.intValue()) {
            desktopRepository.removeVisibleTaskFromDesk(desk.deskId, i);
        }
        return Unit.INSTANCE;
    }
}
