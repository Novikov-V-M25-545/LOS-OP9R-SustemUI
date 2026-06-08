package com.android.systemui.statusbar.phone;

import com.android.systemui.fragments.FragmentHostManager;
import com.android.systemui.plugins.qs.QS;
import com.android.systemui.qs.composefragment.QSFragmentCompose;
import java.util.function.Supplier;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class CentralSurfacesImpl$$ExternalSyntheticLambda25 implements Supplier {
    public /* synthetic */ CentralSurfacesImpl f$0;

    @Override // java.util.function.Supplier
    public final Object get() {
        CentralSurfacesImpl centralSurfacesImpl = this.f$0;
        centralSurfacesImpl.getClass();
        FragmentHostManager fragmentHostManager = centralSurfacesImpl.mFragmentService.getFragmentHostManager(centralSurfacesImpl.getNotificationShadeWindowViewController().mView);
        return (QS) fragmentHostManager.mPlugins.instantiate(fragmentHostManager.mContext, QSFragmentCompose.class.getName(), null);
    }
}
