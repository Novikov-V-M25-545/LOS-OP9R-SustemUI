package com.android.systemui.decor;

import android.content.res.Resources;
import android.util.Log;
import android.view.Display;
import android.view.DisplayCutout;
import android.view.DisplayInfo;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.EmptyList;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class CutoutDecorProviderFactory implements DecorProviderFactory {
    public Display display;
    public DisplayInfo displayInfo;
    public Resources res;

    @Override // com.android.systemui.decor.DecorProviderFactory
    public final boolean getHasProviders() {
        Display display = this.display;
        if (display != null) {
            display.getDisplayInfo(this.displayInfo);
        } else {
            Log.w("CutoutDecorProviderFactory", "display is null, can't update displayInfo");
        }
        return DisplayCutout.getFillBuiltInDisplayCutout(this.res, this.displayInfo.uniqueId);
    }

    @Override // com.android.systemui.decor.DecorProviderFactory
    public final List getProviders() {
        if (!getHasProviders()) {
            return EmptyList.INSTANCE;
        }
        ArrayList arrayList = new ArrayList();
        DisplayCutout displayCutout = this.displayInfo.displayCutout;
        if (displayCutout != null) {
            Iterator it = FaceScanningProviderFactoryKt.getBoundBaseOnCurrentRotation(displayCutout).iterator();
            while (it.hasNext()) {
                int iBaseOnRotation0 = FaceScanningProviderFactoryKt.baseOnRotation0(((Number) it.next()).intValue(), this.displayInfo.rotation);
                CutoutDecorProviderImpl cutoutDecorProviderImpl = new CutoutDecorProviderImpl();
                cutoutDecorProviderImpl.alignedBound = iBaseOnRotation0;
                cutoutDecorProviderImpl.viewId = iBaseOnRotation0 != 0 ? iBaseOnRotation0 != 1 ? iBaseOnRotation0 != 2 ? R.id.display_cutout_bottom : R.id.display_cutout_right : R.id.display_cutout : R.id.display_cutout_left;
                VarHandle.storeStoreFence();
                arrayList.add(cutoutDecorProviderImpl);
            }
        }
        return arrayList;
    }
}
