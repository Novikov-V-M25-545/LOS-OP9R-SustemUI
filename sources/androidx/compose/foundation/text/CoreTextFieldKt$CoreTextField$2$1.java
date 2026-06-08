package androidx.compose.foundation.text;

import androidx.compose.foundation.text.selection.TextFieldSelectionManager;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.ui.text.input.ImeOptions;
import androidx.compose.ui.text.input.TextInputService;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.SafeFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class CoreTextFieldKt$CoreTextField$2$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ ImeOptions $imeOptions;
    final /* synthetic */ TextFieldSelectionManager $manager;
    final /* synthetic */ LegacyTextFieldState $state;
    final /* synthetic */ TextInputService $textInputService;
    final /* synthetic */ State $writeable$delegate;
    int label;

    /* JADX INFO: renamed from: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$2$1$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements FlowCollector {
        public /* synthetic */ ImeOptions $imeOptions;
        public /* synthetic */ TextFieldSelectionManager $manager;
        public /* synthetic */ LegacyTextFieldState $state;
        public /* synthetic */ TextInputService $textInputService;

        @Override // kotlinx.coroutines.flow.FlowCollector
        public final Object emit(Object obj, Continuation continuation) {
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            TextFieldSelectionManager textFieldSelectionManager = this.$manager;
            LegacyTextFieldState legacyTextFieldState = this.$state;
            if (zBooleanValue && legacyTextFieldState.getHasFocus()) {
                CoreTextFieldKt.startInputSession(this.$textInputService, legacyTextFieldState, textFieldSelectionManager.getValue$foundation(), this.$imeOptions, textFieldSelectionManager.offsetMapping);
            } else {
                CoreTextFieldKt.endInputSession(legacyTextFieldState);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CoreTextFieldKt$CoreTextField$2$1(LegacyTextFieldState legacyTextFieldState, State state, TextInputService textInputService, TextFieldSelectionManager textFieldSelectionManager, ImeOptions imeOptions, Continuation continuation) {
        super(2, continuation);
        this.$state = legacyTextFieldState;
        this.$writeable$delegate = state;
        this.$textInputService = textInputService;
        this.$manager = textFieldSelectionManager;
        this.$imeOptions = imeOptions;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new CoreTextFieldKt$CoreTextField$2$1(this.$state, this.$writeable$delegate, this.$textInputService, this.$manager, this.$imeOptions, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((CoreTextFieldKt$CoreTextField$2$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v4, types: [java.lang.Object, kotlin.Unit] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                State state = this.$writeable$delegate;
                CoreTextFieldKt$$ExternalSyntheticLambda3 coreTextFieldKt$$ExternalSyntheticLambda3 = new CoreTextFieldKt$$ExternalSyntheticLambda3(1);
                coreTextFieldKt$$ExternalSyntheticLambda3.f$0 = state;
                VarHandle.storeStoreFence();
                SafeFlow safeFlowSnapshotFlow = SnapshotStateKt.snapshotFlow(coreTextFieldKt$$ExternalSyntheticLambda3);
                LegacyTextFieldState legacyTextFieldState = this.$state;
                TextInputService textInputService = this.$textInputService;
                TextFieldSelectionManager textFieldSelectionManager = this.$manager;
                ImeOptions imeOptions = this.$imeOptions;
                AnonymousClass2 anonymousClass2 = new AnonymousClass2();
                anonymousClass2.$state = legacyTextFieldState;
                anonymousClass2.$textInputService = textInputService;
                anonymousClass2.$manager = textFieldSelectionManager;
                anonymousClass2.$imeOptions = imeOptions;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (safeFlowSnapshotFlow.collect(anonymousClass2, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            CoreTextFieldKt.endInputSession(this.$state);
            this = Unit.INSTANCE;
            return this;
        } catch (Throwable th) {
            CoreTextFieldKt.endInputSession(this.$state);
            throw th;
        }
    }
}
