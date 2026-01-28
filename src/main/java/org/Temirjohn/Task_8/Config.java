package org.Temirjohn.Task_8;

import java.io.Serial;
import java.io.Serializable;

public class Config implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    private static volatile Config instance;

    private Config() {
        if (instance != null) {
            throw new IllegalArgumentException("attempt to create a second singleton");
        }
    }

    public static Config getInstance() {
        if (instance == null) {
            synchronized (Config.class) {
                if (instance == null) {
                    instance = new Config();
                }
            }
        }
        return instance;
    }

    @Serial
    private Object readResolve() {
        return getInstance();
    }
}
