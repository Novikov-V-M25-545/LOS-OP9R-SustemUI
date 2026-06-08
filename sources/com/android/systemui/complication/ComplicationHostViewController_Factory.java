package com.android.systemui.complication;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.LifecycleOwner;
import com.android.systemui.common.ui.domain.interactor.ConfigurationInteractor;
import com.android.systemui.complication.ComplicationHostViewController;
import com.android.systemui.dreams.DreamOverlayStateController;
import com.android.systemui.util.settings.SecureSettings;
import com.android.systemui.util.settings.SecureSettingsImpl;
import dagger.internal.Provider;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.HashMap;
import kotlinx.coroutines.CoroutineDispatcher;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class ComplicationHostViewController_Factory implements Provider {
    public static ComplicationHostViewController newInstance(ConstraintLayout constraintLayout, ComplicationLayoutEngine complicationLayoutEngine, DreamOverlayStateController dreamOverlayStateController, LifecycleOwner lifecycleOwner, ComplicationCollectionViewModel complicationCollectionViewModel, SecureSettings secureSettings, ConfigurationInteractor configurationInteractor, CoroutineDispatcher coroutineDispatcher) {
        ComplicationHostViewController complicationHostViewController = new ComplicationHostViewController(constraintLayout);
        complicationHostViewController.mComplications = new HashMap();
        complicationHostViewController.mFlows = new ArrayList();
        ComplicationHostViewController.AnonymousClass1 anonymousClass1 = new ComplicationHostViewController.AnonymousClass1();
        anonymousClass1.this$0 = complicationHostViewController;
        VarHandle.storeStoreFence();
        complicationHostViewController.mComplicationViewModelObserver = anonymousClass1;
        complicationHostViewController.mLayoutEngine = complicationLayoutEngine;
        complicationHostViewController.mLifecycleOwner = lifecycleOwner;
        complicationHostViewController.mComplicationCollectionViewModel = complicationCollectionViewModel;
        complicationHostViewController.mDreamOverlayStateController = dreamOverlayStateController;
        String stringForUser = ((SecureSettingsImpl) secureSettings).getStringForUser(-2, "animator_duration_scale");
        float f = 1.0f;
        if (stringForUser != null) {
            try {
                f = Float.parseFloat(stringForUser);
            } catch (NumberFormatException unused) {
            }
        }
        complicationHostViewController.mIsAnimationEnabled = f != 0.0f;
        complicationHostViewController.mConfigurationInteractor = configurationInteractor;
        complicationHostViewController.mMainDispatcher = coroutineDispatcher;
        VarHandle.storeStoreFence();
        return complicationHostViewController;
    }
}
