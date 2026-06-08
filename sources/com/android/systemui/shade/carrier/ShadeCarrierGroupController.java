package com.android.systemui.shade.carrier;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.telephony.SubscriptionManager;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.compose.foundation.text.input.internal.RecordingInputConnection$$ExternalSyntheticOutline0;
import com.android.keyguard.CarrierTextManager;
import com.android.systemui.assist.ui.InvocationLightsView$$ExternalSyntheticOutline0;
import com.android.systemui.flags.FeatureFlagsClassicDebug;
import com.android.systemui.flags.Flags;
import com.android.systemui.kairos.KairosNetwork;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.shade.ShadeHeaderController;
import com.android.systemui.shade.ShadeHeaderController$updateListeners$1;
import com.android.systemui.statusbar.connectivity.IconState;
import com.android.systemui.statusbar.connectivity.MobileDataIndicators;
import com.android.systemui.statusbar.connectivity.NetworkControllerImpl;
import com.android.systemui.statusbar.connectivity.SignalCallback;
import com.android.systemui.statusbar.connectivity.ui.MobileContextProvider;
import com.android.systemui.statusbar.phone.StatusBarLocation;
import com.android.systemui.statusbar.pipeline.StatusBarPipelineFlags;
import com.android.systemui.statusbar.pipeline.mobile.ui.MobileUiAdapter;
import com.android.systemui.statusbar.pipeline.mobile.ui.MobileViewLogger;
import com.android.systemui.statusbar.pipeline.mobile.ui.binder.ShadeCarrierBinder;
import com.android.systemui.statusbar.pipeline.mobile.ui.view.ModernShadeCarrierGroupMobileView;
import com.android.systemui.statusbar.pipeline.mobile.ui.view.ModernShadeCarrierGroupMobileView$Companion$$ExternalSyntheticLambda0;
import com.android.systemui.statusbar.pipeline.mobile.ui.view.ModernShadeCarrierGroupMobileView$Companion$constructAndBind$1$2;
import com.android.systemui.statusbar.pipeline.mobile.ui.view.ModernStatusBarMobileView;
import com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.MobileIconsViewModel;
import com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.ShadeCarrierGroupMobileIconViewModel;
import com.android.systemui.util.AutoMarqueeTextView;
import com.android.wm.shell.R;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import java.util.List;
import java.util.stream.Stream;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ShadeCarrierGroupController {
    public ActivityStarter mActivityStarter;
    public Handler mBgHandler;
    public Callback mCallback;
    public View[] mCarrierDividers;
    public ShadeCarrier[] mCarrierGroups;
    public CarrierTextManager mCarrierTextManager;
    public Context mContext;
    public CellSignalState[] mInfos;
    public boolean mIsSingleCarrier;
    public int[] mLastSignalLevel;
    public String[] mLastSignalLevelDescription;
    public boolean mListening;
    public ShadeCarrierGroupControllerLogger mLogger;
    public H mMainHandler;
    public MobileContextProvider mMobileContextProvider;
    public MobileIconsViewModel mMobileIconsViewModel;
    public NetworkControllerImpl mNetworkController;
    public TextView mNoSimTextView;
    public ShadeHeaderController$updateListeners$1 mOnSingleCarrierChangedListener;
    public AnonymousClass1 mSignalCallback;
    public SubscriptionManagerSlotIndexResolver mSlotIndexResolver;
    public StatusBarPipelineFlags mStatusBarPipelineFlags;

    /* JADX INFO: renamed from: com.android.systemui.shade.carrier.ShadeCarrierGroupController$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements SignalCallback {
        public /* synthetic */ ShadeCarrierGroupController this$0;

        @Override // com.android.systemui.statusbar.connectivity.SignalCallback
        public final void setMobileDataIndicators(MobileDataIndicators mobileDataIndicators) {
            ShadeCarrierGroupController shadeCarrierGroupController = this.this$0;
            int i = mobileDataIndicators.subId;
            int slotIndex = shadeCarrierGroupController.getSlotIndex(i);
            if (slotIndex >= 3) {
                RecordingInputConnection$$ExternalSyntheticOutline0.m(slotIndex, "setMobileDataIndicators - slot: ", "ShadeCarrierGroup");
                return;
            }
            if (slotIndex == -1) {
                InvocationLightsView$$ExternalSyntheticOutline0.m(i, "Invalid SIM slot index for subscription: ", "ShadeCarrierGroup");
                return;
            }
            CellSignalState[] cellSignalStateArr = shadeCarrierGroupController.mInfos;
            IconState iconState = mobileDataIndicators.statusIcon;
            cellSignalStateArr[slotIndex] = new CellSignalState(iconState.visible, iconState.icon, iconState.contentDescription, mobileDataIndicators.typeContentDescription.toString(), mobileDataIndicators.roaming);
            shadeCarrierGroupController.mMainHandler.obtainMessage(1).sendToTarget();
        }

        @Override // com.android.systemui.statusbar.connectivity.SignalCallback
        public final void setNoSims(boolean z, boolean z2) {
            ShadeCarrierGroupController shadeCarrierGroupController = this.this$0;
            if (z) {
                for (int i = 0; i < 3; i++) {
                    CellSignalState[] cellSignalStateArr = shadeCarrierGroupController.mInfos;
                    cellSignalStateArr[i] = cellSignalStateArr[i].changeVisibility(false);
                }
            }
            shadeCarrierGroupController.mMainHandler.obtainMessage(1).sendToTarget();
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Builder {
        public ActivityStarter mActivityStarter;
        public CoroutineScope mAppScope;
        public CarrierTextManager.Builder mCarrierTextControllerBuilder;
        public Context mContext;
        public Handler mHandler;
        public KairosNetwork mKairosNetwork;
        public ShadeCarrierGroupControllerLogger mLogger;
        public Looper mLooper;
        public MobileContextProvider mMobileContextProvider;
        public MobileUiAdapter mMobileUiAdapter;
        public Lazy mMobileUiAdapterKairos;
        public NetworkControllerImpl mNetworkController;
        public SubscriptionManagerSlotIndexResolver mSlotIndexResolver;
        public StatusBarPipelineFlags mStatusBarPipelineFlags;
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Callback implements CarrierTextManager.CarrierTextCallback {
        public H mHandler;

        @Override // com.android.keyguard.CarrierTextManager.CarrierTextCallback
        public final void updateCarrierInfo(CarrierTextManager.CarrierTextCallbackInfo carrierTextCallbackInfo) {
            this.mHandler.obtainMessage(0, carrierTextCallbackInfo).sendToTarget();
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class H extends Handler {
        public ShadeCarrierGroupController$$ExternalSyntheticLambda4 mUpdateCarrierInfo;
        public ShadeCarrierGroupController$$ExternalSyntheticLambda0 mUpdateState;

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            int i = message.what;
            if (i == 0) {
                this.mUpdateCarrierInfo.accept((CarrierTextManager.CarrierTextCallbackInfo) message.obj);
            } else if (i != 1) {
                super.handleMessage(message);
            } else {
                this.mUpdateState.run();
            }
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    class IconData {
        public int slotIndex;
        public int subId;
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class SubscriptionManagerSlotIndexResolver {
    }

    public int getShadeCarrierVisibility(int i) {
        return this.mCarrierGroups[i].getVisibility();
    }

    public int getSlotIndex(int i) {
        this.mSlotIndexResolver.getClass();
        return SubscriptionManager.getSlotIndex(i);
    }

    public final void handleUpdateState() {
        CellSignalState[] cellSignalStateArr = this.mInfos;
        H h = this.mMainHandler;
        if (!h.getLooper().isCurrentThread()) {
            h.obtainMessage(1).sendToTarget();
            return;
        }
        int i = 0;
        int i2 = 0;
        for (int i3 = 0; i3 < 3; i3++) {
            if (cellSignalStateArr[i3].visible) {
                i2++;
            }
        }
        boolean z = i2 == 1;
        if (z) {
            for (int i4 = 0; i4 < 3; i4++) {
                CellSignalState cellSignalState = cellSignalStateArr[i4];
                if (cellSignalState.visible && cellSignalState.mobileSignalIconId == R.drawable.ic_shade_sim_card) {
                    cellSignalStateArr[i4] = new CellSignalState(true, R.drawable.ic_blank, "", "", false);
                }
            }
        }
        if (!((FeatureFlagsClassicDebug) this.mStatusBarPipelineFlags.featureFlags).isEnabledInternal(Flags.NEW_SHADE_CARRIER_GROUP_MOBILE_ICONS)) {
            for (int i5 = 0; i5 < 3; i5++) {
                this.mCarrierGroups[i5].updateState(cellSignalStateArr[i5], z);
            }
        }
        this.mCarrierDividers[0].setVisibility((cellSignalStateArr[0].visible && cellSignalStateArr[1].visible) ? 0 : 8);
        View view = this.mCarrierDividers[1];
        if ((!cellSignalStateArr[1].visible || !cellSignalStateArr[2].visible) && (!cellSignalStateArr[0].visible || !cellSignalStateArr[2].visible)) {
            i = 8;
        }
        view.setVisibility(i);
        if (this.mIsSingleCarrier != z) {
            this.mIsSingleCarrier = z;
            ShadeHeaderController$updateListeners$1 shadeHeaderController$updateListeners$1 = this.mOnSingleCarrierChangedListener;
            if (shadeHeaderController$updateListeners$1 != null) {
                ShadeHeaderController shadeHeaderController = shadeHeaderController$updateListeners$1.this$0;
                shadeHeaderController.singleCarrier = z;
                shadeHeaderController.updateIgnoredSlots();
            }
        }
    }

    public List processSubIdList(List list) {
        Stream streamLimit = list.stream().limit(3L);
        ShadeCarrierGroupController$$ExternalSyntheticLambda1 shadeCarrierGroupController$$ExternalSyntheticLambda1 = new ShadeCarrierGroupController$$ExternalSyntheticLambda1();
        shadeCarrierGroupController$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        return streamLimit.map(shadeCarrierGroupController$$ExternalSyntheticLambda1).filter(new ShadeCarrierGroupController$$ExternalSyntheticLambda2()).toList();
    }

    public final void showSingleText(CharSequence charSequence) {
        ShadeCarrier[] shadeCarrierArr = this.mCarrierGroups;
        for (int i = 0; i < 3; i++) {
            CellSignalState[] cellSignalStateArr = this.mInfos;
            cellSignalStateArr[i] = cellSignalStateArr[i].changeVisibility(false);
            shadeCarrierArr[i].mCarrierText.setText("");
            shadeCarrierArr[i].setVisibility(8);
        }
        this.mNoSimTextView.setText(charSequence);
        if (TextUtils.isEmpty(charSequence)) {
            return;
        }
        this.mNoSimTextView.setVisibility(0);
    }

    public final void updateModernMobileIcons(List list) {
        ShadeCarrier[] shadeCarrierArr = this.mCarrierGroups;
        if (!((FeatureFlagsClassicDebug) this.mStatusBarPipelineFlags.featureFlags).isEnabledInternal(Flags.NEW_SHADE_CARRIER_GROUP_MOBILE_ICONS)) {
            Log.d("ShadeCarrierGroup", "ignoring new pipeline callback because new mobile icon is disabled");
            return;
        }
        for (ShadeCarrier shadeCarrier : shadeCarrierArr) {
            ModernShadeCarrierGroupMobileView modernShadeCarrierGroupMobileView = shadeCarrier.mModernMobileView;
            if (modernShadeCarrierGroupMobileView != null) {
                shadeCarrier.removeView(modernShadeCarrierGroupMobileView);
                shadeCarrier.mModernMobileView = null;
            }
        }
        for (IconData iconData : processSubIdList(list)) {
            int i = iconData.slotIndex;
            int i2 = iconData.subId;
            ShadeCarrier shadeCarrier2 = shadeCarrierArr[i];
            Context mobileContextForSub = this.mMobileContextProvider.getMobileContextForSub(i2, this.mContext);
            MobileIconsViewModel mobileIconsViewModel = this.mMobileIconsViewModel;
            MobileViewLogger mobileViewLogger = mobileIconsViewModel.logger;
            ShadeCarrierGroupMobileIconViewModel shadeCarrierGroupMobileIconViewModel = (ShadeCarrierGroupMobileIconViewModel) mobileIconsViewModel.viewModelForSub(i2, StatusBarLocation.SHADE_CARRIER_GROUP);
            int i3 = ModernShadeCarrierGroupMobileView.$r8$clinit;
            ModernShadeCarrierGroupMobileView modernShadeCarrierGroupMobileView2 = (ModernShadeCarrierGroupMobileView) LayoutInflater.from(mobileContextForSub).inflate(R.layout.shade_carrier_new, (ViewGroup) null);
            modernShadeCarrierGroupMobileView2.subId = shadeCarrierGroupMobileIconViewModel.commonImpl.getSubscriptionId();
            ModernStatusBarMobileView modernStatusBarMobileView = (ModernStatusBarMobileView) modernShadeCarrierGroupMobileView2.requireViewById(R.id.mobile_combo);
            modernStatusBarMobileView.configureLayoutForNewStatusBarIcons();
            ModernShadeCarrierGroupMobileView$Companion$$ExternalSyntheticLambda0 modernShadeCarrierGroupMobileView$Companion$$ExternalSyntheticLambda0 = new ModernShadeCarrierGroupMobileView$Companion$$ExternalSyntheticLambda0();
            modernShadeCarrierGroupMobileView$Companion$$ExternalSyntheticLambda0.f$0 = modernStatusBarMobileView;
            modernShadeCarrierGroupMobileView$Companion$$ExternalSyntheticLambda0.f$1 = shadeCarrierGroupMobileIconViewModel;
            modernShadeCarrierGroupMobileView$Companion$$ExternalSyntheticLambda0.f$2 = mobileViewLogger;
            VarHandle.storeStoreFence();
            modernStatusBarMobileView.initView("mobile_carrier_shade_group", modernShadeCarrierGroupMobileView$Companion$$ExternalSyntheticLambda0);
            mobileViewLogger.getClass();
            mobileViewLogger.logNewViewBinding(modernShadeCarrierGroupMobileView2, shadeCarrierGroupMobileIconViewModel, shadeCarrierGroupMobileIconViewModel.location.name());
            ShadeCarrierBinder.AnonymousClass2 anonymousClass2Bind = ShadeCarrierBinder.bind((AutoMarqueeTextView) modernShadeCarrierGroupMobileView2.requireViewById(R.id.mobile_carrier_text), shadeCarrierGroupMobileIconViewModel);
            ModernShadeCarrierGroupMobileView$Companion$constructAndBind$1$2 modernShadeCarrierGroupMobileView$Companion$constructAndBind$1$2 = new ModernShadeCarrierGroupMobileView$Companion$constructAndBind$1$2();
            modernShadeCarrierGroupMobileView$Companion$constructAndBind$1$2.$iconView = modernStatusBarMobileView;
            modernShadeCarrierGroupMobileView$Companion$constructAndBind$1$2.$shadeCarrierBinding = anonymousClass2Bind;
            VarHandle.storeStoreFence();
            modernShadeCarrierGroupMobileView2.binding = modernShadeCarrierGroupMobileView$Companion$constructAndBind$1$2;
            shadeCarrier2.mModernMobileView = modernShadeCarrierGroupMobileView2;
            shadeCarrier2.mMobileGroup.setVisibility(8);
            shadeCarrier2.mSpacer.setVisibility(8);
            shadeCarrier2.mCarrierText.setVisibility(8);
            shadeCarrier2.addView(modernShadeCarrierGroupMobileView2);
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.shade.carrier.ShadeCarrierGroupController$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements View.OnAttachStateChangeListener {
        public /* synthetic */ ShadeCarrierGroupController this$0;

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewDetachedFromWindow(View view) {
            ShadeCarrierGroupController shadeCarrierGroupController = this.this$0;
            if (shadeCarrierGroupController.mListening) {
                shadeCarrierGroupController.mListening = false;
                Handler handler = shadeCarrierGroupController.mBgHandler;
                ShadeCarrierGroupController$$ExternalSyntheticLambda0 shadeCarrierGroupController$$ExternalSyntheticLambda0 = new ShadeCarrierGroupController$$ExternalSyntheticLambda0(0);
                shadeCarrierGroupController$$ExternalSyntheticLambda0.f$0 = shadeCarrierGroupController;
                VarHandle.storeStoreFence();
                handler.post(shadeCarrierGroupController$$ExternalSyntheticLambda0);
            }
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewAttachedToWindow(View view) {
        }
    }
}
