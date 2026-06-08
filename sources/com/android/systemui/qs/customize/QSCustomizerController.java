package com.android.systemui.qs.customize;

import android.animation.Animator;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Rect;
import android.provider.Settings;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toolbar;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.android.internal.logging.UiEventLogger;
import com.android.systemui.keyguard.ScreenLifecycle;
import com.android.systemui.plugins.qs.QS;
import com.android.systemui.plugins.qs.QSContainerController;
import com.android.systemui.plugins.qs.QSTile;
import com.android.systemui.qs.QSEditEvent;
import com.android.systemui.qs.QSHostAdapter;
import com.android.systemui.qs.customize.QSCustomizer.ExpandAnimatorListener;
import com.android.systemui.qs.customize.TileQueryHelper;
import com.android.systemui.qs.pipeline.domain.interactor.CurrentTilesInteractor;
import com.android.systemui.qs.pipeline.domain.interactor.CurrentTilesInteractorImpl;
import com.android.systemui.qs.pipeline.shared.TileSpec;
import com.android.systemui.statusbar.phone.LightBarControllerImpl;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.android.systemui.util.ViewController;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class QSCustomizerController extends ViewController {
    public ConfigurationController mConfigurationController;
    public AnonymousClass3 mConfigurationListener;
    public AnonymousClass2 mKeyguardCallback;
    public KeyguardStateController mKeyguardStateController;
    public LightBarControllerImpl mLightBarController;
    public AnonymousClass1 mOnMenuItemClickListener;
    public QSHostAdapter mQsHost;
    public ScreenLifecycle mScreenLifecycle;
    public TileAdapter mTileAdapter;
    public TileQueryHelper mTileQueryHelper;
    public Toolbar mToolbar;
    public UiEventLogger mUiEventLogger;

    /* JADX INFO: renamed from: com.android.systemui.qs.customize.QSCustomizerController$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements Toolbar.OnMenuItemClickListener {
        public /* synthetic */ QSCustomizerController this$0;

        @Override // android.widget.Toolbar.OnMenuItemClickListener
        public final boolean onMenuItemClick(MenuItem menuItem) {
            if (menuItem.getItemId() != 1) {
                return false;
            }
            this.this$0.mUiEventLogger.log(QSEditEvent.QS_EDIT_RESET);
            QSCustomizerController qSCustomizerController = this.this$0;
            TileAdapter tileAdapter = qSCustomizerController.mTileAdapter;
            Resources resources = qSCustomizerController.mView.getContext().getResources();
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(Arrays.asList(resources.getString(R.string.quick_settings_tiles_new_default).split(",")));
            tileAdapter.mHost.changeTilesByUser(arrayList);
            if (arrayList.equals(tileAdapter.mCurrentSpecs)) {
                return false;
            }
            tileAdapter.mCurrentSpecs = arrayList;
            tileAdapter.recalcSpecs();
            return false;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.qs.customize.QSCustomizerController$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements KeyguardStateController.Callback {
        public /* synthetic */ QSCustomizerController this$0;

        @Override // com.android.systemui.statusbar.policy.KeyguardStateController.Callback
        public final void onKeyguardShowingChanged() {
            QSCustomizerController qSCustomizerController = this.this$0;
            if (((QSCustomizer) qSCustomizerController.mView).isAttachedToWindow() && ((KeyguardStateControllerImpl) qSCustomizerController.mKeyguardStateController).mShowing && !((QSCustomizer) qSCustomizerController.mView).mOpening) {
                qSCustomizerController.hide();
            }
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.qs.customize.QSCustomizerController$3, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass3 implements ConfigurationController.ConfigurationListener {
        public /* synthetic */ QSCustomizerController this$0;

        @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
        public final void onConfigChanged(Configuration configuration) {
            QSCustomizerController qSCustomizerController = this.this$0;
            ((QSCustomizer) qSCustomizerController.mView).updateNavBackDrop(configuration, qSCustomizerController.mLightBarController);
            QSCustomizer qSCustomizer = (QSCustomizer) qSCustomizerController.mView;
            qSCustomizer.updateTransparentViewHeight();
            qSCustomizer.mRecyclerView.mAdapter.notifyItemChanged(0);
            TileAdapter tileAdapter = qSCustomizerController.mTileAdapter;
            int integer = (tileAdapter.mIsSmallLandscapeLockscreenEnabled && tileAdapter.mContext.getResources().getBoolean(R.bool.is_small_screen_landscape)) ? tileAdapter.mContext.getResources().getInteger(R.integer.small_land_lockscreen_quick_settings_num_columns) : tileAdapter.mContext.getResources().getInteger(R.integer.quick_settings_num_columns);
            if (integer != tileAdapter.mNumColumns) {
                tileAdapter.mNumColumns = integer;
                RecyclerView.LayoutManager layoutManager = ((QSCustomizer) qSCustomizerController.mView).mRecyclerView.getLayoutManager();
                if (layoutManager instanceof GridLayoutManager) {
                    ((GridLayoutManager) layoutManager).setSpanCount(tileAdapter.mNumColumns);
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.qs.customize.QSCustomizerController$5, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass5 implements View.OnLayoutChangeListener {
        public /* synthetic */ QSCustomizerController this$0;

        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            ((QSCustomizer) this.this$0.mView).removeOnLayoutChangeListener(this);
            this.this$0.show(0, 0, true);
        }
    }

    public final void hide() {
        long jAnimateCircularClip;
        boolean z = this.mScreenLifecycle.mScreenState != 0;
        if (((QSCustomizer) this.mView).isShown) {
            this.mUiEventLogger.log(QSEditEvent.QS_EDIT_CLOSED);
            this.mToolbar.dismissPopupMenus();
            QSCustomizer qSCustomizer = (QSCustomizer) this.mView;
            qSCustomizer.mCustomizing = false;
            QS qs = qSCustomizer.mQs;
            if (qs != null) {
                qs.notifyCustomizeChanged();
            }
            if (this.mTileQueryHelper.mFinished) {
                this.mTileAdapter.saveSpecs(this.mQsHost);
            }
            QSCustomizer qSCustomizer2 = (QSCustomizer) this.mView;
            if (qSCustomizer2.isShown) {
                qSCustomizer2.isShown = false;
                Animator animator = qSCustomizer2.mClipper.mAnimator;
                if (animator != null) {
                    animator.cancel();
                }
                qSCustomizer2.mOpening = false;
                if (z) {
                    jAnimateCircularClip = qSCustomizer2.mClipper.animateCircularClip(qSCustomizer2.mX, qSCustomizer2.mY, false, qSCustomizer2.mCollapseAnimationListener);
                } else {
                    qSCustomizer2.setVisibility(8);
                    jAnimateCircularClip = 0;
                }
                QSContainerController qSContainerController = qSCustomizer2.mQsContainerController;
                if (qSContainerController != null) {
                    qSContainerController.setCustomizerAnimating(z);
                    qSCustomizer2.mQsContainerController.setCustomizerShowing(false, jAnimateCircularClip);
                }
            }
            ((QSCustomizer) this.mView).updateNavColors(this.mLightBarController);
            ((KeyguardStateControllerImpl) this.mKeyguardStateController).removeCallback(this.mKeyguardCallback);
        }
    }

    public final boolean isCustomizing() {
        QSCustomizer qSCustomizer = (QSCustomizer) this.mView;
        return qSCustomizer.mCustomizing || qSCustomizer.mOpening;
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
    @Override // com.android.systemui.util.ViewController
    public final void onViewAttached() {
        View view = this.mView;
        ((QSCustomizer) view).updateNavBackDrop(view.getResources().getConfiguration(), this.mLightBarController);
        this.mConfigurationController.addCallback(this.mConfigurationListener);
        TileQueryHelper tileQueryHelper = this.mTileQueryHelper;
        TileAdapter tileAdapter = this.mTileAdapter;
        tileQueryHelper.mListener = tileAdapter;
        tileAdapter.mMarginDecoration.mHalfMargin = this.mView.getResources().getDimensionPixelSize(R.dimen.qs_tile_margin_horizontal) / 2;
        final RecyclerView recyclerView = ((QSCustomizer) this.mView).mRecyclerView;
        recyclerView.setAdapter(tileAdapter);
        tileAdapter.mItemTouchHelper.attachToRecyclerView(recyclerView);
        this.mView.getContext();
        GridLayoutManager gridLayoutManager = new GridLayoutManager(tileAdapter.mNumColumns) { // from class: com.android.systemui.qs.customize.QSCustomizerController.4
            @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
            public final void calculateItemDecorationsForChild(Rect rect, View view2) {
                if (view2 instanceof TextView) {
                    return;
                }
                rect.setEmpty();
                QSCustomizerController.this.mTileAdapter.mMarginDecoration.getItemOffsets(rect, view2, recyclerView, new RecyclerView.State());
                ((ViewGroup.MarginLayoutParams) ((GridLayoutManager.LayoutParams) view2.getLayoutParams())).leftMargin = rect.left;
                ((ViewGroup.MarginLayoutParams) ((GridLayoutManager.LayoutParams) view2.getLayoutParams())).rightMargin = rect.right;
            }

            @Override // androidx.recyclerview.widget.GridLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
            public final void onInitializeAccessibilityNodeInfoForItem(RecyclerView.Recycler recycler, RecyclerView.State state, View view2, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
            }
        };
        gridLayoutManager.mSpanSizeLookup = tileAdapter.mSizeLookup;
        recyclerView.setLayoutManager(gridLayoutManager);
        recyclerView.addItemDecoration(tileAdapter.mDecoration);
        recyclerView.addItemDecoration(tileAdapter.mMarginDecoration);
        this.mToolbar.setOnMenuItemClickListener(this.mOnMenuItemClickListener);
        Toolbar toolbar = this.mToolbar;
        QSCustomizerController$$ExternalSyntheticLambda0 qSCustomizerController$$ExternalSyntheticLambda0 = new QSCustomizerController$$ExternalSyntheticLambda0();
        qSCustomizerController$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        toolbar.setNavigationOnClickListener(qSCustomizerController$$ExternalSyntheticLambda0);
    }

    @Override // com.android.systemui.util.ViewController
    public final void onViewDetached() {
        this.mTileQueryHelper.mListener = null;
        this.mToolbar.setOnMenuItemClickListener(null);
        this.mConfigurationController.removeCallback(this.mConfigurationListener);
    }

    public final void show(int i, int i2, boolean z) {
        TileAdapter tileAdapter = this.mTileAdapter;
        QSHostAdapter qSHostAdapter = this.mQsHost;
        if (((QSCustomizer) this.mView).isShown) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = qSHostAdapter.interactor.getCurrentQSTiles().iterator();
        while (it.hasNext()) {
            arrayList.add(((QSTile) it.next()).getTileSpec());
        }
        if (!arrayList.equals(tileAdapter.mCurrentSpecs)) {
            tileAdapter.mCurrentSpecs = arrayList;
            tileAdapter.recalcSpecs();
        }
        if (z) {
            QSCustomizer qSCustomizer = (QSCustomizer) this.mView;
            if (!qSCustomizer.isShown) {
                QSCustomizer.reloadAdapterTileHeight(qSCustomizer.mRecyclerView.mAdapter);
                qSCustomizer.mRecyclerView.getLayoutManager().scrollToPosition(0);
                qSCustomizer.setVisibility(0);
                Animator animator = qSCustomizer.mClipper.mAnimator;
                if (animator != null) {
                    animator.cancel();
                }
                qSCustomizer.mClipper.mBackground.showSecondLayer();
                qSCustomizer.isShown = true;
                qSCustomizer.mCustomizing = true;
                QS qs = qSCustomizer.mQs;
                if (qs != null) {
                    qs.notifyCustomizeChanged();
                }
                QSContainerController qSContainerController = qSCustomizer.mQsContainerController;
                if (qSContainerController != null) {
                    qSContainerController.setCustomizerAnimating(false);
                    qSCustomizer.mQsContainerController.setCustomizerShowing(true);
                }
            }
        } else {
            QSCustomizer qSCustomizer2 = (QSCustomizer) this.mView;
            if (!qSCustomizer2.isShown) {
                QSCustomizer.reloadAdapterTileHeight(tileAdapter);
                qSCustomizer2.mRecyclerView.getLayoutManager().scrollToPosition(0);
                int[] locationOnScreen = qSCustomizer2.findViewById(R.id.customize_container).getLocationOnScreen();
                qSCustomizer2.mX = i - locationOnScreen[0];
                qSCustomizer2.mY = i2 - locationOnScreen[1];
                qSCustomizer2.isShown = true;
                qSCustomizer2.mOpening = true;
                qSCustomizer2.setVisibility(0);
                long jAnimateCircularClip = qSCustomizer2.mClipper.animateCircularClip(qSCustomizer2.mX, qSCustomizer2.mY, true, qSCustomizer2.new ExpandAnimatorListener(tileAdapter));
                QSContainerController qSContainerController2 = qSCustomizer2.mQsContainerController;
                if (qSContainerController2 != null) {
                    qSContainerController2.setCustomizerAnimating(true);
                    qSCustomizer2.mQsContainerController.setCustomizerShowing(true, jAnimateCircularClip);
                }
            }
            this.mUiEventLogger.log(QSEditEvent.QS_EDIT_OPEN);
        }
        TileQueryHelper tileQueryHelper = this.mTileQueryHelper;
        tileQueryHelper.mTiles.clear();
        tileQueryHelper.mSpecs.clear();
        tileQueryHelper.mFinished = false;
        String string = tileQueryHelper.mContext.getString(R.string.quick_settings_tiles_stock);
        String string2 = Settings.Secure.getString(tileQueryHelper.mContext.getContentResolver(), "sysui_qs_tiles");
        ArrayList arrayList2 = new ArrayList();
        if (string2 != null) {
            arrayList2.addAll(Arrays.asList(string2.split(",")));
        } else {
            string2 = "";
        }
        for (String str : string.split(",")) {
            if (!string2.contains(str)) {
                arrayList2.add(str);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        if (tileQueryHelper.mContext.getResources().getBoolean(android.R.bool.config_forceSystemPackagesQueryable)) {
            arrayList2.remove("reduce_brightness");
        }
        int size = arrayList2.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList2.get(i3);
            i3++;
            String str2 = (String) obj;
            if (!str2.startsWith("custom(")) {
                CurrentTilesInteractor currentTilesInteractor = qSHostAdapter.interactor;
                TileSpec tileSpecCreate = TileSpec.Companion.create(str2);
                CurrentTilesInteractorImpl currentTilesInteractorImpl = (CurrentTilesInteractorImpl) currentTilesInteractor;
                currentTilesInteractorImpl.featureFlags.getClass();
                QSTile qSTileCreateTile = currentTilesInteractorImpl.tileFactory.createTile(tileSpecCreate.getSpec());
                if (qSTileCreateTile != null) {
                    if (qSTileCreateTile.isAvailable()) {
                        arrayList3.add(qSTileCreateTile);
                    } else {
                        qSTileCreateTile.destroy();
                    }
                }
            }
        }
        TileQueryHelper.TileCollector tileCollector = new TileQueryHelper.TileCollector();
        tileCollector.this$0 = tileQueryHelper;
        tileCollector.mQSTileList = new ArrayList();
        int size2 = arrayList3.size();
        int i4 = 0;
        while (i4 < size2) {
            Object obj2 = arrayList3.get(i4);
            i4++;
            TileQueryHelper.TilePair tilePair = new TileQueryHelper.TilePair();
            tilePair.mReady = false;
            tilePair.mTile = (QSTile) obj2;
            tileCollector.mQSTileList.add(tilePair);
        }
        tileCollector.mQSHost = qSHostAdapter;
        if (arrayList3.isEmpty()) {
            Executor executor = tileQueryHelper.mBgExecutor;
            TileQueryHelper$TileCollector$$ExternalSyntheticLambda0 tileQueryHelper$TileCollector$$ExternalSyntheticLambda0 = new TileQueryHelper$TileCollector$$ExternalSyntheticLambda0();
            tileQueryHelper$TileCollector$$ExternalSyntheticLambda0.f$0 = tileCollector;
            VarHandle.storeStoreFence();
            executor.execute(tileQueryHelper$TileCollector$$ExternalSyntheticLambda0);
        }
        VarHandle.storeStoreFence();
        Iterator it2 = tileCollector.mQSTileList.iterator();
        while (it2.hasNext()) {
            QSTile qSTile = ((TileQueryHelper.TilePair) it2.next()).mTile;
            qSTile.addCallback(tileCollector);
            qSTile.setListening(tileCollector, true);
            qSTile.refreshState();
        }
        ((KeyguardStateControllerImpl) this.mKeyguardStateController).addCallback(this.mKeyguardCallback);
        ((QSCustomizer) this.mView).updateNavColors(this.mLightBarController);
    }
}
