package com.android.systemui.qs.tiles;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.ArrayMap;
import android.util.Log;
import com.android.internal.logging.MetricsLogger;
import com.android.systemui.animation.Expandable;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.plugins.FalsingManager;
import com.android.systemui.plugins.qs.QSTile;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.qs.QSHostAdapter;
import com.android.systemui.qs.QsEventLoggerImpl;
import com.android.systemui.qs.logging.QSLogger;
import com.android.systemui.qs.tileimpl.QSTileImpl;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.util.HashMap;
import lineageos.hardware.ILineageHardwareService;
import lineageos.hardware.LineageHardwareManager;
import vendor.lineage.livedisplay.IReadingEnhancement;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ReadingModeTile extends QSTileImpl {
    public static final Intent DISPLAY_SETTINGS = new Intent("android.settings.DISPLAY_SETTINGS");
    public final LineageHardwareManager mHardware;
    public QSTileImpl.DrawableIconWithRes mIcon;

    public ReadingModeTile(QSHostAdapter qSHostAdapter, QsEventLoggerImpl qsEventLoggerImpl, Looper looper, Handler handler, FalsingManager falsingManager, MetricsLogger metricsLogger, StatusBarStateController statusBarStateController, ActivityStarter activityStarter, QSLogger qSLogger) {
        super(qSHostAdapter, qsEventLoggerImpl, looper, handler, falsingManager, metricsLogger, statusBarStateController, activityStarter, qSLogger);
        this.mIcon = null;
        Context context = this.mContext;
        if (LineageHardwareManager.sLineageHardwareManagerInstance == null) {
            LineageHardwareManager lineageHardwareManager = new LineageHardwareManager();
            lineageHardwareManager.mDisplayModeMappings = new ArrayMap();
            lineageHardwareManager.mAIDLMap = new HashMap();
            Context applicationContext = context.getApplicationContext();
            if (applicationContext != null) {
                lineageHardwareManager.mContext = applicationContext;
            } else {
                lineageHardwareManager.mContext = context;
            }
            LineageHardwareManager.sService = LineageHardwareManager.getService();
            if (context.getPackageManager().hasSystemFeature("org.lineageos.hardware") && !LineageHardwareManager.checkService()) {
                Log.wtf("LineageHardwareManager", "Unable to get LineageHardwareService. The service either crashed, was not started, or the interface has been called to early in SystemServer init");
            }
            String[] stringArray = lineageHardwareManager.mContext.getResources().getStringArray(1057095684);
            if (stringArray != null && stringArray.length > 0) {
                for (String str : stringArray) {
                    String[] strArrSplit = str.split(":");
                    if (strArrSplit.length == 2) {
                        lineageHardwareManager.mDisplayModeMappings.put(strArrSplit[0], strArrSplit[1]);
                    }
                }
            }
            lineageHardwareManager.mContext.getResources().getBoolean(1057161229);
            VarHandle.storeStoreFence();
            LineageHardwareManager.sLineageHardwareManagerInstance = lineageHardwareManager;
        }
        this.mHardware = LineageHardwareManager.sLineageHardwareManagerInstance;
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final Intent getLongClickIntent() {
        return DISPLAY_SETTINGS;
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl, com.android.systemui.plugins.qs.QSTile
    public final int getMetricsCategory() {
        return 0;
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl, com.android.systemui.plugins.qs.QSTile
    public final CharSequence getTileLabel() {
        return this.mContext.getString(R.string.quick_settings_reading_mode);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final void handleClick(Expandable expandable) {
        IReadingEnhancement iReadingEnhancement;
        boolean z = !isReadingModeEnabled();
        Integer numValueOf = Integer.valueOf(LineageHardwareManager.FEATURE_READING_ENHANCEMENT);
        LineageHardwareManager lineageHardwareManager = this.mHardware;
        lineageHardwareManager.getClass();
        if (!LineageHardwareManager.BOOLEAN_FEATURES.contains(numValueOf)) {
            throw new IllegalArgumentException("16384 is not a boolean");
        }
        try {
            if (lineageHardwareManager.isSupportedAIDL()) {
                IBinder iBinder = (IBinder) lineageHardwareManager.mAIDLMap.get(numValueOf);
                int i = IReadingEnhancement.Stub.$r8$clinit;
                if (iBinder == null) {
                    iReadingEnhancement = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(IReadingEnhancement.DESCRIPTOR);
                    if (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IReadingEnhancement)) {
                        IReadingEnhancement.Stub.Proxy proxy = new IReadingEnhancement.Stub.Proxy();
                        proxy.mRemote = iBinder;
                        iReadingEnhancement = proxy;
                    } else {
                        iReadingEnhancement = (IReadingEnhancement) iInterfaceQueryLocalInterface;
                    }
                }
                ((IReadingEnhancement.Stub.Proxy) iReadingEnhancement).setEnabled(z);
            } else if (LineageHardwareManager.checkService()) {
                ((ILineageHardwareService.Stub.Proxy) LineageHardwareManager.sService).set(z);
            }
        } catch (Exception unused) {
        }
        refreshState(null);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final void handleUpdateState(QSTile.State state, Object obj) {
        QSTile.BooleanState booleanState = (QSTile.BooleanState) state;
        booleanState.value = isReadingModeEnabled();
        if (this.mIcon == null) {
            this.mIcon = QSTileImpl.maybeLoadResourceIcon(R.drawable.ic_qs_reader, this.mContext);
        }
        booleanState.icon = this.mIcon;
        if (booleanState.value) {
            booleanState.contentDescription = this.mContext.getString(R.string.accessibility_quick_settings_reading_mode_on);
            booleanState.state = 2;
        } else {
            booleanState.contentDescription = this.mContext.getString(R.string.accessibility_quick_settings_reading_mode_off);
            booleanState.state = 1;
        }
        booleanState.label = getTileLabel();
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl, com.android.systemui.plugins.qs.QSTile
    public final boolean isAvailable() {
        if (!this.mHardware.isSupportedAIDL()) {
            try {
                if (LineageHardwareManager.checkService()) {
                    ILineageHardwareService.Stub.Proxy proxy = (ILineageHardwareService.Stub.Proxy) LineageHardwareManager.sService;
                    Parcel parcelObtain = Parcel.obtain(proxy.mRemote);
                    Parcel parcelObtain2 = Parcel.obtain();
                    try {
                        parcelObtain.writeInterfaceToken("lineageos.hardware.ILineageHardwareService");
                        proxy.mRemote.transact(1, parcelObtain, parcelObtain2, 0);
                        parcelObtain2.readException();
                        int i = parcelObtain2.readInt();
                        parcelObtain2.recycle();
                        parcelObtain.recycle();
                        if (16384 == (i & LineageHardwareManager.FEATURE_READING_ENHANCEMENT)) {
                        }
                    } catch (Throwable th) {
                        parcelObtain2.recycle();
                        parcelObtain.recycle();
                        throw th;
                    }
                }
            } catch (RemoteException unused) {
            }
            return false;
        }
        return true;
    }

    public final boolean isReadingModeEnabled() {
        IReadingEnhancement iReadingEnhancement;
        Integer numValueOf = Integer.valueOf(LineageHardwareManager.FEATURE_READING_ENHANCEMENT);
        LineageHardwareManager lineageHardwareManager = this.mHardware;
        lineageHardwareManager.getClass();
        if (!LineageHardwareManager.BOOLEAN_FEATURES.contains(numValueOf)) {
            throw new IllegalArgumentException("16384 is not a boolean");
        }
        try {
            if (!lineageHardwareManager.isSupportedAIDL()) {
                if (LineageHardwareManager.checkService()) {
                    return ((ILineageHardwareService.Stub.Proxy) LineageHardwareManager.sService).get();
                }
                return false;
            }
            IBinder iBinder = (IBinder) lineageHardwareManager.mAIDLMap.get(numValueOf);
            int i = IReadingEnhancement.Stub.$r8$clinit;
            if (iBinder == null) {
                iReadingEnhancement = null;
            } else {
                IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(IReadingEnhancement.DESCRIPTOR);
                if (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IReadingEnhancement)) {
                    IReadingEnhancement.Stub.Proxy proxy = new IReadingEnhancement.Stub.Proxy();
                    proxy.mRemote = iBinder;
                    iReadingEnhancement = proxy;
                } else {
                    iReadingEnhancement = (IReadingEnhancement) iInterfaceQueryLocalInterface;
                }
            }
            return ((IReadingEnhancement.Stub.Proxy) iReadingEnhancement).getEnabled();
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final QSTile.State newTileState() {
        return new QSTile.BooleanState();
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final void handleSetListening(boolean z) {
    }
}
