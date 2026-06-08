package androidx.fragment.app;

import androidx.core.app.MultiWindowModeChangedInfo;
import androidx.core.app.PictureInPictureModeChangedInfo;
import androidx.core.util.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class FragmentManager$$ExternalSyntheticLambda0 implements Consumer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ FragmentManagerImpl f$0;

    @Override // androidx.core.util.Consumer
    public final void accept(Object obj) {
        int i = this.$r8$classId;
        FragmentManagerImpl fragmentManagerImpl = this.f$0;
        switch (i) {
            case 0:
                if (fragmentManagerImpl.isParentAdded()) {
                    fragmentManagerImpl.dispatchConfigurationChanged(false);
                }
                break;
            case 1:
                Integer num = (Integer) obj;
                if (fragmentManagerImpl.isParentAdded() && num.intValue() == 80) {
                    fragmentManagerImpl.dispatchLowMemory(false);
                    break;
                }
                break;
            case 2:
                MultiWindowModeChangedInfo multiWindowModeChangedInfo = (MultiWindowModeChangedInfo) obj;
                if (fragmentManagerImpl.isParentAdded()) {
                    boolean z = multiWindowModeChangedInfo.isInMultiWindowMode;
                    fragmentManagerImpl.dispatchMultiWindowModeChanged(false);
                }
                break;
            default:
                PictureInPictureModeChangedInfo pictureInPictureModeChangedInfo = (PictureInPictureModeChangedInfo) obj;
                if (fragmentManagerImpl.isParentAdded()) {
                    boolean z2 = pictureInPictureModeChangedInfo.isInPictureInPictureMode;
                    fragmentManagerImpl.dispatchPictureInPictureModeChanged(false);
                }
                break;
        }
    }
}
