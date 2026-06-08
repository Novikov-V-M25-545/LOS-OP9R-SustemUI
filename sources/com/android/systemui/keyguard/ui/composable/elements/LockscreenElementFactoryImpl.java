package com.android.systemui.keyguard.ui.composable.elements;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.android.compose.animation.scene.Key;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.log.core.Logger;
import com.android.systemui.plugins.keyguard.ui.composable.elements.BaseLockscreenElement;
import com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenElementFactory;
import com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenScope;
import java.lang.invoke.VarHandle;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import lineageos.hardware.LineageHardwareManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class LockscreenElementFactoryImpl implements LockscreenElementFactory {
    public Map elements;
    public Logger logger;

    @Override // com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenElementFactory
    public final void LockscreenElement(LockscreenScope lockscreenScope, Key key, Modifier modifier, Composer composer, int i) {
        int i2;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        LockscreenElementFactoryImpl$$ExternalSyntheticLambda1 lockscreenElementFactoryImpl$$ExternalSyntheticLambda1;
        Composer composerStartRestartGroup = composer.startRestartGroup(236142841);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(lockscreenScope) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(key) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changed(modifier) ? LineageHardwareManager.FEATURE_SUNLIGHT_ENHANCEMENT : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changed(this) ? LineageHardwareManager.FEATURE_TOUCH_HOVERING : LineageHardwareManager.FEATURE_VIBRATOR;
        }
        int i3 = 0;
        int i4 = 1;
        if (composerStartRestartGroup.shouldExecute((i2 & 1171) != 1170, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.keyguard.ui.composable.elements.LockscreenElementFactoryImpl.LockscreenElement (LockscreenElementFactoryImpl.kt:52)");
            }
            BaseLockscreenElement baseLockscreenElement = (BaseLockscreenElement) this.elements.get(key);
            if (baseLockscreenElement == null) {
                composerStartRestartGroup.startReplaceGroup(-224881201);
                Logger logger = this.logger;
                Object objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.Companion.getEmpty()) {
                    objRememberedValue = new LockscreenElementFactoryImpl$$ExternalSyntheticLambda0(0);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                LogMessage logMessageObtain = logger.getBuffer().obtain(logger.getTag(), LogLevel.ERROR, (Function1) objRememberedValue, null);
                logMessageObtain.setStr1(String.valueOf(key));
                logger.getBuffer().commit(logMessageObtain);
                composerStartRestartGroup.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    lockscreenElementFactoryImpl$$ExternalSyntheticLambda1 = new LockscreenElementFactoryImpl$$ExternalSyntheticLambda1(i3);
                    lockscreenElementFactoryImpl$$ExternalSyntheticLambda1.f$0 = this;
                    lockscreenElementFactoryImpl$$ExternalSyntheticLambda1.f$1 = lockscreenScope;
                    lockscreenElementFactoryImpl$$ExternalSyntheticLambda1.f$2 = key;
                    lockscreenElementFactoryImpl$$ExternalSyntheticLambda1.f$3 = modifier;
                    lockscreenElementFactoryImpl$$ExternalSyntheticLambda1.f$4 = i;
                    VarHandle.storeStoreFence();
                    scopeUpdateScopeEndRestartGroup.updateScope(lockscreenElementFactoryImpl$$ExternalSyntheticLambda1);
                }
                return;
            }
            composerStartRestartGroup.startReplaceGroup(-227429463);
            composerStartRestartGroup.endReplaceGroup();
            ProvidedValue providedValueProvides = AndroidCompositionLocals_androidKt.LocalContext.provides(baseLockscreenElement.getContext());
            LockscreenElementFactoryImpl$$ExternalSyntheticLambda2 lockscreenElementFactoryImpl$$ExternalSyntheticLambda2 = new LockscreenElementFactoryImpl$$ExternalSyntheticLambda2();
            lockscreenElementFactoryImpl$$ExternalSyntheticLambda2.f$0 = modifier;
            lockscreenElementFactoryImpl$$ExternalSyntheticLambda2.f$1 = lockscreenScope;
            lockscreenElementFactoryImpl$$ExternalSyntheticLambda2.f$2 = baseLockscreenElement;
            lockscreenElementFactoryImpl$$ExternalSyntheticLambda2.f$3 = this;
            VarHandle.storeStoreFence();
            CompositionLocalKt.CompositionLocalProvider(providedValueProvides, ComposableLambdaKt.rememberComposableLambda(-1579126986, true, lockscreenElementFactoryImpl$$ExternalSyntheticLambda2, composerStartRestartGroup, 54), composerStartRestartGroup, 56);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            lockscreenElementFactoryImpl$$ExternalSyntheticLambda1 = new LockscreenElementFactoryImpl$$ExternalSyntheticLambda1(i4);
            lockscreenElementFactoryImpl$$ExternalSyntheticLambda1.f$0 = this;
            lockscreenElementFactoryImpl$$ExternalSyntheticLambda1.f$1 = lockscreenScope;
            lockscreenElementFactoryImpl$$ExternalSyntheticLambda1.f$2 = key;
            lockscreenElementFactoryImpl$$ExternalSyntheticLambda1.f$3 = modifier;
            lockscreenElementFactoryImpl$$ExternalSyntheticLambda1.f$4 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(lockscreenElementFactoryImpl$$ExternalSyntheticLambda1);
        }
    }
}
