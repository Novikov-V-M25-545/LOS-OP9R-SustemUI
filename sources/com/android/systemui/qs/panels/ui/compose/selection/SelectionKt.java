package com.android.systemui.qs.panels.ui.compose.selection;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class SelectionKt {
    /* JADX WARN: Removed duplicated region for block: B:101:0x028f  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x02a4  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x02b4  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x02f1  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0310  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x031d  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0337  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x035d  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x036a  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0384  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x03be  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x03fb  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x041a  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0427  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0446  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x046c  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0479  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0493  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x04c4  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x04fe  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x051b  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x0528  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x0542  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x0568  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x0575  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x058f  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x05b7  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x05c9  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x05e4  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x061e  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x063b  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x0648  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x0662  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x0688  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x0695  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x06af  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x06d5  */
    /* JADX WARN: Removed duplicated region for block: B:282:0x06e7  */
    /* JADX WARN: Removed duplicated region for block: B:285:0x06fe  */
    /* JADX WARN: Removed duplicated region for block: B:302:0x073e  */
    /* JADX WARN: Removed duplicated region for block: B:305:0x075d  */
    /* JADX WARN: Removed duplicated region for block: B:308:0x076a  */
    /* JADX WARN: Removed duplicated region for block: B:313:0x0784  */
    /* JADX WARN: Removed duplicated region for block: B:316:0x07aa  */
    /* JADX WARN: Removed duplicated region for block: B:319:0x07b7  */
    /* JADX WARN: Removed duplicated region for block: B:324:0x07d1  */
    /* JADX WARN: Removed duplicated region for block: B:327:0x07f7  */
    /* JADX WARN: Removed duplicated region for block: B:330:0x0809  */
    /* JADX WARN: Removed duplicated region for block: B:333:0x082b  */
    /* JADX WARN: Removed duplicated region for block: B:334:0x082d  */
    /* JADX WARN: Removed duplicated region for block: B:336:0x0830  */
    /* JADX WARN: Removed duplicated region for block: B:337:0x0832  */
    /* JADX WARN: Removed duplicated region for block: B:340:0x084a  */
    /* JADX WARN: Removed duplicated region for block: B:342:0x0851  */
    /* JADX WARN: Removed duplicated region for block: B:346:0x0866  */
    /* JADX WARN: Removed duplicated region for block: B:358:0x088f  */
    /* JADX WARN: Removed duplicated region for block: B:365:0x08b4  */
    /* JADX WARN: Removed duplicated region for block: B:368:0x08c5  */
    /* JADX WARN: Removed duplicated region for block: B:371:0x08d6  */
    /* JADX WARN: Removed duplicated region for block: B:373:0x08dc  */
    /* JADX WARN: Removed duplicated region for block: B:389:0x0977  */
    /* JADX WARN: Removed duplicated region for block: B:394:0x0999  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01e1  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01f3  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0204  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x022f  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0244  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x024d  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x025c  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0269  */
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
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void InteractiveTileContainer(com.android.systemui.qs.panels.ui.compose.selection.TileState r35, com.android.systemui.qs.panels.ui.compose.selection.ResizingState r36, androidx.compose.ui.Modifier r37, kotlin.jvm.functions.Function0 r38, java.lang.String r39, kotlin.jvm.functions.Function3 r40, androidx.compose.runtime.Composer r41, int r42) {
        /*
            Method dump skipped, instruction units count: 2587
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.panels.ui.compose.selection.SelectionKt.InteractiveTileContainer(com.android.systemui.qs.panels.ui.compose.selection.TileState, com.android.systemui.qs.panels.ui.compose.selection.ResizingState, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function0, java.lang.String, kotlin.jvm.functions.Function3, androidx.compose.runtime.Composer, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:103:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01a4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void MinimumInteractiveSizeComponent(kotlin.jvm.functions.Function0 r16, kotlin.jvm.functions.Function0 r17, androidx.compose.ui.Modifier r18, boolean r19, kotlin.jvm.functions.Function3 r20, androidx.compose.runtime.Composer r21, int r22, int r23) {
        /*
            Method dump skipped, instruction units count: 456
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.panels.ui.compose.selection.SelectionKt.MinimumInteractiveSizeComponent(kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, androidx.compose.ui.Modifier, boolean, kotlin.jvm.functions.Function3, androidx.compose.runtime.Composer, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00cf  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void StaticTileBadge(androidx.compose.ui.graphics.vector.ImageVector r17, java.lang.String r18, boolean r19, kotlin.jvm.functions.Function0 r20, androidx.compose.ui.Modifier r21, androidx.compose.runtime.Composer r22, int r23) {
        /*
            Method dump skipped, instruction units count: 309
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.panels.ui.compose.selection.SelectionKt.StaticTileBadge(androidx.compose.ui.graphics.vector.ImageVector, java.lang.String, boolean, kotlin.jvm.functions.Function0, androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, int):void");
    }
}
