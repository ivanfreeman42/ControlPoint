package org.example;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Main {
    static void main() {
        Logger logger = LoggerFactory.getLogger(Main.class);
        logger.info("Hello World!");
        logger.warn("Hello World!");
        logger.error("Hello World!");
    }
}
