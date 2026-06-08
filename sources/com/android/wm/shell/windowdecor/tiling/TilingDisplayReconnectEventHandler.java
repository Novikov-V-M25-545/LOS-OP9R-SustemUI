package com.android.wm.shell.windowdecor.tiling;

import android.os.IBinder;
import android.view.SurfaceControl;
import android.window.TransitionInfo;
import androidx.compose.animation.core.KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0;
import com.android.wm.shell.desktopmode.data.DesktopRepository;
import com.android.wm.shell.transition.Transitions;
import com.android.wm.shell.windowdecor.DesktopModeWindowDecorViewModel;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class TilingDisplayReconnectEventHandler implements Transitions.TransitionObserver {
    public IBinder activationBinder;
    public DesktopRepository desktopRepository;
    public int displayId;
    public SnapEventHandler snapEventHandler;
    public ArrayList tilingSessions;
    public Transitions transitions;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class TilingDisplayReconnectSession {
        public int deskId;
        public boolean isDeskActive;
        public Integer leftTiledTask;
        public Integer rightTiledTask;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof TilingDisplayReconnectSession)) {
                return false;
            }
            TilingDisplayReconnectSession tilingDisplayReconnectSession = (TilingDisplayReconnectSession) obj;
            return Intrinsics.areEqual(this.leftTiledTask, tilingDisplayReconnectSession.leftTiledTask) && Intrinsics.areEqual(this.rightTiledTask, tilingDisplayReconnectSession.rightTiledTask) && this.deskId == tilingDisplayReconnectSession.deskId && this.isDeskActive == tilingDisplayReconnectSession.isDeskActive;
        }

        public final int hashCode() {
            Integer num = this.leftTiledTask;
            int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
            Integer num2 = this.rightTiledTask;
            return Boolean.hashCode(this.isDeskActive) + KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.deskId, (iHashCode + (num2 != null ? num2.hashCode() : 0)) * 31, 31);
        }

        public final String toString() {
            return "TilingDisplayReconnectSession(leftTiledTask=" + this.leftTiledTask + ", rightTiledTask=" + this.rightTiledTask + ", deskId=" + this.deskId + ", isDeskActive=" + this.isDeskActive + ")";
        }
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionObserver
    public final void onTransitionReady(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2) {
        int i = this.displayId;
        if (Intrinsics.areEqual(iBinder, this.activationBinder)) {
            ArrayList arrayList = this.tilingSessions;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                TilingDisplayReconnectSession tilingDisplayReconnectSession = (TilingDisplayReconnectSession) obj;
                DesktopRepository desktopRepository = this.desktopRepository;
                Integer num = tilingDisplayReconnectSession.leftTiledTask;
                int i3 = tilingDisplayReconnectSession.deskId;
                if (num != null) {
                    desktopRepository.addLeftTiledTaskToDesk(i, num.intValue(), i3);
                }
                Integer num2 = tilingDisplayReconnectSession.rightTiledTask;
                if (num2 != null) {
                    desktopRepository.addRightTiledTaskToDesk(i, num2.intValue(), i3);
                }
                if (tilingDisplayReconnectSession.isDeskActive) {
                    ((DesktopModeWindowDecorViewModel) this.snapEventHandler).onDeskActivated(i3);
                }
            }
            this.transitions.mObservers.remove(this);
        }
    }
}
