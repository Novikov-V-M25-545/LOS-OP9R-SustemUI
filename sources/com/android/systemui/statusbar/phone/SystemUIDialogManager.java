package com.android.systemui.statusbar.phone;

import android.app.Dialog;
import android.util.Log;
import com.android.systemui.Dumpable;
import com.android.systemui.common.domain.interactor.SysUIStateDisplaysInteractor;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.model.StateChange;
import java.io.PrintWriter;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.stream.Collectors;
import kotlinx.coroutines.channels.ChannelResult;
import kotlinx.coroutines.channels.ProducerCoroutine;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class SystemUIDialogManager implements Dumpable {
    public static final StateChange SYSUI_STATE_DIALOG_SHOWING_FLAG;
    public final StatusBarKeyguardViewManager mKeyguardViewController;
    public final SysUIStateDisplaysInteractor mSysUIStateDisplaysInteractor;
    public final Set mDialogsShowing = new HashSet();
    public final Set mListeners = new HashSet();

    static {
        StateChange stateChange = new StateChange();
        stateChange.setFlag(32768L, true);
        SYSUI_STATE_DIALOG_SHOWING_FLAG = stateChange;
    }

    public SystemUIDialogManager(DumpManager dumpManager, StatusBarKeyguardViewManager statusBarKeyguardViewManager, SysUIStateDisplaysInteractor sysUIStateDisplaysInteractor) {
        dumpManager.registerDumpable(this);
        this.mKeyguardViewController = statusBarKeyguardViewManager;
        this.mSysUIStateDisplaysInteractor = sysUIStateDisplaysInteractor;
    }

    @Override // com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        printWriter.println("listeners:");
        Iterator it = ((HashSet) this.mListeners).iterator();
        while (it.hasNext()) {
            printWriter.println("\t" + ((SystemUIDialogManagerExtKt$hideAffordancesRequest$1$callback$1) it.next()));
        }
        printWriter.println("dialogs tracked:");
        Iterator it2 = ((HashSet) this.mDialogsShowing).iterator();
        while (it2.hasNext()) {
            printWriter.println("\t" + ((Dialog) it2.next()));
        }
    }

    public final void setShowing(Dialog dialog, boolean z) {
        boolean z2 = !this.mDialogsShowing.isEmpty();
        if (z) {
            this.mDialogsShowing.add(dialog);
        } else {
            this.mDialogsShowing.remove(dialog);
        }
        if (z2 != (!this.mDialogsShowing.isEmpty())) {
            if (!this.mDialogsShowing.isEmpty()) {
                this.mKeyguardViewController.hideAlternateBouncer(true);
            }
            for (SystemUIDialogManagerExtKt$hideAffordancesRequest$1$callback$1 systemUIDialogManagerExtKt$hideAffordancesRequest$1$callback$1 : (HashSet) this.mListeners) {
                boolean z3 = !this.mDialogsShowing.isEmpty();
                Object objMo2676trySendJP2dKIU = ((ProducerCoroutine) systemUIDialogManagerExtKt$hideAffordancesRequest$1$callback$1.$$this$conflatedCallbackFlow)._channel.mo2676trySendJP2dKIU(Boolean.valueOf(z3));
                if (objMo2676trySendJP2dKIU instanceof ChannelResult.Failed) {
                    Log.e("dialogHideAffordancesRequest", "Failed to send updated state - downstream canceled or failed.", ChannelResult.m2678exceptionOrNullimpl(objMo2676trySendJP2dKIU));
                }
            }
        }
        this.mSysUIStateDisplaysInteractor.setFlagsExclusivelyToDisplays((Set) this.mDialogsShowing.stream().map(new SystemUIDialogManager$$ExternalSyntheticLambda0()).collect(Collectors.toSet()), SYSUI_STATE_DIALOG_SHOWING_FLAG);
    }
}
