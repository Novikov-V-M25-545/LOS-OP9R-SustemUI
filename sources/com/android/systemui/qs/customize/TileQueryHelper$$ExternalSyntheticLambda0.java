package com.android.systemui.qs.customize;

import android.content.ComponentName;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.graphics.drawable.Drawable;
import com.android.systemui.plugins.qs.QSTile;
import com.android.systemui.qs.QSHostAdapter;
import com.android.systemui.qs.external.CustomTile;
import com.android.systemui.qs.tileimpl.QSTileImpl;
import com.android.systemui.settings.UserTrackerImpl;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class TileQueryHelper$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ TileQueryHelper f$0;
    public /* synthetic */ QSHostAdapter f$1;

    @Override // java.lang.Runnable
    public final void run() {
        QSTile.State stateCopy;
        TileQueryHelper tileQueryHelper = this.f$0;
        QSHostAdapter qSHostAdapter = this.f$1;
        tileQueryHelper.getClass();
        List currentQSTiles = qSHostAdapter.interactor.getCurrentQSTiles();
        PackageManager packageManager = tileQueryHelper.mContext.getPackageManager();
        List<ResolveInfo> listQueryIntentServicesAsUser = packageManager.queryIntentServicesAsUser(new Intent("android.service.quicksettings.action.QS_TILE"), 0, ((UserTrackerImpl) tileQueryHelper.mUserTracker).getUserId());
        String string = tileQueryHelper.mContext.getString(R.string.quick_settings_tiles_stock);
        for (ResolveInfo resolveInfo : listQueryIntentServicesAsUser) {
            ComponentName componentName = new ComponentName(resolveInfo.serviceInfo.packageName, resolveInfo.serviceInfo.name);
            if (!string.contains(componentName.flattenToString())) {
                CharSequence charSequenceLoadLabel = resolveInfo.serviceInfo.applicationInfo.loadLabel(packageManager);
                String spec = CustomTile.toSpec(componentName);
                Iterator it = currentQSTiles.iterator();
                while (true) {
                    stateCopy = null;
                    if (!it.hasNext()) {
                        break;
                    }
                    QSTile qSTile = (QSTile) it.next();
                    if (spec.equals(qSTile.getTileSpec())) {
                        if (qSTile.isTileReady()) {
                            stateCopy = qSTile.getState().copy();
                        }
                    }
                }
                if (stateCopy != null) {
                    tileQueryHelper.addTile(spec, charSequenceLoadLabel, stateCopy, false);
                } else {
                    ServiceInfo serviceInfo = resolveInfo.serviceInfo;
                    if (serviceInfo.icon != 0 || serviceInfo.applicationInfo.icon != 0) {
                        Drawable drawableLoadIcon = serviceInfo.loadIcon(packageManager);
                        if ("android.permission.BIND_QUICK_SETTINGS_TILE".equals(resolveInfo.serviceInfo.permission) && drawableLoadIcon != null) {
                            drawableLoadIcon.mutate();
                            drawableLoadIcon.setTint(tileQueryHelper.mContext.getColor(android.R.color.white));
                            CharSequence charSequenceLoadLabel2 = resolveInfo.serviceInfo.loadLabel(packageManager);
                            String string2 = charSequenceLoadLabel2 != null ? charSequenceLoadLabel2.toString() : "null";
                            QSTile.State state = new QSTile.State();
                            state.state = 1;
                            state.label = string2;
                            state.contentDescription = string2;
                            state.icon = new QSTileImpl.DrawableIcon(drawableLoadIcon);
                            tileQueryHelper.addTile(spec, charSequenceLoadLabel, state, false);
                        }
                    }
                }
            }
        }
        ArrayList arrayList = new ArrayList(tileQueryHelper.mTiles);
        Executor executor = tileQueryHelper.mMainExecutor;
        TileQueryHelper$$ExternalSyntheticLambda1 tileQueryHelper$$ExternalSyntheticLambda1 = new TileQueryHelper$$ExternalSyntheticLambda1();
        tileQueryHelper$$ExternalSyntheticLambda1.f$0 = tileQueryHelper;
        tileQueryHelper$$ExternalSyntheticLambda1.f$1 = arrayList;
        tileQueryHelper$$ExternalSyntheticLambda1.f$2 = true;
        VarHandle.storeStoreFence();
        executor.execute(tileQueryHelper$$ExternalSyntheticLambda1);
    }
}
