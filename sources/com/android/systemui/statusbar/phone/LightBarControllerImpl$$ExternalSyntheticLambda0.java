package com.android.systemui.statusbar.phone;

import com.android.internal.view.AppearanceRegion;
import com.android.systemui.statusbar.data.model.StatusBarAppearance;
import com.android.systemui.statusbar.layout.BoundsPair;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class LightBarControllerImpl$$ExternalSyntheticLambda0 implements Consumer {
    public /* synthetic */ LightBarControllerImpl f$0;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        LightBarControllerImpl lightBarControllerImpl = this.f$0;
        StatusBarAppearance statusBarAppearance = (StatusBarAppearance) obj;
        lightBarControllerImpl.getClass();
        if (statusBarAppearance == null) {
            return;
        }
        BoundsPair boundsPair = statusBarAppearance.bounds;
        int transitionModeInt = statusBarAppearance.mode.toTransitionModeInt();
        boolean z = lightBarControllerImpl.mStatusBarMode != transitionModeInt;
        lightBarControllerImpl.mStatusBarMode = transitionModeInt;
        boolean z2 = !lightBarControllerImpl.mStatusBarBounds.equals(boundsPair);
        lightBarControllerImpl.mStatusBarBounds = boundsPair;
        lightBarControllerImpl.onStatusBarAppearanceChanged((AppearanceRegion[]) statusBarAppearance.appearanceRegions.toArray(new AppearanceRegion[0]), z, z2, statusBarAppearance.navbarColorManagedByIme);
    }
}
