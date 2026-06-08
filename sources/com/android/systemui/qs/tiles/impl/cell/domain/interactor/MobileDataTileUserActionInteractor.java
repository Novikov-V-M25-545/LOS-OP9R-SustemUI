package com.android.systemui.qs.tiles.impl.cell.domain.interactor;

import android.content.Context;
import android.content.Intent;
import com.android.systemui.animation.DialogTransitionAnimator;
import com.android.systemui.animation.Expandable;
import com.android.systemui.animation.TransitionAnimator;
import com.android.systemui.qs.tiles.base.domain.actions.QSTileIntentUserInputHandlerImpl;
import com.android.systemui.qs.tiles.base.domain.interactor.QSTileUserActionInteractor;
import com.android.systemui.qs.tiles.base.domain.model.QSTileInput;
import com.android.systemui.qs.tiles.base.shared.model.QSTileUserAction;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionRepository;
import com.android.systemui.statusbar.pipeline.mobile.data.repository.MobileConnectionsRepository;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MobileDataTileUserActionInteractor implements QSTileUserActionInteractor {
    public Context context;
    public DialogTransitionAnimator dialogTransitionAnimator;
    public Intent longClickIntent;
    public CoroutineDispatcher mainDispatcher;
    public MobileConnectionsRepository mobileConnectionsRepository;
    public QSTileIntentUserInputHandlerImpl qsTileIntentUserActionHandler;
    public SystemUIDialog.Factory systemUIDialogFactory;

    /* JADX INFO: renamed from: com.android.systemui.qs.tiles.impl.cell.domain.interactor.MobileDataTileUserActionInteractor$handleClick$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ Expandable $expandable;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(Expandable expandable, Continuation continuation) {
            super(2, continuation);
            this.$expandable = expandable;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return MobileDataTileUserActionInteractor.this.new AnonymousClass2(this.$expandable, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            AnonymousClass2 anonymousClass2 = (AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2);
            Unit unit = Unit.INSTANCE;
            anonymousClass2.invokeSuspend(unit);
            return unit;
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            MobileDataTileUserActionInteractor mobileDataTileUserActionInteractor = MobileDataTileUserActionInteractor.this;
            Expandable expandable = this.$expandable;
            SystemUIDialog systemUIDialogCreate = mobileDataTileUserActionInteractor.systemUIDialogFactory.create();
            systemUIDialogCreate.setTitle(mobileDataTileUserActionInteractor.context.getString(R.string.mobile_data_enable_title));
            systemUIDialogCreate.setMessage(mobileDataTileUserActionInteractor.context.getString(R.string.mobile_data_enable_message));
            MobileDataTileUserActionInteractor$showEnableConfirmationDialog$1 mobileDataTileUserActionInteractor$showEnableConfirmationDialog$1 = new MobileDataTileUserActionInteractor$showEnableConfirmationDialog$1();
            mobileDataTileUserActionInteractor$showEnableConfirmationDialog$1.this$0 = mobileDataTileUserActionInteractor;
            VarHandle.storeStoreFence();
            systemUIDialogCreate.setPositiveButton(R.string.mobile_data_enable_turn_on, mobileDataTileUserActionInteractor$showEnableConfirmationDialog$1);
            systemUIDialogCreate.setNegativeButton(android.R.string.cancel, MobileDataTileUserActionInteractor$showEnableConfirmationDialog$2.INSTANCE, true);
            DialogTransitionAnimator.Controller controllerDialogTransitionController = expandable != null ? expandable.dialogTransitionController(null) : null;
            if (controllerDialogTransitionController != null) {
                DialogTransitionAnimator dialogTransitionAnimator = mobileDataTileUserActionInteractor.dialogTransitionAnimator;
                TransitionAnimator.Timings timings = DialogTransitionAnimator.TIMINGS;
                dialogTransitionAnimator.show(systemUIDialogCreate, controllerDialogTransitionController, false);
            } else {
                systemUIDialogCreate.show();
            }
            return Unit.INSTANCE;
        }
    }

    public final Object handleClick(Expandable expandable, SuspendLambda suspendLambda) throws Throwable {
        MobileConnectionRepository mobileConnectionRepository = (MobileConnectionRepository) this.mobileConnectionsRepository.getActiveMobileDataRepository().getValue();
        Unit unit = Unit.INSTANCE;
        if (mobileConnectionRepository != null) {
            if (((Boolean) mobileConnectionRepository.getDataEnabled().getValue()).booleanValue()) {
                mobileConnectionRepository.setDataEnabled(false);
                return unit;
            }
            Object objWithContext = BuildersKt.withContext(this.mainDispatcher, new AnonymousClass2(expandable, null), suspendLambda);
            if (objWithContext == CoroutineSingletons.COROUTINE_SUSPENDED) {
                return objWithContext;
            }
        }
        return unit;
    }

    @Override // com.android.systemui.qs.tiles.base.domain.interactor.QSTileUserActionInteractor
    public final Object handleInput(QSTileInput qSTileInput, Continuation continuation) throws Throwable {
        QSTileUserAction qSTileUserAction = qSTileInput.action;
        boolean z = qSTileUserAction instanceof QSTileUserAction.Click;
        Unit unit = Unit.INSTANCE;
        if (z) {
            Object objHandleClick = handleClick(((QSTileUserAction.Click) qSTileUserAction).expandable, (SuspendLambda) continuation);
            if (objHandleClick == CoroutineSingletons.COROUTINE_SUSPENDED) {
                return objHandleClick;
            }
        } else if (qSTileUserAction instanceof QSTileUserAction.LongClick) {
            this.qsTileIntentUserActionHandler.activityStarter.postStartActivityDismissingKeyguard(this.longClickIntent, 0, null != null ? ((QSTileUserAction.LongClick) qSTileUserAction).expandable.activityTransitionController(32, null, null, true) : null);
        }
        return unit;
    }
}
