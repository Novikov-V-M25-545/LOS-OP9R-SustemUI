package com.android.systemui.navigationbar.views;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import android.os.AsyncTask;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Space;
import com.android.systemui.Dependency;
import com.android.systemui.LauncherProxyService;
import com.android.systemui.navigationbar.NavigationModeController;
import com.android.systemui.navigationbar.views.buttons.ButtonDispatcher;
import com.android.systemui.navigationbar.views.buttons.KeyButtonDrawable;
import com.android.systemui.navigationbar.views.buttons.KeyButtonView;
import com.android.systemui.navigationbar.views.buttons.ReverseLinearLayout;
import com.android.systemui.plugins.BcSmartspaceDataPlugin;
import com.android.systemui.shared.system.QuickStepContract;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public class NavigationBarInflaterView extends FrameLayout {
    public boolean mAlternativeOrder;
    SparseArray mButtonDispatchers;
    public String mCurrentLayout;
    public FrameLayout mHorizontal;
    public boolean mIsVertical;
    public LayoutInflater mLandscapeInflater;
    public View mLastLandscape;
    public View mLastPortrait;
    public final LauncherProxyService mLauncherProxyService;
    public LayoutInflater mLayoutInflater;
    public final Listener mListener;
    public int mNavBarMode;
    public FrameLayout mVertical;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Listener implements NavigationModeController.ModeChangedListener {
        public WeakReference mSelf;

        @Override // com.android.systemui.navigationbar.NavigationModeController.ModeChangedListener
        public final void onNavigationModeChanged(int i) {
            NavigationBarInflaterView navigationBarInflaterView = (NavigationBarInflaterView) this.mSelf.get();
            if (navigationBarInflaterView != null) {
                navigationBarInflaterView.mNavBarMode = i;
            }
        }
    }

    public NavigationBarInflaterView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mNavBarMode = 0;
        createInflaters();
        this.mLauncherProxyService = (LauncherProxyService) Dependency.sDependency.getDependencyInner(LauncherProxyService.class);
        Listener listener = new Listener();
        listener.mSelf = new WeakReference(this);
        VarHandle.storeStoreFence();
        this.mListener = listener;
        this.mNavBarMode = ((NavigationModeController) Dependency.sDependency.getDependencyInner(NavigationModeController.class)).addListener(listener);
    }

    public static void addAll(ButtonDispatcher buttonDispatcher, ViewGroup viewGroup) {
        for (int i = 0; i < viewGroup.getChildCount(); i++) {
            if (viewGroup.getChildAt(i).getId() == buttonDispatcher.mId) {
                buttonDispatcher.addView(viewGroup.getChildAt(i));
            }
            if (viewGroup.getChildAt(i) instanceof ViewGroup) {
                addAll(buttonDispatcher, (ViewGroup) viewGroup.getChildAt(i));
            }
        }
    }

    public static String extractButton(String str) {
        return !str.contains("[") ? str : str.substring(0, str.indexOf("["));
    }

    public final void addToDispatchers(View view) {
        SparseArray sparseArray = this.mButtonDispatchers;
        if (sparseArray != null) {
            int iIndexOfKey = sparseArray.indexOfKey(view.getId());
            if (iIndexOfKey >= 0) {
                ((ButtonDispatcher) this.mButtonDispatchers.valueAt(iIndexOfKey)).addView(view);
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                int childCount = viewGroup.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    addToDispatchers(viewGroup.getChildAt(i));
                }
            }
        }
    }

    public final void clearDispatcherViews() {
        if (this.mButtonDispatchers != null) {
            for (int i = 0; i < this.mButtonDispatchers.size(); i++) {
                ((ButtonDispatcher) this.mButtonDispatchers.valueAt(i)).mViews.clear();
            }
        }
    }

    public void createInflaters() {
        this.mLayoutInflater = LayoutInflater.from(((FrameLayout) this).mContext);
        Configuration configuration = new Configuration();
        configuration.setTo(((FrameLayout) this).mContext.getResources().getConfiguration());
        configuration.orientation = 2;
        this.mLandscapeInflater = LayoutInflater.from(((FrameLayout) this).mContext.createConfigurationContext(configuration));
    }

    public final String getDefaultLayout() {
        return getContext().getString(QuickStepContract.isGesturalMode(this.mNavBarMode) ? R.string.config_navBarLayoutHandle : this.mLauncherProxyService.shouldShowSwipeUpUI() ? R.string.config_navBarLayoutQuickstep : R.string.config_navBarLayout);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [android.widget.FrameLayout, com.android.systemui.navigationbar.views.NavigationBarInflaterView] */
    /* JADX WARN: Type inference failed for: r13v0, types: [android.view.ViewGroup] */
    /* JADX WARN: Type inference failed for: r3v12, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r3v13, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r3v14, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v23 */
    /* JADX WARN: Type inference failed for: r3v27 */
    /* JADX WARN: Type inference failed for: r3v28 */
    /* JADX WARN: Type inference failed for: r3v29 */
    /* JADX WARN: Type inference failed for: r3v30 */
    /* JADX WARN: Type inference failed for: r3v31 */
    /* JADX WARN: Type inference failed for: r3v32 */
    /* JADX WARN: Type inference failed for: r3v33 */
    /* JADX WARN: Type inference failed for: r3v34 */
    /* JADX WARN: Type inference failed for: r3v35 */
    /* JADX WARN: Type inference failed for: r3v36 */
    /* JADX WARN: Type inference failed for: r3v37 */
    /* JADX WARN: Type inference failed for: r3v38 */
    /* JADX WARN: Type inference failed for: r3v39 */
    /* JADX WARN: Type inference failed for: r3v40 */
    /* JADX WARN: Type inference failed for: r3v41 */
    /* JADX WARN: Type inference failed for: r4v28, types: [android.widget.RelativeLayout, com.android.systemui.navigationbar.views.buttons.ReverseLinearLayout$ReverseRelativeLayout] */
    public final void inflateButtons(String[] strArr, ViewGroup viewGroup, boolean z, boolean z2) {
        ?? Inflate;
        for (String str : strArr) {
            LayoutInflater layoutInflater = z ? this.mLandscapeInflater : this.mLayoutInflater;
            String strExtractButton = extractButton(str);
            if ("left".equals(strExtractButton)) {
                strExtractButton = extractButton("space");
            } else if ("right".equals(strExtractButton)) {
                strExtractButton = extractButton("menu_ime");
            }
            if (BcSmartspaceDataPlugin.UI_SURFACE_HOME_SCREEN.equals(strExtractButton)) {
                Inflate = layoutInflater.inflate(R.layout.home, (ViewGroup) viewGroup, false);
            } else if ("back".equals(strExtractButton)) {
                Inflate = layoutInflater.inflate(R.layout.back, (ViewGroup) viewGroup, false);
            } else if ("recent".equals(strExtractButton)) {
                Inflate = layoutInflater.inflate(R.layout.recent_apps, (ViewGroup) viewGroup, false);
            } else if ("menu_ime".equals(strExtractButton)) {
                Inflate = layoutInflater.inflate(R.layout.menu_ime, (ViewGroup) viewGroup, false);
            } else if ("space".equals(strExtractButton)) {
                Inflate = layoutInflater.inflate(R.layout.nav_key_space, (ViewGroup) viewGroup, false);
            } else if ("clipboard".equals(strExtractButton)) {
                Inflate = layoutInflater.inflate(R.layout.clipboard, (ViewGroup) viewGroup, false);
            } else if ("contextual".equals(strExtractButton)) {
                Inflate = layoutInflater.inflate(R.layout.contextual, (ViewGroup) viewGroup, false);
            } else if ("home_handle".equals(strExtractButton)) {
                Inflate = layoutInflater.inflate(R.layout.home_handle, (ViewGroup) viewGroup, false);
            } else if ("ime_switcher".equals(strExtractButton)) {
                Inflate = layoutInflater.inflate(R.layout.ime_switcher, (ViewGroup) viewGroup, false);
            } else if (strExtractButton.startsWith("key")) {
                String strSubstring = !strExtractButton.contains(":") ? null : strExtractButton.substring(strExtractButton.indexOf(":") + 1, strExtractButton.indexOf(")"));
                int i = !strExtractButton.contains("(") ? 1 : Integer.parseInt(strExtractButton.substring(strExtractButton.indexOf("(") + 1, strExtractButton.indexOf(":")));
                View viewInflate = layoutInflater.inflate(R.layout.custom_key, (ViewGroup) viewGroup, false);
                final KeyButtonView keyButtonView = (KeyButtonView) viewInflate;
                keyButtonView.mCode = i;
                Inflate = viewInflate;
                if (strSubstring != null) {
                    if (strSubstring.contains(":")) {
                        new AsyncTask() { // from class: com.android.systemui.navigationbar.views.buttons.KeyButtonView.2
                            public AnonymousClass2() {
                            }

                            @Override // android.os.AsyncTask
                            public final Object doInBackground(Object[] objArr) {
                                return ((Icon[]) objArr)[0].loadDrawable(((ImageView) KeyButtonView.this).mContext);
                            }

                            @Override // android.os.AsyncTask
                            public final void onPostExecute(Object obj) {
                                KeyButtonView.this.setImageDrawable((Drawable) obj);
                            }
                        }.execute(Icon.createWithContentUri(strSubstring));
                        Inflate = viewInflate;
                    } else {
                        Inflate = viewInflate;
                        if (strSubstring.contains("/")) {
                            int iIndexOf = strSubstring.indexOf(47);
                            new AsyncTask() { // from class: com.android.systemui.navigationbar.views.buttons.KeyButtonView.2
                                public AnonymousClass2() {
                                }

                                @Override // android.os.AsyncTask
                                public final Object doInBackground(Object[] objArr) {
                                    return ((Icon[]) objArr)[0].loadDrawable(((ImageView) KeyButtonView.this).mContext);
                                }

                                @Override // android.os.AsyncTask
                                public final void onPostExecute(Object obj) {
                                    KeyButtonView.this.setImageDrawable((Drawable) obj);
                                }
                            }.execute(Icon.createWithResource(strSubstring.substring(0, iIndexOf), Integer.parseInt(strSubstring.substring(iIndexOf + 1))));
                            Inflate = viewInflate;
                        }
                    }
                }
            } else {
                Inflate = 0;
            }
            if (Inflate != 0) {
                String strSubstring2 = str.contains("[") ? str.substring(str.indexOf("[") + 1, str.indexOf("]")) : null;
                if (strSubstring2 != null) {
                    if (strSubstring2.contains("W") || strSubstring2.contains("A")) {
                        ?? reverseRelativeLayout = new ReverseLinearLayout.ReverseRelativeLayout(((FrameLayout) this).mContext);
                        reverseRelativeLayout.mDefaultGravity = 0;
                        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(Inflate.getLayoutParams());
                        int i2 = z ? z2 ? 48 : 80 : z2 ? 8388611 : 8388613;
                        if (strSubstring2.endsWith("WC")) {
                            i2 = 17;
                        } else if (strSubstring2.endsWith("C")) {
                            i2 = 16;
                        }
                        reverseRelativeLayout.mDefaultGravity = i2;
                        reverseRelativeLayout.setGravity(i2);
                        reverseRelativeLayout.addView(Inflate, layoutParams);
                        if (strSubstring2.contains("W")) {
                            reverseRelativeLayout.setLayoutParams(new LinearLayout.LayoutParams(0, -1, Float.parseFloat(strSubstring2.substring(0, strSubstring2.indexOf("W")))));
                        } else {
                            reverseRelativeLayout.setLayoutParams(new LinearLayout.LayoutParams((int) (Float.parseFloat(strSubstring2.substring(0, strSubstring2.indexOf("A"))) * ((FrameLayout) this).mContext.getResources().getDisplayMetrics().density), -1));
                        }
                        reverseRelativeLayout.setClipChildren(false);
                        reverseRelativeLayout.setClipToPadding(false);
                        Inflate = reverseRelativeLayout;
                    } else {
                        Inflate.getLayoutParams().width = (int) (r4.width * Float.parseFloat(strSubstring2));
                    }
                }
                viewGroup.addView(Inflate);
                addToDispatchers(Inflate);
                View view = z ? this.mLastLandscape : this.mLastPortrait;
                boolean z3 = Inflate instanceof ReverseLinearLayout.ReverseRelativeLayout;
                ?? childAt = Inflate;
                if (z3) {
                    childAt = ((ReverseLinearLayout.ReverseRelativeLayout) Inflate).getChildAt(0);
                }
                if (view != null) {
                    childAt.setAccessibilityTraversalAfter(view.getId());
                }
                if (z) {
                    this.mLastLandscape = childAt;
                } else {
                    this.mLastPortrait = childAt;
                }
            }
        }
    }

    public final void inflateLayout(String str) {
        this.mCurrentLayout = str;
        if (str == null) {
            str = getDefaultLayout();
        }
        String[] strArrSplit = str.split(";", 3);
        if (strArrSplit.length != 3) {
            Log.d("NavBarInflater", "Invalid layout.");
            strArrSplit = getDefaultLayout().split(";", 3);
        }
        String[] strArrSplit2 = strArrSplit[0].split(",");
        String[] strArrSplit3 = strArrSplit[1].split(",");
        String[] strArrSplit4 = strArrSplit[2].split(",");
        inflateButtons(strArrSplit2, (ViewGroup) this.mHorizontal.findViewById(R.id.ends_group), false, true);
        inflateButtons(strArrSplit2, (ViewGroup) this.mVertical.findViewById(R.id.ends_group), true, true);
        inflateButtons(strArrSplit3, (ViewGroup) this.mHorizontal.findViewById(R.id.center_group), false, false);
        inflateButtons(strArrSplit3, (ViewGroup) this.mVertical.findViewById(R.id.center_group), true, false);
        ((LinearLayout) this.mHorizontal.findViewById(R.id.ends_group)).addView(new Space(((FrameLayout) this).mContext), new LinearLayout.LayoutParams(0, 0, 1.0f));
        ((LinearLayout) this.mVertical.findViewById(R.id.ends_group)).addView(new Space(((FrameLayout) this).mContext), new LinearLayout.LayoutParams(0, 0, 1.0f));
        inflateButtons(strArrSplit4, (ViewGroup) this.mHorizontal.findViewById(R.id.ends_group), false, false);
        inflateButtons(strArrSplit4, (ViewGroup) this.mVertical.findViewById(R.id.ends_group), true, false);
        updateButtonDispatchersCurrentView();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        ((NavigationModeController) Dependency.sDependency.getDependencyInner(NavigationModeController.class)).removeListener(this.mListener);
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        removeAllViews();
        FrameLayout frameLayout = (FrameLayout) this.mLayoutInflater.inflate(R.layout.navigation_layout, (ViewGroup) this, false);
        this.mHorizontal = frameLayout;
        addView(frameLayout);
        FrameLayout frameLayout2 = (FrameLayout) this.mLayoutInflater.inflate(R.layout.navigation_layout_vertical, (ViewGroup) this, false);
        this.mVertical = frameLayout2;
        addView(frameLayout2);
        updateAlternativeOrder();
        clearDispatcherViews();
        ViewGroup viewGroup = (ViewGroup) this.mHorizontal.findViewById(R.id.nav_buttons);
        for (int i = 0; i < viewGroup.getChildCount(); i++) {
            ((ViewGroup) viewGroup.getChildAt(i)).removeAllViews();
        }
        ViewGroup viewGroup2 = (ViewGroup) this.mVertical.findViewById(R.id.nav_buttons);
        for (int i2 = 0; i2 < viewGroup2.getChildCount(); i2++) {
            ((ViewGroup) viewGroup2.getChildAt(i2)).removeAllViews();
        }
        inflateLayout(getDefaultLayout());
    }

    public final void updateAlternativeOrder() {
        updateAlternativeOrder(this.mHorizontal.findViewById(R.id.ends_group));
        updateAlternativeOrder(this.mHorizontal.findViewById(R.id.center_group));
        updateAlternativeOrder(this.mVertical.findViewById(R.id.ends_group));
        updateAlternativeOrder(this.mVertical.findViewById(R.id.center_group));
    }

    public final void updateButtonDispatchersCurrentView() {
        if (this.mButtonDispatchers != null) {
            FrameLayout frameLayout = this.mIsVertical ? this.mVertical : this.mHorizontal;
            for (int i = 0; i < this.mButtonDispatchers.size(); i++) {
                ButtonDispatcher buttonDispatcher = (ButtonDispatcher) this.mButtonDispatchers.valueAt(i);
                View viewFindViewById = frameLayout.findViewById(buttonDispatcher.mId);
                buttonDispatcher.mCurrentView = viewFindViewById;
                KeyButtonDrawable keyButtonDrawable = buttonDispatcher.mImageDrawable;
                if (keyButtonDrawable != null) {
                    keyButtonDrawable.setCallback(viewFindViewById);
                }
                View view = buttonDispatcher.mCurrentView;
                if (view != null) {
                    view.setTranslationX(0.0f);
                    buttonDispatcher.mCurrentView.setTranslationY(0.0f);
                    buttonDispatcher.mCurrentView.setTranslationZ(0.0f);
                }
            }
        }
    }

    public final void updateAlternativeOrder(View view) {
        if (view instanceof ReverseLinearLayout) {
            ReverseLinearLayout reverseLinearLayout = (ReverseLinearLayout) view;
            reverseLinearLayout.mIsAlternativeOrder = this.mAlternativeOrder;
            reverseLinearLayout.updateOrder();
        }
    }
}
