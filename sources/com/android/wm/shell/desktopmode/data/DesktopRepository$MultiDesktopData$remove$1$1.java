package com.android.wm.shell.desktopmode.data;

import java.util.function.Predicate;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DesktopRepository$MultiDesktopData$remove$1$1 implements Predicate {
    public /* synthetic */ int $deskId;

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        return ((Desk) obj).deskId == this.$deskId;
    }
}
