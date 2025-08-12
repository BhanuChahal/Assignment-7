
package com.chefswar.util;
public final class Validators {
    private Validators() {}
    public static void require(boolean cond, String msg) {
        if (!cond) throw new IllegalArgumentException(msg);
    }
}
