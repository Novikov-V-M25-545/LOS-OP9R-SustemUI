package com.android.systemui.wallet.util;

import android.service.quickaccesswallet.WalletCard;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class WalletCardUtilsKt {
    public static final List getPaymentCards(List list) {
        if (list != null && list.isEmpty()) {
            return list;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (((WalletCard) it.next()).getCardType() != 0) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    if (((WalletCard) obj).getCardType() == 1) {
                        arrayList.add(obj);
                    }
                }
                return arrayList;
            }
        }
        return list;
    }
}
