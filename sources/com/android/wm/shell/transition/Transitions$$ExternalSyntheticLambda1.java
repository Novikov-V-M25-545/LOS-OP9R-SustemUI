package com.android.wm.shell.transition;

import android.R;
import android.content.ContentResolver;
import android.provider.Settings;
import android.view.WindowManager;
import android.window.TransitionMetrics;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.sysui.ShellCommandHandler;
import com.android.wm.shell.sysui.ShellController;
import com.android.wm.shell.transition.Transitions;
import com.android.wm.shell.transition.Transitions.SettingsObserver;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class Transitions$$ExternalSyntheticLambda1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ Transitions$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                Transitions transitions = (Transitions) obj;
                ShellCommandHandler shellCommandHandler = transitions.mShellCommandHandler;
                ShellTaskOrganizer shellTaskOrganizer = transitions.mOrganizer;
                shellTaskOrganizer.shareTransactionQueue();
                ShellController shellController = transitions.mShellController;
                Transitions$$ExternalSyntheticLambda5 transitions$$ExternalSyntheticLambda5 = new Transitions$$ExternalSyntheticLambda5();
                transitions$$ExternalSyntheticLambda5.f$0 = transitions;
                VarHandle.storeStoreFence();
                shellController.addExternalInterface("com.android.wm.shell.shared.IShellTransitions", transitions$$ExternalSyntheticLambda5, transitions);
                ContentResolver contentResolver = transitions.mContext.getContentResolver();
                float fFixScale = WindowManager.fixScale(Settings.Global.getFloat(transitions.mContext.getContentResolver(), "transition_animation_scale", transitions.mContext.getResources().getFloat(R.dimen.config_horizontalScrollFactor)));
                transitions.mTransitionAnimationScaleSetting = fFixScale;
                for (int size = transitions.mHandlers.size() - 1; size >= 0; size--) {
                    ((Transitions.TransitionHandler) transitions.mHandlers.get(size)).setAnimScaleSetting(fFixScale);
                }
                contentResolver.registerContentObserver(Settings.Global.getUriFor("transition_animation_scale"), false, transitions.new SettingsObserver());
                shellTaskOrganizer.registerTransitionPlayer(transitions.mPlayerImpl);
                TransitionMetrics.getInstance();
                shellCommandHandler.addCommandCallback("transitions", transitions, transitions);
                Transitions$$ExternalSyntheticLambda6 transitions$$ExternalSyntheticLambda6 = new Transitions$$ExternalSyntheticLambda6();
                transitions$$ExternalSyntheticLambda6.f$0 = transitions;
                VarHandle.storeStoreFence();
                shellCommandHandler.addDumpCallback(transitions$$ExternalSyntheticLambda6, transitions);
                break;
            default:
                Transitions transitions2 = Transitions.this;
                float f = transitions2.mTransitionAnimationScaleSetting;
                for (int size2 = transitions2.mHandlers.size() - 1; size2 >= 0; size2--) {
                    ((Transitions.TransitionHandler) transitions2.mHandlers.get(size2)).setAnimScaleSetting(f);
                }
                break;
        }
    }
}
