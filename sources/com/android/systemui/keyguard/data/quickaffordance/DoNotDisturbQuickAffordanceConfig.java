package com.android.systemui.keyguard.data.quickaffordance;

import android.app.AlertDialog;
import android.content.Context;
import android.content.Intent;
import android.util.Log;
import com.android.settingslib.notification.modes.EnableDndDialogFactory;
import com.android.settingslib.notification.modes.ZenMode;
import com.android.systemui.animation.Expandable$Companion$fromView$1;
import com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig;
import com.android.systemui.statusbar.policy.domain.interactor.ZenModeInteractor;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DoNotDisturbQuickAffordanceConfig implements KeyguardQuickAffordanceConfig {
    public final CoroutineScope backgroundScope;
    public final Context context;
    public final Lazy dialogFactory$delegate;
    public final ZenModeInteractor interactor;
    public final Lazy isAvailable$delegate;
    public final String key;
    public final FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 lockScreenState;
    public final int pickerIconResourceId;

    public DoNotDisturbQuickAffordanceConfig(Context context, ZenModeInteractor zenModeInteractor, CoroutineScope coroutineScope) {
        this.context = context;
        this.interactor = zenModeInteractor;
        this.backgroundScope = coroutineScope;
        DoNotDisturbQuickAffordanceConfig$$ExternalSyntheticLambda0 doNotDisturbQuickAffordanceConfig$$ExternalSyntheticLambda0 = new DoNotDisturbQuickAffordanceConfig$$ExternalSyntheticLambda0(0);
        doNotDisturbQuickAffordanceConfig$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        Lazy lazy = LazyKt__LazyJVMKt.lazy(doNotDisturbQuickAffordanceConfig$$ExternalSyntheticLambda0);
        this.isAvailable$delegate = lazy;
        DoNotDisturbQuickAffordanceConfig$$ExternalSyntheticLambda0 doNotDisturbQuickAffordanceConfig$$ExternalSyntheticLambda02 = new DoNotDisturbQuickAffordanceConfig$$ExternalSyntheticLambda0(1);
        doNotDisturbQuickAffordanceConfig$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        this.dialogFactory$delegate = LazyKt__LazyJVMKt.lazy(doNotDisturbQuickAffordanceConfig$$ExternalSyntheticLambda02);
        this.key = "do_not_disturb";
        this.pickerIconResourceId = R.drawable.ic_do_not_disturb;
        this.lockScreenState = FlowKt.flowCombine((StateFlow) lazy.getValue(), zenModeInteractor.dndMode, new DoNotDisturbQuickAffordanceConfig$lockScreenState$1(3, null));
    }

    @Override // com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig
    public final String getKey() {
        return this.key;
    }

    @Override // com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig
    public final Flow getLockScreenState() {
        return this.lockScreenState;
    }

    @Override // com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig
    public final int getPickerIconResourceId() {
        return this.pickerIconResourceId;
    }

    @Override // com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig
    public final Object getPickerScreenState(Continuation continuation) {
        return ((Boolean) ((StateFlow) this.isAvailable$delegate.getValue()).getValue()).booleanValue() ? new KeyguardQuickAffordanceConfig.PickerScreenState.Default(new Intent("android.settings.ZEN_MODE_SETTINGS")) : KeyguardQuickAffordanceConfig.PickerScreenState.UnavailableOnDevice.INSTANCE;
    }

    @Override // com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig
    public final KeyguardQuickAffordanceConfig.OnTriggeredResult onTriggered(Expandable$Companion$fromView$1 expandable$Companion$fromView$1) {
        if (!((Boolean) ((StateFlow) this.isAvailable$delegate.getValue()).getValue()).booleanValue()) {
            return new KeyguardQuickAffordanceConfig.OnTriggeredResult.Handled(false);
        }
        ZenModeInteractor zenModeInteractor = this.interactor;
        ZenMode zenMode = (ZenMode) zenModeInteractor.dndMode.$$delegate_0.getValue();
        if (zenMode == null) {
            Log.wtf("DoNotDisturbQuickAffordanceConfig", "Triggered DND but it's null!?");
            return new KeyguardQuickAffordanceConfig.OnTriggeredResult.Handled(false);
        }
        if (zenMode.isActive()) {
            zenModeInteractor.deactivateMode(zenMode);
            return new KeyguardQuickAffordanceConfig.OnTriggeredResult.Handled(false);
        }
        if (!zenModeInteractor.shouldAskForZenDuration(zenMode)) {
            zenModeInteractor.activateMode(zenMode);
            return new KeyguardQuickAffordanceConfig.OnTriggeredResult.Handled(false);
        }
        AlertDialog alertDialogCreateDialog = ((EnableDndDialogFactory) this.dialogFactory$delegate.getValue()).createDialog();
        KeyguardQuickAffordanceConfig.OnTriggeredResult.ShowDialog showDialog = new KeyguardQuickAffordanceConfig.OnTriggeredResult.ShowDialog();
        showDialog.dialog = alertDialogCreateDialog;
        showDialog.expandable = expandable$Companion$fromView$1;
        VarHandle.storeStoreFence();
        return showDialog;
    }

    @Override // com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig
    public final String pickerName() {
        return this.context.getString(R.string.quick_settings_dnd_label);
    }
}
