package com.android.systemui.communal.ui.compose;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class CommunalContainerKt$$ExternalSyntheticLambda36 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ CommunalContainerKt$$ExternalSyntheticLambda36(int i) {
        this.$r8$classId = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x008a  */
    @Override // kotlin.jvm.functions.Function1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invoke(java.lang.Object r7) {
        /*
            r6 = this;
            int r0 = r6.$r8$classId
            java.lang.Object r6 = r6.f$0
            switch(r0) {
                case 0: goto L1d;
                default: goto L7;
            }
        L7:
            androidx.compose.runtime.MutableState r6 = (androidx.compose.runtime.MutableState) r6
            androidx.compose.ui.semantics.SemanticsConfiguration r7 = (androidx.compose.ui.semantics.SemanticsConfiguration) r7
            java.lang.Object r6 = r6.getValue()
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r6 = r6.booleanValue()
            if (r6 != 0) goto L1a
            androidx.compose.ui.semantics.SemanticsPropertiesKt.disabled(r7)
        L1a:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        L1d:
            com.android.systemui.communal.ui.viewmodel.CommunalViewModel r6 = (com.android.systemui.communal.ui.viewmodel.CommunalViewModel) r6
            com.android.compose.animation.scene.SceneKey r7 = (com.android.compose.animation.scene.SceneKey) r7
            kotlinx.coroutines.flow.ReadonlyStateFlow r0 = r6.currentScene
            com.android.systemui.communal.shared.log.CommunalSceneLogger r1 = r6.communalSceneLogger
            com.android.systemui.shade.domain.interactor.ShadeInteractor r2 = r6.shadeInteractor
            com.android.systemui.shade.domain.interactor.ShadeInteractorImpl r2 = (com.android.systemui.shade.domain.interactor.ShadeInteractorImpl) r2
            kotlinx.coroutines.flow.ReadonlyStateFlow r2 = r2.isAnyFullyExpanded
            kotlinx.coroutines.flow.StateFlow r2 = r2.$$delegate_0
            java.lang.Object r2 = r2.getValue()
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            java.lang.String r3 = "user interaction"
            r4 = 0
            if (r2 == 0) goto L4c
            kotlinx.coroutines.flow.StateFlow r6 = r0.$$delegate_0
            java.lang.Object r6 = r6.getValue()
            com.android.compose.animation.scene.ContentKey r6 = (com.android.compose.animation.scene.ContentKey) r6
            java.lang.String r0 = "shade is open"
            r1.logSceneChangeRejection(r6, r7, r3, r0)
            goto L8b
        L4c:
            com.android.systemui.communal.domain.interactor.CommunalSettingsInteractor r2 = r6.communalSettingsInteractor
            com.android.systemui.communal.data.repository.CommunalSettingsRepositoryImpl r2 = r2.repository
            boolean r2 = r2.getV2FlagEnabled()
            r5 = 1
            if (r2 == 0) goto L8a
            com.android.systemui.classifier.domain.interactor.FalsingInteractor r6 = r6.falsingInteractor
            r2 = 20
            com.android.systemui.plugins.FalsingManager r6 = r6.manager
            boolean r6 = r6.isFalseTouch(r2)
            com.android.compose.animation.scene.SceneKey r2 = com.android.systemui.communal.shared.model.CommunalScenes.Communal
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r7, r2)
            if (r2 != 0) goto L6b
            r6 = r5
            goto L6c
        L6b:
            r6 = r6 ^ r5
        L6c:
            if (r6 == 0) goto L7a
            kotlinx.coroutines.flow.StateFlow r0 = r0.$$delegate_0
            java.lang.Object r0 = r0.getValue()
            com.android.compose.animation.scene.SceneKey r0 = (com.android.compose.animation.scene.SceneKey) r0
            r1.logSceneChangeRequested(r0, r7, r3, r4)
            goto L88
        L7a:
            kotlinx.coroutines.flow.StateFlow r0 = r0.$$delegate_0
            java.lang.Object r0 = r0.getValue()
            com.android.compose.animation.scene.ContentKey r0 = (com.android.compose.animation.scene.ContentKey) r0
            r2 = 0
            java.lang.String r3 = "false touch detected"
            r1.logSceneChangeRejection(r0, r7, r2, r3)
        L88:
            if (r6 == 0) goto L8b
        L8a:
            r4 = r5
        L8b:
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r4)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.communal.ui.compose.CommunalContainerKt$$ExternalSyntheticLambda36.invoke(java.lang.Object):java.lang.Object");
    }
}
