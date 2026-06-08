package com.android.systemui.decor;

import android.content.Context;
import android.util.Log;
import android.view.Display;
import android.view.DisplayCutout;
import android.view.DisplayInfo;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.systemui.biometrics.AuthController;
import com.android.systemui.biometrics.data.repository.FacePropertyRepositoryImpl;
import com.android.systemui.keyguard.domain.interactor.KeyguardInteractor;
import com.android.systemui.log.ScreenDecorationsLogger;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.shade.domain.interactor.ShadeInteractor;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import kotlin.collections.EmptyList;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class FaceScanningProviderFactoryImpl implements DecorProviderFactory {
    public AuthController authController;
    public Context context;
    public Display display;
    public DisplayInfo displayInfo;
    public FacePropertyRepositoryImpl facePropertyRepository;
    public KeyguardInteractor keyguardInteractor;
    public KeyguardUpdateMonitor keyguardUpdateMonitor;
    public ScreenDecorationsLogger logger;
    public Executor mainExecutor;
    public ShadeInteractor shadeInteractor;
    public StatusBarStateController statusBarStateController;

    @Override // com.android.systemui.decor.DecorProviderFactory
    public final boolean getHasProviders() {
        if (this.facePropertyRepository.sensorLocation.$$delegate_0.getValue() == null) {
            return false;
        }
        Display display = this.display;
        if (display != null) {
            display.getDisplayInfo(this.displayInfo);
        } else {
            Log.w("FaceScanningProvider", "display is null, can't update displayInfo");
        }
        return DisplayCutout.getFillBuiltInDisplayCutout(this.context.getResources(), this.displayInfo.uniqueId);
    }

    @Override // com.android.systemui.decor.DecorProviderFactory
    public final List getProviders() {
        if (!getHasProviders()) {
            return EmptyList.INSTANCE;
        }
        ArrayList arrayList = new ArrayList();
        DisplayCutout displayCutout = this.displayInfo.displayCutout;
        if (displayCutout != null) {
            Iterator it = FaceScanningProviderFactoryKt.getBoundBaseOnCurrentRotation(displayCutout).iterator();
            while (it.hasNext()) {
                int iBaseOnRotation0 = FaceScanningProviderFactoryKt.baseOnRotation0(((Number) it.next()).intValue(), this.displayInfo.rotation);
                AuthController authController = this.authController;
                StatusBarStateController statusBarStateController = this.statusBarStateController;
                KeyguardUpdateMonitor keyguardUpdateMonitor = this.keyguardUpdateMonitor;
                ScreenDecorationsLogger screenDecorationsLogger = this.logger;
                FacePropertyRepositoryImpl facePropertyRepositoryImpl = this.facePropertyRepository;
                KeyguardInteractor keyguardInteractor = this.keyguardInteractor;
                ShadeInteractor shadeInteractor = this.shadeInteractor;
                FaceScanningOverlayProviderImpl faceScanningOverlayProviderImpl = new FaceScanningOverlayProviderImpl();
                faceScanningOverlayProviderImpl.alignedBound = iBaseOnRotation0;
                faceScanningOverlayProviderImpl.authController = authController;
                faceScanningOverlayProviderImpl.statusBarStateController = statusBarStateController;
                faceScanningOverlayProviderImpl.keyguardUpdateMonitor = keyguardUpdateMonitor;
                faceScanningOverlayProviderImpl.logger = screenDecorationsLogger;
                faceScanningOverlayProviderImpl.facePropertyRepository = facePropertyRepositoryImpl;
                faceScanningOverlayProviderImpl.keyguardInteractor = keyguardInteractor;
                faceScanningOverlayProviderImpl.shadeInteractor = shadeInteractor;
                faceScanningOverlayProviderImpl.viewId = R.id.face_scanning_anim;
                VarHandle.storeStoreFence();
                arrayList.add(faceScanningOverlayProviderImpl);
            }
        }
        return arrayList;
    }
}
