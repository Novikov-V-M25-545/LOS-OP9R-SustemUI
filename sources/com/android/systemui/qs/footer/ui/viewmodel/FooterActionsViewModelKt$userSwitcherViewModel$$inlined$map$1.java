package com.android.systemui.qs.footer.ui.viewmodel;

import android.content.Context;
import androidx.constraintlayout.widget.ConstraintSet;
import com.android.systemui.plugins.FalsingManager;
import com.android.systemui.qs.footer.domain.interactor.FooterActionsInteractor;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class FooterActionsViewModelKt$userSwitcherViewModel$$inlined$map$1 implements Flow {
    public /* synthetic */ Object $onUserSwitcherClicked$inlined;
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object $themedContext$inlined;
    public /* synthetic */ Flow $this_unsafeTransform$inlined;

    /* JADX INFO: renamed from: com.android.systemui.qs.footer.ui.viewmodel.FooterActionsViewModelKt$userSwitcherViewModel$$inlined$map$1$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements FlowCollector {
        public /* synthetic */ FunctionReferenceImpl $onUserSwitcherClicked$inlined;
        public /* synthetic */ Context $themedContext$inlined;
        public /* synthetic */ FlowCollector $this_unsafeFlow;

        /* JADX INFO: renamed from: com.android.systemui.qs.footer.ui.viewmodel.FooterActionsViewModelKt$userSwitcherViewModel$$inlined$map$1$2$1, reason: invalid class name */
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

        /* JADX WARN: Removed duplicated region for block: B:30:0x009b A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        @Override // kotlinx.coroutines.flow.FlowCollector
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object emit(java.lang.Object r9, kotlin.coroutines.Continuation r10) {
            /*
                r8 = this;
                boolean r0 = r10 instanceof com.android.systemui.qs.footer.ui.viewmodel.FooterActionsViewModelKt$userSwitcherViewModel$$inlined$map$1.AnonymousClass2.AnonymousClass1
                if (r0 == 0) goto L13
                r0 = r10
                com.android.systemui.qs.footer.ui.viewmodel.FooterActionsViewModelKt$userSwitcherViewModel$$inlined$map$1$2$1 r0 = (com.android.systemui.qs.footer.ui.viewmodel.FooterActionsViewModelKt$userSwitcherViewModel$$inlined$map$1.AnonymousClass2.AnonymousClass1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.label = r1
                goto L18
            L13:
                com.android.systemui.qs.footer.ui.viewmodel.FooterActionsViewModelKt$userSwitcherViewModel$$inlined$map$1$2$1 r0 = new com.android.systemui.qs.footer.ui.viewmodel.FooterActionsViewModelKt$userSwitcherViewModel$$inlined$map$1$2$1
                r0.<init>(r10)
            L18:
                java.lang.Object r10 = r0.result
                kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
                int r2 = r0.label
                r3 = 1
                if (r2 == 0) goto L37
                if (r2 != r3) goto L2f
                java.lang.Object r8 = r0.L$3
                kotlinx.coroutines.flow.FlowCollector r8 = (kotlinx.coroutines.flow.FlowCollector) r8
                java.lang.Object r8 = r0.L$1
                com.android.systemui.qs.footer.ui.viewmodel.FooterActionsViewModelKt$userSwitcherViewModel$$inlined$map$1$2$1 r8 = (com.android.systemui.qs.footer.ui.viewmodel.FooterActionsViewModelKt$userSwitcherViewModel$$inlined$map$1.AnonymousClass2.AnonymousClass1) r8
                kotlin.ResultKt.throwOnFailure(r10)
                goto L9c
            L2f:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r9)
                throw r8
            L37:
                kotlin.ResultKt.throwOnFailure(r10)
                kotlinx.coroutines.flow.FlowCollector r10 = r8.$this_unsafeFlow
                com.android.systemui.qs.footer.data.model.UserSwitcherStatusModel r9 = (com.android.systemui.qs.footer.data.model.UserSwitcherStatusModel) r9
                com.android.systemui.qs.footer.data.model.UserSwitcherStatusModel$Disabled r2 = com.android.systemui.qs.footer.data.model.UserSwitcherStatusModel.Disabled.INSTANCE
                boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r9, r2)
                r4 = 0
                if (r2 == 0) goto L48
                goto L59
            L48:
                boolean r2 = r9 instanceof com.android.systemui.qs.footer.data.model.UserSwitcherStatusModel.Enabled
                if (r2 == 0) goto L9f
                com.android.systemui.qs.footer.data.model.UserSwitcherStatusModel$Enabled r9 = (com.android.systemui.qs.footer.data.model.UserSwitcherStatusModel.Enabled) r9
                android.graphics.drawable.Drawable r2 = r9.currentUserImage
                if (r2 != 0) goto L5b
                java.lang.String r8 = "FooterActionsViewModel"
                java.lang.String r9 = "Skipped the addition of user switcher button because currentUserImage is missing"
                android.util.Log.e(r8, r9)
            L59:
                r5 = r4
                goto L88
            L5b:
                android.content.Context r5 = r8.$themedContext$inlined
                kotlin.jvm.internal.FunctionReferenceImpl r8 = r8.$onUserSwitcherClicked$inlined
                java.lang.String r9 = r9.currentUserName
                if (r9 == 0) goto L6f
                r6 = 2131951905(0x7f130121, float:1.9540238E38)
                java.lang.Object[] r9 = new java.lang.Object[]{r9}
                java.lang.String r9 = r5.getString(r6, r9)
                goto L70
            L6f:
                r9 = r4
            L70:
                com.android.systemui.qs.footer.ui.viewmodel.FooterActionsButtonViewModel$UserSwitcherViewModel r5 = new com.android.systemui.qs.footer.ui.viewmodel.FooterActionsButtonViewModel$UserSwitcherViewModel
                com.android.systemui.common.shared.model.Icon$Loaded r6 = new com.android.systemui.common.shared.model.Icon$Loaded
                com.android.systemui.common.shared.model.ContentDescription$Loaded r7 = new com.android.systemui.common.shared.model.ContentDescription$Loaded
                r7.<init>(r9)
                r9 = 12
                r6.<init>(r2, r7, r4, r9)
                r5.<init>()
                r5.icon = r6
                r5.onClick = r8
                java.lang.invoke.VarHandle.storeStoreFence()
            L88:
                r0.L$0 = r4
                r0.L$1 = r4
                r0.L$2 = r4
                r0.L$3 = r4
                r8 = 0
                r0.I$0 = r8
                r0.label = r3
                java.lang.Object r8 = r10.emit(r5, r0)
                if (r8 != r1) goto L9c
                return r1
            L9c:
                kotlin.Unit r8 = kotlin.Unit.INSTANCE
                return r8
            L9f:
                kotlin.NoWhenBranchMatchedException r8 = new kotlin.NoWhenBranchMatchedException
                r8.<init>()
                throw r8
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.footer.ui.viewmodel.FooterActionsViewModelKt$userSwitcherViewModel$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    public /* synthetic */ FooterActionsViewModelKt$userSwitcherViewModel$$inlined$map$1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlinx.coroutines.flow.Flow
    public final Object collect(FlowCollector flowCollector, Continuation continuation) {
        int i = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        switch (i) {
            case 0:
                Flow flow = this.$this_unsafeTransform$inlined;
                Context context = (Context) this.$themedContext$inlined;
                FunctionReferenceImpl functionReferenceImpl = (FunctionReferenceImpl) this.$onUserSwitcherClicked$inlined;
                AnonymousClass2 anonymousClass2 = new AnonymousClass2();
                anonymousClass2.$this_unsafeFlow = flowCollector;
                anonymousClass2.$themedContext$inlined = context;
                anonymousClass2.$onUserSwitcherClicked$inlined = functionReferenceImpl;
                VarHandle.storeStoreFence();
                Object objCollect = flow.collect(anonymousClass2, continuation);
                return objCollect == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect : unit;
            default:
                Flow flow2 = this.$this_unsafeTransform$inlined;
                FalsingManager falsingManager = (FalsingManager) this.$themedContext$inlined;
                FooterActionsInteractor footerActionsInteractor = (FooterActionsInteractor) this.$onUserSwitcherClicked$inlined;
                FooterActionsViewModelKt$createFooterActionsViewModel$$inlined$map$1$2 footerActionsViewModelKt$createFooterActionsViewModel$$inlined$map$1$2 = new FooterActionsViewModelKt$createFooterActionsViewModel$$inlined$map$1$2();
                footerActionsViewModelKt$createFooterActionsViewModel$$inlined$map$1$2.$this_unsafeFlow = flowCollector;
                footerActionsViewModelKt$createFooterActionsViewModel$$inlined$map$1$2.$falsingManager$inlined = falsingManager;
                footerActionsViewModelKt$createFooterActionsViewModel$$inlined$map$1$2.$footerActionsInteractor$inlined = footerActionsInteractor;
                VarHandle.storeStoreFence();
                Object objCollect2 = flow2.collect(footerActionsViewModelKt$createFooterActionsViewModel$$inlined$map$1$2, continuation);
                return objCollect2 == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect2 : unit;
        }
    }
}
