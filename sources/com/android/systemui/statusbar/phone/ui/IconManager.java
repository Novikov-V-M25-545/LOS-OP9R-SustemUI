package com.android.systemui.statusbar.phone.ui;

import android.R;
import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.collection.MutableIntObjectMap;
import com.android.internal.statusbar.StatusBarIcon;
import com.android.systemui.demomode.DemoModeCommandReceiver;
import com.android.systemui.kairos.KairosNetwork;
import com.android.systemui.plugins.DarkIconDispatcher;
import com.android.systemui.statusbar.StatusBarIconView;
import com.android.systemui.statusbar.StatusIconDisplayable;
import com.android.systemui.statusbar.connectivity.ui.MobileContextProvider;
import com.android.systemui.statusbar.phone.DemoStatusIcons;
import com.android.systemui.statusbar.phone.StatusBarIconHolder;
import com.android.systemui.statusbar.phone.StatusBarLocation;
import com.android.systemui.statusbar.phone.StatusIconContainer;
import com.android.systemui.statusbar.pipeline.mobile.ui.MobileUiAdapter;
import com.android.systemui.statusbar.pipeline.mobile.ui.MobileViewLogger;
import com.android.systemui.statusbar.pipeline.mobile.ui.binder.MobileIconsBinder;
import com.android.systemui.statusbar.pipeline.mobile.ui.view.ModernStatusBarMobileView;
import com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.MobileIconsViewModel;
import com.android.systemui.statusbar.pipeline.shared.ui.view.ModernStatusBarView;
import com.android.systemui.statusbar.pipeline.wifi.ui.WifiUiAdapter;
import com.android.systemui.statusbar.pipeline.wifi.ui.view.ModernStatusBarWifiView;
import com.android.systemui.statusbar.pipeline.wifi.ui.viewmodel.LocationBasedWifiViewModel;
import com.android.systemui.util.Assert;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class IconManager implements DemoModeCommandReceiver {
    public final CoroutineScope mAppScope;
    public final Map mBindableIcons;
    public final ArrayList mBlockList;
    public final Context mContext;
    public StatusBarIconControllerImpl mController;
    public DemoStatusIcons mDemoStatusIcons;
    public final boolean mDemoable;
    public final ViewGroup mGroup;
    public int mIconSize;
    public boolean mIsInDemoMode;
    public final KairosNetwork mKairosNetwork;
    public final StatusBarLocation mLocation;
    public final MobileContextProvider mMobileContextProvider;
    public final MobileIconsViewModel mMobileIconsViewModel;
    public final Lazy mMobileUiAdapterKairos;
    public boolean mShouldLog;
    public final LocationBasedWifiViewModel mWifiViewModel;

    public IconManager(ViewGroup viewGroup, StatusBarLocation statusBarLocation, WifiUiAdapter wifiUiAdapter, MobileUiAdapter mobileUiAdapter, Lazy lazy, MobileContextProvider mobileContextProvider, KairosNetwork kairosNetwork, CoroutineScope coroutineScope) {
        new MutableIntObjectMap((Object) null);
        this.mBindableIcons = new HashMap();
        this.mShouldLog = false;
        this.mDemoable = true;
        this.mBlockList = new ArrayList();
        this.mGroup = viewGroup;
        this.mMobileContextProvider = mobileContextProvider;
        Context context = viewGroup.getContext();
        this.mContext = context;
        this.mLocation = statusBarLocation;
        this.mKairosNetwork = kairosNetwork;
        this.mAppScope = coroutineScope;
        this.mIconSize = context.getResources().getDimensionPixelSize(R.dimen.text_size_small_material);
        MobileIconsViewModel mobileIconsViewModel = mobileUiAdapter.mobileIconsViewModel;
        this.mMobileIconsViewModel = mobileIconsViewModel;
        MobileIconsBinder.bind(viewGroup, mobileIconsViewModel);
        this.mMobileUiAdapterKairos = lazy;
        this.mWifiViewModel = wifiUiAdapter.bindGroup(viewGroup, statusBarLocation);
    }

    public final StatusIconDisplayable addHolder(int i, String str, boolean z, StatusBarIconHolder statusBarIconHolder) {
        if (this.mBlockList.contains(str)) {
            z = true;
        }
        int type = statusBarIconHolder.getType();
        if (type == 0) {
            StatusBarIcon statusBarIcon = statusBarIconHolder.icon;
            StatusBarIconView statusBarIconView = new StatusBarIconView(this.mContext, str, null, z);
            statusBarIconView.set(statusBarIcon);
            this.mGroup.addView(statusBarIconView, i, onCreateLayoutParams(statusBarIcon.shape));
            return statusBarIconView;
        }
        if (type != 3) {
            if (type == 4) {
                Context context = this.mContext;
                LocationBasedWifiViewModel locationBasedWifiViewModel = this.mWifiViewModel;
                ModernStatusBarWifiView modernStatusBarWifiViewConstructAndBind = ModernStatusBarWifiView.constructAndBind(context, str, locationBasedWifiViewModel);
                this.mGroup.addView(modernStatusBarWifiViewConstructAndBind, i, onCreateLayoutParams(StatusBarIcon.Shape.WRAP_CONTENT));
                if (this.mIsInDemoMode) {
                    this.mDemoStatusIcons.addModernWifiView(locationBasedWifiViewModel);
                }
                return modernStatusBarWifiViewConstructAndBind;
            }
            if (type != 5) {
                return null;
            }
            StatusBarIconHolder.BindableIconHolder bindableIconHolder = (StatusBarIconHolder.BindableIconHolder) statusBarIconHolder;
            this.mBindableIcons.put(bindableIconHolder.slot, bindableIconHolder);
            ModernStatusBarView modernStatusBarViewCreateAndBind = bindableIconHolder.initializer.createAndBind(this.mContext);
            this.mGroup.addView(modernStatusBarViewCreateAndBind, i, onCreateLayoutParams(StatusBarIcon.Shape.WRAP_CONTENT));
            if (this.mIsInDemoMode) {
                this.mDemoStatusIcons.addBindableIcon(bindableIconHolder);
            }
            return modernStatusBarViewCreateAndBind;
        }
        int i2 = statusBarIconHolder.tag;
        Context context2 = this.mContext;
        MobileContextProvider mobileContextProvider = this.mMobileContextProvider;
        Context mobileContextForSub = mobileContextProvider.getMobileContextForSub(i2, context2);
        MobileIconsViewModel mobileIconsViewModel = this.mMobileIconsViewModel;
        ModernStatusBarMobileView modernStatusBarMobileViewConstructAndBind = ModernStatusBarMobileView.constructAndBind(mobileContextForSub, mobileIconsViewModel.logger, str, mobileIconsViewModel.viewModelForSub(i2, this.mLocation));
        this.mGroup.addView(modernStatusBarMobileViewConstructAndBind, i, onCreateLayoutParams(StatusBarIcon.Shape.WRAP_CONTENT));
        if (this.mIsInDemoMode) {
            Context mobileContextForSub2 = mobileContextProvider.getMobileContextForSub(i2, this.mContext);
            DemoStatusIcons demoStatusIcons = this.mDemoStatusIcons;
            MobileViewLogger mobileViewLogger = mobileIconsViewModel.logger;
            demoStatusIcons.getClass();
            Log.d("DemoStatusIcons", "addModernMobileView (subId=" + i2 + ")");
            ModernStatusBarMobileView modernStatusBarMobileViewConstructAndBind2 = ModernStatusBarMobileView.constructAndBind(mobileContextForSub2, mobileViewLogger, "mobile", demoStatusIcons.mMobileIconsViewModel.viewModelForSub(i2, demoStatusIcons.mLocation));
            demoStatusIcons.mModernMobileViews.add(modernStatusBarMobileViewConstructAndBind2);
            demoStatusIcons.addView(modernStatusBarMobileViewConstructAndBind2, demoStatusIcons.getChildCount(), new LinearLayout.LayoutParams(-2, demoStatusIcons.mIconSize));
        }
        return modernStatusBarMobileViewConstructAndBind;
    }

    public DemoStatusIcons createDemoStatusIcons() {
        LinearLayout linearLayout = (LinearLayout) this.mGroup;
        int i = this.mIconSize;
        DemoStatusIcons demoStatusIcons = new DemoStatusIcons(linearLayout.getContext());
        demoStatusIcons.mModernMobileViews = new ArrayList();
        new MutableIntObjectMap((Object) null);
        demoStatusIcons.mStatusIcons = linearLayout;
        demoStatusIcons.mIconSize = i;
        demoStatusIcons.mColor = -1;
        demoStatusIcons.mContrastColor = DarkIconDispatcher.DEFAULT_INVERSE_ICON_TINT;
        demoStatusIcons.mMobileIconsViewModel = this.mMobileIconsViewModel;
        demoStatusIcons.mLocation = this.mLocation;
        if (linearLayout instanceof StatusIconContainer) {
            demoStatusIcons.mShouldRestrictIcons = ((StatusIconContainer) linearLayout).mShouldRestrictIcons;
        } else {
            demoStatusIcons.mShouldRestrictIcons = false;
        }
        demoStatusIcons.setLayoutParams(linearLayout.getLayoutParams());
        demoStatusIcons.setPadding(linearLayout.getPaddingLeft(), linearLayout.getPaddingTop(), linearLayout.getPaddingRight(), linearLayout.getPaddingBottom());
        demoStatusIcons.setOrientation(linearLayout.getOrientation());
        demoStatusIcons.setGravity(16);
        ViewGroup viewGroup = (ViewGroup) linearLayout.getParent();
        viewGroup.addView(demoStatusIcons, viewGroup.indexOfChild(linearLayout));
        VarHandle.storeStoreFence();
        return demoStatusIcons;
    }

    public void destroy() {
        this.mGroup.removeAllViews();
    }

    @Override // com.android.systemui.demomode.DemoModeCommandReceiver
    public final void dispatchDemoCommand(Bundle bundle, String str) {
        if (this.mDemoable) {
            this.mDemoStatusIcons.dispatchDemoCommand(bundle, str);
        }
    }

    public void exitDemoMode() {
        DemoStatusIcons demoStatusIcons = this.mDemoStatusIcons;
        ((ViewGroup) demoStatusIcons.getParent()).removeView(demoStatusIcons);
        this.mDemoStatusIcons = null;
    }

    public LinearLayout.LayoutParams onCreateLayoutParams(StatusBarIcon.Shape shape) {
        return new LinearLayout.LayoutParams(shape == StatusBarIcon.Shape.FIXED_SPACE ? this.mIconSize : -2, this.mIconSize);
    }

    @Override // com.android.systemui.demomode.DemoModeCommandReceiver
    public final void onDemoModeFinished() {
        DemoStatusIcons demoStatusIcons = this.mDemoStatusIcons;
        if (demoStatusIcons != null) {
            demoStatusIcons.onDemoModeFinished();
            exitDemoMode();
            this.mIsInDemoMode = false;
        }
    }

    @Override // com.android.systemui.demomode.DemoModeCommandReceiver
    public final void onDemoModeStarted() {
        this.mIsInDemoMode = true;
        if (this.mDemoStatusIcons == null) {
            DemoStatusIcons demoStatusIconsCreateDemoStatusIcons = createDemoStatusIcons();
            this.mDemoStatusIcons = demoStatusIconsCreateDemoStatusIcons;
            demoStatusIconsCreateDemoStatusIcons.addModernWifiView(this.mWifiViewModel);
            Iterator it = this.mBindableIcons.values().iterator();
            while (it.hasNext()) {
                this.mDemoStatusIcons.addBindableIcon((StatusBarIconHolder.BindableIconHolder) it.next());
            }
        }
        this.mDemoStatusIcons.onDemoModeStarted();
    }

    public abstract void onIconAdded(int i, String str, boolean z, StatusBarIconHolder statusBarIconHolder);

    public void onRemoveIcon(int i) {
        if (this.mIsInDemoMode) {
            DemoStatusIcons demoStatusIcons = this.mDemoStatusIcons;
            StatusIconDisplayable statusIconDisplayable = (StatusIconDisplayable) this.mGroup.getChildAt(i);
            demoStatusIcons.getClass();
            ModernStatusBarMobileView modernStatusBarMobileView = null;
            if (statusIconDisplayable.getSlot().equals("wifi")) {
                if (statusIconDisplayable instanceof ModernStatusBarWifiView) {
                    Log.d("DemoStatusIcons", "onRemoveIcon: removing modern wifi view");
                    demoStatusIcons.removeView(demoStatusIcons.mModernWifiView);
                    demoStatusIcons.mModernWifiView = null;
                }
            } else if (statusIconDisplayable instanceof ModernStatusBarMobileView) {
                ModernStatusBarMobileView modernStatusBarMobileView2 = (ModernStatusBarMobileView) statusIconDisplayable;
                ArrayList arrayList = demoStatusIcons.mModernMobileViews;
                int size = arrayList.size();
                int i2 = 0;
                while (true) {
                    if (i2 >= size) {
                        break;
                    }
                    Object obj = arrayList.get(i2);
                    i2++;
                    ModernStatusBarMobileView modernStatusBarMobileView3 = (ModernStatusBarMobileView) obj;
                    if (modernStatusBarMobileView3.subId == modernStatusBarMobileView2.subId) {
                        modernStatusBarMobileView = modernStatusBarMobileView3;
                        break;
                    }
                }
                if (modernStatusBarMobileView != null) {
                    demoStatusIcons.removeView(modernStatusBarMobileView);
                    demoStatusIcons.mModernMobileViews.remove(modernStatusBarMobileView);
                }
            }
        }
        this.mGroup.removeViewAt(i);
    }

    public void onSetIcon(int i, StatusBarIcon statusBarIcon) {
        StatusBarIconView statusBarIconView = (StatusBarIconView) this.mGroup.getChildAt(i);
        ViewGroup.LayoutParams layoutParams = statusBarIconView.getLayoutParams();
        LinearLayout.LayoutParams layoutParamsOnCreateLayoutParams = onCreateLayoutParams(statusBarIcon.shape);
        if (((ViewGroup.LayoutParams) layoutParamsOnCreateLayoutParams).width != layoutParams.width || ((ViewGroup.LayoutParams) layoutParamsOnCreateLayoutParams).height != layoutParams.height) {
            statusBarIconView.setLayoutParams(layoutParamsOnCreateLayoutParams);
        }
        statusBarIconView.set(statusBarIcon);
    }

    public final void setBlockList(List list) {
        Assert.isMainThread();
        this.mBlockList.clear();
        this.mBlockList.addAll(list);
        StatusBarIconControllerImpl statusBarIconControllerImpl = this.mController;
        if (statusBarIconControllerImpl != null) {
            destroy();
            statusBarIconControllerImpl.mIconGroups.remove(this);
            statusBarIconControllerImpl.addIconGroup(this);
        }
    }
}
