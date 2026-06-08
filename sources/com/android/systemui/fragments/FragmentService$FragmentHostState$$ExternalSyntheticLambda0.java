package com.android.systemui.fragments;

import android.content.res.Configuration;
import com.android.systemui.fragments.FragmentService;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class FragmentService$FragmentHostState$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ FragmentService.FragmentHostState f$0;
    public /* synthetic */ Configuration f$1;

    @Override // java.lang.Runnable
    public final void run() {
        FragmentService.FragmentHostState fragmentHostState = this.f$0;
        Configuration configuration = this.f$1;
        FragmentHostManager fragmentHostManager = fragmentHostState.mFragmentHostManager;
        if (fragmentHostManager.mConfigChanges.applyNewConfig(fragmentHostManager.mContext.getResources())) {
            fragmentHostManager.reloadFragments();
        } else {
            fragmentHostManager.mFragments.dispatchConfigurationChanged(configuration);
        }
    }
}
