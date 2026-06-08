package com.android.systemui.wallpapers.data.repository;

import androidx.constraintlayout.widget.ConstraintSet;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1;
import kotlinx.coroutines.flow.ReadonlyStateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class WallpaperRepositoryImpl$special$$inlined$map$1 implements Flow {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Flow $this_unsafeTransform$inlined;
    public /* synthetic */ WallpaperRepositoryImpl this$0;

    /* JADX INFO: renamed from: com.android.systemui.wallpapers.data.repository.WallpaperRepositoryImpl$special$$inlined$map$1$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements FlowCollector {
        public /* synthetic */ FlowCollector $this_unsafeFlow;
        public /* synthetic */ WallpaperRepositoryImpl this$0;

        /* JADX INFO: renamed from: com.android.systemui.wallpapers.data.repository.WallpaperRepositoryImpl$special$$inlined$map$1$2$1, reason: invalid class name */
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
                return AnonymousClass2.this.emit(null, this);
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:36:0x008f  */
        /* JADX WARN: Removed duplicated region for block: B:39:0x00a6 A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
        @Override // kotlinx.coroutines.flow.FlowCollector
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object emit(java.lang.Object r7, kotlin.coroutines.Continuation r8) {
            /*
                r6 = this;
                com.android.systemui.wallpapers.data.repository.WallpaperRepositoryImpl r0 = r6.this$0
                com.android.systemui.util.settings.SecureSettings r1 = r0.secureSettings
                boolean r2 = r8 instanceof com.android.systemui.wallpapers.data.repository.WallpaperRepositoryImpl$special$$inlined$map$1.AnonymousClass2.AnonymousClass1
                if (r2 == 0) goto L17
                r2 = r8
                com.android.systemui.wallpapers.data.repository.WallpaperRepositoryImpl$special$$inlined$map$1$2$1 r2 = (com.android.systemui.wallpapers.data.repository.WallpaperRepositoryImpl$special$$inlined$map$1.AnonymousClass2.AnonymousClass1) r2
                int r3 = r2.label
                r4 = -2147483648(0xffffffff80000000, float:-0.0)
                r5 = r3 & r4
                if (r5 == 0) goto L17
                int r3 = r3 - r4
                r2.label = r3
                goto L1c
            L17:
                com.android.systemui.wallpapers.data.repository.WallpaperRepositoryImpl$special$$inlined$map$1$2$1 r2 = new com.android.systemui.wallpapers.data.repository.WallpaperRepositoryImpl$special$$inlined$map$1$2$1
                r2.<init>(r8)
            L1c:
                java.lang.Object r8 = r2.result
                kotlin.coroutines.intrinsics.CoroutineSingletons r3 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                int r4 = r2.label
                r5 = 1
                if (r4 == 0) goto L3c
                if (r4 != r5) goto L34
                java.lang.Object r6 = r2.L$3
                kotlinx.coroutines.flow.FlowCollector r6 = (kotlinx.coroutines.flow.FlowCollector) r6
                java.lang.Object r6 = r2.L$1
                com.android.systemui.wallpapers.data.repository.WallpaperRepositoryImpl$special$$inlined$map$1$2$1 r6 = (com.android.systemui.wallpapers.data.repository.WallpaperRepositoryImpl$special$$inlined$map$1.AnonymousClass2.AnonymousClass1) r6
                kotlin.ResultKt.throwOnFailure(r8)
                goto La7
            L34:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L3c:
                kotlin.ResultKt.throwOnFailure(r8)
                kotlinx.coroutines.flow.FlowCollector r6 = r6.$this_unsafeFlow
                kotlin.Triple r7 = (kotlin.Triple) r7
                java.lang.String r7 = "doze_always_on"
                r8 = 0
                int r7 = r1.getInt(r8, r7)
                if (r7 != r5) goto L4e
                r7 = r5
                goto L4f
            L4e:
                r7 = r8
            L4f:
                java.lang.String r4 = "doze_always_on_wallpaper_enabled"
                int r1 = r1.getInt(r8, r4)
                if (r1 != r5) goto L59
                r1 = r5
                goto L5a
            L59:
                r1 = r8
            L5a:
                r4 = 0
                if (r7 == 0) goto L8f
                if (r1 == 0) goto L8f
                android.content.Context r7 = r0.context
                android.content.res.Resources r7 = r7.getResources()
                r1 = 2131427361(0x7f0b0021, float:1.8476336E38)
                int r7 = r7.getInteger(r1)
                if (r7 == 0) goto L75
                if (r7 == r5) goto L72
                r7 = r4
                goto L77
            L72:
                java.lang.Boolean r7 = java.lang.Boolean.TRUE
                goto L77
            L75:
                java.lang.Boolean r7 = java.lang.Boolean.FALSE
            L77:
                if (r7 == 0) goto L7e
                boolean r7 = r7.booleanValue()
                goto L8b
            L7e:
                android.content.Context r7 = r0.context
                android.content.res.Resources r7 = r7.getResources()
                r0 = 17891676(0x111015c, float:2.663327E-38)
                boolean r7 = r7.getBoolean(r0)
            L8b:
                if (r7 == 0) goto L8f
                r7 = r5
                goto L90
            L8f:
                r7 = r8
            L90:
                java.lang.Boolean r7 = java.lang.Boolean.valueOf(r7)
                r2.L$0 = r4
                r2.L$1 = r4
                r2.L$2 = r4
                r2.L$3 = r4
                r2.I$0 = r8
                r2.label = r5
                java.lang.Object r6 = r6.emit(r7, r2)
                if (r6 != r3) goto La7
                return r3
            La7:
                kotlin.Unit r6 = kotlin.Unit.INSTANCE
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.wallpapers.data.repository.WallpaperRepositoryImpl$special$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    public /* synthetic */ WallpaperRepositoryImpl$special$$inlined$map$1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(FlowCollector flowCollector, Continuation continuation) {
        int i = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        switch (i) {
            case 0:
                FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1 flowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1 = (FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1) this.$this_unsafeTransform$inlined;
                WallpaperRepositoryImpl wallpaperRepositoryImpl = this.this$0;
                AnonymousClass2 anonymousClass2 = new AnonymousClass2();
                anonymousClass2.$this_unsafeFlow = flowCollector;
                anonymousClass2.this$0 = wallpaperRepositoryImpl;
                VarHandle.storeStoreFence();
                Object objCollect = flowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1.collect(anonymousClass2, continuation);
                return objCollect == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect : unit;
            default:
                ReadonlyStateFlow readonlyStateFlow = (ReadonlyStateFlow) this.$this_unsafeTransform$inlined;
                WallpaperRepositoryImpl wallpaperRepositoryImpl2 = this.this$0;
                WallpaperRepositoryImpl$special$$inlined$map$2$2 wallpaperRepositoryImpl$special$$inlined$map$2$2 = new WallpaperRepositoryImpl$special$$inlined$map$2$2();
                wallpaperRepositoryImpl$special$$inlined$map$2$2.$this_unsafeFlow = flowCollector;
                wallpaperRepositoryImpl$special$$inlined$map$2$2.this$0 = wallpaperRepositoryImpl2;
                VarHandle.storeStoreFence();
                Object objCollect2 = readonlyStateFlow.$$delegate_0.collect(wallpaperRepositoryImpl$special$$inlined$map$2$2, continuation);
                return objCollect2 == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect2 : unit;
        }
    }
}
