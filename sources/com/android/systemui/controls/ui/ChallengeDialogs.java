package com.android.systemui.controls.ui;

import android.app.AlertDialog;
import android.content.res.Resources;
import android.service.controls.actions.BooleanAction;
import android.service.controls.actions.CommandAction;
import android.service.controls.actions.ControlAction;
import android.service.controls.actions.FloatAction;
import android.service.controls.actions.ModeAction;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ChallengeDialogs {
    public static final ChallengeDialogs INSTANCE = null;

    public static final ControlAction access$addChallengeValue(ControlAction controlAction, String str) {
        String templateId = controlAction.getTemplateId();
        if (controlAction instanceof BooleanAction) {
            return new BooleanAction(templateId, ((BooleanAction) controlAction).getNewState(), str);
        }
        if (controlAction instanceof FloatAction) {
            return new FloatAction(templateId, ((FloatAction) controlAction).getNewValue(), str);
        }
        if (controlAction instanceof CommandAction) {
            return new CommandAction(templateId, str);
        }
        if (controlAction instanceof ModeAction) {
            return new ModeAction(templateId, ((ModeAction) controlAction).getNewMode(), str);
        }
        throw new IllegalStateException("'action' is not a known type: " + controlAction);
    }

    /* JADX WARN: Type inference failed for: r4v1, types: [android.app.AlertDialog, com.android.systemui.controls.ui.ChallengeDialogs$createPinDialog$1] */
    public static AnonymousClass1 createPinDialog(ControlViewHolder controlViewHolder, boolean z, boolean z2, Function0 function0) {
        ControlAction controlAction = controlViewHolder.lastAction;
        if (controlAction == null) {
            Log.e("ControlsUiController", "PIN Dialog attempted but no last action is set. Will not show");
            return null;
        }
        Resources resources = controlViewHolder.context.getResources();
        Pair pair = z2 ? new Pair(resources.getString(R.string.controls_pin_wrong), Integer.valueOf(R.string.controls_pin_instructions_retry)) : new Pair(resources.getString(R.string.controls_pin_verify, controlViewHolder.title.getText()), Integer.valueOf(R.string.controls_pin_instructions));
        String str = (String) pair.component1();
        int iIntValue = ((Number) pair.component2()).intValue();
        ?? r4 = new AlertDialog(controlViewHolder.context) { // from class: com.android.systemui.controls.ui.ChallengeDialogs.createPinDialog.1
            @Override // android.app.Dialog, android.content.DialogInterface
            public final void dismiss() {
                View decorView;
                InputMethodManager inputMethodManager;
                Window window = getWindow();
                if (window != null && (decorView = window.getDecorView()) != null && (inputMethodManager = (InputMethodManager) decorView.getContext().getSystemService(InputMethodManager.class)) != null) {
                    inputMethodManager.hideSoftInputFromWindow(decorView.getWindowToken(), 0);
                }
                super.dismiss();
            }
        };
        r4.setTitle(str);
        r4.setView(LayoutInflater.from(r4.getContext()).inflate(R.layout.controls_dialog_pin, (ViewGroup) null));
        CharSequence text = r4.getContext().getText(android.R.string.ok);
        ChallengeDialogs$createPinDialog$2$1 challengeDialogs$createPinDialog$2$1 = new ChallengeDialogs$createPinDialog$2$1(0);
        challengeDialogs$createPinDialog$2$1.$cvh = controlViewHolder;
        challengeDialogs$createPinDialog$2$1.$lastAction = controlAction;
        VarHandle.storeStoreFence();
        r4.setButton(-1, text, challengeDialogs$createPinDialog$2$1);
        CharSequence text2 = r4.getContext().getText(android.R.string.cancel);
        ChallengeDialogs$createPinDialog$2$2 challengeDialogs$createPinDialog$2$2 = new ChallengeDialogs$createPinDialog$2$2(0);
        challengeDialogs$createPinDialog$2$2.$onCancel = function0;
        VarHandle.storeStoreFence();
        r4.setButton(-2, text2, challengeDialogs$createPinDialog$2$2);
        Window window = r4.getWindow();
        if (window != null) {
            window.setType(2020);
        }
        Window window2 = r4.getWindow();
        if (window2 != null) {
            window2.setSoftInputMode(4);
        }
        ChallengeDialogs$createPinDialog$2$3 challengeDialogs$createPinDialog$2$3 = new ChallengeDialogs$createPinDialog$2$3();
        challengeDialogs$createPinDialog$2$3.$this_apply = r4;
        challengeDialogs$createPinDialog$2$3.$instructions = iIntValue;
        challengeDialogs$createPinDialog$2$3.$useAlphaNumeric = z;
        VarHandle.storeStoreFence();
        r4.setOnShowListener(challengeDialogs$createPinDialog$2$3);
        return r4;
    }
}
