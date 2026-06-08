package com.android.systemui.qs.tiles;

import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import com.android.internal.logging.MetricsLogger;
import com.android.systemui.animation.DialogTransitionAnimator;
import com.android.systemui.animation.Expandable;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.plugins.FalsingManager;
import com.android.systemui.plugins.qs.QSTile;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.qs.QSHostAdapter;
import com.android.systemui.qs.QsEventLoggerImpl;
import com.android.systemui.qs.logging.QSLogger;
import com.android.systemui.qs.shared.QSSettingsPackageRepository;
import com.android.systemui.qs.tileimpl.QSTileImpl;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import javax.inject.Provider;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class FontScalingTile extends QSTileImpl {
    public final DialogTransitionAnimator dialogTransitionAnimator;
    public final Provider fontScalingDialogDelegateProvider;
    public QSTileImpl.DrawableIconWithRes icon;
    public final KeyguardStateController keyguardStateController;
    public final Handler mainHandler;
    public final QSSettingsPackageRepository settingsPackageRepository;

    /* JADX INFO: renamed from: com.android.systemui.qs.tiles.FontScalingTile$handleClick$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ FontScalingTile$handleClick$runnable$1 $runnable;
        public /* synthetic */ FontScalingTile this$0;

        @Override // java.lang.Runnable
        public final void run() {
            this.this$0.mActivityStarter.executeRunnableDismissingKeyguard(this.$runnable, null, true, true, false);
        }
    }

    public FontScalingTile(QSHostAdapter qSHostAdapter, QsEventLoggerImpl qsEventLoggerImpl, Looper looper, Handler handler, FalsingManager falsingManager, MetricsLogger metricsLogger, StatusBarStateController statusBarStateController, ActivityStarter activityStarter, QSLogger qSLogger, KeyguardStateController keyguardStateController, DialogTransitionAnimator dialogTransitionAnimator, dagger.internal.Provider provider, QSSettingsPackageRepository qSSettingsPackageRepository) {
        super(qSHostAdapter, qsEventLoggerImpl, looper, handler, falsingManager, metricsLogger, statusBarStateController, activityStarter, qSLogger);
        this.mainHandler = handler;
        this.keyguardStateController = keyguardStateController;
        this.dialogTransitionAnimator = dialogTransitionAnimator;
        this.fontScalingDialogDelegateProvider = provider;
        this.settingsPackageRepository = qSSettingsPackageRepository;
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final Intent getLongClickIntent() {
        return new Intent("android.settings.TEXT_READING_SETTINGS").setPackage(this.settingsPackageRepository.getSettingsPackageName());
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl, com.android.systemui.plugins.qs.QSTile
    public final CharSequence getTileLabel() {
        return this.mContext.getString(R.string.quick_settings_font_scaling_label);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final void handleClick(Expandable expandable) {
        boolean z = (expandable == null || ((KeyguardStateControllerImpl) this.keyguardStateController).mShowing) ? false : true;
        FontScalingTile$handleClick$runnable$1 fontScalingTile$handleClick$runnable$1 = new FontScalingTile$handleClick$runnable$1();
        fontScalingTile$handleClick$runnable$1.this$0 = this;
        fontScalingTile$handleClick$runnable$1.$animateFromExpandable = z;
        fontScalingTile$handleClick$runnable$1.$expandable = expandable;
        VarHandle.storeStoreFence();
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        anonymousClass1.$runnable = fontScalingTile$handleClick$runnable$1;
        VarHandle.storeStoreFence();
        this.mainHandler.post(anonymousClass1);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final void handleUpdateState(QSTile.State state, Object obj) {
        if (this.icon == null) {
            this.icon = QSTileImpl.maybeLoadResourceIcon(R.drawable.ic_qs_font_scaling, this.mContext);
        }
        if (state != null) {
            state.label = this.mContext.getString(R.string.quick_settings_font_scaling_label);
        }
        if (state != null) {
            state.icon = this.icon;
        }
        if (state != null) {
            state.contentDescription = state.label;
        }
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final QSTile.State newTileState() {
        return new QSTile.State();
    }
}
