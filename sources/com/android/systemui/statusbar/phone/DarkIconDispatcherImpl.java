package com.android.systemui.statusbar.phone;

import android.animation.ArgbEvaluator;
import android.util.ArrayMap;
import com.android.keyguard.KeyguardUpdateMonitor$$ExternalSyntheticOutline0;
import com.android.systemui.display.dagger.SystemUIDisplaySubcomponent$LifecycleListener;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.plugins.DarkIconDispatcher;
import com.android.systemui.statusbar.phone.LightBarTransitionsController;
import com.android.systemui.statusbar.phone.SysuiDarkIconDispatcher;
import java.io.PrintWriter;
import java.util.ArrayList;
import kotlinx.coroutines.flow.StateFlowImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DarkIconDispatcherImpl implements SysuiDarkIconDispatcher, LightBarTransitionsController.DarkIntensityApplier, SystemUIDisplaySubcomponent$LifecycleListener {
    public int mContrastTint;
    public StateFlowImpl mDarkChangeFlow;
    public float mDarkIntensity;
    public int mDarkModeContrastColor;
    public int mDarkModeIconColorSingleTone;
    public DumpManager mDumpManager;
    public String mDumpableName;
    public int mIconTint;
    public int mLightModeContrastColor;
    public int mLightModeIconColorSingleTone;
    public ArrayMap mReceivers;
    public ArrayList mTintAreas;
    public LightBarTransitionsController mTransitionsController;

    @Override // com.android.systemui.plugins.DarkIconDispatcher
    public final void addDarkReceiver(DarkIconDispatcher.DarkReceiver darkReceiver) {
        this.mReceivers.put(darkReceiver, darkReceiver);
        darkReceiver.onDarkChanged(this.mTintAreas, this.mDarkIntensity, this.mIconTint);
        darkReceiver.onDarkChangedWithContrast(this.mTintAreas, this.mIconTint, this.mContrastTint);
    }

    @Override // com.android.systemui.plugins.DarkIconDispatcher
    public final void applyDark(DarkIconDispatcher.DarkReceiver darkReceiver) {
        ((DarkIconDispatcher.DarkReceiver) this.mReceivers.get(darkReceiver)).onDarkChanged(this.mTintAreas, this.mDarkIntensity, this.mIconTint);
        ((DarkIconDispatcher.DarkReceiver) this.mReceivers.get(darkReceiver)).onDarkChangedWithContrast(this.mTintAreas, this.mIconTint, this.mContrastTint);
    }

    @Override // com.android.systemui.statusbar.phone.LightBarTransitionsController.DarkIntensityApplier
    public final void applyDarkIntensity(float f) {
        this.mDarkIntensity = f;
        ArgbEvaluator argbEvaluator = ArgbEvaluator.getInstance();
        this.mIconTint = ((Integer) argbEvaluator.evaluate(f, Integer.valueOf(this.mLightModeIconColorSingleTone), Integer.valueOf(this.mDarkModeIconColorSingleTone))).intValue();
        this.mContrastTint = ((Integer) argbEvaluator.evaluate(f, Integer.valueOf(this.mLightModeContrastColor), Integer.valueOf(this.mDarkModeContrastColor))).intValue();
        applyIconTint();
    }

    public final void applyIconTint() {
        StateFlowImpl stateFlowImpl = this.mDarkChangeFlow;
        SysuiDarkIconDispatcher.DarkChange darkChange = new SysuiDarkIconDispatcher.DarkChange(this.mTintAreas, this.mDarkIntensity, this.mIconTint);
        stateFlowImpl.getClass();
        stateFlowImpl.updateState(null, darkChange);
        for (int i = 0; i < this.mReceivers.size(); i++) {
            ((DarkIconDispatcher.DarkReceiver) this.mReceivers.valueAt(i)).onDarkChanged(this.mTintAreas, this.mDarkIntensity, this.mIconTint);
            ((DarkIconDispatcher.DarkReceiver) this.mReceivers.valueAt(i)).onDarkChangedWithContrast(this.mTintAreas, this.mIconTint, this.mContrastTint);
        }
    }

    @Override // com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        StringBuilder sbM = KeyguardUpdateMonitor$$ExternalSyntheticOutline0.m(printWriter, "DarkIconDispatcher: ", "  mIconTint: 0x");
        sbM.append(Integer.toHexString(this.mIconTint));
        printWriter.println(sbM.toString());
        printWriter.println("  mContrastTint: 0x" + Integer.toHexString(this.mContrastTint));
        printWriter.println("  mDarkModeIconColorSingleTone: 0x" + Integer.toHexString(this.mDarkModeIconColorSingleTone));
        printWriter.println("  mLightModeIconColorSingleTone: 0x" + Integer.toHexString(this.mLightModeIconColorSingleTone));
        printWriter.println("  mDarkModeContrastColor: 0x" + Integer.toHexString(this.mDarkModeContrastColor));
        printWriter.println("  mLightModeContrastColor: 0x" + Integer.toHexString(this.mLightModeContrastColor));
        printWriter.println("  mDarkIntensity: " + this.mDarkIntensity + "f");
        StringBuilder sb = new StringBuilder("  mTintAreas: ");
        sb.append(this.mTintAreas);
        printWriter.println(sb.toString());
    }

    @Override // com.android.systemui.statusbar.phone.LightBarTransitionsController.DarkIntensityApplier
    public final int getTintAnimationDuration() {
        return 120;
    }

    @Override // com.android.systemui.plugins.DarkIconDispatcher
    public final void removeDarkReceiver(DarkIconDispatcher.DarkReceiver darkReceiver) {
        this.mReceivers.remove(darkReceiver);
    }

    @Override // com.android.systemui.plugins.DarkIconDispatcher
    public final void setIconsDarkArea(ArrayList arrayList) {
        if (arrayList == null && this.mTintAreas.isEmpty()) {
            return;
        }
        this.mTintAreas.clear();
        if (arrayList != null) {
            this.mTintAreas.addAll(arrayList);
        }
        applyIconTint();
    }

    @Override // com.android.systemui.plugins.DarkIconDispatcher, com.android.systemui.display.dagger.SystemUIDisplaySubcomponent$LifecycleListener
    public final void stop() {
        this.mDumpManager.unregisterDumpable(this.mDumpableName);
    }
}
