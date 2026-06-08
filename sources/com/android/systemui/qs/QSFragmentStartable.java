package com.android.systemui.qs;

import com.android.systemui.CoreStartable;
import com.android.systemui.fragments.FragmentService;
import com.android.systemui.qs.composefragment.QSFragmentCompose;
import javax.inject.Provider;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class QSFragmentStartable implements CoreStartable {
    public final FragmentService fragmentService;
    public final Provider qsFragmentComposeProvider;
    public final Provider qsFragmentLegacyProvider;

    public QSFragmentStartable(FragmentService fragmentService, dagger.internal.Provider provider, dagger.internal.Provider provider2) {
        this.fragmentService = fragmentService;
        this.qsFragmentLegacyProvider = provider;
        this.qsFragmentComposeProvider = provider2;
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        Provider provider = this.qsFragmentLegacyProvider;
        FragmentService fragmentService = this.fragmentService;
        fragmentService.addFragmentInstantiationProvider(QSFragmentLegacy.class, provider);
        fragmentService.addFragmentInstantiationProvider(QSFragmentCompose.class, this.qsFragmentComposeProvider);
    }
}
