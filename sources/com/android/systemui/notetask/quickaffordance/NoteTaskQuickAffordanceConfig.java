package com.android.systemui.notetask.quickaffordance;

import android.app.role.RoleManager;
import android.content.Context;
import android.content.Intent;
import android.os.UserHandle;
import android.os.UserManager;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.systemui.animation.Expandable$Companion$fromView$1;
import com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig;
import com.android.systemui.notetask.NoteTaskController;
import com.android.systemui.notetask.NoteTaskEntryPoint;
import com.android.systemui.notetask.NoteTaskInfoResolver;
import com.android.systemui.stylus.StylusManager;
import com.android.wm.shell.R;
import dagger.Lazy;
import java.util.concurrent.Executor;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class NoteTaskQuickAffordanceConfig implements KeyguardQuickAffordanceConfig {
    public Executor backgroundExecutor;
    public Context context;
    public NoteTaskController controller;
    public boolean isEnabled;
    public KeyguardUpdateMonitor keyguardMonitor;
    public Lazy lazyRepository;
    public kotlin.Lazy lockScreenState$delegate;
    public NoteTaskInfoResolver noteTaskInfoResolver;
    public RoleManager roleManager;
    public StylusManager stylusManager;
    public UserManager userManager;

    @Override // com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig
    public final String getKey() {
        return "create_note";
    }

    @Override // com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig
    public final Flow getLockScreenState() {
        return (Flow) this.lockScreenState$delegate.getValue();
    }

    @Override // com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig
    public final int getPickerIconResourceId() {
        return R.drawable.ic_note_task_shortcut_keyguard;
    }

    @Override // com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig
    public final Object getPickerScreenState(Continuation continuation) {
        NoteTaskInfoResolver noteTaskInfoResolver = this.noteTaskInfoResolver;
        NoteTaskEntryPoint noteTaskEntryPoint = NoteTaskEntryPoint.QUICK_AFFORDANCE;
        UserHandle userForHandlingNotesTaking = this.controller.getUserForHandlingNotesTaking(noteTaskEntryPoint);
        String str = NoteTaskInfoResolver.TAG;
        boolean z = noteTaskInfoResolver.resolveInfo(noteTaskEntryPoint, false, userForHandlingNotesTaking) != null;
        boolean z2 = this.isEnabled;
        if (z2 && z) {
            return new KeyguardQuickAffordanceConfig.PickerScreenState.Default(null);
        }
        if (!z2) {
            return KeyguardQuickAffordanceConfig.PickerScreenState.UnavailableOnDevice.INSTANCE;
        }
        String string = this.context.getString(R.string.notes_app_quick_affordance_unavailable_explanation);
        String string2 = this.context.getString(R.string.keyguard_affordance_enablement_dialog_notes_app_action);
        Intent intent = new Intent("com.android.systemui.action.MANAGE_NOTES_ROLE_FROM_QUICK_AFFORDANCE");
        intent.setPackage(this.context.getPackageName());
        return new KeyguardQuickAffordanceConfig.PickerScreenState.Disabled(string, string2, intent);
    }

    @Override // com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig
    public final KeyguardQuickAffordanceConfig.OnTriggeredResult onTriggered(Expandable$Companion$fromView$1 expandable$Companion$fromView$1) {
        NoteTaskController noteTaskController = this.controller;
        NoteTaskEntryPoint noteTaskEntryPoint = NoteTaskEntryPoint.QUICK_AFFORDANCE;
        if (noteTaskController.isEnabled) {
            noteTaskController.showNoteTaskAsUser(noteTaskEntryPoint, noteTaskController.getUserForHandlingNotesTaking(noteTaskEntryPoint));
        }
        return new KeyguardQuickAffordanceConfig.OnTriggeredResult.Handled(true);
    }

    @Override // com.android.systemui.keyguard.data.quickaffordance.KeyguardQuickAffordanceConfig
    public final String pickerName() {
        return this.context.getString(R.string.note_task_button_label);
    }
}
