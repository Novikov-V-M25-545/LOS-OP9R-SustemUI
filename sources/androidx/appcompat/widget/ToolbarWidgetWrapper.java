package androidx.appcompat.widget;

import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.Window;
import androidx.appcompat.view.menu.ActionMenuItem;
import androidx.core.view.ViewCompat;
import androidx.core.view.ViewPropertyAnimatorCompat;
import androidx.core.view.ViewPropertyAnimatorListenerAdapter;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ToolbarWidgetWrapper {
    public ActionMenuPresenter mActionMenuPresenter;
    public View mCustomView;
    public int mDefaultNavigationContentDescription;
    public Drawable mDefaultNavigationIcon;
    public int mDisplayOpts;
    public CharSequence mHomeDescription;
    public Drawable mIcon;
    public Drawable mLogo;
    public boolean mMenuPrepared;
    public Drawable mNavIcon;
    public CharSequence mSubtitle;
    public CharSequence mTitle;
    public boolean mTitleSet;
    public Toolbar mToolbar;
    public Window.Callback mWindowCallback;

    /* JADX INFO: renamed from: androidx.appcompat.widget.ToolbarWidgetWrapper$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements View.OnClickListener {
        public ActionMenuItem mNavItem;
        public /* synthetic */ ToolbarWidgetWrapper this$0;

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            ToolbarWidgetWrapper toolbarWidgetWrapper = this.this$0;
            Window.Callback callback = toolbarWidgetWrapper.mWindowCallback;
            if (callback == null || !toolbarWidgetWrapper.mMenuPrepared) {
                return;
            }
            callback.onMenuItemSelected(0, this.mNavItem);
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.ToolbarWidgetWrapper$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 extends ViewPropertyAnimatorListenerAdapter {
        public boolean mCanceled;
        public /* synthetic */ ToolbarWidgetWrapper this$0;
        public /* synthetic */ int val$visibility;

        @Override // androidx.core.view.ViewPropertyAnimatorListenerAdapter, androidx.core.view.ViewPropertyAnimatorListener
        public final void onAnimationCancel() {
            this.mCanceled = true;
        }

        @Override // androidx.core.view.ViewPropertyAnimatorListener
        public final void onAnimationEnd() {
            if (this.mCanceled) {
                return;
            }
            this.this$0.mToolbar.setVisibility(this.val$visibility);
        }

        @Override // androidx.core.view.ViewPropertyAnimatorListenerAdapter, androidx.core.view.ViewPropertyAnimatorListener
        public final void onAnimationStart() {
            this.this$0.mToolbar.setVisibility(0);
        }
    }

    public final void setDisplayOptions(int i) {
        View view;
        Toolbar toolbar = this.mToolbar;
        int i2 = this.mDisplayOpts ^ i;
        this.mDisplayOpts = i;
        if (i2 != 0) {
            if ((i2 & 4) != 0) {
                if ((i & 4) != 0) {
                    updateHomeAccessibility();
                }
                if ((this.mDisplayOpts & 4) != 0) {
                    Drawable drawable = this.mNavIcon;
                    if (drawable == null) {
                        drawable = this.mDefaultNavigationIcon;
                    }
                    toolbar.setNavigationIcon(drawable);
                } else {
                    toolbar.setNavigationIcon(null);
                }
            }
            if ((i2 & 3) != 0) {
                updateToolbarLogo();
            }
            if ((i2 & 8) != 0) {
                if ((i & 8) != 0) {
                    toolbar.setTitle(this.mTitle);
                    toolbar.setSubtitle(this.mSubtitle);
                } else {
                    toolbar.setTitle(null);
                    toolbar.setSubtitle(null);
                }
            }
            if ((i2 & 16) == 0 || (view = this.mCustomView) == null) {
                return;
            }
            if ((i & 16) != 0) {
                toolbar.addView(view);
            } else {
                toolbar.removeView(view);
            }
        }
    }

    public final ViewPropertyAnimatorCompat setupAnimatorToVisibility(int i, long j) {
        ViewPropertyAnimatorCompat viewPropertyAnimatorCompatAnimate = ViewCompat.animate(this.mToolbar);
        viewPropertyAnimatorCompatAnimate.alpha(i == 0 ? 1.0f : 0.0f);
        viewPropertyAnimatorCompatAnimate.setDuration(j);
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        anonymousClass2.val$visibility = i;
        anonymousClass2.mCanceled = false;
        VarHandle.storeStoreFence();
        viewPropertyAnimatorCompatAnimate.setListener(anonymousClass2);
        return viewPropertyAnimatorCompatAnimate;
    }

    public final void updateHomeAccessibility() {
        Toolbar toolbar = this.mToolbar;
        if ((this.mDisplayOpts & 4) != 0) {
            if (!TextUtils.isEmpty(this.mHomeDescription)) {
                toolbar.setNavigationContentDescription(this.mHomeDescription);
            } else {
                int i = this.mDefaultNavigationContentDescription;
                toolbar.setNavigationContentDescription(i != 0 ? toolbar.getContext().getText(i) : null);
            }
        }
    }

    public final void updateToolbarLogo() {
        Drawable drawable;
        int i = this.mDisplayOpts;
        if ((i & 2) == 0) {
            drawable = null;
        } else if ((i & 1) == 0 || (drawable = this.mLogo) == null) {
            drawable = this.mIcon;
        }
        this.mToolbar.setLogo(drawable);
    }
}
