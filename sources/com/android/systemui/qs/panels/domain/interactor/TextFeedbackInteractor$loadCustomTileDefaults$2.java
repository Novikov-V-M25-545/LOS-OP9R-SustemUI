package com.android.systemui.qs.panels.domain.interactor;

import android.content.ComponentName;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.graphics.drawable.Drawable;
import com.android.systemui.common.shared.model.ContentDescription;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.qs.panels.domain.model.TextFeedbackModel;
import com.android.systemui.qs.pipeline.data.repository.InstalledTilesComponentRepositoryImpl;
import com.android.systemui.settings.UserTrackerImpl;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class TextFeedbackInteractor$loadCustomTileDefaults$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ ComponentName $componentName;
    int label;
    final /* synthetic */ TextFeedbackInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TextFeedbackInteractor$loadCustomTileDefaults$2(TextFeedbackInteractor textFeedbackInteractor, ComponentName componentName, Continuation continuation) {
        super(2, continuation);
        this.this$0 = textFeedbackInteractor;
        this.$componentName = componentName;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new TextFeedbackInteractor$loadCustomTileDefaults$2(this.this$0, this.$componentName, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((TextFeedbackInteractor$loadCustomTileDefaults$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        List list;
        Object next;
        TextFeedbackModel.NoFeedback noFeedback = TextFeedbackModel.NoFeedback.INSTANCE;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        TextFeedbackInteractor textFeedbackInteractor = this.this$0;
        InstalledTilesComponentRepositoryImpl installedTilesComponentRepositoryImpl = textFeedbackInteractor.installedTilesComponentRepository;
        int userId = ((UserTrackerImpl) textFeedbackInteractor.userTracker).getUserId();
        synchronized (installedTilesComponentRepositoryImpl.userMap) {
            list = (List) installedTilesComponentRepositoryImpl.getForUserLocked(userId).getValue();
        }
        ComponentName componentName = this.$componentName;
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (Intrinsics.areEqual(((ServiceInfo) next).getComponentName(), componentName)) {
                break;
            }
        }
        ServiceInfo serviceInfo = (ServiceInfo) next;
        if (serviceInfo != null) {
            PackageManager packageManager = ((UserTrackerImpl) this.this$0.userTracker).getUserContext().getPackageManager();
            CharSequence charSequenceLoadLabel = serviceInfo.loadLabel(packageManager);
            Drawable drawableLoadIcon = serviceInfo.loadIcon(packageManager);
            if (drawableLoadIcon != null) {
                String string = charSequenceLoadLabel.toString();
                Icon.Loaded loaded = new Icon.Loaded(drawableLoadIcon, (ContentDescription) null, (Integer) null, 12);
                TextFeedbackModel.LoadedTextFeedback loadedTextFeedback = new TextFeedbackModel.LoadedTextFeedback();
                loadedTextFeedback.label = string;
                loadedTextFeedback.icon = loaded;
                VarHandle.storeStoreFence();
                return loadedTextFeedback;
            }
        }
        return noFeedback;
    }
}
