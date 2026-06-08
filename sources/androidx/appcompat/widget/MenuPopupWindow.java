package androidx.appcompat.widget;

import android.content.Context;
import android.os.SystemClock;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import androidx.appcompat.view.menu.CascadingMenuPopup;
import androidx.appcompat.view.menu.ListMenuItemView;
import androidx.appcompat.view.menu.MenuAdapter;
import androidx.appcompat.view.menu.MenuBuilder;
import androidx.appcompat.view.menu.MenuItemImpl;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class MenuPopupWindow extends ListPopupWindow {
    public CascadingMenuPopup.AnonymousClass3 mHoverListener;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class MenuDropDownListView extends DropDownListView {
        public int mAdvanceKey;
        public MenuPopupWindow mHoverListener;
        public MenuItemImpl mHoveredMenuItem;
        public int mRetreatKey;

        @Override // androidx.appcompat.widget.DropDownListView, android.view.View
        public final boolean onHoverEvent(MotionEvent motionEvent) {
            MenuAdapter menuAdapter;
            int headersCount;
            CascadingMenuPopup.AnonymousClass3 anonymousClass3;
            CascadingMenuPopup.AnonymousClass3 anonymousClass32;
            int iPointToPosition;
            int i;
            if (this.mHoverListener != null) {
                ListAdapter adapter = getAdapter();
                int i2 = 0;
                if (adapter instanceof HeaderViewListAdapter) {
                    HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
                    headersCount = headerViewListAdapter.getHeadersCount();
                    menuAdapter = (MenuAdapter) headerViewListAdapter.getWrappedAdapter();
                } else {
                    menuAdapter = (MenuAdapter) adapter;
                    headersCount = 0;
                }
                MenuItemImpl item = (motionEvent.getAction() == 10 || (iPointToPosition = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY())) == -1 || (i = iPointToPosition - headersCount) < 0 || i >= menuAdapter.getCount()) ? null : menuAdapter.getItem(i);
                MenuItemImpl menuItemImpl = this.mHoveredMenuItem;
                if (menuItemImpl != item) {
                    MenuBuilder menuBuilder = menuAdapter.mAdapterMenu;
                    if (menuItemImpl != null && (anonymousClass32 = this.mHoverListener.mHoverListener) != null) {
                        anonymousClass32.this$0.mSubMenuHoverHandler.removeCallbacksAndMessages(menuBuilder);
                    }
                    this.mHoveredMenuItem = item;
                    if (item != null && (anonymousClass3 = this.mHoverListener.mHoverListener) != null) {
                        CascadingMenuPopup cascadingMenuPopup = anonymousClass3.this$0;
                        cascadingMenuPopup.mSubMenuHoverHandler.removeCallbacksAndMessages(null);
                        int size = ((ArrayList) cascadingMenuPopup.mShowingMenus).size();
                        while (true) {
                            if (i2 >= size) {
                                i2 = -1;
                                break;
                            }
                            if (menuBuilder == ((CascadingMenuPopup.CascadingMenuInfo) ((ArrayList) cascadingMenuPopup.mShowingMenus).get(i2)).menu) {
                                break;
                            }
                            i2++;
                        }
                        if (i2 != -1) {
                            int i3 = i2 + 1;
                            CascadingMenuPopup.CascadingMenuInfo cascadingMenuInfo = i3 < ((ArrayList) cascadingMenuPopup.mShowingMenus).size() ? (CascadingMenuPopup.CascadingMenuInfo) ((ArrayList) cascadingMenuPopup.mShowingMenus).get(i3) : null;
                            CascadingMenuPopup.AnonymousClass3.AnonymousClass1 anonymousClass1 = new CascadingMenuPopup.AnonymousClass3.AnonymousClass1();
                            anonymousClass1.this$1 = anonymousClass3;
                            anonymousClass1.val$nextInfo = cascadingMenuInfo;
                            anonymousClass1.val$item = item;
                            anonymousClass1.val$menu = menuBuilder;
                            VarHandle.storeStoreFence();
                            cascadingMenuPopup.mSubMenuHoverHandler.postAtTime(anonymousClass1, menuBuilder, SystemClock.uptimeMillis() + 200);
                        }
                    }
                }
            }
            return super.onHoverEvent(motionEvent);
        }

        @Override // android.widget.ListView, android.widget.AbsListView, android.view.View, android.view.KeyEvent.Callback
        public final boolean onKeyDown(int i, KeyEvent keyEvent) {
            ListMenuItemView listMenuItemView = (ListMenuItemView) getSelectedView();
            if (listMenuItemView != null && i == this.mAdvanceKey) {
                if (listMenuItemView.isEnabled() && listMenuItemView.mItemData.hasSubMenu()) {
                    performItemClick(listMenuItemView, getSelectedItemPosition(), getSelectedItemId());
                }
                return true;
            }
            if (listMenuItemView == null || i != this.mRetreatKey) {
                return super.onKeyDown(i, keyEvent);
            }
            setSelection(-1);
            ListAdapter adapter = getAdapter();
            (adapter instanceof HeaderViewListAdapter ? (MenuAdapter) ((HeaderViewListAdapter) adapter).getWrappedAdapter() : (MenuAdapter) adapter).mAdapterMenu.close(false);
            return true;
        }
    }

    @Override // androidx.appcompat.widget.ListPopupWindow
    public final DropDownListView createDropDownListView(Context context, boolean z) {
        MenuDropDownListView menuDropDownListView = new MenuDropDownListView(context, z);
        if (1 == MenuPopupWindow$$ExternalSyntheticOutline0.m(context)) {
            menuDropDownListView.mAdvanceKey = 21;
            menuDropDownListView.mRetreatKey = 22;
        } else {
            menuDropDownListView.mAdvanceKey = 22;
            menuDropDownListView.mRetreatKey = 21;
        }
        VarHandle.storeStoreFence();
        menuDropDownListView.mHoverListener = this;
        return menuDropDownListView;
    }
}
