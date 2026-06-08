package com.android.systemui.statusbar.commandline;

import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class CommandParser {
    public List _flags;
    public List _params;
    public List _subCommands;
    public List flags;
    public List params;
    public List subCommands;
    public Set tokenSet;

    public final String checkCliNames(String str, String str2) {
        if (str != null && this.tokenSet.contains(str)) {
            return str;
        }
        if (this.tokenSet.contains(str2)) {
            return str2;
        }
        return null;
    }

    public final List getUnhandledParams() {
        List list = this.params;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            Param param = (Param) obj;
            if ((param instanceof SingleArgParam) && !((SingleArgParam) param).handled) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final List getUnhandledSubCmds() {
        List<OptionalSubCommand> list = this.subCommands;
        ArrayList arrayList = new ArrayList();
        for (OptionalSubCommand optionalSubCommand : list) {
        }
        return arrayList;
    }

    public final boolean parse(List list) {
        Object next;
        boolean z;
        Object next2;
        Object next3;
        boolean zValidateRequiredParams;
        Object next4;
        boolean z2;
        Object next5;
        if (list.isEmpty()) {
            return validateRequiredParams();
        }
        ListIterator listIterator = list.listIterator();
        while (listIterator.hasNext()) {
            String str = (String) listIterator.next();
            Iterator it = this.flags.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (((Flag) next).matches(str)) {
                    break;
                }
            }
            Flag flag = (Flag) next;
            boolean z3 = true;
            if (flag != null) {
                flag.inner = true;
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                Iterator it2 = this.params.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        next2 = null;
                        break;
                    }
                    next2 = it2.next();
                    if (((Param) next2).matches(str)) {
                        break;
                    }
                }
                Param param = (Param) next2;
                if (param != null) {
                    param.parseArgsFromIter(listIterator);
                    z = true;
                }
                if (z) {
                    continue;
                } else {
                    Iterator it3 = this.subCommands.iterator();
                    while (true) {
                        if (!it3.hasNext()) {
                            next3 = null;
                            break;
                        }
                        next3 = it3.next();
                        if (((OptionalSubCommand) next3).matches(str)) {
                            break;
                        }
                    }
                    OptionalSubCommand optionalSubCommand = (OptionalSubCommand) next3;
                    if (optionalSubCommand != null) {
                        CommandParser commandParser = optionalSubCommand.cmd.parser;
                        if (commandParser.flags.isEmpty() && commandParser.params.isEmpty()) {
                            zValidateRequiredParams = commandParser.validateRequiredParams();
                        } else {
                            while (true) {
                                if (!listIterator.hasNext()) {
                                    break;
                                }
                                String str2 = (String) listIterator.next();
                                Iterator it4 = commandParser.flags.iterator();
                                while (true) {
                                    if (!it4.hasNext()) {
                                        next4 = null;
                                        break;
                                    }
                                    next4 = it4.next();
                                    if (((Flag) next4).matches(str2)) {
                                        break;
                                    }
                                }
                                Flag flag2 = (Flag) next4;
                                if (flag2 != null) {
                                    flag2.inner = true;
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                if (!z2) {
                                    Iterator it5 = commandParser.params.iterator();
                                    while (true) {
                                        if (!it5.hasNext()) {
                                            next5 = null;
                                            break;
                                        }
                                        next5 = it5.next();
                                        if (((Param) next5).matches(str2)) {
                                            break;
                                        }
                                    }
                                    Param param2 = (Param) next5;
                                    if (param2 != null) {
                                        param2.parseArgsFromIter(listIterator);
                                        z2 = true;
                                    }
                                    if (!z2) {
                                        listIterator.previous();
                                        break;
                                    }
                                }
                            }
                            zValidateRequiredParams = commandParser.validateRequiredParams();
                        }
                        optionalSubCommand.validationStatus = zValidateRequiredParams;
                        optionalSubCommand.isPresent = true;
                    } else {
                        z3 = z;
                    }
                    if (!z3) {
                        throw new ArgParseError(AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0.m("Unknown token: ", str));
                    }
                }
            }
        }
        return validateRequiredParams();
    }

    public final boolean validateRequiredParams() {
        if (!getUnhandledParams().isEmpty() || !getUnhandledSubCmds().isEmpty()) {
            return false;
        }
        List list = this.subCommands;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (!((OptionalSubCommand) obj).validationStatus) {
                arrayList.add(obj);
            }
        }
        return arrayList.isEmpty();
    }
}
