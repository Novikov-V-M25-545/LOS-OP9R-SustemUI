package com.android.systemui.qs;

import android.view.View;
import com.android.systemui.media.controls.domain.pipeline.interactor.MediaCarouselInteractor;
import com.android.systemui.media.controls.ui.view.MediaHost;
import com.android.systemui.plugins.qs.QSTile;
import com.android.systemui.util.leak.RotationUtils;
import com.android.wm.shell.R;
import java.util.ArrayList;
import java.util.Iterator;
import javax.inject.Provider;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class QuickQSPanelController extends QSPanelControllerBase {
    public MediaCarouselInteractor mMediaCarouselInteractor;
    public Provider mUsingCollapsedLandscapeMediaProvider;

    public int getRotation() {
        return RotationUtils.getRotation(this.mView.getContext());
    }

    @Override // com.android.systemui.qs.QSPanelControllerBase
    public final void onConfigurationChanged() {
        int integer = this.mView.getResources().getInteger(R.integer.quick_qs_panel_max_tiles);
        View view = this.mView;
        if (integer != ((QuickQSPanel) view).mMaxTiles) {
            ((QuickQSPanel) view).mMaxTiles = integer;
            setTiles();
        }
        updateMediaExpansion();
    }

    @Override // com.android.systemui.qs.QSPanelControllerBase, com.android.systemui.util.ViewController
    public final void onInit() {
        super.onInit();
        updateMediaExpansion();
        MediaHost mediaHost = this.mMediaHost;
        mediaHost.setShowsOnlyActiveMedia(true);
        mediaHost.init(1);
    }

    @Override // com.android.systemui.qs.QSPanelControllerBase
    public final void setTiles() {
        ArrayList arrayList = new ArrayList();
        Iterator it = this.mHost.interactor.getCurrentQSTiles().iterator();
        while (it.hasNext()) {
            arrayList.add((QSTile) it.next());
            if (arrayList.size() == ((QuickQSPanel) this.mView).mMaxTiles) {
                break;
            }
        }
        setTiles(arrayList, true);
    }

    public final void updateMediaExpansion() {
        int rotation = getRotation();
        boolean z = true;
        if (rotation != 1 && rotation != 3) {
            z = false;
        }
        boolean zBooleanValue = ((Boolean) this.mUsingCollapsedLandscapeMediaProvider.get()).booleanValue();
        MediaHost mediaHost = this.mMediaHost;
        if (zBooleanValue && z) {
            mediaHost.setExpansion(0.0f);
        } else {
            mediaHost.setExpansion(1.0f);
        }
    }
}
