package com.android.systemui.qs;

import android.content.Context;
import android.os.Handler;
import android.util.ArraySet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.android.systemui.media.controls.domain.pipeline.interactor.MediaCarouselInteractor;
import com.android.systemui.media.controls.ui.view.MediaHost;
import com.android.systemui.plugins.FalsingManager;
import com.android.systemui.qs.QSTileRevealController;
import com.android.systemui.qs.customize.QSCustomizerController;
import com.android.systemui.settings.brightness.BrightnessController;
import com.android.systemui.settings.brightness.BrightnessMirrorHandler;
import com.android.systemui.settings.brightness.BrightnessSliderController;
import com.android.systemui.statusbar.phone.StatusBarKeyguardViewManager;
import com.android.systemui.statusbar.policy.BrightnessMirrorController;
import com.android.systemui.tuner.TunerService;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class QSPanelController extends QSPanelControllerBase {
    public BrightnessController mBrightnessController;
    public BrightnessController.Factory mBrightnessControllerFactory;
    public BrightnessMirrorHandler mBrightnessMirrorHandler;
    public BrightnessSliderController mBrightnessSliderController;
    public BrightnessSliderController.BrightnessSliderControllerFactory mBrightnessSliderControllerFactory;
    public FalsingManager mFalsingManager;
    public int mLastDensity;
    public boolean mListening;
    public MediaCarouselInteractor mMediaCarouselInteractor;
    public QSCustomizerController mQsCustomizerController;
    public QSTileRevealController.Factory mQsTileRevealControllerFactory;
    public StatusBarKeyguardViewManager mStatusBarKeyguardViewManager;
    public AnonymousClass1 mTileLayoutTouchListener;
    public TunerService mTunerService;

    /* JADX INFO: renamed from: com.android.systemui.qs.QSPanelController$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements View.OnTouchListener {
        public /* synthetic */ QSPanelController this$0;

        @Override // android.view.View.OnTouchListener
        public final boolean onTouch(View view, MotionEvent motionEvent) {
            if (motionEvent.getActionMasked() != 1) {
                return false;
            }
            this.this$0.mFalsingManager.isFalseTouch(15);
            return false;
        }
    }

    @Override // com.android.systemui.qs.QSPanelControllerBase
    public final QSTileRevealController createTileRevealController() {
        QSTileRevealController.Factory factory = this.mQsTileRevealControllerFactory;
        PagedTileLayout pagedTileLayout = (PagedTileLayout) ((QSPanel) this.mView).getOrCreateTileLayout();
        Context context = factory.mContext;
        QSCustomizerController qSCustomizerController = factory.mQsCustomizerController;
        QSTileRevealController qSTileRevealController = new QSTileRevealController();
        qSTileRevealController.mTilesToReveal = new ArraySet();
        qSTileRevealController.mHandler = new Handler();
        QSTileRevealController.AnonymousClass1 anonymousClass1 = new QSTileRevealController.AnonymousClass1();
        anonymousClass1.this$0 = qSTileRevealController;
        VarHandle.storeStoreFence();
        qSTileRevealController.mRevealQsTiles = anonymousClass1;
        qSTileRevealController.mContext = context;
        qSTileRevealController.mQSPanelController = this;
        qSTileRevealController.mPagedTileLayout = pagedTileLayout;
        qSTileRevealController.mQsCustomizerController = qSCustomizerController;
        VarHandle.storeStoreFence();
        return qSTileRevealController;
    }

    public final void maybeReinflateBrightnessSlider() {
        int i = ((QSPanel) this.mView).getResources().getConfiguration().densityDpi;
        if (i != this.mLastDensity) {
            this.mLastDensity = i;
            BrightnessController brightnessController = this.mBrightnessController;
            Handler handler = brightnessController.mBackgroundHandler;
            BrightnessController.AnonymousClass2 anonymousClass2 = brightnessController.mStopListeningRunnable;
            handler.removeCallbacks(anonymousClass2);
            handler.post(anonymousClass2);
            brightnessController.mControlValueInitialized = false;
            BrightnessSliderController brightnessSliderControllerCreate = this.mBrightnessSliderControllerFactory.create(this.mView.getContext(), (ViewGroup) this.mView);
            this.mBrightnessSliderController = brightnessSliderControllerCreate;
            ((QSPanel) this.mView).setBrightnessView(brightnessSliderControllerCreate.mView);
            BrightnessController brightnessControllerCreate = this.mBrightnessControllerFactory.create(this.mBrightnessSliderController);
            this.mBrightnessController = brightnessControllerCreate;
            BrightnessMirrorHandler brightnessMirrorHandler = this.mBrightnessMirrorHandler;
            brightnessMirrorHandler.brightnessController = brightnessControllerCreate;
            brightnessMirrorHandler.updateBrightnessMirror();
            this.mBrightnessSliderController.init();
            if (this.mListening) {
                BrightnessController brightnessController2 = this.mBrightnessController;
                Handler handler2 = brightnessController2.mBackgroundHandler;
                BrightnessController.AnonymousClass2 anonymousClass22 = brightnessController2.mStartListeningRunnable;
                handler2.removeCallbacks(anonymousClass22);
                handler2.post(anonymousClass22);
            }
        }
    }

    @Override // com.android.systemui.qs.QSPanelControllerBase
    public final void onConfigurationChanged() {
        ((QSPanel) this.mView).updateResources();
        maybeReinflateBrightnessSlider();
        if (((QSPanel) this.mView).mListening) {
            refreshAllTiles();
        }
    }

    @Override // com.android.systemui.qs.QSPanelControllerBase, com.android.systemui.util.ViewController
    public final void onInit() {
        super.onInit();
        MediaHost mediaHost = this.mMediaHost;
        mediaHost.setExpansion(1.0f);
        mediaHost.setShowsOnlyActiveMedia(false);
        mediaHost.init(0);
        this.mQsCustomizerController.init();
        this.mBrightnessSliderController.init();
    }

    @Override // com.android.systemui.qs.QSPanelControllerBase
    public final void onSplitShadeChanged(boolean z) {
        ((PagedTileLayout) ((QSPanel) this.mView).getOrCreateTileLayout()).forceTilesRedistribution("Split shade state changed");
        ((QSPanel) this.mView).mCanCollapse = !z;
    }

    @Override // com.android.systemui.qs.QSPanelControllerBase, com.android.systemui.util.ViewController
    public final void onViewAttached() {
        super.onViewAttached();
        updateMediaDisappearParameters();
        this.mTunerService.addTunable((TunerService.Tunable) this.mView, "qs_show_brightness");
        ((QSPanel) this.mView).updateResources();
        QSPanel qSPanel = (QSPanel) this.mView;
        qSPanel.getClass();
        if (qSPanel.mListening) {
            refreshAllTiles();
        }
        switchTileLayout(true);
        BrightnessMirrorHandler brightnessMirrorHandler = this.mBrightnessMirrorHandler;
        BrightnessMirrorController brightnessMirrorController = brightnessMirrorHandler.mirrorController;
        if (brightnessMirrorController != null) {
            brightnessMirrorController.addCallback(brightnessMirrorHandler.brightnessMirrorListener);
        }
        ((PagedTileLayout) ((QSPanel) this.mView).getOrCreateTileLayout()).setOnTouchListener(this.mTileLayoutTouchListener);
        maybeReinflateBrightnessSlider();
    }

    @Override // com.android.systemui.qs.QSPanelControllerBase, com.android.systemui.util.ViewController
    public final void onViewDetached() {
        this.mTunerService.removeTunable((TunerService.Tunable) this.mView);
        BrightnessMirrorHandler brightnessMirrorHandler = this.mBrightnessMirrorHandler;
        BrightnessMirrorController brightnessMirrorController = brightnessMirrorHandler.mirrorController;
        if (brightnessMirrorController != null) {
            brightnessMirrorController.removeCallback(brightnessMirrorHandler.brightnessMirrorListener);
        }
        super.onViewDetached();
    }

    @Override // com.android.systemui.qs.QSPanelControllerBase
    public final void refreshAllTiles() {
        BrightnessController brightnessController = this.mBrightnessController;
        Handler handler = brightnessController.mBackgroundHandler;
        BrightnessController.AnonymousClass2 anonymousClass2 = new BrightnessController.AnonymousClass2(1);
        anonymousClass2.this$0 = brightnessController;
        VarHandle.storeStoreFence();
        handler.post(anonymousClass2);
        super.refreshAllTiles();
    }
}
