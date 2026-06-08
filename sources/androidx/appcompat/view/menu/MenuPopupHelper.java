package androidx.appcompat.view.menu;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Handler;
import android.view.Display;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.WindowManager;
import android.widget.PopupWindow;
import androidx.appcompat.view.menu.CascadingMenuPopup;
import androidx.appcompat.view.menu.MenuPresenter;
import androidx.appcompat.view.menu.StandardMenuPopup;
import androidx.appcompat.widget.MenuPopupWindow;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public class MenuPopupHelper {
    public View mAnchorView;
    public final Context mContext;
    public int mDropDownGravity = 8388611;
    public boolean mForceShowIcon;
    public final AnonymousClass1 mInternalOnDismissListener;
    public final MenuBuilder mMenu;
    public PopupWindow.OnDismissListener mOnDismissListener;
    public final boolean mOverflowOnly;
    public MenuPopup mPopup;
    public final int mPopupStyleAttr;
    public final int mPopupStyleRes;
    public MenuPresenter.Callback mPresenterCallback;

    /* JADX INFO: renamed from: androidx.appcompat.view.menu.MenuPopupHelper$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements PopupWindow.OnDismissListener {
        public /* synthetic */ MenuPopupHelper this$0;

        @Override // android.widget.PopupWindow.OnDismissListener
        public final void onDismiss() {
            this.this$0.onDismiss();
        }
    }

    public MenuPopupHelper(Context context, MenuBuilder menuBuilder, View view, boolean z, int i, int i2) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mInternalOnDismissListener = anonymousClass1;
        this.mContext = context;
        this.mMenu = menuBuilder;
        this.mAnchorView = view;
        this.mOverflowOnly = z;
        this.mPopupStyleAttr = i;
        this.mPopupStyleRes = i2;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final MenuPopup getPopup() {
        MenuPopup menuPopup;
        if (this.mPopup == null) {
            Display defaultDisplay = ((WindowManager) this.mContext.getSystemService("window")).getDefaultDisplay();
            Point point = new Point();
            defaultDisplay.getRealSize(point);
            int iMin = Math.min(point.x, point.y);
            int dimensionPixelSize = this.mContext.getResources().getDimensionPixelSize(R.dimen.abc_cascading_menus_min_smallest_width);
            MenuBuilder menuBuilder = this.mMenu;
            boolean z = this.mOverflowOnly;
            int i = this.mPopupStyleRes;
            int i2 = this.mPopupStyleAttr;
            if (iMin >= dimensionPixelSize) {
                Context context = this.mContext;
                View view = this.mAnchorView;
                CascadingMenuPopup cascadingMenuPopup = new CascadingMenuPopup();
                cascadingMenuPopup.mPendingMenus = new ArrayList();
                cascadingMenuPopup.mShowingMenus = new ArrayList();
                CascadingMenuPopup.AnonymousClass1 anonymousClass1 = new CascadingMenuPopup.AnonymousClass1();
                anonymousClass1.this$0 = cascadingMenuPopup;
                VarHandle.storeStoreFence();
                cascadingMenuPopup.mGlobalLayoutListener = anonymousClass1;
                CascadingMenuPopup.AnonymousClass2 anonymousClass2 = new CascadingMenuPopup.AnonymousClass2();
                anonymousClass2.this$0 = cascadingMenuPopup;
                VarHandle.storeStoreFence();
                cascadingMenuPopup.mAttachStateChangeListener = anonymousClass2;
                CascadingMenuPopup.AnonymousClass3 anonymousClass3 = new CascadingMenuPopup.AnonymousClass3();
                anonymousClass3.this$0 = cascadingMenuPopup;
                VarHandle.storeStoreFence();
                cascadingMenuPopup.mMenuItemHoverListener = anonymousClass3;
                cascadingMenuPopup.mRawDropDownGravity = 0;
                cascadingMenuPopup.mDropDownGravity = 0;
                cascadingMenuPopup.mContext = context;
                cascadingMenuPopup.mAnchorView = view;
                cascadingMenuPopup.mPopupStyleAttr = i2;
                cascadingMenuPopup.mPopupStyleRes = i;
                cascadingMenuPopup.mOverflowOnly = z;
                cascadingMenuPopup.mForceShowIcon = false;
                cascadingMenuPopup.mLastPosition = view.getLayoutDirection() != 1 ? 1 : 0;
                Resources resources = context.getResources();
                cascadingMenuPopup.mMenuMaxWidth = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(R.dimen.abc_config_prefDialogWidth));
                cascadingMenuPopup.mSubMenuHoverHandler = new Handler();
                VarHandle.storeStoreFence();
                menuPopup = cascadingMenuPopup;
            } else {
                Context context2 = this.mContext;
                View view2 = this.mAnchorView;
                StandardMenuPopup standardMenuPopup = new StandardMenuPopup();
                StandardMenuPopup.AnonymousClass1 anonymousClass12 = new StandardMenuPopup.AnonymousClass1();
                anonymousClass12.this$0 = standardMenuPopup;
                VarHandle.storeStoreFence();
                standardMenuPopup.mGlobalLayoutListener = anonymousClass12;
                StandardMenuPopup.AnonymousClass2 anonymousClass22 = new StandardMenuPopup.AnonymousClass2();
                anonymousClass22.this$0 = standardMenuPopup;
                VarHandle.storeStoreFence();
                standardMenuPopup.mAttachStateChangeListener = anonymousClass22;
                standardMenuPopup.mDropDownGravity = 0;
                standardMenuPopup.mContext = context2;
                standardMenuPopup.mMenu = menuBuilder;
                standardMenuPopup.mOverflowOnly = z;
                standardMenuPopup.mAdapter = new MenuAdapter(menuBuilder, LayoutInflater.from(context2), z, R.layout.abc_popup_menu_item_layout);
                standardMenuPopup.mPopupStyleAttr = i2;
                standardMenuPopup.mPopupStyleRes = i;
                Resources resources2 = context2.getResources();
                standardMenuPopup.mPopupMaxWidth = Math.max(resources2.getDisplayMetrics().widthPixels / 2, resources2.getDimensionPixelSize(R.dimen.abc_config_prefDialogWidth));
                standardMenuPopup.mAnchorView = view2;
                standardMenuPopup.mPopup = new MenuPopupWindow(context2, null, i2, i);
                menuBuilder.addMenuPresenter(standardMenuPopup, context2);
                VarHandle.storeStoreFence();
                menuPopup = standardMenuPopup;
            }
            menuPopup.addMenu(menuBuilder);
            menuPopup.setOnDismissListener(this.mInternalOnDismissListener);
            menuPopup.setAnchorView(this.mAnchorView);
            menuPopup.setCallback(this.mPresenterCallback);
            menuPopup.setForceShowIcon(this.mForceShowIcon);
            menuPopup.setGravity(this.mDropDownGravity);
            this.mPopup = menuPopup;
        }
        return this.mPopup;
    }

    public final boolean isShowing() {
        MenuPopup menuPopup = this.mPopup;
        return menuPopup != null && menuPopup.isShowing();
    }

    public void onDismiss() {
        this.mPopup = null;
        PopupWindow.OnDismissListener onDismissListener = this.mOnDismissListener;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
    }

    public final void showPopup(int i, int i2, boolean z, boolean z2) {
        MenuPopup popup = getPopup();
        popup.setShowTitle(z2);
        if (z) {
            if ((Gravity.getAbsoluteGravity(this.mDropDownGravity, this.mAnchorView.getLayoutDirection()) & 7) == 5) {
                i -= this.mAnchorView.getWidth();
            }
            popup.setHorizontalOffset(i);
            popup.setVerticalOffset(i2);
            int i3 = (int) ((this.mContext.getResources().getDisplayMetrics().density * 48.0f) / 2.0f);
            popup.mEpicenterBounds = new Rect(i - i3, i2 - i3, i + i3, i2 + i3);
        }
        popup.show();
    }
}
