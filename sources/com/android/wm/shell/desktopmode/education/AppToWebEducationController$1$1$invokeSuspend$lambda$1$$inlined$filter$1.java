package com.android.wm.shell.desktopmode.education;

import androidx.constraintlayout.widget.ConstraintSet;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt__ErrorsKt$catch$$inlined$unsafeFlow$1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class AppToWebEducationController$1$1$invokeSuspend$lambda$1$$inlined$filter$1 implements Flow {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Flow $this_unsafeTransform$inlined;
    public /* synthetic */ AppToWebEducationController this$0;

    /* JADX INFO: renamed from: com.android.wm.shell.desktopmode.education.AppToWebEducationController$1$1$invokeSuspend$lambda$1$$inlined$filter$1$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements FlowCollector {
        public /* synthetic */ FlowCollector $this_unsafeFlow;
        public /* synthetic */ AppToWebEducationController this$0;

        /* JADX INFO: renamed from: com.android.wm.shell.desktopmode.education.AppToWebEducationController$1$1$invokeSuspend$lambda$1$$inlined$filter$1$2$1, reason: invalid class name */
        public final class AnonymousClass1 extends ContinuationImpl {
            int I$0;
            int I$1;
            Object L$0;
            Object L$1;
            Object L$2;
            Object L$3;
            Object L$4;
            Object L$5;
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

        /* JADX WARN: Code restructure failed: missing block: B:27:0x00a7, code lost:
        
            if (r9.emit(r10, r0) == r1) goto L28;
         */
        /* JADX WARN: Removed duplicated region for block: B:26:0x0093  */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @Override // kotlinx.coroutines.flow.FlowCollector
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object emit(java.lang.Object r10, kotlin.coroutines.Continuation r11) {
            /*
                r9 = this;
                boolean r0 = r11 instanceof com.android.wm.shell.desktopmode.education.AppToWebEducationController$1$1$invokeSuspend$lambda$1$$inlined$filter$1.AnonymousClass2.AnonymousClass1
                if (r0 == 0) goto L13
                r0 = r11
                com.android.wm.shell.desktopmode.education.AppToWebEducationController$1$1$invokeSuspend$lambda$1$$inlined$filter$1$2$1 r0 = (com.android.wm.shell.desktopmode.education.AppToWebEducationController$1$1$invokeSuspend$lambda$1$$inlined$filter$1.AnonymousClass2.AnonymousClass1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.label = r1
                goto L18
            L13:
                com.android.wm.shell.desktopmode.education.AppToWebEducationController$1$1$invokeSuspend$lambda$1$$inlined$filter$1$2$1 r0 = new com.android.wm.shell.desktopmode.education.AppToWebEducationController$1$1$invokeSuspend$lambda$1$$inlined$filter$1$2$1
                r0.<init>(r11)
            L18:
                java.lang.Object r11 = r0.result
                kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                int r2 = r0.label
                r3 = 2
                r4 = 1
                r5 = 0
                if (r2 == 0) goto L54
                if (r2 == r4) goto L3c
                if (r2 != r3) goto L34
                java.lang.Object r9 = r0.L$3
                kotlinx.coroutines.flow.FlowCollector r9 = (kotlinx.coroutines.flow.FlowCollector) r9
                java.lang.Object r9 = r0.L$1
                com.android.wm.shell.desktopmode.education.AppToWebEducationController$1$1$invokeSuspend$lambda$1$$inlined$filter$1$2$1 r9 = (com.android.wm.shell.desktopmode.education.AppToWebEducationController$1$1$invokeSuspend$lambda$1$$inlined$filter$1.AnonymousClass2.AnonymousClass1) r9
                kotlin.ResultKt.throwOnFailure(r11)
                goto Laa
            L34:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
                r9.<init>(r10)
                throw r9
            L3c:
                int r9 = r0.I$0
                java.lang.Object r10 = r0.L$5
                com.android.wm.shell.desktopmode.CaptionState r10 = (com.android.wm.shell.desktopmode.CaptionState) r10
                java.lang.Object r10 = r0.L$4
                kotlin.coroutines.Continuation r10 = (kotlin.coroutines.Continuation) r10
                java.lang.Object r10 = r0.L$3
                kotlinx.coroutines.flow.FlowCollector r10 = (kotlinx.coroutines.flow.FlowCollector) r10
                java.lang.Object r2 = r0.L$2
                java.lang.Object r4 = r0.L$1
                com.android.wm.shell.desktopmode.education.AppToWebEducationController$1$1$invokeSuspend$lambda$1$$inlined$filter$1$2$1 r4 = (com.android.wm.shell.desktopmode.education.AppToWebEducationController$1$1$invokeSuspend$lambda$1$$inlined$filter$1.AnonymousClass2.AnonymousClass1) r4
                kotlin.ResultKt.throwOnFailure(r11)
                goto L82
            L54:
                kotlin.ResultKt.throwOnFailure(r11)
                kotlinx.coroutines.flow.FlowCollector r11 = r9.$this_unsafeFlow
                r2 = r10
                com.android.wm.shell.desktopmode.CaptionState r2 = (com.android.wm.shell.desktopmode.CaptionState) r2
                boolean r6 = r2 instanceof com.android.wm.shell.desktopmode.CaptionState.NoCaption
                r7 = 0
                if (r6 != 0) goto L86
                com.android.wm.shell.desktopmode.education.AppToWebEducationController r9 = r9.this$0
                com.android.wm.shell.desktopmode.education.AppToWebEducationFilter r9 = r9.appToWebEducationFilter
                r0.L$0 = r5
                r0.L$1 = r5
                r0.L$2 = r10
                r0.L$3 = r11
                r0.L$4 = r5
                r0.L$5 = r5
                r0.I$0 = r7
                r0.I$1 = r7
                r0.label = r4
                java.lang.Object r9 = r9.shouldShowAppToWebEducation(r2, r0)
                if (r9 != r1) goto L7e
                goto La9
            L7e:
                r2 = r10
                r10 = r11
                r11 = r9
                r9 = r7
            L82:
                r7 = r9
                r9 = r10
                r10 = r2
                goto L8b
            L86:
                java.lang.Boolean r9 = java.lang.Boolean.FALSE
                r8 = r11
                r11 = r9
                r9 = r8
            L8b:
                java.lang.Boolean r11 = (java.lang.Boolean) r11
                boolean r11 = r11.booleanValue()
                if (r11 == 0) goto Laa
                r0.L$0 = r5
                r0.L$1 = r5
                r0.L$2 = r5
                r0.L$3 = r5
                r0.L$4 = r5
                r0.L$5 = r5
                r0.I$0 = r7
                r0.label = r3
                java.lang.Object r9 = r9.emit(r10, r0)
                if (r9 != r1) goto Laa
            La9:
                return r1
            Laa:
                kotlin.Unit r9 = kotlin.Unit.INSTANCE
                return r9
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.desktopmode.education.AppToWebEducationController$1$1$invokeSuspend$lambda$1$$inlined$filter$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    public /* synthetic */ AppToWebEducationController$1$1$invokeSuspend$lambda$1$$inlined$filter$1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(FlowCollector flowCollector, Continuation continuation) throws Throwable {
        int i = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        switch (i) {
            case 0:
                Flow flow = this.$this_unsafeTransform$inlined;
                AppToWebEducationController appToWebEducationController = this.this$0;
                AnonymousClass2 anonymousClass2 = new AnonymousClass2();
                anonymousClass2.$this_unsafeFlow = flowCollector;
                anonymousClass2.this$0 = appToWebEducationController;
                VarHandle.storeStoreFence();
                Object objCollect = flow.collect(anonymousClass2, continuation);
                return objCollect == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect : unit;
            default:
                FlowKt__ErrorsKt$catch$$inlined$unsafeFlow$1 flowKt__ErrorsKt$catch$$inlined$unsafeFlow$1 = (FlowKt__ErrorsKt$catch$$inlined$unsafeFlow$1) this.$this_unsafeTransform$inlined;
                AppToWebEducationController appToWebEducationController2 = this.this$0;
                AppToWebEducationController$isEducationViewLimitReachedFlow$$inlined$map$1$2 appToWebEducationController$isEducationViewLimitReachedFlow$$inlined$map$1$2 = new AppToWebEducationController$isEducationViewLimitReachedFlow$$inlined$map$1$2();
                appToWebEducationController$isEducationViewLimitReachedFlow$$inlined$map$1$2.$this_unsafeFlow = flowCollector;
                appToWebEducationController$isEducationViewLimitReachedFlow$$inlined$map$1$2.this$0 = appToWebEducationController2;
                VarHandle.storeStoreFence();
                Object objCollect2 = flowKt__ErrorsKt$catch$$inlined$unsafeFlow$1.collect(appToWebEducationController$isEducationViewLimitReachedFlow$$inlined$map$1$2, continuation);
                return objCollect2 == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect2 : unit;
        }
    }
}
