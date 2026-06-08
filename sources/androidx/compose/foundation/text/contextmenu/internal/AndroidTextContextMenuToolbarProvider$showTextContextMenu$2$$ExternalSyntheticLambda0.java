package androidx.compose.foundation.text.contextmenu.internal;

import android.view.ActionMode;
import android.view.View;
import androidx.compose.foundation.text.contextmenu.internal.AndroidTextContextMenuToolbarProvider;
import java.lang.invoke.VarHandle;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class AndroidTextContextMenuToolbarProvider$showTextContextMenu$2$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ AndroidTextContextMenuToolbarProvider f$0;
    public /* synthetic */ AndroidTextContextMenuToolbarProvider.TextActionModeCallbackImpl f$1;
    public /* synthetic */ AndroidTextContextMenuToolbarProvider.TextContextMenuSessionImpl f$2;

    @Override // java.lang.Runnable
    public final void run() {
        AndroidTextContextMenuToolbarProvider androidTextContextMenuToolbarProvider = this.f$0;
        AndroidTextContextMenuToolbarProvider.TextActionModeCallbackImpl textActionModeCallbackImpl = this.f$1;
        AndroidTextContextMenuToolbarProvider.TextContextMenuSessionImpl textContextMenuSessionImpl = this.f$2;
        View view = androidTextContextMenuToolbarProvider.view;
        FloatingTextActionModeCallback floatingTextActionModeCallback = new FloatingTextActionModeCallback();
        floatingTextActionModeCallback.textActionModeCallback = textActionModeCallbackImpl;
        VarHandle.storeStoreFence();
        ActionMode actionModeStartActionMode = view.startActionMode(floatingTextActionModeCallback, 1);
        Intrinsics.areEqual(androidTextContextMenuToolbarProvider.actionMode, actionModeStartActionMode);
        if (actionModeStartActionMode == null) {
            textContextMenuSessionImpl.close();
        }
    }
}
