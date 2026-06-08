package com.android.systemui.qs.tiles;

import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.os.RemoteException;
import android.widget.Switch;
import com.android.internal.logging.MetricsLogger;
import com.android.systemui.Prefs;
import com.android.systemui.animation.DialogTransitionAnimator;
import com.android.systemui.animation.Expandable;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.plugins.FalsingManager;
import com.android.systemui.plugins.qs.QSTile;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.qs.QSHostAdapter;
import com.android.systemui.qs.QsEventLoggerImpl;
import com.android.systemui.qs.logging.QSLogger;
import com.android.systemui.qs.tileimpl.QSTileImpl;
import com.android.systemui.shade.domain.interactor.ShadeDialogContextInteractorImpl;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import com.android.systemui.statusbar.policy.DataSaverController$Listener;
import com.android.systemui.statusbar.policy.DataSaverControllerImpl;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DataSaverTile extends QSTileImpl implements DataSaverController$Listener {
    public final DataSaverControllerImpl mDataSaverController;
    public final DialogTransitionAnimator mDialogTransitionAnimator;
    public final ShadeDialogContextInteractorImpl mShadeDialogContextInteractor;
    public final SystemUIDialog.Factory mSystemUIDialogFactory;

    public DataSaverTile(QSHostAdapter qSHostAdapter, QsEventLoggerImpl qsEventLoggerImpl, Looper looper, Handler handler, FalsingManager falsingManager, MetricsLogger metricsLogger, StatusBarStateController statusBarStateController, ActivityStarter activityStarter, QSLogger qSLogger, DataSaverControllerImpl dataSaverControllerImpl, DialogTransitionAnimator dialogTransitionAnimator, SystemUIDialog.Factory factory, ShadeDialogContextInteractorImpl shadeDialogContextInteractorImpl) {
        super(qSHostAdapter, qsEventLoggerImpl, looper, handler, falsingManager, metricsLogger, statusBarStateController, activityStarter, qSLogger);
        this.mDataSaverController = dataSaverControllerImpl;
        this.mDialogTransitionAnimator = dialogTransitionAnimator;
        this.mSystemUIDialogFactory = factory;
        this.mShadeDialogContextInteractor = shadeDialogContextInteractorImpl;
        dataSaverControllerImpl.observe(this.mLifecycle, this);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final Intent getLongClickIntent() {
        return new Intent("android.settings.DATA_SAVER_SETTINGS");
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl, com.android.systemui.plugins.qs.QSTile
    public final int getMetricsCategory() {
        return 284;
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl, com.android.systemui.plugins.qs.QSTile
    public final CharSequence getTileLabel() {
        return this.mContext.getString(R.string.data_saver);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final void handleClick(Expandable expandable) {
        if (((QSTile.BooleanState) this.mState).value || Prefs.getBoolean(this.mContext, "QsDataSaverDialogShown")) {
            toggleDataSaver();
            return;
        }
        DataSaverTile$$ExternalSyntheticLambda0 dataSaverTile$$ExternalSyntheticLambda0 = new DataSaverTile$$ExternalSyntheticLambda0();
        dataSaverTile$$ExternalSyntheticLambda0.f$0 = this;
        dataSaverTile$$ExternalSyntheticLambda0.f$1 = expandable;
        VarHandle.storeStoreFence();
        this.mUiHandler.post(dataSaverTile$$ExternalSyntheticLambda0);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final void handleUpdateState(QSTile.State state, Object obj) {
        QSTile.BooleanState booleanState = (QSTile.BooleanState) state;
        boolean zBooleanValue = obj instanceof Boolean ? ((Boolean) obj).booleanValue() : this.mDataSaverController.mPolicyManager.getRestrictBackground();
        booleanState.value = zBooleanValue;
        booleanState.state = zBooleanValue ? 2 : 1;
        String string = this.mContext.getString(R.string.data_saver);
        booleanState.label = string;
        booleanState.contentDescription = string;
        booleanState.icon = QSTileImpl.maybeLoadResourceIcon(booleanState.value ? R.drawable.qs_data_saver_icon_on : R.drawable.qs_data_saver_icon_off, this.mContext);
        booleanState.expandedAccessibilityClassName = Switch.class.getName();
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final QSTile.State newTileState() {
        return new QSTile.BooleanState();
    }

    @Override // com.android.systemui.statusbar.policy.DataSaverController$Listener
    public final void onDataSaverChanged(boolean z) {
        refreshState(Boolean.valueOf(z));
    }

    public final void toggleDataSaver() {
        QSTile.BooleanState booleanState = (QSTile.BooleanState) this.mState;
        DataSaverControllerImpl dataSaverControllerImpl = this.mDataSaverController;
        booleanState.value = !dataSaverControllerImpl.mPolicyManager.getRestrictBackground();
        boolean z = ((QSTile.BooleanState) this.mState).value;
        dataSaverControllerImpl.mPolicyManager.setRestrictBackground(z);
        try {
            dataSaverControllerImpl.mPolicyListener.onRestrictBackgroundChanged(z);
        } catch (RemoteException unused) {
        }
        refreshState(Boolean.valueOf(((QSTile.BooleanState) this.mState).value));
    }
}
