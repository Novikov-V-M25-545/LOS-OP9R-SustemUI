package com.android.systemui.statusbar.featurepods.popups.ui.viewmodel;

import com.android.systemui.dagger.DaggerReferenceGlobalRootComponent;
import com.android.systemui.statusbar.featurepods.av.ui.viewmodel.AvControlsChipViewModel;
import com.android.systemui.statusbar.featurepods.media.ui.viewmodel.MediaControlChipViewModel;
import com.android.systemui.statusbar.featurepods.popups.ui.model.PopupChipModel;
import com.android.systemui.statusbar.featurepods.popups.ui.viewmodel.StatusBarPopupChipsViewModel;
import com.android.systemui.statusbar.featurepods.sharescreen.ui.viewmodel.ShareScreenPrivacyIndicatorViewModel;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class StatusBarPopupChipsViewModel$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ StatusBarPopupChipsViewModel$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                return ((DaggerReferenceGlobalRootComponent.ReferenceSysUIDisplaySubcomponentImpl.SwitchingProvider.AnonymousClass9) obj).create();
            case 1:
                return ((DaggerReferenceGlobalRootComponent.ReferenceSysUIDisplaySubcomponentImpl.SwitchingProvider.AnonymousClass10) obj).create();
            case 2:
                return ((DaggerReferenceGlobalRootComponent.ReferenceSysUIDisplaySubcomponentImpl.SwitchingProvider.AnonymousClass11) obj).create();
            default:
                StatusBarPopupChipsViewModel statusBarPopupChipsViewModel = (StatusBarPopupChipsViewModel) obj;
                PopupChipModel popupChipModel = (PopupChipModel) ((MediaControlChipViewModel) statusBarPopupChipsViewModel.mediaControlChip$delegate.getValue()).chip$delegate.getValue();
                PopupChipModel popupChipModel2 = (PopupChipModel) ((AvControlsChipViewModel) statusBarPopupChipsViewModel.avControlsChip$delegate.getValue()).chip$delegate.getValue();
                PopupChipModel popupChipModel3 = (PopupChipModel) ((ShareScreenPrivacyIndicatorViewModel) statusBarPopupChipsViewModel.shareScreenPrivacyIndicator$delegate.getValue()).chip$delegate.getValue();
                StatusBarPopupChipsViewModel.PopupChipBundle popupChipBundle = new StatusBarPopupChipsViewModel.PopupChipBundle();
                popupChipBundle.media = popupChipModel;
                popupChipBundle.privacy = popupChipModel2;
                popupChipBundle.shareScreen = popupChipModel3;
                VarHandle.storeStoreFence();
                return popupChipBundle;
        }
    }
}
