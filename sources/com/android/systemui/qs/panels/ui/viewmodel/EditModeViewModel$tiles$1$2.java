package com.android.systemui.qs.panels.ui.viewmodel;

import android.content.Context;
import androidx.compose.foundation.text.InlineTextContentKt;
import androidx.compose.ui.text.AnnotatedString;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.common.shared.model.Text;
import com.android.systemui.common.ui.compose.TextExtKt;
import com.android.systemui.qs.pipeline.shared.TileSpec;
import com.android.systemui.qs.shared.model.TileCategory;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.builders.SetBuilder;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class EditModeViewModel$tiles$1$2 extends SuspendLambda implements Function3 {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ EditModeViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EditModeViewModel$tiles$1$2(EditModeViewModel editModeViewModel, Continuation continuation) {
        super(3, continuation);
        this.this$0 = editModeViewModel;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        EditModeViewModel$tiles$1$2 editModeViewModel$tiles$1$2 = new EditModeViewModel$tiles$1$2(this.this$0, (Continuation) obj3);
        editModeViewModel$tiles$1$2.L$0 = (List) obj;
        return editModeViewModel$tiles$1$2.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        AnnotatedString annotatedString;
        List list = (List) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        EditModeViewModel editModeViewModel = this.this$0;
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i = 0; i < size; i++) {
            UnloadedEditTileViewModel unloadedEditTileViewModel = (UnloadedEditTileViewModel) list.get(i);
            Context context = editModeViewModel.context;
            Icon icon = unloadedEditTileViewModel.appIcon;
            TileSpec tileSpec = unloadedEditTileViewModel.tileSpec;
            AnnotatedString annotatedString2 = TextExtKt.toAnnotatedString(unloadedEditTileViewModel.label, context);
            if (annotatedString2 == null) {
                annotatedString2 = new AnnotatedString(tileSpec.getSpec());
            }
            AnnotatedString annotatedString3 = null;
            if (icon != null) {
                AnnotatedString.Builder builder = new AnnotatedString.Builder();
                InlineTextContentKt.appendInlineContent$default(builder, "appIcon");
                builder.text.append(' ');
                builder.append(annotatedString2);
                annotatedString = builder.toAnnotatedString();
            } else {
                annotatedString = null;
            }
            Icon icon2 = unloadedEditTileViewModel.icon;
            Text text = unloadedEditTileViewModel.appName;
            if (text != null) {
                annotatedString3 = TextExtKt.toAnnotatedString(text, context);
            }
            boolean z = unloadedEditTileViewModel.isCurrent;
            boolean z2 = unloadedEditTileViewModel.isDualTarget;
            SetBuilder setBuilder = unloadedEditTileViewModel.availableEditActions;
            TileCategory tileCategory = unloadedEditTileViewModel.category;
            EditTileViewModel editTileViewModel = new EditTileViewModel();
            editTileViewModel.tileSpec = tileSpec;
            editTileViewModel.icon = icon2;
            editTileViewModel.label = annotatedString2;
            editTileViewModel.inlinedLabel = annotatedString;
            editTileViewModel.appName = annotatedString3;
            editTileViewModel.appIcon = icon;
            editTileViewModel.isCurrent = z;
            editTileViewModel.isDualTarget = z2;
            editTileViewModel.availableEditActions = setBuilder;
            editTileViewModel.category = tileCategory;
            VarHandle.storeStoreFence();
            arrayList.add(editTileViewModel);
        }
        return arrayList;
    }
}
