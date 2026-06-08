package com.android.systemui.navigationbar.gestural;

import com.android.internal.view.AppearanceRegion;
import com.android.systemui.statusbar.phone.LightBarControllerImpl;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class EdgeBackGestureHandler$$ExternalSyntheticLambda16 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ EdgeBackGestureHandler f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ EdgeBackGestureHandler$$ExternalSyntheticLambda16(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                EdgeBackGestureHandler edgeBackGestureHandler = this.f$0;
                Executor executor = (Executor) this.f$1;
                edgeBackGestureHandler.getClass();
                EdgeBackGestureHandler$$ExternalSyntheticLambda0 edgeBackGestureHandler$$ExternalSyntheticLambda0 = new EdgeBackGestureHandler$$ExternalSyntheticLambda0(3);
                edgeBackGestureHandler$$ExternalSyntheticLambda0.f$0 = edgeBackGestureHandler;
                VarHandle.storeStoreFence();
                executor.execute(edgeBackGestureHandler$$ExternalSyntheticLambda0);
                break;
            default:
                EdgeBackGestureHandler edgeBackGestureHandler2 = this.f$0;
                AppearanceRegion appearanceRegion = (AppearanceRegion) this.f$1;
                LightBarControllerImpl lightBarControllerImpl = (LightBarControllerImpl) edgeBackGestureHandler2.mLightBarControllerProvider.get();
                int i = 0;
                if (appearanceRegion == null) {
                    lightBarControllerImpl.mIsCustomizingForBackNav = false;
                    lightBarControllerImpl.updateStatus(lightBarControllerImpl.mAppearanceRegions);
                } else {
                    lightBarControllerImpl.getClass();
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(appearanceRegion);
                    while (true) {
                        AppearanceRegion[] appearanceRegionArr = lightBarControllerImpl.mAppearanceRegions;
                        if (i >= appearanceRegionArr.length) {
                            lightBarControllerImpl.updateStatus((AppearanceRegion[]) arrayList.toArray(new AppearanceRegion[arrayList.size()]));
                            lightBarControllerImpl.mIsCustomizingForBackNav = true;
                        } else {
                            AppearanceRegion appearanceRegion2 = appearanceRegionArr[i];
                            if (!appearanceRegion.getBounds().contains(appearanceRegion2.getBounds())) {
                                arrayList.add(appearanceRegion2);
                            }
                            i++;
                        }
                    }
                }
                break;
        }
    }
}
