package com.android.systemui.statusbar.phone;

import android.util.Log;
import android.view.InsetsFlags;
import android.view.ViewDebug;
import com.android.internal.view.AppearanceRegion;
import com.android.keyguard.logging.BiometricUnlockLogger$$ExternalSyntheticOutline0;
import com.android.systemui.CoreStartable;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.navigationbar.NavigationModeController;
import com.android.systemui.shared.system.QuickStepContract;
import com.android.systemui.statusbar.data.repository.StatusBarModePerDisplayRepository;
import com.android.systemui.statusbar.data.repository.StatusBarModePerDisplayRepositoryImpl;
import com.android.systemui.statusbar.layout.BoundsPair;
import com.android.systemui.statusbar.policy.BatteryController;
import com.android.systemui.statusbar.policy.BatteryControllerImpl;
import com.android.systemui.util.kotlin.JavaAdapterKt;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.ReadonlyStateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class LightBarControllerImpl implements BatteryController.BatteryStateChangeCallback, NavigationModeController.ModeChangedListener, CoreStartable {
    public static final boolean DEBUG_LOGS = Log.isLoggable("LightBarController", 3);
    public int mAppearance;
    public AppearanceRegion[] mAppearanceRegions;
    public BatteryController mBatteryController;
    public BiometricUnlockController mBiometricUnlockController;
    public boolean mBouncerVisible;
    public CoroutineScope mCoroutineScope;
    public boolean mDirectReplying;
    public DumpManager mDumpManager;
    public String mDumpableName;
    public boolean mForceDarkForScrim;
    public boolean mForceLightForScrim;
    public boolean mGlobalActionsVisible;
    public boolean mHasLightNavigationBar;
    public boolean mIsCustomizingForBackNav;
    public String mLastNavigationBarAppearanceChangedLog;
    public String mLastSetScrimStateLog;
    public StringBuilder mLogStringBuilder;
    public CoroutineContext mMainContext;
    public NavigationModeController mNavModeController;
    public boolean mNavbarColorManagedByIme;
    public LightBarTransitionsController mNavigationBarController;
    public int mNavigationBarMode;
    public boolean mNavigationLight;
    public int mNavigationMode;
    public boolean mQsCustomizing;
    public boolean mQsExpanded;
    public BoundsPair mStatusBarBounds;
    public SysuiDarkIconDispatcher mStatusBarIconController;
    public int mStatusBarMode;
    public StatusBarModePerDisplayRepository mStatusBarModeRepository;

    public static boolean isLight(int i, int i2, int i3) {
        return (i2 == 0 || i2 == 6) && ((i & i3) != 0);
    }

    public final boolean animateChange() {
        int i = this.mBiometricUnlockController.mMode;
        return (i == 2 || i == 1) ? false : true;
    }

    @Override // com.android.systemui.statusbar.policy.BatteryController.BatteryStateChangeCallback, com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        printWriter.println("LightBarController: ");
        printWriter.print(" mAppearance=");
        printWriter.println(ViewDebug.flagsToString(InsetsFlags.class, "appearance", this.mAppearance));
        int length = this.mAppearanceRegions.length;
        for (int i = 0; i < length; i++) {
            boolean zIsLight = isLight(this.mAppearanceRegions[i].getAppearance(), this.mStatusBarMode, 8);
            printWriter.print(" stack #");
            printWriter.print(i);
            printWriter.print(": ");
            printWriter.print(this.mAppearanceRegions[i].toString());
            printWriter.print(" isLight=");
            printWriter.println(zIsLight);
        }
        printWriter.print(" mNavigationLight=");
        printWriter.println(this.mNavigationLight);
        printWriter.print(" mHasLightNavigationBar=");
        printWriter.println(this.mHasLightNavigationBar);
        printWriter.println();
        printWriter.print(" mStatusBarMode=");
        printWriter.print(this.mStatusBarMode);
        printWriter.print(" mNavigationBarMode=");
        printWriter.println(this.mNavigationBarMode);
        printWriter.println();
        printWriter.print(" mForceDarkForScrim=");
        printWriter.println(this.mForceDarkForScrim);
        printWriter.print(" mForceLightForScrim=");
        printWriter.println(this.mForceLightForScrim);
        printWriter.println();
        printWriter.print(" mQsCustomizing=");
        printWriter.println(this.mQsCustomizing);
        printWriter.print(" mQsExpanded=");
        printWriter.println(this.mQsExpanded);
        printWriter.print(" mBouncerVisible=");
        printWriter.println(this.mBouncerVisible);
        printWriter.print(" mGlobalActionsVisible=");
        printWriter.println(this.mGlobalActionsVisible);
        printWriter.print(" mDirectReplying=");
        printWriter.println(this.mDirectReplying);
        printWriter.print(" mNavbarColorManagedByIme=");
        printWriter.println(this.mNavbarColorManagedByIme);
        printWriter.println();
        printWriter.println(" Recent Calculation Logs:");
        printWriter.print("   ");
        printWriter.println(this.mLastSetScrimStateLog);
        printWriter.print("   ");
        printWriter.println(this.mLastNavigationBarAppearanceChangedLog);
        printWriter.println();
        LightBarTransitionsController lightBarTransitionsController = ((DarkIconDispatcherImpl) this.mStatusBarIconController).mTransitionsController;
        if (lightBarTransitionsController != null) {
            printWriter.println(" StatusBarTransitionsController:");
            lightBarTransitionsController.dump(printWriter, strArr);
            printWriter.println();
        }
        if (this.mNavigationBarController != null) {
            printWriter.println(" NavigationBarTransitionsController:");
            this.mNavigationBarController.dump(printWriter, strArr);
            printWriter.println();
        }
    }

    public final void onNavigationBarAppearanceChanged(int i, int i2, boolean z, boolean z2) {
        if (((this.mAppearance ^ i) & 16) != 0 || z) {
            boolean z3 = this.mNavigationLight;
            boolean zIsLight = isLight(i, i2, 16);
            this.mHasLightNavigationBar = zIsLight;
            boolean z4 = this.mDirectReplying && this.mNavbarColorManagedByIme;
            boolean z5 = this.mForceDarkForScrim && !z4;
            boolean z6 = this.mForceLightForScrim && !z4;
            boolean z7 = (this.mQsCustomizing || this.mQsExpanded) && !this.mBouncerVisible;
            boolean z8 = z7 || this.mGlobalActionsVisible;
            this.mNavigationLight = ((zIsLight && !z5) || z6) && !z8;
            if (this.mLogStringBuilder == null) {
                this.mLogStringBuilder = new StringBuilder();
            }
            this.mLogStringBuilder.setLength(0);
            StringBuilder sb = this.mLogStringBuilder;
            sb.append("onNavigationBarAppearanceChanged()");
            sb.append(" appearance=");
            sb.append(i);
            sb.append(" nbModeChanged=");
            sb.append(z);
            sb.append(" navigationBarMode=");
            sb.append(i2);
            sb.append(" navbarColorManagedByIme=");
            sb.append(z2);
            sb.append(" mHasLightNavigationBar=");
            BiometricUnlockLogger$$ExternalSyntheticOutline0.m(" ignoreScrimForce=", " darkForScrim=", sb, this.mHasLightNavigationBar, z4);
            BiometricUnlockLogger$$ExternalSyntheticOutline0.m(" lightForScrim=", " darkForQs=", sb, z5, z6);
            BiometricUnlockLogger$$ExternalSyntheticOutline0.m(" darkForTop=", " mNavigationLight=", sb, z7, z8);
            sb.append(this.mNavigationLight);
            sb.append(" last=");
            sb.append(z3);
            sb.append(" timestamp=");
            sb.append(System.currentTimeMillis());
            String string = sb.toString();
            this.mLastNavigationBarAppearanceChangedLog = string;
            if (DEBUG_LOGS) {
                Log.d("LightBarController", string);
            }
            if (this.mNavigationLight != z3) {
                updateNavigation();
            }
        }
        this.mAppearance = i;
        this.mNavigationBarMode = i2;
        this.mNavbarColorManagedByIme = z2;
    }

    @Override // com.android.systemui.navigationbar.NavigationModeController.ModeChangedListener
    public final void onNavigationModeChanged(int i) {
        this.mNavigationMode = i;
        updateNavigation();
    }

    @Override // com.android.systemui.statusbar.policy.BatteryController.BatteryStateChangeCallback
    public final void onPowerSaveChanged(boolean z) {
        reevaluate();
    }

    public final void onStatusBarAppearanceChanged(AppearanceRegion[] appearanceRegionArr, boolean z, boolean z2, boolean z3) {
        int length = appearanceRegionArr.length;
        boolean z4 = this.mAppearanceRegions.length != length;
        for (int i = 0; i < length && !z4; i++) {
            z4 |= !appearanceRegionArr[i].equals(this.mAppearanceRegions[i]);
        }
        if (z4 || z || z2 || this.mIsCustomizingForBackNav) {
            this.mAppearanceRegions = appearanceRegionArr;
            updateStatus(appearanceRegionArr);
            this.mIsCustomizingForBackNav = false;
        }
        this.mNavbarColorManagedByIme = z3;
    }

    public final void reevaluate() {
        onStatusBarAppearanceChanged(this.mAppearanceRegions, true, true, this.mNavbarColorManagedByIme);
        onNavigationBarAppearanceChanged(this.mAppearance, this.mNavigationBarMode, true, this.mNavbarColorManagedByIme);
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        this.mDumpManager.registerCriticalDumpable(this.mDumpableName, this);
        ((BatteryControllerImpl) this.mBatteryController).addCallback(this);
        this.mNavigationMode = this.mNavModeController.addListener(this);
        CoroutineScope coroutineScope = this.mCoroutineScope;
        CoroutineContext coroutineContext = this.mMainContext;
        ReadonlyStateFlow readonlyStateFlow = ((StatusBarModePerDisplayRepositoryImpl) this.mStatusBarModeRepository).statusBarAppearance;
        LightBarControllerImpl$$ExternalSyntheticLambda0 lightBarControllerImpl$$ExternalSyntheticLambda0 = new LightBarControllerImpl$$ExternalSyntheticLambda0();
        lightBarControllerImpl$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        JavaAdapterKt.collectFlow(coroutineScope, coroutineContext, readonlyStateFlow, lightBarControllerImpl$$ExternalSyntheticLambda0);
    }

    public final void updateNavigation() {
        LightBarTransitionsController lightBarTransitionsController = this.mNavigationBarController;
        if (lightBarTransitionsController != null) {
            if (!QuickStepContract.isGesturalMode(this.mNavigationMode)) {
                lightBarTransitionsController.getClass();
            } else if (!lightBarTransitionsController.mNavigationButtonsForcedVisible) {
                return;
            }
            this.mNavigationBarController.setIconsDark(this.mNavigationLight, animateChange());
        }
    }

    public final void updateStatus(AppearanceRegion[] appearanceRegionArr) {
        SysuiDarkIconDispatcher sysuiDarkIconDispatcher = this.mStatusBarIconController;
        int length = appearanceRegionArr.length;
        ArrayList arrayList = new ArrayList();
        for (AppearanceRegion appearanceRegion : appearanceRegionArr) {
            if (isLight(appearanceRegion.getAppearance(), this.mStatusBarMode, 8)) {
                arrayList.add(appearanceRegion.getBounds());
            }
        }
        if (arrayList.isEmpty()) {
            ((DarkIconDispatcherImpl) sysuiDarkIconDispatcher).setIconsDarkArea(null);
            ((DarkIconDispatcherImpl) sysuiDarkIconDispatcher).mTransitionsController.setIconsDark(false, animateChange());
        } else if (arrayList.size() == length) {
            ((DarkIconDispatcherImpl) sysuiDarkIconDispatcher).setIconsDarkArea(null);
            ((DarkIconDispatcherImpl) sysuiDarkIconDispatcher).mTransitionsController.setIconsDark(true, animateChange());
        } else {
            ((DarkIconDispatcherImpl) sysuiDarkIconDispatcher).setIconsDarkArea(arrayList);
            ((DarkIconDispatcherImpl) sysuiDarkIconDispatcher).mTransitionsController.setIconsDark(true, animateChange());
        }
    }
}
