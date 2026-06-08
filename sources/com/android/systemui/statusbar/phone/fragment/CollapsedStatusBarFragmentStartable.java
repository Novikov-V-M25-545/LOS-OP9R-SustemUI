package com.android.systemui.statusbar.phone.fragment;

import com.android.app.displaylib.PerDisplayRepository;
import com.android.systemui.CoreStartable;
import com.android.systemui.display.dagger.ReferenceSysUIDisplaySubcomponent;
import com.android.systemui.fragments.FragmentService;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class CollapsedStatusBarFragmentStartable implements CoreStartable {
    public PerDisplayRepository displaySubComponentRepository;
    public FragmentService fragmentService;

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        FragmentService fragmentService = this.fragmentService;
        Object obj = this.displaySubComponentRepository.get(0);
        obj.getClass();
        fragmentService.addFragmentInstantiationProvider(CollapsedStatusBarFragment.class, ((ReferenceSysUIDisplaySubcomponent) obj).getStatusBarFragmentProvider());
    }
}
