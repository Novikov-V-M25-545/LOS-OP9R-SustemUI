package androidx.appcompat.widget;

import android.view.MenuItem;
import androidx.appcompat.view.SupportMenuInflater;
import androidx.core.view.MenuHostHelper;
import androidx.fragment.app.FragmentManager$2;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class Toolbar$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ Toolbar f$0;

    @Override // java.lang.Runnable
    public final void run() {
        Toolbar toolbar = this.f$0;
        ArrayList arrayList = toolbar.mProvidedMenuItems;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            toolbar.getMenu().removeItem(((MenuItem) obj).getItemId());
        }
        toolbar.getMenu();
        ArrayList currentMenuItems = toolbar.getCurrentMenuItems();
        MenuHostHelper menuHostHelper = toolbar.mMenuHostHelper;
        new SupportMenuInflater(toolbar.getContext());
        Iterator it = menuHostHelper.mMenuProviders.iterator();
        while (it.hasNext()) {
            ((FragmentManager$2) it.next()).this$0.dispatchCreateOptionsMenu();
        }
        ArrayList currentMenuItems2 = toolbar.getCurrentMenuItems();
        currentMenuItems2.removeAll(currentMenuItems);
        toolbar.mProvidedMenuItems = currentMenuItems2;
    }
}
