package com.android.systemui.statusbar.pipeline.mobile.ui.model;

import com.android.systemui.statusbar.pipeline.mobile.domain.model.SignalIconModel;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class DualSimKt {
    public static final DualSim tryParseDualSim(List list) {
        Iterator it = list.iterator();
        Pair pair = null;
        Pair pair2 = null;
        while (true) {
            if (it.hasNext()) {
                Pair pair3 = (Pair) it.next();
                int iIntValue = ((Number) pair3.component1()).intValue();
                SignalIconModel signalIconModel = (SignalIconModel) pair3.component2();
                if (signalIconModel instanceof SignalIconModel.Cellular) {
                    if (pair != null) {
                        if (pair2 != null) {
                            break;
                        }
                        pair2 = new Pair(Integer.valueOf(iIntValue), signalIconModel);
                    } else {
                        pair = new Pair(Integer.valueOf(iIntValue), signalIconModel);
                    }
                }
            } else if (pair != null && pair2 != null) {
                int iIntValue2 = ((Number) pair.getFirst()).intValue();
                SignalIconModel.Cellular cellular = (SignalIconModel.Cellular) pair.getSecond();
                int iIntValue3 = ((Number) pair2.getFirst()).intValue();
                SignalIconModel.Cellular cellular2 = (SignalIconModel.Cellular) pair2.getSecond();
                DualSim dualSim = new DualSim();
                dualSim.primarySubId = iIntValue2;
                dualSim.secondarySubId = iIntValue3;
                dualSim.primary = cellular;
                dualSim.secondary = cellular2;
                VarHandle.storeStoreFence();
                return dualSim;
            }
        }
        return null;
    }
}
