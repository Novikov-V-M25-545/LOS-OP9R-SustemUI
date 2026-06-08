package com.android.systemui.qs.customize;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.TransitionDrawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.Toolbar;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.RecyclerView;
import com.android.internal.policy.SystemBarUtils;
import com.android.systemui.FontSizeUtils;
import com.android.systemui.plugins.qs.QS;
import com.android.systemui.plugins.qs.QSContainerController;
import com.android.systemui.qs.QSDetailClipper;
import com.android.systemui.statusbar.phone.LightBarControllerImpl;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public class QSCustomizer extends LinearLayout {
    public boolean isShown;
    public final QSDetailClipper mClipper;
    public final AnonymousClass1 mCollapseAnimationListener;
    public boolean mCustomizing;
    public boolean mIsShowingNavBackdrop;
    public boolean mOpening;
    public QS mQs;
    public QSContainerController mQsContainerController;
    public final RecyclerView mRecyclerView;
    public final Toolbar mToolbar;
    public final View mTransparentView;
    public int mX;
    public int mY;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class ExpandAnimatorListener extends AnimatorListenerAdapter {
        public final TileAdapter mTileAdapter;

        public ExpandAnimatorListener(TileAdapter tileAdapter) {
            this.mTileAdapter = tileAdapter;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animator) {
            QSCustomizer qSCustomizer = QSCustomizer.this;
            qSCustomizer.mOpening = false;
            QS qs = qSCustomizer.mQs;
            if (qs != null) {
                qs.notifyCustomizeChanged();
            }
            QSContainerController qSContainerController = QSCustomizer.this.mQsContainerController;
            if (qSContainerController != null) {
                qSContainerController.setCustomizerAnimating(false);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            QSCustomizer qSCustomizer = QSCustomizer.this;
            if (qSCustomizer.isShown) {
                qSCustomizer.mCustomizing = true;
                QS qs = qSCustomizer.mQs;
                if (qs != null) {
                    qs.notifyCustomizeChanged();
                }
            }
            QSCustomizer qSCustomizer2 = QSCustomizer.this;
            qSCustomizer2.mOpening = false;
            QSContainerController qSContainerController = qSCustomizer2.mQsContainerController;
            if (qSContainerController != null) {
                qSContainerController.setCustomizerAnimating(false);
            }
            QSCustomizer.this.mRecyclerView.setAdapter(this.mTileAdapter);
        }
    }

    /* JADX WARN: Type inference failed for: r5v1, types: [com.android.systemui.qs.customize.QSCustomizer$1] */
    public QSCustomizer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mCollapseAnimationListener = new AnimatorListenerAdapter() { // from class: com.android.systemui.qs.customize.QSCustomizer.1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
                QSCustomizer qSCustomizer = QSCustomizer.this;
                if (!qSCustomizer.isShown) {
                    qSCustomizer.setVisibility(8);
                }
                QSContainerController qSContainerController = QSCustomizer.this.mQsContainerController;
                if (qSContainerController != null) {
                    qSContainerController.setCustomizerAnimating(false);
                }
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                QSCustomizer qSCustomizer = QSCustomizer.this;
                if (!qSCustomizer.isShown) {
                    qSCustomizer.setVisibility(8);
                }
                QSContainerController qSContainerController = QSCustomizer.this.mQsContainerController;
                if (qSContainerController != null) {
                    qSContainerController.setCustomizerAnimating(false);
                }
            }
        };
        LayoutInflater.from(getContext()).inflate(R.layout.qs_customize_panel_content, this);
        View viewFindViewById = findViewById(R.id.customize_container);
        viewFindViewById.setBackgroundResource(R.drawable.qs_customizer_background_transparent);
        QSDetailClipper qSDetailClipper = new QSDetailClipper();
        QSDetailClipper.AnonymousClass1 anonymousClass1 = new QSDetailClipper.AnonymousClass1();
        anonymousClass1.this$0 = qSDetailClipper;
        VarHandle.storeStoreFence();
        qSDetailClipper.mReverseBackground = anonymousClass1;
        qSDetailClipper.mVisibleOnStart = new AnimatorListenerAdapter() { // from class: com.android.systemui.qs.QSDetailClipper.2
            public final /* synthetic */ int $r8$classId;
            public final /* synthetic */ QSDetailClipper this$0;

            public /* synthetic */ AnonymousClass2(QSDetailClipper qSDetailClipper2, int i) {
                i = i;
                qSDetailClipper = qSDetailClipper2;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                switch (i) {
                    case 0:
                        qSDetailClipper.mAnimator = null;
                        break;
                    default:
                        qSDetailClipper.mDetail.setVisibility(8);
                        qSDetailClipper.mBackground.resetTransition();
                        qSDetailClipper.mAnimator = null;
                        break;
                }
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                switch (i) {
                    case 0:
                        qSDetailClipper.mDetail.setVisibility(0);
                        break;
                    default:
                        super.onAnimationStart(animator);
                        break;
                }
            }
        };
        qSDetailClipper2.mGoneOnEnd = new AnimatorListenerAdapter() { // from class: com.android.systemui.qs.QSDetailClipper.2
            public final /* synthetic */ int $r8$classId;
            public final /* synthetic */ QSDetailClipper this$0;

            public /* synthetic */ AnonymousClass2(QSDetailClipper qSDetailClipper2, int i) {
                i = i;
                qSDetailClipper = qSDetailClipper2;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                switch (i) {
                    case 0:
                        qSDetailClipper.mAnimator = null;
                        break;
                    default:
                        qSDetailClipper.mDetail.setVisibility(8);
                        qSDetailClipper.mBackground.resetTransition();
                        qSDetailClipper.mAnimator = null;
                        break;
                }
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                switch (i) {
                    case 0:
                        qSDetailClipper.mDetail.setVisibility(0);
                        break;
                    default:
                        super.onAnimationStart(animator);
                        break;
                }
            }
        };
        qSDetailClipper2.mDetail = viewFindViewById;
        qSDetailClipper2.mBackground = (TransitionDrawable) viewFindViewById.getBackground();
        VarHandle.storeStoreFence();
        this.mClipper = qSDetailClipper2;
        Toolbar toolbar = (Toolbar) findViewById(android.R.id.actionPrevious);
        this.mToolbar = toolbar;
        toolbar.setBackgroundColor(0);
        TypedValue typedValue = new TypedValue();
        ((LinearLayout) this).mContext.getTheme().resolveAttribute(android.R.attr.homeAsUpIndicator, typedValue, true);
        toolbar.setNavigationIcon(getResources().getDrawable(typedValue.resourceId, ((LinearLayout) this).mContext.getTheme()));
        toolbar.getMenu().add(0, 1, 0, android.R.string.roamingText0).setShowAsAction(1);
        toolbar.setTitle(R.string.qs_edit);
        RecyclerView recyclerView = (RecyclerView) findViewById(android.R.id.list);
        this.mRecyclerView = recyclerView;
        this.mTransparentView = findViewById(R.id.customizer_transparent_view);
        DefaultItemAnimator defaultItemAnimator = new DefaultItemAnimator();
        defaultItemAnimator.mMoveDuration = 150L;
        recyclerView.setItemAnimator(defaultItemAnimator);
        updateTransparentViewHeight();
    }

    public static void reloadAdapterTileHeight(RecyclerView.Adapter adapter) {
        if (adapter instanceof TileAdapter) {
            TileAdapter tileAdapter = (TileAdapter) adapter;
            int dimensionPixelSize = tileAdapter.mContext.getResources().getDimensionPixelSize(R.dimen.qs_tile_height);
            FontSizeUtils.updateFontSize(tileAdapter.mTempTextView, R.dimen.qs_tile_text_size);
            int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
            tileAdapter.mTempTextView.measure(iMakeMeasureSpec, iMakeMeasureSpec);
            tileAdapter.mMinTileViewHeight = Math.max(dimensionPixelSize, (tileAdapter.mContext.getResources().getDimensionPixelSize(R.dimen.qs_tile_padding) * 2) + (tileAdapter.mTempTextView.getMeasuredHeight() * 2));
        }
    }

    @Override // android.view.View
    public final boolean isShown() {
        return this.isShown;
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.mToolbar.setTitleTextAppearance(((LinearLayout) this).mContext, android.R.style.TextAppearance.DeviceDefault.Widget.ActionBar.Title);
        this.mToolbar.getMenu().clear();
        this.mToolbar.getMenu().add(0, 1, 0, android.R.string.roamingText0).setShowAsAction(1);
    }

    public final void updateNavBackDrop(Configuration configuration, LightBarControllerImpl lightBarControllerImpl) {
        View viewFindViewById = findViewById(R.id.nav_bar_background);
        this.mIsShowingNavBackdrop = configuration.smallestScreenWidthDp >= 600 || configuration.orientation != 2;
        if (viewFindViewById != null) {
            viewFindViewById.setVisibility(8);
        }
        updateNavColors(lightBarControllerImpl);
    }

    public final void updateNavColors(LightBarControllerImpl lightBarControllerImpl) {
        boolean z = this.mIsShowingNavBackdrop && this.isShown;
        if (lightBarControllerImpl.mQsCustomizing == z) {
            return;
        }
        lightBarControllerImpl.mQsCustomizing = z;
        lightBarControllerImpl.reevaluate();
    }

    public final void updateTransparentViewHeight() {
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.mTransparentView.getLayoutParams();
        Context context = ((LinearLayout) this).mContext;
        layoutParams.height = context.getResources().getBoolean(R.bool.config_use_large_screen_shade_header) ? 0 : SystemBarUtils.getQuickQsOffsetHeight(context);
        this.mTransparentView.setLayoutParams(layoutParams);
    }
}
