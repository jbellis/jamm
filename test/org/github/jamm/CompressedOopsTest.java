package org.github.jamm;

import org.junit.*;

public class CompressedOopsTest {
    @BeforeClass
    public static void logInfoAtStartup() {
        System.setProperty("org.github.jamm.strategies.LogInfoAtStartup", "true");
    }

    /**
     * This should handle all permutations of ZGC enabled or not, <= JDK21.
     */
    @Test
    public void testDefaultMatches() {
        int major = VM.getMajorVersion();
        boolean defaultOops = VM.getDefaultUseCompressedOops();
        if (major < 21) {
            Assert.assertTrue(defaultOops);
        }

        // No compressed Oops if running any derivation of ZGC
        if (VM.isUsingZGC())
            Assert.assertFalse(defaultOops);
        else
            Assert.assertTrue(defaultOops);
    }
}