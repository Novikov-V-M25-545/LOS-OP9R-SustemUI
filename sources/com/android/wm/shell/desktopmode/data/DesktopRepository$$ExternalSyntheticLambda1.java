package com.android.wm.shell.desktopmode.data;

import java.util.NoSuchElementException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class DesktopRepository$$ExternalSyntheticLambda1 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ DesktopRepository$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                return Integer.valueOf(((Desk) obj).deskId);
            case 1:
                return ((Desk) obj).deepCopy();
            case 2:
                return Integer.valueOf(((Desk) obj).deskId);
            case 3:
                return Boolean.valueOf(((DesktopDisplay) obj).activeDeskId != null);
            case 4:
                DesktopDisplay desktopDisplay = (DesktopDisplay) obj;
                Object obj2 = null;
                boolean z = false;
                for (Object obj3 : desktopDisplay.orderedDesks) {
                    int i = ((Desk) obj3).deskId;
                    Integer num = desktopDisplay.activeDeskId;
                    if (num != null && i == num.intValue()) {
                        if (z) {
                            throw new IllegalArgumentException("Collection contains more than one matching element.");
                        }
                        z = true;
                        obj2 = obj3;
                    }
                }
                if (z) {
                    return (Desk) obj2;
                }
                throw new NoSuchElementException("Collection contains no element matching the predicate.");
            case 5:
                return CollectionsKt.asSequence(((DesktopDisplay) obj).orderedDesks);
            default:
                return CollectionsKt.asSequence(((DesktopDisplay) obj).orderedDesks);
        }
    }
}
