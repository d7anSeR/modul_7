package com.kuspanova.middle.middle4;

public class Frog {
    private int jumpCount = 0;

    public void addJumpCount(int jumpCount) {
        this.jumpCount += jumpCount;
    }

    public int getJumpCount() {
        return jumpCount;
    }

    boolean checkJump() {
        if (jumpCount >= 30)
            return true;
        return false;
    }
}