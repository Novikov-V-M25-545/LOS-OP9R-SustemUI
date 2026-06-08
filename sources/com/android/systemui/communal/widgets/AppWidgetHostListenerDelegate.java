package com.android.systemui.communal.widgets;

import android.appwidget.AppWidgetEvent;
import android.appwidget.AppWidgetHost;
import android.appwidget.AppWidgetProviderInfo;
import android.widget.RemoteViews;
import androidx.compose.foundation.text.input.TextUndoManager$$ExternalSyntheticOutline0;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class AppWidgetHostListenerDelegate implements AppWidgetHost.AppWidgetHostListener {
    public AppWidgetHost.AppWidgetHostListener listener;
    public CoroutineScope mainScope;
    public String tag;

    /* JADX INFO: renamed from: com.android.systemui.communal.widgets.AppWidgetHostListenerDelegate$onUpdateProviderInfo$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ AppWidgetProviderInfo $appWidget;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(AppWidgetProviderInfo appWidgetProviderInfo, Continuation continuation) {
            super(2, continuation);
            this.$appWidget = appWidgetProviderInfo;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return AppWidgetHostListenerDelegate.this.new AnonymousClass1(this.$appWidget, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            AnonymousClass1 anonymousClass1 = (AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2);
            Unit unit = Unit.INSTANCE;
            anonymousClass1.invokeSuspend(unit);
            return unit;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            AppWidgetHostListenerDelegate.this.listener.onUpdateProviderInfo(this.$appWidget);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.communal.widgets.AppWidgetHostListenerDelegate$onViewDataChanged$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C06311 extends SuspendLambda implements Function2 {
        final /* synthetic */ int $viewId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C06311(int i, Continuation continuation) {
            super(2, continuation);
            this.$viewId = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return AppWidgetHostListenerDelegate.this.new C06311(this.$viewId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            C06311 c06311 = (C06311) create((CoroutineScope) obj, (Continuation) obj2);
            Unit unit = Unit.INSTANCE;
            c06311.invokeSuspend(unit);
            return unit;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            AppWidgetHostListenerDelegate.this.listener.onViewDataChanged(this.$viewId);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.communal.widgets.AppWidgetHostListenerDelegate$updateAppWidget$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C06321 extends SuspendLambda implements Function2 {
        final /* synthetic */ RemoteViews $views;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C06321(RemoteViews remoteViews, Continuation continuation) {
            super(2, continuation);
            this.$views = remoteViews;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return AppWidgetHostListenerDelegate.this.new C06321(this.$views, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            C06321 c06321 = (C06321) create((CoroutineScope) obj, (Continuation) obj2);
            Unit unit = Unit.INSTANCE;
            c06321.invokeSuspend(unit);
            return unit;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            AppWidgetHostListenerDelegate.this.listener.updateAppWidget(this.$views);
            return Unit.INSTANCE;
        }
    }

    public final AppWidgetEvent collectWidgetEvent() {
        return this.listener.collectWidgetEvent();
    }

    public final void onUpdateProviderInfo(AppWidgetProviderInfo appWidgetProviderInfo) {
        CoroutineTracingKt.launchTraced$default(this.mainScope, TextUndoManager$$ExternalSyntheticOutline0.m(this.tag, "#onUpdateProviderInfo"), null, null, new AnonymousClass1(appWidgetProviderInfo, null), 6);
    }

    public final void onViewDataChanged(int i) {
        CoroutineTracingKt.launchTraced$default(this.mainScope, TextUndoManager$$ExternalSyntheticOutline0.m(this.tag, "#onViewDataChanged"), null, null, new C06311(i, null), 6);
    }

    public final void updateAppWidget(RemoteViews remoteViews) {
        CoroutineTracingKt.launchTraced$default(this.mainScope, TextUndoManager$$ExternalSyntheticOutline0.m(this.tag, "#updateAppWidget"), null, null, new C06321(remoteViews, null), 6);
    }
}
