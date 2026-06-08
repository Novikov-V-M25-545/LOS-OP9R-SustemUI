package com.android.systemui.keyboard.shortcut.ui;

import android.content.Context;
import android.content.res.Resources;
import androidx.compose.foundation.text.input.internal.AndroidLegacyPlatformTextInputServiceAdapter$startInput$2$1$1$$ExternalSyntheticOutline0;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.constraintlayout.widget.ConstraintSet;
import com.android.systemui.keyboard.shortcut.ui.model.ShortcutCustomizationUiState;
import com.android.systemui.keyboard.shortcut.ui.viewmodel.ShortcutCustomizationViewModel;
import com.android.systemui.lifecycle.ExclusiveActivatable;
import com.android.systemui.statusbar.phone.ComponentSystemUIDialog;
import com.android.systemui.statusbar.phone.SystemUIDialogFactory;
import com.android.systemui.statusbar.phone.SystemUIDialogFactoryExtKt;
import java.lang.invoke.VarHandle;
import kotlin.KotlinNothingValueException;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.ReadonlyStateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ShortcutCustomizationDialogStarter extends ExclusiveActivatable {
    public ComponentSystemUIDialog dialog;
    public SystemUIDialogFactory dialogFactory;
    public Context displayContext;
    public Resources resources;
    public ShortcutCustomizationViewModel viewModel;

    /* JADX INFO: renamed from: com.android.systemui.keyboard.shortcut.ui.ShortcutCustomizationDialogStarter$onActivated$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
            ShortcutCustomizationDialogStarter.this.onActivated(this);
            return CoroutineSingletons.COROUTINE_SUSPENDED;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.keyboard.shortcut.ui.ShortcutCustomizationDialogStarter$onActivated$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.android.systemui.keyboard.shortcut.ui.ShortcutCustomizationDialogStarter$onActivated$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class AnonymousClass1 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ ShortcutCustomizationDialogStarter this$0;

            /* JADX INFO: renamed from: com.android.systemui.keyboard.shortcut.ui.ShortcutCustomizationDialogStarter$onActivated$2$1$1, reason: invalid class name and collision with other inner class name */
            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            public final class C01401 implements FlowCollector {
                public /* synthetic */ ShortcutCustomizationDialogStarter this$0;

                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    ShortcutCustomizationUiState shortcutCustomizationUiState = (ShortcutCustomizationUiState) obj;
                    ShortcutCustomizationDialogStarter shortcutCustomizationDialogStarter = this.this$0;
                    if ((shortcutCustomizationUiState instanceof ShortcutCustomizationUiState.AddShortcutDialog) || (shortcutCustomizationUiState instanceof ShortcutCustomizationUiState.DeleteShortcutDialog) || (shortcutCustomizationUiState instanceof ShortcutCustomizationUiState.ResetShortcutDialog)) {
                        if (shortcutCustomizationDialogStarter.dialog == null) {
                            SystemUIDialogFactory systemUIDialogFactory = shortcutCustomizationDialogStarter.dialogFactory;
                            Context context = shortcutCustomizationDialogStarter.displayContext;
                            ShortcutCustomizationDialogDelegate shortcutCustomizationDialogDelegate = new ShortcutCustomizationDialogDelegate();
                            ShortcutCustomizationDialogStarter$$ExternalSyntheticLambda0 shortcutCustomizationDialogStarter$$ExternalSyntheticLambda0 = new ShortcutCustomizationDialogStarter$$ExternalSyntheticLambda0();
                            shortcutCustomizationDialogStarter$$ExternalSyntheticLambda0.f$0 = shortcutCustomizationDialogStarter;
                            VarHandle.storeStoreFence();
                            ComponentSystemUIDialog componentSystemUIDialogCreate$default = SystemUIDialogFactoryExtKt.create$default(systemUIDialogFactory, context, 0, null, shortcutCustomizationDialogDelegate, ComposableLambdaKt.composableLambdaInstance(-360329903, true, shortcutCustomizationDialogStarter$$ExternalSyntheticLambda0), 14);
                            componentSystemUIDialogCreate$default.show();
                            shortcutCustomizationDialogStarter.dialog = componentSystemUIDialogCreate$default;
                        }
                    } else {
                        if (!(shortcutCustomizationUiState instanceof ShortcutCustomizationUiState.Inactive)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        ComponentSystemUIDialog componentSystemUIDialog = shortcutCustomizationDialogStarter.dialog;
                        if (componentSystemUIDialog != null) {
                            componentSystemUIDialog.dismiss();
                        }
                        shortcutCustomizationDialogStarter.dialog = null;
                    }
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(ShortcutCustomizationDialogStarter shortcutCustomizationDialogStarter, Continuation continuation) {
                super(2, continuation);
                this.this$0 = shortcutCustomizationDialogStarter;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass1(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                return CoroutineSingletons.COROUTINE_SUSPENDED;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    ShortcutCustomizationDialogStarter shortcutCustomizationDialogStarter = this.this$0;
                    ReadonlyStateFlow readonlyStateFlow = shortcutCustomizationDialogStarter.viewModel.shortcutCustomizationUiState;
                    C01401 c01401 = new C01401();
                    c01401.this$0 = shortcutCustomizationDialogStarter;
                    VarHandle.storeStoreFence();
                    this.label = 1;
                    if (readonlyStateFlow.$$delegate_0.collect(c01401, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                throw new KotlinNothingValueException();
            }
        }

        /* JADX INFO: renamed from: com.android.systemui.keyboard.shortcut.ui.ShortcutCustomizationDialogStarter$onActivated$2$2, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class C01412 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ ShortcutCustomizationDialogStarter this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C01412(ShortcutCustomizationDialogStarter shortcutCustomizationDialogStarter, Continuation continuation) {
                super(2, continuation);
                this.this$0 = shortcutCustomizationDialogStarter;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C01412(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                ((C01412) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                return CoroutineSingletons.COROUTINE_SUSPENDED;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i = this.label;
                if (i != 0) {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    throw AndroidLegacyPlatformTextInputServiceAdapter$startInput$2$1$1$$ExternalSyntheticOutline0.m(obj);
                }
                ResultKt.throwOnFailure(obj);
                ShortcutCustomizationViewModel shortcutCustomizationViewModel = this.this$0.viewModel;
                this.label = 1;
                shortcutCustomizationViewModel.activate(this);
                return coroutineSingletons;
            }
        }

        public AnonymousClass2(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass2 anonymousClass2 = ShortcutCustomizationDialogStarter.this.new AnonymousClass2(continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass1(ShortcutCustomizationDialogStarter.this, null), 3);
            return BuildersKt.launch$default(coroutineScope, null, null, new C01412(ShortcutCustomizationDialogStarter.this, null), 3);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.android.systemui.lifecycle.ExclusiveActivatable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object onActivated(kotlin.coroutines.Continuation r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.android.systemui.keyboard.shortcut.ui.ShortcutCustomizationDialogStarter.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r6
            com.android.systemui.keyboard.shortcut.ui.ShortcutCustomizationDialogStarter$onActivated$1 r0 = (com.android.systemui.keyboard.shortcut.ui.ShortcutCustomizationDialogStarter.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L1a
        L13:
            com.android.systemui.keyboard.shortcut.ui.ShortcutCustomizationDialogStarter$onActivated$1 r0 = new com.android.systemui.keyboard.shortcut.ui.ShortcutCustomizationDialogStarter$onActivated$1
            kotlin.coroutines.jvm.internal.ContinuationImpl r6 = (kotlin.coroutines.jvm.internal.ContinuationImpl) r6
            r0.<init>(r6)
        L1a:
            java.lang.Object r6 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L39
            if (r2 == r4) goto L35
            if (r2 == r3) goto L30
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L30:
            kotlin.KotlinNothingValueException r5 = androidx.compose.foundation.text.input.internal.AndroidLegacyPlatformTextInputServiceAdapter$startInput$2$1$1$$ExternalSyntheticOutline0.m(r6)
            throw r5
        L35:
            kotlin.ResultKt.throwOnFailure(r6)
            goto L4b
        L39:
            kotlin.ResultKt.throwOnFailure(r6)
            com.android.systemui.keyboard.shortcut.ui.ShortcutCustomizationDialogStarter$onActivated$2 r6 = new com.android.systemui.keyboard.shortcut.ui.ShortcutCustomizationDialogStarter$onActivated$2
            r2 = 0
            r6.<init>(r2)
            r0.label = r4
            java.lang.Object r5 = kotlinx.coroutines.CoroutineScopeKt.coroutineScope(r0, r6)
            if (r5 != r1) goto L4b
            return r1
        L4b:
            r0.label = r3
            kotlinx.coroutines.DelayKt.awaitCancellation(r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyboard.shortcut.ui.ShortcutCustomizationDialogStarter.onActivated(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
