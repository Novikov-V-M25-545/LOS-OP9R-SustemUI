package com.android.systemui.qs.tiles.impl.alarm.domain.interactor;

import com.android.systemui.qs.tiles.base.domain.actions.QSTileIntentUserInputHandlerImpl;
import com.android.systemui.qs.tiles.base.domain.interactor.QSTileUserActionInteractor;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class AlarmTileUserActionInteractor implements QSTileUserActionInteractor {
    public QSTileIntentUserInputHandlerImpl inputHandler;

    /* JADX WARN: Removed duplicated region for block: B:23:0x009d  */
    @Override // com.android.systemui.qs.tiles.base.domain.interactor.QSTileUserActionInteractor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object handleInput(com.android.systemui.qs.tiles.base.domain.model.QSTileInput r5, kotlin.coroutines.Continuation r6) {
        /*
            r4 = this;
            com.android.systemui.qs.tiles.base.domain.actions.QSTileIntentUserInputHandlerImpl r4 = r4.inputHandler
            com.android.systemui.qs.tiles.base.shared.model.QSTileUserAction r6 = r5.action
            java.lang.Object r5 = r5.data
            boolean r0 = r6 instanceof com.android.systemui.qs.tiles.base.shared.model.QSTileUserAction.Click
            if (r0 == 0) goto Lac
            boolean r0 = r5 instanceof com.android.systemui.qs.tiles.impl.alarm.domain.model.AlarmTileModel.NextAlarmSet
            if (r0 == 0) goto L9d
            com.android.systemui.qs.tiles.impl.alarm.domain.model.AlarmTileModel$NextAlarmSet r5 = (com.android.systemui.qs.tiles.impl.alarm.domain.model.AlarmTileModel.NextAlarmSet) r5
            android.app.AlarmManager$AlarmClockInfo r0 = r5.alarmClockInfo
            android.app.PendingIntent r0 = r0.getShowIntent()
            if (r0 == 0) goto L9d
            android.app.AlarmManager$AlarmClockInfo r5 = r5.alarmClockInfo
            android.app.PendingIntent r5 = r5.getShowIntent()
            com.android.systemui.qs.tiles.base.shared.model.QSTileUserAction$Click r6 = (com.android.systemui.qs.tiles.base.shared.model.QSTileUserAction.Click) r6
            com.android.systemui.animation.Expandable r6 = r6.expandable
            r5.getClass()
            r4.getClass()
            boolean r0 = r5.isActivity()
            r1 = 0
            if (r0 == 0) goto L43
            if (r6 == 0) goto L3c
            r0 = 32
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r2 = 1
            com.android.systemui.animation.ActivityTransitionAnimator$Controller r1 = r6.activityTransitionController(r0, r1, r1, r2)
        L3c:
            com.android.systemui.plugins.ActivityStarter r4 = r4.activityStarter
            r4.postStartActivityDismissingKeyguard(r5, r1)
            goto Lbb
        L43:
            android.content.Intent r0 = new android.content.Intent
            java.lang.String r2 = "android.intent.action.MAIN"
            r0.<init>(r2)
            java.lang.String r2 = "android.intent.category.LAUNCHER"
            android.content.Intent r0 = r0.addCategory(r2)
            java.lang.String r5 = r5.getCreatorPackage()
            android.content.Intent r5 = r0.setPackage(r5)
            r0 = 270532608(0x10200000, float:3.1554436E-29)
            android.content.Intent r5 = r5.addFlags(r0)
            android.content.pm.PackageManager r0 = r4.packageManager
            r2 = 0
            android.content.pm.PackageManager$ResolveInfoFlags r2 = android.content.pm.PackageManager.ResolveInfoFlags.of(r2)
            android.os.UserHandle r3 = r4.userHandle
            int r3 = r3.getIdentifier()
            java.util.List r0 = r0.queryIntentActivitiesAsUser(r5, r2, r3)
            java.util.Iterator r0 = r0.iterator()
        L74:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L88
            java.lang.Object r2 = r0.next()
            r3 = r2
            android.content.pm.ResolveInfo r3 = (android.content.pm.ResolveInfo) r3
            android.content.pm.ActivityInfo r3 = r3.activityInfo
            boolean r3 = r3.exported
            if (r3 == 0) goto L74
            goto L89
        L88:
            r2 = r1
        L89:
            android.content.pm.ResolveInfo r2 = (android.content.pm.ResolveInfo) r2
            if (r2 == 0) goto Lbb
            r5.setPackage(r1)
            android.content.pm.ActivityInfo r0 = r2.activityInfo
            android.content.ComponentName r0 = r0.getComponentName()
            r5.setComponent(r0)
            com.android.systemui.qs.tiles.base.domain.actions.QSTileIntentUserInputHandlerImpl.handle$default(r4, r6, r5)
            goto Lbb
        L9d:
            com.android.systemui.qs.tiles.base.shared.model.QSTileUserAction$Click r6 = (com.android.systemui.qs.tiles.base.shared.model.QSTileUserAction.Click) r6
            com.android.systemui.animation.Expandable r5 = r6.expandable
            android.content.Intent r6 = new android.content.Intent
            java.lang.String r0 = "android.intent.action.SHOW_ALARMS"
            r6.<init>(r0)
            com.android.systemui.qs.tiles.base.domain.actions.QSTileIntentUserInputHandlerImpl.handle$default(r4, r5, r6)
            goto Lbb
        Lac:
            boolean r4 = r6 instanceof com.android.systemui.qs.tiles.base.shared.model.QSTileUserAction.LongClick
            if (r4 != 0) goto Lbb
            boolean r4 = r6 instanceof com.android.systemui.qs.tiles.base.shared.model.QSTileUserAction.ToggleClick
            if (r4 == 0) goto Lb5
            goto Lbb
        Lb5:
            kotlin.NoWhenBranchMatchedException r4 = new kotlin.NoWhenBranchMatchedException
            r4.<init>()
            throw r4
        Lbb:
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.tiles.impl.alarm.domain.interactor.AlarmTileUserActionInteractor.handleInput(com.android.systemui.qs.tiles.base.domain.model.QSTileInput, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
