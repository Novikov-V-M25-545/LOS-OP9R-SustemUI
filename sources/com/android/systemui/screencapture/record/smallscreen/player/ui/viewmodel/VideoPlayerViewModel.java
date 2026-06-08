package com.android.systemui.screencapture.record.smallscreen.player.ui.viewmodel;

import android.content.Context;
import android.net.Uri;
import androidx.compose.runtime.DerivedSnapshotState;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.constraintlayout.widget.ConstraintSet;
import com.android.systemui.lifecycle.HydratedActivatable;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class VideoPlayerViewModel extends HydratedActivatable {
    public CoroutineContext backgroundContext;
    public Context context;
    public ParcelableSnapshotMutableState player$delegate;
    public Uri uri;
    public DerivedSnapshotState videoAspectRatio$delegate;

    /* JADX INFO: renamed from: com.android.systemui.screencapture.record.smallscreen.player.ui.viewmodel.VideoPlayerViewModel$onSurfaceCreated$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
            return VideoPlayerViewModel.this.onSurfaceCreated(null, this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object onSurfaceCreated(android.view.Surface r5, kotlin.coroutines.jvm.internal.ContinuationImpl r6) throws java.lang.Throwable {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.android.systemui.screencapture.record.smallscreen.player.ui.viewmodel.VideoPlayerViewModel.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r6
            com.android.systemui.screencapture.record.smallscreen.player.ui.viewmodel.VideoPlayerViewModel$onSurfaceCreated$1 r0 = (com.android.systemui.screencapture.record.smallscreen.player.ui.viewmodel.VideoPlayerViewModel.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.screencapture.record.smallscreen.player.ui.viewmodel.VideoPlayerViewModel$onSurfaceCreated$1 r0 = new com.android.systemui.screencapture.record.smallscreen.player.ui.viewmodel.VideoPlayerViewModel$onSurfaceCreated$1
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L37
            if (r2 != r3) goto L2f
            java.lang.Object r4 = r0.L$1
            com.android.systemui.screencapture.record.smallscreen.player.ui.viewmodel.VideoPlayerViewModel r4 = (com.android.systemui.screencapture.record.smallscreen.player.ui.viewmodel.VideoPlayerViewModel) r4
            java.lang.Object r5 = r0.L$0
            android.view.Surface r5 = (android.view.Surface) r5
            kotlin.ResultKt.throwOnFailure(r6)
            goto L4f
        L2f:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L37:
            kotlin.ResultKt.throwOnFailure(r6)
            r0.L$0 = r5
            r0.L$1 = r4
            r0.label = r3
            kotlin.coroutines.CoroutineContext r6 = r4.backgroundContext
            com.android.systemui.screencapture.record.smallscreen.player.ui.viewmodel.VideoPlayerViewModel$createPlayer$2 r2 = new com.android.systemui.screencapture.record.smallscreen.player.ui.viewmodel.VideoPlayerViewModel$createPlayer$2
            r3 = 0
            r2.<init>(r4, r3)
            java.lang.Object r6 = kotlinx.coroutines.BuildersKt.withContext(r6, r2, r0)
            if (r6 != r1) goto L4f
            return r1
        L4f:
            android.media.MediaPlayer r6 = (android.media.MediaPlayer) r6
            r6.setSurface(r5)
            r6.start()
            androidx.compose.runtime.ParcelableSnapshotMutableState r4 = r4.player$delegate
            r4.setValue(r6)
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.screencapture.record.smallscreen.player.ui.viewmodel.VideoPlayerViewModel.onSurfaceCreated(android.view.Surface, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }
}
