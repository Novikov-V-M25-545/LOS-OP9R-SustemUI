package com.android.systemui.communal.data.repository;

import android.content.ComponentName;
import android.os.UserHandle;
import com.android.systemui.communal.shared.model.GlanceableHubMultiUserHelper;
import com.android.systemui.communal.widgets.GlanceableHubWidgetManager;
import com.android.systemui.communal.widgets.GlanceableHubWidgetManager$$ExternalSyntheticLambda0;
import com.android.systemui.communal.widgets.GlanceableHubWidgetManager$$ExternalSyntheticLambda1;
import com.android.systemui.communal.widgets.GlanceableHubWidgetManager$$ExternalSyntheticLambda3;
import com.android.systemui.communal.widgets.GlanceableHubWidgetManager$$ExternalSyntheticLambda4;
import com.android.systemui.communal.widgets.WidgetConfigurator;
import java.lang.invoke.VarHandle;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class CommunalWidgetRepositoryRemoteImpl implements CommunalWidgetRepository {
    public final CoroutineScope bgScope;
    public final Flow communalWidgets;
    public final GlanceableHubWidgetManager glanceableHubWidgetManager;

    /* JADX INFO: renamed from: com.android.systemui.communal.data.repository.CommunalWidgetRepositoryRemoteImpl$addWidget$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ WidgetConfigurator $configurator;
        final /* synthetic */ ComponentName $provider;
        final /* synthetic */ Integer $rank;
        final /* synthetic */ UserHandle $user;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(ComponentName componentName, UserHandle userHandle, Integer num, WidgetConfigurator widgetConfigurator, Continuation continuation) {
            super(2, continuation);
            this.$provider = componentName;
            this.$user = userHandle;
            this.$rank = num;
            this.$configurator = widgetConfigurator;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return CommunalWidgetRepositoryRemoteImpl.this.new AnonymousClass1(this.$provider, this.$user, this.$rank, this.$configurator, continuation);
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
            GlanceableHubWidgetManager glanceableHubWidgetManager = CommunalWidgetRepositoryRemoteImpl.this.glanceableHubWidgetManager;
            ComponentName componentName = this.$provider;
            UserHandle userHandle = this.$user;
            Integer num = this.$rank;
            WidgetConfigurator widgetConfigurator = this.$configurator;
            glanceableHubWidgetManager.getClass();
            GlanceableHubWidgetManager$$ExternalSyntheticLambda3 glanceableHubWidgetManager$$ExternalSyntheticLambda3 = new GlanceableHubWidgetManager$$ExternalSyntheticLambda3();
            glanceableHubWidgetManager$$ExternalSyntheticLambda3.f$0 = componentName;
            glanceableHubWidgetManager$$ExternalSyntheticLambda3.f$1 = userHandle;
            glanceableHubWidgetManager$$ExternalSyntheticLambda3.f$2 = num;
            glanceableHubWidgetManager$$ExternalSyntheticLambda3.f$3 = glanceableHubWidgetManager;
            glanceableHubWidgetManager$$ExternalSyntheticLambda3.f$4 = widgetConfigurator;
            VarHandle.storeStoreFence();
            glanceableHubWidgetManager.runOnService(glanceableHubWidgetManager$$ExternalSyntheticLambda3);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.communal.data.repository.CommunalWidgetRepositoryRemoteImpl$deleteWidget$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C06171 extends SuspendLambda implements Function2 {
        final /* synthetic */ int $widgetId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C06171(int i, Continuation continuation) {
            super(2, continuation);
            this.$widgetId = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return CommunalWidgetRepositoryRemoteImpl.this.new C06171(this.$widgetId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            C06171 c06171 = (C06171) create((CoroutineScope) obj, (Continuation) obj2);
            Unit unit = Unit.INSTANCE;
            c06171.invokeSuspend(unit);
            return unit;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            GlanceableHubWidgetManager glanceableHubWidgetManager = CommunalWidgetRepositoryRemoteImpl.this.glanceableHubWidgetManager;
            int i = this.$widgetId;
            glanceableHubWidgetManager.getClass();
            GlanceableHubWidgetManager$$ExternalSyntheticLambda0 glanceableHubWidgetManager$$ExternalSyntheticLambda0 = new GlanceableHubWidgetManager$$ExternalSyntheticLambda0();
            glanceableHubWidgetManager$$ExternalSyntheticLambda0.f$0 = i;
            VarHandle.storeStoreFence();
            glanceableHubWidgetManager.runOnService(glanceableHubWidgetManager$$ExternalSyntheticLambda0);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.communal.data.repository.CommunalWidgetRepositoryRemoteImpl$resizeWidget$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C06181 extends SuspendLambda implements Function2 {
        final /* synthetic */ int $appWidgetId;
        final /* synthetic */ int $spanY;
        final /* synthetic */ Map $widgetIdToRankMap;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C06181(int i, int i2, Map map, Continuation continuation) {
            super(2, continuation);
            this.$appWidgetId = i;
            this.$spanY = i2;
            this.$widgetIdToRankMap = map;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return CommunalWidgetRepositoryRemoteImpl.this.new C06181(this.$appWidgetId, this.$spanY, this.$widgetIdToRankMap, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            C06181 c06181 = (C06181) create((CoroutineScope) obj, (Continuation) obj2);
            Unit unit = Unit.INSTANCE;
            c06181.invokeSuspend(unit);
            return unit;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            GlanceableHubWidgetManager glanceableHubWidgetManager = CommunalWidgetRepositoryRemoteImpl.this.glanceableHubWidgetManager;
            int i = this.$appWidgetId;
            int i2 = this.$spanY;
            Map map = this.$widgetIdToRankMap;
            glanceableHubWidgetManager.getClass();
            GlanceableHubWidgetManager$$ExternalSyntheticLambda4 glanceableHubWidgetManager$$ExternalSyntheticLambda4 = new GlanceableHubWidgetManager$$ExternalSyntheticLambda4();
            glanceableHubWidgetManager$$ExternalSyntheticLambda4.f$0 = i;
            glanceableHubWidgetManager$$ExternalSyntheticLambda4.f$1 = i2;
            glanceableHubWidgetManager$$ExternalSyntheticLambda4.f$2 = map;
            VarHandle.storeStoreFence();
            glanceableHubWidgetManager.runOnService(glanceableHubWidgetManager$$ExternalSyntheticLambda4);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.communal.data.repository.CommunalWidgetRepositoryRemoteImpl$updateWidgetOrder$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C06191 extends SuspendLambda implements Function2 {
        final /* synthetic */ Map $widgetIdToRankMap;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C06191(Map map, Continuation continuation) {
            super(2, continuation);
            this.$widgetIdToRankMap = map;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return CommunalWidgetRepositoryRemoteImpl.this.new C06191(this.$widgetIdToRankMap, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            C06191 c06191 = (C06191) create((CoroutineScope) obj, (Continuation) obj2);
            Unit unit = Unit.INSTANCE;
            c06191.invokeSuspend(unit);
            return unit;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            GlanceableHubWidgetManager glanceableHubWidgetManager = CommunalWidgetRepositoryRemoteImpl.this.glanceableHubWidgetManager;
            Map map = this.$widgetIdToRankMap;
            glanceableHubWidgetManager.getClass();
            GlanceableHubWidgetManager$$ExternalSyntheticLambda1 glanceableHubWidgetManager$$ExternalSyntheticLambda1 = new GlanceableHubWidgetManager$$ExternalSyntheticLambda1(0);
            glanceableHubWidgetManager$$ExternalSyntheticLambda1.f$0 = map;
            VarHandle.storeStoreFence();
            glanceableHubWidgetManager.runOnService(glanceableHubWidgetManager$$ExternalSyntheticLambda1);
            return Unit.INSTANCE;
        }
    }

    public CommunalWidgetRepositoryRemoteImpl(CoroutineScope coroutineScope, GlanceableHubWidgetManager glanceableHubWidgetManager, GlanceableHubMultiUserHelper glanceableHubMultiUserHelper) {
        this.bgScope = coroutineScope;
        this.glanceableHubWidgetManager = glanceableHubWidgetManager;
        glanceableHubMultiUserHelper.getClass();
        this.communalWidgets = glanceableHubWidgetManager.widgets;
    }

    @Override // com.android.systemui.communal.data.repository.CommunalWidgetRepository
    public final void abortRestoreWidgets() {
        throw new IllegalStateException("Restore widgets should be performed on a foreground user");
    }

    @Override // com.android.systemui.communal.data.repository.CommunalWidgetRepository
    public final void addWidget(ComponentName componentName, UserHandle userHandle, Integer num, WidgetConfigurator widgetConfigurator) {
        BuildersKt.launch$default(this.bgScope, null, null, new AnonymousClass1(componentName, userHandle, num, widgetConfigurator, null), 3);
    }

    @Override // com.android.systemui.communal.data.repository.CommunalWidgetRepository
    public final void deleteWidget(int i) {
        BuildersKt.launch$default(this.bgScope, null, null, new C06171(i, null), 3);
    }

    @Override // com.android.systemui.communal.data.repository.CommunalWidgetRepository
    public final Flow getCommunalWidgets() {
        return this.communalWidgets;
    }

    @Override // com.android.systemui.communal.data.repository.CommunalWidgetRepository
    public final void resizeWidget(int i, int i2, Map map) {
        BuildersKt.launch$default(this.bgScope, null, null, new C06181(i, i2, map, null), 3);
    }

    @Override // com.android.systemui.communal.data.repository.CommunalWidgetRepository
    public final void restoreWidgets(Map map) {
        throw new IllegalStateException("Restore widgets should be performed on a foreground user");
    }

    @Override // com.android.systemui.communal.data.repository.CommunalWidgetRepository
    public final void updateWidgetOrder(Map map) {
        BuildersKt.launch$default(this.bgScope, null, null, new C06191(map, null), 3);
    }
}
