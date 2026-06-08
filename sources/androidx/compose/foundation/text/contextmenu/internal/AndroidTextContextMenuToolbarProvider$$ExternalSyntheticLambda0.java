package androidx.compose.foundation.text.contextmenu.internal;

import android.os.Handler;
import android.os.Looper;
import android.view.ActionMode;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class AndroidTextContextMenuToolbarProvider$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ AndroidTextContextMenuToolbarProvider f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        AndroidTextContextMenuToolbarProvider androidTextContextMenuToolbarProvider = this.f$0;
        switch (i) {
            case 0:
                Function0 function0 = (Function0) obj;
                Handler handler = androidTextContextMenuToolbarProvider.view.getHandler();
                if ((handler != null ? handler.getLooper() : null) != Looper.myLooper()) {
                    Handler handler2 = androidTextContextMenuToolbarProvider.view.getHandler();
                    if (handler2 != null) {
                        AndroidTextContextMenuToolbarProvider$$ExternalSyntheticLambda5 androidTextContextMenuToolbarProvider$$ExternalSyntheticLambda5 = new AndroidTextContextMenuToolbarProvider$$ExternalSyntheticLambda5();
                        androidTextContextMenuToolbarProvider$$ExternalSyntheticLambda5.f$0 = function0;
                        VarHandle.storeStoreFence();
                        handler2.post(androidTextContextMenuToolbarProvider$$ExternalSyntheticLambda5);
                    }
                } else {
                    function0.invoke();
                }
                break;
            case 1:
                ActionMode actionMode = androidTextContextMenuToolbarProvider.actionMode;
                if (actionMode != null) {
                    actionMode.invalidate();
                }
                break;
            default:
                ActionMode actionMode2 = androidTextContextMenuToolbarProvider.actionMode;
                if (actionMode2 != null) {
                    actionMode2.invalidateContentRect();
                }
                break;
        }
        return unit;
    }
}
