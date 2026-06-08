package androidx.compose.foundation.text.contextmenu.internal;

import android.view.MenuItem;
import androidx.compose.foundation.text.contextmenu.data.TextContextMenuItem;
import androidx.compose.foundation.text.contextmenu.internal.AndroidTextContextMenuToolbarProvider;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class AndroidTextContextMenuToolbarProvider$TextActionModeCallbackImpl$$ExternalSyntheticLambda0 implements MenuItem.OnMenuItemClickListener {
    public /* synthetic */ TextContextMenuItem f$0;
    public /* synthetic */ AndroidTextContextMenuToolbarProvider.TextActionModeCallbackImpl f$1;

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem menuItem) {
        this.f$0.onClick.invoke(this.f$1.session);
        return true;
    }
}
