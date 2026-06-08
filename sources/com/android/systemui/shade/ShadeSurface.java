package com.android.systemui.shade;

import com.android.systemui.shade.domain.interactor.PanelExpansionInteractor;
import com.android.systemui.shade.domain.interactor.ShadeBackActionInteractor;
import com.android.systemui.shade.domain.interactor.ShadeLockscreenInteractor;
import com.android.systemui.statusbar.notification.headsup.HeadsUpManager;
import com.android.systemui.statusbar.phone.CentralSurfacesImpl;
import com.android.systemui.statusbar.phone.CentralSurfacesImpl$$ExternalSyntheticLambda24;
import com.android.systemui.statusbar.phone.CentralSurfacesImpl$$ExternalSyntheticLambda4;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public interface ShadeSurface extends ShadeViewController, ShadeBackActionInteractor, ShadeLockscreenInteractor, PanelExpansionInteractor {
    void cancelAnimation();

    void cancelPendingCollapse();

    void fadeOut(CentralSurfacesImpl$$ExternalSyntheticLambda4 centralSurfacesImpl$$ExternalSyntheticLambda4);

    void initDependencies(CentralSurfacesImpl centralSurfacesImpl, CentralSurfacesImpl$$ExternalSyntheticLambda24 centralSurfacesImpl$$ExternalSyntheticLambda24, HeadsUpManager headsUpManager);

    void onThemeChanged();

    void resetAlpha();

    void resetTranslation();

    void setBouncerShowing(boolean z);

    void setDozing(boolean z, boolean z2);

    void setImportantForAccessibility(int i);

    void setTouchAndAnimationDisabled(boolean z);

    void updateExpansionAndVisibility();

    void updateResources();
}
