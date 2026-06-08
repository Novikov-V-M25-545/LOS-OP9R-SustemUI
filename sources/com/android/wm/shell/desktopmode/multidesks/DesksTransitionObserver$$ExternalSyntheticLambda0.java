package com.android.wm.shell.desktopmode.multidesks;

import android.util.SparseArray;
import com.android.wm.shell.desktopmode.data.DesktopRepository;
import com.android.wm.shell.desktopmode.data.DesktopRepository$SingleDesktopData$deskByDisplayId$1;
import com.android.wm.shell.desktopmode.multidesks.DeskTransition;
import java.util.ArrayList;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class DesksTransitionObserver$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ DeskTransition.RemoveDisplay f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        DesktopRepository desktopRepository = (DesktopRepository) obj;
        int i = this.f$0.displayId;
        DesktopRepository.MultiDesktopData multiDesktopData = desktopRepository.desktopData;
        Set allDeskIds = desktopRepository.getAllDeskIds();
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : allDeskIds) {
            if (multiDesktopData.getDisplayForDesk(((Number) obj2).intValue()) == i) {
                arrayList.add(obj2);
            }
        }
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj3 = arrayList.get(i2);
            i2++;
            desktopRepository.removeDesk(((Number) obj3).intValue(), true);
        }
        switch (multiDesktopData.$r8$classId) {
            case 0:
                ((SparseArray) multiDesktopData.desktopDisplays).remove(i);
                break;
            default:
                ((DesktopRepository$SingleDesktopData$deskByDisplayId$1) multiDesktopData.desktopDisplays).remove(i);
                break;
        }
        return Unit.INSTANCE;
    }
}
