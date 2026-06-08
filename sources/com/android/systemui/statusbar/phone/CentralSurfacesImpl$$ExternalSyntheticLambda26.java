package com.android.systemui.statusbar.phone;

import android.app.Fragment;
import com.android.systemui.fragments.FragmentHostManager;
import com.android.systemui.plugins.qs.QS;
import com.android.systemui.qs.QSFragmentLegacy;
import com.android.systemui.qs.QSImpl;
import com.android.systemui.settings.brightness.BrightnessMirrorHandler;
import com.android.systemui.settings.brightness.BrightnessMirrorHandler$brightnessMirrorListener$1;
import com.android.systemui.statusbar.policy.BrightnessMirrorController;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class CentralSurfacesImpl$$ExternalSyntheticLambda26 implements FragmentHostManager.FragmentListener {
    public /* synthetic */ CentralSurfacesImpl f$0;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.android.systemui.fragments.FragmentHostManager.FragmentListener
    public final void onFragmentViewCreated(Fragment fragment) {
        CentralSurfacesImpl centralSurfacesImpl = this.f$0;
        QS qs = (QS) fragment;
        if (qs instanceof QSFragmentLegacy) {
            QSImpl qSImpl = ((QSFragmentLegacy) qs).mQsImpl;
            centralSurfacesImpl.mQSPanelController = qSImpl != null ? qSImpl.mQSPanelController : null;
            BrightnessMirrorController brightnessMirrorController = centralSurfacesImpl.mBrightnessMirrorController;
            if (qSImpl != null) {
                BrightnessMirrorHandler brightnessMirrorHandler = qSImpl.mQSPanelController.mBrightnessMirrorHandler;
                BrightnessMirrorHandler$brightnessMirrorListener$1 brightnessMirrorHandler$brightnessMirrorListener$1 = brightnessMirrorHandler.brightnessMirrorListener;
                BrightnessMirrorController brightnessMirrorController2 = brightnessMirrorHandler.mirrorController;
                if (brightnessMirrorController2 != null) {
                    brightnessMirrorController2.removeCallback(brightnessMirrorHandler$brightnessMirrorListener$1);
                }
                brightnessMirrorHandler.mirrorController = brightnessMirrorController;
                if (brightnessMirrorController != null) {
                    brightnessMirrorController.addCallback(brightnessMirrorHandler$brightnessMirrorListener$1);
                }
                brightnessMirrorHandler.updateBrightnessMirror();
            }
        }
    }
}
