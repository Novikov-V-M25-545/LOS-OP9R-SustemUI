package com.android.systemui.statusbar.pipeline.satellite.data.demo;

import androidx.constraintlayout.widget.ConstraintSet;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DemoDeviceBasedSatelliteDataSource$special$$inlined$map$1 implements Flow {
    public /* synthetic */ Flow $this_unsafeTransform$inlined;
    public /* synthetic */ DemoDeviceBasedSatelliteDataSource this$0;

    /* JADX INFO: renamed from: com.android.systemui.statusbar.pipeline.satellite.data.demo.DemoDeviceBasedSatelliteDataSource$special$$inlined$map$1$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements FlowCollector {
        public /* synthetic */ FlowCollector $this_unsafeFlow;
        public /* synthetic */ DemoDeviceBasedSatelliteDataSource this$0;

        /* JADX INFO: renamed from: com.android.systemui.statusbar.pipeline.satellite.data.demo.DemoDeviceBasedSatelliteDataSource$special$$inlined$map$1$2$1, reason: invalid class name */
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

        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @Override // kotlinx.coroutines.flow.FlowCollector
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object emit(java.lang.Object r10, kotlin.coroutines.Continuation r11) {
            /*
                r9 = this;
                boolean r0 = r11 instanceof com.android.systemui.statusbar.pipeline.satellite.data.demo.DemoDeviceBasedSatelliteDataSource$special$$inlined$map$1.AnonymousClass2.AnonymousClass1
                if (r0 == 0) goto L13
                r0 = r11
                com.android.systemui.statusbar.pipeline.satellite.data.demo.DemoDeviceBasedSatelliteDataSource$special$$inlined$map$1$2$1 r0 = (com.android.systemui.statusbar.pipeline.satellite.data.demo.DemoDeviceBasedSatelliteDataSource$special$$inlined$map$1.AnonymousClass2.AnonymousClass1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.label = r1
                goto L18
            L13:
                com.android.systemui.statusbar.pipeline.satellite.data.demo.DemoDeviceBasedSatelliteDataSource$special$$inlined$map$1$2$1 r0 = new com.android.systemui.statusbar.pipeline.satellite.data.demo.DemoDeviceBasedSatelliteDataSource$special$$inlined$map$1$2$1
                r0.<init>(r11)
            L18:
                java.lang.Object r11 = r0.result
                kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                int r2 = r0.label
                r3 = 1
                if (r2 == 0) goto L38
                if (r2 != r3) goto L30
                java.lang.Object r9 = r0.L$3
                kotlinx.coroutines.flow.FlowCollector r9 = (kotlinx.coroutines.flow.FlowCollector) r9
                java.lang.Object r9 = r0.L$1
                com.android.systemui.statusbar.pipeline.satellite.data.demo.DemoDeviceBasedSatelliteDataSource$special$$inlined$map$1$2$1 r9 = (com.android.systemui.statusbar.pipeline.satellite.data.demo.DemoDeviceBasedSatelliteDataSource$special$$inlined$map$1.AnonymousClass2.AnonymousClass1) r9
                kotlin.ResultKt.throwOnFailure(r11)
                goto Lb7
            L30:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
                r9.<init>(r10)
                throw r9
            L38:
                kotlin.ResultKt.throwOnFailure(r11)
                kotlinx.coroutines.flow.FlowCollector r9 = r9.$this_unsafeFlow
                android.os.Bundle r10 = (android.os.Bundle) r10
                com.android.systemui.statusbar.pipeline.satellite.data.demo.DemoDeviceBasedSatelliteDataSource$DemoSatelliteEvent r11 = com.android.systemui.statusbar.pipeline.satellite.data.demo.DemoDeviceBasedSatelliteDataSource.DEFAULT_VALUE
                java.lang.String r11 = "satellite"
                java.lang.String r11 = r10.getString(r11)
                r2 = 0
                r4 = 0
                if (r11 != 0) goto L4d
                goto L56
            L4d:
                java.lang.String r5 = "show"
                boolean r11 = r11.equals(r5)
                if (r11 != 0) goto L58
            L56:
                r11 = r4
                goto La4
            L58:
                com.android.systemui.statusbar.pipeline.satellite.data.demo.DemoDeviceBasedSatelliteDataSource$DemoSatelliteEvent r11 = new com.android.systemui.statusbar.pipeline.satellite.data.demo.DemoDeviceBasedSatelliteDataSource$DemoSatelliteEvent
                java.lang.String r5 = "connection"
                java.lang.String r5 = r10.getString(r5)
                if (r5 != 0) goto L65
                com.android.systemui.statusbar.pipeline.satellite.shared.model.SatelliteConnectionState r5 = com.android.systemui.statusbar.pipeline.satellite.shared.model.SatelliteConnectionState.Unknown
                goto L93
            L65:
                int r6 = r5.length()     // Catch: java.lang.IllegalArgumentException -> L91
                if (r6 <= 0) goto L8c
                java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: java.lang.IllegalArgumentException -> L91
                r6.<init>()     // Catch: java.lang.IllegalArgumentException -> L91
                char r7 = r5.charAt(r2)     // Catch: java.lang.IllegalArgumentException -> L91
                java.lang.String r7 = java.lang.String.valueOf(r7)     // Catch: java.lang.IllegalArgumentException -> L91
                java.util.Locale r8 = java.util.Locale.ROOT     // Catch: java.lang.IllegalArgumentException -> L91
                java.lang.String r7 = r7.toUpperCase(r8)     // Catch: java.lang.IllegalArgumentException -> L91
                r6.append(r7)     // Catch: java.lang.IllegalArgumentException -> L91
                java.lang.String r5 = r5.substring(r3)     // Catch: java.lang.IllegalArgumentException -> L91
                r6.append(r5)     // Catch: java.lang.IllegalArgumentException -> L91
                java.lang.String r5 = r6.toString()     // Catch: java.lang.IllegalArgumentException -> L91
            L8c:
                com.android.systemui.statusbar.pipeline.satellite.shared.model.SatelliteConnectionState r5 = com.android.systemui.statusbar.pipeline.satellite.shared.model.SatelliteConnectionState.valueOf(r5)     // Catch: java.lang.IllegalArgumentException -> L91
                goto L93
            L91:
                com.android.systemui.statusbar.pipeline.satellite.shared.model.SatelliteConnectionState r5 = com.android.systemui.statusbar.pipeline.satellite.shared.model.SatelliteConnectionState.Unknown
            L93:
                java.lang.String r6 = "level"
                java.lang.String r10 = r10.getString(r6)
                if (r10 == 0) goto La0
                int r10 = java.lang.Integer.parseInt(r10)
                goto La1
            La0:
                r10 = r2
            La1:
                r11.<init>(r5, r10)
            La4:
                r0.L$0 = r4
                r0.L$1 = r4
                r0.L$2 = r4
                r0.L$3 = r4
                r0.I$0 = r2
                r0.label = r3
                java.lang.Object r9 = r9.emit(r11, r0)
                if (r9 != r1) goto Lb7
                return r1
            Lb7:
                kotlin.Unit r9 = kotlin.Unit.INSTANCE
                return r9
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.pipeline.satellite.data.demo.DemoDeviceBasedSatelliteDataSource$special$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(FlowCollector flowCollector, Continuation continuation) {
        Flow flow = this.$this_unsafeTransform$inlined;
        DemoDeviceBasedSatelliteDataSource demoDeviceBasedSatelliteDataSource = this.this$0;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.$this_unsafeFlow = flowCollector;
        anonymousClass2.this$0 = demoDeviceBasedSatelliteDataSource;
        VarHandle.storeStoreFence();
        Object objCollect = flow.collect(anonymousClass2, continuation);
        return objCollect == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect : Unit.INSTANCE;
    }
}
