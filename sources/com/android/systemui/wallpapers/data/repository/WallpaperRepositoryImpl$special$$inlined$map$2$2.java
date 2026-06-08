package com.android.systemui.wallpapers.data.repository;

import androidx.constraintlayout.widget.ConstraintSet;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class WallpaperRepositoryImpl$special$$inlined$map$2$2 implements FlowCollector {
    public /* synthetic */ FlowCollector $this_unsafeFlow;
    public /* synthetic */ WallpaperRepositoryImpl this$0;

    /* JADX INFO: renamed from: com.android.systemui.wallpapers.data.repository.WallpaperRepositoryImpl$special$$inlined$map$2$2$1, reason: invalid class name */
    public final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
            return WallpaperRepositoryImpl$special$$inlined$map$2$2.this.emit(null, this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.FlowCollector
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object emit(java.lang.Object r8, kotlin.coroutines.Continuation r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof com.android.systemui.wallpapers.data.repository.WallpaperRepositoryImpl$special$$inlined$map$2$2.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r9
            com.android.systemui.wallpapers.data.repository.WallpaperRepositoryImpl$special$$inlined$map$2$2$1 r0 = (com.android.systemui.wallpapers.data.repository.WallpaperRepositoryImpl$special$$inlined$map$2$2.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.wallpapers.data.repository.WallpaperRepositoryImpl$special$$inlined$map$2$2$1 r0 = new com.android.systemui.wallpapers.data.repository.WallpaperRepositoryImpl$special$$inlined$map$2$2$1
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L38
            if (r2 != r3) goto L30
            java.lang.Object r7 = r0.L$3
            kotlinx.coroutines.flow.FlowCollector r7 = (kotlinx.coroutines.flow.FlowCollector) r7
            java.lang.Object r7 = r0.L$1
            com.android.systemui.wallpapers.data.repository.WallpaperRepositoryImpl$special$$inlined$map$2$2$1 r7 = (com.android.systemui.wallpapers.data.repository.WallpaperRepositoryImpl$special$$inlined$map$2$2.AnonymousClass1) r7
            kotlin.ResultKt.throwOnFailure(r9)
            goto La7
        L30:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L38:
            kotlin.ResultKt.throwOnFailure(r9)
            kotlinx.coroutines.flow.FlowCollector r9 = r7.$this_unsafeFlow
            android.app.WallpaperInfo r8 = (android.app.WallpaperInfo) r8
            com.android.systemui.wallpapers.data.repository.WallpaperRepositoryImpl r7 = r7.this$0
            android.content.Context r7 = r7.context
            android.content.res.Resources r7 = r7.getResources()
            r2 = 2131952795(0x7f13049b, float:1.9542043E38)
            java.lang.String r7 = r7.getString(r2)
            r2 = 0
            if (r8 == 0) goto L5c
            android.content.ComponentName r4 = r8.getComponent()
            if (r4 == 0) goto L5c
            java.lang.String r4 = r4.getClassName()
            goto L5d
        L5c:
            r4 = r2
        L5d:
            boolean r7 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r7)
            boolean r4 = com.android.systemui.wallpapers.data.repository.WallpaperRepositoryImpl.DEBUG
            if (r4 == 0) goto L8f
            java.lang.String r4 = com.android.systemui.wallpapers.data.repository.WallpaperRepositoryImpl.TAG
            if (r8 == 0) goto L74
            android.content.ComponentName r8 = r8.getComponent()
            if (r8 == 0) goto L74
            java.lang.String r8 = r8.getClassName()
            goto L75
        L74:
            r8 = r2
        L75:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "shouldSendNotificationLayout:"
            r5.<init>(r6)
            r5.append(r7)
            java.lang.String r6 = " wallpaperInfo:"
            r5.append(r6)
            r5.append(r8)
            java.lang.String r8 = r5.toString()
            android.util.Log.d(r4, r8)
        L8f:
            java.lang.Boolean r7 = java.lang.Boolean.valueOf(r7)
            r0.L$0 = r2
            r0.L$1 = r2
            r0.L$2 = r2
            r0.L$3 = r2
            r8 = 0
            r0.I$0 = r8
            r0.label = r3
            java.lang.Object r7 = r9.emit(r7, r0)
            if (r7 != r1) goto La7
            return r1
        La7:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.wallpapers.data.repository.WallpaperRepositoryImpl$special$$inlined$map$2$2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
