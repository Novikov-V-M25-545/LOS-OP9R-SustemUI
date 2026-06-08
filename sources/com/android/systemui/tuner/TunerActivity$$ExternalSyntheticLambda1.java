package com.android.systemui.tuner;

import com.android.systemui.fragments.FragmentService;
import java.util.Iterator;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class TunerActivity$$ExternalSyntheticLambda1 implements Consumer {
    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i = TunerActivity.$r8$clinit;
        Iterator it = ((FragmentService) obj).mHosts.values().iterator();
        while (it.hasNext()) {
            ((FragmentService.FragmentHostState) it.next()).mFragmentHostManager.mFragments.dispatchDestroy();
        }
    }
}
