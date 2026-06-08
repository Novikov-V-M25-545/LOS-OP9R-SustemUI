package com.android.keyguard;

import android.app.Presentation;
import android.content.Context;
import android.hardware.devicestate.DeviceState;
import android.hardware.devicestate.DeviceStateManager;
import android.hardware.display.DisplayManager;
import android.media.MediaRouter;
import android.os.Trace;
import android.util.Log;
import android.util.SparseArray;
import android.view.Display;
import android.view.DisplayInfo;
import android.view.WindowManager;
import com.android.systemui.keyguard.KeyguardPresentationCLRefactor;
import com.android.systemui.keyguard.dagger.KeyguardConnectedDisplaysModule$provideConnectedDisplaysPresentation$1;
import com.android.systemui.navigationbar.NavigationBarControllerImpl;
import com.android.systemui.navigationbar.views.NavigationBarView;
import com.android.systemui.settings.DisplayTracker;
import com.android.systemui.settings.DisplayTrackerImpl;
import com.android.systemui.shade.data.repository.ShadeDisplaysRepositoryImpl;
import com.android.systemui.shade.shared.flag.ShadeWindowGoesAround;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.android.systemui.util.kotlin.JavaAdapterKt;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;
import javax.inject.Provider;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.StateFlowImpl;
import lineageos.hardware.LineageHardwareManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class KeyguardDisplayManager {
    public static final boolean DEBUG = KeyguardConstants.DEBUG;
    public final KeyguardConnectedDisplaysModule$provideConnectedDisplaysPresentation$1 mConnectedDisplayKeyguardPresentationFactory;
    public final Context mContext;
    public final DeviceStateHelper mDeviceStateHelper;
    public final DisplayTracker.Callback mDisplayCallback;
    public final DisplayManager mDisplayService;
    public final DisplayTracker mDisplayTracker;
    public final Boolean mIsCentralizedWallpaperPresentationEnabled;
    public final KeyguardStateController mKeyguardStateController;
    public MediaRouter mMediaRouter;
    public final AnonymousClass2 mMediaRouterCallback;
    public final Lazy mNavigationBarControllerLazy;
    public final SparseArray mPresentations;
    public final Provider mShadePositionRepositoryProvider;
    public boolean mShowing;
    public final DisplayInfo mTmpDisplayInfo;

    /* JADX INFO: renamed from: com.android.keyguard.KeyguardDisplayManager$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements DisplayTracker.Callback {
        public /* synthetic */ KeyguardDisplayManager this$0;

        @Override // com.android.systemui.settings.DisplayTracker.Callback
        public final void onDisplayAdded(int i) {
            Trace.beginSection("KeyguardDisplayManager#onDisplayAdded(displayId=" + i + ")");
            KeyguardDisplayManager keyguardDisplayManager = this.this$0;
            Display display = keyguardDisplayManager.mDisplayService.getDisplay(i);
            if (keyguardDisplayManager.mShowing) {
                keyguardDisplayManager.updateNavigationBarVisibility(i, false);
                keyguardDisplayManager.showPresentation(display);
            }
            Trace.endSection();
        }

        @Override // com.android.systemui.settings.DisplayTracker.Callback
        public final void onDisplayRemoved(int i) {
            Presentation presentation;
            Trace.beginSection("KeyguardDisplayManager#onDisplayRemoved(displayId=" + i + ")");
            KeyguardDisplayManager keyguardDisplayManager = this.this$0;
            if (!keyguardDisplayManager.mIsCentralizedWallpaperPresentationEnabled.booleanValue() && (presentation = (Presentation) keyguardDisplayManager.mPresentations.get(i)) != null) {
                presentation.dismiss();
                keyguardDisplayManager.mPresentations.remove(i);
            }
            Trace.endSection();
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class DeviceStateHelper implements DeviceStateManager.DeviceStateCallback {
        public DeviceState mDeviceState;

        public final void onDeviceStateChanged(DeviceState deviceState) {
            this.mDeviceState = deviceState;
        }
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [com.android.keyguard.KeyguardDisplayManager$2] */
    public KeyguardDisplayManager(Context context, Lazy lazy, DisplayTracker displayTracker, Executor executor, Executor executor2, DeviceStateHelper deviceStateHelper, KeyguardStateController keyguardStateController, KeyguardConnectedDisplaysModule$provideConnectedDisplaysPresentation$1 keyguardConnectedDisplaysModule$provideConnectedDisplaysPresentation$1, dagger.internal.Provider provider, CoroutineScope coroutineScope) {
        Boolean bool = Boolean.FALSE;
        this.mMediaRouter = null;
        this.mTmpDisplayInfo = new DisplayInfo();
        this.mPresentations = new SparseArray();
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mDisplayCallback = anonymousClass1;
        this.mMediaRouterCallback = new MediaRouter.SimpleCallback() { // from class: com.android.keyguard.KeyguardDisplayManager.2
            @Override // android.media.MediaRouter.Callback
            public final void onRoutePresentationDisplayChanged(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
                if (KeyguardDisplayManager.DEBUG) {
                    Log.d("KeyguardDisplayManager", "onRoutePresentationDisplayChanged: info=" + routeInfo);
                }
                KeyguardDisplayManager keyguardDisplayManager = KeyguardDisplayManager.this;
                keyguardDisplayManager.updateDisplays(keyguardDisplayManager.mShowing);
            }

            @Override // android.media.MediaRouter.SimpleCallback, android.media.MediaRouter.Callback
            public final void onRouteSelected(MediaRouter mediaRouter, int i, MediaRouter.RouteInfo routeInfo) {
                if (KeyguardDisplayManager.DEBUG) {
                    Log.d("KeyguardDisplayManager", "onRouteSelected: type=" + i + ", info=" + routeInfo);
                }
                KeyguardDisplayManager keyguardDisplayManager = KeyguardDisplayManager.this;
                keyguardDisplayManager.updateDisplays(keyguardDisplayManager.mShowing);
            }

            @Override // android.media.MediaRouter.SimpleCallback, android.media.MediaRouter.Callback
            public final void onRouteUnselected(MediaRouter mediaRouter, int i, MediaRouter.RouteInfo routeInfo) {
                if (KeyguardDisplayManager.DEBUG) {
                    Log.d("KeyguardDisplayManager", "onRouteUnselected: type=" + i + ", info=" + routeInfo);
                }
                KeyguardDisplayManager keyguardDisplayManager = KeyguardDisplayManager.this;
                keyguardDisplayManager.updateDisplays(keyguardDisplayManager.mShowing);
            }
        };
        this.mContext = context;
        this.mNavigationBarControllerLazy = lazy;
        this.mShadePositionRepositoryProvider = provider;
        KeyguardDisplayManager$$ExternalSyntheticLambda0 keyguardDisplayManager$$ExternalSyntheticLambda0 = new KeyguardDisplayManager$$ExternalSyntheticLambda0();
        keyguardDisplayManager$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        executor2.execute(keyguardDisplayManager$$ExternalSyntheticLambda0);
        this.mDisplayService = (DisplayManager) context.getSystemService(DisplayManager.class);
        this.mDisplayTracker = displayTracker;
        ((DisplayTrackerImpl) displayTracker).addDisplayChangeCallback(anonymousClass1, executor);
        this.mDeviceStateHelper = deviceStateHelper;
        this.mKeyguardStateController = keyguardStateController;
        this.mConnectedDisplayKeyguardPresentationFactory = keyguardConnectedDisplaysModule$provideConnectedDisplaysPresentation$1;
        this.mIsCentralizedWallpaperPresentationEnabled = bool;
        if (ShadeWindowGoesAround.FLAG.isTrue()) {
            StateFlowImpl stateFlowImpl = ((ShadeDisplaysRepositoryImpl) provider.get()).displayId;
            KeyguardDisplayManager$$ExternalSyntheticLambda1 keyguardDisplayManager$$ExternalSyntheticLambda1 = new KeyguardDisplayManager$$ExternalSyntheticLambda1();
            keyguardDisplayManager$$ExternalSyntheticLambda1.f$0 = this;
            VarHandle.storeStoreFence();
            JavaAdapterKt.collectFlow(coroutineScope, coroutineScope.getCoroutineContext(), stateFlowImpl, keyguardDisplayManager$$ExternalSyntheticLambda1);
        }
    }

    public final boolean isKeyguardShowable(Display display) {
        DeviceState deviceState;
        if (display == null) {
            Log.i("KeyguardDisplayManager", "Cannot show Keyguard on null display");
            return false;
        }
        if (!ShadeWindowGoesAround.FLAG.isTrue()) {
            int displayId = display.getDisplayId();
            this.mDisplayTracker.getClass();
            if (displayId == 0) {
                Log.i("KeyguardDisplayManager", "Do not show KeyguardPresentation on the default display");
                return false;
            }
        } else if (display.getDisplayId() == ((Integer) ((ShadeDisplaysRepositoryImpl) this.mShadePositionRepositoryProvider.get()).displayId.getValue()).intValue()) {
            Log.i("KeyguardDisplayManager", "Secondary Keyguard presentation not shown on display " + display.getDisplayId() + " because shade window is on it (with the primary keyguard)");
            return false;
        }
        display.getDisplayInfo(this.mTmpDisplayInfo);
        int i = this.mTmpDisplayInfo.flags;
        if ((i & 4) != 0) {
            Log.i("KeyguardDisplayManager", "Do not show KeyguardPresentation on a private display");
            return false;
        }
        if ((i & 512) != 0) {
            Log.i("KeyguardDisplayManager", "Do not show KeyguardPresentation on an unlocked display");
            return false;
        }
        DeviceStateHelper deviceStateHelper = this.mDeviceStateHelper;
        DeviceState deviceState2 = deviceStateHelper.mDeviceState;
        boolean z = ((deviceState2 == null || !deviceState2.hasProperty(17) || (display.getFlags() & LineageHardwareManager.FEATURE_DISPLAY_MODES) == 0) && ((deviceState = deviceStateHelper.mDeviceState) == null || !deviceState.hasProperty(1001) || (display.getFlags() & LineageHardwareManager.FEATURE_DISPLAY_MODES) == 0)) ? false : true;
        if (!((KeyguardStateControllerImpl) this.mKeyguardStateController).mOccluded || !z) {
            return true;
        }
        Log.i("KeyguardDisplayManager", "Do not show KeyguardPresentation when occluded and concurrent or rear display is active");
        return false;
    }

    public final boolean showPresentation(Display display) {
        if (this.mIsCentralizedWallpaperPresentationEnabled.booleanValue() || !isKeyguardShowable(display)) {
            return false;
        }
        Log.i("KeyguardDisplayManager", "Keyguard enabled on display: " + display);
        int displayId = display.getDisplayId();
        if (((Presentation) this.mPresentations.get(displayId)) == null) {
            KeyguardConnectedDisplaysModule$provideConnectedDisplaysPresentation$1 keyguardConnectedDisplaysModule$provideConnectedDisplaysPresentation$1 = this.mConnectedDisplayKeyguardPresentationFactory;
            keyguardConnectedDisplaysModule$provideConnectedDisplaysPresentation$1.getClass();
            Presentation presentationCreate = KeyguardPresentationCLRefactor.FLAG.isTrue() ? keyguardConnectedDisplaysModule$provideConnectedDisplaysPresentation$1.$connectedDisplayConstraintLayoutKeyguardPresentationFactory.create(display) : keyguardConnectedDisplaysModule$provideConnectedDisplaysPresentation$1.$connectedDisplayKeyguardPresentationFactory.create(display);
            KeyguardDisplayManager$$ExternalSyntheticLambda2 keyguardDisplayManager$$ExternalSyntheticLambda2 = new KeyguardDisplayManager$$ExternalSyntheticLambda2();
            keyguardDisplayManager$$ExternalSyntheticLambda2.f$0 = this;
            keyguardDisplayManager$$ExternalSyntheticLambda2.f$1 = presentationCreate;
            keyguardDisplayManager$$ExternalSyntheticLambda2.f$2 = displayId;
            VarHandle.storeStoreFence();
            presentationCreate.setOnDismissListener(keyguardDisplayManager$$ExternalSyntheticLambda2);
            try {
                presentationCreate.show();
            } catch (WindowManager.InvalidDisplayException e) {
                Log.w("KeyguardDisplayManager", "Invalid display:", e);
                presentationCreate = null;
            }
            if (presentationCreate != null) {
                this.mPresentations.append(displayId, presentationCreate);
                return true;
            }
        }
        return false;
    }

    public final void updateDisplays(boolean z) {
        DisplayTracker displayTracker = this.mDisplayTracker;
        if (z) {
            for (Display display : ((DisplayTrackerImpl) displayTracker).displayManager.getDisplays()) {
                updateNavigationBarVisibility(display.getDisplayId(), false);
                showPresentation(display);
            }
            return;
        }
        if (this.mIsCentralizedWallpaperPresentationEnabled.booleanValue()) {
            for (Display display2 : ((DisplayTrackerImpl) displayTracker).displayManager.getDisplays()) {
                updateNavigationBarVisibility(display2.getDisplayId(), true);
            }
            return;
        }
        this.mPresentations.size();
        for (int size = this.mPresentations.size() - 1; size >= 0; size--) {
            updateNavigationBarVisibility(this.mPresentations.keyAt(size), true);
            ((Presentation) this.mPresentations.valueAt(size)).dismiss();
        }
        this.mPresentations.clear();
    }

    public final void updateNavigationBarVisibility(int i, boolean z) {
        NavigationBarView navigationBarView;
        this.mDisplayTracker.getClass();
        if (i == 0 || (navigationBarView = ((NavigationBarControllerImpl) this.mNavigationBarControllerLazy.get()).getNavigationBarView(i)) == null) {
            return;
        }
        if (z) {
            navigationBarView.getRootView().setVisibility(0);
        } else {
            navigationBarView.getRootView().setVisibility(8);
        }
    }
}
