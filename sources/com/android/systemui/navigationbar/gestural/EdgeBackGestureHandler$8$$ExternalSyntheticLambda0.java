package com.android.systemui.navigationbar.gestural;

import android.util.ArraySet;
import com.android.systemui.navigationbar.gestural.EdgeBackGestureHandler;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class EdgeBackGestureHandler$8$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ EdgeBackGestureHandler.AnonymousClass8 f$0;
    public /* synthetic */ int f$1;

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                EdgeBackGestureHandler.AnonymousClass8 anonymousClass8 = this.f$0;
                int i = this.f$1;
                ((ArraySet) anonymousClass8.this$0.mTrackpadsConnected).remove(Integer.valueOf(i));
                if (((ArraySet) anonymousClass8.this$0.mTrackpadsConnected).isEmpty()) {
                    EdgeBackGestureHandler edgeBackGestureHandler = anonymousClass8.this$0;
                    if (!edgeBackGestureHandler.mIsEnabled || ((ArraySet) edgeBackGestureHandler.mTrackpadsConnected).isEmpty()) {
                        anonymousClass8.this$0.updateIsEnabled();
                        anonymousClass8.this$0.updateCurrentUserResources();
                    }
                }
                break;
            default:
                EdgeBackGestureHandler.AnonymousClass8 anonymousClass82 = this.f$0;
                int i2 = this.f$1;
                boolean zIsEmpty = ((ArraySet) anonymousClass82.this$0.mTrackpadsConnected).isEmpty();
                ((ArraySet) anonymousClass82.this$0.mTrackpadsConnected).add(Integer.valueOf(i2));
                if (zIsEmpty) {
                    EdgeBackGestureHandler edgeBackGestureHandler2 = anonymousClass82.this$0;
                    if (!edgeBackGestureHandler2.mIsEnabled || ((ArraySet) edgeBackGestureHandler2.mTrackpadsConnected).isEmpty()) {
                        anonymousClass82.this$0.updateIsEnabled();
                        anonymousClass82.this$0.updateCurrentUserResources();
                    }
                }
                break;
        }
    }
}
