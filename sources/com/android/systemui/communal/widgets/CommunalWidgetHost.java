package com.android.systemui.communal.widgets;

import android.appwidget.AppWidgetHost;
import android.appwidget.AppWidgetManager;
import android.appwidget.AppWidgetProviderInfo;
import android.content.ComponentName;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.UserHandle;
import android.widget.RemoteViews;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.log.core.Logger;
import com.android.systemui.user.domain.interactor.SelectedUserInteractor;
import java.lang.invoke.VarHandle;
import java.util.LinkedHashMap;
import java.util.Optional;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.StateFlowImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class CommunalWidgetHost {
    public StateFlowImpl _appWidgetProviders;
    public CommunalAppWidgetHost appWidgetHost;
    public Optional appWidgetManager;
    public ReadonlyStateFlow appWidgetProviders;
    public CoroutineScope bgScope;
    public Logger logger;
    public SelectedUserInteractor selectedUserInteractor;

    /* JADX INFO: renamed from: com.android.systemui.communal.widgets.CommunalWidgetHost$addListener$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function2 {
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            CommunalWidgetHost communalWidgetHost = (CommunalWidgetHost) this.receiver;
            CoroutineTracingKt.launchTraced$default(communalWidgetHost.bgScope, null, null, null, new CommunalWidgetHost$onProviderInfoUpdated$1(communalWidgetHost, ((Number) obj).intValue(), (AppWidgetProviderInfo) obj2, null), 7);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.communal.widgets.CommunalWidgetHost$refreshProviders$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C06361 extends SuspendLambda implements Function2 {
        int label;

        public C06361(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return CommunalWidgetHost.this.new C06361(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            C06361 c06361 = (C06361) create((CoroutineScope) obj, (Continuation) obj2);
            Unit unit = Unit.INSTANCE;
            c06361.invokeSuspend(unit);
            return unit;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            int[] appWidgetIds = CommunalWidgetHost.this.appWidgetHost.getAppWidgetIds();
            CommunalWidgetHost communalWidgetHost = CommunalWidgetHost.this;
            for (int i : appWidgetIds) {
                try {
                    communalWidgetHost.addListener(i);
                    Integer num = new Integer(i);
                    AppWidgetManager appWidgetManager = (AppWidgetManager) communalWidgetHost.appWidgetManager.orElse(null);
                    linkedHashMap.put(num, appWidgetManager != null ? appWidgetManager.getAppWidgetInfo(i) : null);
                } catch (DeadObjectException e) {
                    communalWidgetHost.logger.e("failed to add listener for " + i, e);
                    linkedHashMap.remove(new Integer(i));
                }
            }
            CommunalWidgetHost.this._appWidgetProviders.setValue(MapsKt.toMap(linkedHashMap));
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void addListener(int i) {
        CommunalAppWidgetHost communalAppWidgetHost = this.appWidgetHost;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(2, this, CommunalWidgetHost.class, "onProviderInfoUpdated", "onProviderInfoUpdated(ILandroid/appwidget/AppWidgetProviderInfo;)V", 0);
        CommunalAppWidgetHostListener communalAppWidgetHostListener = new CommunalAppWidgetHostListener();
        communalAppWidgetHostListener.appWidgetId = i;
        communalAppWidgetHostListener.onUpdateProviderInfo = anonymousClass1;
        VarHandle.storeStoreFence();
        communalAppWidgetHost.setListener(i, communalAppWidgetHostListener);
    }

    public final Integer allocateIdAndBindWidget(ComponentName componentName, UserHandle userHandle) {
        boolean zBindAppWidgetIdIfAllowed;
        Logger logger = this.logger;
        CommunalAppWidgetHost communalAppWidgetHost = this.appWidgetHost;
        int iAllocateAppWidgetId = communalAppWidgetHost.allocateAppWidgetId();
        if (userHandle == null) {
            userHandle = new UserHandle(this.selectedUserInteractor.getSelectedUserId());
        }
        if (this.appWidgetManager.isPresent()) {
            Bundle bundle = new Bundle();
            bundle.putInt("appWidgetCategory", 2);
            zBindAppWidgetIdIfAllowed = ((AppWidgetManager) this.appWidgetManager.get()).bindAppWidgetIdIfAllowed(iAllocateAppWidgetId, userHandle, componentName, bundle);
        } else {
            zBindAppWidgetIdIfAllowed = false;
        }
        if (!zBindAppWidgetIdIfAllowed) {
            communalAppWidgetHost.deleteAppWidgetId(iAllocateAppWidgetId);
            Logger.d$default(logger, "Failed to bind the widget " + componentName, null, 2, null);
            return null;
        }
        Logger.d$default(logger, "Successfully bound the widget " + componentName, null, 2, null);
        AppWidgetManager appWidgetManager = (AppWidgetManager) this.appWidgetManager.orElse(null);
        CoroutineTracingKt.launchTraced$default(this.bgScope, null, null, null, new CommunalWidgetHost$onProviderInfoUpdated$1(this, iAllocateAppWidgetId, appWidgetManager != null ? appWidgetManager.getAppWidgetInfo(iAllocateAppWidgetId) : null, null), 7);
        return Integer.valueOf(iAllocateAppWidgetId);
    }

    public final void refreshProviders() {
        CoroutineTracingKt.launchTraced$default(this.bgScope, null, null, null, new C06361(null), 7);
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class CommunalAppWidgetHostListener implements AppWidgetHost.AppWidgetHostListener {
        public int appWidgetId;
        public Function2 onUpdateProviderInfo;

        public final void onUpdateProviderInfo(AppWidgetProviderInfo appWidgetProviderInfo) {
            this.onUpdateProviderInfo.invoke(Integer.valueOf(this.appWidgetId), appWidgetProviderInfo);
        }

        public final void onViewDataChanged(int i) {
        }

        public final void updateAppWidget(RemoteViews remoteViews) {
        }
    }
}
