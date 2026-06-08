package com.android.settingslib.widget;

import android.content.Context;
import android.view.View;
import android.widget.PopupMenu;
import androidx.preference.Preference;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class MenuHandler$setupMenuButton$1 implements View.OnClickListener {
    public /* synthetic */ Context $context;
    public /* synthetic */ Preference this$0;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Object obj = this.this$0;
        Context context = this.$context;
        view.getClass();
        MenuHandler menuHandler = (MenuHandler) obj;
        if (menuHandler.getMenuResId() != 0) {
            PopupMenu popupMenu = new PopupMenu(context, view, 8388613, 0, R.style.SettingslibPopupMenuStyle);
            popupMenu.getMenuInflater().inflate(menuHandler.getMenuResId(), popupMenu.getMenu());
            MenuHandler$showPopupMenu$1$1 menuHandler$showPopupMenu$1$1 = new MenuHandler$showPopupMenu$1$1();
            VarHandle.storeStoreFence();
            popupMenu.setOnMenuItemClickListener(menuHandler$showPopupMenu$1$1);
            popupMenu.setForceShowIcon(menuHandler.getShowIconsInPopupMenu());
            popupMenu.show();
        }
    }
}
