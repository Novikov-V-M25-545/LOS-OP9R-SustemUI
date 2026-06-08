package com.android.systemui.statusbar.phone;

import android.R;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.Region;
import android.util.Log;
import android.view.DisplayCutout;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.WindowInsets;
import com.android.internal.policy.SystemBarUtils;
import com.android.systemui.Dumpable;
import com.android.systemui.ScreenDecorations;
import com.android.systemui.bouncer.domain.interactor.AlternateBouncerInteractor;
import com.android.systemui.bouncer.domain.interactor.PrimaryBouncerInteractor;
import com.android.systemui.communal.domain.interactor.CommunalSceneInteractor;
import com.android.systemui.shade.NotificationShadeWindowControllerImpl;
import com.android.systemui.shade.NotificationShadeWindowView;
import com.android.systemui.shade.domain.interactor.ShadeInteractor;
import com.android.systemui.shade.domain.interactor.ShadeInteractorImpl;
import com.android.systemui.statusbar.NotificationShadeWindowController;
import com.android.systemui.statusbar.notification.headsup.HeadsUpManager;
import com.android.systemui.statusbar.notification.headsup.HeadsUpManagerImpl;
import com.android.systemui.statusbar.notification.headsup.OnHeadsUpChangedListener;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.android.systemui.util.kotlin.JavaAdapter;
import dagger.internal.Provider;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ShadeTouchableRegionManager implements Dumpable {
    public final AlternateBouncerInteractor mAlternateBouncerInteractor;
    public final Context mContext;
    public int mDisplayCutoutTouchableRegionSize;
    public final HeadsUpManager mHeadsUpManager;
    public View mNotificationPanelView;
    public final NotificationShadeWindowController mNotificationShadeWindowController;
    public NotificationShadeWindowView mNotificationShadeWindowView;
    public final ShadeTouchableRegionManager$$ExternalSyntheticLambda4 mOnComputeInternalInsetsListener;
    public final PrimaryBouncerInteractor mPrimaryBouncerInteractor;
    public int mStatusBarHeight;
    public final UnlockedScreenOffAnimationController mUnlockedScreenOffAnimationController;
    public boolean mIsAnyShadeExpanded = false;
    public final boolean mIsSceneGone = false;
    public boolean mShouldAdjustInsets = false;
    public boolean mForceCollapsedUntilLayout = false;
    public Boolean mCommunalVisible = Boolean.FALSE;
    public final Region mTouchableRegion = new Region();
    public final Rect mShadeBounds = null;

    /* JADX INFO: renamed from: com.android.systemui.statusbar.phone.ShadeTouchableRegionManager$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements ConfigurationController.ConfigurationListener {
        public /* synthetic */ ShadeTouchableRegionManager this$0;

        @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
        public final void onDensityOrFontScaleChanged() {
            this.this$0.initResources();
        }

        @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
        public final void onThemeChanged() {
            this.this$0.initResources();
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.statusbar.phone.ShadeTouchableRegionManager$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements OnHeadsUpChangedListener {
        public /* synthetic */ ShadeTouchableRegionManager this$0;

        @Override // com.android.systemui.statusbar.notification.headsup.OnHeadsUpChangedListener
        public final void onHeadsUpPinnedModeChanged(boolean z) {
            if (Log.isLoggable("TouchableRegionManager", 5)) {
                Log.w("TouchableRegionManager", "onHeadsUpPinnedModeChanged");
            }
            this.this$0.updateTouchableRegion();
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.statusbar.phone.ShadeTouchableRegionManager$3, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass3 implements View.OnLayoutChangeListener {
        public /* synthetic */ ShadeTouchableRegionManager this$0;

        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            if (this.this$0.mNotificationPanelView.isVisibleToUser()) {
                return;
            }
            this.this$0.mNotificationPanelView.removeOnLayoutChangeListener(this);
            ShadeTouchableRegionManager shadeTouchableRegionManager = this.this$0;
            shadeTouchableRegionManager.mForceCollapsedUntilLayout = false;
            shadeTouchableRegionManager.updateTouchableRegion();
        }
    }

    public ShadeTouchableRegionManager(Context context, NotificationShadeWindowController notificationShadeWindowController, ConfigurationController configurationController, HeadsUpManager headsUpManager, ShadeInteractor shadeInteractor, JavaAdapter javaAdapter, UnlockedScreenOffAnimationController unlockedScreenOffAnimationController, PrimaryBouncerInteractor primaryBouncerInteractor, AlternateBouncerInteractor alternateBouncerInteractor, CommunalSceneInteractor communalSceneInteractor, Provider provider, Provider provider2) {
        this.mContext = context;
        initResources();
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        configurationController.addCallback(anonymousClass1);
        this.mHeadsUpManager = headsUpManager;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        HeadsUpManagerImpl headsUpManagerImpl = (HeadsUpManagerImpl) headsUpManager;
        headsUpManagerImpl.addListener(anonymousClass2);
        ShadeTouchableRegionManager$$ExternalSyntheticLambda0 shadeTouchableRegionManager$$ExternalSyntheticLambda0 = new ShadeTouchableRegionManager$$ExternalSyntheticLambda0();
        shadeTouchableRegionManager$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        headsUpManagerImpl.mHeadsUpPhoneListeners.add(shadeTouchableRegionManager$$ExternalSyntheticLambda0);
        this.mNotificationShadeWindowController = notificationShadeWindowController;
        ShadeTouchableRegionManager$$ExternalSyntheticLambda1 shadeTouchableRegionManager$$ExternalSyntheticLambda1 = new ShadeTouchableRegionManager$$ExternalSyntheticLambda1();
        shadeTouchableRegionManager$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        ((NotificationShadeWindowControllerImpl) notificationShadeWindowController).mForcePluginOpenListener = shadeTouchableRegionManager$$ExternalSyntheticLambda1;
        this.mUnlockedScreenOffAnimationController = unlockedScreenOffAnimationController;
        Flow flowIsAnyExpanded = ((ShadeInteractorImpl) shadeInteractor).baseShadeInteractor.isAnyExpanded();
        ShadeTouchableRegionManager$$ExternalSyntheticLambda2 shadeTouchableRegionManager$$ExternalSyntheticLambda2 = new ShadeTouchableRegionManager$$ExternalSyntheticLambda2(0);
        shadeTouchableRegionManager$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        javaAdapter.alwaysCollectFlow(flowIsAnyExpanded, shadeTouchableRegionManager$$ExternalSyntheticLambda2);
        Flow flow = communalSceneInteractor.isCommunalVisible;
        ShadeTouchableRegionManager$$ExternalSyntheticLambda2 shadeTouchableRegionManager$$ExternalSyntheticLambda22 = new ShadeTouchableRegionManager$$ExternalSyntheticLambda2(1);
        shadeTouchableRegionManager$$ExternalSyntheticLambda22.f$0 = this;
        VarHandle.storeStoreFence();
        javaAdapter.alwaysCollectFlow(flow, shadeTouchableRegionManager$$ExternalSyntheticLambda22);
        this.mPrimaryBouncerInteractor = primaryBouncerInteractor;
        this.mAlternateBouncerInteractor = alternateBouncerInteractor;
        ShadeTouchableRegionManager$$ExternalSyntheticLambda4 shadeTouchableRegionManager$$ExternalSyntheticLambda4 = new ShadeTouchableRegionManager$$ExternalSyntheticLambda4();
        shadeTouchableRegionManager$$ExternalSyntheticLambda4.f$0 = this;
        VarHandle.storeStoreFence();
        this.mOnComputeInternalInsetsListener = shadeTouchableRegionManager$$ExternalSyntheticLambda4;
    }

    public final Region calculateTouchableRegion() {
        Region touchableRegion = ((HeadsUpManagerImpl) this.mHeadsUpManager).getTouchableRegion();
        if (touchableRegion != null) {
            this.mTouchableRegion.set(touchableRegion);
        } else {
            this.mTouchableRegion.set(0, 0, this.mNotificationShadeWindowView.getWidth(), this.mStatusBarHeight);
            updateRegionForNotch(this.mTouchableRegion);
        }
        return this.mTouchableRegion;
    }

    public List calculateTouchableRegionForDesktop() {
        ArrayList arrayList = new ArrayList();
        Rect rect = this.mShadeBounds;
        if (rect == null || !this.mIsSceneGone) {
            arrayList.add(new Rect(0, this.mStatusBarHeight, this.mNotificationShadeWindowView.getWidth(), this.mNotificationShadeWindowView.getHeight()));
        } else {
            arrayList.add(rect);
        }
        Region touchableRegion = ((HeadsUpManagerImpl) this.mHeadsUpManager).getTouchableRegion();
        if (touchableRegion != null) {
            arrayList.add(touchableRegion.getBounds());
        }
        return arrayList;
    }

    @Override // com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        printWriter.println("ShadeTouchableRegionManager state:");
        printWriter.print("  mTouchableRegion=");
        printWriter.println(this.mTouchableRegion);
        printWriter.print("  mIsDesktopStatusBarEnabled=");
        printWriter.println(false);
        printWriter.print("  mShadeBounds=");
        printWriter.println(this.mShadeBounds);
    }

    public final void initResources() {
        this.mDisplayCutoutTouchableRegionSize = this.mContext.getResources().getDimensionPixelSize(R.dimen.floating_toolbar_menu_button_side_padding);
        this.mStatusBarHeight = SystemBarUtils.getStatusBarHeight(this.mContext);
    }

    public boolean shouldMakeEntireScreenTouchable() {
        return this.mIsAnyShadeExpanded || ((Boolean) this.mPrimaryBouncerInteractor.isShowing.$$delegate_0.getValue()).booleanValue() || this.mAlternateBouncerInteractor.isVisibleState() || this.mCommunalVisible.booleanValue() || this.mUnlockedScreenOffAnimationController.lightRevealAnimationPlaying;
    }

    public final void updateRegionForNotch(Region region) {
        WindowInsets rootWindowInsets = this.mNotificationShadeWindowView.getRootWindowInsets();
        if (rootWindowInsets == null) {
            Log.w("TouchableRegionManager", "StatusBarWindowView is not attached.");
            return;
        }
        DisplayCutout displayCutout = rootWindowInsets.getDisplayCutout();
        if (displayCutout == null) {
            return;
        }
        Rect rect = new Rect();
        ScreenDecorations.DisplayCutoutView.boundsFromDirection(displayCutout, 48, rect);
        rect.offset(0, this.mDisplayCutoutTouchableRegionSize);
        region.union(rect);
    }

    public final void updateTouchableRegion() {
        NotificationShadeWindowView notificationShadeWindowView = this.mNotificationShadeWindowView;
        boolean z = (notificationShadeWindowView == null || notificationShadeWindowView.getRootWindowInsets() == null || this.mNotificationShadeWindowView.getRootWindowInsets().getDisplayCutout() == null) ? false : true;
        HeadsUpManagerImpl headsUpManagerImpl = (HeadsUpManagerImpl) this.mHeadsUpManager;
        boolean z2 = headsUpManagerImpl.mHasPinnedNotification || ((Boolean) headsUpManagerImpl.mHeadsUpAnimatingAway.getValue()).booleanValue() || this.mForceCollapsedUntilLayout || z || ((NotificationShadeWindowControllerImpl) this.mNotificationShadeWindowController).mCurrentState.forcePluginOpen;
        if (z2 == this.mShouldAdjustInsets) {
            return;
        }
        ViewTreeObserver viewTreeObserver = this.mNotificationShadeWindowView.getViewTreeObserver();
        ShadeTouchableRegionManager$$ExternalSyntheticLambda4 shadeTouchableRegionManager$$ExternalSyntheticLambda4 = this.mOnComputeInternalInsetsListener;
        if (z2) {
            viewTreeObserver.addOnComputeInternalInsetsListener(shadeTouchableRegionManager$$ExternalSyntheticLambda4);
            this.mNotificationShadeWindowView.requestLayout();
        } else {
            viewTreeObserver.removeOnComputeInternalInsetsListener(shadeTouchableRegionManager$$ExternalSyntheticLambda4);
        }
        this.mShouldAdjustInsets = z2;
    }
}
