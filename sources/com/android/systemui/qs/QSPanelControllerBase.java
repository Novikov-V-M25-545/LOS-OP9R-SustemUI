package com.android.systemui.qs;

import android.content.res.Configuration;
import android.metrics.LogMaker;
import android.os.Handler;
import android.util.ArraySet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.android.internal.logging.MetricsLogger;
import com.android.internal.logging.UiEventLogger;
import com.android.internal.widget.RemeasuringLinearLayout;
import com.android.keyguard.KeyguardUpdateMonitor$$ExternalSyntheticOutline0;
import com.android.systemui.Dumpable;
import com.android.systemui.Prefs;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.haptics.qs.QSLongPressEffect;
import com.android.systemui.lifecycle.RepeatWhenAttachedKt$repeatWhenAttached$1;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.media.controls.ui.view.MediaHost;
import com.android.systemui.plugins.qs.QSTile;
import com.android.systemui.qs.QSPanel;
import com.android.systemui.qs.QSTileRevealController;
import com.android.systemui.qs.customize.QSCustomizer;
import com.android.systemui.qs.customize.QSCustomizerController;
import com.android.systemui.qs.logging.QSLogger;
import com.android.systemui.qs.logging.QSLogger$$ExternalSyntheticLambda0;
import com.android.systemui.qs.tileimpl.QSTileViewImpl;
import com.android.systemui.shade.shared.flag.ShadeWindowGoesAround;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.android.systemui.statusbar.policy.SplitShadeStateControllerImpl;
import com.android.systemui.util.ViewController;
import com.android.systemui.util.animation.DisappearParameters;
import com.android.systemui.util.animation.UniqueObjectHostView;
import com.android.wm.shell.R;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.function.Consumer;
import java.util.stream.Collectors;
import javax.inject.Provider;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class QSPanelControllerBase extends ViewController implements Dumpable {
    public String mCachedSpecs;
    public final ConfigurationController mConfigurationController;
    public final AnonymousClass1 mConfigurationListener;
    public boolean mDestroyed;
    public final DumpManager mDumpManager;
    public final QSHostAdapter mHost;
    public final RepeatWhenAttachedKt$repeatWhenAttached$1 mJavaAdapterDisposableHandle;
    public boolean mLastListening;
    public int mLastOrientation;
    public int mLastScreenLayout;
    public final Provider mLongPressEffectProvider;
    public final MediaHost mMediaHost;
    public final QSPanelControllerBase$$ExternalSyntheticLambda3 mMediaHostVisibilityListener;
    public Consumer mMediaVisibilityChangedListener;
    public final QSPanelControllerBase$$ExternalSyntheticLambda1 mMediaVisibleConsumer;
    public final MetricsLogger mMetricsLogger;

    @Deprecated
    protected final QSPanel.OnConfigurationChangedListener mOnConfigurationChangedListener;
    public final QSPanelControllerBase$$ExternalSyntheticLambda0 mQSHostCallback;
    public final QSLogger mQSLogger;
    public final QSCustomizerController mQsCustomizerController;
    public QSTileRevealController mQsTileRevealController;
    public final ArrayList mRecords;
    public float mRevealExpansion;
    public boolean mShouldUseSplitNotificationShade;
    public final SplitShadeStateControllerImpl mSplitShadeStateController;
    public final UiEventLogger mUiEventLogger;
    public boolean mUsingHorizontalLayout;
    public QSImpl$$ExternalSyntheticLambda3 mUsingHorizontalLayoutChangedListener;
    public final boolean mUsingMediaPlayer;

    /* JADX INFO: renamed from: com.android.systemui.qs.QSPanelControllerBase$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements ConfigurationController.ConfigurationListener {
        public /* synthetic */ QSPanelControllerBase this$0;

        @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
        public final void onConfigChanged(Configuration configuration) {
            QSPanelControllerBase qSPanelControllerBase = this.this$0;
            boolean z = qSPanelControllerBase.mShouldUseSplitNotificationShade;
            int i = qSPanelControllerBase.mLastOrientation;
            int i2 = qSPanelControllerBase.mLastScreenLayout;
            boolean zShouldUseSplitNotificationShade = qSPanelControllerBase.mSplitShadeStateController.shouldUseSplitNotificationShade(qSPanelControllerBase.mView.getResources());
            qSPanelControllerBase.mShouldUseSplitNotificationShade = zShouldUseSplitNotificationShade;
            int i3 = configuration.orientation;
            qSPanelControllerBase.mLastOrientation = i3;
            int i4 = configuration.screenLayout;
            qSPanelControllerBase.mLastScreenLayout = i4;
            QSLogger qSLogger = qSPanelControllerBase.mQSLogger;
            String dumpableTag = ((QSPanel) qSPanelControllerBase.mView).getDumpableTag();
            LogBuffer logBuffer = qSLogger.configChangedBuffer;
            LogMessage logMessageObtain = logBuffer.obtain("QSLog", LogLevel.DEBUG, new QSLogger$$ExternalSyntheticLambda0(9), null);
            LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
            logMessageImpl.str1 = dumpableTag;
            logMessageImpl.int1 = i;
            logMessageImpl.int2 = i3;
            logMessageImpl.long1 = i2;
            logMessageImpl.long2 = i4;
            logMessageImpl.bool1 = z;
            logMessageImpl.bool2 = zShouldUseSplitNotificationShade;
            logBuffer.commit(logMessageObtain);
            qSPanelControllerBase.switchTileLayout(false);
            qSPanelControllerBase.onConfigurationChanged();
            boolean z2 = qSPanelControllerBase.mShouldUseSplitNotificationShade;
            if (z != z2) {
                qSPanelControllerBase.onSplitShadeChanged(z2);
            }
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class TileRecord {
        public QSPanel.AnonymousClass1 callback;
        public QSTile tile;
        public QSTileViewImpl tileView;
    }

    public QSPanelControllerBase(QSPanel qSPanel, QSHostAdapter qSHostAdapter, QSCustomizerController qSCustomizerController, boolean z, MediaHost mediaHost, MetricsLogger metricsLogger, UiEventLogger uiEventLogger, QSLogger qSLogger, DumpManager dumpManager, SplitShadeStateControllerImpl splitShadeStateControllerImpl, Provider provider, ConfigurationController configurationController) {
        super(qSPanel);
        this.mRecords = new ArrayList();
        this.mCachedSpecs = "";
        QSPanelControllerBase$$ExternalSyntheticLambda0 qSPanelControllerBase$$ExternalSyntheticLambda0 = new QSPanelControllerBase$$ExternalSyntheticLambda0();
        qSPanelControllerBase$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.mQSHostCallback = qSPanelControllerBase$$ExternalSyntheticLambda0;
        this.mDestroyed = false;
        QSPanelControllerBase$$ExternalSyntheticLambda1 qSPanelControllerBase$$ExternalSyntheticLambda1 = new QSPanelControllerBase$$ExternalSyntheticLambda1();
        qSPanelControllerBase$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        this.mMediaVisibleConsumer = qSPanelControllerBase$$ExternalSyntheticLambda1;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mConfigurationListener = anonymousClass1;
        QSPanelControllerBase$$ExternalSyntheticLambda2 qSPanelControllerBase$$ExternalSyntheticLambda2 = new QSPanelControllerBase$$ExternalSyntheticLambda2();
        qSPanelControllerBase$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        this.mOnConfigurationChangedListener = qSPanelControllerBase$$ExternalSyntheticLambda2;
        QSPanelControllerBase$$ExternalSyntheticLambda3 qSPanelControllerBase$$ExternalSyntheticLambda3 = new QSPanelControllerBase$$ExternalSyntheticLambda3();
        qSPanelControllerBase$$ExternalSyntheticLambda3.f$0 = this;
        VarHandle.storeStoreFence();
        this.mMediaHostVisibilityListener = qSPanelControllerBase$$ExternalSyntheticLambda3;
        this.mHost = qSHostAdapter;
        this.mQsCustomizerController = qSCustomizerController;
        this.mUsingMediaPlayer = z;
        this.mMediaHost = mediaHost;
        this.mMetricsLogger = metricsLogger;
        this.mUiEventLogger = uiEventLogger;
        this.mQSLogger = qSLogger;
        this.mDumpManager = dumpManager;
        this.mSplitShadeStateController = splitShadeStateControllerImpl;
        this.mConfigurationController = configurationController;
        this.mShouldUseSplitNotificationShade = splitShadeStateControllerImpl.shouldUseSplitNotificationShade(qSPanel.getResources());
        this.mLongPressEffectProvider = provider;
    }

    public QSTileRevealController createTileRevealController() {
        return null;
    }

    public final void destroy() {
        this.mHost.removeCallback(this.mQSHostCallback);
        this.mDestroyed = true;
        ArrayList arrayList = this.mRecords;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            TileRecord tileRecord = (TileRecord) obj;
            tileRecord.tile.removeCallback(tileRecord.callback);
            ((QSPanel) this.mView).mTileLayout.removeTile(tileRecord);
        }
        this.mRecords.clear();
        RepeatWhenAttachedKt$repeatWhenAttached$1 repeatWhenAttachedKt$repeatWhenAttached$1 = this.mJavaAdapterDisposableHandle;
        if (repeatWhenAttachedKt$repeatWhenAttached$1 != null) {
            repeatWhenAttachedKt$repeatWhenAttached$1.dispose();
        }
    }

    @Override // com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        printWriter.println(getClass().getSimpleName().concat(":"));
        printWriter.println("  Tile records:");
        ArrayList arrayList = this.mRecords;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            TileRecord tileRecord = (TileRecord) obj;
            if (tileRecord.tile instanceof Dumpable) {
                printWriter.print("    ");
                ((Dumpable) tileRecord.tile).dump(printWriter, strArr);
                printWriter.print("    ");
                printWriter.println(tileRecord.tileView.toString());
            }
        }
        MediaHost mediaHost = this.mMediaHost;
        if (mediaHost != null) {
            printWriter.println("  media bounds: " + mediaHost.getCurrentBounds());
            StringBuilder sbM = KeyguardUpdateMonitor$$ExternalSyntheticOutline0.m(KeyguardUpdateMonitor$$ExternalSyntheticOutline0.m(new StringBuilder("  media visibility: "), mediaHost.state.visible, printWriter, "  horizontal layout: "), this.mUsingHorizontalLayout, printWriter, "  last orientation: ");
            sbM.append(this.mLastOrientation);
            printWriter.println(sbM.toString());
        }
        KeyguardUpdateMonitor$$ExternalSyntheticOutline0.m(new StringBuilder("  mShouldUseSplitNotificationShade: "), this.mShouldUseSplitNotificationShade, printWriter);
    }

    public final QSPanel.QSTileLayout getTileLayout() {
        return ((QSPanel) this.mView).mTileLayout;
    }

    public abstract void onConfigurationChanged();

    @Override // com.android.systemui.util.ViewController
    public void onInit() {
        QSPanel qSPanel = (QSPanel) this.mView;
        QSLogger qSLogger = this.mQSLogger;
        qSPanel.mQsLogger = qSLogger;
        qSPanel.mUsingMediaPlayer = this.mUsingMediaPlayer;
        qSPanel.mTileLayout = qSPanel.getOrCreateTileLayout();
        if (qSPanel.mUsingMediaPlayer) {
            RemeasuringLinearLayout remeasuringLinearLayout = new RemeasuringLinearLayout(qSPanel.mContext);
            qSPanel.mHorizontalLinearLayout = remeasuringLinearLayout;
            remeasuringLinearLayout.setOrientation(0);
            qSPanel.mHorizontalLinearLayout.setVisibility(qSPanel.mUsingHorizontalLayout ? 0 : 8);
            qSPanel.mHorizontalLinearLayout.setClipChildren(false);
            qSPanel.mHorizontalLinearLayout.setClipToPadding(false);
            RemeasuringLinearLayout remeasuringLinearLayout2 = new RemeasuringLinearLayout(qSPanel.mContext);
            qSPanel.mHorizontalContentContainer = remeasuringLinearLayout2;
            remeasuringLinearLayout2.setOrientation(1);
            qSPanel.setHorizontalContentContainerClipping();
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -2, 1.0f);
            int dimension = (int) qSPanel.mContext.getResources().getDimension(R.dimen.qs_media_padding);
            layoutParams.setMarginStart(0);
            layoutParams.setMarginEnd(dimension);
            layoutParams.gravity = 16;
            qSPanel.mHorizontalLinearLayout.addView(qSPanel.mHorizontalContentContainer, layoutParams);
            qSPanel.addView(qSPanel.mHorizontalLinearLayout, new LinearLayout.LayoutParams(-1, 0, 1.0f));
        }
        QSPanel qSPanel2 = (QSPanel) this.mView;
        qSLogger.logAllTilesChangeListening(qSPanel2.getDumpableTag(), "", qSPanel2.mListening);
        this.mHost.addCallback(this.mQSHostCallback);
    }

    @Override // com.android.systemui.util.ViewController
    public void onViewAttached() {
        QSTileRevealController qSTileRevealControllerCreateTileRevealController = createTileRevealController();
        this.mQsTileRevealController = qSTileRevealControllerCreateTileRevealController;
        if (qSTileRevealControllerCreateTileRevealController != null) {
            float f = this.mRevealExpansion;
            QSTileRevealController.AnonymousClass1 anonymousClass1 = qSTileRevealControllerCreateTileRevealController.mRevealQsTiles;
            Handler handler = qSTileRevealControllerCreateTileRevealController.mHandler;
            if (f == 1.0f) {
                handler.postDelayed(anonymousClass1, 500L);
            } else {
                handler.removeCallbacks(anonymousClass1);
            }
        }
        this.mMediaHost.visibleChangedListeners.add(this.mMediaHostVisibilityListener);
        if (ShadeWindowGoesAround.FLAG.isTrue()) {
            this.mConfigurationController.addCallback(this.mConfigurationListener);
        } else {
            QSPanel qSPanel = (QSPanel) this.mView;
            qSPanel.mOnConfigurationChangedListeners.add(this.mOnConfigurationChangedListener);
        }
        View view = this.mView;
        if (((QSPanel) view).mHadConfigurationChangeWhileDetached) {
            QSPanel.OnConfigurationChangedListener onConfigurationChangedListener = this.mOnConfigurationChangedListener;
            ((QSPanelControllerBase$$ExternalSyntheticLambda2) onConfigurationChangedListener).f$0.mConfigurationListener.onConfigChanged(view.getContext().getResources().getConfiguration());
        }
        setTiles();
        this.mLastOrientation = this.mView.getResources().getConfiguration().orientation;
        this.mLastScreenLayout = this.mView.getResources().getConfiguration().screenLayout;
        int i = this.mLastOrientation;
        String dumpableTag = ((QSPanel) this.mView).getDumpableTag();
        LogBuffer logBuffer = this.mQSLogger.buffer;
        LogMessage logMessageObtain = logBuffer.obtain("QSLog", LogLevel.DEBUG, new QSLogger$$ExternalSyntheticLambda0(14), null);
        LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
        logMessageImpl.str1 = dumpableTag;
        logMessageImpl.int1 = i;
        logBuffer.commit(logMessageObtain);
        switchTileLayout(true);
        this.mDumpManager.registerDumpable(((QSPanel) this.mView).getDumpableTag(), this);
        setListening(this.mLastListening);
    }

    @Override // com.android.systemui.util.ViewController
    public void onViewDetached() {
        int i = this.mLastOrientation;
        String dumpableTag = ((QSPanel) this.mView).getDumpableTag();
        LogBuffer logBuffer = this.mQSLogger.buffer;
        LogMessage logMessageObtain = logBuffer.obtain("QSLog", LogLevel.DEBUG, new QSLogger$$ExternalSyntheticLambda0(15), null);
        LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
        logMessageImpl.str1 = dumpableTag;
        logMessageImpl.int1 = i;
        logBuffer.commit(logMessageObtain);
        if (ShadeWindowGoesAround.FLAG.isTrue()) {
            this.mConfigurationController.removeCallback(this.mConfigurationListener);
        } else {
            QSPanel qSPanel = (QSPanel) this.mView;
            qSPanel.mOnConfigurationChangedListeners.remove(this.mOnConfigurationChangedListener);
        }
        ((QSPanel) this.mView).mTileLayout.setListening(false, this.mUiEventLogger);
        ((QSPanel) this.mView).mListening = false;
        this.mMediaHost.visibleChangedListeners.remove(this.mMediaHostVisibilityListener);
        this.mDumpManager.unregisterDumpable(((QSPanel) this.mView).getDumpableTag());
    }

    public void refreshAllTiles() {
        ArrayList arrayList = this.mRecords;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            TileRecord tileRecord = (TileRecord) obj;
            if (!tileRecord.tile.isListening()) {
                tileRecord.tile.refreshState();
            }
        }
    }

    public final void setExpanded(boolean z) {
        QSPanel qSPanel = (QSPanel) this.mView;
        if (qSPanel.mExpanded == z) {
            return;
        }
        String dumpableTag = qSPanel.getDumpableTag();
        LogBuffer logBuffer = this.mQSLogger.buffer;
        LogMessage logMessageObtain = logBuffer.obtain("QSLog", LogLevel.DEBUG, new QSLogger$$ExternalSyntheticLambda0(10), null);
        LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
        logMessageImpl.str1 = dumpableTag;
        logMessageImpl.bool1 = z;
        logBuffer.commit(logMessageObtain);
        QSPanel qSPanel2 = (QSPanel) this.mView;
        if (qSPanel2.mExpanded != z) {
            qSPanel2.mExpanded = z;
            if (!z) {
                QSPanel.QSTileLayout qSTileLayout = qSPanel2.mTileLayout;
                if (qSTileLayout instanceof PagedTileLayout) {
                    PagedTileLayout pagedTileLayout = (PagedTileLayout) qSTileLayout;
                    QSPanel$$ExternalSyntheticLambda2 qSPanel$$ExternalSyntheticLambda2 = new QSPanel$$ExternalSyntheticLambda2();
                    qSPanel$$ExternalSyntheticLambda2.f$0 = pagedTileLayout;
                    VarHandle.storeStoreFence();
                    pagedTileLayout.post(qSPanel$$ExternalSyntheticLambda2);
                }
            }
        }
        this.mMetricsLogger.visibility(111, z);
        if (!z) {
            this.mUiEventLogger.log(((QSPanel) this.mView).closePanelEvent());
            QSCustomizerController qSCustomizerController = this.mQsCustomizerController;
            if (((QSCustomizer) qSCustomizerController.mView).isShown) {
                qSCustomizerController.hide();
                return;
            }
            return;
        }
        this.mUiEventLogger.log(((QSPanel) this.mView).openPanelEvent());
        for (int i = 0; i < this.mRecords.size(); i++) {
            QSTile qSTile = ((TileRecord) this.mRecords.get(i)).tile;
            this.mMetricsLogger.write(qSTile.populate(new LogMaker(qSTile.getMetricsCategory()).setType(1)));
        }
    }

    public final void setListening(boolean z) {
        this.mLastListening = z;
        QSPanel qSPanel = (QSPanel) this.mView;
        if (qSPanel.mListening == z) {
            return;
        }
        qSPanel.mListening = z;
        if (qSPanel.mTileLayout != null) {
            this.mQSLogger.logAllTilesChangeListening(qSPanel.getDumpableTag(), this.mCachedSpecs, z);
            ((QSPanel) this.mView).mTileLayout.setListening(z, this.mUiEventLogger);
        }
        if (((QSPanel) this.mView).mListening) {
            refreshAllTiles();
        }
    }

    public final void setSquishinessFraction(float f) {
        QSPanel qSPanel = (QSPanel) this.mView;
        if (Float.compare(f, qSPanel.mSquishinessFraction) == 0) {
            return;
        }
        qSPanel.mSquishinessFraction = f;
        QSPanel.QSTileLayout qSTileLayout = qSPanel.mTileLayout;
        if (qSTileLayout == null) {
            return;
        }
        qSTileLayout.setSquishinessFraction(f);
        if (qSPanel.getMeasuredWidth() == 0) {
            return;
        }
        qSPanel.updateViewPositions();
    }

    public void setTiles() {
        setTiles(this.mHost.interactor.getCurrentQSTiles(), false);
    }

    public final boolean shouldUseHorizontalLayout() {
        return !this.mShouldUseSplitNotificationShade && this.mUsingMediaPlayer && this.mMediaHost.state.visible && this.mLastOrientation == 2 && (this.mLastScreenLayout & 48) == 32;
    }

    public final boolean switchTileLayout(boolean z) {
        LinearLayout linearLayout;
        boolean zShouldUseHorizontalLayout = shouldUseHorizontalLayout();
        boolean z2 = this.mUsingHorizontalLayout;
        if (zShouldUseHorizontalLayout == z2 && !z) {
            return false;
        }
        String dumpableTag = ((QSPanel) this.mView).getDumpableTag();
        LogBuffer logBuffer = this.mQSLogger.buffer;
        LogMessage logMessageObtain = logBuffer.obtain("QSLog", LogLevel.DEBUG, new QSLogger$$ExternalSyntheticLambda0(13), null);
        LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
        logMessageImpl.str1 = dumpableTag;
        logMessageImpl.bool1 = zShouldUseHorizontalLayout;
        logMessageImpl.bool2 = z2;
        logMessageImpl.bool3 = z;
        logBuffer.commit(logMessageObtain);
        this.mUsingHorizontalLayout = zShouldUseHorizontalLayout;
        QSPanel qSPanel = (QSPanel) this.mView;
        UniqueObjectHostView uniqueObjectHostView = this.mMediaHost.hostView;
        UniqueObjectHostView uniqueObjectHostView2 = uniqueObjectHostView != null ? uniqueObjectHostView : null;
        if (zShouldUseHorizontalLayout != qSPanel.mUsingHorizontalLayout || z) {
            Log.d(qSPanel.getDumpableTag(), "setUsingHorizontalLayout: " + zShouldUseHorizontalLayout + ", " + z);
            qSPanel.mUsingHorizontalLayout = zShouldUseHorizontalLayout;
            LinearLayout linearLayout2 = (zShouldUseHorizontalLayout && qSPanel.mUsingMediaPlayer) ? qSPanel.mHorizontalContentContainer : qSPanel;
            Object obj = qSPanel.mTileLayout;
            int i = linearLayout2 == qSPanel ? qSPanel.mMovableContentStartIndex : 0;
            QSPanel.switchToParent((View) obj, linearLayout2, i, qSPanel.getDumpableTag());
            int i2 = i + 1;
            View view = qSPanel.mFooter;
            if (view != null) {
                QSPanel.switchToParent(view, linearLayout2, i2, qSPanel.getDumpableTag());
            }
            if (qSPanel.mUsingMediaPlayer) {
                qSPanel.mMediaHostView = uniqueObjectHostView2;
                LinearLayout linearLayout3 = zShouldUseHorizontalLayout ? qSPanel.mHorizontalLinearLayout : qSPanel;
                ViewGroup viewGroup = (ViewGroup) uniqueObjectHostView2.getParent();
                Log.d(qSPanel.getDumpableTag(), "Reattaching media host: " + zShouldUseHorizontalLayout + ", current " + viewGroup + ", new " + linearLayout3);
                if (viewGroup != linearLayout3) {
                    if (viewGroup != null) {
                        viewGroup.removeView(uniqueObjectHostView2);
                    }
                    linearLayout3.addView(uniqueObjectHostView2);
                    LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) uniqueObjectHostView2.getLayoutParams();
                    layoutParams.height = -2;
                    layoutParams.width = zShouldUseHorizontalLayout ? 0 : -1;
                    layoutParams.weight = zShouldUseHorizontalLayout ? 1.0f : 0.0f;
                    layoutParams.bottomMargin = (zShouldUseHorizontalLayout && (qSPanel instanceof QuickQSPanel)) ? 0 : Math.max(qSPanel.mMediaTotalBottomMargin - qSPanel.getPaddingBottom(), 0);
                    layoutParams.topMargin = (!(qSPanel instanceof QuickQSPanel) || zShouldUseHorizontalLayout) ? 0 : qSPanel.mMediaTopMargin;
                    uniqueObjectHostView2.setLayoutParams(layoutParams);
                }
            } else {
                ViewGroup viewGroup2 = (ViewGroup) uniqueObjectHostView2.getParent();
                if (viewGroup2 != null) {
                    viewGroup2.removeView(uniqueObjectHostView2);
                }
            }
            qSPanel.setColumnRowLayout(zShouldUseHorizontalLayout);
            qSPanel.updateMediaHostContentMargins(uniqueObjectHostView2);
            if (qSPanel.mUsingMediaPlayer && (linearLayout = qSPanel.mHorizontalLinearLayout) != null && (qSPanel instanceof QuickQSPanel)) {
                LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) linearLayout.getLayoutParams();
                layoutParams2.bottomMargin = Math.max(qSPanel.mMediaTotalBottomMargin - qSPanel.getPaddingBottom(), 0);
                qSPanel.mHorizontalLinearLayout.setLayoutParams(layoutParams2);
            }
            qSPanel.updatePadding();
            LinearLayout linearLayout4 = qSPanel.mHorizontalLinearLayout;
            if (linearLayout4 != null) {
                linearLayout4.setVisibility(zShouldUseHorizontalLayout ? 0 : 8);
            }
        }
        updateMediaDisappearParameters();
        QSImpl$$ExternalSyntheticLambda3 qSImpl$$ExternalSyntheticLambda3 = this.mUsingHorizontalLayoutChangedListener;
        if (qSImpl$$ExternalSyntheticLambda3 != null) {
            qSImpl$$ExternalSyntheticLambda3.run();
        }
        return true;
    }

    public final void updateMediaDisappearParameters() {
        if (this.mUsingMediaPlayer) {
            MediaHost mediaHost = this.mMediaHost;
            DisappearParameters disappearParameters = mediaHost.state.disappearParameters;
            if (this.mUsingHorizontalLayout) {
                disappearParameters.disappearSize.set(0.0f, 0.4f);
                disappearParameters.gonePivot.set(1.0f, 0.0f);
                disappearParameters.contentTranslationFraction.set(0.25f, 1.0f);
                disappearParameters.disappearEnd = 0.6f;
            } else {
                disappearParameters.disappearSize.set(1.0f, 0.0f);
                disappearParameters.gonePivot.set(0.0f, 0.0f);
                disappearParameters.contentTranslationFraction.set(0.0f, 1.0f);
                disappearParameters.disappearEnd = 0.95f;
            }
            disappearParameters.fadeStartPosition = 0.95f;
            mediaHost.state.setDisappearParameters(disappearParameters);
        }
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
    public final void setTiles(Collection collection, boolean z) {
        QSTileRevealController qSTileRevealController;
        if (this.mDestroyed) {
            return;
        }
        if (!z && (qSTileRevealController = this.mQsTileRevealController) != null) {
            ArraySet arraySet = new ArraySet();
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                arraySet.add(((QSTile) it.next()).getTileSpec());
            }
            Set<String> stringSet = Prefs.get(qSTileRevealController.mContext).getStringSet("QsTileSpecsRevealed", Collections.EMPTY_SET);
            if (!stringSet.isEmpty() && !qSTileRevealController.mQsCustomizerController.isCustomizing()) {
                arraySet.removeAll(stringSet);
                qSTileRevealController.mTilesToReveal.addAll(arraySet);
            } else {
                qSTileRevealController.addTileSpecsToRevealed(arraySet);
            }
        }
        int i = 0;
        boolean z2 = true;
        if (((ArrayList) collection).size() <= this.mRecords.size()) {
            Iterator it2 = collection.iterator();
            int i2 = 0;
            while (true) {
                if (!it2.hasNext()) {
                    z2 = false;
                    break;
                } else if (((QSTile) it2.next()) != ((TileRecord) this.mRecords.get(i2)).tile) {
                    break;
                } else {
                    i2++;
                }
            }
            if (!z2 && i2 < this.mRecords.size()) {
                ArrayList arrayList = this.mRecords;
                List<TileRecord> listSubList = arrayList.subList(i2, arrayList.size());
                for (TileRecord tileRecord : listSubList) {
                    ((QSPanel) this.mView).mTileLayout.removeTile(tileRecord);
                    tileRecord.tile.removeCallback(tileRecord.callback);
                }
                listSubList.clear();
                this.mCachedSpecs = (String) this.mRecords.stream().map(new QSPanelControllerBase$$ExternalSyntheticLambda4()).collect(Collectors.joining(","));
            }
        }
        if (z2) {
            ArrayList arrayList2 = this.mRecords;
            int size = arrayList2.size();
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                TileRecord tileRecord2 = (TileRecord) obj;
                ((QSPanel) this.mView).mTileLayout.removeTile(tileRecord2);
                tileRecord2.tile.removeCallback(tileRecord2.callback);
            }
            this.mRecords.clear();
            this.mCachedSpecs = "";
            Iterator it3 = collection.iterator();
            while (it3.hasNext()) {
                QSTile qSTile = (QSTile) it3.next();
                QSTileViewImpl qSTileViewImpl = new QSTileViewImpl(this.mView.getContext(), z, (QSLongPressEffect) this.mLongPressEffectProvider.get());
                TileRecord tileRecord3 = new TileRecord();
                tileRecord3.tile = qSTile;
                tileRecord3.tileView = qSTileViewImpl;
                try {
                    qSTileViewImpl.mQsLogger = this.mQSLogger;
                } catch (ClassCastException e) {
                    Log.e("QSPanelControllerBase", "Failed to cast QSTileView to QSTileViewImpl", e);
                }
                QSPanel qSPanel = (QSPanel) this.mView;
                qSPanel.getClass();
                QSPanel.AnonymousClass1 anonymousClass1 = new QSPanel.AnonymousClass1();
                anonymousClass1.this$0 = qSPanel;
                anonymousClass1.val$tileRecord = tileRecord3;
                VarHandle.storeStoreFence();
                tileRecord3.tile.addCallback(anonymousClass1);
                tileRecord3.callback = anonymousClass1;
                QSTileViewImpl qSTileViewImpl2 = tileRecord3.tileView;
                QSTile qSTile2 = tileRecord3.tile;
                qSTileViewImpl2.init(qSTile2);
                qSTile2.refreshState();
                QSPanel.QSTileLayout qSTileLayout = qSPanel.mTileLayout;
                if (qSTileLayout != null) {
                    qSTileLayout.addTile(tileRecord3);
                }
                this.mRecords.add(tileRecord3);
                this.mCachedSpecs = (String) this.mRecords.stream().map(new QSPanelControllerBase$$ExternalSyntheticLambda4()).collect(Collectors.joining(","));
            }
            return;
        }
        ArrayList arrayList3 = this.mRecords;
        int size2 = arrayList3.size();
        while (i < size2) {
            Object obj2 = arrayList3.get(i);
            i++;
            TileRecord tileRecord4 = (TileRecord) obj2;
            tileRecord4.tile.addCallback(tileRecord4.callback);
        }
    }

    public void onSplitShadeChanged(boolean z) {
    }
}
